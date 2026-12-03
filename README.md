# graph-demo

Демо-приложение для ручной проверки стартера bean-graph-visualizer.
В нём собраны все случаи, которые исправлялись на этапах 1–5.

## Запуск

1. В проекте стартера опубликуй его в локальный Maven-репозиторий:

   ```powershell
   ./gradlew publishToMavenLocal
   ```

   Стартер окажется в `C:\Users\<имя>\.m2\repository\org\artyomlbch\bean-graph-visualizer-spring-boot-starter\1.0.0\`.

2. Открой эту папку в IDEA как отдельный проект (File → Open) и дождись импорта Gradle.

3. Запусти `GraphDemoApplication` из IDEA или командой:

   ```powershell
   ./gradlew bootRun
   ```

4. Открой http://localhost:8080/ioc-visualizer — адрес сам переадресует на `index.html`.

После любого изменения стартера снова выполни `publishToMavenLocal` и перезапусти демо.
Gradle читает `.m2` напрямую, без кэша, поэтому новая версия подхватится сама.
Если в стартере поменяется версия, поменяй её и в `build.gradle.kts`.

## Что проверить

### В интерфейсе

По умолчанию включено «Hide system beans», поэтому видны только бины приложения.

**Этап 1. Локальная библиотека и экранирование**
- [ ] В DevTools (F12 → Network) `vis-network.min.js` загружается с `localhost`, а не с unpkg.
- [ ] Найди бин `html-bean` и кликни: в панели деталей имя видно как текст `<b>html-bean</b>`, а не жирным.

**Этап 2. Автоконфигурация**
- [ ] Приложение вообще запустилось: в нём есть свой бин `graphService` (`misc/GraphService`), раньше он конфликтовал со стартером.

**Этап 3. Одинокие узлы и фильтры**
- [ ] `orderRepository`, `auditLog`, `metricsRegistry`, `cacheWarmer` — не одинокие (на них идут стрелки).
- [ ] «Hide solo nodes» убирает `lonelyHelper`, `environmentInfo`, `graphService`, `html-bean`, а стрелки остаются.
- [ ] Стереотип `@Controller`: граф рисуется (два контроллера используют один `orderService`), видны оба контроллера и их зависимости.
- [ ] Scope `Prototype Only`: остаётся `requestContext`.
- [ ] Package prefix `com.example.graphdemo.orders`: только бины из пакета `orders`.

**Этап 4. Узлы**
- [ ] `reportExporter` (CGLIB-прокси из-за `@Async`): класс `com.example.graphdemo.orders.ReportExporter` без `$$`, стереотип SERVICE.
- [ ] `emailNotifier` (`@Async` + интерфейс): класс `EmailNotifier`, стереотип SERVICE, виден при скрытых системных бинах.
- [ ] `reportingConfig` и `graphDemoApplication`: стереотип CONFIGURATION.
- [ ] `placeOrderUseCase` (только `@UseCase`): стереотип SERVICE.
- [ ] `externalHelper` (пакет `com.example.graphdemotools`) — системный: пропадает при «Hide system beans».
- [ ] `environmentInfo` есть в графе: зависимость от `Environment` не сломала запуск.

**Этап 5. Рёбра**

| Ребро | Ожидается |
| --- | --- |
| orderController → orderService | CONSTRUCTOR |
| orderController → reportExporter | CONSTRUCTOR |
| reportController → requestContext | CONSTRUCTOR |
| orderService → orderRepository | CONSTRUCTOR |
| reportExporter → auditLog | FIELD (через прокси) |
| paymentHandler → auditLog | FIELD (поле родителя) |
| notificationService → emailNotifier, smsNotifier | CONSTRUCTOR (`List<? extends Notifier>`) |
| notificationService → metricsRegistry | SETTER (метод `configure`) |
| placeOrderUseCase → orderService | CONSTRUCTOR |
| reportGenerator → orderRepository | FACTORY_METHOD |
| reportGenerator → reportingConfig | DECLARED_IN, пунктир |
| catalogService → cacheWarmer | DEPENDS_ON, пунктир |

Подпись ребра видна на стрелке, а у выбранного бина — в панели деталей в списке «Depends on».

**Версия 2.0.0**
- [ ] http://localhost:8080/ioc-visualizer и http://localhost:8080/ioc-visualizer/ переадресуют на `/ioc-visualizer/index.html`.
- [ ] **context-path:** запусти с `--server.servlet.context-path=/demo` и открой http://localhost:8080/demo/ioc-visualizer — граф загружается (в DevTools → Network запрос идёт на `/demo/api/ioc-visualizer/graph`).

  ```powershell
  ./gradlew bootRun --args="--server.servlet.context-path=/demo"
  ```

### API

Команды для PowerShell. Те же запросы есть в `requests.http`: если в IDEA есть HTTP Client, их можно запускать прямо из файла.

```powershell
$url = "http://localhost:8080/api/ioc-visualizer/graph"

# Весь граф — 200, в заголовке Content-Type: application/json
(Invoke-WebRequest -Uri $url).Headers["Content-Type"]

# Фильтры передаются параметрами: только сервисы приложения и то, что они используют
Invoke-RestMethod -Uri "${url}?type=USER&stereotype=SERVICE"

# Регистр значений не важен
Invoke-RestMethod -Uri "${url}?type=user"

# Неизвестный формат — 400 со списком доступных форматов
Invoke-RestMethod -Uri "${url}?format=yaml"

# Неверное значение фильтра — 400 со списком допустимых значений
Invoke-RestMethod -Uri "${url}?scope=EVERYTHING"

# Старый POST больше не принимается — 405
Invoke-RestMethod -Method Post -Uri $url

# Запрос «с чужого сайта»: заголовка Access-Control-Allow-Origin быть не должно (пустой вывод)
(Invoke-WebRequest -Uri $url -Headers @{ Origin = "https://evil.example" }).Headers["Access-Control-Allow-Origin"]
```

При ответе 400 `Invoke-RestMethod` выводит ошибку с текстом ответа — это и есть ожидаемый результат.

- [ ] **В браузере:** открой http://localhost:8080/api/ioc-visualizer/graph?type=USER — браузер понимает, что это JSON (в Chrome появляется переключатель «Pretty-print»).
- [ ] **XML без модуля:** `Invoke-RestMethod -Uri "${url}?format=xml"` — ответ 400 «Unsupported format: xml. Available formats: [json]».
- [ ] **XML с модулем:** раскомментируй зависимость `jackson-dataformat-xml` в `build.gradle.kts`, обнови Gradle и перезапусти — ответ в XML.
- [ ] **Стартер выключен:** закомментируй `ioc-visualizer.enabled=true` в `application.properties` и перезапусти — запрос к API отвечает 404, и страница http://localhost:8080/ioc-visualizer/index.html тоже 404.

### Этап 6. Циклы

Нажми **Find cycles** в разделе Analysis слева.

**Цикл между модулями**
- [ ] В списке «Between modules» есть `billing ⇄ orders`. Под ним две связи: `billing → orders` — 1 link с меткой «fewest», `orders → billing` — 2 links.
- [ ] Клик по `billing ⇄ orders` подсвечивает красным три ребра: `orderService → billingService`, `reportController → billingService`, `billingService → orderRepository`. Остальное приглушено, граф приближается к циклу.
- [ ] Клик по `billing → orders` оставляет красным только `billingService → orderRepository` — это связь, которую стоит убрать.
- [ ] Повторный клик, Esc или клик по пустому месту снимают подсветку.
- [ ] Введи в «Package starts with» `com.example.graphdemo.orders` и выбери цикл: под списком появится «1 bean of this cycle is hidden by the filters.»
- [ ] Цикла между бинами при этом нет: раздела «Between beans» в списке нет.

**Как убрать цикл модулей (инверсия зависимостей)**
1. В пакете `billing` создай интерфейс:
   ```java
   public interface OrderSource {
       int count();
   }
   ```
2. `OrderRepository` пусть его реализует: `public class OrderRepository implements OrderSource`.
3. В `BillingService` замени тип поля и параметра конструктора `OrderRepository` на `OrderSource`.
4. Перезапусти и нажми Find cycles — «No cycles found.»
- [ ] В графе ребро `billingService → orderRepository` осталось: Spring внедряет тот же бин. Но в панели деталей `billingService` у связи написано «constructor · via OrderSource» — в коде billing зависит только от своего интерфейса.

После проверки верни как было, чтобы цикл снова был виден.

**Цикл между бинами**

`CycleA` и `CycleB` зависят друг от друга через поля и включаются только профилем `cycle`.

- [ ] **Без разрешения циклов** приложение не стартует: Spring Boot выводит схему цикла и ошибку.

  ```powershell
  ./gradlew bootRun --args="--spring.profiles.active=cycle"
  ```

- [ ] **С разрешением** приложение стартует, Find cycles показывает «Between beans: `cycleA ⇄ cycleB`», клик подсвечивает два красных ребра `field`.

  ```powershell
  ./gradlew bootRun --args="--spring.profiles.active=cycle --spring.main.allow-circular-references=true"
  ```

В IDEA то же самое: Run Configuration → Active profiles = `cycle`, а флаг — в Program arguments.

**API**
- [ ] http://localhost:8080/api/ioc-visualizer/analysis/cycles — JSON со списками `beanCycles` и `moduleCycles`.
- [ ] `?format=yaml` — 400 со списком доступных форматов.

### Этап 7. Проверки архитектуры

Классы в пакете `architecture` нарушают правила намеренно. Два случая были в приложении и раньше: `reportController` внедряет prototype-бин `requestContext`, а `reportExporter` и `paymentHandler` получают `auditLog` через поле.

В `application.properties` порог `ioc-visualizer.analysis.max-dependents` снижен до 4 (по умолчанию 10), иначе в маленьком приложении правило «Used by many beans» не сработает. Порог зависимостей оставлен стандартным — 7.

| Бин | Правило | Уровень | Почему |
| --- | --- | --- | --- |
| customerRepository → notificationService | Layer violations | Violation | Репозиторий зависит от сервиса |
| legacyExportService → orderController | Layer violations | Violation | Сервис внедряет контроллер |
| orderStatsController → orderRepository | Layer violations | Warning | Контроллер обращается к репозиторию мимо сервиса |
| customerRepository → orderRepository | Layer violations | Note | Репозиторий зависит от репозитория |
| reportController → requestContext | Prototype inside a singleton | Warning | Prototype-бин внедрён в singleton |
| checkoutFacade | Too many dependencies | Warning | 8 зависимостей при пороге 7 |
| paymentHandler, reportExporter | Field injection | Note | `auditLog` внедрён через поле |
| orderRepository | Used by many beans | Note | 5 зависимых бинов при пороге 4 |

**В интерфейсе**
- [ ] Рядом с заголовком Analysis бейдж «9 findings» с оранжевой рамкой: худший уровень — нарушение.
- [ ] Значки на графе: оранжевый «!» у `legacyExportService`, оранжевый «2» у `customerRepository` (два замечания), жёлтый «!» у `orderStatsController`, `reportController` и `checkoutFacade`, синий «i» у `paymentHandler`, `reportExporter` и `orderRepository`. Вокруг бинов с нарушениями и предупреждениями цветное свечение.
- [ ] Значок стоит только на первом бине пары: у `notificationService`, `orderController` и `requestContext` значков нет.
- [ ] У `invoicePrinter` значка нет: он получает `requestContext` через `ObjectProvider`, это правильный способ, и ребра в графе нет.
- [ ] Клик по замечанию в списке подсвечивает его бины и рёбра цветом уровня. У `checkoutFacade` подсвечиваются все 8 зависимостей.
- [ ] Клик по бину `customerRepository`: в панели деталей блок «Findings» с двумя объяснениями.
- [ ] Переключатель «Findings on the graph» убирает значки и свечение, а список остаётся.
- [ ] Кнопка языка переводит заголовки и тексты замечаний.

**Настройки**
- [ ] Добавь в `application.properties` строку `ioc-visualizer.analysis.disabled-rules=field-injection,layer-violation` и перезапусти: групп Field injection и Layer violations нет, остальные на месте.
- [ ] Убери `ioc-visualizer.analysis.max-dependents=4` и перезапусти: группа Used by many beans пропадает.

**API**
- [ ] http://localhost:8080/api/ioc-visualizer/analysis/architecture — JSON со списком `findings`, первым идёт замечание уровня `VIOLATION`.
- [ ] `?format=xml` без модуля `jackson-dataformat-xml` — 400, с модулем — ответ в XML.

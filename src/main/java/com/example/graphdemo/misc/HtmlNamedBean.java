package com.example.graphdemo.misc;

import org.springframework.stereotype.Component;

/**
 * Этап 1: имя бина содержит HTML. В панели деталей оно должно
 * показаться как текст с угловыми скобками, а не жирным шрифтом.
 */
@Component("<b>html-bean</b>")
public class HtmlNamedBean {
}

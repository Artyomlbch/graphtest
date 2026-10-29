package com.example.graphdemo.misc;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

/** Prototype-бин: проверка фильтра по scope. */
@Component
@Scope("prototype")
public class RequestContext {
}

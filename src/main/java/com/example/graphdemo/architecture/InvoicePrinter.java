package com.example.graphdemo.architecture;

import com.example.graphdemo.misc.RequestContext;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
public class InvoicePrinter {

    private final ObjectProvider<RequestContext> requestContexts;

    public InvoicePrinter(ObjectProvider<RequestContext> requestContexts) {
        this.requestContexts = requestContexts;
    }

    public RequestContext newContext() {
        return requestContexts.getObject();
    }
}

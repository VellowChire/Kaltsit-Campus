package com.taobao.monitor.procedure;

/* JADX INFO: loaded from: classes6.dex */
public class PageFactoryProxy implements IPageFactory {
    public static final PageFactoryProxy INSTANCE = new PageFactoryProxy();
    public IPageFactory real;

    public static PageFactoryProxy getInstance() {
        return INSTANCE;
    }

    public void setReal(IPageFactory iPageFactory) {
        this.real = iPageFactory;
    }
}

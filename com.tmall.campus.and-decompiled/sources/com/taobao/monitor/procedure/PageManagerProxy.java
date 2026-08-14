package com.taobao.monitor.procedure;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class PageManagerProxy implements IPageManager {
    public static PageManagerProxy PROXY = new PageManagerProxy();
    public static IPageManager real;

    public void setReal(IPageManager iPageManager) {
        real = iPageManager;
    }

    @Override // com.taobao.monitor.procedure.IPageManager
    @NonNull
    public IPage getPage(View view) {
        IPageManager iPageManager = real;
        if (iPageManager == null) {
            return IPage.DEFAULT_PAGE;
        }
        return iPageManager.getPage(view);
    }

    @Override // com.taobao.monitor.procedure.IPageManager
    @NonNull
    public IPage getPageGroup(View view) {
        IPageManager iPageManager = real;
        if (iPageManager == null) {
            return IPage.DEFAULT_PAGE;
        }
        return iPageManager.getPageGroup(view);
    }
}

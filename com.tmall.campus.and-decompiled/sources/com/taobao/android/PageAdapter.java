package com.taobao.android;

import com.taobao.statistic.TBS$Page;
import java.util.Properties;

/* JADX INFO: loaded from: classes6.dex */
public class PageAdapter {
    @Deprecated
    public void enter(String pageKey) {
        TBS$Page.enter(pageKey);
    }

    @Deprecated
    public void leave(String pageKey) {
        TBS$Page.leave(pageKey);
    }

    @Deprecated
    public void destroy(String pageKey) {
        TBS$Page.destroy(pageKey);
    }

    @Deprecated
    public void create(String className, String page) {
        TBS$Page.create(className, page);
    }

    @Deprecated
    public void enterWithPageName(String pageKey, String pageName) {
        TBS$Page.enterWithPageName(pageKey, pageName);
    }

    @Deprecated
    public void updatePageName(String pageKey, String newPageName) {
        TBS$Page.updatePageName(pageKey, newPageName);
    }

    @Deprecated
    public void create(String pageName) {
        TBS$Page.create(pageName);
    }

    @Deprecated
    public void updatePageProperties(String pPageKey, Properties properties) {
        TBS$Page.updatePageProperties(pPageKey, properties);
    }

    @Deprecated
    public void goBack() {
        TBS$Page.goBack();
    }
}

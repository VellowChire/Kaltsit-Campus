package com.ali.user.mobile.utils;

import com.ali.user.mobile.app.dataprovider.DataProviderFactory;

/* JADX INFO: loaded from: classes.dex */
public class SiteUtil {
    public static int getDefaultLoginSite() {
        return DataProviderFactory.getDataProvider().getSite();
    }
}

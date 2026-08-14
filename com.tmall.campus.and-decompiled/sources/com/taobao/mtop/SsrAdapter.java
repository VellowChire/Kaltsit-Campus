package com.taobao.mtop;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class SsrAdapter {
    public static IssrService ssrService;

    public static void init(Context context) {
        try {
            SsrOrange.getConfigInstance().initOrange(context);
        } catch (Throwable th) {
            Log.d("SsrAdapter", "SsrOrange === initOrange error", th);
        }
    }

    public static IssrService getService() {
        IssrService issrService = ssrService;
        return issrService != null ? issrService : new SsrDefaultService();
    }
}

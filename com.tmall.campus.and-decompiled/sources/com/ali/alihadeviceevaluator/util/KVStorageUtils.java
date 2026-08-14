package com.ali.alihadeviceevaluator.util;

import android.app.Application;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class KVStorageUtils {

    /* JADX INFO: renamed from: sp */
    public static SharedPreferences f4292sp;

    public static SharedPreferences getSP() {
        initSP();
        return f4292sp;
    }

    public static void initSP() {
        Application applicationRetrieveContext;
        if (f4292sp != null || (applicationRetrieveContext = Global.retrieveContext()) == null) {
            return;
        }
        f4292sp = applicationRetrieveContext.getSharedPreferences("deviceevaluator", 0);
    }
}

package com.taobao.android.protodb;

import android.app.Application;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DaemonTask {
    public static void init(Application application, HashMap<String, Object> map) {
        try {
            LSDB.compactAll();
        } catch (Throwable unused) {
            Log.e("ProtoDB", "failed to compact db instances");
        }
    }
}

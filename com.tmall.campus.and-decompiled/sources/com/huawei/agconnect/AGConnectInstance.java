package com.huawei.agconnect;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.huawei.agconnect.config.p841a.C12434a;
import com.huawei.agconnect.core.p842a.C12446a;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AGConnectInstance {

    @SuppressLint({"StaticFieldLeak"})
    private static AGConnectInstance INSTANCE;

    public static AGConnectInstance getInstance() {
        return INSTANCE;
    }

    public static synchronized void initialize(Context context) {
        Log.i("AGConnectInstance", "AGConnectInstance#initialize");
        C12434a.initialize(context);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        if (INSTANCE == null) {
            INSTANCE = new C12446a(context);
        }
    }

    public abstract Context getContext();

    public abstract <T> T getService(Class<? super T> cls);
}

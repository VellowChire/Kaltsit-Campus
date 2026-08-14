package com.huawei.agconnect.config;

import android.content.Context;
import com.huawei.agconnect.config.p841a.C12436c;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AGConnectServicesConfig {
    private static final Map<String, AGConnectServicesConfig> INSTANCES = new HashMap();
    private static final Object INSTANCES_LOCK = new Object();

    public static AGConnectServicesConfig fromContext(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return fromContext(context, context.getPackageName());
    }

    public static AGConnectServicesConfig fromContext(Context context, String str) {
        AGConnectServicesConfig c12436c;
        synchronized (INSTANCES_LOCK) {
            try {
                Map<String, AGConnectServicesConfig> map = INSTANCES;
                c12436c = map.get(str);
                if (c12436c == null) {
                    c12436c = new C12436c(context, str);
                    map.put(str, c12436c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c12436c;
    }

    public abstract boolean getBoolean(String str);

    public abstract boolean getBoolean(String str, boolean z);

    public abstract int getInt(String str);

    public abstract int getInt(String str, int i);

    public abstract String getString(String str);

    public abstract String getString(String str, String str2);

    public abstract void overlayWith(LazyInputStream lazyInputStream);

    public abstract void overlayWith(InputStream inputStream);

    public abstract void setParam(String str, String str2);
}

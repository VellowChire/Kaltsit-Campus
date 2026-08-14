package com.huawei.agconnect.config.p841a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.agconnect.AGConnectApp;
import com.huawei.agconnect.AGConnectInstance;
import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.core.p842a.C12446a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.a */
/* JADX INFO: loaded from: classes4.dex */
public class C12434a extends AGConnectApp {

    /* JADX INFO: renamed from: a */
    private static final Map<String, AGConnectApp> f52766a = new HashMap();

    /* JADX INFO: renamed from: b */
    private static final Object f52767b = new Object();

    /* JADX INFO: renamed from: c */
    private static String f52768c;

    /* JADX INFO: renamed from: d */
    private AGConnectServicesConfig f52769d;

    private C12434a(Context context, String str) {
        this.f52769d = AGConnectServicesConfig.fromContext(context, str);
    }

    public static AGConnectApp getInstance() {
        return getInstance(f52768c);
    }

    public static AGConnectApp getInstance(String str) {
        AGConnectApp aGConnectApp;
        synchronized (f52767b) {
            try {
                aGConnectApp = f52766a.get(str);
                if (aGConnectApp == null) {
                    throw new IllegalStateException("you should call AGConnectApp.initialize first");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aGConnectApp;
    }

    public static AGConnectApp initialize(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        String packageName = context.getPackageName();
        f52768c = packageName;
        return initialize(context, packageName);
    }

    public static AGConnectApp initialize(Context context, String str) {
        AGConnectApp aGConnectApp;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName can not be empty");
        }
        synchronized (f52767b) {
            try {
                Map<String, AGConnectApp> map = f52766a;
                aGConnectApp = map.get(str);
                if (aGConnectApp == null) {
                    map.put(str, new C12434a(context, str));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aGConnectApp;
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setApiKey(String str) {
        this.f52769d.setParam("/client/api_key", str);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setClientId(String str) {
        this.f52769d.setParam("/client/client_id", str);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setClientSecret(String str) {
        this.f52769d.setParam("/client/client_secret", str);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setCustomAuthProvider(CustomAuthProvider customAuthProvider) {
        ((C12446a) AGConnectInstance.getInstance()).m56097a(customAuthProvider);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setCustomCredentialsProvider(CustomCredentialsProvider customCredentialsProvider) {
        ((C12446a) AGConnectInstance.getInstance()).m56098a(customCredentialsProvider);
    }

    @Override // com.huawei.agconnect.AGConnectApp
    public void setParam(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("path can not be empty");
        }
        this.f52769d.setParam(str, str2);
    }
}

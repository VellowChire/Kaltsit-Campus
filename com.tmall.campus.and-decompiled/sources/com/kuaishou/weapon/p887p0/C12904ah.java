package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.lang.reflect.Proxy;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ah */
/* JADX INFO: loaded from: classes5.dex */
public class C12904ah {

    /* JADX INFO: renamed from: a */
    private static final String f54173a = "YW5kcm9pZC5hcHAuQWN0aXZpdHlUaHJlYWQ=";

    /* JADX INFO: renamed from: b */
    private final String f54174b = "YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2Vy";

    /* JADX INFO: renamed from: c */
    private final String f54175c = "YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2VyTmF0aXZl";

    /* JADX INFO: renamed from: d */
    private final String f54176d = "YW5kcm9pZC5hcHAuQWN0aXZpdHlUYXNrTWFuYWdlcg==";

    /* JADX INFO: renamed from: e */
    private final String f54177e = "SUFjdGl2aXR5VGFza01hbmFnZXJTaW5nbGV0b24=";

    /* JADX INFO: renamed from: a */
    public JSONObject m58073a() {
        try {
            JSONObject jSONObject = new JSONObject();
            m58070b(jSONObject, 0);
            m58068a(jSONObject, 1);
            m58071c(jSONObject, 2);
            m58072d(jSONObject, 3);
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m58068a(JSONObject jSONObject, int i) {
        Object objM58512a;
        try {
            String str = new String(C12950c.m58372a("YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2Vy".getBytes(), 2));
            new String(C12950c.m58372a("YW5kcm9pZC5hcHAuQWN0aXZpdHlNYW5hZ2VyTmF0aXZl".getBytes(), 2));
            Object objM58513a = C12983df.m58513a(str, "IActivityManagerSingleton");
            if (objM58513a == null || (objM58512a = C12983df.m58512a("android.util.Singleton", objM58513a, "get", new Object[0])) == null) {
                return;
            }
            m58069a(objM58512a, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m58069a(Object obj, JSONObject jSONObject, int i) {
        if (jSONObject != null) {
            try {
                boolean zIsProxyClass = Proxy.isProxyClass(obj.getClass());
                String name = obj.getClass().getName();
                if (zIsProxyClass) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(i);
                    jSONObject.put(sb.toString(), zIsProxyClass ? 1 : 0);
                    jSONObject.put(i + "-c", name);
                } else if (i == 3 && !name.contains("Instrumentation")) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i);
                    jSONObject.put(sb2.toString(), zIsProxyClass ? 1 : 0);
                    jSONObject.put(i + "-c", name);
                }
                return zIsProxyClass;
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m58070b(JSONObject jSONObject, int i) {
        try {
            Object objM58512a = C12983df.m58512a(new String(C12950c.m58372a(f54173a.getBytes(), 2)), (Object) null, "getPackageManager", new Object[0]);
            if (objM58512a != null) {
                m58069a(objM58512a, jSONObject, i);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m58071c(JSONObject jSONObject, int i) {
        Object objM58513a;
        Object objM58512a;
        try {
            if (Build.VERSION.SDK_INT < 29 || (objM58513a = C12983df.m58513a(new String(C12950c.m58372a("YW5kcm9pZC5hcHAuQWN0aXZpdHlUYXNrTWFuYWdlcg==".getBytes(), 2)), new String(C12950c.m58372a("SUFjdGl2aXR5VGFza01hbmFnZXJTaW5nbGV0b24=".getBytes(), 2)))) == null || (objM58512a = C12983df.m58512a("android.util.Singleton", objM58513a, "get", new Object[0])) == null) {
                return;
            }
            m58069a(objM58512a, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private void m58072d(JSONObject jSONObject, int i) {
        Object objM58510a;
        try {
            Object objM58512a = C12983df.m58512a(new String(C12950c.m58372a(f54173a.getBytes(), 2)), (Object) null, "currentActivityThread", new Object[0]);
            if (objM58512a == null || (objM58510a = C12983df.m58510a(objM58512a.getClass(), objM58512a, "mInstrumentation")) == null) {
                return;
            }
            m58069a(objM58510a, jSONObject, i);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58074a(Context context) {
        try {
            JSONObject jSONObject = new JSONObject();
            PackageManager packageManager = context.getPackageManager();
            Object objM58510a = C12983df.m58510a(packageManager.getClass(), packageManager, "mPM");
            if (objM58510a == null) {
                return null;
            }
            if (m58069a(objM58510a, jSONObject, 0)) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}

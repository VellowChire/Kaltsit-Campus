package com.anythink.core.common.p202v;

import android.text.TextUtils;
import com.anythink.core.common.p191u.C5160f;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.v.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5191e {

    /* JADX INFO: renamed from: a */
    private static final String f17657a = "anythink_platform_check";

    /* JADX INFO: renamed from: b */
    private static volatile C5191e f17658b = null;

    /* JADX INFO: renamed from: c */
    private static final String f17659c = "t_b";

    /* JADX INFO: renamed from: d */
    private static final String f17660d = "g_m";

    /* JADX INFO: renamed from: e */
    private static final String f17661e = "t_p";

    /* JADX INFO: renamed from: f */
    private static final String f17662f = "t_ps";

    /* JADX INFO: renamed from: g */
    private static final String f17663g = "p_g";

    /* JADX INFO: renamed from: i */
    private static volatile int f17664i = -1;

    /* JADX INFO: renamed from: h */
    private final JSONObject f17665h = new JSONObject();

    /* JADX INFO: renamed from: a */
    public static C5191e m14450a() {
        if (f17658b == null) {
            synchronized (C5191e.class) {
                try {
                    if (f17658b == null) {
                        f17658b = new C5191e();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17658b;
    }

    private C5191e() {
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0053. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0105  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m14453a(JSONArray jSONArray) {
        byte b;
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (f17664i == -1 || f17664i != jSONArray.length()) {
                        for (int i = 0; i < jSONArray.length(); i++) {
                            JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                            if (jSONObject != null) {
                                String strOptString = jSONObject.optString("network_name");
                                String strOptString2 = jSONObject.optString("network_class");
                                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                                    try {
                                        try {
                                            Class.forName(strOptString2);
                                            this.f17665h.put(strOptString, "");
                                        } catch (Throwable unused) {
                                        }
                                    } catch (ClassNotFoundException unused2) {
                                    }
                                    switch (strOptString.hashCode()) {
                                        case 102037:
                                            b = strOptString.equals(f17660d) ? (byte) 1 : (byte) -1;
                                            if (b == 0) {
                                                Class<?> cls = Class.forName(strOptString2);
                                                Method method = cls.getMethod("getVersion", new Class[0]);
                                                method.setAccessible(true);
                                                String str = (String) method.invoke(cls, new Object[0]);
                                                if (!TextUtils.isEmpty(str)) {
                                                    this.f17665h.put(strOptString, str);
                                                }
                                            } else if (b == 1) {
                                                Class<?> cls2 = Class.forName(strOptString2);
                                                Method method2 = cls2.getMethod("getAdManager", new Class[0]);
                                                method2.setAccessible(true);
                                                Object objInvoke = method2.invoke(cls2, new Object[0]);
                                                if (objInvoke != null) {
                                                    Method method3 = objInvoke.getClass().getMethod("getSDKVersion", new Class[0]);
                                                    method3.setAccessible(true);
                                                    String str2 = (String) method3.invoke(objInvoke, new Object[0]);
                                                    if (!TextUtils.isEmpty(str2)) {
                                                        this.f17665h.put(strOptString, str2);
                                                    }
                                                }
                                            } else if (b == 2) {
                                                Field field = Class.forName(strOptString2).getField("VERSION_NAME");
                                                field.setAccessible(true);
                                                String str3 = (String) field.get(null);
                                                if (!TextUtils.isEmpty(str3)) {
                                                    this.f17665h.put(strOptString, str3);
                                                }
                                            } else if (b == 3) {
                                                Class<?> cls3 = Class.forName(strOptString2);
                                                Method method4 = cls3.getMethod("getSDKVersion", new Class[0]);
                                                method4.setAccessible(true);
                                                String str4 = (String) method4.invoke(cls3, new Object[0]);
                                                if (!TextUtils.isEmpty(str4)) {
                                                    this.f17665h.put(strOptString, str4);
                                                }
                                            }
                                            break;
                                        case 110680:
                                            if (strOptString.equals(f17663g)) {
                                                b = 3;
                                            }
                                            if (b == 0) {
                                            }
                                            break;
                                        case 114519:
                                            if (strOptString.equals(f17659c)) {
                                                b = 0;
                                            }
                                            if (b == 0) {
                                            }
                                            break;
                                        case 3550638:
                                            if (strOptString.equals(f17662f)) {
                                                b = 2;
                                            }
                                            if (b == 0) {
                                            }
                                            break;
                                        default:
                                            if (b == 0) {
                                            }
                                            break;
                                    }
                                }
                            }
                        }
                        if (this.f17665h.length() > 0) {
                            C5160f.m14179b(this.f17665h.toString(), (String) null);
                            f17664i = jSONArray.length();
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m14452a(int i, Map<String, Object> map) {
        try {
            if (this.f17665h.length() > 0) {
                Iterator<String> itKeys = this.f17665h.keys();
                JSONObject jSONObject = new JSONObject();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("version", (String) this.f17665h.get(next));
                    if (next.equals(f17660d) && (i == 46 || i == 15)) {
                        for (Map.Entry<String, Object> entry : map.entrySet()) {
                            jSONObject2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    if (next.equals(f17663g) && i == 92) {
                        for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                            jSONObject2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    jSONObject.put(next, jSONObject2);
                }
                C5160f.m14179b(this.f17665h.toString(), jSONObject.toString());
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m14451a(String str, String str2) throws NoSuchMethodException, ClassNotFoundException {
        byte b;
        try {
            try {
                Class.forName(str2);
                this.f17665h.put(str, "");
            } catch (Throwable unused) {
                return;
            }
        } catch (ClassNotFoundException unused2) {
        }
        switch (str.hashCode()) {
            case 102037:
                b = !str.equals(f17660d) ? (byte) -1 : (byte) 1;
                break;
            case 110680:
                if (str.equals(f17663g)) {
                    b = 3;
                    break;
                }
                break;
            case 114519:
                if (str.equals(f17659c)) {
                    b = 0;
                    break;
                }
                break;
            case 3550638:
                if (str.equals(f17662f)) {
                    b = 2;
                    break;
                }
                break;
            default:
                break;
        }
        if (b == 0) {
            Class<?> cls = Class.forName(str2);
            Method method = cls.getMethod("getVersion", new Class[0]);
            method.setAccessible(true);
            String str3 = (String) method.invoke(cls, new Object[0]);
            if (TextUtils.isEmpty(str3)) {
                return;
            }
            this.f17665h.put(str, str3);
            return;
        }
        if (b == 1) {
            try {
                Class<?> cls2 = Class.forName(str2);
                Method method2 = cls2.getMethod("getAdManager", new Class[0]);
                method2.setAccessible(true);
                Object objInvoke = method2.invoke(cls2, new Object[0]);
                if (objInvoke != null) {
                    Method method3 = objInvoke.getClass().getMethod("getSDKVersion", new Class[0]);
                    method3.setAccessible(true);
                    String str4 = (String) method3.invoke(objInvoke, new Object[0]);
                    if (TextUtils.isEmpty(str4)) {
                        return;
                    }
                    this.f17665h.put(str, str4);
                    return;
                }
                return;
            } catch (Exception unused3) {
                return;
            }
        }
        if (b == 2) {
            try {
                Field field = Class.forName(str2).getField("VERSION_NAME");
                field.setAccessible(true);
                String str5 = (String) field.get(null);
                if (TextUtils.isEmpty(str5)) {
                    return;
                }
                this.f17665h.put(str, str5);
                return;
            } catch (Exception unused4) {
                return;
            }
        }
        if (b != 3) {
            return;
        }
        try {
            Class<?> cls3 = Class.forName(str2);
            Method method4 = cls3.getMethod("getSDKVersion", new Class[0]);
            method4.setAccessible(true);
            String str6 = (String) method4.invoke(cls3, new Object[0]);
            if (TextUtils.isEmpty(str6)) {
                return;
            }
            this.f17665h.put(str, str6);
        } catch (Exception unused5) {
        }
    }
}

package com.ubixnow.ooooo;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: Fixks2PH.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO00O0o implements InvocationHandler {
    private static final String OooO00o = "----PH2 :";
    private static int OooO0O0 = -1;
    private static String OooO0OO;
    private static boolean OooO0Oo;
    private final Object OooO0o0;

    public oO00O0o(Object obj) {
        this.OooO0o0 = obj;
    }

    public static void OooO00o(o0000O o0000o, String str, ClassLoader classLoader) {
        Class<?> cls;
        try {
            oOo00OO0.OooO0OO.put(OooO00o(o0000o.OooO00o.OooO0o0) + "", o0000o.OooO00o.OooO0Oo);
            if (classLoader == null) {
                return;
            }
            if (TextUtils.isEmpty(o0000o.OooO00o.OooOOO0)) {
                OooO0Oo = false;
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(o0000o.OooO00o.OooOOO0).optJSONObject("advCo");
            if (jSONObjectOptJSONObject == null) {
                OooO0Oo = false;
                return;
            }
            String strOptString = jSONObjectOptJSONObject.optString("ks_conf_support_sdk_vers");
            if (TextUtils.isEmpty(strOptString)) {
                OooO0Oo = false;
                return;
            }
            String[] strArrSplit = strOptString.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length <= 0 || TextUtils.isEmpty(str) || !Arrays.asList(strArrSplit).contains(str)) {
                OooO0Oo = false;
                return;
            }
            try {
                OooO0Oo = true;
                if (OooO0O0 > -1) {
                    return;
                }
                OooO0O0 = 0;
                try {
                    cls = Class.forName("com.kwad.sdk.core.a.d", false, classLoader);
                } catch (ClassNotFoundException e) {
                    Class<?> cls2 = Class.forName("com.kwad.sdk.core.kwai.d", false, classLoader);
                    oO00o00O.OooO00o(e);
                    cls = cls2;
                }
                Field[] declaredFields = cls.getDeclaredFields();
                if (declaredFields.length != 1) {
                    return;
                }
                Method method = null;
                Method method2 = null;
                for (Method method3 : cls.getDeclaredMethods()) {
                    if (!"getResponseData".equals(method3.getName()) && !"stub".equals(method3.getName())) {
                        Class<?>[] parameterTypes = method3.getParameterTypes();
                        if (parameterTypes.length == 0) {
                            oO00o00O.OooO0O0(OooO00o, "method static name: " + method3.getName());
                            method = method3;
                        } else if (parameterTypes.length == 1 && parameterTypes[0] == String.class) {
                            oO00o00O.OooO0O0(OooO00o, "method name: " + method3.getName());
                            method2 = method3;
                        }
                    }
                }
                if (method != null) {
                    oO00o00O.OooO0O0(OooO00o, "invoke: " + method.getName());
                    method.setAccessible(true);
                    method.invoke(null, new Object[0]);
                }
                if (method2 != null) {
                    OooO0OO = method2.getName();
                    Field field = declaredFields[0];
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    oO00O0o oo00o0o = new oO00O0o(obj);
                    if (obj != null) {
                        field.set(null, Proxy.newProxyInstance(obj.getClass().getClassLoader(), new Class[]{field.getType()}, oo00o0o));
                        OooO0O0 = 1;
                    } else {
                        OooO0Oo = false;
                        OooO0O0 = -1;
                    }
                }
            } catch (Throwable th) {
                OooO0Oo = false;
                oO00o00O.OooO00o(th);
            }
        } catch (Exception e2) {
            oO00o00O.OooO00o(e2);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
        if (!OooO0Oo) {
            return method.invoke(this.OooO0o0, objArr);
        }
        if (method.getName().equals(OooO0OO)) {
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0(OooO00o, "reqParams:" + objArr[0]);
            }
            if (!((String) objArr[0]).matches("^\\{.*\\}$")) {
                return method.invoke(this.OooO0o0, objArr);
            }
            JSONObject jSONObject = new JSONObject((String) objArr[0]);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("appInfo");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("impInfo");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && jSONObjectOptJSONObject != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
                    String strOptString = jSONObjectOptJSONObject.optString("appId");
                    String strOptString2 = jSONObjectOptJSONObject2.optString("posId");
                    StringBuilder sb = new StringBuilder();
                    sb.append("appId:");
                    sb.append(strOptString);
                    sb.append("  posId:");
                    sb.append(strOptString2);
                    sb.append(" ubix slot map:");
                    HashMap<String, String> map = oOo00OO0.OooO0OO;
                    sb.append(map.toString());
                    oO00o00O.OooO0O0(OooO00o, sb.toString());
                    if (map.containsKey(strOptString2)) {
                        if (Objects.equals(map.get(strOptString2), strOptString)) {
                            oO00o00O.OooO0O0(OooO00o, "rp not did! ");
                        } else {
                            jSONObjectOptJSONObject.put("appId", map.get(strOptString2));
                            objArr[0] = jSONObject.toString();
                            if (oO00o00O.OooO00o) {
                                oO00o00O.OooO0O0(OooO00o, "rp succ! " + objArr[0]);
                            }
                        }
                    }
                }
            }
        }
        return method.invoke(this.OooO0o0, objArr);
    }

    public static long OooO00o(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.length() > 1 && (str.endsWith("L") || str.endsWith("l"))) {
                str = str.substring(0, str.length() - 1);
            }
            return Long.parseLong(str);
        } catch (Exception unused) {
            return -1L;
        }
    }
}

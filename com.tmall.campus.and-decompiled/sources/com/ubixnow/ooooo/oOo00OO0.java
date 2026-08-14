package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.kwad.sdk.core.p1100a.C14538d;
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

/* JADX INFO: compiled from: FixksPH.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOo00OO0 implements InvocationHandler {
    private static final String OooO00o = "----PH :";
    private static int OooO0O0 = -1;
    public static final HashMap<String, String> OooO0OO = new HashMap<>();
    private static String OooO0Oo;
    private static boolean OooO0o0;
    private final Object OooO0o;

    public oOo00OO0(Object obj) {
        this.OooO0o = obj;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 5 */
    public static void OooO00o(o0000O o0000o, String str) {
        try {
            OooO0OO.put(OooO00o(o0000o.OooO00o.OooO0o0) + "", o0000o.OooO00o.OooO0Oo);
            if (TextUtils.isEmpty(o0000o.OooO00o.OooOOO0)) {
                OooO0o0 = false;
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(o0000o.OooO00o.OooOOO0).optJSONObject("advCo");
            if (jSONObjectOptJSONObject == null) {
                OooO0o0 = false;
                return;
            }
            String strOptString = jSONObjectOptJSONObject.optString("ks_conf_support_sdk_vers");
            if (TextUtils.isEmpty(strOptString)) {
                OooO0o0 = false;
                return;
            }
            String[] strArrSplit = strOptString.split(SymbolExpUtil.SYMBOL_COMMA);
            if (strArrSplit.length <= 0 || TextUtils.isEmpty(str) || !Arrays.asList(strArrSplit).contains(str)) {
                OooO0o0 = false;
                return;
            }
            try {
                OooO0o0 = true;
                if (OooO0O0 > -1) {
                    return;
                }
                OooO0O0 = 0;
                Field[] declaredFields = C14538d.class.getDeclaredFields();
                if (declaredFields.length != 1) {
                    return;
                }
                Method method = null;
                Method method2 = null;
                for (Method method3 : C14538d.class.getDeclaredMethods()) {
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
                    OooO0Oo = method2.getName();
                    Field field = declaredFields[0];
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    oOo00OO0 ooo00oo0 = new oOo00OO0(obj);
                    if (obj != null) {
                        field.set(null, Proxy.newProxyInstance(obj.getClass().getClassLoader(), new Class[]{field.getType()}, ooo00oo0));
                        OooO0O0 = 1;
                    } else {
                        OooO0o0 = false;
                        OooO0O0 = -1;
                    }
                }
            } catch (Throwable th) {
                OooO0o0 = false;
                oO00o00O.OooO00o(th);
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        try {
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
        if (!OooO0o0) {
            return method.invoke(this.OooO0o, objArr);
        }
        if (method.getName().equals(OooO0Oo)) {
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0(OooO00o, "reqParams:" + objArr[0]);
            }
            if (!((String) objArr[0]).matches("^\\{.*\\}$")) {
                return method.invoke(this.OooO0o, objArr);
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
                    HashMap<String, String> map = OooO0OO;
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
        return method.invoke(this.OooO0o, objArr);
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

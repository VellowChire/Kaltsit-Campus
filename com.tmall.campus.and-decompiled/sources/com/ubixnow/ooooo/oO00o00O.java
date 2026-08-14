package com.ubixnow.ooooo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p115b.C4541e;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.ubixnow.utils.BaseUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;

/* JADX INFO: compiled from: UMNLog.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO00o00O {
    public static boolean OooO00o = false;
    public static String OooO0O0 = "----ubixdev---- ";
    public static String OooO0OO = "------C: ";
    public static int OooO0Oo = 0;
    private static boolean OooO0o = false;
    public static JSONObject OooO0o0;
    private static boolean OooO0oO;

    public static String OooO00o(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, str);
            jSONObject.put("tag", str2);
            jSONObject.put("message", str3);
        } catch (Exception e) {
            System.err.println("JSONException: " + e.getMessage());
        }
        return jSONObject.toString();
    }

    public static void OooO0O0(String str, String str2, String str3) {
        String strOooO0OO = OooO0OO("f11");
        if (TextUtils.isEmpty(strOooO0OO)) {
            return;
        }
        new o0O0OOO0(OooO00o(str3, str, str2), strOooO0OO).OooO0O0();
    }

    public static String OooO0OO(String str) {
        if (OooO0o0 == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return OooO0o0.getString(str);
        } catch (JSONException e) {
            System.err.println("JSONException: " + e.getMessage());
            return "";
        }
    }

    public static void OooO0Oo(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!OooO0O0()) {
            if (OooO0o) {
                Log.i(OooO0O0, str);
                return;
            }
            return;
        }
        if (OooO0Oo > 0) {
            System.out.println(OooO0O0 + "  :" + str);
        } else {
            Log.i(OooO0O0, str);
        }
        OooO0O0(OooO0O0, str, "i");
    }

    private static boolean OooO0O0() {
        boolean z = (OooO0o0 == null || TextUtils.isEmpty(OooO0OO("a0")) || !oO000o00.OooO00o(OooO0OO("a0")).equals("logopen")) ? false : true;
        OooO00o = z;
        return z;
    }

    public static void OooO0OO(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && OooO0O0()) {
            if (OooO0Oo > 0) {
                System.out.println(str + "  :" + str2);
            } else {
                Log.i(str, str2);
            }
            OooO0O0(str, str2, "i");
        }
    }

    public static void OooO0O0(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2) && OooO0O0()) {
                if (OooO0Oo > 0) {
                    System.out.println(str + "  :" + str2);
                } else {
                    Log.e(str, str2);
                }
                OooO0O0(str, str2, C4541e.f11120a);
            }
        } catch (Exception e) {
            OooO00o(e);
        }
    }

    public static void OooO00o(boolean z) {
        if (!OooO0oO) {
            OooO00o(BaseUtils.getContext());
        }
        OooO0oO = true;
        OooO0o = z;
    }

    public static void OooO0Oo(String str, String str2) {
        try {
            if (OooO00o) {
                if (str2.length() > 1000) {
                    int i = 0;
                    while (i < str2.length()) {
                        int i2 = i + 1000;
                        if (i2 < str2.length()) {
                            Log.i(str, str2.substring(i, i2));
                        } else {
                            Log.i(str, str2.substring(i, str2.length()));
                        }
                        i = i2;
                    }
                    return;
                }
                Log.i(str, str2);
            }
        } catch (Exception e) {
            OooO00o(e);
        }
    }

    public static boolean OooO00o() {
        return (OooO0o0 == null || TextUtils.isEmpty(OooO0OO("a10")) || !oO000o00.OooO00o(OooO0OO("a10")).equals("cropen")) ? false : true;
    }

    public static void OooO00o(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && OooO0O0()) {
            if (OooO0Oo > 0) {
                System.out.println(str + "  :" + str2);
            } else {
                Log.d(str, str2);
            }
            OooO0O0(str, str2, "d");
        }
    }

    public static void OooO0O0(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (OooO0O0()) {
            if (OooO0Oo > 0) {
                System.out.println(OooO0O0 + "  :" + str);
            } else {
                Log.e(OooO0O0, str);
            }
            OooO0O0(OooO0O0, str, C4541e.f11120a);
            return;
        }
        if (OooO0o) {
            Log.e(OooO0O0, str);
        }
    }

    public static void OooO00o(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (OooO0O0()) {
            if (OooO0Oo > 0) {
                System.out.println(OooO0O0 + "  :" + str);
            } else {
                Log.d(OooO0O0, str);
            }
            OooO0O0(OooO0O0, str, "d");
            return;
        }
        if (OooO0o) {
            Log.d(OooO0O0, str);
        }
    }

    public static void OooO00o(Throwable th) {
        try {
            if (OooO0O0()) {
                if (OooO0Oo > 0) {
                    System.out.println(OooO0O0 + "  :" + th.getMessage());
                } else {
                    Log.w(OooO0O0, "", th);
                }
                OooO0O0(OooO0O0, th.getMessage(), C4541e.f11120a);
            }
        } catch (Exception unused) {
        }
    }

    private static void OooO00o(Context context) {
        try {
            OooO00o("log.json", context);
            if (OooO0o0 == null) {
                OooO00o("log1.json", context);
                OooO0Oo++;
            }
        } catch (Throwable th) {
            OooO00o(th);
        }
    }

    private static void OooO00o(String str, Context context) {
        try {
            String strOooO00o = oO00O0o0.OooO00o(str, context);
            if (TextUtils.isEmpty(strOooO00o)) {
                strOooO00o = oO00O0o0.OooO0O0(str);
            }
            if (TextUtils.isEmpty(strOooO00o)) {
                return;
            }
            OooO0o0 = new JSONObject(new JSONTokener(strOooO00o));
        } catch (Throwable th) {
            OooO00o(th);
        }
    }
}

package com.mobile.auth;

import android.content.Context;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import com.unionpay.tsmservice.mini.data.Constant;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class oOo00 {
    private static volatile oOo00 O00000Oo;
    public Context O000000o;
    private ExecutorService O00000o0 = Executors.newSingleThreadExecutor();

    private oOo00() {
    }

    public static oOo00 O000000o() {
        try {
            if (O00000Oo == null) {
                synchronized (oOo00.class) {
                    try {
                        if (O00000Oo == null) {
                            O00000Oo = new oOo00();
                        }
                    } finally {
                    }
                }
            }
            return O00000Oo;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static String O000000o(Context context, String str, String str2) {
        try {
            return OO0OO0o.O000000o(context, str, str2);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void O000000o(int i, OO0O0o0 oO0O0o0, String str) {
        try {
            OOO0OO0.O00000oO("type:" + i + "\nmsg:" + str);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Constant.KEY_RESULT_CODE, 1);
                jSONObject.put("resultMsg", str);
                jSONObject.put("resultData", "");
                jSONObject.put("seq", "");
                oO0O0o0.onResult(jSONObject.toString());
            } catch (Exception unused) {
                OOO0OO0.O00000Oo();
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void O000000o(boolean z) {
        try {
            OOO0OO0.O000000o(z);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static boolean O000000o(Context context) {
        try {
            if (OO0OOOO.O000000o(context)) {
                if (OO0OOOO.O00000o0(context)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static boolean O000000o(Context context, String str, String str2, String str3) {
        try {
            return OO0OO0o.O000000o(context, str, str2, str3);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static String O00000Oo() {
        try {
            return OOO00O0.O00000Oo();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static void O00000Oo(Context context) {
        try {
            OO0OOOO.O00000Oo(context);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static boolean O00000Oo(String str) {
        try {
            if (!str.equalsIgnoreCase("ali.wosms.cn") && !str.equalsIgnoreCase("m.zzx.cnklog.com") && !str.equalsIgnoreCase("msv6.wosms.cn") && !str.equalsIgnoreCase("test.wosms.cn")) {
                OOO00O0.O00000o0 = "msv6.wosms.cn";
                return false;
            }
            OOO00O0.O00000o0 = str;
            return true;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static String O00000o() {
        try {
            String str = OOO00O0.O00000o0;
            if (((str == null || str.length() == 0 || str.trim().length() == 0 || "null".equals(str)) ? Boolean.TRUE : Boolean.FALSE).booleanValue()) {
                OOO00O0.O00000o0 = "msv6.wosms.cn";
            }
            return OOO00O0.O00000o0;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }

    public static boolean O00000o(Context context) {
        try {
            int iO00000Oo = OOO0o00.O00000Oo(context);
            return iO00000Oo == 0 || iO00000Oo == 1;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return false;
        }
    }

    public static String O00000o0() {
        return "phoneinfo";
    }

    public static void O00000o0(Context context) {
        try {
            OO0OOOO.O00000o(context);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static String O00000oO() {
        return "auth.wosms.cn";
    }

    public static void O00000oO(Context context) {
        try {
            OO0OO0o.O000000o(context);
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void O00000oo() {
        try {
            OO0o.O000000o = false;
            OO0o.O00000Oo = false;
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    public static void O0000O0o() {
        try {
            OOO00Oo.O000000o().O00000Oo();
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String O000000o(String str) {
        byte b;
        try {
            if (this.O000000o == null) {
                return "sdk 未初始化, context 为空";
            }
            try {
                String lowerCase = str.toLowerCase();
                switch (lowerCase.hashCode()) {
                    case -903629273:
                        b = !lowerCase.equals("sha256") ? (byte) -1 : (byte) 4;
                        break;
                    case 107902:
                        if (lowerCase.equals("md5")) {
                            b = 2;
                            break;
                        }
                        break;
                    case 3528965:
                        if (lowerCase.equals("sha1")) {
                            b = 3;
                            break;
                        }
                        break;
                    case 93029116:
                        if (lowerCase.equals("appid")) {
                            b = 0;
                            break;
                        }
                        break;
                    case 667683678:
                        if (lowerCase.equals("sdkversion")) {
                            b = 5;
                            break;
                        }
                        break;
                    case 909712337:
                        if (lowerCase.equals("packagename")) {
                            b = 1;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0) {
                    return OOO0oO.O00000o0();
                }
                if (b == 1) {
                    return this.O000000o.getApplicationContext().getPackageName();
                }
                if (b == 2 || b == 3 || b == 4) {
                    Context context = this.O000000o;
                    return OOO0o00.O000000o(context, context.getPackageName(), str.toLowerCase());
                }
                if (b == 5) {
                    return OOO00O0.O00000Oo();
                }
                throw new Exception("no info");
            } catch (Exception e) {
                return "no info:" + e.toString();
            }
        } catch (Throwable th) {
            ExceptionProcessor.processException(th);
            return null;
        }
    }
}

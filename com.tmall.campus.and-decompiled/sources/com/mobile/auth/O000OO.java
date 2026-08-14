package com.mobile.auth;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.mobile.auth.gatewayauth.ExceptionProcessor;
import java.lang.reflect.Method;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class O000OO {
    private static int O000000o(int i) {
        int i2 = -101;
        if (i != -101) {
            i2 = -1;
            if (i != -1) {
                switch (i) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        return 1;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                    case 17:
                        return 2;
                    case 13:
                    case 18:
                    case 19:
                        return 3;
                    default:
                        return i;
                }
            }
        }
        return i2;
    }

    public static NetworkInfo O000000o(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static void O000000o(Context context, long j) {
        try {
            try {
                O00oOooO.O000000o(context, "key_s_p_dm_time", j);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static void O000000o(Context context, String str) {
        try {
            try {
                O00oOooO.O000000o(context, "key_s_p_dm", str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
            }
        }
    }

    public static boolean O00000Oo(Context context) {
        try {
            NetworkInfo networkInfoO000000o = O000000o(context);
            if (networkInfoO000000o != null) {
                return networkInfoO000000o.isAvailable();
            }
            return false;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static boolean O00000o(Context context) {
        if (context == null) {
            return true;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
        } catch (Throwable th) {
            try {
                O000000o.O000000o("NetUtil", "isMobileEnable error ", th);
                return true;
            } catch (Throwable th2) {
                try {
                    ExceptionProcessor.processException(th2);
                    return false;
                } catch (Throwable th3) {
                    ExceptionProcessor.processException(th3);
                    return false;
                }
            }
        }
    }

    public static boolean O00000o0(Context context) {
        try {
            NetworkInfo networkInfoO000000o = O000000o(context);
            if (networkInfoO000000o != null) {
                if (networkInfoO000000o.getType() == 0) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return false;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return false;
            }
        }
    }

    public static String O00000oO(Context context) {
        try {
            int iO0000OoO = O0000OoO(context);
            return iO0000OoO != -101 ? (iO0000OoO == -1 || iO0000OoO == 0) ? "null" : iO0000OoO != 1 ? iO0000OoO != 2 ? iO0000OoO != 3 ? Integer.toString(iO0000OoO) : "4G" : "3G" : "2G" : "WIFI";
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O00000oo(Context context) {
        try {
            String strO00000oO = O00000oO(context);
            if (strO00000oO != null && strO00000oO.equals("WIFI")) {
                if (O00000o(context)) {
                    return "BOTH";
                }
            }
            return strO00000oO;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O0000O0o(Context context) {
        try {
            String strO00000oo = O00000oo(context);
            if (!TextUtils.isEmpty(strO00000oo) && !strO00000oo.equals("null")) {
                if (strO00000oo.equals("2G")) {
                    return "10";
                }
                if (strO00000oo.equals("3G")) {
                    return AgooConstants.ACK_BODY_NULL;
                }
                if (strO00000oo.equals("4G")) {
                    return AgooConstants.ACK_PACK_NULL;
                }
                if (strO00000oo.equals("WIFI")) {
                    return AgooConstants.ACK_FLAG_NULL;
                }
                if (strO00000oo.equals("BOTH")) {
                    return AgooConstants.ACK_PACK_NOBIND;
                }
            }
            return AgooConstants.ACK_PACK_ERROR;
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O0000OOo(Context context) {
        try {
            if (System.currentTimeMillis() - O0000Oo0(context) > C5735bn.f21294e) {
                return "1";
            }
            try {
                return O00oOooO.O00000Oo(context, "key_s_p_dm", "1");
            } catch (Exception e) {
                e.printStackTrace();
                return "1";
            }
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static String O0000Oo(Context context) {
        try {
            String strO0000OOo = O0000OOo(context);
            return (TextUtils.isEmpty(strO0000OOo) || strO0000OOo.equals("1")) ? "https://id6.me/auth/preauth.do" : strO0000OOo.equals("2") ? "https://card.e.189.cn/auth/preauth.do" : "https://id6.me/auth/preauth.do";
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return null;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return null;
            }
        }
    }

    public static long O0000Oo0(Context context) {
        Long lValueOf;
        try {
            try {
                lValueOf = Long.valueOf(O00oOooO.O00000Oo(context, "key_s_p_dm_time", 0L));
            } catch (Exception e) {
                e.printStackTrace();
                lValueOf = null;
            }
            return lValueOf.longValue();
        } catch (Throwable th) {
            try {
                ExceptionProcessor.processException(th);
                return -1L;
            } catch (Throwable th2) {
                ExceptionProcessor.processException(th2);
                return -1L;
            }
        }
    }

    private static int O0000OoO(Context context) {
        int subtype = 0;
        try {
            try {
                NetworkInfo networkInfoO000000o = O000000o(context);
                if (networkInfoO000000o != null && networkInfoO000000o.isAvailable() && networkInfoO000000o.isConnected()) {
                    int type = networkInfoO000000o.getType();
                    if (type == 1) {
                        subtype = -101;
                    } else if (type == 0) {
                        subtype = networkInfoO000000o.getSubtype();
                    }
                } else {
                    subtype = -1;
                }
            } catch (Throwable th) {
                try {
                    ExceptionProcessor.processException(th);
                    return -1;
                } catch (Throwable th2) {
                    ExceptionProcessor.processException(th2);
                    return -1;
                }
            }
        } catch (NullPointerException | Exception e) {
            e.printStackTrace();
        }
        return O000000o(subtype);
    }
}

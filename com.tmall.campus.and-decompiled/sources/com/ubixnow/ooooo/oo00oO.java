package com.ubixnow.ooooo;

import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.Random;

/* JADX INFO: compiled from: SplashHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class oo00oO {
    public static String OooO00o = "@clicktime";
    public static String OooO0O0 = "@data";

    /* JADX INFO: compiled from: SplashHelper.java */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ o000O00O OooO00o;

        public OooO00o(o000O00O o000o00o) {
            this.OooO00o = o000o00o;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String str = this.OooO00o.getBaseAdConfig().OooO00o.OooO0Oo + "_" + this.OooO00o.getBaseAdConfig().OooO00o.OooO0o0 + oo00oO.OooO00o;
                String str2 = this.OooO00o.getBaseAdConfig().OooO00o.OooO0Oo + "_" + this.OooO00o.getBaseAdConfig().OooO00o.OooO0o0 + oo00oO.OooO0O0;
                oO00OOOo.OooO00o(str, System.currentTimeMillis());
                String strOooO0o0 = oO00OOOo.OooO0o0(str2);
                if (TextUtils.isEmpty(strOooO0o0)) {
                    oO00OOOo.OooO00o(str2, o0OO000o.OooO00o() + DinamicConstant.DINAMIC_PREFIX_AT + 1);
                } else {
                    String[] strArrSplit = strOooO0o0.split(DinamicConstant.DINAMIC_PREFIX_AT);
                    if (o0OO000o.OooO00o().equals(strArrSplit[0])) {
                        oO00OOOo.OooO00o(str2, o0OO000o.OooO00o() + DinamicConstant.DINAMIC_PREFIX_AT + (Integer.parseInt(strArrSplit[1]) + 1));
                    } else {
                        oO00OOOo.OooO00o(str2, o0OO000o.OooO00o() + DinamicConstant.DINAMIC_PREFIX_AT + 1);
                    }
                }
            } catch (Exception e) {
                oO00o00O.OooO00o(e);
            }
        }
    }

    public static void OooO00o(o000O00O o000o00o) {
        C23660u.OooO00o(Constants.KEY_CONTROL).OooO0OO(new OooO00o(o000o00o));
    }

    public static int OooO0O0(String str) {
        try {
            String strOooO0o0 = oO00OOOo.OooO0o0(str);
            if (!TextUtils.isEmpty(strOooO0o0)) {
                String[] strArrSplit = strOooO0o0.split(DinamicConstant.DINAMIC_PREFIX_AT);
                if (o0OO000o.OooO00o().equals(strArrSplit[0])) {
                    return Integer.parseInt(strArrSplit[1]);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static boolean OooO0OO(o0OOOO00 o0oooo00, o000O0o o000o0o) {
        if (o000o0o.OooOoOO) {
            String str = o0oooo00.OooO0Oo + "_" + o0oooo00.OooO0o0 + OooO00o;
            String str2 = o0oooo00.OooO0Oo + "_" + o0oooo00.OooO0o0 + OooO0O0;
            if (o000o0o.OooOo0 == 0) {
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e3"));
                if (o000o0o.OooOo0O == 0) {
                    oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e4"));
                    return true;
                }
                if (System.currentTimeMillis() - OooO00o(str) <= o000o0o.OooOo0O * 60000) {
                    oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e5"));
                    return false;
                }
                if (oO00o00O.OooO00o) {
                    String str3 = oO00o00O.OooO0OO;
                    StringBuilder sb = new StringBuilder();
                    sb.append("当前时间：");
                    sb.append(System.currentTimeMillis());
                    sb.append(oO00o00O.OooO0OO("e31"));
                    sb.append(OooO00o(str));
                    sb.append(" 下发的时间间隔:");
                    sb.append(o000o0o.OooOo0O * 60000);
                    sb.append(oO00o00O.OooO0OO("e30"));
                    sb.append(System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000);
                    sb.append(oO00o00O.OooO0OO("e28"));
                    oO00o00O.OooO0O0(str3, sb.toString());
                }
                return true;
            }
            if (o000o0o.OooOo0O == 0) {
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e6"));
                if (OooO0O0(str2) < o000o0o.OooOo0) {
                    oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e7"));
                    return true;
                }
                if (oO00o00O.OooO00o) {
                    oO00o00O.OooO0O0(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e20") + OooO0O0(str2) + oO00o00O.OooO0OO("e21") + o000o0o.OooOo0 + oO00o00O.OooO0OO("e17"));
                }
                return false;
            }
            if (OooO0O0(str2) < o000o0o.OooOo0 && System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000) {
                if (oO00o00O.OooO00o) {
                    String str4 = oO00o00O.OooO0OO;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("当天的点数");
                    sb2.append(OooO0O0(str2));
                    sb2.append("小于");
                    sb2.append(oO00o00O.OooO0OO("e22"));
                    sb2.append(o000o0o.OooOo0);
                    sb2.append(oO00o00O.OooO0OO("e23"));
                    sb2.append(System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000);
                    sb2.append(oO00o00O.OooO0OO("e24"));
                    oO00o00O.OooO0O0(str4, sb2.toString());
                }
                return true;
            }
            oO00o00O.OooO0O0(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e8"));
        }
        return false;
    }

    public static long OooO00o(String str) {
        return oO00OOOo.OooO0Oo(str);
    }

    public static boolean OooO00o(o000O0o o000o0o) {
        try {
            int iNextInt = o000o0o.OooOo00;
            if (iNextInt != o000o0o.OooOOoo) {
                iNextInt = new Random().nextInt(o000o0o.OooOo00 - o000o0o.OooOOoo) + o000o0o.OooOOoo;
            }
            int iNextInt2 = new Random().nextInt(10000);
            boolean z = iNextInt2 <= iNextInt;
            oO00o00O.OooO0O0(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e2") + z + " r 值" + iNextInt2 + " 范围值" + iNextInt);
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean OooO0O0(o0OOOO00 o0oooo00, o000O0o o000o0o) {
        String str = o0oooo00.OooO0Oo + "_" + o0oooo00.OooO0o0 + OooO00o;
        String str2 = o0oooo00.OooO0Oo + "_" + o0oooo00.OooO0o0 + OooO0O0;
        if (o000o0o.OooOoO && OooO00o(o000o0o)) {
            if (o000o0o.OooOo0 == 0) {
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e9"));
                if (o000o0o.OooOo0O == 0) {
                    oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e10"));
                    return true;
                }
                if (System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000) {
                    if (oO00o00O.OooO00o) {
                        String str3 = oO00o00O.OooO0OO;
                        StringBuilder sb = new StringBuilder();
                        sb.append("当前时间：");
                        sb.append(System.currentTimeMillis());
                        sb.append(oO00o00O.OooO0OO("e31"));
                        sb.append(OooO00o(str));
                        sb.append(" 下发的时间间隔:");
                        sb.append(o000o0o.OooOo0O * 60000);
                        sb.append(oO00o00O.OooO0OO("e30"));
                        sb.append(System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000);
                        sb.append(oO00o00O.OooO0OO("e25"));
                        oO00o00O.OooO0O0(str3, sb.toString());
                    }
                    return true;
                }
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e11"));
                return false;
            }
            if (o000o0o.OooOo0O == 0) {
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e12"));
                if (OooO0O0(str2) >= o000o0o.OooOo0) {
                    if (oO00o00O.OooO00o) {
                        oO00o00O.OooO0O0(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e20") + OooO0O0(str2) + oO00o00O.OooO0OO("e21") + o000o0o.OooOo0 + oO00o00O.OooO0OO("e27"));
                    }
                    return false;
                }
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e13"));
                return true;
            }
            if (OooO0O0(str2) < o000o0o.OooOo0 && System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000) {
                if (oO00o00O.OooO00o) {
                    String str4 = oO00o00O.OooO0OO;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("当天的点数");
                    sb2.append(OooO0O0(str2));
                    sb2.append("小于");
                    sb2.append(oO00o00O.OooO0OO("e22"));
                    sb2.append(o000o0o.OooOo0);
                    sb2.append(oO00o00O.OooO0OO("e23"));
                    sb2.append(System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000);
                    sb2.append(oO00o00O.OooO0OO("e26"));
                    oO00o00O.OooO0O0(str4, sb2.toString());
                }
                return true;
            }
            oO00o00O.OooO0O0(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e14"));
        }
        return false;
    }

    public static boolean OooO00o(o0OOOO00 o0oooo00, o000O0o o000o0o) {
        String str = o0oooo00.OooO0Oo + "_" + o0oooo00.OooO0o0 + OooO00o;
        String str2 = o0oooo00.OooO0Oo + "_" + o0oooo00.OooO0o0 + OooO0O0;
        if (o000o0o.OooOoO0 && OooO00o(o000o0o)) {
            if (o000o0o.OooOo0 == 0) {
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e15"));
                if (o000o0o.OooOo0O == 0) {
                    oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e16"));
                    return true;
                }
                if (System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000) {
                    if (oO00o00O.OooO00o) {
                        String str3 = oO00o00O.OooO0OO;
                        StringBuilder sb = new StringBuilder();
                        sb.append("当前时间：");
                        sb.append(System.currentTimeMillis());
                        sb.append(oO00o00O.OooO0OO("e31"));
                        sb.append(OooO00o(str));
                        sb.append(" 下发的时间间隔:");
                        sb.append(o000o0o.OooOo0O * 60000);
                        sb.append(oO00o00O.OooO0OO("e30"));
                        sb.append(System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000);
                        sb.append(oO00o00O.OooO0OO("e28"));
                        oO00o00O.OooO0O0(str3, sb.toString());
                    }
                    return true;
                }
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e17"));
                return false;
            }
            if (o000o0o.OooOo0O == 0) {
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e18"));
                if (OooO0O0(str2) >= o000o0o.OooOo0) {
                    if (oO00o00O.OooO00o) {
                        oO00o00O.OooO0O0(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e20") + OooO0O0(str2) + oO00o00O.OooO0OO("e21") + o000o0o.OooOo0 + oO00o00O.OooO0OO("e17"));
                    }
                    return false;
                }
                oO00o00O.OooO0OO(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e19"));
                return true;
            }
            if (OooO0O0(str2) < o000o0o.OooOo0 && System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000) {
                if (oO00o00O.OooO00o) {
                    String str4 = oO00o00O.OooO0OO;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("当天的点数");
                    sb2.append(OooO0O0(str2));
                    sb2.append("小于");
                    sb2.append(oO00o00O.OooO0OO("e22"));
                    sb2.append(o000o0o.OooOo0);
                    sb2.append(oO00o00O.OooO0OO("e23"));
                    sb2.append(System.currentTimeMillis() - OooO00o(str) > o000o0o.OooOo0O * 60000);
                    sb2.append(oO00o00O.OooO0OO("e28"));
                    oO00o00O.OooO0O0(str4, sb2.toString());
                }
                return true;
            }
            oO00o00O.OooO0O0(oO00o00O.OooO0OO, oO00o00O.OooO0OO("e17"));
        }
        return false;
    }
}

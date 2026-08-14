package com.ubixnow.ooooo;

import android.os.SystemClock;
import android.text.TextUtils;
import com.ubixnow.core.api.UbixDefaultConstants;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;
import java.util.HashMap;

/* JADX INFO: compiled from: StrategyHandler.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0oOo0O0 {
    public static final String OooO00o = "----StrategyCacheHandler";
    public o0OO OooO0O0;

    public o0OO OooO00o(String str) {
        String strOooO0o0 = oO00OOOo.OooO0o0(o0OO000.o000000O.OooOooO + str);
        if (TextUtils.isEmpty(strOooO0o0)) {
            return null;
        }
        try {
            return o0OO.OooO00o(oO00O0oO.OooO00o().OooO00o(strOooO0o0));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void OooO0O0(o000O0 o000o0, o0O0o0 o0o0o0) {
        StringBuilder sb = new StringBuilder();
        sb.append(o0OO000.o000000O.Oooo000);
        sb.append(o000o0.OooO0Oo.OooO00o.slotId);
        boolean z = UbixDefaultConstants.requestStrategyInterval * 60000 < System.currentTimeMillis() - oO00OOOo.OooO0Oo(sb.toString());
        if (!OooO00o(o000o0, o0o0o0) || this.OooO0O0 == null) {
            new o0O0o000(o000o0, o0o0o0).OooO0O0();
            return;
        }
        if (!z) {
            oO00o00O.OooO0O0(OooO00o, "在间隔范围，使用缓存策略，不用更新实时策略");
            o000o0.OooOOO0 = true;
            OooO00o(o000o0, true, o0o0o0);
        } else {
            oO00o00O.OooO0O0(OooO00o, "不在间隔范围内，使用缓存策略，但要更新实时策略");
            o000o0.OooOOO0 = true;
            OooO00o(o000o0, true, o0o0o0);
            new o0O0o000(o000o0, o0o0o0).OooO0O0();
        }
    }

    public void OooO0OO(o000O0 o000o0, o0O0o0 o0o0o0) {
        long jOooO0Oo = oO00OOOo.OooO0Oo(o0OO000.o000000O.Oooo000 + o000o0.OooO0Oo.OooO00o.slotId);
        if (o000o0.OooOOOO == 2) {
            if (UbixDefaultConstants.s2sStrategyInterval * 60000 >= System.currentTimeMillis() - jOooO0Oo) {
                return;
            }
        } else if (UbixDefaultConstants.requestStrategyInterval * 60000 >= System.currentTimeMillis() - jOooO0Oo) {
            return;
        }
        o000o0.OooOOO0 = true;
        new o0O0o000(o000o0, o0o0o0).OooO0O0();
    }

    public void OooO00o(o000O0 o000o0, o0OO o0oo, boolean z, o0O0o0 o0o0o0) {
        o000o0.OooOOOo = o0oo;
        ErrorInfo errorInfoOooO00o = oo0OOoo.OooO00o(o000o0);
        if (errorInfoOooO00o == null) {
            OooO00o(o000o0, z);
            o0o0o0.OooO00o(o000o0);
        } else {
            oO00o00O.OooO0O0("-----Request error:", errorInfoOooO00o.toString());
            OooO00o(o000o0, errorInfoOooO00o, z, o0o0o0);
        }
    }

    public static void OooO0O0(o000O0 o000o0, ErrorInfo errorInfo, boolean z, o0O0o0 o0o0o0) {
        oO00o00O.OooO0O0("------StrategyHandler", "--onParseFail " + errorInfo.toString());
        if (z) {
            OooO00o(o000o0, errorInfo);
            o0o0o0.OooO00o(errorInfo);
        }
    }

    public void OooO00o(o000O0 o000o0, boolean z, o0O0o0 o0o0o0) {
        o000o0.OooOOOo = this.OooO0O0;
        ErrorInfo errorInfoOooO00o = oo0OOoo.OooO00o(o000o0);
        if (errorInfoOooO00o == null) {
            OooO00o(o000o0, z);
            o0o0o0.OooO00o(o000o0);
        } else {
            oO00o00O.OooO0O0("-----Request error:", errorInfoOooO00o.toString());
            OooO00o(o000o0, errorInfoOooO00o, z, o0o0o0);
        }
    }

    public boolean OooO00o(o000O0 o000o0, o0O0o0 o0o0o0) {
        try {
            boolean zBooleanValue = oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0oO + o000o0.OooO0Oo.OooO00o.slotId).booleanValue();
            StringBuilder sb = new StringBuilder();
            sb.append(o0OO000.o000000O.Oooo000);
            sb.append(o000o0.OooO0Oo.OooO00o.slotId);
            boolean z = UbixDefaultConstants.strategyCacheExpireTime * 60000 < System.currentTimeMillis() - oO00OOOo.OooO0Oo(sb.toString());
            String strOooO0o0 = oO00OOOo.OooO0o0(o0OO000.o000000O.OooOooO + o000o0.OooO0Oo.OooO00o.slotId);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(oO00o00O.OooO0OO("i1"));
            sb2.append(z);
            sb2.append(oO00o00O.OooO0OO("i2"));
            sb2.append(!TextUtils.isEmpty(strOooO0o0));
            sb2.append(oO00o00O.OooO0OO("i3"));
            sb2.append(zBooleanValue);
            oO00o00O.OooO0O0(OooO00o, sb2.toString());
            if (zBooleanValue && !z && !TextUtils.isEmpty(strOooO0o0)) {
                this.OooO0O0 = o0OO.OooO00o(oO00O0oO.OooO00o().OooO00o(strOooO0o0));
                oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("i4"));
                o000o0.OooOOo.OooOOo = 1;
                return true;
            }
        } catch (Exception e) {
            oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("i5") + e.getMessage());
            e.printStackTrace();
        }
        o000o0.OooOOo.OooOOo = 2;
        oO00o00O.OooO0O0(OooO00o, oO00o00O.OooO0OO("i9"));
        return false;
    }

    public static void OooO00o(o000O0 o000o0, boolean z) {
        if (z) {
            o000o0.OooOOo.OooOo.OooO0O0 = System.currentTimeMillis();
            if (o000o0.OooO0OO.OooO00o > 0) {
                o000o0.OooOOo.OooO0Oo = o000o0.OooO0OO.OooO00o + "";
            }
            if (o000o0.OooO0OO.OooO0O0 > 0) {
                o000o0.OooOOo.OooO0o = o000o0.OooO0OO.OooO0O0 + "";
            }
            o000o0.OooOOo.OooOo0 = (SystemClock.elapsedRealtime() - o000o0.OooOOo.OooOo.OooO00o) + "";
            if (o000o0.OooO0OO.OooO0OO > 0) {
                o000o0.OooOOo.OooO0o0 = o000o0.OooO0OO.OooO0OO + "";
            }
            o0oOOo.OooO00o(o0O0o.OooOoO, o0oOOo.OooO0OO(o000o0.OooOOo, o0O0o.OooOoOO));
        }
    }

    public static void OooO00o(o000O0 o000o0, ErrorInfo errorInfo, boolean z, o0O0o0 o0o0o0) {
        if (z) {
            errorInfo.platFormCode = errorInfo.code;
            errorInfo.platFormMsg = errorInfo.msg;
            if (oO00o00.OooO00o.FILTER_WFTIMEOUT_IS0.OooO00o().equals(errorInfo.code)) {
                errorInfo.code = o0O0o.OooOooo;
            } else if (oO00o00.OooO00o.FILTER_RENDER_TYPE.OooO00o().equals(errorInfo.code)) {
                errorInfo.code = o0O0o.Oooo0;
            } else if (oO00o00.OooO00o.FILTER_NOCONFIG.OooO00o().equals(errorInfo.code)) {
                errorInfo.code = o0O0o.Oooo000;
            }
            OooO00o(o000o0, errorInfo);
            o0o0o0.OooO00o(errorInfo);
        }
    }

    private static void OooO00o(o000O0 o000o0, ErrorInfo errorInfo) {
        if (o000o0.OooO0Oo != null) {
            if (o000o0.OooO0OO.OooO00o > 0) {
                o000o0.OooOOo.OooO0Oo = o000o0.OooO0OO.OooO00o + "";
            }
            if (o000o0.OooO0OO.OooO0O0 > 0) {
                o000o0.OooOOo.OooO0o = o000o0.OooO0OO.OooO0O0 + "";
            }
        }
        HashMap<String, String> mapOooO0OO = o0oOOo.OooO0OO(o000o0.OooOOo, errorInfo.code, errorInfo.msg);
        mapOooO0OO.put(o0O0o.o000oooo, !TextUtils.isEmpty(errorInfo.platFormCode) ? errorInfo.platFormCode : "0");
        o0oOOo.OooO00o(o0O0o.OooOoo0, mapOooO0OO);
    }
}

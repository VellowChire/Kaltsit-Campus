package com.ubixnow.ooooo;

import com.ubixnow.core.api.UbixDefaultConstants;
import com.ubixnow.core.common.BaseDevConfig;
import com.ubixnow.core.utils.error.ErrorInfo;
import com.ubixnow.ooooo.o000O000;
import com.ubixnow.ooooo.o0OO;
import com.ubixnow.ooooo.o0OO000;
import com.ubixnow.ooooo.oO00o00;

/* JADX INFO: compiled from: RequestAdManager.java */
/* JADX INFO: loaded from: classes8.dex */
public class oo0OOoo {
    public static ErrorInfo OooO00o(o000O0 o000o0) {
        try {
            o0OO o0oo = o000o0.OooOOOo;
            o0OO.OooO00o oooO00o = o0oo.OooO0o0[0];
            o000O000 o000o000 = o000o0.OooO0OO;
            o000o000.OooO00o = oooO00o.OooO0oO;
            o000o000.OooO0O0 = oooO00o.OooOO0;
            o000o000.OooOOoo = o0oo.OooO0oO;
            int i = oooO00o.OooOOoo;
            o000o000.OooOOo = i;
            o000o0.OooOOo.OooOOOo = oooO00o.OooOoO0;
            o0oO0Ooo.OooO0O0 = i;
            o0oO0O0o.OooO00o(i);
            oO00OOOo.OooO0O0(o000o0.OooO0Oo.OooO00o.slotId + o0OO000.o000000O.OooOO0o, o000o0.OooO0OO.OooO00o);
            o000O000 o000o0002 = o000o0.OooO0OO;
            o000o0002.OooO0OO = oooO00o.OooOO0o;
            C23653o0 c23653o0 = o000o0.OooOOo;
            c23653o0.OooOo0O = oooO00o.OooOo0o;
            c23653o0.OooOo0o = oooO00o.OooOoo0;
            o000o0002.OooOO0O = o000o0.OooO0Oo.OooO00o.slotId + o000o0.OooO0OO.OooO0O0 + oooO00o.OooOo0o;
            o000o0.OooO0OO.OooOo0 = (int) Math.max(oooO00o.OooOoOO, 0L);
            oO00OOOo.OooO00o(o0OO000.o000000O.OooOo0 + o000o0.OooO0Oo.OooO00o.slotId, oooO00o.OooOOO0);
            o000o0.OooO0OO.OooOOo0 = o0O00o0.OooO00o(oooO00o.OooOOO0);
            o000O000 o000o0003 = o000o0.OooO0OO;
            o000o0003.OooOOOO = o00O0.OooO00o(o000o0003.OooOOo0);
            o00O0.OooO00o(o000o0, o000o0.OooO0OO.OooOOOO);
            String str = oooO00o.OooOoO;
            if (str != null) {
                o000o0.OooOOo.OooOOoo = str;
            }
            C23653o0 c23653o02 = o000o0.OooOOo;
            o000O000 o000o0004 = o000o0.OooO0OO;
            int i2 = oooO00o.OooOOOO;
            o000o0004.OooOo00 = i2;
            c23653o02.OooOO0 = i2;
            c23653o02.OooOO0O = oooO00o.OooOOOo;
            c23653o02.OooOO0o = oooO00o.OooOOo0;
            c23653o02.OooOOOO = oooO00o.OooOOo;
            oO00OOOo.OooO00o(o0OO000.o000000O.Oooo0oO + o000o0.OooO0Oo.OooO00o.slotId, Boolean.valueOf(oooO00o.OooOo));
            if (oooO00o.OooOO0o > 0) {
                o000o0.OooOOo.OooO0o0 = oooO00o.OooOO0o + "";
            }
            o000O000 o000o0005 = o000o0.OooO0OO;
            o000o0005.OooOOO = oooO00o.OooOOO.OooO0o;
            o000o0005.OooOOO0 = UbixDefaultConstants.cacheLimitTime;
            for (o0OOOO00 o0oooo00 : oooO00o.OooO0Oo) {
                OooO00o(o000o0, o0oooo00);
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0("-----Request mubixAdType:", "服务端返回广告类型: " + oooO00o.OooO0o0 + " 请求广告类型： " + o000o0.OooOOo.OooO0O0);
            }
            String str2 = o000o0.OooO0OO.OooOOOo;
            oO00o00.OooO00o oooO00o2 = oO00o00.OooO00o.FILTER_WFTIMEOUT_IS0;
            if (str2.equals(oooO00o2.OooO00o())) {
                return new ErrorInfo(oooO00o2.OooO00o(), oooO00o2.OooO0O0());
            }
            if (!(oooO00o.OooO0o0 + "").equals(o000o0.OooOOo.OooO0O0)) {
                return new ErrorInfo(o0O0o.Oooo0o, o0O0o.OoooO0);
            }
            if (oooO00o.OooOoO0 != o000o0.OooOOOO) {
                return new ErrorInfo(o0O0o.Oooo, "sdk接入类型不一致");
            }
            if (o000o0.OooO0o > 0) {
                return null;
            }
            String str3 = o000o0.OooO0OO.OooOOOo;
            oO00o00.OooO00o oooO00o3 = oO00o00.OooO00o.FILTER_FREQUENT;
            if (str3.equals(oooO00o3.OooO00o())) {
                return new ErrorInfo(oooO00o3.OooO00o(), oooO00o3.OooO0O0());
            }
            String str4 = o000o0.OooO0OO.OooOOOo;
            oO00o00.OooO00o oooO00o4 = oO00o00.OooO00o.FILTER_RENDER_TYPE;
            if (str4.equals(oooO00o4.OooO00o())) {
                return new ErrorInfo(oooO00o4.OooO00o(), oooO00o4.OooO0O0());
            }
            if (oooO00o.OooO0Oo.length != 0) {
                return new ErrorInfo(o0O0o.Oooo000, oO00o00.ubix_filter_msg);
            }
            oO00o00.OooO00o oooO00o5 = oO00o00.OooO00o.FILTER_NOCONFIG;
            return new ErrorInfo(oooO00o5.OooO00o(), oooO00o5.OooO0O0());
        } catch (Throwable th) {
            return new ErrorInfo(o0O0o.Oooo0OO, oO00o00.ubix_pbparse_error_msg + th.getMessage());
        }
    }

    public static void OooO00o(o000O0 o000o0, o0OOOO00 o0oooo00) {
        BaseDevConfig baseDevConfig = o000o0.OooO0Oo.OooO00o;
        String str = o000o0.OooO00o;
        o000O000 o000o000 = o000o0.OooO0OO;
        o0000O o0000o = new o0000O(o0oooo00, baseDevConfig, str, o000o000.OooO0O0, o000o000.OooO0OO, o0oooo00.OooOOo0, o000o000.OooOOo0);
        o0OO o0oo = o000o0.OooOOOo;
        if (o0oo != null) {
            o0OO.OooO00o[] oooO00oArr = o0oo.OooO0o0;
            if (oooO00oArr.length > 0) {
                o0OO.OooO00o oooO00o = oooO00oArr[0];
                String str2 = oooO00o.OooOo0;
                if (str2 == null) {
                    str2 = "";
                }
                o0000o.OooOO0o = str2;
                String str3 = oooO00o.OooOo0O;
                o0000o.OooOOO0 = str3 != null ? str3 : "";
            }
        }
        if (o0oo != null && o000o0.OooOOOO == 2 && o0oo.OooO0o0[0].OooOoO0 == 2 && o0oooo00.OooOOo0 == 2 && o0oooo00.OooOO0O == 1) {
            o000o0.OooO0OO.OooO0oO.OooO00o.add(o0000o);
            o000o0.OooO++;
            o000o0.OooO0o++;
            return;
        }
        if (o0oo != null && o000o0.OooOOOO == 1 && o0oo.OooO0o0[0].OooOoO0 != 2 && o0oooo00.OooOOo0 != 2 && o0oooo00.OooOO0O == 1) {
            o000o0.OooO0OO.OooO0o.OooO00o.add(o0000o);
            o000o0.OooO0oO++;
            o000o0.OooO0o++;
            return;
        }
        if (o0oo != null && o000o0.OooOOOO == 1 && o0oo.OooO0o0[0].OooOoO0 != 2 && o0oooo00.OooOOo0 != 2 && o0oooo00.OooOO0O == 2) {
            o000o0.OooO0OO.OooO0oo.OooO00o.add(o0000o);
            o000o0.OooO0oo++;
            return;
        }
        if (o0oo == null || o000o0.OooOOOO != 1 || o0oo.OooO0o0[0].OooOoO0 == 2 || o0oooo00.OooOOo0 == 2 || o0oooo00.OooOO0O != 0) {
            return;
        }
        o000O000.OooO00o oooO00o2 = o000o0.OooO0OO.OooO0o0.get(Integer.valueOf(o0oooo00.OooOOO));
        if (o0oooo00.OooOOOo <= 0) {
            o000o0.OooO0OO.OooOOOo = oO00o00.OooO00o.FILTER_WFTIMEOUT_IS0.OooO00o();
            return;
        }
        if (oooO00o2 == null) {
            o000O000.OooO00o oooO00o3 = new o000O000.OooO00o();
            oooO00o3.OooO00o.add(o0000o);
            oooO00o3.OooO0Oo = (int) o0oooo00.OooO;
            oooO00o3.OooO0OO = o0oooo00.OooOOOo;
            o000o0.OooO0OO.OooO0o0.put(Integer.valueOf(o0oooo00.OooOOO), oooO00o3);
        } else {
            oooO00o2.OooO0Oo = Math.max(oooO00o2.OooO0Oo, (int) o0oooo00.OooO);
            oooO00o2.OooO00o.add(o0000o);
        }
        o000o0.OooOO0++;
        o000o0.OooO0o++;
    }
}

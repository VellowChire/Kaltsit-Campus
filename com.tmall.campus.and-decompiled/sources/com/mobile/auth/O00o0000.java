package com.mobile.auth;

import android.os.SystemClock;
import com.ali.user.open.core.util.ParamsConstants;
import com.cmic.sso.sdk.C11513a;
import com.cmic.sso.sdk.C11514b;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.mobile.auth.O00Oo;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.unionpay.tsmservice.mini.data.Constant;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class O00o0000 {
    private static O00o0000 O000000o;

    private O00o0000() {
    }

    public static O00o0000 O000000o() {
        if (O000000o == null) {
            synchronized (O00o0000.class) {
                try {
                    if (O000000o == null) {
                        O000000o = new O00o0000();
                    }
                } finally {
                }
            }
        }
        return O000000o;
    }

    private void O000000o(final O00o00 o00o00, final O00o0 o00o0, final C11513a c11513a) {
        O00OOo0 o00OOo0 = new O00OOo0();
        O00OOOo o00OOOo = new O00OOOo();
        O00O0o o00O0o = new O00O0o();
        o00OOo0.O000000o(o00OOOo);
        o00OOOo.O000000o(o00O0o);
        o00o00.O000000o(SystemClock.elapsedRealtime());
        o00OOo0.O000000o(o00o00, new O0O00oO() { // from class: com.mobile.auth.O00o0000.1
            private void O000000o() {
                if (o00o00.O000000o().contains("uniConfig")) {
                    return;
                }
                OO0oO.O00000o0(c11513a, String.valueOf(SystemClock.elapsedRealtime() - o00o00.O0000OOo()));
            }

            @Override // com.mobile.auth.O0O00oO
            public void O000000o(O00o o00o) {
                O000000o();
                OO0oO.O00000Oo(c11513a, String.valueOf(o00o.O000000o()));
                o00o0.O000000o(String.valueOf(o00o.O000000o()), o00o.O00000Oo(), O00O0Oo0.O000000o(String.valueOf(o00o.O000000o()), o00o.O00000Oo()));
            }

            @Override // com.mobile.auth.O0O00oO
            public void O000000o(ooooooo oooooooVar) {
                try {
                    O000000o();
                    JSONObject jSONObject = new JSONObject(oooooooVar.O00000o0());
                    String string = jSONObject.has("resultcode") ? jSONObject.getString("resultcode") : jSONObject.getString(Constant.KEY_RESULT_CODE);
                    OO0oO.O00000Oo(c11513a, string);
                    o00o0.O000000o(string, jSONObject.optString("desc"), jSONObject);
                } catch (Exception e) {
                    e.printStackTrace();
                    O000000o(O00o.O000000o(102223));
                }
            }
        }, c11513a);
    }

    public void O000000o(C11513a c11513a, O00o0 o00o0) {
        String str;
        O00o00 o00o00;
        String strO000000o;
        int iM55692c = c11513a.m55692c("networktype");
        O00OoOO0 o00OoOO0 = new O00OoOO0();
        o00OoOO0.O00000Oo("1.0");
        o00OoOO0.O00000o0(BuildConfig.CMCC_SDK_VERSION);
        o00OoOO0.O00000o(c11513a.m55689b("appid"));
        o00OoOO0.O00000oO(c11513a.m55689b("operatortype"));
        o00OoOO0.O00000oo(iM55692c + "");
        o00OoOO0.O0000O0o(O0OO0Oo.O000000o());
        o00OoOO0.O0000OOo(O0OO0Oo.O00000Oo());
        o00OoOO0.O0000Oo0(O0OO0Oo.O00000o0());
        o00OoOO0.O0000Oo("0");
        o00OoOO0.O0000OoO(DXMonitorConstant.DX_MONITOR_VERSION);
        o00OoOO0.O0000Ooo(OO0oO.O00000Oo());
        o00OoOO0.O0000o00(O0OOO0.O000000o());
        o00OoOO0.O0000o0O(c11513a.m55689b("apppackage"));
        o00OoOO0.O0000o0o(c11513a.m55689b("appsign"));
        o00OoOO0.O000000o(O0OO0O.O00000Oo("AID", ""));
        if (c11513a.m55692c("logintype") == 3 || c11513a.m55691b("isRisk", false)) {
            str = "pre";
        } else {
            o00OoOO0.O0000ooO(c11513a.m55689b("userCapaid"));
            o00OoOO0.O0000ooO(c11513a.m55692c("logintype") == 1 ? BasicPushStatus.SUCCESS_CODE : "50");
            str = "authz";
        }
        o00OoOO0.O0000oO(str);
        OO0oO.O000000o(c11513a, "scripAndTokenForHttps");
        O000o o000oM55688b = c11513a.m55688b();
        if (c11513a.m55691b("isCacheScrip", false) || c11513a.m55691b("isGotScrip", false)) {
            o00OoOO0.O0000oo(c11513a.m55689b("phonescrip"));
            o00OoOO0.O0000o0(o00OoOO0.O0000oo0(c11513a.m55689b("appkey")));
            o00o00 = new O00o00("https://" + o000oM55688b.O000000o() + "/unisdk/rs/scripAndTokenForHttps", o00OoOO0, "POST", c11513a.m55689b(ParamsConstants.Key.PARAM_TRACE_ID));
            o00o00.O000000o("defendEOF", "0");
        } else {
            O00Oo0o0 o00Oo0o0 = new O00Oo0o0();
            o00Oo0o0.O000000o(c11513a.m55685a(C11514b.a.f52460a));
            o00Oo0o0.O00000Oo(c11513a.m55685a(C11514b.a.f52461b));
            o00Oo0o0.O000000o(o00OoOO0);
            o00Oo0o0.O000000o(false);
            c11513a.m55683a("isCloseIpv4", o000oM55688b.O0000OOo());
            c11513a.m55683a("isCloseIpv6", o000oM55688b.O0000Oo0());
            String str2 = "https://" + o000oM55688b.O00000Oo() + "/unisdk/rs/scripAndTokenForHttps";
            if (c11513a.m55691b("use2048PublicKey", false)) {
                O0O0O.O000000o("BaseRequest", "使用2对应的编码");
                o00Oo0o0.O00000Oo("2");
                strO000000o = O0OoOo.O000000o().O00000Oo(c11513a.m55685a(C11514b.a.f52460a));
            } else {
                strO000000o = O0OoOo.O000000o().O000000o(c11513a.m55685a(C11514b.a.f52460a));
            }
            o00Oo0o0.O00000o0(strO000000o);
            o00o00 = new O00o000(str2, o00Oo0o0, "POST", c11513a.m55689b(ParamsConstants.Key.PARAM_TRACE_ID));
            o00o00.O000000o("defendEOF", "1");
            if (iM55692c == 3) {
                o00o00.O000000o(true);
                c11513a.m55683a("doNetworkSwitch", true);
            } else {
                o00o00.O000000o(false);
                c11513a.m55683a("doNetworkSwitch", false);
            }
        }
        o00o00.O000000o("interfaceVersion", DXMonitorConstant.DX_MONITOR_VERSION);
        O000000o(o00o00, o00o0, c11513a);
    }

    public void O000000o(JSONObject jSONObject, C11513a c11513a, O00o0 o00o0) {
        O00Oo o00Oo = new O00Oo();
        O00Oo.O000000o o000000o = new O00Oo.O000000o();
        O00Oo.O00000Oo o00000Oo = new O00Oo.O00000Oo();
        o00000Oo.O00000oO(OO0oO.O00000Oo());
        o00000Oo.O00000oo(O0OOO0.O000000o());
        o00000Oo.O00000Oo("2.0");
        o00000Oo.O00000o0(c11513a.m55690b("appid", ""));
        o00000Oo.O00000o(o00000Oo.O0000oo0(""));
        o000000o.O000000o(jSONObject);
        o00Oo.O000000o(o000000o);
        o00Oo.O000000o(o00000Oo);
        O000000o(new O00o00("https://" + c11513a.m55688b().O00000o() + "/log/logReport", o00Oo, "POST", c11513a.m55689b(ParamsConstants.Key.PARAM_TRACE_ID)), o00o0, c11513a);
    }

    public void O000000o(boolean z, C11513a c11513a, O00o0 o00o0) {
        O00Oo00o o00Oo00o = new O00Oo00o();
        o00Oo00o.O00000Oo("1.0");
        o00Oo00o.O00000o0(MUSConfig.ANDROID);
        o00Oo00o.O00000o(O0OO0O.O00000Oo("AID", ""));
        o00Oo00o.O00000oO(z ? "1" : "0");
        o00Oo00o.O00000oo(BuildConfig.CMCC_SDK_VERSION);
        o00Oo00o.O0000O0o(c11513a.m55689b("appid"));
        o00Oo00o.O0000OOo(o00Oo00o.O0000oo0("iYm0HAnkxQtpvN44"));
        O000000o(new O00o00("https://" + c11513a.m55688b().O00000o0() + "/client/uniConfig", o00Oo00o, "POST", c11513a.m55689b(ParamsConstants.Key.PARAM_TRACE_ID)), o00o0, c11513a);
    }
}

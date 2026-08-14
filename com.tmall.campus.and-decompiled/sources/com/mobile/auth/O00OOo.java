package com.mobile.auth;

import android.text.TextUtils;
import com.cmic.sso.sdk.C11513a;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class O00OOo {
    private String O000000o;
    private String O00000Oo;

    private O00o00 O000000o(String str, String str2, String str3, O00OoO0o o00OoO0o) {
        O00o00 o00o00 = new O00o00(str, o00OoO0o, str3, str2);
        if (str3.equals("GET")) {
            o00o00.O000000o("Content-Type", "application/x-www-form-urlencoded");
        }
        return o00o00;
    }

    public O00o00 O000000o(O00o00 o00o00, ooooooo oooooooVar, C11513a c11513a) {
        List<String> list;
        Map<String, List<String>> mapO00000Oo = oooooooVar.O00000Oo();
        if (TextUtils.isEmpty(this.O000000o) && (list = mapO00000Oo.get("pplocation")) != null && list.size() > 0) {
            this.O000000o = list.get(0);
        }
        OO0oO.O00000Oo(c11513a, String.valueOf(oooooooVar.O000000o()));
        List<String> list2 = mapO00000Oo.get("Location");
        if (list2 == null || list2.isEmpty()) {
            list2 = mapO00000Oo.get("Location".toLowerCase());
        }
        if (list2 != null && list2.size() > 0) {
            String str = list2.get(0);
            this.O00000Oo = str;
            if (!TextUtils.isEmpty(str)) {
                String strM55690b = c11513a.m55690b("operatortype", "0");
                OO0oO.O000000o(c11513a, "2".equals(strM55690b) ? "getUnicomMobile" : "3".equals(strM55690b) ? "getTelecomMobile" : "NONE");
            }
        }
        O0O0O.O00000Oo("Location", this.O00000Oo);
        O00o00 o00o00O000000o = O000000o(this.O00000Oo, o00o00.O00000oo(), "GET", new O00Oo0(o00o00.O0000Oo().O000000o()));
        o00o00O000000o.O000000o(o00o00.O0000O0o());
        return o00o00O000000o;
    }

    public String O000000o() {
        return this.O000000o;
    }

    public O00o00 O00000Oo(O00o00 o00o00, ooooooo oooooooVar, C11513a c11513a) {
        String strM55690b = c11513a.m55690b("operatortype", "0");
        OO0oO.O000000o(c11513a, "2".equals(strM55690b) ? "getNewUnicomPhoneNumberNotify" : "3".equals(strM55690b) ? "getNewTelecomPhoneNumberNotify" : "NONE");
        OO0oO.O00000Oo(c11513a, String.valueOf(oooooooVar.O000000o()));
        O00Oo0OO o00Oo0OO = new O00Oo0OO(o00o00.O0000Oo().O000000o(), "1.0", oooooooVar.O00000o0());
        o00Oo0OO.O00000o0(c11513a.m55689b("userCapaid"));
        if (c11513a.m55692c("logintype") == 3 || c11513a.m55691b("isRisk", false)) {
            o00Oo0OO.O00000Oo("pre");
        } else {
            o00Oo0OO.O00000Oo("authz");
        }
        O00o00 o00o00O000000o = O000000o(this.O000000o, o00o00.O00000oo(), "POST", o00Oo0OO);
        o00o00O000000o.O000000o(o00o00.O0000O0o());
        this.O000000o = null;
        return o00o00O000000o;
    }
}

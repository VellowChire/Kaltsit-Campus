package com.mobile.auth;

import com.cmic.sso.sdk.C11513a;

/* JADX INFO: loaded from: classes5.dex */
public class O00o000 extends O00o00 {
    private final O00Oo0o0 O00000Oo;
    private boolean O00000o0;

    public O00o000(String str, O00Oo0o0 o00Oo0o0, String str2, String str3) {
        super(str, o00Oo0o0, str2, str3);
        this.O00000o0 = false;
        this.O00000Oo = o00Oo0o0;
    }

    public void O000000o(C11513a c11513a) {
        String[] strArrO000000o;
        O00Oo00 o00Oo00O00000o0 = this.O00000Oo.O00000o0();
        o00Oo00O00000o0.O0000oOo(c11513a.m55689b("socketip"));
        O0O0O.O00000Oo("GetPrePhonescripParam", "socket socketip = " + c11513a.m55689b("socketip"));
        if (!this.O00000o0) {
            if (c11513a.m55691b("isCloseIpv4", false)) {
                strArrO000000o = null;
            } else {
                strArrO000000o = O0OOO0O.O000000o(true);
                o00Oo00O00000o0.O0000o(strArrO000000o[0]);
            }
            if (!c11513a.m55691b("isCloseIpv6", false)) {
                if (strArrO000000o == null) {
                    strArrO000000o = O0OOO0O.O000000o(true);
                }
                o00Oo00O00000o0.O0000oO0(strArrO000000o[1]);
            }
            this.O00000o0 = true;
        }
        o00Oo00O00000o0.O0000o0(o00Oo00O00000o0.O0000oo0(c11513a.m55689b("appkey")));
        this.O00000Oo.O000000o(o00Oo00O00000o0);
        this.O00000Oo.O000000o(true);
        this.O000000o = this.O00000Oo.O00000Oo().toString();
    }
}

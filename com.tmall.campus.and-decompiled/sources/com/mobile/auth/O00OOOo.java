package com.mobile.auth;

import android.text.TextUtils;
import com.cmic.sso.sdk.C11513a;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes5.dex */
public class O00OOOo implements O00OO0O {
    private O00OO0O O000000o;
    private O0O00oO O00000Oo;
    private final O00OOo O00000o0 = new O00OOo();

    public void O000000o(O00OO0O o00oo0o) {
        this.O000000o = o00oo0o;
    }

    @Override // com.mobile.auth.O00OO0O
    public void O000000o(O00o00 o00o00, O0O00oO o0O00oO, C11513a c11513a) {
        O00000Oo(o00o00, o0O00oO, c11513a);
    }

    public void O00000Oo(final O00o00 o00o00, final O0O00oO o0O00oO, final C11513a c11513a) {
        if (this.O000000o != null) {
            O0O00oO o0O00oO2 = new O0O00oO() { // from class: com.mobile.auth.O00OOOo.1
                @Override // com.mobile.auth.O0O00oO
                public void O000000o(O00o o00o) {
                    if (!o00o00.O0000Oo0()) {
                        o0O00oO.O000000o(o00o);
                        return;
                    }
                    O0O0O.O000000o("RetryAndRedirectInterceptor", ResponseProtocolType.RETRY + o00o00.O000000o());
                    O00OOOo.this.O00000Oo(o00o00, o0O00oO, c11513a);
                }

                @Override // com.mobile.auth.O0O00oO
                public void O000000o(ooooooo oooooooVar) {
                    O00o00 o00o00O00000Oo;
                    if (oooooooVar.O00000o()) {
                        o00o00O00000Oo = O00OOOo.this.O00000o0.O000000o(o00o00, oooooooVar, c11513a);
                    } else {
                        if (TextUtils.isEmpty(O00OOOo.this.O00000o0.O000000o())) {
                            o0O00oO.O000000o(oooooooVar);
                            return;
                        }
                        o00o00O00000Oo = O00OOOo.this.O00000o0.O00000Oo(o00o00, oooooooVar, c11513a);
                    }
                    O00OOOo.this.O00000Oo(o00o00O00000Oo, o0O00oO, c11513a);
                }
            };
            this.O00000Oo = o0O00oO2;
            this.O000000o.O000000o(o00o00, o0O00oO2, c11513a);
        }
    }
}

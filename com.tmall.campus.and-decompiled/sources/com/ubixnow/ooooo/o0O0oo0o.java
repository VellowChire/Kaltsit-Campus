package com.ubixnow.ooooo;

import com.ubixnow.ooooo.AbstractC23650m;
import com.ubixnow.ooooo.o0oO0O0o;

/* JADX INFO: compiled from: MaterialRealtimeProcessor.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O0oo0o extends AbstractC23650m {
    private o0OOo000 OooO0OO;
    private o0oO0O0o.OooO0O0 OooO0Oo;

    public o0O0oo0o(o0OOo000 o0ooo000, o0oO0O0o.OooO0O0 oooO0O0) {
        this.OooO0OO = o0ooo000;
        this.OooO0Oo = oooO0O0;
    }

    @Override // com.ubixnow.ooooo.AbstractC23650m
    public AbstractC23651n OooO00o() {
        return new o0O0O0Oo(this.OooO0OO);
    }

    @Override // com.ubixnow.ooooo.AbstractC23650m
    public AbstractC23650m.OooO0O0 OooO0OO() {
        return AbstractC23650m.OooO0O0.REQUESTAD;
    }

    @Override // com.ubixnow.ooooo.InterfaceC23656q
    public void OooO00o(C23655p c23655p) throws Exception {
        o0o0000 o0o0000VarOooO00o = o0o0000.OooO00o(o0OO000o.OooO00o(c23655p.OooO0Oo()));
        if (o0o0000VarOooO00o != null) {
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0("------MaterialWlistProcessor", oO000Oo0.OooO0OO(o0o0000VarOooO00o));
            }
            this.OooO0Oo.onResponse(o0o0000VarOooO00o.OooO0OO);
        } else {
            this.OooO0Oo.onFail(-1, "");
            oO00o00O.OooO0O0("------MaterialWlistProcessor", "onDataReceived 失败");
            OooO00o(new oO0OOO00(oO00o00.ubix_pbparse_error, oO00o00.ubix_pbparse_error_msg));
        }
    }

    @Override // com.ubixnow.ooooo.InterfaceC23656q
    public void OooO00o(oO0OOO00 oo0ooo00) {
        oO00o00O.OooO0O0("------MaterialWlistProcessor", "onErrorReceived 失败" + oo0ooo00.msg);
        this.OooO0Oo.onFail(-1, oo0ooo00.msg);
    }
}

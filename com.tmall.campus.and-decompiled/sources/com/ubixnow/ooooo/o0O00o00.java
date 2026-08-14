package com.ubixnow.ooooo;

import com.ubixnow.core.api.UMNAdConfig;
import com.ubixnow.ooooo.AbstractC23650m;
import com.ubixnow.ooooo.o0OO000;

/* JADX INFO: compiled from: InitProcessor.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O00o00 extends AbstractC23650m {
    public static long OooO0OO;
    private final UMNAdConfig OooO0Oo;

    public o0O00o00(UMNAdConfig uMNAdConfig) {
        this.OooO0Oo = uMNAdConfig;
        OooO0OO = System.currentTimeMillis();
    }

    private void OooO0O0(C23655p c23655p) {
        try {
            oO0OOo0o oo0ooo0oOooO00o = oO0OOo0o.OooO00o(o0OO000o.OooO00o(c23655p.OooO0Oo()));
            o0OO000.o000oOoO.OooO00o = oo0ooo0oOooO00o.Oooo00O;
            if (oo0ooo0oOooO00o.OooOoo != 0) {
                o0oOOo.OooO00o(o0O0o.OooO0oO, o0oOOo.OooO00o(o0O0o.OooOO0O, "初始化网络失败", oo0ooo0oOooO00o.OooOoo + ""));
                oO00o00O.OooO0O0("初始化网络失败");
                return;
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0OO("-----InitProcessor", oO00O0oO.OooO0O0().OooO0O0(oO0o0o.OooO00o(oo0ooo0oOooO00o)));
            }
            o000O0o.OooO00o(oo0ooo0oOooO00o.OooOooO);
            oO00OOOo.OooO00o(String.format(o0OO000.o000000O.OooO00o, this.OooO0Oo.appId), oO00O0oO.OooO0O0().OooO0O0(oO0o0o.OooO00o(oo0ooo0oOooO00o)));
            o0oO0Ooo.OooO00o = oo0ooo0oOooO00o;
            o0oO0Ooo.OooO0O0();
        } catch (Exception e) {
            o0oOOo.OooO00o(o0O0o.OooO0oO, o0oOOo.OooO00o(o0O0o.OooO, e.getMessage(), ""));
            oO00o00O.OooO00o(e);
        }
    }

    @Override // com.ubixnow.ooooo.AbstractC23650m
    public AbstractC23651n OooO00o() {
        return new o0O00OOO(this.OooO0Oo);
    }

    @Override // com.ubixnow.ooooo.AbstractC23650m
    public AbstractC23650m.OooO0O0 OooO0OO() {
        return AbstractC23650m.OooO0O0.INIT;
    }

    @Override // com.ubixnow.ooooo.InterfaceC23656q
    public void OooO00o(C23655p c23655p) throws Exception {
        if (c23655p != null && c23655p.OooO0O0() == 200) {
            OooO0O0(c23655p);
            return;
        }
        o0oOOo.OooO00o(o0O0o.OooO0oO, o0oOOo.OooO00o(o0O0o.OooOO0, "http code: " + c23655p.OooO0O0(), c23655p.OooO0O0() + ""));
    }

    @Override // com.ubixnow.ooooo.InterfaceC23656q
    public void OooO00o(oO0OOO00 oo0ooo00) {
        oO00o00O.OooO0O0(oo0ooo00.toString());
        o0oOOo.OooO00o(o0O0o.OooO0oO, o0oOOo.OooO00o(o0O0o.OooO0oo, oO00o00.networkErrorMsg, oo0ooo00.code));
    }
}

package com.ubixnow.ooooo;

import com.ubixnow.ooooo.AbstractC23650m;
import com.ubixnow.utils.BaseUtils;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: MaterialWlistProcessor.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O0O0o0 extends AbstractC23650m {

    /* JADX INFO: compiled from: MaterialWlistProcessor.java */
    public class OooO00o implements Runnable {
        public final /* synthetic */ o0oo0000 OooO00o;

        public OooO00o(o0oo0000 o0oo0000Var) {
            this.OooO00o = o0oo0000Var;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                Map<String, Integer> map = this.OooO00o.OooO0Oo;
                if (map != null) {
                    o0oO0O0o.OooO0Oo = new ConcurrentHashMap<>(map);
                    if (BaseUtils.getExternalDir() != null) {
                        oO00O0o0.OooO00o(BaseUtils.getExternalDir().getPath() + File.separator + o0oO0O0o.OooO0O0, o0oO0O0o.OooO0O0, o0oO0O0o.OooO0Oo);
                    }
                } else {
                    o0O0O0o0.this.OooO00o(new oO0OOO00(oO00o00.ubix_pbparse_error, oO00o00.ubix_pbparse_error_msg));
                }
            } catch (Exception e) {
                oO00o00O.OooO0O0("------MaterialWlistProcessor", "onDataReceived Exception " + e.getMessage());
            }
        }
    }

    @Override // com.ubixnow.ooooo.AbstractC23650m
    public AbstractC23651n OooO00o() {
        return new o0O0OO0();
    }

    @Override // com.ubixnow.ooooo.AbstractC23650m
    public AbstractC23650m.OooO0O0 OooO0OO() {
        return AbstractC23650m.OooO0O0.REQUESTAD;
    }

    @Override // com.ubixnow.ooooo.InterfaceC23656q
    public void OooO00o(C23655p c23655p) throws Exception {
        o0oo0000 o0oo0000VarOooO00o = o0oo0000.OooO00o(o0OO000o.OooO00o(c23655p.OooO0Oo()));
        if (o0oo0000VarOooO00o == null) {
            oO00o00O.OooO0O0("------MaterialWlistProcessor", "onDataReceived 失败");
            OooO00o(new oO0OOO00(oO00o00.ubix_pbparse_error, oO00o00.ubix_pbparse_error_msg));
            return;
        }
        if (oO00o00O.OooO00o) {
            oO00o00O.OooO0O0("------MaterialWlistProcessor", "onDataReceived 000 " + oO000Oo0.OooO0OO(o0oo0000VarOooO00o));
        }
        if (o0oo0000VarOooO00o.OooO0OO != 0 || o0oo0000VarOooO00o.OooO0Oo == null) {
            return;
        }
        C23660u.OooO00o().OooO0OO(new OooO00o(o0oo0000VarOooO00o));
    }

    @Override // com.ubixnow.ooooo.InterfaceC23656q
    public void OooO00o(oO0OOO00 oo0ooo00) {
        oO00o00O.OooO0O0("------MaterialWlistProcessor", "onErrorReceived 失败" + oo0ooo00.msg);
    }
}

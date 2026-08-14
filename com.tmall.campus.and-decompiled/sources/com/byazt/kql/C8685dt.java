package com.byazt.kql;

import com.byazt.p649se.AbstractC9903lg;
import com.byazt.p649se.AbstractC9909z;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p744wk.InterfaceC10459a;
import com.byazt.qrv.C9656dt;
import com.byazt.qrv.C9658mj;

/* JADX INFO: renamed from: com.byazt.kql.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 576, 71})
public class C8685dt {

    /* JADX INFO: renamed from: a */
    public C9656dt f38466a;

    /* JADX INFO: renamed from: vf */
    public C9658mj f38467vf;

    public C8685dt(C9658mj c9658mj) {
        this.f38467vf = c9658mj;
    }

    public C8685dt(C9656dt c9656dt) {
        this.f38466a = c9656dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m40255vf(int i, String str) {
        C9658mj c9658mj = this.f38467vf;
        if (c9658mj != null) {
            c9658mj.mo36139vf(i, str);
        }
        C9656dt c9656dt = this.f38466a;
        if (c9656dt != null) {
            c9656dt.mo39309vf(i, str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40256vf(Object obj) {
        C9658mj c9658mj = this.f38467vf;
        if (c9658mj != null && (obj instanceof AbstractC9903lg)) {
            c9658mj.mo36140vf((AbstractC9903lg) obj);
        }
        C9656dt c9656dt = this.f38466a;
        if (c9656dt == null || !(obj instanceof AbstractC9909z)) {
            return;
        }
        c9656dt.mo39310vf((AbstractC9909z) obj);
    }

    /* JADX INFO: renamed from: a */
    public void m40253a(Object obj) {
        C9658mj c9658mj = this.f38467vf;
        if (c9658mj != null && (obj instanceof AbstractC9903lg)) {
            c9658mj.mo36138vf();
            this.f38467vf.mo36137a((AbstractC9903lg) obj);
        }
        C9656dt c9656dt = this.f38466a;
        if (c9656dt == null || !(obj instanceof AbstractC9909z)) {
            return;
        }
        c9656dt.mo39308vf();
        this.f38466a.mo39307a((AbstractC9909z) obj);
    }

    /* JADX INFO: renamed from: vf */
    public long m40254vf() {
        Object obj = this.f38467vf;
        if (obj != null) {
            return obj instanceof InterfaceC10459a ? ((InterfaceC10459a) obj).mo51053a() : System.currentTimeMillis();
        }
        Object obj2 = this.f38466a;
        if (obj2 != null) {
            return obj2 instanceof InterfaceC10459a ? ((InterfaceC10459a) obj2).mo51053a() : System.currentTimeMillis();
        }
        return 0L;
    }
}

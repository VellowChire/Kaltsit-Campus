package com.byazt.p794yq;

import com.byazt.p312cu.InterfaceC7428a;
import com.byazt.p312cu.InterfaceC7430i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.C10339t;

/* JADX INFO: renamed from: com.byazt.yq.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, 88})
public class C10942fo implements InterfaceC7428a {

    /* JADX INFO: renamed from: vf */
    public C10339t f49824vf;

    public C10942fo(C10339t c10339t) {
        this.f49824vf = c10339t;
    }

    @Override // com.byazt.p312cu.InterfaceC7428a
    /* JADX INFO: renamed from: vf */
    public void mo31329vf(String str) {
        C10339t c10339t = this.f49824vf;
        if (c10339t != null) {
            c10339t.m50510vf(str);
        }
    }

    @Override // com.byazt.p312cu.InterfaceC7428a
    /* JADX INFO: renamed from: vf */
    public void mo31330vf(String str, String str2) {
        C10339t c10339t = this.f49824vf;
        if (c10339t != null) {
            c10339t.m50504a(str, str2);
        }
    }

    @Override // com.byazt.p312cu.InterfaceC7428a
    /* JADX INFO: renamed from: vf */
    public InterfaceC7430i mo31328vf() {
        C10339t c10339t = this.f49824vf;
        if (c10339t == null) {
            return null;
        }
        return new C10953z(c10339t.mo50499vf());
    }
}

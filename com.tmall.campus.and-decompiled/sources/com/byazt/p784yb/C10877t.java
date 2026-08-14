package com.byazt.p784yb;

import com.byazt.p356et.C7703w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p734w.C10395vf;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.yb.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2121, 15})
public class C10877t implements InterfaceC10876a {

    /* JADX INFO: renamed from: a */
    public final C10395vf f49457a;

    /* JADX INFO: renamed from: vf */
    public final InputStream f49458vf;

    @Override // com.byazt.p784yb.InterfaceC10876a
    /* JADX INFO: renamed from: vf */
    public void mo53061vf(C10395vf c10395vf) {
    }

    public C10877t(InputStream inputStream, int i) {
        this.f49458vf = inputStream;
        this.f49457a = new C10395vf(i);
    }

    @Override // com.byazt.p784yb.InterfaceC10876a
    /* JADX INFO: renamed from: vf */
    public C10395vf mo53060vf() throws IOException {
        C10395vf c10395vf = this.f49457a;
        c10395vf.f47223t = this.f49458vf.read(c10395vf.f47224vf);
        return this.f49457a;
    }

    @Override // com.byazt.p784yb.InterfaceC10876a
    /* JADX INFO: renamed from: a */
    public void mo53059a() {
        C7703w.m33547vf(this.f49458vf);
    }
}

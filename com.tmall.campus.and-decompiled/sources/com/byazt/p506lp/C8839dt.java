package com.byazt.p506lp;

import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.InterfaceC8245i;
import com.byazt.p430ib.InterfaceC8262w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.lp.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1475, 71})
public class C8839dt implements InterfaceC7889a {

    /* JADX INFO: renamed from: vf */
    public InterfaceC8245i f39204vf;

    public C8839dt(InterfaceC8245i interfaceC8245i) {
        this.f39204vf = interfaceC8245i;
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: vf */
    public AbstractC7894h mo34893vf() {
        return new C8847y(this.f39204vf.mo37447vf());
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: a */
    public AbstractC7901qa mo34890a() throws IOException {
        return new C8841g(this.f39204vf.mo37443a());
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: vf */
    public void mo34894vf(final InterfaceC7902t interfaceC7902t) {
        this.f39204vf.mo37448vf(new InterfaceC8262w() { // from class: com.byazt.lp.dt.1
            @Override // com.byazt.p430ib.InterfaceC8262w
            /* JADX INFO: renamed from: vf */
            public void mo37655vf(InterfaceC8245i interfaceC8245i, IOException iOException) {
                interfaceC7902t.onFailure(new C8839dt(interfaceC8245i), iOException);
            }

            @Override // com.byazt.p430ib.InterfaceC8262w
            /* JADX INFO: renamed from: vf */
            public void mo37654vf(InterfaceC8245i interfaceC8245i, C8250mg c8250mg) throws IOException {
                interfaceC7902t.onResponse(new C8839dt(interfaceC8245i), new C8841g(c8250mg));
            }
        });
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: t */
    public void mo34892t() {
        this.f39204vf.mo37446t();
    }

    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public InterfaceC7889a clone() {
        return new C8839dt(this.f39204vf.mo37445i());
    }

    @Override // com.byazt.p378fv.InterfaceC7889a
    /* JADX INFO: renamed from: dt */
    public boolean mo34891dt() {
        return this.f39204vf.mo37444dt();
    }
}

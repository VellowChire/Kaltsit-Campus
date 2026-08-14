package com.beizi.fusion;

import com.beizi.fusion.C6827zo;
import com.beizi.fusion.InterfaceC6307jc;

/* JADX INFO: renamed from: com.beizi.fusion.im */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6289im extends C6827zo {

    /* JADX INFO: renamed from: com.beizi.fusion.im$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b extends C6827zo.a implements InterfaceC6686wc {

        /* JADX INFO: renamed from: e */
        private InterfaceC6686wc f24626e;

        private b() {
        }

        @Override // com.beizi.fusion.InterfaceC6686wc
        /* JADX INFO: renamed from: c */
        public void mo21948c() {
            InterfaceC6686wc interfaceC6686wc = this.f24626e;
            if (interfaceC6686wc != null) {
                interfaceC6686wc.mo21948c();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m22154a(InterfaceC6686wc interfaceC6686wc) {
            this.f24626e = interfaceC6686wc;
        }
    }

    public C6289im(InterfaceC6603td interfaceC6603td) {
        super(interfaceC6603td);
    }

    /* JADX INFO: renamed from: a */
    public void m22147a(InterfaceC6307jc.a aVar) {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb instanceof C6689wf) {
            ((C6689wf) interfaceC6334kb).m25322a(aVar);
        }
    }

    @Override // com.beizi.fusion.C6827zo
    /* JADX INFO: renamed from: l */
    public C6827zo.a mo22150l() {
        return new b();
    }

    /* JADX INFO: renamed from: m */
    public void m22151m() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb instanceof C6689wf) {
            ((C6689wf) interfaceC6334kb).m25326s();
        }
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC6576se m22152n() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb instanceof C6689wf) {
            return ((C6689wf) interfaceC6334kb).m25327t();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m22148a(InterfaceC6658vc interfaceC6658vc) {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb instanceof C6689wf) {
            ((C6689wf) interfaceC6334kb).m25323a(interfaceC6658vc);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22149a(InterfaceC6686wc interfaceC6686wc) {
        if (this.f22738a instanceof C6689wf) {
            C6827zo.a aVar = this.f28053b;
            if (aVar instanceof b) {
                ((b) aVar).m22154a(interfaceC6686wc);
                ((C6689wf) this.f22738a).m25324a((InterfaceC6686wc) this.f28053b);
            }
        }
    }
}

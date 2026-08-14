package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.InterfaceC6254he;

/* JADX INFO: renamed from: com.beizi.fusion.ge */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6226ge implements InterfaceC6757xa {

    /* JADX INFO: renamed from: a */
    private InterfaceC6254he f24185a;

    /* JADX INFO: renamed from: b */
    private boolean f24186b = false;

    /* JADX INFO: renamed from: b */
    public void m21488b() {
        this.f24186b = false;
        this.f24185a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m21487a(Object obj) {
        this.f24186b = false;
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a */
    public void mo21044a() {
        this.f24186b = true;
    }

    /* JADX INFO: renamed from: a */
    public void m21486a(InterfaceC6813za interfaceC6813za, View view, InterfaceC6111cb interfaceC6111cb) {
        InterfaceC6254he interfaceC6254he;
        if (!this.f24186b || (interfaceC6254he = this.f24185a) == null) {
            return;
        }
        if (interfaceC6813za == InterfaceC6254he.a.RENDER_FAILED) {
            interfaceC6254he.mo21823f();
        }
        if (interfaceC6813za == InterfaceC6254he.a.RENDER_SUCCESS) {
            this.f24185a.mo21821a();
        }
        if (interfaceC6813za == InterfaceC6254he.a.SINGLE_VIEW_RENDERED) {
            this.f24185a.mo21822a(interfaceC6111cb);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21045a(InterfaceC6254he interfaceC6254he) {
        this.f24185a = interfaceC6254he;
        interfaceC6254he.mo19479a(this);
    }
}

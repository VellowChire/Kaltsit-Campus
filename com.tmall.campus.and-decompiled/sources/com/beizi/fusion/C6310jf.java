package com.beizi.fusion;

import android.view.View;
import com.beizi.fusion.InterfaceC6338kf;

/* JADX INFO: renamed from: com.beizi.fusion.jf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6310jf implements InterfaceC6757xa {

    /* JADX INFO: renamed from: a */
    private InterfaceC6338kf f24791a;

    /* JADX INFO: renamed from: b */
    private boolean f24792b;

    /* JADX INFO: renamed from: b */
    public void m22422b() {
        this.f24792b = false;
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a */
    public void mo21044a() {
        this.f24792b = true;
    }

    /* JADX INFO: renamed from: a */
    public void m22421a(InterfaceC6813za interfaceC6813za, View view, Integer num) {
        if (this.f24792b) {
            if (interfaceC6813za == InterfaceC6338kf.a.VIDEO_START) {
                this.f24791a.mo22568c(interfaceC6813za);
            }
            if (interfaceC6813za == InterfaceC6338kf.a.VIDEO_PROCESS) {
                this.f24791a.mo22566a(interfaceC6813za, num.intValue());
            }
            if (interfaceC6813za == InterfaceC6338kf.a.VIDEO_FINISHED) {
                this.f24791a.mo22569e(interfaceC6813za);
            }
            if (interfaceC6813za == InterfaceC6338kf.a.VIDEO_ERROR) {
                this.f24791a.mo22571j(interfaceC6813za);
            }
            if (interfaceC6813za == InterfaceC6338kf.a.VIDEO_PREPARED) {
                this.f24791a.mo22567b(interfaceC6813za, num.intValue());
            }
            if (interfaceC6813za == InterfaceC6338kf.a.VIDEO_CACHE_FAILED) {
                this.f24791a.mo22570i(interfaceC6813za);
            }
        }
    }

    @Override // com.beizi.fusion.InterfaceC6757xa
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo21045a(InterfaceC6338kf interfaceC6338kf) {
        this.f24791a = interfaceC6338kf;
        interfaceC6338kf.mo19479a(this);
    }
}

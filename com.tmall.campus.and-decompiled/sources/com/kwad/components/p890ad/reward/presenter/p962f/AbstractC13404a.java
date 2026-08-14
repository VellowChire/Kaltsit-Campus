package com.kwad.components.p890ad.reward.presenter.p962f;

import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14093x;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1044c.C14155y;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.monitor.C13349c;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p948k.InterfaceC13304a;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.p1151g.InterfaceC15341a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.f.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13404a extends AbstractDialogInterfaceOnDismissListenerC13407d {

    /* JADX INFO: renamed from: Az */
    private C14119o f57244Az;

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d
    /* JADX INFO: renamed from: ki */
    public final boolean mo61719ki() {
        return true;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
        this.f57244Az = c14119o;
        c14119o.m65180a(new C14119o.a() { // from class: com.kwad.components.ad.reward.presenter.f.a.1
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14119o.a
            public final boolean isMuted() {
                return !AbstractC13404a.this.f57143uj.mVideoPlayConfig.isVideoSoundEnable() || (!C14969e.m68219hO() && C13958a.m64675aO(AbstractC13404a.this.getContext()).m64679wD());
            }
        });
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(new C14093x() { // from class: com.kwad.components.ad.reward.presenter.f.a.2
            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: b */
            public final void mo59963b(C14155y c14155y) {
                super.mo59963b(c14155y);
                AbstractC13404a.this.f57143uj.f56632sy.onVideoPlayStart();
                C13350d.m61353b(AbstractC13404a.this.f57143uj.f56619sO, AbstractC13404a.this.f57143uj.mAdTemplate, AbstractC13404a.this.f57143uj.mPageEnterTime);
            }

            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: c */
            public final void mo59964c(C14155y c14155y) {
                super.mo59964c(c14155y);
                AbstractC13404a.this.f57143uj.f56632sy.onVideoPlayEnd();
                AbstractC13404a.this.f57143uj.mAdTemplate.setmCurPlayTime(-1L);
                C13403f.m61693u(AbstractC13404a.this.f57143uj);
                if (c14155y.m65194zs()) {
                    C13290g unused = AbstractC13404a.this.f57143uj;
                    C13290g.m61023a(AbstractC13404a.this.f57143uj.f56611sG, new InterfaceC15341a<InterfaceC13304a>() { // from class: com.kwad.components.ad.reward.presenter.f.a.2.1
                        /* JADX INFO: Access modifiers changed from: private */
                        @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
                        public void accept(InterfaceC13304a interfaceC13304a) {
                            C13290g unused2 = AbstractC13404a.this.f57143uj;
                            interfaceC13304a.mo61181kg();
                        }
                    });
                }
            }

            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: d */
            public final void mo60323d(C14155y c14155y) {
                super.mo60323d(c14155y);
                AbstractC13404a.this.f57143uj.mAdTemplate.setmCurPlayTime(c14155y.f59496rq);
            }

            @Override // com.kwad.components.core.webview.jshandler.C14093x
            /* JADX INFO: renamed from: a */
            public final void mo59962a(C14155y c14155y) {
                super.mo59962a(c14155y);
                long jM65198zw = c14155y.m65198zw();
                AbstractC13404a.this.f57143uj.f56632sy.onVideoPlayError(c14155y.errorCode, (int) jM65198zw);
                C13350d.m61344a(AbstractC13404a.this.f57143uj.f56619sO, AbstractC13404a.this.f57143uj.mAdTemplate, AbstractC13404a.this.f57143uj.f56647tn, c14155y.errorCode, jM65198zw);
                C13349c.m61331c(AbstractC13404a.this.f57143uj.f56619sO, AbstractC13404a.this.mAdTemplate);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public void mo59187a(C14038ae.a aVar) {
        float fM66644bB = C14445a.m66644bB(getContext());
        float screenHeight = C14445a.getScreenHeight(getContext());
        aVar.width = (int) ((C14445a.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
        aVar.height = (int) ((screenHeight / fM66644bB) + 0.5f);
    }
}

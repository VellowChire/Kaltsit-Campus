package com.kwad.components.p890ad.reward.presenter.p964h;

import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1005n.p1006a.AbstractC13773b;
import com.kwad.components.core.p1005n.p1006a.InterfaceC13772a;
import com.kwad.components.core.p1033r.C13935a;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.C14167f;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1044c.C14153w;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13274b;
import com.kwad.components.p890ad.reward.p948k.p949a.C13308d;
import com.kwad.components.p890ad.reward.p953m.C13342e;
import com.kwad.components.p890ad.reward.presenter.C13417i;
import com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13410g;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.h.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13416a extends AbstractC13410g implements InterfaceC14178j {

    /* JADX INFO: renamed from: AI */
    private C13308d f57344AI;

    /* JADX INFO: renamed from: Bu */
    private boolean f57345Bu;

    /* JADX INFO: renamed from: Bv */
    private C14167f f57346Bv;

    /* JADX INFO: renamed from: Bw */
    private long f57347Bw;
    private AdInfo mAdInfo;

    /* JADX INFO: renamed from: yc */
    private boolean f57350yc;

    /* JADX INFO: renamed from: yd */
    private boolean f57351yd;

    /* JADX INFO: renamed from: ye */
    private C13290g.b f57352ye = new C13290g.b() { // from class: com.kwad.components.ad.reward.presenter.h.a.1
        @Override // com.kwad.components.p890ad.reward.C13290g.b
        public final boolean interceptPlayCardResume() {
            return C13416a.this.f57308Ba != null && C13416a.this.f57308Ba.getVisibility() == 0;
        }
    };

    /* JADX INFO: renamed from: wH */
    private final InterfaceC13772a f57349wH = new AbstractC13773b() { // from class: com.kwad.components.ad.reward.presenter.h.a.2
        @Override // com.kwad.components.core.p1005n.p1006a.AbstractC13773b, com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
        /* JADX INFO: renamed from: d */
        public final void mo61100d(AbstractC13916f abstractC13916f) {
            super.mo61100d(abstractC13916f);
            C13416a.this.f57345Bu = true;
        }

        @Override // com.kwad.components.core.p1005n.p1006a.AbstractC13773b, com.kwad.components.core.p1005n.p1006a.InterfaceC13772a
        /* JADX INFO: renamed from: c */
        public final void mo61099c(AbstractC13916f abstractC13916f) {
            C13416a.this.f57345Bu = false;
            if (C13416a.this.f57346Bv == null) {
                return;
            }
            C14153w c14153w = new C14153w();
            if (C13935a.m64598wm().m64610ws()) {
                C13935a.m64598wm().m64604bc(false);
                if (C15132a.m68810aT(C13416a.this.mAdInfo) == 0) {
                    c14153w.auy = 1;
                    C13416a.this.f57346Bv.mo61228a(c14153w);
                    return;
                } else if (C13935a.m64598wm().m64606wo()) {
                    c14153w.auy = 1;
                    C13416a.this.f57346Bv.mo61228a(c14153w);
                    return;
                } else {
                    c14153w.auy = 0;
                    C13416a.this.f57346Bv.mo61228a(c14153w);
                    return;
                }
            }
            if (C13935a.m64598wm().m64608wq() && C15132a.m68810aT(C13416a.this.mAdInfo) == 1) {
                if (C13935a.m64598wm().m64609wr() == 1) {
                    if (C15566au.m71035aw(C13416a.this.getContext(), C15132a.m68795aE(C13416a.this.mAdInfo))) {
                        c14153w.auy = 2;
                        C13935a.m64598wm().m64600bV(2);
                        C13416a.this.f57346Bv.mo61228a(c14153w);
                        return;
                    } else {
                        c14153w.auy = 0;
                        C13416a.this.f57346Bv.mo61228a(c14153w);
                        return;
                    }
                }
                if (C13935a.m64598wm().m64609wr() == 3) {
                    c14153w.auy = 1;
                    C13935a.m64598wm().m64600bV(0);
                    C13416a.this.f57346Bv.mo61228a(c14153w);
                }
            }
        }
    };

    /* JADX INFO: renamed from: kf */
    private final C14012m f57348kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.h.a.3
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            super.onMediaPlayProgress(j, j2);
            long jM61037h = C13290g.m61037h(C13416a.this.mAdInfo);
            long jM68809aS = ((long) C15132a.m68809aS(C13416a.this.mAdInfo)) * 1000;
            if (j2 <= C13416a.this.f57347Bw || jM61037h - j2 <= jM68809aS || C13416a.this.f57350yc) {
                return;
            }
            if (C15132a.m68810aT(C13416a.this.mAdInfo) == 1) {
                if (C15566au.m71035aw(C13416a.this.getContext(), C15132a.m68795aE(C13416a.this.mAdInfo))) {
                    return;
                }
            } else if (C13416a.this.f57143uj.f56602jh) {
                return;
            }
            C13416a.m61858b(C13416a.this, true);
            C13416a.this.f57344AI.mo61195a(C13416a.this.f57143uj.getActivity(), C13416a.this.f57143uj.mAdResultData, C13416a.this);
            C13416a.this.m61869kA();
        }
    };

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59198a(C14120p c14120p) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59199a(C14144n c14144n) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59200a(C14151u c14151u) {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aF */
    public final void mo59202aF() {
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: g */
    public final void mo59204g(AdTemplate adTemplate) {
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m61858b(C13416a c13416a, boolean z) {
        c13416a.f57350yc = true;
        return true;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        getContext();
        if (C15564as.m71004VM()) {
            this.f57345Bu = false;
            C14994c.m68247d("TkRewardVideoTaskPresenter", "onBind: ");
            if (this.f57344AI == null) {
                this.f57344AI = new C13308d(this.f57143uj, -1L, getContext(), new DialogInterface.OnDismissListener() { // from class: com.kwad.components.ad.reward.presenter.h.a.4
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        if (C13416a.this.f57346Bv == null) {
                            return;
                        }
                        C14153w c14153w = new C14153w();
                        if (C13935a.m64598wm().m64610ws()) {
                            C13935a.m64598wm().m64604bc(false);
                            if (C15132a.m68810aT(C13416a.this.mAdInfo) == 0) {
                                c14153w.auy = 1;
                                C13416a.this.f57346Bv.mo61228a(c14153w);
                                return;
                            } else if (C13935a.m64598wm().m64606wo()) {
                                c14153w.auy = 1;
                                C13416a.this.f57346Bv.mo61228a(c14153w);
                                return;
                            } else {
                                c14153w.auy = 0;
                                C13416a.this.f57346Bv.mo61228a(c14153w);
                                return;
                            }
                        }
                        if (C13935a.m64598wm().m64608wq() && C15132a.m68810aT(C13416a.this.mAdInfo) == 1) {
                            if (C13935a.m64598wm().m64609wr() == 1) {
                                if (C15566au.m71035aw(C13416a.this.getContext(), C15132a.m68795aE(C13416a.this.mAdInfo))) {
                                    return;
                                }
                                c14153w.auy = 0;
                                C13416a.this.f57346Bv.mo61228a(c14153w);
                                return;
                            }
                            if (C13935a.m64598wm().m64609wr() == 3) {
                                c14153w.auy = 1;
                                C13935a.m64598wm().m64600bV(0);
                                C13416a.this.f57346Bv.mo61228a(c14153w);
                            }
                        }
                    }
                });
            }
            AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
            this.mAdInfo = adInfoM69168eO;
            this.f57347Bw = ((long) C15132a.m68808aR(adInfoM69168eO)) * 1000;
            C13342e c13342e = this.f57143uj.f56633sz;
            if (c13342e != null) {
                c13342e.m61281a(this.f57348kf);
            }
            this.f57143uj.m61054a(this.f57352ye);
            this.f57143uj.abk.add(this.f57349wH);
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13342e c13342e = this.f57143uj.f56633sz;
        if (c13342e != null) {
            c13342e.m61283b(this.f57348kf);
        }
        this.f57143uj.m61070b(this.f57352ye);
        this.f57143uj.abk.remove(this.f57349wH);
        C13308d c13308d = this.f57344AI;
        if (c13308d != null) {
            c13308d.mo61203kV();
            this.f57344AI = null;
        }
        this.f57308Ba.setVisibility(8);
        C13935a.m64598wm().clear();
        this.f57350yc = false;
        this.f57351yd = false;
        this.f57345Bu = false;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m69108el(this.f57143uj.mAdTemplate);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_reward_task_card";
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final InterfaceC15648g getTouchCoordsView() {
        return this.f57143uj.mRootContainer;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractC13410g
    /* JADX INFO: renamed from: jj */
    public final int mo61536jj() {
        return C14385R.id.ksad_js_task;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14994c.m68247d("TkRewardVideoTaskPresenter", "onTkLoadFailed: ");
        this.f57308Ba.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kA */
    public void m61869kA() {
        this.f57308Ba.setVisibility(0);
        C13342e c13342e = this.f57143uj.f56633sz;
        if (c13342e != null) {
            c13342e.pause();
        }
        this.f57351yd = true;
    }

    /* JADX INFO: renamed from: kB */
    private C14167f m61870kB() {
        return new C14167f() { // from class: com.kwad.components.ad.reward.presenter.h.a.5
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
            }
        };
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        C14167f c14167fM61870kB = m61870kB();
        this.f57346Bv = c14167fM61870kB;
        interfaceC14529t.mo65540c(c14167fM61870kB);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
        this.f57143uj.f56632sy.mo60066dc();
        C14994c.m68247d("jky", "onAdClicked convertPageType: " + c15252a.bdg);
        if (C15132a.m68811aU(this.mAdInfo)) {
            C13935a.m64598wm().m64599bU(c15252a.bdg);
            if (c15252a.bdg == -1) {
                C13935a.m64598wm().m64604bc(false);
                C13935a.m64598wm().m64600bV(0);
            } else {
                if (C15132a.m68802aL(this.mAdInfo)) {
                    if (C13935a.m64598wm().m64609wr() == 2) {
                        C13935a.m64598wm().m64600bV(3);
                        return;
                    } else {
                        C13935a.m64598wm().m64600bV(1);
                        return;
                    }
                }
                C13935a.m64598wm().m64604bc(true);
            }
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        float fM66644bB = C14445a.m66644bB(getContext());
        aVar.width = (int) ((C15594bt.getScreenWidth(getContext()) / fM66644bB) + 0.5f);
        aVar.height = (int) ((C15594bt.getScreenHeight(getContext()) / fM66644bB) + 0.5f);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.p962f.AbstractDialogInterfaceOnDismissListenerC13407d, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        boolean z = false;
        this.f57143uj.f56622sR = webCloseStatus != null && webCloseStatus.interactSuccess;
        int iM64605wn = C13935a.m64598wm().m64605wn();
        C13290g c13290g = this.f57143uj;
        C13342e c13342e = c13290g.f56633sz;
        if (c13342e != null) {
            if (c13290g.f56622sR) {
                c13342e.m61286lp();
                if (iM64605wn == 1) {
                    m61866iT();
                    z = true;
                }
            }
            if (this.f57351yd && !this.f57345Bu && !z) {
                this.f57143uj.f56633sz.resume();
            }
        }
        this.f57308Ba.setVisibility(8);
    }

    /* JADX INFO: renamed from: iT */
    private void m61866iT() {
        boolean zM61878z = C13417i.m61878z(this.f57143uj);
        C14994c.m68247d("jky", "onPlayCompleted: " + zM61878z);
        if (zM61878z) {
            C15599by.runOnUiThreadDelay(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.h.a.6
                @Override // java.lang.Runnable
                public final void run() {
                    if (C13416a.this.f57143uj.f56632sy != null) {
                        C13416a.this.f57143uj.f56632sy.onRewardVerify();
                    }
                    C13416a.this.f57143uj.f56633sz.pause();
                    C13416a.this.f57143uj.m61086gW();
                }
            }, 200L);
            return;
        }
        InterfaceC13274b interfaceC13274b = this.f57143uj.f56632sy;
        if (interfaceC13274b != null) {
            interfaceC13274b.onRewardVerify();
        }
        this.f57143uj.f56633sz.pause();
        this.f57143uj.m61086gW();
    }
}

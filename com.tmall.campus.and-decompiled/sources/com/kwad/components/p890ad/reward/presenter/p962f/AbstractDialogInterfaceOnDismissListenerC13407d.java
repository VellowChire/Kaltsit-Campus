package com.kwad.components.p890ad.reward.presenter.p962f;

import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.p1037t.C13971n;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14041ah;
import com.kwad.components.core.webview.jshandler.C14044ak;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14070bj;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14112h;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1043b.C14121q;
import com.kwad.components.core.webview.tachikoma.p1043b.C14129y;
import com.kwad.components.core.webview.tachikoma.p1044c.C14138h;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14146p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14147q;
import com.kwad.components.core.webview.tachikoma.p1044c.C14148r;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1044c.C14156z;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.C13261c;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.RewardRenderResult;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p940c.C13263b;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.p946i.C13299b;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.p948k.C13310b;
import com.kwad.components.p890ad.reward.p948k.C13311c;
import com.kwad.components.p890ad.reward.p948k.C13312d;
import com.kwad.components.p890ad.reward.p948k.C13313e;
import com.kwad.components.p890ad.reward.p948k.C13314f;
import com.kwad.components.p890ad.reward.p948k.C13315g;
import com.kwad.components.p890ad.reward.p948k.C13316h;
import com.kwad.components.p890ad.reward.p948k.C13317i;
import com.kwad.components.p890ad.reward.p948k.C13318j;
import com.kwad.components.p890ad.reward.p948k.C13319k;
import com.kwad.components.p890ad.reward.p948k.p949a.C13308d;
import com.kwad.components.p890ad.reward.p948k.p949a.InterfaceC13309e;
import com.kwad.components.p890ad.reward.p953m.C13342e;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.C13403f;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.TKAdLiveShopItemInfo;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15622j;
import com.kwad.sdk.widget.InterfaceC15648g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.f.d */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractDialogInterfaceOnDismissListenerC13407d extends C13385b implements DialogInterface.OnDismissListener, InterfaceC13309e, C14129y.a {

    /* JADX INFO: renamed from: AI */
    protected C13308d f57258AI;

    /* JADX INFO: renamed from: AJ */
    private C14120p f57259AJ;

    /* JADX INFO: renamed from: AK */
    private C14119o f57260AK;

    /* JADX INFO: renamed from: AL */
    private C13317i f57261AL;

    /* JADX INFO: renamed from: AM */
    private C13318j f57262AM;

    /* JADX INFO: renamed from: AN */
    private C14156z f57263AN;

    /* JADX INFO: renamed from: AO */
    private boolean f57264AO;

    /* JADX INFO: renamed from: AP */
    private C14112h f57265AP;

    /* JADX INFO: renamed from: AQ */
    @Nullable
    protected C13408e f57266AQ;

    /* JADX INFO: renamed from: AR */
    private C14070bj.b f57267AR = new C14070bj.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.1
        @Override // com.kwad.components.core.webview.jshandler.C14070bj.b
        /* JADX INFO: renamed from: ao */
        public final void mo61805ao(int i) {
            C14554b c14554bM67245f = new C14554b().m67225ec(i).m67245f(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mRootContainer.getTouchCoords());
            C13606a.m63178a(new C13606a.a(AbstractDialogInterfaceOnDismissListenerC13407d.this.getContext()).m63206aJ(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mAdTemplate).m63229b(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mApkDownloadHelper).m63221as(false));
            C13302b.m61171a(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mAdTemplate, AbstractDialogInterfaceOnDismissListenerC13407d.this.m61786kr(), (String) null, c14554bM67245f, (JSONObject) null);
        }
    };

    /* JADX INFO: renamed from: kF */
    private final C15622j.a f57268kF = new C15622j.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.5
        @Override // com.kwad.sdk.utils.C15622j.a
        public final void onAudioBeReleased() {
        }

        @Override // com.kwad.sdk.utils.C15622j.a
        public final void onAudioBeOccupied() {
            if (AbstractDialogInterfaceOnDismissListenerC13407d.this.f57260AK == null || C13256b.m60898hO()) {
                return;
            }
            C14144n c14144n = new C14144n();
            c14144n.aut = true;
            AbstractDialogInterfaceOnDismissListenerC13407d.this.f57260AK.m65181c(c14144n);
        }
    };
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.presenter.f.d.6
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            if (AbstractDialogInterfaceOnDismissListenerC13407d.this.f57261AL != null) {
                C14138h c14138h = new C14138h();
                c14138h.aum = 1;
                AbstractDialogInterfaceOnDismissListenerC13407d.this.f57261AL.m61212a(c14138h);
            }
        }
    };
    private final InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.f.d.7
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            if (AbstractDialogInterfaceOnDismissListenerC13407d.this.f57262AM != null) {
                C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.f.d.7.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C14146p c14146p = new C14146p();
                        c14146p.scene = 1;
                        AbstractDialogInterfaceOnDismissListenerC13407d.this.f57262AM.m61213a(c14146p);
                        if (AbstractDialogInterfaceOnDismissListenerC13407d.this.f57265AP != null) {
                            AbstractDialogInterfaceOnDismissListenerC13407d.this.f57265AP.m65175bn(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56652ts);
                        }
                    }
                }, 0L);
            }
        }
    };

    /* JADX INFO: renamed from: kf */
    private final C14012m f57269kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.f.d.8
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPreparing() {
            AbstractDialogInterfaceOnDismissListenerC13407d.this.m61770e(0.0d);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            AbstractDialogInterfaceOnDismissListenerC13407d.this.m61802a(j, j2);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayStart() {
            AbstractDialogInterfaceOnDismissListenerC13407d.this.m61770e(0.0d);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayCompleted() {
            AbstractDialogInterfaceOnDismissListenerC13407d.this.m61775iT();
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayError(int i, int i2) {
            AbstractDialogInterfaceOnDismissListenerC13407d.this.m61784kp();
        }
    };

    /* JADX INFO: renamed from: a */
    public void mo59191a(WebCloseStatus webCloseStatus) {
    }

    /* JADX INFO: renamed from: aF */
    public void mo59202aF() {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aG */
    public final void mo59203aG() {
    }

    /* JADX INFO: renamed from: g */
    public void mo59204g(AdTemplate adTemplate) {
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public String getRegisterViewKey() {
        return null;
    }

    /* JADX INFO: renamed from: ki */
    public boolean mo61719ki() {
        return false;
    }

    public AbstractDialogInterfaceOnDismissListenerC13407d() {
        if (mo61719ki()) {
            this.f57266AQ = new C13408e();
        }
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        this.f57264AO = true;
        this.f57143uj.m61050a(this);
        if (this.f57258AI == null) {
            this.f57258AI = new C13308d(this.f57143uj, -1L, getContext());
        }
        if (this.f57263AN == null) {
            this.f57263AN = new C14156z();
        }
        this.f57258AI.mo61195a(this.f57143uj.getActivity(), this.f57143uj.mAdResultData, this);
        C13408e c13408e = this.f57266AQ;
        if (c13408e != null) {
            c13408e.m61808A(this.f57143uj);
        }
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public void onUnbind() {
        super.onUnbind();
        if (this.f57264AO) {
            C13408e c13408e = this.f57266AQ;
            if (c13408e != null) {
                c13408e.m61809B(this.f57143uj);
            }
            this.f57143uj.m61066b(this);
            C13308d c13308d = this.f57258AI;
            if (c13308d != null) {
                c13308d.mo61203kV();
            }
            C13342e c13342e = this.f57143uj.f56633sz;
            if (c13342e != null) {
                c13342e.m61283b(this.f57269kf);
                this.f57143uj.f56633sz.m61284b(this.f57268kF);
            }
            C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
            this.f57143uj.m61077c(this.mPlayEndPageListener);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C13308d c13308d = this.f57258AI;
        if (c13308d == null || c13308d.m61201kT() == null) {
            return;
        }
        this.f57258AI.m61201kT().m60967im();
    }

    public InterfaceC15648g getTouchCoordsView() {
        return this.f57143uj.mRootContainer;
    }

    /* JADX INFO: renamed from: a */
    public void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        C13319k c13319k = new C13319k();
        c13319k.m61214a(new C13319k.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.9
            @Override // com.kwad.components.p890ad.reward.p948k.C13319k.a
            /* JADX INFO: renamed from: d */
            public final void mo61215d(C14148r c14148r) {
                C13261c.m60949gz().m60952c(c14148r);
            }
        });
        interfaceC14529t.mo65540c(c13319k);
        long j = this.f57143uj.f56646tm;
        interfaceC14529t.mo65540c(new C13315g(j > 0 ? ((int) j) / 1000 : 0));
        C13317i c13317i = new C13317i();
        this.f57261AL = c13317i;
        interfaceC14529t.mo65540c(c13317i);
        C13318j c13318j = new C13318j();
        this.f57262AM = c13318j;
        interfaceC14529t.mo65540c(c13318j);
        C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
        this.f57143uj.m61068b(this.mPlayEndPageListener);
        interfaceC14529t.mo65540c(new C14044ak(new C14044ak.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.10
            @Override // com.kwad.components.core.webview.jshandler.C14044ak.b
            /* JADX INFO: renamed from: a */
            public final void mo59365a(C14044ak.a aVar) {
                AbstractDialogInterfaceOnDismissListenerC13407d.this.getTKContainer().setVisibility(8);
            }
        }));
        C13312d c13312d = new C13312d();
        c13312d.m61206a(new C13312d.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.11
            @Override // com.kwad.components.p890ad.reward.p948k.C13312d.a
            /* JADX INFO: renamed from: a */
            public final void mo61207a(final C14147q c14147q) {
                C13606a.m63178a(new C13606a.a(AbstractDialogInterfaceOnDismissListenerC13407d.this.getContext()).m63206aJ(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mAdTemplate).m63229b(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mApkDownloadHelper).m63210aN(1).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.11.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        if (c14147q.auv) {
                            AbstractDialogInterfaceOnDismissListenerC13407d.this.m61780kl();
                        } else {
                            AbstractDialogInterfaceOnDismissListenerC13407d.this.m61781km();
                        }
                    }
                }));
            }
        });
        interfaceC14529t.mo65540c(c13312d);
        C13313e c13313e = new C13313e();
        c13313e.m61208a(new C13313e.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.12
            @Override // com.kwad.components.p890ad.reward.p948k.C13313e.a
            /* JADX INFO: renamed from: ks */
            public final void mo61209ks() {
                C13606a.m63178a(new C13606a.a(AbstractDialogInterfaceOnDismissListenerC13407d.this.getContext()).m63206aJ(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mAdTemplate).m63229b(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mApkDownloadHelper).m63210aN(2).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.presenter.f.d.12.1
                    @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                    public final void onAdClicked() {
                        AbstractDialogInterfaceOnDismissListenerC13407d.this.m61782kn();
                    }
                }));
            }
        });
        interfaceC14529t.mo65540c(c13313e);
        interfaceC14529t.mo65540c(new C13316h(new C13316h.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.13
            @Override // com.kwad.components.p890ad.reward.p948k.C13316h.a
            /* JADX INFO: renamed from: ap */
            public final void mo61211ap(int i) {
                if (C13290g.m61016T(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mAdTemplate)) {
                    if (!C13290g.m61014R(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mAdTemplate) || AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56642ti == null) {
                        if (C13290g.m61015S(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mAdTemplate) && AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56643tj != null && !AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56643tj.m61234lh()) {
                            AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56643tj.m61233lg();
                        }
                    } else if (!AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56642ti.m61245lh()) {
                        AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56642ti.m61244lg();
                    }
                }
                if (AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.m61093he() != RewardRenderResult.DEFAULT) {
                    AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56629sY = i;
                }
                AbstractDialogInterfaceOnDismissListenerC13407d.this.notifyRewardVerify();
            }
        }));
        interfaceC14529t.mo65540c(new C13311c() { // from class: com.kwad.components.ad.reward.presenter.f.d.14
            @Override // com.kwad.components.p890ad.reward.p948k.C13311c
            /* JADX INFO: renamed from: kt */
            public final void mo61205kt() {
                super.mo61205kt();
                AbstractDialogInterfaceOnDismissListenerC13407d.this.m61779kk();
            }
        });
        interfaceC14529t.mo65540c(new C13314f() { // from class: com.kwad.components.ad.reward.presenter.f.d.15
            @Override // com.kwad.components.p890ad.reward.p948k.C13314f
            /* JADX INFO: renamed from: W */
            public final void mo61210W(boolean z) {
                super.mo61210W(z);
                C13403f.m61694v(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj);
            }
        });
        interfaceC14529t.mo65540c(new C13310b() { // from class: com.kwad.components.ad.reward.presenter.f.d.16
            @Override // com.kwad.components.p890ad.reward.p948k.C13310b
            /* JADX INFO: renamed from: kt */
            public final void mo61204kt() {
                super.mo61204kt();
                AbstractDialogInterfaceOnDismissListenerC13407d.this.m61778kj();
            }
        });
        interfaceC14529t.mo65540c(new C14121q() { // from class: com.kwad.components.ad.reward.presenter.f.d.2
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14121q, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
                C13971n.m64726i(AbstractDialogInterfaceOnDismissListenerC13407d.this.getContext(), AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mAdTemplate);
            }
        });
        interfaceC14529t.mo65540c(new C13299b(getContext(), this.f57143uj.mAdTemplate, PlayableSource.ACTIONBAR_CLICK));
        C14112h c14112h = new C14112h();
        this.f57265AP = c14112h;
        c14112h.m65174a(new C14112h.a() { // from class: com.kwad.components.ad.reward.presenter.f.d.3
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14112h.a
            /* JADX INFO: renamed from: a */
            public final void mo61806a(C14112h c14112h2) {
                c14112h2.m65175bn(AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56652ts);
            }
        });
        interfaceC14529t.mo65540c(this.f57265AP);
        interfaceC14529t.mo65540c(new C14041ah());
        interfaceC14529t.mo65540c(new C14070bj(c15229b, this.f57143uj.mApkDownloadHelper, this.f57267AR));
        interfaceC14529t.mo65540c(new C14129y(this));
    }

    /* JADX INFO: renamed from: a */
    public void mo59198a(C14120p c14120p) {
        this.f57259AJ = c14120p;
        C13342e c13342e = this.f57143uj.f56633sz;
        if (c13342e != null) {
            c13342e.m61281a(this.f57269kf);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo59200a(C14151u c14151u) {
        C13403f.m61681a(this.f57143uj, false);
    }

    /* JADX INFO: renamed from: aE */
    public void mo59193aE() {
        C13408e c13408e = this.f57266AQ;
        if (c13408e != null) {
            c13408e.m61810aE();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C13408e c13408e = this.f57266AQ;
        if (c13408e != null) {
            c13408e.m61812kv();
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo59188a(C14059az c14059az) {
        C13408e c13408e = this.f57266AQ;
        if (c13408e != null) {
            c13408e.m61811b(c14059az);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo59197a(C14027a.a aVar) {
        C14027a.c cVar;
        C13290g c13290g = this.f57143uj;
        if (c13290g == null || c13290g.f56632sy == null) {
            return;
        }
        try {
            cVar = new C14027a.c();
            cVar.parseJson(new JSONObject(aVar.apt));
            switch (aVar.aps) {
                case "adClickCallback":
                    this.f57143uj.f56632sy.mo60066dc();
                    break;
                case "videoPlayStartCallback":
                    this.f57143uj.f56632sy.onVideoPlayStart();
                    break;
                case "videoPlayErrorCallback":
                    this.f57143uj.f56632sy.onVideoPlayError(cVar.errorCode, cVar.apu);
                    break;
                case "videoPlayEndCallback":
                    this.f57143uj.f56632sy.onVideoPlayEnd();
                    break;
                case "adSkipWithPlayTimeCallback":
                    this.f57143uj.f56632sy.onVideoSkipToEnd(cVar.apv);
                    break;
                case "adCloseCallback":
                    this.f57143uj.f56632sy.mo59969i(cVar.apw);
                    break;
                case "rewardVerifyCallback":
                    this.f57143uj.f56632sy.onRewardVerify();
                    break;
            }
        } catch (Throwable th) {
            C14994c.m68249e("TKBasePresenter", "onOutCallback Error: " + th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo59199a(C14144n c14144n) {
        C13342e c13342e = this.f57143uj.f56633sz;
        if (c13342e != null) {
            c13342e.setAudioEnabled(!c14144n.aut, true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo59201a(@Nullable C15252a c15252a) {
        this.f57143uj.f56632sy.mo60066dc();
    }

    /* JADX INFO: renamed from: a */
    public final void m61803a(C13263b c13263b) {
        C13290g c13290g = this.f57143uj;
        if (c13290g != null) {
            c13290g.m61067b(c13263b);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo59190a(C14119o c14119o) {
        this.f57260AK = c14119o;
        C13342e c13342e = this.f57143uj.f56633sz;
        if (c13342e != null) {
            c13342e.m61282a(this.f57268kF);
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.f.d.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                boolean z = C13958a.m64675aO(AbstractDialogInterfaceOnDismissListenerC13407d.this.getContext()).m64679wD() || !AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.mVideoPlayConfig.isVideoSoundEnable();
                C14144n c14144n = new C14144n();
                c14144n.aut = z;
                AbstractDialogInterfaceOnDismissListenerC13407d.this.f57260AK.m65181c(c14144n);
                if (AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56633sz != null) {
                    AbstractDialogInterfaceOnDismissListenerC13407d.this.f57143uj.f56633sz.setAudioEnabled(!z, false);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iT */
    public void m61775iT() {
        if (this.f57143uj.f56624sT) {
            m61784kp();
        } else {
            m61783ko();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m61802a(long j, long j2) {
        m61768d(j, j2);
        m61770e(j2);
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14129y.a
    /* JADX INFO: renamed from: a */
    public final void mo61804a(TKAdLiveShopItemInfo tKAdLiveShopItemInfo) {
        this.f57143uj.mAdTemplate.tkLiveShopItemInfo = tKAdLiveShopItemInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kj */
    public void m61778kj() {
        C13290g c13290g = this.f57143uj;
        C14552c.m67139b(c13290g.mAdTemplate, 17, c13290g.mReportExtData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kk */
    public void m61779kk() {
        this.f57143uj.m61042E(m61786kr());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kl */
    public void m61780kl() {
        C13302b.m61171a(this.f57143uj.mAdTemplate, m61786kr(), "endTopBar", new C14554b().m67225ec(39).m67245f(this.f57143uj.mRootContainer.getTouchCoords()), this.f57143uj.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: km */
    public void m61781km() {
        C13302b.m61171a(this.f57143uj.mAdTemplate, m61786kr(), (String) null, new C14554b().m67225ec(40).m67245f(this.f57143uj.mRootContainer.getTouchCoords()), this.f57143uj.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kn */
    public void m61782kn() {
        C13302b.m61171a(this.f57143uj.mAdTemplate, m61786kr(), (String) null, new C14554b().m67225ec(41).m67245f(this.f57143uj.mRootContainer.getTouchCoords()), this.f57143uj.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyRewardVerify() {
        this.f57143uj.f56632sy.onRewardVerify();
    }

    /* JADX INFO: renamed from: ko */
    private void m61783ko() {
        C14156z c14156z = this.f57263AN;
        c14156z.ajf = true;
        c14156z.auB = false;
        c14156z.f59497rq = C15132a.m68776N(C15136e.m69168eO(this.f57143uj.mAdTemplate));
        m61785kq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kp */
    public void m61784kp() {
        C14156z c14156z = this.f57263AN;
        c14156z.auB = true;
        c14156z.ajf = false;
        m61785kq();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m61770e(double d) {
        C14156z c14156z = this.f57263AN;
        c14156z.auB = false;
        c14156z.ajf = false;
        c14156z.f59497rq = (int) ((d / 1000.0d) + 0.5d);
        m61785kq();
    }

    /* JADX INFO: renamed from: d */
    private void m61768d(long j, long j2) {
        if (j2 < Math.min(C15132a.m68827ak(this.f57143uj.mAdTemplate.adInfoList.get(0)), j) - 800) {
            this.f57143uj.f56644tk = (int) (((r3 - j2) / 1000.0f) + 0.5f);
        }
    }

    /* JADX INFO: renamed from: kq */
    private void m61785kq() {
        C14156z c14156z;
        C14120p c14120p = this.f57259AJ;
        if (c14120p == null || (c14156z = this.f57263AN) == null) {
            return;
        }
        c14120p.m65182a(c14156z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: kr */
    public String m61786kr() {
        C13308d c13308d = this.f57258AI;
        if (c13308d == null) {
            return null;
        }
        return c13308d.getTkTemplateId();
    }
}

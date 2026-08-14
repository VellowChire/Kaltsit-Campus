package com.kwad.components.p890ad.draw.view;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.core.webview.jshandler.C14027a;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.InterfaceC14178j;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1043b.C14120p;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.webview.tachikoma.p1044c.C14151u;
import com.kwad.components.core.webview.tachikoma.p1044c.C14155y;
import com.kwad.components.core.widget.p1048a.C14205c;
import com.kwad.components.p890ad.draw.C13068b;
import com.kwad.components.p890ad.draw.C13071c;
import com.kwad.components.p890ad.draw.p901a.C13065c;
import com.kwad.components.p890ad.draw.p901a.C13066d;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14522m;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.widget.InterfaceC15648g;
import com.kwad.sdk.widget.KSFrameLayout;
import com.kwad.sdk.wrapper.C15668m;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.ad.draw.view.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13092c extends KSFrameLayout {

    /* JADX INFO: renamed from: dB */
    private KsDrawAd.AdInteractionListener f55300dB;

    /* JADX INFO: renamed from: dF */
    private boolean f55301dF;

    /* JADX INFO: renamed from: dH */
    private AbstractC15066b f55302dH;

    /* JADX INFO: renamed from: dR */
    private boolean f55303dR;

    /* JADX INFO: renamed from: fA */
    private boolean f55304fA;

    /* JADX INFO: renamed from: fF */
    private final InterfaceC15067c f55305fF;

    /* JADX INFO: renamed from: fX */
    private long f55306fX;

    /* JADX INFO: renamed from: fY */
    private boolean f55307fY;

    /* JADX INFO: renamed from: fZ */
    private boolean f55308fZ;

    /* JADX INFO: renamed from: fx */
    private C14205c f55309fx;

    /* JADX INFO: renamed from: ga */
    private boolean f55310ga;

    /* JADX INFO: renamed from: go */
    private C14177i f55311go;

    /* JADX INFO: renamed from: gp */
    private KSFrameLayout f55312gp;

    /* JADX INFO: renamed from: gq */
    private C13071c.a f55313gq;

    /* JADX INFO: renamed from: gr */
    private boolean f55314gr;

    /* JADX INFO: renamed from: gs */
    private int f55315gs;

    /* JADX INFO: renamed from: gt */
    private boolean f55316gt;
    private AdInfo mAdInfo;

    @NonNull
    private AdResultData mAdResultData;

    @NonNull
    private AdTemplate mAdTemplate;
    private Context mContext;

    /* JADX INFO: renamed from: com.kwad.components.ad.draw.view.c$a */
    @KsJson
    public static class a extends C15131a {

        /* JADX INFO: renamed from: gv */
        public boolean f55322gv;
        public int status;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m59473b(C13092c c13092c, boolean z) {
        c13092c.f55303dR = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ boolean m59479c(C13092c c13092c, boolean z) {
        c13092c.f55308fZ = true;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ boolean m59481d(C13092c c13092c, boolean z) {
        c13092c.f55307fY = true;
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ boolean m59483e(C13092c c13092c, boolean z) {
        c13092c.f55310ga = true;
        return true;
    }

    public C13092c(@NonNull Context context) {
        super(context);
        this.f55305fF = new InterfaceC15067c() { // from class: com.kwad.components.ad.draw.view.c.2
            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bz */
            public final void mo59300bz() {
                if (!C13092c.this.mAdTemplate.mPvReported && C13092c.this.f55300dB != null && !C13092c.this.mAdTemplate.mHasAdShow) {
                    C13092c.this.f55300dB.onAdShow();
                    C13066d.m59256g(C13092c.this.mAdTemplate, 2, 2);
                    C13066d.m59244a(C13092c.this.mAdTemplate, 2);
                    C13092c.this.mAdTemplate.mHasAdShow = true;
                }
                if (!C13092c.this.f55316gt) {
                    C13092c.this.setLifeStatue("showStart");
                    C13092c.this.setLifeStatue("showEnd");
                    C13092c.this.f55316gt = true;
                }
                C13092c.this.setLifeStatue("pageVisiable");
            }

            @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
            /* JADX INFO: renamed from: bA */
            public final void mo59299bA() {
                C13092c.this.setLifeStatue("pageInvisiable");
            }
        };
        m59469B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m59469B(Context context) {
        this.mContext = context;
        C15668m.inflate(context, C14385R.layout.ksad_draw_tk_layout, this);
        this.f55312gp = (KSFrameLayout) findViewById(C14385R.id.ksad_draw_tk_container);
        int iM68205a = C14969e.m68205a(C14967c.aPx);
        this.f55311go = new C14177i(context, iM68205a, iM68205a);
        final WeakReference weakReference = new WeakReference(C15668m.getActivityFromContext(context));
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.components.ad.draw.view.c.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            /* JADX INFO: renamed from: onActivityDestroyed */
            public final void mo59445b(@NonNull Activity activity) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.equals(activity)) {
                    return;
                }
                if (C13092c.this.f55311go != null) {
                    C13092c.this.setLifeStatue("hideStart");
                    C13092c.this.setLifeStatue("hideEnd");
                    C13092c.this.f55316gt = false;
                    C13092c.this.f55311go.mo61203kV();
                }
                C14962b.m68046LW();
                C14962b.m68050b((InterfaceC14963c) this);
            }
        });
    }

    public final void setPageExitListener(AbstractC15066b abstractC15066b) {
        this.f55302dH = abstractC15066b;
    }

    public final void setAdInteractionListener(KsDrawAd.AdInteractionListener adInteractionListener) {
        this.f55300dB = adInteractionListener;
    }

    public final void setTKLoadStateListener(C13071c.a aVar) {
        this.f55313gq = aVar;
    }

    /* JADX INFO: renamed from: c */
    public final void m59495c(@NonNull AdResultData adResultData) {
        this.mAdResultData = adResultData;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        this.mAdTemplate = adTemplateM69145r;
        this.mAdInfo = C15136e.m69168eO(adTemplateM69145r);
        this.f55309fx = new C13068b(this.f55312gp);
        m59474bR();
    }

    /* JADX INFO: renamed from: bR */
    private void m59474bR() {
        this.f55309fx.mo65466a(this.f55302dH);
        this.f55309fx.mo65466a(this.f55305fF);
        this.f55309fx.m65462Aa();
        if (this.f55311go != null) {
            this.f55306fX = SystemClock.elapsedRealtime();
            C13065c.m59239h(this.mAdTemplate);
            this.f55311go.mo61195a(C15668m.getActivityFromContext(this.mContext), this.mAdResultData, new InterfaceC14178j() { // from class: com.kwad.components.ad.draw.view.c.3
                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59188a(C14059az c14059az) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59190a(C14119o c14119o) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59198a(C14120p c14120p) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59199a(C14144n c14144n) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59200a(C14151u c14151u) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59191a(WebCloseStatus webCloseStatus) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: aF */
                public final void mo59202aF() {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: g */
                public final void mo59204g(AdTemplate adTemplate) {
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                public final InterfaceC15648g getTouchCoordsView() {
                    return null;
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                public final String getTkTemplateId() {
                    return C15133b.m69132ex(C13092c.this.mAdTemplate);
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                public final String getTKReaderScene() {
                    return "tk_draw_card";
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                public final FrameLayout getTKContainer() {
                    return C13092c.this.f55312gp;
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
                    if (C13092c.this.f55313gq != null) {
                        C13092c.this.f55313gq.mo59279aO();
                    }
                    C13092c.this.f55312gp.setVisibility(8);
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: aE */
                public final void mo59193aE() {
                    if (C13092c.this.f55313gq != null) {
                        C13092c.this.f55313gq.mo59278aN();
                    }
                    C13092c.this.f55312gp.setVisibility(0);
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59201a(@Nullable C15252a c15252a) {
                    if (C13092c.this.f55300dB != null) {
                        C13092c.this.f55300dB.onAdClicked();
                    }
                    if (C13092c.this.f55303dR) {
                        return;
                    }
                    C13092c.m59473b(C13092c.this, true);
                    C13066d.m59257h(C13092c.this.mAdTemplate, 2, 2);
                    C13066d.m59249b(C13092c.this.mAdTemplate, 2);
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59187a(C14038ae.a aVar) {
                    aVar.width = C14445a.px2dip(C13092c.this.getContext(), C13092c.this.f55312gp.getWidth());
                    aVar.height = C14445a.px2dip(C13092c.this.getContext(), C13092c.this.f55312gp.getHeight());
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: a */
                public final void mo59197a(C14027a.a aVar) {
                    if (C13092c.this.f55300dB != null) {
                        String str = aVar.aps;
                        str.hashCode();
                        if (str.equals("adShowCallback")) {
                            C13092c.this.f55300dB.onAdShow();
                            if (C13092c.this.mAdTemplate == null || C13092c.this.mAdTemplate.mHasAdShow) {
                                return;
                            }
                            C13066d.m59256g(C13092c.this.mAdTemplate, 2, 2);
                            C13066d.m59244a(C13092c.this.mAdTemplate, 2);
                            C13092c.this.mAdTemplate.mHasAdShow = true;
                            return;
                        }
                        if (str.equals("adClickCallback")) {
                            C13092c.this.f55300dB.onAdClicked();
                            if (C13092c.this.f55303dR) {
                                return;
                            }
                            C13092c.m59473b(C13092c.this, true);
                            C13066d.m59257h(C13092c.this.mAdTemplate, 2, 2);
                            C13066d.m59249b(C13092c.this.mAdTemplate, 2);
                        }
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                /* JADX INFO: renamed from: aG */
                public final void mo59203aG() {
                    C13092c.this.m59475bS();
                    C13092c.this.m59476bT();
                    C13092c c13092c = C13092c.this;
                    c13092c.m59493L(c13092c.f55315gs);
                }

                @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
                public final String getRegisterViewKey() {
                    return "ksad-draw-card";
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bS */
    public void m59475bS() {
        C14177i c14177i = this.f55311go;
        if (c14177i != null) {
            c14177i.m65369a("setVideoPlayStatusCallback", (String) null, new AbstractC14103g() { // from class: com.kwad.components.ad.draw.view.c.4
                @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
                /* JADX INFO: renamed from: bV */
                public final void mo59497bV() {
                    if (C13092c.this.f55300dB != null) {
                        C13092c.this.f55300dB.onVideoPlayResume();
                    }
                    if (C13092c.this.f55308fZ) {
                        return;
                    }
                    C13092c.m59479c(C13092c.this, true);
                    C13065c.m59241j(C13092c.this.mAdTemplate);
                }

                @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
                /* JADX INFO: renamed from: bW */
                public final void mo59498bW() {
                    if (C13092c.this.f55300dB != null) {
                        C13092c.this.f55300dB.onVideoPlayPause();
                    }
                    if (C13092c.this.f55307fY) {
                        return;
                    }
                    C13092c.m59481d(C13092c.this, true);
                    C13065c.m59240i(C13092c.this.mAdTemplate);
                }

                @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
                /* JADX INFO: renamed from: a */
                public final void mo59496a(C14155y c14155y) {
                    if (C13092c.this.f55300dB != null) {
                        C13092c.this.f55300dB.onVideoPlayError();
                        C13065c.m59238b(C13092c.this.mAdTemplate, SystemClock.elapsedRealtime() - C13092c.this.f55306fX, "video play error");
                    }
                }

                @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
                /* JADX INFO: renamed from: bX */
                public final void mo59499bX() {
                    if (C13092c.this.f55300dB != null) {
                        C13092c.this.f55300dB.onVideoPlayEnd();
                    }
                    if (C13092c.this.f55310ga) {
                        return;
                    }
                    C13092c.m59483e(C13092c.this, true);
                    C13065c.m59242k(C13092c.this.mAdTemplate);
                }

                @Override // com.kwad.components.core.webview.tachikoma.p1042a.AbstractC14103g
                /* JADX INFO: renamed from: bY */
                public final void mo59500bY() {
                    if (C13092c.this.f55300dB != null) {
                        C13092c.this.f55300dB.onVideoPlayStart();
                        C13065c.m59237a(C13092c.this.mAdTemplate, SystemClock.elapsedRealtime() - C13092c.this.f55306fX);
                        C13092c.this.m59476bT();
                    }
                }
            });
        }
    }

    public final void setLifeStatue(String str) {
        C14177i c14177i = this.f55311go;
        if (c14177i != null) {
            c14177i.m65369a("setLifeStatus", str, (InterfaceC14522m) null);
        }
    }

    public final void setVideoSound(boolean z) {
        this.f55304fA = !z;
        this.f55314gr = true;
        m59476bT();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: bT */
    public void m59476bT() {
        if (this.f55311go != null) {
            C14144n c14144n = new C14144n();
            c14144n.aut = m59477bU();
            this.f55311go.m65369a("setVideoMuteStateListener", c14144n.toJson().toString(), (InterfaceC14522m) null);
        }
    }

    /* JADX INFO: renamed from: L */
    public final void m59493L(int i) {
        this.f55315gs = i;
        if (this.f55311go == null) {
            return;
        }
        a aVar = new a();
        aVar.status = this.f55315gs;
        aVar.f55322gv = this.f55301dF;
        this.f55311go.m65369a("setVideoPlayerStatus", aVar.toJson().toString(), (InterfaceC14522m) null);
    }

    /* JADX INFO: renamed from: bU */
    private boolean m59477bU() {
        if (this.f55314gr) {
            return this.f55304fA;
        }
        return C15132a.m68935ci(C15136e.m69168eO(this.mAdTemplate));
    }

    /* JADX INFO: renamed from: bQ */
    public final void m59494bQ() {
        this.f55301dF = true;
        m59493L(0);
    }
}

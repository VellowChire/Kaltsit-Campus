package com.kwad.components.p890ad.p894c.p899e;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.p1037t.C13958a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.jshandler.C14038ae;
import com.kwad.components.core.webview.jshandler.C14059az;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1043b.C14119o;
import com.kwad.components.core.webview.tachikoma.p1044c.C14144n;
import com.kwad.components.core.widget.C14202a;
import com.kwad.components.p890ad.p894c.C13042b;
import com.kwad.components.p890ad.p894c.p897c.C13047c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: renamed from: com.kwad.components.ad.c.e.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13053a extends AbstractC13055c {

    /* JADX INFO: renamed from: cA */
    private boolean f55050cA;

    /* JADX INFO: renamed from: dm */
    private FrameLayout f55051dm;

    /* JADX INFO: renamed from: dn */
    private boolean f55052dn;

    /* JADX INFO: renamed from: do */
    private C14059az f55053do;

    /* JADX INFO: renamed from: dp */
    private C14119o f55054dp;
    private Context mContext;

    public C13053a(Context context) {
        this.mContext = context.getApplicationContext();
    }

    @Override // com.kwad.components.p890ad.p894c.p898d.C13049a, com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        FrameLayout frameLayout = (FrameLayout) findViewById(C14385R.id.banner_full_tk_card_view);
        this.f55051dm = frameLayout;
        m59169b((ViewGroup) frameLayout.getParent());
    }

    /* JADX INFO: renamed from: b */
    private void m59169b(ViewGroup viewGroup) {
        if (C14969e.m68181Kg() || C14969e.m68180Kf() < 0.0f) {
            return;
        }
        C14202a c14202a = new C14202a(viewGroup.getContext(), viewGroup);
        viewGroup.addView(c14202a);
        c14202a.setViewCallback(new C14202a.a() { // from class: com.kwad.components.ad.c.e.a.1
            @Override // com.kwad.components.core.widget.C14202a.a
            /* JADX INFO: renamed from: ae */
            public final void mo59157ae() {
            }

            @Override // com.kwad.components.core.widget.C14202a.a
            /* JADX INFO: renamed from: af */
            public final void mo59158af() {
            }

            @Override // com.kwad.components.core.widget.C14202a.a
            public final void onWindowFocusChanged(boolean z) {
                if (C13053a.this.f55053do != null) {
                    if (z) {
                        C13053a.this.f55053do.m65090yB();
                        C14144n c14144n = new C14144n();
                        if (C13053a.this.f55052dn) {
                            C13053a c13053a = C13053a.this;
                            c14144n.aut = !c13053a.m59176f(c13053a.f55015cS.mAdTemplate.mIsAudioEnable);
                        } else {
                            c14144n.aut = false;
                        }
                        C13053a.this.f55054dp.m65181c(c14144n);
                        return;
                    }
                    C13053a c13053a2 = C13053a.this;
                    c13053a2.m59176f(c13053a2.f55015cS.mAdTemplate.mIsAudioEnable);
                    C13053a.this.f55053do.m65091yC();
                }
            }

            @Override // com.kwad.components.core.widget.C14202a.a
            /* JADX INFO: renamed from: b */
            public final void mo59159b(View view) {
                C14994c.m68249e("BannerFullTKCardPresenter ", "onViewVisible");
            }

            @Override // com.kwad.components.core.widget.C14202a.a
            /* JADX INFO: renamed from: aD */
            public final void mo59156aD() {
                C14994c.m68249e("BannerFullTKCardPresenter ", "onViewFirstInVisible");
            }
        });
        c14202a.m65458zM();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTkTemplateId() {
        return C15133b.m68993cQ(this.f55015cS.mAdTemplate).bannerTKInfo.templateId;
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final String getTKReaderScene() {
        return "tk_splash";
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    public final FrameLayout getTKContainer() {
        return this.f55051dm;
    }

    @Override // com.kwad.components.p890ad.p894c.p899e.AbstractC13055c, com.kwad.components.p890ad.p894c.p898d.C13049a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
    }

    @Override // com.kwad.components.p890ad.p894c.p899e.AbstractC13055c, com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        C14059az c14059az = this.f55053do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f55053do.m65089yA();
        }
        super.onUnbind();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        C14059az c14059az = this.f55053do;
        if (c14059az != null) {
            c14059az.m65094yz();
            this.f55053do.m65089yA();
        }
        this.f55051dm.setVisibility(8);
        C13042b c13042b = this.f55015cS;
        c13042b.f54983bY = true;
        c13042b.f54976bR.mo59063ad();
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: aE */
    public final void mo59193aE() {
        C13042b c13042b = this.f55015cS;
        if (c13042b.f54983bY) {
            return;
        }
        try {
            if (c13042b.f54979bU > 0) {
                C14478d.m66875b(C15136e.m69162eI(c13042b.mAdTemplate), 2, SystemClock.elapsedRealtime() - this.f55015cS.f54979bU);
            }
            C13047c.m59110a(this.f55015cS.mAdTemplate, SystemClock.elapsedRealtime() - this.f55015cS.f54979bU, 2, 2, false);
            C13047c.m59108a(this.f55015cS.mAdTemplate, 2, 2);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
        C14059az c14059az = this.f55053do;
        if (c14059az != null) {
            c14059az.m65090yB();
            this.f55053do.m65092yx();
            this.f55053do.m65093yy();
        }
        this.f55051dm.setVisibility(0);
    }

    @Override // com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59187a(C14038ae.a aVar) {
        aVar.width = C14445a.px2dip(getContext(), this.f55015cS.f54975bQ.getWidth());
        aVar.height = C14445a.px2dip(getContext(), this.f55015cS.f54975bQ.getHeight());
    }

    @Override // com.kwad.components.p890ad.p894c.p899e.AbstractC13055c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59188a(C14059az c14059az) {
        super.mo59188a(c14059az);
        this.f55053do = c14059az;
    }

    @Override // com.kwad.components.p890ad.p894c.p899e.AbstractC13055c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(m59167a(c15229b));
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private C14095z m59167a(C15229b c15229b) {
        return new C14095z(c15229b, (C13609d) null, new InterfaceC15249a() { // from class: com.kwad.components.ad.c.e.a.2
            @Override // com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a
            /* JADX INFO: renamed from: a */
            public final void mo59194a(C15252a c15252a) {
                if (c15252a != null) {
                    C13053a.this.f55015cS.f54975bQ.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.c.e.a.2.1
                        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                        public final void doTask() {
                            C13053a.this.f55015cS.m59059ab();
                            C13047c.m59122d(C13053a.this.f55015cS.mAdTemplate, 1, C13042b.m59054a(C13053a.this.f55015cS.mAdTemplate) ? 2 : 1);
                        }
                    });
                }
            }
        });
    }

    @Override // com.kwad.components.p890ad.p894c.p899e.AbstractC13055c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        this.f55053do.m65089yA();
        this.f55015cS.f54975bQ.removeAllViews();
        onDestroy();
        this.f55015cS.m59060ac();
        AdTemplate adTemplate = this.f55015cS.mAdTemplate;
        C13047c.m59125f(adTemplate, 1, C13042b.m59054a(adTemplate) ? 2 : 1);
    }

    @Override // com.kwad.components.p890ad.p894c.p899e.AbstractC13055c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59190a(C14119o c14119o) {
        this.f55054dp = c14119o;
        c14119o.m65180a(new C14119o.a() { // from class: com.kwad.components.ad.c.e.a.3
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.C14119o.a
            public final boolean isMuted() {
                boolean z;
                try {
                    if (!C14969e.m68182Kh() && C13958a.m64675aO(C13053a.this.f55015cS.mContext).m64679wD()) {
                        z = z;
                    } else if ((C13053a.this.f55015cS.f54977bS instanceof KSAdVideoPlayConfigImpl) && ((KSAdVideoPlayConfigImpl) C13053a.this.f55015cS.f54977bS).getVideoSoundValue() != 0) {
                        z = !C13053a.this.f55015cS.f54977bS.isVideoSoundEnable();
                    } else {
                        boolean z2 = C15132a.m68931ce(C15136e.m69168eO(C13053a.this.f55015cS.mAdTemplate)) ? false : true;
                        z = z2;
                    }
                    if (C13053a.this.f55015cS.mAdTemplate != null) {
                        C13053a.this.f55015cS.mAdTemplate.mIsAudioEnable = !z;
                    }
                    C13053a.this.f55052dn = z;
                    return z;
                } catch (Throwable unused) {
                    return true;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public boolean m59176f(boolean z) {
        if (!z) {
            C13958a.m64675aO(this.mContext).m64678bd(false);
            return false;
        }
        if (!C14969e.m68182Kh()) {
            if (C13958a.m64675aO(this.mContext).m64680wE()) {
                return !C13958a.m64675aO(this.mContext).m64679wD();
            }
            return C13958a.m64675aO(this.mContext).m64678bd(false);
        }
        if (!this.f55050cA) {
            this.f55050cA = C13958a.m64675aO(this.mContext).m64678bd(true);
        }
        return this.f55050cA;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onDestroy() {
        super.onDestroy();
    }
}

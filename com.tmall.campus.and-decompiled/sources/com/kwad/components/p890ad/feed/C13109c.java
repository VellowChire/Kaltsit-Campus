package com.kwad.components.p890ad.feed;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.anythink.network.p221ks.KSATConst;
import com.kwad.components.core.internal.api.C13758c;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.internal.api.InterfaceC13757b;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.p1037t.C13959b;
import com.kwad.components.core.p975d.C13589a;
import com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b;
import com.kwad.components.model.FeedType;
import com.kwad.components.p890ad.feed.monitor.C13115b;
import com.kwad.components.p890ad.feed.widget.AbstractViewOnClickListenerC13118c;
import com.kwad.components.p890ad.feed.widget.C13133r;
import com.kwad.components.p890ad.feed.widget.ViewOnClickListenerC13132q;
import com.kwad.components.p890ad.p920i.C13166b;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.core.AbstractKsFeedAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.commercial.convert.C14478d;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.diskcache.p1110b.C15000a;
import com.kwad.sdk.core.network.C15085e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1120j.AbstractC15066b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.utils.C15626n;
import com.kwad.sdk.wrapper.C15668m;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.components.ad.feed.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13109c extends AbstractKsFeedAd implements InterfaceC13756a {

    /* JADX INFO: renamed from: ce */
    private final KsAdVideoPlayConfig f55375ce;

    /* JADX INFO: renamed from: he */
    private KsFeedAd.AdInteractionListener f55377he;

    /* JADX INFO: renamed from: hf */
    private AbstractDialogInterfaceOnDismissListenerC14206b f55378hf;

    /* JADX INFO: renamed from: hg */
    private C13133r f55379hg;

    /* JADX INFO: renamed from: hh */
    private boolean f55380hh;
    private final AdInfo mAdInfo;

    @NonNull
    private final AdResultData mAdResultData;

    @NonNull
    private final AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: hi */
    private AtomicBoolean f55381hi = new AtomicBoolean(false);

    /* JADX INFO: renamed from: hj */
    private AtomicBoolean f55382hj = new AtomicBoolean(false);

    /* JADX INFO: renamed from: hk */
    private AtomicInteger f55383hk = new AtomicInteger(2);

    /* JADX INFO: renamed from: bz */
    private C13758c f55374bz = new C13758c();

    /* JADX INFO: renamed from: dH */
    private AbstractC15066b f55376dH = new AbstractC15066b() { // from class: com.kwad.components.ad.feed.c.1
        @Override // com.kwad.sdk.core.p1120j.AbstractC15066b
        /* JADX INFO: renamed from: aP */
        public final void mo59280aP() {
            C13109c.this.f55374bz.m63938h(C13109c.this);
        }

        @Override // com.kwad.sdk.core.p1120j.AbstractC15066b
        /* JADX INFO: renamed from: aQ */
        public final void mo59281aQ() {
            C13109c.this.f55374bz.m63939i(C13109c.this);
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.ad.feed.c$a */
    public interface a {
        /* JADX INFO: renamed from: e */
        void mo59551e(int i, String str);
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final boolean supportPushAd() {
        return true;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    public final AdTemplate getAdTemplate() {
        return this.mAdTemplate;
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: a */
    public final void mo59036a(InterfaceC13757b interfaceC13757b) {
        this.f55374bz.m63936a(interfaceC13757b);
    }

    @Override // com.kwad.components.core.internal.api.InterfaceC13756a
    /* JADX INFO: renamed from: b */
    public final void mo59037b(InterfaceC13757b interfaceC13757b) {
        this.f55374bz.m63937b(interfaceC13757b);
    }

    public C13109c(@NonNull AdResultData adResultData, boolean z) {
        this.mAdResultData = adResultData;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        this.mAdTemplate = adTemplateM69145r;
        adTemplateM69145r.mInitVoiceStatus = 1;
        this.mAdInfo = C15136e.m69168eO(adTemplateM69145r);
        this.f55380hh = z;
        this.f55375ce = new KSAdVideoPlayConfigImpl();
        C13166b.m60111gd().m60115a(this);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setVideoSoundEnable(boolean z) {
        this.f55375ce.setVideoSoundEnable(z);
        if (this.f55375ce.isVideoSoundEnable()) {
            this.mAdTemplate.mInitVoiceStatus = 2;
        } else {
            this.mAdTemplate.mInitVoiceStatus = 1;
        }
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void render(final KsFeedAd.AdRenderListener adRenderListener) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        C13115b.m59609r(this.mAdTemplate);
        if (this.f55382hj.get()) {
            if (this.f55378hf == null) {
                C15085e c15085e = C15085e.aTj;
                adRenderListener.onAdRenderFailed(c15085e.errorCode, c15085e.msg);
                this.f55382hj.set(false);
                this.f55381hi.set(false);
                return;
            }
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.feed.c.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    try {
                        C14478d.m66876e(C15136e.m69162eI(C13109c.this.mAdTemplate), SystemClock.elapsedRealtime() - jElapsedRealtime);
                    } catch (Throwable th) {
                        ServiceProvider.reportSdkCaughtException(th);
                    }
                    adRenderListener.onAdRenderSuccess(C13109c.this.f55378hf);
                    C13115b.m59588a(2, C13109c.this.mAdTemplate, C15132a.m68878bh(C13109c.this.mAdInfo), C13109c.this.f55383hk.get());
                }
            });
            return;
        }
        if (this.f55381hi.get()) {
            return;
        }
        final long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        final int i = C15133b.m69006dD(this.mAdTemplate) ? 3 : 2;
        this.f55381hi.set(true);
        m59550a(new a() { // from class: com.kwad.components.ad.feed.c.3
            @Override // com.kwad.components.p890ad.feed.C13109c.a
            /* JADX INFO: renamed from: e */
            public final void mo59551e(int i2, String str) {
                C13115b.m59592a(C13109c.this.getAdTemplate(), i2, i, SystemClock.elapsedRealtime() - jElapsedRealtime2, str);
                C13109c.this.f55383hk.set(i2);
                C13109c.this.f55382hj.set(true);
                try {
                    if (adRenderListener != null) {
                        if (C13109c.this.f55378hf == null) {
                            KsFeedAd.AdRenderListener adRenderListener2 = adRenderListener;
                            C15085e c15085e2 = C15085e.aTj;
                            adRenderListener2.onAdRenderFailed(c15085e2.errorCode, c15085e2.msg);
                        } else {
                            C15599by.runOnUiThread(new Runnable() { // from class: com.kwad.components.ad.feed.c.3.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    try {
                                        C14478d.m66876e(C15136e.m69162eI(C13109c.this.mAdTemplate), SystemClock.elapsedRealtime() - jElapsedRealtime);
                                    } catch (Throwable th) {
                                        ServiceProvider.reportSdkCaughtException(th);
                                    }
                                    AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                                    adRenderListener.onAdRenderSuccess(C13109c.this.f55378hf);
                                    C13115b.m59588a(2, C13109c.this.mAdTemplate, C15132a.m68878bh(C13109c.this.mAdInfo), C13109c.this.f55383hk.get());
                                }
                            });
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    @SuppressLint({"WrongConstant"})
    public final void setVideoPlayConfig(@Nullable KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                this.f55375ce.setVideoSoundEnable(kSAdVideoPlayConfigImpl.isVideoSoundEnable());
            }
            if (kSAdVideoPlayConfigImpl.getVideoAutoPlayType() != 0) {
                this.f55375ce.setVideoAutoPlayType(kSAdVideoPlayConfigImpl.getVideoAutoPlayType());
            } else if (kSAdVideoPlayConfigImpl.getDataFlowAutoStartValue() != 0) {
                this.f55375ce.setDataFlowAutoStart(kSAdVideoPlayConfigImpl.isDataFlowAutoStart());
            } else {
                this.f55375ce.setDataFlowAutoStart(C14969e.m68128JW());
                try {
                    this.f55375ce.setVideoAutoPlayType(0);
                } catch (NoSuchMethodError unused) {
                } catch (Throwable th) {
                    C13589a.reportSdkCaughtException(th);
                }
            }
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = this.f55378hf;
            if (abstractDialogInterfaceOnDismissListenerC14206b instanceof ViewOnClickListenerC13132q) {
                ((ViewOnClickListenerC13132q) abstractDialogInterfaceOnDismissListenerC14206b).setVideoPlayConfig(this.f55375ce);
            }
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b2 = this.f55378hf;
            if (abstractDialogInterfaceOnDismissListenerC14206b2 instanceof C13133r) {
                ((C13133r) abstractDialogInterfaceOnDismissListenerC14206b2).setVideoPlayConfig(this.f55375ce);
            }
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b3 = this.f55378hf;
            if (abstractDialogInterfaceOnDismissListenerC14206b3 instanceof AbstractViewOnClickListenerC13118c) {
                ((AbstractViewOnClickListenerC13118c) abstractDialogInterfaceOnDismissListenerC14206b3).setVideoPlayConfig(this.f55375ce);
            }
        }
        if (isVideoSoundEnable()) {
            this.mAdTemplate.mInitVoiceStatus = 2;
        } else {
            this.mAdTemplate.mInitVoiceStatus = 1;
        }
    }

    private boolean isVideoSoundEnable() {
        KsAdVideoPlayConfig ksAdVideoPlayConfig = this.f55375ce;
        if (ksAdVideoPlayConfig instanceof KSAdVideoPlayConfigImpl) {
            KSAdVideoPlayConfigImpl kSAdVideoPlayConfigImpl = (KSAdVideoPlayConfigImpl) ksAdVideoPlayConfig;
            if (kSAdVideoPlayConfigImpl.getVideoSoundValue() != 0) {
                return kSAdVideoPlayConfigImpl.isVideoSoundEnable();
            }
        }
        return C15132a.m68934ch(this.mAdInfo);
    }

    /* JADX INFO: renamed from: a */
    public final void m59550a(@NonNull final a aVar) {
        Context context = ServiceProvider.getContext();
        this.mAdTemplate.loadType = 2;
        this.f55381hi.set(true);
        AbstractDialogInterfaceOnDismissListenerC14206b<?, ?> abstractDialogInterfaceOnDismissListenerC14206bM59539C = m59539C(context);
        this.f55378hf = abstractDialogInterfaceOnDismissListenerC14206bM59539C;
        if (abstractDialogInterfaceOnDismissListenerC14206bM59539C != null) {
            if (abstractDialogInterfaceOnDismissListenerC14206bM59539C instanceof ViewOnClickListenerC13132q) {
                ViewOnClickListenerC13132q viewOnClickListenerC13132q = (ViewOnClickListenerC13132q) abstractDialogInterfaceOnDismissListenerC14206bM59539C;
                viewOnClickListenerC13132q.setPreloadListener(new ViewOnClickListenerC13132q.a() { // from class: com.kwad.components.ad.feed.c.4
                    @Override // com.kwad.components.p890ad.feed.widget.ViewOnClickListenerC13132q.a
                    /* JADX INFO: renamed from: e */
                    public final void mo59552e(int i, String str) {
                        C13109c c13109c = C13109c.this;
                        c13109c.m59542a(c13109c.f55378hf, false);
                        C13109c.this.f55382hj.set(true);
                        aVar.mo59551e(i, str);
                    }
                });
                viewOnClickListenerC13132q.mo59628d(this.mAdResultData);
                return;
            } else {
                if (abstractDialogInterfaceOnDismissListenerC14206bM59539C instanceof C13133r) {
                    C13133r c13133r = (C13133r) abstractDialogInterfaceOnDismissListenerC14206bM59539C;
                    c13133r.setTKLoadListener(new C13133r.a() { // from class: com.kwad.components.ad.feed.c.5
                        @Override // com.kwad.components.p890ad.feed.widget.C13133r.a
                        /* JADX INFO: renamed from: e */
                        public final void mo59553e(int i, String str) {
                            C13109c c13109c = C13109c.this;
                            c13109c.m59542a(c13109c.f55378hf, false);
                            C13109c.this.f55382hj.set(true);
                            aVar.mo59551e(i, str);
                        }
                    });
                    c13133r.mo59628d(this.mAdResultData);
                    return;
                }
                abstractDialogInterfaceOnDismissListenerC14206bM59539C.mo59628d(this.mAdResultData);
                AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = this.f55378hf;
                if (abstractDialogInterfaceOnDismissListenerC14206b instanceof AbstractViewOnClickListenerC13118c) {
                    ((AbstractViewOnClickListenerC13118c) abstractDialogInterfaceOnDismissListenerC14206b).m59667b(this.f55375ce);
                }
                m59542a(this.f55378hf, true);
                this.f55382hj.set(true);
                aVar.mo59551e(1, "");
                return;
            }
        }
        this.f55382hj.set(false);
        this.f55381hi.set(false);
        aVar.mo59551e(1, "render Failed");
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setAdInteractionListener(KsFeedAd.AdInteractionListener adInteractionListener) {
        this.f55377he = adInteractionListener;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getECPM() {
        return C15132a.m68814aX(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setBidEcpm(int i) {
        setBidEcpm(i, -1L);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void setBidEcpm(long j, long j2) {
        AdTemplate adTemplate = this.mAdTemplate;
        adTemplate.mBidEcpm = j;
        C14552c.m67187m(adTemplate, j2);
    }

    @Override // com.kwad.sdk.api.BaseKSAd
    public final Map<String, Object> getMediaExtraInfo() {
        HashMap map = new HashMap();
        if (C14969e.m68121JP()) {
            map.put(KSATConst.KS_LLS_ID, Long.valueOf(this.mAdTemplate.llsid));
        }
        return map;
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final void reportAdExposureFailed(int i, AdExposureFailedReason adExposureFailedReason) {
        C14552c.m67122a(this.mAdTemplate, i, adExposureFailedReason);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getMaterialType() {
        return C15132a.m68881bk(this.mAdInfo);
    }

    @Override // com.kwad.sdk.api.KsFeedAd
    public final int getInteractionType() {
        return C15132a.m68813aW(this.mAdInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
    @Override // com.kwad.sdk.api.core.AbstractKsFeedAd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View getFeedView2(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (context == null || !C15472o.m70427Gs().m70448Fx()) {
            return null;
        }
        try {
            Context contextWrapContextIfNeed = C15668m.wrapContextIfNeed(context);
            C14477c.m66871cg(this.mAdTemplate);
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b = this.f55378hf;
            if (abstractDialogInterfaceOnDismissListenerC14206b != null) {
                try {
                    if (abstractDialogInterfaceOnDismissListenerC14206b.getParent() instanceof ViewGroup) {
                        ((ViewGroup) this.f55378hf.getParent()).removeView(this.f55378hf);
                    }
                } catch (NullPointerException unused) {
                }
                try {
                    C14478d.m66877f(C15136e.m69162eI(this.mAdTemplate), SystemClock.elapsedRealtime() - jElapsedRealtime);
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
                return this.f55378hf;
            }
            m59545cd();
            this.mAdTemplate.loadType = 1;
            AbstractDialogInterfaceOnDismissListenerC14206b<?, ?> abstractDialogInterfaceOnDismissListenerC14206bM59539C = m59539C(contextWrapContextIfNeed);
            this.f55378hf = abstractDialogInterfaceOnDismissListenerC14206bM59539C;
            if (abstractDialogInterfaceOnDismissListenerC14206bM59539C == null) {
                return null;
            }
            abstractDialogInterfaceOnDismissListenerC14206bM59539C.mo59628d(this.mAdResultData);
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b2 = this.f55378hf;
            if (abstractDialogInterfaceOnDismissListenerC14206b2 instanceof AbstractViewOnClickListenerC13118c) {
                ((AbstractViewOnClickListenerC13118c) abstractDialogInterfaceOnDismissListenerC14206b2).m59667b(this.f55375ce);
            }
            AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b3 = this.f55378hf;
            if (abstractDialogInterfaceOnDismissListenerC14206b3 instanceof ViewOnClickListenerC13132q) {
                m59542a(abstractDialogInterfaceOnDismissListenerC14206b3, false);
            } else {
                m59542a(abstractDialogInterfaceOnDismissListenerC14206b3, true);
            }
            try {
                C14478d.m66877f(C15136e.m69162eI(this.mAdTemplate), SystemClock.elapsedRealtime() - jElapsedRealtime);
            } catch (Throwable th2) {
                ServiceProvider.reportSdkCaughtException(th2);
            }
            return this.f55378hf;
        } catch (Throwable th3) {
            if (!C15472o.m70427Gs().m70445Fu()) {
            }
        }
        if (!C15472o.m70427Gs().m70445Fu()) {
            ServiceProvider.reportSdkCaughtException(th3);
            return null;
        }
        throw th3;
    }

    /* JADX INFO: renamed from: cd */
    private void m59545cd() {
        if (this.mAdTemplate != null) {
            C15000a.m68327Lx().remove("feed_ad_cache_" + this.mAdTemplate.posId);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: C */
    private AbstractDialogInterfaceOnDismissListenerC14206b<?, ?> m59539C(Context context) {
        AbstractDialogInterfaceOnDismissListenerC14206b<?, ?> abstractDialogInterfaceOnDismissListenerC14206bM59534a;
        int width = this.mAdTemplate.mAdScene.getWidth();
        if (width < C14969e.m68204a(C14967c.aPK) * ((double) C15626n.getScreenWidth(context))) {
            int iM68881bk = C15132a.m68881bk(this.mAdInfo);
            AdTemplate adTemplate = this.mAdTemplate;
            C13115b.m59589a(width, iM68881bk, adTemplate.type, adTemplate);
        }
        if (C15133b.m69006dD(this.mAdTemplate)) {
            C13133r c13133r = new C13133r(C15668m.wrapContextIfNeed(context));
            this.f55379hg = c13133r;
            c13133r.setWidth(width);
            this.f55379hg.setVideoPlayConfig(this.f55375ce);
            abstractDialogInterfaceOnDismissListenerC14206bM59534a = this.f55379hg;
        } else if (this.f55380hh && C15133b.m69005dC(this.mAdTemplate)) {
            try {
                context = C15668m.wrapContextIfNeed(context);
                ViewOnClickListenerC13132q viewOnClickListenerC13132q = new ViewOnClickListenerC13132q(context);
                viewOnClickListenerC13132q.setWidth(width);
                viewOnClickListenerC13132q.setVideoPlayConfig(this.f55375ce);
                abstractDialogInterfaceOnDismissListenerC14206bM59534a = viewOnClickListenerC13132q;
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
                abstractDialogInterfaceOnDismissListenerC14206bM59534a = null;
            }
        } else {
            int iM68881bk2 = C15132a.m68881bk(this.mAdInfo);
            AdTemplate adTemplate2 = this.mAdTemplate;
            abstractDialogInterfaceOnDismissListenerC14206bM59534a = C13108b.m59534a(context, FeedType.fromInt(adTemplate2.type, adTemplate2.defaultType), iM68881bk2);
        }
        if (abstractDialogInterfaceOnDismissListenerC14206bM59534a != null) {
            if (!(abstractDialogInterfaceOnDismissListenerC14206bM59534a instanceof C13133r)) {
                abstractDialogInterfaceOnDismissListenerC14206bM59534a.setMargin(C14445a.m66635a(context, 16.0f));
            }
            abstractDialogInterfaceOnDismissListenerC14206bM59534a.setPageExitListener(this.f55376dH);
        }
        return abstractDialogInterfaceOnDismissListenerC14206bM59534a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m59542a(final AbstractDialogInterfaceOnDismissListenerC14206b abstractDialogInterfaceOnDismissListenerC14206b, final boolean z) {
        if (abstractDialogInterfaceOnDismissListenerC14206b == null) {
            return;
        }
        abstractDialogInterfaceOnDismissListenerC14206b.setInnerAdInteractionListener(new AbstractDialogInterfaceOnDismissListenerC14206b.a() { // from class: com.kwad.components.ad.feed.c.6
            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onAdClicked() {
                if (C13109c.this.f55377he != null) {
                    C13109c.this.f55377he.onAdClicked();
                }
                C13115b.m59588a(4, C13109c.this.mAdTemplate, C15132a.m68878bh(C13109c.this.mAdInfo), z ? 1 : 2);
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onAdShow() {
                C13115b.m59610s(C13109c.this.mAdTemplate);
                C14477c.m66872ch(C13109c.this.mAdTemplate);
                if (C13109c.this.f55377he != null) {
                    C13109c.this.f55377he.onAdShow();
                }
                C13115b.m59588a(3, C13109c.this.mAdTemplate, C15132a.m68878bh(C13109c.this.mAdInfo), z ? 1 : 2);
                if (z) {
                    C14554b c14554b = new C14554b();
                    C14543a.a aVar = new C14543a.a();
                    FeedType feedTypeFromInt = FeedType.fromInt(C13109c.this.mAdTemplate.type, C13109c.this.mAdTemplate.defaultType);
                    if (feedTypeFromInt == FeedType.FEED_TYPE_TEXT_NEW) {
                        feedTypeFromInt = FeedType.FEED_TYPE_TEXT_BELOW;
                    }
                    aVar.templateId = String.valueOf(feedTypeFromInt.getType());
                    aVar.aLh = String.valueOf(feedTypeFromInt.getFeedDefaultType() == null ? 0 : feedTypeFromInt.getFeedDefaultType().getDefaultType());
                    c14554b.m67223b(aVar);
                    c14554b.m67247z(C13109c.this.f55378hf.getHeight(), C13109c.this.f55378hf.getWidth());
                    C13959b.m64682wF().m64683a(C13109c.this.mAdTemplate, null, c14554b);
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDislikeClicked() {
                if (C13109c.this.f55377he != null) {
                    C13109c.this.f55377he.onDislikeClicked();
                    try {
                        if (abstractDialogInterfaceOnDismissListenerC14206b.getParent() instanceof ViewGroup) {
                            ((ViewGroup) abstractDialogInterfaceOnDismissListenerC14206b.getParent()).removeView(abstractDialogInterfaceOnDismissListenerC14206b);
                        }
                    } catch (Exception e) {
                        C14994c.printStackTrace(e);
                    }
                }
                C13115b.m59588a(5, C13109c.this.mAdTemplate, C15132a.m68878bh(C13109c.this.mAdInfo), z ? 1 : 2);
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDownloadTipsDialogShow() {
                if (C13109c.this.f55377he != null) {
                    try {
                        C13109c.this.f55377he.onDownloadTipsDialogShow();
                    } catch (Throwable unused) {
                    }
                }
            }

            @Override // com.kwad.components.core.widget.AbstractDialogInterfaceOnDismissListenerC14206b.a
            public final void onDownloadTipsDialogDismiss() {
                if (C13109c.this.f55377he != null) {
                    try {
                        C13109c.this.f55377he.onDownloadTipsDialogDismiss();
                    } catch (Throwable unused) {
                    }
                }
            }
        });
    }
}

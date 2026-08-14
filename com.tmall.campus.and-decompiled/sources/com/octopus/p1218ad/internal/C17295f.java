package com.octopus.p1218ad.internal;

import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.p1259b.C17225a;
import com.octopus.p1218ad.internal.p1259b.C17230f;
import com.octopus.p1218ad.internal.p1259b.InterfaceC17226b;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a;
import com.octopus.p1218ad.internal.p1264e.C17288b;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.octopus.ad.internal.f */
/* JADX INFO: compiled from: AdViewRequestManagerImpl.java */
/* JADX INFO: loaded from: classes6.dex */
class C17295f extends AbstractC17308s {

    /* JADX INFO: renamed from: a */
    private final SoftReference<AbstractViewTreeObserverOnGlobalLayoutListenerC17287a> f64148a;

    /* JADX INFO: renamed from: b */
    private C17225a f64149b;

    /* JADX INFO: renamed from: c */
    private String f64150c;

    public C17295f(AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a, String str) {
        C17177f.m74453d("OctopusAd_Time", "AdViewRequestManagerImpl 开始");
        this.f64148a = new SoftReference<>(abstractViewTreeObserverOnGlobalLayoutListenerC17287a);
        this.f64150c = str;
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74777a() {
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64148a.get();
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a == null || m75511d() == null) {
            C17238f.m75102e(C17238f.f63732a, "Before execute request manager, you should set ad request!");
            return;
        }
        try {
            if (C17306q.m75560a().m75589c()) {
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher().mo74684a(80005);
                return;
            }
            this.f64149b = new C17225a(m75511d());
            C17177f.m74453d("OctopusAd_Time", "new AdRequestImpl");
            m75609e();
            this.f64149b.m74726a(this);
            this.f64149b.m74727a(this.f64150c);
            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher().mo74690c();
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    @Override // com.octopus.p1218ad.internal.AbstractC17308s
    /* JADX INFO: renamed from: c */
    public void mo74782c() {
        if (this.f64149b != null) {
            this.f64149b = null;
        }
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: b */
    public C17253d mo74781b() {
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64148a.get();
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a != null) {
            return abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdParameters();
        }
        return null;
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74778a(int i) {
        m75610f();
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64148a.get();
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a == null || abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher() == null) {
            return;
        }
        C17177f.m74453d("OctopusAd_Time", "send onAdFailedToLoad");
        abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher().mo74684a(i);
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74780a(C17230f c17230f) {
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64148a.get();
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a != null) {
            if (c17230f == null || !c17230f.m75024u()) {
                C17238f.m75101d(C17238f.f63736e, C17238f.m75089a(C17080R.string.response_no_ads));
                if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher() != null) {
                    abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher().mo74684a(80100);
                    return;
                }
                return;
            }
            C17177f.m74453d("OctopusAd_Time", "handleStandardAds");
            m75509a(abstractViewTreeObserverOnGlobalLayoutListenerC17287a, c17230f);
        }
    }

    /* JADX INFO: renamed from: d */
    public C17225a.a m75511d() {
        if (this.f64148a.get() != null) {
            return this.f64148a.get().getAdRequest();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m75509a(final AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a, final C17230f c17230f) {
        try {
            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.setServerResponse(c17230f);
            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdParameters().m75169a(false);
            m75510a(new InterfaceC17226b() { // from class: com.octopus.ad.internal.f.1
                @Override // com.octopus.p1218ad.internal.p1259b.InterfaceC17226b
                /* JADX INFO: renamed from: b */
                public NativeAdResponse mo74738b() {
                    return null;
                }

                @Override // com.octopus.p1218ad.internal.p1259b.InterfaceC17226b
                /* JADX INFO: renamed from: a */
                public EnumC17305p mo74737a() {
                    return abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getMediaType();
                }

                @Override // com.octopus.p1218ad.internal.p1259b.InterfaceC17226b
                /* JADX INFO: renamed from: c */
                public int mo74739c() {
                    return c17230f.m75020q();
                }

                @Override // com.octopus.p1218ad.internal.p1259b.InterfaceC17226b
                /* JADX INFO: renamed from: d */
                public String mo74740d() {
                    return c17230f.m75022s();
                }

                @Override // com.octopus.p1218ad.internal.p1259b.InterfaceC17226b
                /* JADX INFO: renamed from: e */
                public long mo74741e() {
                    return c17230f.m75023t();
                }
            });
            C17288b c17288b = new C17288b(abstractViewTreeObserverOnGlobalLayoutListenerC17287a);
            c17288b.m75476a(c17230f);
            if (c17230f.m74971a() != null && c17230f.m74971a().m73577i() != null) {
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75431a(c17230f.m74971a().m73577i(), c17230f.m75019p() > 0 ? c17230f.m75019p() / 640.0f : 1.0f);
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75429a(c17230f.m74996an(), c17230f.m75019p());
            } else {
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75430a(c17230f.m74995am(), c17230f.m74996an(), c17230f.m75019p());
            }
            C17288b c17288bM75480c = c17288b;
            if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getMediaType() != EnumC17305p.INTERSTITIAL) {
                c17288bM75480c = c17288b;
                if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getMediaType() != EnumC17305p.FULLSCREEN) {
                    c17288bM75480c = abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getMediaType() == EnumC17305p.REWARD ? c17288b : c17288b.m75480c();
                }
            }
            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher().mo74687a(c17288bM75480c);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            C17238f.m75102e(C17238f.f63732a, "Exception initializing the view: " + e.getMessage());
            mo74778a(80001);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75510a(InterfaceC17226b interfaceC17226b) {
        m75610f();
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f64148a.get();
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a != null) {
            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher().mo74686a(interfaceC17226b);
        }
    }
}

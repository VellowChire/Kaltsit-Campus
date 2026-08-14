package com.octopus.p1218ad.internal.p1259b;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.octopus.p1218ad.IBidding;
import com.octopus.p1218ad.NativeAdListener;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.C17232c;
import com.octopus.p1218ad.internal.C17253d;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.InterfaceC17194a;
import com.octopus.p1218ad.internal.InterfaceC17224b;
import com.octopus.p1218ad.internal.p1259b.C17225a;
import com.octopus.p1218ad.internal.p1260c.C17234b;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17242j;
import com.octopus.p1218ad.internal.p1260c.C17245m;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import com.octopus.p1218ad.internal.p1260c.C17251s;
import com.octopus.p1218ad.internal.p1264e.InterfaceC17289c;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.utils.ThreadUtils;

/* JADX INFO: renamed from: com.octopus.ad.internal.b.c */
/* JADX INFO: compiled from: NativeAdRequestImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17227c extends C17225a implements IBidding, InterfaceC17194a {

    /* JADX INFO: renamed from: b */
    public C17232c f63318b;

    /* JADX INFO: renamed from: c */
    private NativeAdListener f63319c;

    /* JADX INFO: renamed from: d */
    private a f63320d;

    /* JADX INFO: renamed from: e */
    private boolean f63321e;

    /* JADX INFO: renamed from: f */
    private boolean f63322f;

    /* JADX INFO: renamed from: g */
    private Context f63323g;

    /* JADX INFO: renamed from: h */
    private C17253d f63324h;

    /* JADX INFO: renamed from: i */
    private int f63325i;

    /* JADX INFO: renamed from: j */
    private String f63326j;

    /* JADX INFO: renamed from: k */
    private final String f63327k;

    /* JADX INFO: renamed from: l */
    private String f63328l;

    /* JADX INFO: renamed from: m */
    private long f63329m;

    /* JADX INFO: renamed from: n */
    private long f63330n;

    /* JADX INFO: renamed from: o */
    private boolean f63331o = false;

    /* JADX INFO: renamed from: p */
    private boolean f63332p = false;

    /* JADX INFO: renamed from: k */
    public void m74771k() {
    }

    public C17227c(Context context, String str, EnumC17305p enumC17305p, String str2) {
        this.f63323g = context;
        this.f63327k = str2;
        C17234b.m75051a(context.getApplicationContext());
        C17251s.m75157a(context.getApplicationContext());
        C17245m.m75134a(context.getApplicationContext());
        C17253d c17253d = new C17253d(context, C17248p.m75147a());
        this.f63324h = c17253d;
        c17253d.m75173b(str);
        this.f63324h.m75165a(1);
        this.f63324h.m75167a(enumC17305p);
        C17232c c17232c = new C17232c(this);
        this.f63318b = c17232c;
        c17232c.m75041a(-1, str2);
        this.f63320d = new a();
    }

    /* JADX INFO: renamed from: c */
    public boolean m74760c() {
        return this.f63324h.m75195p();
    }

    /* JADX INFO: renamed from: a */
    public void m74755a(boolean z) {
        this.f63324h.m75182d(z);
    }

    /* JADX INFO: renamed from: b */
    public void m74758b(boolean z) {
        m74755a(z);
    }

    /* JADX INFO: renamed from: b */
    public void m74757b(String str) {
        this.f63324h.m75173b(str);
    }

    /* JADX INFO: renamed from: d */
    public String m74761d() {
        return this.f63324h.m75175c();
    }

    /* JADX INFO: renamed from: e */
    public int m74763e() {
        return this.f63325i;
    }

    /* JADX INFO: renamed from: a */
    public void m74752a(int i) {
        this.f63325i = i;
    }

    /* JADX INFO: renamed from: f */
    public String m74765f() {
        return this.f63326j;
    }

    /* JADX INFO: renamed from: c */
    public void m74759c(String str) {
        this.f63326j = str;
    }

    /* JADX INFO: renamed from: a */
    public void m74753a(long j) {
        C17306q.f64216y = j;
        this.f63329m = j;
    }

    /* JADX INFO: renamed from: g */
    public boolean m74767g() {
        return this.f63331o;
    }

    /* JADX INFO: renamed from: h */
    public boolean m74768h() {
        return System.currentTimeMillis() - this.f63330n < this.f63329m;
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendWinNotice(int i) {
        NativeAdResponse nativeAdResponse;
        try {
            a aVar = this.f63320d;
            if (aVar == null || (nativeAdResponse = aVar.f63334b) == null) {
                return;
            }
            ((C17229e) nativeAdResponse).m74891b(i);
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }

    @Override // com.octopus.p1218ad.IBidding
    public void sendLossNotice(int i, String str, String str2) {
        NativeAdResponse nativeAdResponse;
        try {
            a aVar = this.f63320d;
            if (aVar == null || (nativeAdResponse = aVar.f63334b) == null) {
                return;
            }
            C17229e c17229e = (C17229e) nativeAdResponse;
            c17229e.m74881a(i, str, str2);
            c17229e.m74905g();
        } catch (Throwable th) {
            C17177f.m74450a("OctopusAd", "A Throwable Caught", th);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m74762d(String str) {
        this.f63324h.m75178c(str);
    }

    /* JADX INFO: renamed from: i */
    public String m74769i() {
        if (!TextUtils.isEmpty(this.f63324h.m75185f())) {
            return this.f63324h.m75185f();
        }
        return this.f63324h.m75164a();
    }

    /* JADX INFO: renamed from: e */
    public void m74764e(String str) {
        this.f63324h.m75181d(str);
    }

    /* JADX INFO: renamed from: a */
    public void m74754a(NativeAdListener nativeAdListener) {
        this.f63319c = nativeAdListener;
    }

    /* JADX INFO: renamed from: j */
    public C17253d m74770j() {
        return this.f63324h;
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17194a
    public EnumC17305p getMediaType() {
        return this.f63324h.m75196q();
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17194a
    /* JADX INFO: renamed from: a */
    public boolean mo74627a() {
        return this.f63324h.m75197r();
    }

    /* JADX INFO: renamed from: a */
    public boolean m74756a(C17225a.a aVar) {
        if (this.f63332p) {
            C17238f.m75102e(C17238f.f63743l, "Still loading last nativead ad , won't load a new ad");
            return false;
        }
        m74771k();
        if (this.f63324h.m75197r()) {
            this.f63318b.m75040a();
            this.f63318b.m75045c();
            this.f63318b.m75042a(this.f63327k);
            this.f63332p = true;
            return true;
        }
        a aVar2 = this.f63320d;
        if (aVar2 != null) {
            aVar2.mo74684a(MediationConstant.ErrorCode.ADN_INIT_FAIL);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.b.c$a */
    /* JADX INFO: compiled from: NativeAdRequestImpl.java */
    public class a implements InterfaceC17224b, C17242j.c {

        /* JADX INFO: renamed from: a */
        C17242j f63333a;

        /* JADX INFO: renamed from: b */
        NativeAdResponse f63334b;

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74685a(long j) {
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74687a(InterfaceC17289c interfaceC17289c) {
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74688a(boolean z) {
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: b */
        public void mo74689b() {
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: c */
        public void mo74690c() {
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: d */
        public void mo74691d() {
        }

        private a() {
        }

        @Override // com.octopus.p1218ad.internal.p1260c.C17242j.c
        /* JADX INFO: renamed from: e */
        public void mo74774e() {
            if (C17227c.this.f63319c != null) {
                C17227c.this.f63319c.onAdLoaded(this.f63334b);
            }
            this.f63333a = null;
            this.f63334b = null;
            C17227c.this.f63332p = false;
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74686a(InterfaceC17226b interfaceC17226b) {
            if (!interfaceC17226b.mo74737a().equals(EnumC17305p.NATIVE) && !interfaceC17226b.mo74737a().equals(EnumC17305p.BANNER) && !interfaceC17226b.mo74737a().equals(EnumC17305p.DRAW)) {
                mo74684a(80103);
                return;
            }
            final NativeAdResponse nativeAdResponseMo74738b = interfaceC17226b.mo74738b();
            if (nativeAdResponseMo74738b == null) {
                return;
            }
            this.f63334b = nativeAdResponseMo74738b;
            C17229e c17229e = (C17229e) nativeAdResponseMo74738b;
            c17229e.m74885a(C17227c.this);
            c17229e.m74888a(C17227c.this.m74769i());
            c17229e.m74883a(C17227c.this.f63323g);
            if (C17227c.this.f63324h.m75191l()) {
                c17229e.m74906h();
                return;
            }
            if (c17229e.m74879a() != 1) {
                C17227c.this.f63331o = true;
                C17227c.this.f63330n = System.currentTimeMillis();
                C17227c.this.m74752a(interfaceC17226b.mo74739c());
                C17227c.this.m74759c(interfaceC17226b.mo74740d());
                C17227c.this.m74753a(interfaceC17226b.mo74741e());
                C17227c.this.m74766f(nativeAdResponseMo74738b.getLandingPageUrl());
                c17229e.m74882a(C17227c.this.f63330n, C17227c.this.f63329m);
                if (!C17227c.this.f63321e && !C17227c.this.f63322f) {
                    if (C17227c.this.f63319c != null) {
                        C17227c.this.f63319c.onAdLoaded(nativeAdResponseMo74738b);
                    }
                    C17227c.this.f63332p = false;
                    return;
                }
                this.f63333a = new C17242j();
                if (C17227c.this.f63321e) {
                    this.f63333a.m75111a(new C17242j.b() { // from class: com.octopus.ad.internal.b.c.a.1
                        @Override // com.octopus.p1218ad.internal.p1260c.C17242j.b
                        /* JADX INFO: renamed from: a */
                        public void mo74776a(Bitmap bitmap) {
                            nativeAdResponseMo74738b.setImage(bitmap);
                        }

                        @Override // com.octopus.p1218ad.internal.p1260c.C17242j.b
                        /* JADX INFO: renamed from: a */
                        public void mo74775a() {
                            C17238f.m75102e(C17238f.f63736e, "Image downloading logFailed for url " + nativeAdResponseMo74738b.getImageUrl());
                        }
                    }, nativeAdResponseMo74738b.getImageUrl());
                }
                if (C17227c.this.f63322f) {
                    this.f63333a.m75111a(new C17242j.b() { // from class: com.octopus.ad.internal.b.c.a.2
                        @Override // com.octopus.p1218ad.internal.p1260c.C17242j.b
                        /* JADX INFO: renamed from: a */
                        public void mo74776a(Bitmap bitmap) {
                            nativeAdResponseMo74738b.setIcon(bitmap);
                        }

                        @Override // com.octopus.p1218ad.internal.p1260c.C17242j.b
                        /* JADX INFO: renamed from: a */
                        public void mo74775a() {
                            C17238f.m75102e(C17238f.f63736e, "Image downloading logFailed for url " + nativeAdResponseMo74738b.getIconUrl());
                        }
                    }, nativeAdResponseMo74738b.getIconUrl());
                }
                this.f63333a.m75112a(this);
                this.f63333a.m75109a();
                return;
            }
            mo74684a(80100);
            c17229e.m74905g();
            if (c17229e.m74907i()) {
                return;
            }
            C17225a.m74712b(c17229e.m74890b());
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74684a(final int i) {
            ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.b.c.a.3
                @Override // java.lang.Runnable
                public void run() {
                    if (C17227c.this.f63319c != null) {
                        C17227c.this.f63319c.onAdFailed(i);
                    }
                }
            });
            C17227c.this.f63332p = false;
        }

        @Override // com.octopus.p1218ad.internal.InterfaceC17224b
        /* JADX INFO: renamed from: a */
        public void mo74683a() {
            NativeAdResponse nativeAdResponse = this.f63334b;
            if (nativeAdResponse != null) {
                nativeAdResponse.destroy();
                this.f63334b = null;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public InterfaceC17224b m74772l() {
        return this.f63320d;
    }

    /* JADX INFO: renamed from: f */
    public void m74766f(String str) {
        this.f63328l = str;
    }

    /* JADX INFO: renamed from: m */
    public void m74773m() {
        this.f63320d.mo74683a();
    }
}

package com.octopus.p1218ad.internal.p1259b;

import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.NativeAdResponse;
import com.octopus.p1218ad.internal.AbstractC17308s;
import com.octopus.p1218ad.internal.C17253d;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.octopus.ad.internal.b.d */
/* JADX INFO: compiled from: NativeAdRequestManagerImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17228d extends AbstractC17308s {

    /* JADX INFO: renamed from: a */
    private final SoftReference<C17227c> f63342a;

    /* JADX INFO: renamed from: b */
    private String f63343b;

    @Override // com.octopus.p1218ad.internal.AbstractC17308s
    /* JADX INFO: renamed from: c */
    public void mo74782c() {
    }

    public C17228d(C17227c c17227c, String str) {
        this.f63342a = new SoftReference<>(c17227c);
        this.f63343b = str;
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74777a() {
        C17227c c17227c = this.f63342a.get();
        if (c17227c == null) {
            C17238f.m75102e(C17238f.f63732a, "Before execute request manager, you should set ad request!");
            return;
        }
        try {
            if (C17306q.m75560a().m75589c()) {
                c17227c.m74772l().mo74684a(80005);
                return;
            }
            m75609e();
            c17227c.m74726a(this);
            c17227c.m74727a(this.f63343b);
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: b */
    public C17253d mo74781b() {
        C17227c c17227c = this.f63342a.get();
        if (c17227c != null) {
            return c17227c.m74770j();
        }
        return null;
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74778a(int i) {
        m75610f();
        C17227c c17227c = this.f63342a.get();
        if (c17227c != null) {
            c17227c.m74772l().mo74684a(i);
        }
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74780a(final C17230f c17230f) {
        final C17227c c17227c = this.f63342a.get();
        if (c17227c != null) {
            if (!c17230f.m75024u()) {
                C17238f.m75101d(C17238f.f63736e, C17238f.m75089a(C17080R.string.response_no_ads));
                c17227c.m74772l().mo74684a(80100);
                return;
            }
            final C17229e c17229e = (C17229e) c17230f.m75015l();
            if (c17229e == null) {
                return;
            }
            c17229e.m74904f(c17227c.m74760c());
            m74779a(new InterfaceC17226b() { // from class: com.octopus.ad.internal.b.d.1
                @Override // com.octopus.p1218ad.internal.p1259b.InterfaceC17226b
                /* JADX INFO: renamed from: a */
                public EnumC17305p mo74737a() {
                    return c17227c.getMediaType();
                }

                @Override // com.octopus.p1218ad.internal.p1259b.InterfaceC17226b
                /* JADX INFO: renamed from: b */
                public NativeAdResponse mo74738b() {
                    return c17229e;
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
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74779a(InterfaceC17226b interfaceC17226b) {
        m75610f();
        C17227c c17227c = this.f63342a.get();
        if (c17227c != null) {
            c17227c.m74772l().mo74686a(interfaceC17226b);
        }
    }
}

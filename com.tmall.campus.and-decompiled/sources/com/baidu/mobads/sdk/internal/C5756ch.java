package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.internal.C5707an;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ch */
/* JADX INFO: loaded from: classes2.dex */
class C5756ch implements C5707an.b {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ double f21417a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5750cb f21418b;

    public C5756ch(C5750cb c5750cb, double d) {
        this.f21418b = c5750cb;
        this.f21417a = d;
    }

    @Override // com.baidu.mobads.sdk.internal.C5707an.b
    /* JADX INFO: renamed from: a */
    public void mo17995a(String str, String str2) {
        this.f21418b.f21406w = new C5747bz(str);
        double dM18397b = C5763co.m18397b();
        float f = this.f21418b.m18368m().getFloat(C5750cb.f21382c, 0.0f);
        boolean z = ((float) this.f21418b.f21406w.m18324b()) == f;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean z2 = dM18397b <= this.f21418b.f21406w.m18324b() && Math.floor(dM18397b) == Math.floor(this.f21418b.f21406w.m18324b());
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        this.f21418b.f21408z.m18294a(C5750cb.f21380a, "try to download apk badVer=" + f + ", isBad=" + boolValueOf + ", compatible=" + boolValueOf2);
        if (this.f21417a >= this.f21418b.f21406w.m18324b() || this.f21418b.f21406w == null || !this.f21418b.f21406w.m18323a().booleanValue() || !z2 || z) {
            if (this.f21418b.f21401A) {
                this.f21418b.f21401A = false;
                this.f21418b.m18343a(false, "Refused to download remote for version...");
                return;
            }
            return;
        }
        C5750cb c5750cb = this.f21418b;
        c5750cb.m18338a(c5750cb.f21406w);
    }

    @Override // com.baidu.mobads.sdk.internal.C5707an.b
    /* JADX INFO: renamed from: a */
    public void mo17994a(String str, int i) {
        if (this.f21418b.f21401A) {
            this.f21418b.f21401A = false;
            this.f21418b.m18343a(false, "remote update Network access failed");
        }
    }
}

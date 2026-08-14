package com.octopus.p1218ad.internal;

import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import com.octopus.p1218ad.internal.p1260c.C17237e;

/* JADX INFO: renamed from: com.octopus.ad.internal.t */
/* JADX INFO: compiled from: ResponseHttpGet.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17309t extends AbstractC17236d {

    /* JADX INFO: renamed from: a */
    private final String f64282a;

    /* JADX INFO: renamed from: b */
    private AbstractC17236d.a f64283b;

    public C17309t(String str) {
        super(true);
        this.f64282a = str;
    }

    /* JADX INFO: renamed from: a */
    public C17309t m75611a(AbstractC17236d.a aVar) {
        this.f64283b = aVar;
        return this;
    }

    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d
    /* JADX INFO: renamed from: a */
    public void mo75039a(C17237e c17237e) {
        AbstractC17236d.a aVar = this.f64283b;
        if (aVar == null || c17237e == null) {
            return;
        }
        aVar.mo74910a(c17237e.m75086b(), c17237e.m75085a(), c17237e.m75088d());
    }

    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d
    /* JADX INFO: renamed from: a */
    public String mo75038a() {
        return this.f64282a;
    }
}

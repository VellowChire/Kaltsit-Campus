package com.octopus.p1218ad.internal;

import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import com.octopus.p1218ad.internal.p1260c.C17237e;

/* JADX INFO: renamed from: com.octopus.ad.internal.i */
/* JADX INFO: compiled from: ClickTracker.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17298i extends AbstractC17236d {

    /* JADX INFO: renamed from: a */
    private final String f64166a;

    /* JADX INFO: renamed from: b */
    private AbstractC17236d.a f64167b;

    public C17298i(String str) {
        super(false);
        this.f64166a = str;
    }

    /* JADX INFO: renamed from: a */
    public C17298i m75533a(AbstractC17236d.a aVar) {
        this.f64167b = aVar;
        return this;
    }

    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d
    /* JADX INFO: renamed from: a */
    public void mo75039a(C17237e c17237e) {
        AbstractC17236d.a aVar = this.f64167b;
        if (aVar == null || c17237e == null) {
            return;
        }
        aVar.mo74910a(c17237e.m75086b(), c17237e.m75085a(), c17237e.m75088d());
    }

    @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d
    /* JADX INFO: renamed from: a */
    public String mo75038a() {
        return this.f64166a;
    }
}

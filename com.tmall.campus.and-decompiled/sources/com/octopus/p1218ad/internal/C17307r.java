package com.octopus.p1218ad.internal;

import com.octopus.p1218ad.internal.p1259b.C17225a;
import com.octopus.p1218ad.internal.p1259b.C17230f;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.octopus.ad.internal.r */
/* JADX INFO: compiled from: PrefetchAdRequestManagerImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17307r extends AbstractC17308s {

    /* JADX INFO: renamed from: a */
    private C17225a f64277a;

    /* JADX INFO: renamed from: b */
    private final C17253d f64278b = new C17253d(C17306q.m75560a().m75598l(), C17248p.m75147a());

    /* JADX INFO: renamed from: c */
    private String f64279c;

    public C17307r(String str) {
        this.f64279c = str;
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74777a() {
        this.f64277a = new C17225a(new C17225a.a());
        m75609e();
        try {
            this.f64277a.m74726a(this);
            this.f64277a.m74727a(this.f64279c);
        } catch (RejectedExecutionException e) {
            C17238f.m75102e(C17238f.f63732a, "Concurrent Thread Exception while firing new ad request: " + e.getMessage());
        } catch (Exception e2) {
            C17238f.m75102e(C17238f.f63732a, "Exception while firing new ad request: " + e2.getMessage());
        }
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: b */
    public C17253d mo74781b() {
        return this.f64278b;
    }

    @Override // com.octopus.p1218ad.internal.AbstractC17308s
    /* JADX INFO: renamed from: c */
    public void mo74782c() {
        if (this.f64277a != null) {
            this.f64277a = null;
        }
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74778a(int i) {
        C17238f.m75098b(C17238f.f63737f, "Failed to load prefetch request: " + i);
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74780a(C17230f c17230f) {
        for (String str : c17230f.m74987ae()) {
            C17238f.m75098b(C17238f.f63732a, "Prefetch resource: " + str);
        }
    }
}

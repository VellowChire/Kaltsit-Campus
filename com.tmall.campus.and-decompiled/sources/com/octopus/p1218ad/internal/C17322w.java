package com.octopus.p1218ad.internal;

import android.os.Handler;
import com.octopus.p1218ad.internal.p1259b.C17225a;
import com.octopus.p1218ad.internal.p1259b.C17230f;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.octopus.ad.internal.w */
/* JADX INFO: compiled from: S2SManagerImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17322w extends AbstractC17308s {

    /* JADX INFO: renamed from: a */
    private C17225a f64299a;

    /* JADX INFO: renamed from: b */
    private final C17253d f64300b;

    /* JADX INFO: renamed from: c */
    private String f64301c;

    /* JADX INFO: renamed from: d */
    private String f64302d;

    public C17322w(String str) {
        this.f64302d = str;
        C17253d c17253d = new C17253d(C17306q.m75560a().m75598l(), C17248p.m75147a());
        this.f64300b = c17253d;
        c17253d.m75167a(EnumC17305p.SPLASH);
        c17253d.m75173b(str);
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: a */
    public void mo74777a() {
        this.f64299a = new C17225a(new C17225a.a());
        m75609e();
        try {
            this.f64299a.m74726a(this);
            this.f64301c = this.f64299a.m74724a(this.f64300b, true);
            int iM75141b = C17247o.m75141b(C17306q.m75560a().m75598l(), "s2sDelay", 0);
            if (iM75141b > 0) {
                new Handler().postDelayed(new Runnable() { // from class: com.octopus.ad.internal.w.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C17225a.m74705a(C17322w.this.f64302d, true);
                    }
                }, ((long) iM75141b) * 1000);
            }
        } catch (RejectedExecutionException e) {
            C17238f.m75102e(C17238f.f63732a, "Concurrent Thread Exception while firing new ad request: " + e.getMessage());
        } catch (Exception e2) {
            C17238f.m75102e(C17238f.f63732a, "Exception while firing new ad request: " + e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public String m75623d() {
        return this.f64301c;
    }

    @Override // com.octopus.p1218ad.internal.InterfaceC17286e
    /* JADX INFO: renamed from: b */
    public C17253d mo74781b() {
        return this.f64300b;
    }

    @Override // com.octopus.p1218ad.internal.AbstractC17308s
    /* JADX INFO: renamed from: c */
    public void mo74782c() {
        if (this.f64299a != null) {
            this.f64299a = null;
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

package com.beizi.fusion;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.beizi.fusion.asnp.adn.p237ad.widget.activity.ASNPLandingPageActivity;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.beizi.fusion.a0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C5987a0 implements Application.ActivityLifecycleCallbacks, InterfaceC6281id {

    /* JADX INFO: renamed from: c */
    private int f22736c = 0;

    /* JADX INFO: renamed from: d */
    private long f22737d = 0;

    /* JADX INFO: renamed from: a */
    private final CopyOnWriteArrayList f22734a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f22735b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    private boolean m19411a(Activity activity) {
        return C6072b0.m20061a().m20064b(activity.getApplicationContext());
    }

    /* JADX INFO: renamed from: b */
    private void m19412b() {
        if (this.f22734a.isEmpty()) {
            return;
        }
        Iterator it = this.f22734a.iterator();
        while (it.hasNext()) {
            ((AbstractC6308jd) it.next()).mo21946a();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m19414c() {
        if (!this.f22734a.isEmpty()) {
            Iterator it = this.f22734a.iterator();
            while (it.hasNext()) {
                ((AbstractC6308jd) it.next()).mo21947b();
            }
        }
        if (this.f22735b.isEmpty()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f22737d;
        Iterator it2 = this.f22735b.iterator();
        while (it2.hasNext()) {
            ((InterfaceC6082ba) it2.next()).mo20127a(jCurrentTimeMillis);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m19416d(Activity activity) {
        if (this.f22734a.isEmpty()) {
            return;
        }
        Iterator it = this.f22734a.iterator();
        while (it.hasNext()) {
            ((AbstractC6308jd) it.next()).m22419c(activity);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m19417e(Activity activity) {
        if (this.f22734a.isEmpty()) {
            return;
        }
        Iterator it = this.f22734a.iterator();
        while (it.hasNext()) {
            ((AbstractC6308jd) it.next()).mo21289d(activity);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6281id
    /* JADX INFO: renamed from: a */
    public Application.ActivityLifecycleCallbacks mo19418a() {
        return this;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof ASNPLandingPageActivity) {
            m19410a((ASNPLandingPageActivity) activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        m19413b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        m19415c(activity);
        if (!m19411a(activity) || this.f22736c <= 0) {
            return;
        }
        m19414c();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        this.f22736c++;
        m19416d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        int i = this.f22736c - 1;
        this.f22736c = i;
        if (i < 0) {
            this.f22736c = 0;
        }
        m19417e(activity);
        if (m19411a(activity) || this.f22736c != 0) {
            return;
        }
        this.f22737d = System.currentTimeMillis();
        m19412b();
    }

    /* JADX INFO: renamed from: a */
    private void m19410a(ASNPLandingPageActivity aSNPLandingPageActivity) {
        if (this.f22734a.isEmpty()) {
            return;
        }
        Iterator it = this.f22734a.iterator();
        while (it.hasNext()) {
            ((AbstractC6308jd) it.next()).mo22418a(aSNPLandingPageActivity);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19413b(Activity activity) {
        if (this.f22734a.isEmpty()) {
            return;
        }
        Iterator it = this.f22734a.iterator();
        while (it.hasNext()) {
            ((AbstractC6308jd) it.next()).mo21287a(activity);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6281id
    /* JADX INFO: renamed from: a */
    public void mo19420a(AbstractC6308jd abstractC6308jd) {
        this.f22734a.remove(abstractC6308jd);
    }

    @Override // com.beizi.fusion.InterfaceC6281id
    /* JADX INFO: renamed from: a */
    public void mo19419a(InterfaceC6082ba interfaceC6082ba) {
        this.f22735b.add(interfaceC6082ba);
    }

    @Override // com.beizi.fusion.InterfaceC6281id
    /* JADX INFO: renamed from: b */
    public void mo19422b(AbstractC6308jd abstractC6308jd) {
        this.f22734a.add(abstractC6308jd);
    }

    @Override // com.beizi.fusion.InterfaceC6281id
    /* JADX INFO: renamed from: b */
    public void mo19421b(InterfaceC6082ba interfaceC6082ba) {
        this.f22735b.remove(interfaceC6082ba);
    }

    /* JADX INFO: renamed from: c */
    private void m19415c(Activity activity) {
        if (this.f22734a.isEmpty()) {
            return;
        }
        Iterator it = this.f22734a.iterator();
        while (it.hasNext()) {
            ((AbstractC6308jd) it.next()).mo21288b(activity);
        }
    }
}

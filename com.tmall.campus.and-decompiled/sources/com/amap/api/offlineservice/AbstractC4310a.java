package com.amap.api.offlineservice;

import android.view.View;
import android.widget.RelativeLayout;
import com.amap.api.maps.offlinemap.OfflineMapActivity;

/* JADX INFO: renamed from: com.amap.api.offlineservice.a */
/* JADX INFO: compiled from: ServiceModule.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4310a {

    /* JADX INFO: renamed from: a */
    public OfflineMapActivity f9357a = null;

    /* JADX INFO: renamed from: a */
    public abstract void mo4195a(View view);

    /* JADX INFO: renamed from: b */
    public abstract void mo4198b();

    /* JADX INFO: renamed from: c */
    public boolean mo4199c() {
        return true;
    }

    /* JADX INFO: renamed from: d */
    public abstract RelativeLayout mo4200d();

    /* JADX INFO: renamed from: e */
    public abstract void mo4201e();

    /* JADX INFO: renamed from: a */
    public final void m6973a(OfflineMapActivity offlineMapActivity) {
        this.f9357a = offlineMapActivity;
    }

    /* JADX INFO: renamed from: a */
    public final void m6972a() {
        this.f9357a.showScr();
    }

    /* JADX INFO: renamed from: a */
    public final int m6971a(float f) {
        return this.f9357a != null ? (int) ((f * (r0.getResources().getDisplayMetrics().densityDpi / 160.0f)) + 0.5f) : (int) f;
    }
}

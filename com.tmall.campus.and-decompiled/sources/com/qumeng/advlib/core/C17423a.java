package com.qumeng.advlib.core;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.List;
import p1609qm.p1610qm.p1611qm.p1612qm.C25843a;
import p1609qm.p1610qm.p1611qm.qma.C25844a;

/* JADX INFO: renamed from: com.qumeng.advlib.core.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17423a implements _factory {

    /* JADX INFO: renamed from: d */
    private static C17423a f64914d;

    /* JADX INFO: renamed from: a */
    private _factory f64915a = null;

    /* JADX INFO: renamed from: b */
    private Context f64916b;

    /* JADX INFO: renamed from: c */
    private final QMConfig f64917c;

    private C17423a(@NonNull QMConfig qMConfig) {
        this.f64917c = qMConfig;
        this.f64916b = qMConfig.getContext();
        m76385c();
        f64914d = this;
    }

    /* JADX INFO: renamed from: a */
    private boolean m76383a() {
        if (this.f64915a == null) {
            Log.e("ICliFactory", "repeat loadInstance!");
            m76385c();
        }
        if (this.f64915a != null) {
            return true;
        }
        Log.e("ICliFactory", "Instance not present!");
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m76384b() {
        C25844a.m86792a().m86800a(C25844a.d.f79004e);
        this.f64915a = C17425c.m76387a(this.f64916b, this.f64917c, C25843a.f78985a);
        C25844a.m86792a().m86802b(C25844a.d.f79004e);
    }

    /* JADX INFO: renamed from: c */
    private void m76385c() {
        C25844a.m86792a().m86800a(C25844a.d.f79002c);
        if (C17425c.m76391a(_factory.class)) {
            Log.i("ICliFactory", "Well, our remote class didn't load yet, invoke _bootstrap() ...");
            C25843a.m86783a(this.f64917c);
        }
        C25844a.m86792a().m86802b(C25844a.d.f79002c);
        m76384b();
    }

    @Override // com.qumeng.advlib.core._factory
    public void appListFromClientNotice() {
        if (m76383a()) {
            this.f64915a.appListFromClientNotice();
        }
    }

    @Override // com.qumeng.advlib.core._factory
    public IMultiAdRequest createNativeMultiAdRequest() {
        return C17425c.m76392b();
    }

    @Override // com.qumeng.advlib.core._factory
    public void notifyMsg(int i, Bundle bundle) {
        if (m76383a()) {
            this.f64915a.notifyMsg(i, bundle);
        }
    }

    @Override // com.qumeng.advlib.core._factory, java.lang.Runnable
    public void run() {
        if (m76383a()) {
            this.f64915a.run();
        }
    }

    @Override // com.qumeng.advlib.core._factory
    public void setAppList(List<PackageInfo> list) {
        if (m76383a()) {
            this.f64915a.setAppList(list);
        }
    }

    @Override // com.qumeng.advlib.core._factory
    public void setImageAutoDownload(boolean z) {
        if (m76383a()) {
            this.f64915a.setImageAutoDownload(z);
        }
    }

    @Override // com.qumeng.advlib.core._factory
    public void terminate() {
        if (m76383a()) {
            this.f64915a.terminate();
        }
    }

    @Override // com.qumeng.advlib.core._factory
    public void useDebugServer(boolean z) {
        if (m76383a()) {
            this.f64915a.useDebugServer(z);
        }
    }

    @Override // com.qumeng.advlib.core._factory
    public void whenPermDialogReturns(int i, String[] strArr, int[] iArr) {
        if (m76383a()) {
            this.f64915a.whenPermDialogReturns(i, strArr, iArr);
        }
    }

    @Override // com.qumeng.advlib.core._factory
    public void useDebugServer(int i) {
        if (m76383a()) {
            this.f64915a.useDebugServer(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17423a m76382a(QMConfig qMConfig) {
        C17423a c17423a = f64914d;
        return c17423a != null ? c17423a : new C17423a(qMConfig);
    }
}

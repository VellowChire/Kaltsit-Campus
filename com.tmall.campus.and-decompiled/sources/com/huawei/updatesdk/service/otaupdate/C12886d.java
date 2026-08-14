package com.huawei.updatesdk.service.otaupdate;

import android.content.Intent;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12886d {

    /* JADX INFO: renamed from: b */
    private static final Object f54142b = new Object();

    /* JADX INFO: renamed from: c */
    private static C12886d f54143c;

    /* JADX INFO: renamed from: a */
    private CheckUpdateCallBack f54144a;

    /* JADX INFO: renamed from: a */
    public static C12886d m57999a() {
        C12886d c12886d;
        synchronized (f54142b) {
            try {
                if (f54143c == null) {
                    f54143c = new C12886d();
                }
                c12886d = f54143c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c12886d;
    }

    /* JADX INFO: renamed from: a */
    public void m58000a(int i) {
        CheckUpdateCallBack checkUpdateCallBack = this.f54144a;
        if (checkUpdateCallBack != null) {
            checkUpdateCallBack.onMarketStoreError(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m58001a(Intent intent) {
        CheckUpdateCallBack checkUpdateCallBack = this.f54144a;
        if (checkUpdateCallBack != null) {
            checkUpdateCallBack.onMarketInstallInfo(intent);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m58002a(CheckUpdateCallBack checkUpdateCallBack) {
        this.f54144a = checkUpdateCallBack;
    }

    /* JADX INFO: renamed from: b */
    public void m58003b(Intent intent) {
        CheckUpdateCallBack checkUpdateCallBack = this.f54144a;
        if (checkUpdateCallBack != null) {
            checkUpdateCallBack.onUpdateInfo(intent);
        }
    }
}

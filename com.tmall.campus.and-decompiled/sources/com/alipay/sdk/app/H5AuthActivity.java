package com.alipay.sdk.app;

/* JADX INFO: loaded from: classes2.dex */
public class H5AuthActivity extends H5PayActivity {
    @Override // com.alipay.sdk.app.H5PayActivity
    /* JADX INFO: renamed from: a */
    public void mo2361a() {
        Object obj = AuthTask.f4847c;
        synchronized (obj) {
            try {
                obj.notify();
            } catch (Exception unused) {
            }
        }
    }
}

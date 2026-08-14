package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p085s.C3770a;

/* JADX INFO: loaded from: classes2.dex */
public class H5OpenAuthActivity extends H5PayActivity {

    /* JADX INFO: renamed from: i */
    public boolean f4851i = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    /* JADX INFO: renamed from: a */
    public void mo2361a() {
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    public void onDestroy() {
        if (this.f4851i) {
            try {
                C3770a c3770aM2898a = C3770a.a.m2898a(getIntent());
                if (c3770aM2898a != null) {
                    C3718a.m2605b(this, c3770aM2898a, "", c3770aM2898a.f5528d);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            C3770a c3770aM2898a = C3770a.a.m2898a(intent);
            try {
                super.startActivity(intent);
                Uri data = intent != null ? intent.getData() : null;
                if (data == null || !data.toString().startsWith("alipays://platformapi/startapp")) {
                    return;
                }
                finish();
            } catch (Throwable th) {
                String string = (intent == null || intent.getData() == null) ? "null" : intent.getData().toString();
                if (c3770aM2898a != null) {
                    C3718a.m2603a(c3770aM2898a, C3719b.f5131l, C3719b.f5140p0, th, string);
                }
                this.f4851i = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }
}

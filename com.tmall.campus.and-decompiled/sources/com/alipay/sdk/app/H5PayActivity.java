package com.alipay.sdk.app;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.alipay.sdk.p048m.p067j.C3713b;
import com.alipay.sdk.p048m.p067j.C3715d;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3777e;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.alipay.sdk.p048m.p090x.C3793d;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class H5PayActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public AbstractC3792c f4852a;

    /* JADX INFO: renamed from: b */
    public String f4853b;

    /* JADX INFO: renamed from: c */
    public String f4854c;

    /* JADX INFO: renamed from: d */
    public String f4855d;

    /* JADX INFO: renamed from: e */
    public String f4856e;

    /* JADX INFO: renamed from: f */
    public boolean f4857f;

    /* JADX INFO: renamed from: g */
    public String f4858g;

    /* JADX INFO: renamed from: h */
    public WeakReference<C3770a> f4859h;

    /* JADX INFO: renamed from: b */
    private void m2362b() {
        try {
            super.requestWindowFeature(1);
            getWindow().addFlags(8192);
        } catch (Throwable th) {
            C3777e.m2955a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo2361a() {
        Object obj = PayTask.f4885h;
        synchronized (obj) {
            try {
                obj.notify();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        mo2361a();
        super.finish();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1010) {
            C3715d.m2588a((C3770a) C3786n.m3004a(this.f4859h), i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC3792c abstractC3792c = this.f4852a;
        if (abstractC3792c == null) {
            finish();
            return;
        }
        if (abstractC3792c.m3086a()) {
            abstractC3792c.mo3087b();
            return;
        }
        if (!abstractC3792c.mo3087b()) {
            super.onBackPressed();
        }
        C3713b.m2577a(C3713b.m2575a());
        finish();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        m2362b();
        super.onCreate(bundle);
        try {
            C3770a c3770aM2898a = C3770a.a.m2898a(getIntent());
            if (c3770aM2898a == null) {
                finish();
                return;
            }
            this.f4859h = new WeakReference<>(c3770aM2898a);
            if (C3731a.m2683z().m2708v()) {
                setRequestedOrientation(3);
            } else {
                setRequestedOrientation(1);
            }
            try {
                Bundle extras = getIntent().getExtras();
                String string = extras.getString("url", null);
                this.f4853b = string;
                if (!C3786n.m3046f(string)) {
                    finish();
                    return;
                }
                this.f4855d = extras.getString("cookie", null);
                this.f4854c = extras.getString("method", null);
                this.f4856e = extras.getString("title", null);
                this.f4858g = extras.getString("version", AbstractC3792c.f5671c);
                this.f4857f = extras.getBoolean("backisexit", false);
                try {
                    C3793d c3793d = new C3793d(this, c3770aM2898a, this.f4858g);
                    setContentView(c3793d);
                    c3793d.m3102a(this.f4856e, this.f4854c, this.f4857f);
                    c3793d.m3085a(this.f4853b, this.f4855d);
                    c3793d.mo3084a(this.f4853b);
                    this.f4852a = c3793d;
                } catch (Throwable th) {
                    C3718a.m2602a(c3770aM2898a, C3719b.f5131l, "GetInstalledAppEx", th);
                    finish();
                }
            } catch (Exception unused) {
                finish();
            }
        } catch (Exception unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC3792c abstractC3792c = this.f4852a;
        if (abstractC3792c != null) {
            abstractC3792c.mo3088c();
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable th) {
            try {
                C3718a.m2602a((C3770a) C3786n.m3004a(this.f4859h), C3719b.f5131l, C3719b.f5091B, th);
            } catch (Throwable unused) {
            }
        }
    }
}

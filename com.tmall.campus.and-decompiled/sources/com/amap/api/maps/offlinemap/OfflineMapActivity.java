package com.amap.api.maps.offlinemap;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.amap.api.col.p0933l.C3931et;
import com.amap.api.col.p0933l.C3934ew;
import com.amap.api.col.p0933l.ViewOnTouchListenerC3932eu;
import com.amap.api.offlineservice.AMapPermissionActivity;
import com.amap.api.offlineservice.AbstractC4310a;

/* JADX INFO: loaded from: classes2.dex */
public class OfflineMapActivity extends AMapPermissionActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private static int f9300a;

    /* JADX INFO: renamed from: b */
    private AbstractC4310a f9301b;

    /* JADX INFO: renamed from: c */
    private C3931et f9302c;

    /* JADX INFO: renamed from: d */
    private C3931et[] f9303d = new C3931et[32];

    /* JADX INFO: renamed from: e */
    private int f9304e = -1;

    /* JADX INFO: renamed from: f */
    private ViewOnTouchListenerC3932eu f9305f;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            getWindow().setSoftInputMode(32);
            getWindow().setFormat(-3);
            requestWindowFeature(1);
            C3934ew.m4215a(getApplicationContext());
            this.f9304e = -1;
            f9300a = 0;
            m6948b(new C3931et());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void showScr() {
        try {
            setContentView(this.f9301b.mo4200d());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6946a(C3931et c3931et) {
        try {
            AbstractC4310a abstractC4310a = this.f9301b;
            if (abstractC4310a != null) {
                abstractC4310a.mo4201e();
                this.f9301b = null;
            }
            AbstractC4310a abstractC4310aM6949c = m6949c(c3931et);
            this.f9301b = abstractC4310aM6949c;
            if (abstractC4310aM6949c != null) {
                this.f9302c = c3931et;
                abstractC4310aM6949c.m6973a(this);
                this.f9301b.m6972a();
                this.f9301b.mo4198b();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m6948b(C3931et c3931et) {
        try {
            f9300a++;
            m6946a(c3931et);
            int i = (this.f9304e + 1) % 32;
            this.f9304e = i;
            this.f9303d[i] = c3931et;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    private AbstractC4310a m6949c(C3931et c3931et) {
        try {
            if (c3931et.f6557a != 1) {
                return null;
            }
            if (this.f9305f == null) {
                this.f9305f = new ViewOnTouchListenerC3932eu();
            }
            return this.f9305f;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        try {
            super.onStart();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.amap.api.offlineservice.AMapPermissionActivity, android.app.Activity
    public void onResume() {
        try {
            super.onResume();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        try {
            super.onPause();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        try {
            super.onStop();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void closeScr() {
        try {
            if (m6947a((Bundle) null)) {
                return;
            }
            AbstractC4310a abstractC4310a = this.f9301b;
            if (abstractC4310a != null) {
                abstractC4310a.mo4201e();
            }
            finish();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void closeScr(Bundle bundle) {
        try {
            if (m6947a(bundle)) {
                return;
            }
            AbstractC4310a abstractC4310a = this.f9301b;
            if (abstractC4310a != null) {
                abstractC4310a.mo4201e();
            }
            finish();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m6947a(Bundle bundle) {
        try {
            int i = f9300a;
            if ((i != 1 || this.f9301b == null) && i > 1) {
                f9300a = i - 1;
                int i2 = (this.f9304e + 31) % 32;
                this.f9304e = i2;
                C3931et c3931et = this.f9303d[i2];
                c3931et.f6558b = bundle;
                m6946a(c3931et);
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        try {
            super.onDestroy();
            AbstractC4310a abstractC4310a = this.f9301b;
            if (abstractC4310a != null) {
                abstractC4310a.mo4201e();
                this.f9301b = null;
            }
            this.f9302c = null;
            this.f9303d = null;
            ViewOnTouchListenerC3932eu viewOnTouchListenerC3932eu = this.f9305f;
            if (viewOnTouchListenerC3932eu != null) {
                viewOnTouchListenerC3932eu.mo4201e();
                this.f9305f = null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            AbstractC4310a abstractC4310a = this.f9301b;
            if (abstractC4310a != null) {
                abstractC4310a.mo4195a(view);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            try {
                AbstractC4310a abstractC4310a = this.f9301b;
                if (abstractC4310a != null && !abstractC4310a.mo4199c()) {
                    return true;
                }
                if (m6947a((Bundle) null)) {
                    return false;
                }
                if (keyEvent == null) {
                    if (f9300a == 1) {
                        finish();
                    }
                    return false;
                }
                this.f9304e = -1;
                f9300a = 0;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return super.onKeyDown(i, keyEvent);
    }
}

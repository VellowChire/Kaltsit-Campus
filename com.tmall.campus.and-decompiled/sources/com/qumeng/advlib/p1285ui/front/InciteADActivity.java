package com.qumeng.advlib.p1285ui.front;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyEvent;
import com.qumeng.advlib.core.C17425c;
import com.qumeng.advlib.core.IInciteAd;
import p1609qm.p1610qm.p1611qm.p1612qm.C25843a;

/* JADX INFO: loaded from: classes6.dex */
public class InciteADActivity extends Activity {

    /* JADX INFO: renamed from: b */
    private static final int f64974b = 64222;

    /* JADX INFO: renamed from: a */
    private IInciteAd f64975a;

    /* JADX INFO: renamed from: a */
    private void m76462a() {
        if (C17425c.m76391a(IInciteAd.class)) {
            Log.i("ADBrowser", "Well, our remote class didn't load yet, invoke _bootstrap() ...");
            C25843a.m86782a(getApplicationContext());
        }
        this.f64975a = C17425c.m76395d();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        IInciteAd iInciteAd = this.f64975a;
        if (iInciteAd != null) {
            iInciteAd.onActivityResultRef(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            m76462a();
            IInciteAd iInciteAd = this.f64975a;
            if (iInciteAd != null) {
                iInciteAd.doWhenReflect(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        IInciteAd iInciteAd = this.f64975a;
        if (iInciteAd != null) {
            iInciteAd.onDestroyRef(this);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        IInciteAd iInciteAd = this.f64975a;
        if (iInciteAd == null || !iInciteAd.onKeyEvent(i, keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        IInciteAd iInciteAd = this.f64975a;
        if (iInciteAd != null) {
            iInciteAd.onPauseRef(this);
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        IInciteAd iInciteAd = this.f64975a;
        if (iInciteAd != null) {
            iInciteAd.whenPermDialogReturns(i, strArr, iArr);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        IInciteAd iInciteAd = this.f64975a;
        if (iInciteAd != null) {
            iInciteAd.onResumeRef(this);
        }
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        IInciteAd iInciteAd = this.f64975a;
        if (iInciteAd != null) {
            iInciteAd.onStartRef(this);
        }
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        IInciteAd iInciteAd = this.f64975a;
        if (iInciteAd != null) {
            iInciteAd.onStopRef(this);
        }
    }
}

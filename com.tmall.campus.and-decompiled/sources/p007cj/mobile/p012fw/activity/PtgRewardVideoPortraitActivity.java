package p007cj.mobile.p012fw.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.C1448_9;
import p007cj.mobile.C1522_f;
import p007cj.mobile._ad;
import p007cj.mobile._cp;
import p007cj.mobile._f0;
import p007cj.mobile._fv;
import p007cj.mobile._m1;
import p007cj.mobile._m5;
import p007cj.mobile._m6;
import p007cj.mobile._m7;
import p007cj.mobile._mm;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public class PtgRewardVideoPortraitActivity extends PtgBaseVideoActivity {

    /* JADX INFO: renamed from: _M */
    public static final /* synthetic */ int f2742_M = 0;

    /* JADX INFO: renamed from: _I */
    public _m6 f2744_I;

    /* JADX INFO: renamed from: _J */
    public _ad f2745_J;

    /* JADX INFO: renamed from: _H */
    public final C2065_a f2743_H = new C2065_a();

    /* JADX INFO: renamed from: _K */
    public AtomicBoolean f2746_K = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _L */
    public final AtomicBoolean f2747_L = new AtomicBoolean();

    /* JADX INFO: renamed from: cj.mobile.fw.activity.PtgRewardVideoPortraitActivity$_a */
    public class C2065_a implements _m5 {
        public C2065_a() {
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.activity.PtgRewardVideoPortraitActivity$_b */
    public class RunnableC2066_b implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Intent f2749_a;

        public RunnableC2066_b(Intent intent) {
            this.f2749_a = intent;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String stringExtra = this.f2749_a.getStringExtra("VIDEO_ADVERT_ID");
            if (C1973_a.m1215_a((C1522_f) _m1.m922_a().f1854_a.get(stringExtra), PtgRewardVideoPortraitActivity.this.f2746_K)) {
                _m1.m922_a().m924_a(stringExtra);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile.fw.activity.PtgRewardVideoPortraitActivity$_c */
    public class RunnableC2067_c implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    @Override // p007cj.mobile.p012fw.activity.PtgBaseVideoActivity
    /* JADX INFO: renamed from: _a */
    public final void mo1239_a() {
        _cp _cpVar = C1448_9.f212_a;
        if (_cpVar != null) {
            try {
                if (_cpVar.isShowing()) {
                    Context context = C1448_9.f212_a.getContext();
                    if (!(context instanceof Activity) || !((Activity) context).isFinishing()) {
                        C1448_9.f212_a.dismiss();
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                C1448_9.f212_a = null;
                throw th;
            }
            C1448_9.f212_a = null;
        }
        _m6 _m6Var = this.f2744_I;
        if (_m6Var != null) {
            _m6Var.mo941_b();
            this.f2744_I.mo943_d();
            this.f2744_I = null;
            if (isFinishing()) {
                return;
            }
        } else if (isFinishing()) {
            return;
        }
        finish();
    }

    /* JADX INFO: renamed from: _a */
    public void mo1243_a(boolean z) {
        setRequestedOrientation(1);
        setContentView(z ? C1244R.layout.fw_activity_reward_video_web : C1244R.layout.fw_activity_reward_video_portrait);
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
    }

    @Override // p007cj.mobile.p012fw.activity.PtgBaseVideoActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        _m6 _m7Var;
        _f0 _f0Var;
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (bundle != null || intent == null) {
            finish();
            return;
        }
        C1522_f c1522_f = (C1522_f) _m1.m922_a().f1854_a.get(intent.getStringExtra("VIDEO_ADVERT_ID"));
        boolean z = (c1522_f == null || (_f0Var = c1522_f.f873_E) == null || _f0Var.f925_h == null || !TextUtil.isNotEmpty(c1522_f.f881_M) || !C1973_a.m1223_e()) ? false : true;
        mo1243_a(z);
        if (z) {
            _m7Var = new _mm();
        } else {
            m1240_b();
            _m7Var = new _m7();
        }
        this.f2744_I = _m7Var;
        this.f2744_I.mo940_a(this, this.f2743_H, this.f2746_K);
        _fv.f1043_a.post(new RunnableC2066_b(intent));
        _ad _adVar = new _ad();
        this.f2745_J = _adVar;
        _adVar.m394_a(this, new RunnableC2067_c());
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        _ad _adVar = this.f2745_J;
        if (_adVar != null) {
            _adVar.m395_b();
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        _m6 _m6Var = this.f2744_I;
        if (_m6Var != null) {
            _m6Var.mo942_c();
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        _m6 _m6Var = this.f2744_I;
        if (_m6Var != null) {
            _m6Var.mo939_a();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        _m6 _m6Var = this.f2744_I;
        if (_m6Var != null) {
            _m6Var.onWindowFocusChanged(z);
        }
    }
}

package p007cj.mobile.p012fw.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import p007cj.mobile._fj;
import p007cj.mobile._k3;
import p007cj.mobile._k4;
import p007cj.mobile._k5;

/* JADX INFO: loaded from: classes.dex */
public class PtgLaunchActivity extends Activity {

    /* JADX INFO: renamed from: _b */
    public static final /* synthetic */ int f2740_b = 0;

    /* JADX INFO: renamed from: _a */
    public _k4 f2741_a;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            _k3 _k3Var = (_k3) _k5.f1575_a.remove(getIntent().getStringExtra("cache_id"));
            if (_k3Var != null) {
                this.f2741_a = new _k4(this, _k3Var.f1573_b, _k3Var.f1572_a);
            } else {
                finish();
            }
        } catch (Exception unused) {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        _k4 _k4Var = this.f2741_a;
        if (_k4Var != null) {
            _fj _fjVar = _k4Var.f1574_a;
            if (_fjVar != null) {
                _fjVar.f995_a = null;
                _fjVar.f996_b = null;
                _k4Var.f1574_a = null;
            }
            this.f2741_a = null;
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        _fj _fjVar;
        super.onPause();
        _k4 _k4Var = this.f2741_a;
        if (_k4Var == null || (_fjVar = _k4Var.f1574_a) == null) {
            return;
        }
        _fjVar.f998_d = true;
    }

    @Override // android.app.Activity
    public final void onResume() {
        _fj _fjVar;
        super.onResume();
        _k4 _k4Var = this.f2741_a;
        if (_k4Var == null || (_fjVar = _k4Var.f1574_a) == null) {
            return;
        }
        try {
            if (_fjVar.f998_d) {
                if (!_fjVar.f999_e) {
                    _fjVar.f1000_f = false;
                    _fjVar.f1004_j = -4104;
                    _fjVar.m673_a(this);
                } else if (!isFinishing()) {
                    finish();
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        _fj _fjVar;
        super.onStop();
        _k4 _k4Var = this.f2741_a;
        if (_k4Var == null || (_fjVar = _k4Var.f1574_a) == null) {
            return;
        }
        try {
            _fjVar.f999_e = true;
            if (_fjVar.f1000_f) {
                _fjVar.f1000_f = false;
                _fjVar.m678_b();
            }
            if (isFinishing()) {
                return;
            }
            finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if ((motionEvent.getAction() == 0 || motionEvent.getAction() == 1) && !isFinishing()) {
            finish();
        }
        return super.onTouchEvent(motionEvent);
    }
}

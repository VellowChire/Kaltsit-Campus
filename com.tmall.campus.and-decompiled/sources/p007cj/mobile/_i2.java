package p007cj.mobile;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class _i2 {

    /* JADX INFO: renamed from: _a */
    public static _eb f1367_a;

    /* JADX INFO: renamed from: _a */
    public static synchronized _eb m773_a(Context context) {
        _eb _ebVar = f1367_a;
        if (_ebVar != null) {
            return _ebVar;
        }
        try {
            Context applicationContext = context.getApplicationContext();
            _c0 _c0Var = new _c0(applicationContext);
            f1367_a = new _eb(new _bm(_o1.m1012_a(applicationContext), new _fw(), new _og(), _c0Var, new _dd()));
        } catch (Throwable unused) {
            f1367_a = null;
        }
        return f1367_a;
    }
}

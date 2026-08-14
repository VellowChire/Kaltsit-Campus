package p007cj.mobile;

import android.view.Window;
import com.p1574uc.crashsdk.export.LogType;

/* JADX INFO: loaded from: classes.dex */
public final class _hh {

    /* JADX INFO: renamed from: _a */
    public static volatile _hh f1320_a;

    /* JADX INFO: renamed from: _a */
    public static _hh m738_a() {
        if (f1320_a == null) {
            synchronized (_hh.class) {
                try {
                    if (f1320_a == null) {
                        f1320_a = new _hh();
                    }
                } finally {
                }
            }
        }
        return f1320_a;
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m739_a(Window window) {
        if (window == null) {
            return false;
        }
        window.clearFlags(201326592);
        window.getDecorView().setSystemUiVisibility(LogType.UNEXP_ANR);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        return true;
    }
}

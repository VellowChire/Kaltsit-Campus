package p007cj.mobile;

import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _fq {

    /* JADX INFO: renamed from: _a */
    public static _bx f1032_a;

    /* JADX INFO: renamed from: _a */
    public static void m687_a(String str, Throwable th) {
        if (f1032_a == null || !Logger.isDebug()) {
            return;
        }
        Logger.m1208e(str, th);
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m688_a() {
        _bx _bxVar = f1032_a;
        if (_bxVar != null) {
            if (Logger.isDebug()) {
                return true;
            }
        }
        return false;
    }
}

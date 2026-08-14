package p007cj.mobile;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class _om {

    /* JADX INFO: renamed from: _c */
    public static _om f2279_c;

    /* JADX INFO: renamed from: _d */
    public static final AtomicBoolean f2280_d = new AtomicBoolean();

    /* JADX INFO: renamed from: _a */
    public final HashSet f2281_a = new HashSet();

    /* JADX INFO: renamed from: _b */
    public _lt f2282_b;

    /* JADX INFO: renamed from: _a */
    public static synchronized _om m1056_a() {
        try {
            if (f2279_c == null) {
                f2279_c = new _om();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2279_c;
    }

    /* JADX INFO: renamed from: _a */
    public final void m1057_a(Set set, String str, _ok _okVar, String str2) {
        _lt _ltVar = this.f2282_b;
        if (_ltVar != null) {
            _ltVar.m909_a(set, str, _okVar, str2);
            return;
        }
        _lt _ltVar2 = new _lt();
        this.f2282_b = _ltVar2;
        _ltVar2.m909_a(set, str, _okVar, str2);
    }
}

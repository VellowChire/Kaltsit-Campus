package p007cj.mobile;

import android.app.Application;
import java.util.ArrayList;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class _a8 implements _p6<Application> {

    /* JADX INFO: renamed from: _a */
    public final _p7 f232_a;

    /* JADX INFO: renamed from: _b */
    public final ArrayList f233_b = new ArrayList();

    public _a8() {
        UUID.randomUUID().toString();
        _p7 _p7Var = new _p7();
        this.f232_a = _p7Var;
        _p7Var.m1090_a(null, this);
    }

    @Override // p007cj.mobile._p6
    /* JADX INFO: renamed from: _a */
    public final _p6 mo383_a(_p8 _p8Var) {
        synchronized (this.f233_b) {
            try {
                if (!this.f233_b.contains(_p8Var)) {
                    this.f233_b.add(_p8Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f232_a.m1091_a(_p8Var);
        return this;
    }

    @Override // p007cj.mobile._p6
    /* JADX INFO: renamed from: _r */
    public final _p7 mo384_r() {
        return this.f232_a;
    }
}

package p007cj.mobile;

import android.content.Context;
import p007cj.mobile._op;

/* JADX INFO: loaded from: classes.dex */
public final class _oo implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ Context f2284_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _op.InterfaceC1686_a f2285_b;

    public _oo(Context context, _on _onVar) {
        this.f2284_a = context;
        this.f2285_b = _onVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            try {
                _op.f2287_b.incrementAndGet();
                String strM1058_a = _op.m1058_a(this.f2284_a);
                _op.f2288_c = strM1058_a;
                _kj.m841_a(this.f2284_a, "ptg_ua", strM1058_a);
                _op.m1059_a(this.f2285_b, strM1058_a);
            } catch (Exception unused) {
                _op.m1059_a(this.f2285_b, "");
            }
        } finally {
            _op.f2286_a.set(false);
        }
    }
}

package p007cj.mobile;

import android.graphics.Bitmap;
import p007cj.mobile.adsdk.lib.doodle.Doodle;

/* JADX INFO: loaded from: classes.dex */
public final class _ey implements Runnable {

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ String f863_b;

    /* JADX INFO: renamed from: _d */
    public final /* synthetic */ _lj f865_d;

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ int f862_a = 2;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ int f864_c = 3000;

    /* JADX INFO: renamed from: cj.mobile._ey$_a */
    public class RunnableC1521_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Bitmap f866_a;

        public RunnableC1521_a(Bitmap bitmap) {
            this.f866_a = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _lj _ljVar = _ey.this.f865_d;
            if (_ljVar != null) {
                _ljVar.mo870_a(this.f866_a);
            }
        }
    }

    public _ey(_lj _ljVar, String str) {
        this.f863_b = str;
        this.f865_d = _ljVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapM911_a = null;
        for (int i = 0; i < this.f862_a; i++) {
            _lv _lvVarLoad = Doodle.load(this.f863_b);
            _lvVarLoad.f1824_h = false;
            bitmapM911_a = _lvVarLoad.m911_a(this.f864_c);
            if (bitmapM911_a != null) {
                break;
            }
        }
        _ev.f854_b.post(new RunnableC1521_a(bitmapM911_a));
    }
}

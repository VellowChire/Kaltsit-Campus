package p007cj.mobile;

import android.graphics.Bitmap;
import com.alipay.sdk.p048m.p087u.C3774b;
import p007cj.mobile.adsdk.lib.doodle.Doodle;

/* JADX INFO: loaded from: classes.dex */
public final class _ex implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ String f858_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ _lj f859_b;

    /* JADX INFO: renamed from: cj.mobile._ex$_a */
    public class RunnableC1520_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ Bitmap f860_a;

        public RunnableC1520_a(Bitmap bitmap) {
            this.f860_a = bitmap;
        }

        @Override // java.lang.Runnable
        public final void run() {
            _lj _ljVar = _ex.this.f859_b;
            if (_ljVar != null) {
                _ljVar.mo870_a(this.f860_a);
            }
        }
    }

    public _ex(String str, _lj _ljVar) {
        this.f858_a = str;
        this.f859_b = _ljVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _lv _lvVarLoad = Doodle.load(this.f858_a);
        _lvVarLoad.f1824_h = false;
        _ev.f854_b.post(new RunnableC1520_a(_lvVarLoad.m911_a(C3774b.f5560a)));
    }
}

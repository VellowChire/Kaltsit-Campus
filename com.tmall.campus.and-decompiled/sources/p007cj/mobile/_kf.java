package p007cj.mobile;

import android.os.Handler;
import android.text.TextUtils;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.p012fw.activity.PtgBaseVideoActivity;
import p007cj.mobile.p012fw.activity.PtgRewardVideoPortraitActivity;
import p007cj.mobile.p012fw.component.videoplayer.NiceVideoPlayer;
import p007cj.mobile.p012fw.widget.web.AdTemplateWebView;

/* JADX INFO: loaded from: classes.dex */
public final class _kf implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ PtgRewardVideoPortraitActivity f1622_a;

    public _kf(PtgRewardVideoPortraitActivity ptgRewardVideoPortraitActivity) {
        this.f1622_a = ptgRewardVideoPortraitActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        _ok _okVarMo1137_t;
        _oj _ojVar;
        try {
            if (this.f1622_a.isFinishing()) {
                return;
            }
            _m6 _m6Var = this.f1622_a.f2744_I;
            if (_m6Var instanceof _mm) {
                _mm _mmVar = (_mm) _m6Var;
                _lh _lhVar = _mmVar.f1970_a;
                if (_lhVar != null) {
                    NiceVideoPlayer niceVideoPlayer = _lhVar.f1778_a;
                    if (niceVideoPlayer != null) {
                        niceVideoPlayer.m1259_c();
                        _lhVar.f1778_a = null;
                    }
                    if (_lhVar.f1779_b != null) {
                        _lhVar.f1779_b = null;
                    }
                    AdTemplateWebView adTemplateWebView = _lhVar.f1780_c;
                    if (adTemplateWebView != null) {
                        adTemplateWebView.destroy();
                        _lhVar.f1780_c = null;
                    }
                    ImageView imageView = _lhVar.f1781_d;
                    if (imageView != null) {
                        imageView.setImageBitmap(null);
                        _lhVar.f1781_d = null;
                    }
                    _lhVar.f1783_f = null;
                    _mmVar.f1970_a = null;
                }
                Handler handler = _mmVar.f1995_z;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                    _mmVar.f1995_z = null;
                }
                _ja _jaVar = _mmVar.f1989_t;
                if (_jaVar != null) {
                    _jaVar.m812_c();
                    _jaVar.f1469_c = null;
                    _jaVar.f1470_d = null;
                    _jaVar.f1481_o = null;
                    _mmVar.f1989_t = null;
                }
                WeakReference<PtgBaseVideoActivity> weakReference = _mmVar.f1982_m;
                if (weakReference != null) {
                    weakReference.clear();
                    _mmVar.f1982_m = null;
                }
                C1522_f c1522_f = _mmVar.f1971_b;
                if (c1522_f != null && c1522_f.f892_a == 0) {
                    String str = c1522_f.f900_i;
                    HashMap map = _cv.f649_a;
                    if (!TextUtils.isEmpty(str)) {
                        _cv.f649_a.remove(C1973_a.m1220_c(str));
                    }
                }
            }
            PtgRewardVideoPortraitActivity ptgRewardVideoPortraitActivity = this.f1622_a;
            ptgRewardVideoPortraitActivity.f2744_I = null;
            ptgRewardVideoPortraitActivity.mo1243_a(false);
            this.f1622_a.m1240_b();
            this.f1622_a.f2744_I = new _m7();
            PtgRewardVideoPortraitActivity ptgRewardVideoPortraitActivity2 = this.f1622_a;
            ptgRewardVideoPortraitActivity2.f2744_I.mo940_a(ptgRewardVideoPortraitActivity2, ptgRewardVideoPortraitActivity2.f2743_H, ptgRewardVideoPortraitActivity2.f2746_K);
            AdSlot adSlot = ((_m7) this.f1622_a.f2744_I).f1906_c;
            if (adSlot == null || (_okVarMo1137_t = adSlot.mo1137_t()) == null || (_ojVar = _okVarMo1137_t.f2277_t) == null) {
                return;
            }
            _ojVar.m1023_a("webOriginal", "render_type");
        } catch (Exception unused) {
        }
    }
}

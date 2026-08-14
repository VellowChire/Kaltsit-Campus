package p007cj.mobile;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile._b5;
import p007cj.mobile.adsdk.lib.doodle.C1941_d;
import p007cj.mobile.adsdk.lib.doodle.Doodle;
import p007cj.mobile.adsdk.lib.utils.C1976_d;

/* JADX INFO: loaded from: classes.dex */
public final class _ev {

    /* JADX INFO: renamed from: _a */
    public static final AtomicBoolean f853_a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _b */
    public static final Handler f854_b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: cj.mobile._ev$_a */
    public class C1519_a implements _nc {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ ImageView f855_a;

        public C1519_a(ImageView imageView) {
            this.f855_a = imageView;
        }

        @Override // p007cj.mobile._nc
        /* JADX INFO: renamed from: _a */
        public final void mo632_a(Object obj) {
            if (obj instanceof Bitmap) {
                this.f855_a.setImageBitmap((Bitmap) obj);
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m633_a(Context context) {
        if (f853_a.compareAndSet(false, true)) {
            _ov.f2299_a = context.getApplicationContext();
            File file = new File(context.getCacheDir(), "ptg_ad_cache");
            if (!file.exists() && !file.mkdirs()) {
                file = context.getCacheDir();
            }
            Doodle.config().getClass();
            _bn.f396_b = 52428800L;
            if (20971520 <= Runtime.getRuntime().maxMemory() / 2) {
                _bn.f397_c = 20971520L;
            }
            _fq.f1032_a = _cm.f627_a;
            _bn.f395_a = file.getPath();
            C1976_d._b _bVar = C1976_d.f2671_a;
            if (_bVar != null) {
                C1941_d.f2525_e = _bVar;
            } else {
                C1941_d._a _aVar = C1941_d.f2521_a;
            }
            _dy _dyVar = _dy.f780_a;
            if (_bn.f398_d == null) {
                _bn.f398_d = new ArrayList(1);
            }
            _bn.f398_d.add(_dyVar);
            _a1 _a1Var = _a1.f217_a;
            if (_bn.f398_d == null) {
                _bn.f398_d = new ArrayList(1);
            }
            _bn.f398_d.add(_a1Var);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m636_a(String str, _id _idVar) {
        if (str == null || str.isEmpty()) {
            return;
        }
        _lv _lvVarLoad = Doodle.load(str);
        _lvVarLoad.f1826_j = 1;
        _lvVarLoad.f1830_n = new _ez(_idVar);
        _lvVarLoad.m913_a(_lvVarLoad.f1820_d, _lvVarLoad.f1821_e);
    }

    /* JADX INFO: renamed from: _a */
    public static void m635_a(String str, ImageView imageView) {
        int i;
        int i2;
        int i3;
        _b5 _b5Var;
        if (imageView == null || str == null || str.isEmpty()) {
            return;
        }
        _lv _lvVarLoad = Doodle.load(str);
        if (_lvVarLoad.f1822_f == _b5.NOT_SET) {
            switch (_b5.C1465_a.f340_a[imageView.getScaleType().ordinal()]) {
                case 1:
                    _b5Var = _b5.MATRIX;
                    break;
                case 2:
                    _b5Var = _b5.CENTER;
                    break;
                case 3:
                case 4:
                case 5:
                    _b5Var = _b5.FIT_CENTER;
                    break;
                case 6:
                    _b5Var = _b5.CENTER_CROP;
                    break;
                default:
                    _b5Var = _b5.CENTER_INSIDE;
                    break;
            }
            _lvVarLoad.f1822_f = _b5Var;
        }
        _lvVarLoad.f1831_o = new WeakReference<>(imageView);
        if (_lvVarLoad.f1822_f != _b5.NO_CLIP) {
            int i4 = _lvVarLoad.f1820_d;
            if (i4 > 0 && (i3 = _lvVarLoad.f1821_e) > 0) {
                _lvVarLoad.m913_a(i4, i3);
                return;
            }
            if (imageView.getWidth() > 0 && imageView.getHeight() > 0) {
                _lvVarLoad.m913_a(imageView.getWidth(), imageView.getHeight());
                return;
            }
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null && (((i = layoutParams.width) > 0 || i == -2) && ((i2 = layoutParams.height) > 0 || i2 == -2))) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                int i5 = layoutParams2.width;
                int i6 = layoutParams2.height;
                if (i5 >= 0 || i6 >= 0) {
                    if (i5 <= 0) {
                        if (_ov.f2302_d == null) {
                            synchronized (_ov.class) {
                                try {
                                    if (_ov.f2302_d == null) {
                                        _ov.m1067_a();
                                    }
                                } finally {
                                }
                            }
                        }
                        i5 = _ov.f2302_d.x;
                    }
                    if (i6 <= 0) {
                        if (_ov.f2302_d == null) {
                            synchronized (_ov.class) {
                                try {
                                    if (_ov.f2302_d == null) {
                                        _ov.m1067_a();
                                    }
                                } finally {
                                }
                            }
                        }
                        i6 = _ov.f2302_d.y;
                    }
                    _lvVarLoad.m913_a(i5, i6);
                    return;
                }
            } else if (imageView.getWindowToken() == null) {
                imageView.getViewTreeObserver().addOnPreDrawListener(new _lu(_lvVarLoad));
                return;
            }
        }
        _lvVarLoad.m913_a(0, 0);
    }

    /* JADX INFO: renamed from: _a */
    public static void m634_a(ImageView imageView, String str, int i, int i2) {
        if (imageView == null || str == null || str.isEmpty()) {
            return;
        }
        _lv _lvVarLoad = Doodle.load(str);
        _lvVarLoad.f1820_d = i;
        _lvVarLoad.f1821_e = i2;
        _lvVarLoad.f1824_h = false;
        _lvVarLoad.f1830_n = new C1519_a(imageView);
        _lvVarLoad.m913_a(i, i2);
    }
}

package p007cj.mobile;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.lang.ref.WeakReference;
import p007cj.mobile.adsdk.lib.doodle.C1943_f;

/* JADX INFO: loaded from: classes.dex */
public final class _lv {

    /* JADX INFO: renamed from: _a */
    public _b0 f1817_a;

    /* JADX INFO: renamed from: _b */
    public final String f1818_b;

    /* JADX INFO: renamed from: _c */
    public Uri f1819_c;

    /* JADX INFO: renamed from: _d */
    public int f1820_d;

    /* JADX INFO: renamed from: _e */
    public int f1821_e;

    /* JADX INFO: renamed from: _f */
    public _b5 f1822_f;

    /* JADX INFO: renamed from: _g */
    public int f1823_g;

    /* JADX INFO: renamed from: _h */
    public boolean f1824_h;

    /* JADX INFO: renamed from: _i */
    public boolean f1825_i;

    /* JADX INFO: renamed from: _j */
    public int f1826_j;

    /* JADX INFO: renamed from: _k */
    public int f1827_k;

    /* JADX INFO: renamed from: _l */
    public int f1828_l;

    /* JADX INFO: renamed from: _m */
    public C1642_a f1829_m;

    /* JADX INFO: renamed from: _n */
    public _nc f1830_n;

    /* JADX INFO: renamed from: _o */
    public WeakReference<View> f1831_o;

    /* JADX INFO: renamed from: _p */
    public WeakReference<C1943_f> f1832_p;

    /* JADX INFO: renamed from: cj.mobile._lv$_a */
    public static class C1642_a {

        /* JADX INFO: renamed from: _a */
        public Bitmap f1833_a;

        /* JADX INFO: renamed from: _b */
        public long f1834_b;

        public C1642_a(long j) {
            this.f1834_b = j;
        }
    }

    public _lv(int i) {
        this.f1822_f = _b5.NOT_SET;
        this.f1823_g = 1;
        this.f1824_h = true;
        this.f1825_i = false;
        this.f1826_j = 3;
        this.f1827_k = 4;
        String str = _bn.f395_a;
        String strM1066_a = _ov.m1066_a(i);
        this.f1818_b = strM1066_a;
        if (!strM1066_a.isEmpty()) {
            this.f1819_c = Uri.parse(strM1066_a);
        }
        this.f1827_k = 1;
    }

    public _lv(Uri uri) {
        String string;
        this.f1822_f = _b5.NOT_SET;
        this.f1823_g = 1;
        this.f1824_h = true;
        this.f1825_i = false;
        this.f1826_j = 3;
        this.f1827_k = 4;
        String str = _bn.f395_a;
        this.f1819_c = uri;
        if (uri != null) {
            String scheme = uri.getScheme();
            if (scheme == null || scheme.equals(FileSchemeHandler.SCHEME)) {
                StringBuilder sbM779_a = _ib.m779_a("file://");
                sbM779_a.append(uri.getPath());
                string = sbM779_a.toString();
            } else {
                string = uri.toString();
            }
        } else {
            string = "";
        }
        this.f1818_b = string;
    }

    public _lv(String str) {
        this.f1822_f = _b5.NOT_SET;
        this.f1823_g = 1;
        this.f1824_h = true;
        this.f1825_i = false;
        this.f1826_j = 3;
        this.f1827_k = 4;
        String str2 = _bn.f395_a;
        if (TextUtils.isEmpty(str)) {
            str = "";
        } else if (!str.contains("://")) {
            str = "file://" + str;
        }
        this.f1818_b = str;
    }

    /* JADX INFO: renamed from: _a */
    public final Bitmap m911_a(long j) {
        if (j < 0) {
            throw new IllegalArgumentException("Timeout can't be negative");
        }
        this.f1824_h = false;
        this.f1829_m = new C1642_a(j);
        m913_a(this.f1820_d, this.f1821_e);
        return this.f1829_m.f1833_a;
    }

    /* JADX INFO: renamed from: _a */
    public final _b0 m912_a() {
        if (this.f1817_a == null) {
            StringBuilder sb = new StringBuilder(128);
            sb.append(TextUtils.isEmpty(null) ? this.f1818_b : null);
            sb.append(':');
            sb.append('s');
            sb.append(this.f1820_d);
            sb.append('x');
            sb.append(this.f1821_e);
            sb.append(':');
            sb.append('c');
            sb.append(this.f1822_f.f339_a);
            sb.append(':');
            sb.append('f');
            sb.append(_c1.m486_a(this.f1823_g));
            sb.append(':');
            sb.append('u');
            sb.append('0');
            sb.append(':');
            sb.append('d');
            sb.append(this.f1824_h ? '1' : '0');
            this.f1817_a = new _b0(sb.toString());
        }
        return this.f1817_a;
    }

    /* JADX INFO: renamed from: _a */
    public final void m913_a(int i, int i2) {
        View view;
        this.f1820_d = i;
        this.f1821_e = i2;
        _b5 _b5Var = this.f1822_f;
        _b5 _b5Var2 = _b5.NOT_SET;
        if (_b5Var == _b5Var2 && i > 0 && i2 > 0) {
            this.f1822_f = _b5.CENTER_INSIDE;
        }
        _b5 _b5Var3 = this.f1822_f;
        if (_b5Var3 == _b5Var2 || _b5Var3 == _b5.NO_CLIP || i <= 0 || i2 <= 0) {
            this.f1822_f = _b5.NO_CLIP;
            this.f1820_d = 0;
            this.f1821_e = 0;
        }
        WeakReference<View> weakReference = this.f1831_o;
        if (weakReference != null && (view = weakReference.get()) != null && this.f1822_f != _b5.NO_CLIP) {
            int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
            int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
            int i3 = this.f1820_d;
            if (i3 > paddingRight) {
                this.f1820_d = i3 - paddingRight;
            }
            int i4 = this.f1821_e;
            if (i4 > paddingBottom) {
                this.f1821_e = i4 - paddingBottom;
            }
        }
        try {
            _bp.m468_a(this);
        } catch (Throwable th) {
            _fq.m687_a("Doodle", th);
        }
    }
}

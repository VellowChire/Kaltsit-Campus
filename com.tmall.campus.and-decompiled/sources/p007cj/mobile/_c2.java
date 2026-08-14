package p007cj.mobile;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.io.IOException;
import p007cj.mobile._bz;
import p007cj.mobile.adsdk.lib.doodle.C1938_a;
import p007cj.mobile.adsdk.lib.doodle.C1939_b;

/* JADX INFO: loaded from: classes.dex */
public final class _c2 {

    /* JADX INFO: renamed from: _a */
    public final int f438_a;

    /* JADX INFO: renamed from: _b */
    public final int f439_b;

    /* JADX INFO: renamed from: _c */
    public final _lv f440_c;

    /* JADX INFO: renamed from: _d */
    public _bz f441_d;

    public _c2(_lv _lvVar) {
        this.f440_c = _lvVar;
        String str = _lvVar.f1818_b;
        this.f438_a = _lvVar.f1820_d;
        this.f439_b = _lvVar.f1821_e;
    }

    /* JADX INFO: renamed from: _a */
    public final _bz m487_a() throws IOException {
        _bz.InterfaceC1474_a c1476_c;
        Context context;
        String strM1170_c;
        if (this.f441_d == null) {
            _lv _lvVar = this.f440_c;
            String str = _lvVar.f1818_b;
            boolean z = false;
            if (str.startsWith("http")) {
                _b0 _b0Var = new _b0(str);
                C1938_a c1938_a = C1939_b.f2511_a;
                synchronized (c1938_a) {
                    try {
                        if (c1938_a.m1167_a()) {
                            C1938_a._b _bVar = (C1938_a._b) c1938_a.f2503_h.get(_b0Var);
                            if (_bVar != null) {
                                int i = c1938_a.f2500_e;
                                _bVar.f2509_c = i;
                                c1938_a.f2502_g.putInt(_bVar.f2508_b, i);
                                c1938_a.f2500_e++;
                            }
                            strM1170_c = _bVar != null ? c1938_a.m1170_c(_b0Var) : null;
                        } else {
                            strM1170_c = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (strM1170_c == null || !new File(strM1170_c).exists()) {
                    c1938_a.m1163_a(_b0Var);
                    strM1170_c = null;
                }
                if (strM1170_c != null) {
                    c1476_c = new _bz.C1475_b(new File(strM1170_c));
                    z = true;
                } else {
                    if (_lvVar.f1825_i) {
                        throw new IOException("No cache");
                    }
                    int i2 = _lvVar.f1827_k;
                    _ii.m787_a(i2);
                    if (i2 == 4 || i2 == 2) {
                        String str2 = _bn.f395_a;
                        c1476_c = new _bz.C1475_b(C1939_b.m1172_a(C1939_b.m1175_a(1, str), _b0Var, true));
                    } else {
                        String str3 = _bn.f395_a;
                        c1476_c = new _bz.C1476_c(str, C1939_b.m1175_a(1, str), null);
                    }
                }
            } else if (str.startsWith("file:///android_asset/")) {
                c1476_c = new _bz.C1476_c(str, _ov.f2299_a.getAssets().open(str.substring(22)), null);
            } else if (str.startsWith("file://")) {
                c1476_c = new _bz.C1475_b(new File(str.substring(7)));
            } else {
                String str4 = _bn.f395_a;
                Uri uri = _lvVar.f1819_c;
                if (uri == null) {
                    uri = Uri.parse(str);
                }
                if (_ov.f2300_b == null && (context = _ov.f2299_a) != null) {
                    _ov.f2300_b = context.getContentResolver();
                }
                c1476_c = new _bz.C1476_c(str, _ov.f2300_b.openInputStream(uri), uri);
            }
            this.f441_d = new _bz(str, c1476_c, z);
        }
        return this.f441_d;
    }
}

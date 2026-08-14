package p007cj.mobile;

import android.text.TextUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class _dj implements _g9 {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ _dm f721_a;

    public _dj(_dm _dmVar) {
        this.f721_a = _dmVar;
    }

    /* JADX INFO: renamed from: _a */
    public final void m566_a() {
        C1522_f c1522_f;
        List<Integer> list;
        _gq _gqVar = this.f721_a.f732_i;
        if (_gqVar != null) {
            _gqVar.f1226_q = System.currentTimeMillis();
            ConcurrentHashMap<String, Long> concurrentHashMap = _il.f1406_a;
            if ((!concurrentHashMap.isEmpty()) || (c1522_f = _gqVar.f1212_c) == null) {
                return;
            }
            C1587_i c1587_i = c1522_f.f910_s;
            _gqVar.f1218_i = c1587_i;
            if (c1587_i == null) {
                return;
            }
            _gqVar.f1219_j = c1587_i.m769_d();
            String str = _gqVar.f1213_d;
            if (!TextUtils.isEmpty(str)) {
                concurrentHashMap.put(str, Long.valueOf(System.currentTimeMillis()));
            }
            _gqVar.f1220_k = _gqVar.f1218_i.m766_b(_gqVar.f1219_j);
            List<Integer> list2 = _gqVar.f1218_i.f1347_g;
            _gqVar.f1221_l = list2 != null && list2.contains(5);
            _gqVar.f1218_i.getClass();
            _gqVar.f1222_m = _gqVar.f1218_i.m770_d(_gqVar.f1219_j);
            _gqVar.f1223_n = _gqVar.f1218_i.m768_c(_gqVar.f1219_j);
            C1587_i c1587_i2 = _gqVar.f1218_i;
            _gqVar.f1224_o = c1587_i2.f1350_j;
            _gqVar.f1225_p = _gqVar.f1219_j && (list = c1587_i2.f1347_g) != null && list.contains(4);
            if (!_gqVar.m722_a(true)) {
                _gqVar.m719_a(_gqVar.f1210_a, false);
            } else {
                if (1 == _gqVar.f1224_o) {
                    _gqVar.m719_a(_gqVar.f1210_a, true);
                    return;
                }
                long jM763_a = _gqVar.f1218_i.m763_a();
                _gqVar.f1232_w.removeCallbacks(_gqVar.f1233_x);
                _gqVar.f1232_w.postDelayed(_gqVar.f1233_x, jM763_a);
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m567_a(int i) {
        _gq _gqVar = this.f721_a.f732_i;
        if (_gqVar != null) {
            try {
                if (i != 0) {
                    if (_gqVar.f1209_A.get()) {
                        _gqVar.f1209_A.set(false);
                        String str = _gqVar.f1213_d;
                        ConcurrentHashMap<String, Long> concurrentHashMap = _il.f1406_a;
                        if (!TextUtils.isEmpty(str)) {
                            _il.f1406_a.remove(str);
                        }
                        _n8.m999_a(_gqVar.f1213_d);
                        return;
                    }
                    return;
                }
                if (_gqVar.f1209_A.get()) {
                    return;
                }
                if (_gqVar.m722_a(false) || _gqVar.m725_b(false)) {
                    ConcurrentHashMap<String, Long> concurrentHashMap2 = _il.f1406_a;
                    if (!(!concurrentHashMap2.isEmpty())) {
                        String str2 = _gqVar.f1213_d;
                        if (!TextUtils.isEmpty(str2)) {
                            concurrentHashMap2.put(str2, Long.valueOf(System.currentTimeMillis()));
                        }
                    }
                }
                if (!_gqVar.m722_a(true)) {
                    _gqVar.m719_a(_gqVar.f1210_a, false);
                } else if (1 == _gqVar.f1224_o) {
                    _gqVar.m719_a(_gqVar.f1210_a, true);
                }
            } catch (Exception unused) {
            }
        }
    }
}

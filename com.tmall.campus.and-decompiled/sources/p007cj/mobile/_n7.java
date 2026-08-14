package p007cj.mobile;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class _n7 {

    /* JADX INFO: renamed from: _a */
    public String f2084_a;

    /* JADX INFO: renamed from: _b */
    public int f2085_b;

    /* JADX INFO: renamed from: _c */
    public int f2086_c;

    /* JADX INFO: renamed from: _d */
    public boolean f2087_d;

    /* JADX INFO: renamed from: _e */
    public long f2088_e;

    /* JADX INFO: renamed from: _f */
    public _my f2089_f;

    /* JADX INFO: renamed from: _a */
    public static _n7 m997_a(String str, boolean z, C1587_i c1587_i) {
        int i;
        List<Integer> list;
        float f;
        float f2;
        _my _myVarM985_a;
        List<Integer> list2;
        _n7 _n7Var = new _n7();
        _n7Var.f2084_a = str;
        if (c1587_i != null) {
            boolean z2 = false;
            if (c1587_i.m765_b()) {
                i = 0;
            } else {
                List<Integer> list3 = c1587_i.f1347_g;
                i = (list3 != null && list3.contains(1) && c1587_i.m769_d()) ? c1587_i.f1348_h : c1587_i.f1342_b;
            }
            _n7Var.f2085_b = i;
            _n7Var.f2086_c = c1587_i.m765_b() ? 7 : (c1587_i.m769_d() && (list = c1587_i.f1347_g) != null && list.contains(1)) ? 5 : 1;
            if (z || (c1587_i.m769_d() && (list2 = c1587_i.f1347_g) != null && list2.contains(1))) {
                z2 = true;
            }
            _n7Var.f2087_d = z2;
            _n7Var.f2088_e = z ? c1587_i.m763_a() : c1587_i.f1343_c;
            if (c1587_i.m765_b()) {
                _myVarM985_a = _my.m985_a(0.0f, 0.0f);
            } else {
                List<Integer> list4 = c1587_i.f1347_g;
                if (list4 != null && list4.contains(1) && c1587_i.m769_d()) {
                    f = c1587_i.f1359_s;
                    f2 = c1587_i.f1361_u;
                } else {
                    f = c1587_i.f1358_r;
                    f2 = c1587_i.f1360_t;
                }
                _myVarM985_a = _my.m985_a(f, f2);
            }
            _n7Var.f2089_f = _myVarM985_a;
        }
        return _n7Var;
    }

    /* JADX INFO: renamed from: _a */
    public static _n7 m996_a(String str, C1587_i c1587_i) {
        _n7 _n7Var = new _n7();
        _n7Var.f2084_a = str;
        if (c1587_i != null) {
            _n7Var.f2085_b = c1587_i.f1342_b;
            _n7Var.f2086_c = 1;
            _n7Var.f2087_d = false;
            _n7Var.f2088_e = c1587_i.f1343_c;
            _n7Var.f2089_f = _my.m985_a(c1587_i.f1358_r, c1587_i.f1360_t);
        }
        return _n7Var;
    }
}

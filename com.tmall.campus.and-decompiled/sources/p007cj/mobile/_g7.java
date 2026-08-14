package p007cj.mobile;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _g7 implements _hv {

    /* JADX INFO: renamed from: _a */
    public _hv[] f1064_a;

    /* JADX INFO: renamed from: cj.mobile._g7$_b */
    public static class C1544_b {

        /* JADX INFO: renamed from: _a */
        public final _cg f1069_a;

        /* JADX INFO: renamed from: _b */
        public final _ck f1070_b;

        public C1544_b(_cg _cgVar, _ck _ckVar) {
            this.f1069_a = _cgVar;
            this.f1070_b = _ckVar;
        }
    }

    public _g7(_hv... _hvVarArr) {
        this.f1064_a = _hvVarArr;
    }

    /* JADX INFO: renamed from: _a */
    public static C1544_b m704_a(_g7 _g7Var, List list) {
        _g7Var.getClass();
        Iterator it = list.iterator();
        C1544_b c1544_b = null;
        long j = -1;
        while (it.hasNext()) {
            C1544_b c1544_b2 = (C1544_b) it.next();
            String str = c1544_b2.f1070_b.f603_g;
            if (!TextUtils.isEmpty(str) && TextUtils.isDigitsOnly(str)) {
                long jLongValue = Long.valueOf(str).longValue();
                if (jLongValue > j) {
                    c1544_b = c1544_b2;
                    j = jLongValue;
                } else {
                    Logger.m1202d("Scrapped policy version " + str);
                }
            }
        }
        Logger.m1209i("Apply policy version " + j);
        return c1544_b;
    }

    @Override // p007cj.mobile._hv
    /* JADX INFO: renamed from: _a */
    public final void mo599_a(_hw _hwVar) {
        mo600_b(_hwVar);
    }

    @Override // p007cj.mobile._hv
    /* JADX INFO: renamed from: _b */
    public final void mo600_b(_hw _hwVar) {
        AtomicInteger atomicInteger = new AtomicInteger(this.f1064_a.length);
        ArrayList arrayList = new ArrayList();
        for (_hv _hvVar : this.f1064_a) {
            _hvVar.mo599_a(new C1543_a(atomicInteger, arrayList, _hwVar));
        }
    }

    /* JADX INFO: renamed from: cj.mobile._g7$_a */
    public class C1543_a implements _hw {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AtomicInteger f1065_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ List f1066_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ _hw f1067_c;

        public C1543_a(AtomicInteger atomicInteger, ArrayList arrayList, _hw _hwVar) {
            this.f1065_a = atomicInteger;
            this.f1066_b = arrayList;
            this.f1067_c = _hwVar;
        }

        @Override // p007cj.mobile._hw
        /* JADX INFO: renamed from: _a */
        public final void mo504_a(String str) {
            C1544_b c1544_bM704_a;
            _ck _ckVar;
            if (this.f1065_a.get() != 0 || this.f1067_c == null || (c1544_bM704_a = _g7.m704_a(_g7.this, this.f1066_b)) == null || (_ckVar = c1544_bM704_a.f1070_b) == null || TextUtils.isEmpty(_ckVar.f597_a)) {
                return;
            }
            this.f1067_c.mo504_a(c1544_bM704_a.f1070_b.f597_a);
        }

        @Override // p007cj.mobile._hw
        /* JADX INFO: renamed from: _b */
        public final void mo505_b(String str) {
            C1544_b c1544_bM704_a;
            _cg _cgVar;
            if (this.f1065_a.get() != 0 || this.f1067_c == null || (c1544_bM704_a = _g7.m704_a(_g7.this, this.f1066_b)) == null || (_cgVar = c1544_bM704_a.f1069_a) == null || TextUtils.isEmpty(_cgVar.f499_f)) {
                return;
            }
            this.f1067_c.mo505_b(c1544_bM704_a.f1069_a.f499_f);
        }

        @Override // p007cj.mobile._hw
        /* JADX INFO: renamed from: _c */
        public final void mo506_c(String str) {
            int iDecrementAndGet = this.f1065_a.decrementAndGet();
            Logger.m1205e("Policy filtering error " + str);
            if (iDecrementAndGet == 0) {
                C1544_b c1544_bM704_a = _g7.m704_a(_g7.this, this.f1066_b);
                if (c1544_bM704_a == null) {
                    Logger.m1202d("Complete policy filtering, not find Policy");
                    _hw _hwVar = this.f1067_c;
                    if (_hwVar != null) {
                        _hwVar.mo506_c("Complete policy filtering, not find Policy");
                        return;
                    }
                    return;
                }
                _ck _ckVar = c1544_bM704_a.f1070_b;
                Logger.m1202d("Complete policy filtering, find policy " + (_ckVar == null ? "null" : _ckVar.f603_g));
                _hw _hwVar2 = this.f1067_c;
                if (_hwVar2 != null) {
                    _hwVar2.mo503_a(c1544_bM704_a.f1069_a, c1544_bM704_a.f1070_b);
                }
            }
        }

        @Override // p007cj.mobile._hw
        /* JADX INFO: renamed from: _a */
        public final void mo503_a(_cg _cgVar, _ck _ckVar) {
            int iDecrementAndGet = this.f1065_a.decrementAndGet();
            if (_ckVar != null) {
                this.f1066_b.add(new C1544_b(_cgVar, _ckVar));
            }
            if (iDecrementAndGet == 0) {
                C1544_b c1544_bM704_a = _g7.m704_a(_g7.this, this.f1066_b);
                if (c1544_bM704_a == null) {
                    Logger.m1202d("Complete policy filtering, not find Policy");
                    _hw _hwVar = this.f1067_c;
                    if (_hwVar != null) {
                        _hwVar.mo506_c("MultiplePolicyLoader 未发现合适的 Policy");
                        return;
                    }
                    return;
                }
                _ck _ckVar2 = c1544_bM704_a.f1070_b;
                Logger.m1202d("Complete policy filtering, find policy " + (_ckVar2 == null ? "null" : _ckVar2.f603_g));
                _hw _hwVar2 = this.f1067_c;
                if (_hwVar2 != null) {
                    _hwVar2.mo503_a(c1544_bM704_a.f1069_a, c1544_bM704_a.f1070_b);
                }
            }
        }
    }
}

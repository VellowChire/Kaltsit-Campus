package p007cj.mobile;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.anythink.core.p215e.C5263b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.SortedSet;
import java.util.Timer;
import java.util.TimerTask;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _jg {

    /* JADX INFO: renamed from: _b */
    public final SortedSet f1520_b;

    /* JADX INFO: renamed from: _d */
    public final _ch f1522_d;

    /* JADX INFO: renamed from: _e */
    public final Error f1523_e;

    /* JADX INFO: renamed from: _h */
    public final AtomicBoolean f1526_h = new AtomicBoolean();

    /* JADX INFO: renamed from: _g */
    public final long f1525_g = 3500;

    /* JADX INFO: renamed from: _c */
    public final AtomicBoolean f1521_c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: _f */
    public final Timer f1524_f = new Timer();

    /* JADX INFO: renamed from: _a */
    public final HashSet f1519_a = new HashSet();

    /* JADX INFO: renamed from: cj.mobile._jg$_a */
    public class C1610_a extends TimerTask {
        public C1610_a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public final void run() {
            try {
                _jg _jgVar = _jg.this;
                Logger.m1206e("ConcurrentHolder", "doCallback:CALL--TIMER_OVER cost(ms):" + _jg.this.f1525_g + " execute:" + _jg.m815_a(_jgVar, _jgVar.f1521_c, _jgVar.f1522_d, _jgVar.f1520_b, _jgVar.f1523_e));
            } catch (Exception e) {
                e.printStackTrace();
                Logger.m1206e("ConcurrentHolder", e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._jg$_b */
    public static abstract class AbstractC1611_b<E extends _bg> extends TreeSet<E> {

        /* JADX INFO: renamed from: _a */
        public _ch f1528_a;

        /* JADX INFO: renamed from: _b */
        public ArrayList f1529_b;

        public AbstractC1611_b(C1612_c c1612_c, _ch _chVar) {
            super(c1612_c);
            this.f1528_a = _chVar;
            ArrayList arrayListM509_a = _chVar.m509_a();
            this.f1529_b = new ArrayList(arrayListM509_a.size());
            Iterator it = arrayListM509_a.iterator();
            while (it.hasNext()) {
                this.f1529_b.add(Integer.valueOf(((_ci) it.next()).m519_i()));
            }
            Collections.sort(this.f1529_b, new _jl());
        }

        /* JADX INFO: renamed from: _a */
        public abstract void mo813_a();

        @Override // java.util.TreeSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: _a, reason: merged with bridge method [inline-methods] */
        public final boolean add(E e) {
            AtomicInteger atomicInteger;
            boolean z = false;
            if (e != null) {
                boolean zAdd = e.mo462_g() ? super.add(e) : false;
                if (e.f366_f.compareAndSet(false, true) && (atomicInteger = e.f365_e) != null) {
                    atomicInteger.decrementAndGet();
                }
                z = zAdd;
            }
            if (e.mo461_f()) {
                Iterator it = this.f1529_b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Integer num = (Integer) it.next();
                    if (num.intValue() == e.m460_e()) {
                        it.remove();
                        Logger.m1206e("ConcurrentHolder", "addCallback:ERROR_REMOVE--" + e.m459_d().f2259_b + " weight:" + num);
                        break;
                    }
                }
            }
            Iterator it2 = this.f1529_b.iterator();
            if (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                int i = this.f1528_a.f506_e;
                if (i == 0) {
                    Iterator<E> it3 = iterator();
                    if (it3.hasNext()) {
                        E next = it3.next();
                        StringBuilder sbM779_a = _ib.m779_a("addCallback:TIME_PRIORITY--");
                        sbM779_a.append(next.m459_d().f2259_b);
                        sbM779_a.append("--targetWeight:");
                        sbM779_a.append(num2);
                        sbM779_a.append("--isLoaded:");
                        sbM779_a.append(next.mo462_g());
                        Logger.m1206e("ConcurrentHolder", sbM779_a.toString());
                        mo813_a();
                        return z;
                    }
                } else if (i == 1) {
                    StringBuilder sbM779_a2 = _ib.m779_a("addCallback:WEIGHT_PRIORITY--");
                    sbM779_a2.append(e.m459_d().f2259_b);
                    sbM779_a2.append("--targetWeight:");
                    sbM779_a2.append(num2);
                    sbM779_a2.append("--runningCounter:");
                    sbM779_a2.append(e.m458_c());
                    sbM779_a2.append("--isLoaded:");
                    sbM779_a2.append(e.mo462_g());
                    Logger.m1206e("ConcurrentHolder", sbM779_a2.toString());
                    if (e.m458_c() == 0) {
                        mo813_a();
                        return z;
                    }
                } else if (i == 3) {
                    StringBuilder sbM779_a3 = _ib.m779_a("addCallback:SERIAL_PRIORITY--");
                    sbM779_a3.append(e.m459_d().f2259_b);
                    sbM779_a3.append("--targetWeight:");
                    sbM779_a3.append(num2);
                    sbM779_a3.append("--runningCounter:");
                    sbM779_a3.append(e.m458_c());
                    sbM779_a3.append("--isLoaded:");
                    sbM779_a3.append(e.mo462_g());
                    Logger.m1206e("ConcurrentHolder", sbM779_a3.toString());
                    if (e.m458_c() == 0) {
                        mo813_a();
                        return z;
                    }
                } else if (i == 4) {
                    StringBuilder sbM779_a4 = _ib.m779_a("addCallback: ");
                    sbM779_a4.append(e.toString());
                    Logger.m1203d("ConcurrentHolder", sbM779_a4.toString());
                    if (e.m458_c() == 0) {
                        mo813_a();
                        return z;
                    }
                }
            } else {
                mo813_a();
            }
            return z;
        }
    }

    /* JADX INFO: renamed from: cj.mobile._jg$_c */
    public static class C1612_c implements Comparator<_bg> {

        /* JADX INFO: renamed from: _a */
        public _ch f1530_a;

        public C1612_c(_ch _chVar) {
            this.f1530_a = _chVar;
        }

        @Override // java.util.Comparator
        public final int compare(_bg _bgVar, _bg _bgVar2) {
            _bg _bgVar3 = _bgVar;
            _bg _bgVar4 = _bgVar2;
            if (this.f1530_a.f506_e != 1) {
                if (!_bgVar3.equals(_bgVar4)) {
                    return 1;
                }
            } else if (!_bgVar3.equals(_bgVar4)) {
                int iM460_e = _bgVar4.m460_e() - _bgVar3.m460_e();
                if (iM460_e == 0) {
                    return 1;
                }
                return iM460_e;
            }
            return 0;
        }
    }

    public _jg(_ch _chVar, Error error) {
        this.f1522_d = _chVar;
        this.f1523_e = error;
        this.f1520_b = Collections.synchronizedSortedSet(new _jf(this, new C1612_c(_chVar), _chVar, _chVar, error));
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m815_a(_jg _jgVar, AtomicBoolean atomicBoolean, _ch _chVar, Set set, Error error) {
        _jgVar.getClass();
        if (!atomicBoolean.compareAndSet(false, true)) {
            return false;
        }
        _jgVar.m818_a(new AtomicInteger(), _chVar, set, new ArrayList(), error);
        return true;
    }

    /* JADX INFO: renamed from: _a */
    public final void m817_a() {
        this.f1526_h.set(true);
    }

    /* JADX INFO: renamed from: _b */
    public final void m819_b() {
        this.f1524_f.schedule(new C1610_a(), this.f1525_g);
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m816_a(AdSlot adSlot, _ch _chVar, _ci _ciVar) {
        if (_chVar == null || _ciVar == null) {
            return true;
        }
        int i = _ciVar.f531_e;
        int i2 = _chVar.f506_e;
        return ((i2 == 2 || i2 == 1) && i == 0) ? false : true;
    }

    /* JADX INFO: renamed from: _a */
    public static AdSlot m814_a(Context context, AdSlot adSlot, _ci _ciVar) {
        AdSlot adSlotMo1113_b = adSlot.mo1113_b(_ciVar);
        ViewGroup viewGroupMo1104_a = adSlot.mo1104_a();
        if (viewGroupMo1104_a != null) {
            ViewGroup.LayoutParams layoutParams = viewGroupMo1104_a.getLayoutParams();
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(layoutParams));
            adSlotMo1113_b.mo1108_a(frameLayout);
        }
        return adSlotMo1113_b;
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x052f  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m818_a(AtomicInteger atomicInteger, _ch _chVar, Collection collection, ArrayList arrayList, Error error) {
        boolean z;
        Object obj;
        String str;
        StringBuilder sb;
        StringBuilder sb2;
        _ok _okVarM459_d;
        atomicInteger.incrementAndGet();
        int i = _chVar.f506_e;
        ArrayList<_bg> arrayList2 = new ArrayList(collection);
        int i2 = _chVar.f503_b;
        int i3 = _chVar.f502_a;
        int i4 = 3;
        if (i2 != 0 && i3 > 0) {
            Logger.m1206e("ConcurrentHolder", "doCallback:FILTER_START--ACTION:" + i2);
            arrayList2.clear();
            int i5 = 0;
            for (_bg _bgVar : this.f1519_a) {
                if (_bgVar != null) {
                    if (i2 == 2 || i2 == 3) {
                        _bgVar.m459_d();
                    }
                    if (i3 <= 0) {
                        StringBuilder sbM779_a = _ib.m779_a("doCallback:UP_TO_MAX(");
                        sbM779_a.append(_bgVar.m459_d().f2259_b);
                        sbM779_a.append(")--count:");
                        sbM779_a.append(0);
                        Logger.m1206e("ConcurrentHolder", sbM779_a.toString());
                        i5++;
                    }
                }
            }
            for (_bg _bgVar2 : new ArrayList(arrayList2)) {
                if (_bgVar2 != null && _bgVar2.m459_d() != null) {
                    String str2 = ")--ADD_SECOND:";
                    if (i2 == 2) {
                        _bgVar2.m459_d();
                        str = "doCallback:FILTER--IMP(";
                        if (arrayList == null || i3 > 0) {
                            arrayList2.add(_bgVar2);
                            sb = new StringBuilder();
                            sb.append(str);
                            sb.append(0);
                            sb.append(")--ADD_FIRST:");
                            _okVarM459_d = _bgVar2.m459_d();
                            sb2 = sb;
                            sb2.append(_okVarM459_d.f2259_b);
                            Logger.m1206e("ConcurrentHolder", sb2.toString());
                            i4 = 3;
                        } else {
                            arrayList.add(_bgVar2);
                            sb2 = new StringBuilder();
                            sb2.append(str);
                            sb2.append(0);
                            sb2.append(str2);
                            _okVarM459_d = _bgVar2.m459_d();
                            sb2.append(_okVarM459_d.f2259_b);
                            Logger.m1206e("ConcurrentHolder", sb2.toString());
                            i4 = 3;
                        }
                    } else if (i2 != i4) {
                        sb2 = new StringBuilder();
                        sb2.append("doCallback:FILTER--UNKNOWN--");
                        sb2.append(i2);
                        str2 = "--SKIP:";
                        sb2.append(str2);
                        _okVarM459_d = _bgVar2.m459_d();
                        sb2.append(_okVarM459_d.f2259_b);
                        Logger.m1206e("ConcurrentHolder", sb2.toString());
                        i4 = 3;
                    } else {
                        _bgVar2.m459_d();
                        str = "doCallback:FILTER--CLK(";
                        if (arrayList == null || i3 > 0) {
                            arrayList2.add(_bgVar2);
                            sb = new StringBuilder();
                            sb.append(str);
                            sb.append(0);
                            sb.append(")--ADD_FIRST:");
                            _okVarM459_d = _bgVar2.m459_d();
                            sb2 = sb;
                            sb2.append(_okVarM459_d.f2259_b);
                            Logger.m1206e("ConcurrentHolder", sb2.toString());
                            i4 = 3;
                        } else {
                            arrayList.add(_bgVar2);
                            sb2 = new StringBuilder();
                            sb2.append(str);
                            sb2.append(0);
                            sb2.append(str2);
                            _okVarM459_d = _bgVar2.m459_d();
                            sb2.append(_okVarM459_d.f2259_b);
                            Logger.m1206e("ConcurrentHolder", sb2.toString());
                            i4 = 3;
                        }
                    }
                }
            }
            if (i5 == this.f1519_a.size()) {
                Logger.m1206e("ConcurrentHolder", "doCallback:FILTER--RESET_ALL");
                Iterator it = this.f1519_a.iterator();
                while (it.hasNext()) {
                    _ok _okVarM459_d2 = ((_bg) it.next()).m459_d();
                    if (i2 == 2 || i2 == 3) {
                        String str3 = _okVarM459_d2.f2258_a;
                    }
                }
            }
            if (arrayList2.isEmpty() && arrayList != null && !arrayList.isEmpty()) {
                Logger.m1206e("ConcurrentHolder", "doCallback:FILTER--RESET_SECOND_TO_FIRST");
                arrayList2.addAll(arrayList);
                arrayList.clear();
            }
        }
        int iM460_e = Integer.MAX_VALUE;
        int iM460_e2 = 0;
        _bg _bgVar3 = null;
        for (_bg _bgVar4 : arrayList2) {
            iM460_e2 = _bgVar4.m460_e() + iM460_e2;
            if (i == 0) {
                _bgVar4.mo455_a();
                _bgVar4.m464_i();
                Logger.m1206e("ConcurrentHolder", "doCallback:TIME_PRIORITY--" + _bgVar4.m459_d().f2259_b);
                Logger.m1206e("ConcurrentHolder", "doCallback:END--selected(" + _bgVar4.m459_d().f2259_b + "):" + _bgVar4.m457_b());
                return true;
            }
            if (i == 1) {
                StringBuilder sbM779_a2 = _ib.m779_a("doCallback:COUNT_ALL_WEIGHT(");
                sbM779_a2.append(_bgVar4.m459_d().f2259_b);
                sbM779_a2.append(")--WEIGHT--");
                sbM779_a2.append(_bgVar4.m460_e());
                Logger.m1206e("ConcurrentHolder", sbM779_a2.toString());
            } else if (i != 3) {
                if (i != 4) {
                    StringBuilder sbM779_a3 = _ib.m779_a("doCallback:END--UNKNOWN--");
                    sbM779_a3.append(_bgVar4.m459_d().f2259_b);
                    sbM779_a3.append("--TYPE:");
                    sbM779_a3.append(i);
                    Logger.m1206e("ConcurrentHolder", sbM779_a3.toString());
                    _bgVar4.mo456_a(new AdErrorImpl(10001, "priorityPolicy is not supported", (Object) null));
                    return true;
                }
                StringBuilder sbM779_a4 = _ib.m779_a("doCallback: ");
                sbM779_a4.append(_bgVar4.toString());
                Logger.m1203d("ConcurrentHolder", sbM779_a4.toString());
            } else {
                if (_bgVar4.mo462_g() && _bgVar4.m460_e() < iM460_e) {
                    iM460_e = _bgVar4.m460_e();
                    _bgVar3 = _bgVar4;
                }
                StringBuilder sbM779_a5 = _ib.m779_a("doCallback:");
                sbM779_a5.append(i2 == 0 ? "LEVEL_PRIORITY--" : "SMART_PRIORITY--");
                sbM779_a5.append(_bgVar4.m459_d().f2259_b);
                sbM779_a5.append("（");
                sbM779_a5.append(_bgVar4.m460_e());
                sbM779_a5.append("）");
                Logger.m1206e("ConcurrentHolder", sbM779_a5.toString());
            }
        }
        if (i == 1) {
            z = false;
            if (iM460_e2 > 0) {
                int iNextInt = new Random().nextInt(iM460_e2);
                StringBuilder sbM779_a6 = _ib.m779_a("doCallback:SELECTING--COUNT_SIZE: ");
                sbM779_a6.append(arrayList2.size());
                sbM779_a6.append("--TOTAL:");
                sbM779_a6.append(iM460_e2);
                sbM779_a6.append("--RAND:");
                sbM779_a6.append(iNextInt);
                Logger.m1206e("ConcurrentHolder", sbM779_a6.toString());
                int iM460_e3 = 0;
                for (_bg _bgVar5 : arrayList2) {
                    iM460_e3 += _bgVar5.m460_e();
                    StringBuilder sbM779_a7 = _ib.m779_a("doCallback:SELECTING(");
                    sbM779_a7.append(_bgVar5.m459_d().f2259_b);
                    sbM779_a7.append(")--SUM:");
                    sbM779_a7.append(iM460_e3);
                    sbM779_a7.append("--RAND:");
                    sbM779_a7.append(iNextInt);
                    Logger.m1206e("ConcurrentHolder", sbM779_a7.toString());
                    if (iM460_e3 > iNextInt) {
                        C1976_d.m1231_c(new _ji(_bgVar5));
                        _bgVar5.m464_i();
                        Logger.m1206e("ConcurrentHolder", "doCallback:END--selected(" + _bgVar5.m459_d().f2259_b + "):" + _bgVar5.m457_b());
                        return true;
                    }
                }
            }
        } else if (i != 3) {
            if (i == 4) {
                Collections.sort(arrayList2, new _jj());
                if (!arrayList2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    _ci _ciVar = ((_bg) arrayList2.get(0)).f363_c;
                    long j = _ciVar != null ? _ciVar.f534_h : 0L;
                    for (_bg _bgVar6 : arrayList2) {
                        _ci _ciVar2 = _bgVar6.f363_c;
                        if ((_ciVar2 != null ? _ciVar2.f534_h : 0L) != j) {
                            break;
                        }
                        arrayList3.add(_bgVar6);
                    }
                    _bg _bgVar7 = (_bg) arrayList3.get(new Random().nextInt(arrayList3.size()));
                    StringBuilder sbM779_a8 = _ib.m779_a("bingo: ");
                    sbM779_a8.append(_bgVar7.toString());
                    Logger.m1203d("ConcurrentHolder", sbM779_a8.toString());
                    C1976_d.m1231_c(new _jk(_bgVar7));
                    _bgVar7.m464_i();
                    return true;
                }
            }
            z = false;
        } else {
            z = false;
            if (_bgVar3 != null && _bgVar3.mo462_g()) {
                C1976_d.m1231_c(new _jh(_bgVar3));
                _bgVar3.m464_i();
                Logger.m1206e("ConcurrentHolder", "doCallback:END--selected(" + _bgVar3.m459_d().f2259_b + "):" + _bgVar3.m457_b());
                return true;
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            return m818_a(atomicInteger, _chVar, arrayList, (ArrayList) null, error);
        }
        Logger.m1206e("ConcurrentHolder", "doCallback:END--No ad");
        HashSet hashSet = this.f1519_a;
        if (hashSet == null || hashSet.isEmpty()) {
            obj = null;
        } else {
            _bg _bgVar8 = (_bg) this.f1519_a.iterator().next();
            HashSet<_bg> hashSet2 = this.f1519_a;
            _ok _okVar = _bgVar8.f364_d;
            AdSlot adSlot = _bgVar8.f362_b;
            if (_okVar != null && adSlot != null && adSlot.mo1127_i() != null) {
                JSONArray jSONArray = new JSONArray();
                try {
                    for (_bg _bgVar9 : hashSet2) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("code", _bgVar9.m459_d().f2263_f);
                        jSONObject.put("message", _bgVar9.m459_d().f2264_g);
                        jSONObject.put(C5263b.a.f18272H, _bgVar9.m457_b());
                        jSONArray.put(jSONObject);
                    }
                } catch (Exception unused) {
                }
                adSlot.mo1107_a(_okVar.f2272_o);
                adSlot.mo1115_b(_okVar.f2274_q);
                _ok _okVar2 = new _ok("", _okVar.f2259_b, adSlot);
                _okVar2.f2265_h = _okVar2.f2265_h;
                _oj _ojVar = _okVar2.f2277_t;
                boolean z2 = true;
                boolean z3 = true;
                boolean z4 = true;
                for (_bg _bgVar10 : hashSet2) {
                    int i6 = _bgVar10.m459_d().f2263_f;
                    if (i6 != 10001) {
                        z3 = z;
                    }
                    if (i6 != 10001) {
                        z2 = z;
                    }
                    if (PtgApiProvider.providerName.equals(_bgVar10.m457_b()) && i6 != 10001) {
                        z4 = z;
                    }
                }
                _ojVar.m1034_f(z2 ? 1 : z3 ? 2 : z4 ? 4 : 3);
                _okVar2.f2277_t.m1032_e(10001);
                _okVar2.f2277_t.m1037_g(jSONArray.toString());
                _okVar2.f2277_t.m1044_m(adSlot.getPtgSlotID());
                _okVar2.f2277_t.m1021_a(adSlot.mo1128_j());
                _okVar2.f2277_t.m1029_c(PtgAdSdk.getConfig().getAppVersionName());
                _okVar2.f2277_t.m1027_b(PtgAdSdk.getConfig().getAppVersionCode());
                _okVar2.f2277_t.m1043_l(PtgAdSdk.getConfig().getSdkVersionName());
                _okVar2.f2277_t.m1042_k(PtgAdSdk.getConfig().getSdkVersionCode());
                _okVar2.f2277_t.m1040_i(PtgAdSdk.getConfig().getMediaId());
                _okVar2.f2277_t.m1041_j(PtgAdSdk.getConfig().getPolicyVersion());
                _okVar2.f2277_t.m1028_c(adSlot.mo1127_i().f525_S);
                obj = null;
                _om.m1056_a().m1057_a(adSlot.mo1127_i().m517_g(), "inAppErr", _okVar2, null);
            }
        }
        error.onError(new AdErrorImpl(10001, "No ad", obj));
        return true;
    }
}

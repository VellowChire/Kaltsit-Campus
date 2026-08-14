package p007cj.mobile.adsdk.lib.provider;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import p007cj.mobile.C1697_x;
import p007cj.mobile._a9;
import p007cj.mobile._ae;
import p007cj.mobile._ak;
import p007cj.mobile._av;
import p007cj.mobile._bh;
import p007cj.mobile._bi;
import p007cj.mobile._bj;
import p007cj.mobile._bk;
import p007cj.mobile._bl;
import p007cj.mobile._ca;
import p007cj.mobile._cf;
import p007cj.mobile._ch;
import p007cj.mobile._ci;
import p007cj.mobile._d7;
import p007cj.mobile._d8;
import p007cj.mobile._em;
import p007cj.mobile._f3;
import p007cj.mobile._f4;
import p007cj.mobile._ge;
import p007cj.mobile._gf;
import p007cj.mobile._ib;
import p007cj.mobile._jg;
import p007cj.mobile._jq;
import p007cj.mobile._kt;
import p007cj.mobile._m3;
import p007cj.mobile._m4;
import p007cj.mobile._n1;
import p007cj.mobile._n2;
import p007cj.mobile._n3;
import p007cj.mobile._n4;
import p007cj.mobile._n5;
import p007cj.mobile._n6;
import p007cj.mobile._ng;
import p007cj.mobile._nh;
import p007cj.mobile._oa;
import p007cj.mobile._pa;
import p007cj.mobile._pb;
import p007cj.mobile._pc;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryManger;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c */
/* JADX INFO: loaded from: classes.dex */
public final class C1949_c implements PtgAdNative {

    /* JADX INFO: renamed from: _d */
    public static final _kt f2568_d = new _kt(null);

    /* JADX INFO: renamed from: _e */
    public static final Random f2569_e = new Random();

    /* JADX INFO: renamed from: _a */
    public HashMap f2570_a = new HashMap();

    /* JADX INFO: renamed from: _b */
    public HashMap f2571_b = new HashMap();

    /* JADX INFO: renamed from: _c */
    public _cf f2572_c;

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_a */
    public class _a implements _ca.InterfaceC1481_c {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdSlot f2573_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ PtgAdNative.SplashAdListener f2574_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ Context f2575_c;

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_a$_a, reason: collision with other inner class name */
        public class C25873_a implements _em<AdSlot, _nh> {
            public C25873_a() {
            }

            @Override // p007cj.mobile._em
            /* JADX INFO: renamed from: _a */
            public final void mo616_a(Object obj, _ch _chVar, Error error) {
                AdSlot adSlot = (AdSlot) obj;
                _nh _nhVar = (_nh) error;
                _a _aVar = _a.this;
                C1949_c c1949_c = C1949_c.this;
                Context context = _aVar.f2575_c;
                _kt _ktVar = C1949_c.f2568_d;
                c1949_c.getClass();
                try {
                    ArrayList<_ci> arrayList = _chVar.f504_c;
                    int i = 6;
                    if (1 == arrayList.size()) {
                        adSlot.mo1114_b();
                        adSlot.mo1119_c((_ci) arrayList.get(0));
                        adSlot.setCodeID(adSlot.mo1127_i().m515_e());
                        adSlot.mo1106_a(6);
                        if (adSlot.getTimeoutMs() < 500) {
                            adSlot.setTimeoutMs(3500);
                        }
                        c1949_c.m1195_a(adSlot.mo1127_i()).loadSplashAd(context, adSlot.mo1113_b(adSlot.mo1127_i()), new C1956_j(_nhVar, _nhVar, adSlot));
                        return;
                    }
                    String str = ", weight == 0";
                    String str2 = "abandon splash request, consumer == ";
                    if (!_chVar.f505_d) {
                        _jq _jqVar = new _jq(_chVar.f506_e, _chVar.f503_b);
                        for (_ci _ciVar : arrayList) {
                            AdSlot adSlotM821_a = _jq.m821_a(context, adSlot, _ciVar);
                            adSlotM821_a.mo1106_a(6);
                            if (_jq.m823_a(adSlotM821_a, _chVar, _ciVar)) {
                                _jqVar.m824_a(new _n6(_jqVar, _ciVar, c1949_c.m1195_a(_ciVar), context, adSlotM821_a, adSlotM821_a.mo1136_s(), adSlotM821_a.mo1104_a(), _nhVar.f2108_a));
                                str2 = str2;
                                str = str;
                            } else {
                                Logger.m1202d(str2 + _ciVar.f529_c + str);
                            }
                        }
                        _jqVar.m827_b();
                        return;
                    }
                    adSlot.mo1133_o();
                    _jg _jgVar = new _jg(_chVar, _nhVar);
                    AtomicInteger atomicInteger = new AtomicInteger();
                    ArrayList arrayList2 = new ArrayList();
                    for (_ci _ciVar2 : arrayList) {
                        AdSlot adSlotM814_a = _jg.m814_a(context, adSlot, _ciVar2);
                        adSlotM814_a.mo1106_a(i);
                        if (_jg.m816_a(adSlotM814_a, _chVar, _ciVar2)) {
                            adSlotM814_a.mo1129_k();
                            _bl _blVar = new _bl(_jgVar.f1520_b, adSlotM814_a.mo1127_i(), adSlot.mo1104_a(), adSlotM814_a.mo1104_a(), atomicInteger, _nhVar.f2108_a);
                            _jgVar.f1519_a.add(_blVar);
                            _blVar.m463_h();
                            _ciVar2.getClass();
                            ArrayList arrayList3 = arrayList2;
                            arrayList3.add(new RunnableC1957_k(c1949_c, _ciVar2, context, adSlotM814_a, _blVar));
                            arrayList2 = arrayList3;
                            i = 6;
                        } else {
                            Logger.m1202d("abandon splash request, consumer == " + _ciVar2.f529_c + ", weight == 0");
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    _jgVar.m817_a();
                    _jgVar.m819_b();
                } catch (Exception e) {
                    StringBuilder sbM779_a = _ib.m779_a("loadSplashAd 失败，");
                    sbM779_a.append(e.getMessage());
                    Logger.m1205e(sbM779_a.toString());
                    StringBuilder sbM779_a2 = _ib.m779_a("loadSplashAd 失败，");
                    sbM779_a2.append(e.getMessage());
                    _nhVar.onError(new AdErrorImpl(10011, sbM779_a2.toString(), (Object) null));
                }
            }
        }

        public _a(AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener, Context context) {
            this.f2573_a = adSlot;
            this.f2574_b = splashAdListener;
            this.f2575_c = context;
        }

        @Override // p007cj.mobile._ca.InterfaceC1481_c
        /* JADX INFO: renamed from: _a */
        public final void mo501_a() {
            _pa _paVar = _pa.f2348_e;
            if (!_paVar.m1097_a(this.f2573_a)) {
                C1697_x c1697_xMo383_a = _paVar.m1098_b(this.f2573_a).mo383_a(new _pc()).mo383_a(new _pb());
                c1697_xMo383_a.f2424_p = System.currentTimeMillis();
                c1697_xMo383_a.f2425_q = C1949_c.f2569_e.nextInt(100);
                this.f2573_a.mo1109_a(_ca.m497_c());
                this.f2573_a.mo1107_a(c1697_xMo383_a.f2424_p);
                this.f2573_a.mo1115_b(c1697_xMo383_a.f2425_q);
                if (_a9.m387_a()) {
                    this.f2573_a.mo1116_b(System.currentTimeMillis());
                    this.f2573_a.mo1112_a(ArbitraryManger.getId(this.f2574_b));
                }
            }
            _ng.m1003_a(C1949_c.this.f2572_c, this.f2573_a, this.f2574_b, new C25873_a());
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_b */
    public class _b implements _ca.InterfaceC1481_c {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdSlot f2578_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ PtgAdNative.NativeExpressAdListener f2579_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ Context f2580_c;

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_b$_a */
        public class _a implements _em<AdSlot, _gf> {
            public _a() {
            }

            @Override // p007cj.mobile._em
            /* JADX INFO: renamed from: _a */
            public final void mo616_a(Object obj, _ch _chVar, Error error) {
                AdSlot adSlot = (AdSlot) obj;
                _gf _gfVar = (_gf) error;
                _b _bVar = _b.this;
                C1949_c c1949_c = C1949_c.this;
                Context context = _bVar.f2580_c;
                _kt _ktVar = C1949_c.f2568_d;
                c1949_c.getClass();
                try {
                    ArrayList<_ci> arrayList = _chVar.f504_c;
                    int i = 5;
                    if (1 == arrayList.size()) {
                        adSlot.mo1114_b();
                        adSlot.mo1119_c((_ci) arrayList.get(0));
                        adSlot.setCodeID(adSlot.mo1127_i().m515_e());
                        adSlot.mo1106_a(5);
                        if (adSlot.getTimeoutMs() < 500) {
                            adSlot.setTimeoutMs(3500);
                        }
                        _ci _ciVarMo1127_i = adSlot.mo1127_i();
                        c1949_c.m1195_a(_ciVarMo1127_i).loadBannerExpressAd(context, adSlot.mo1113_b(_ciVarMo1127_i), new C1950_d(_gfVar, adSlot));
                        return;
                    }
                    String str = ", weight == 0";
                    if (!_chVar.f505_d) {
                        _jq _jqVar = new _jq(_chVar.f506_e, _chVar.f503_b);
                        for (_ci _ciVar : arrayList) {
                            AdSlot adSlotM821_a = _jq.m821_a(context, adSlot, _ciVar);
                            adSlotM821_a.mo1106_a(5);
                            if (_jq.m823_a(adSlotM821_a, _chVar, _ciVar)) {
                                _jqVar.m824_a(new _n1(_jqVar, _ciVar, c1949_c.m1195_a(_ciVar), context, adSlotM821_a, _gfVar.f1148_a));
                                str = str;
                            } else {
                                Logger.m1202d("abandon nativeExpressAd request, consumer == " + _ciVar.f529_c + str);
                            }
                        }
                        _jqVar.m827_b();
                        return;
                    }
                    adSlot.mo1133_o();
                    _jg _jgVar = new _jg(_chVar, _gfVar);
                    AtomicInteger atomicInteger = new AtomicInteger();
                    ArrayList arrayList2 = new ArrayList();
                    for (_ci _ciVar2 : arrayList) {
                        AdSlot adSlotM814_a = _jg.m814_a(context, adSlot, _ciVar2);
                        adSlotM814_a.mo1106_a(i);
                        if (_jg.m816_a(adSlotM814_a, _chVar, _ciVar2)) {
                            adSlotM814_a.mo1129_k();
                            _bj _bjVar = new _bj(_jgVar.f1520_b, adSlotM814_a.mo1127_i(), atomicInteger, _gfVar.f1148_a);
                            _jgVar.f1519_a.add(_bjVar);
                            _bjVar.m463_h();
                            ArrayList arrayList3 = arrayList2;
                            arrayList3.add(new RunnableC1951_e(c1949_c, _ciVar2, context, adSlotM814_a, _bjVar));
                            arrayList2 = arrayList3;
                            i = 5;
                        } else {
                            Logger.m1202d("abandon banner request, consumer == " + _ciVar2.f529_c + ", weight == 0");
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    _jgVar.m817_a();
                    _jgVar.m819_b();
                } catch (Exception e) {
                    StringBuilder sbM779_a = _ib.m779_a("loadBannerExpressAd 失败，");
                    sbM779_a.append(e.getMessage());
                    Logger.m1205e(sbM779_a.toString());
                    StringBuilder sbM779_a2 = _ib.m779_a("loadBannerExpressAd 失败，");
                    sbM779_a2.append(e.getMessage());
                    _gfVar.onError(new AdErrorImpl(10011, sbM779_a2.toString(), (Object) null));
                }
            }
        }

        public _b(AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, Context context) {
            this.f2578_a = adSlot;
            this.f2579_b = nativeExpressAdListener;
            this.f2580_c = context;
        }

        @Override // p007cj.mobile._ca.InterfaceC1481_c
        /* JADX INFO: renamed from: _a */
        public final void mo501_a() {
            _pa _paVar = _pa.f2348_e;
            if (!_paVar.m1097_a(this.f2578_a)) {
                C1697_x c1697_xMo383_a = _paVar.m1098_b(this.f2578_a).mo383_a(new _pc()).mo383_a(new _pb());
                c1697_xMo383_a.f2424_p = System.currentTimeMillis();
                c1697_xMo383_a.f2425_q = C1949_c.f2569_e.nextInt(100);
                this.f2578_a.mo1109_a(_ca.m497_c());
                this.f2578_a.mo1107_a(c1697_xMo383_a.f2424_p);
                this.f2578_a.mo1115_b(c1697_xMo383_a.f2425_q);
                if (_a9.m387_a()) {
                    this.f2578_a.mo1116_b(System.currentTimeMillis());
                    this.f2578_a.mo1112_a(ArbitraryManger.getId(this.f2579_b));
                }
            }
            _cf _cfVar = C1949_c.this.f2572_c;
            AdSlot adSlot = this.f2578_a;
            PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f2579_b;
            _a _aVar = new _a();
            _gf _gfVar = new _gf(new _ae(_cfVar, adSlot, nativeExpressAdListener, _aVar));
            _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _gfVar);
            if (_chVarM401_a == null) {
                return;
            }
            StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
            sbM779_a.append(adSlot.mo1122_e());
            Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
            _aVar.mo616_a(adSlot, _chVarM401_a, _gfVar);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_c */
    public class _c implements _ca.InterfaceC1481_c {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdSlot f2583_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ PtgAdNative.InteractionExpressAdListener f2584_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ Context f2585_c;

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_c$_a */
        public class _a implements _em<AdSlot, _f4> {
            public _a() {
            }

            @Override // p007cj.mobile._em
            /* JADX INFO: renamed from: _a */
            public final void mo616_a(Object obj, _ch _chVar, Error error) {
                Error error2;
                _f4 _f4Var;
                AdSlot adSlot = (AdSlot) obj;
                _f4 _f4Var2 = (_f4) error;
                _c _cVar = _c.this;
                C1949_c c1949_c = C1949_c.this;
                Context context = _cVar.f2585_c;
                _kt _ktVar = C1949_c.f2568_d;
                c1949_c.getClass();
                try {
                    ArrayList<_ci> arrayList = _chVar.f504_c;
                    int i = 7;
                    if (1 == arrayList.size()) {
                        adSlot.mo1114_b();
                        adSlot.mo1119_c((_ci) arrayList.get(0));
                        adSlot.setCodeID(adSlot.mo1127_i().m515_e());
                        adSlot.mo1106_a(7);
                        if (adSlot.getTimeoutMs() < 500) {
                            adSlot.setTimeoutMs(3500);
                        }
                        _ci _ciVarMo1127_i = adSlot.mo1127_i();
                        c1949_c.m1195_a(_ciVarMo1127_i).loadInteractionExpressAd(context, adSlot.mo1113_b(_ciVarMo1127_i), new C1952_f(_f4Var2, adSlot));
                        return;
                    }
                    String str = ", weight == 0";
                    String str2 = "abandon interaction ad request, consumer == ";
                    try {
                        if (!_chVar.f505_d) {
                            _f4 _f4Var3 = _f4Var2;
                            _jq _jqVar = new _jq(_chVar.f506_e, _chVar.f503_b);
                            for (_ci _ciVar : arrayList) {
                                AdSlot adSlotM821_a = _jq.m821_a(context, adSlot, _ciVar);
                                adSlotM821_a.mo1106_a(7);
                                if (_jq.m823_a(adSlotM821_a, _chVar, _ciVar)) {
                                    _f4Var = _f4Var3;
                                    try {
                                        _jqVar.m824_a(new _n3(_jqVar, _ciVar, c1949_c.m1195_a(_ciVar), context, adSlotM821_a, _f4Var.f932_a));
                                        _f4Var3 = _f4Var;
                                        str2 = str2;
                                        str = str;
                                    } catch (Exception e) {
                                        e = e;
                                        error2 = _f4Var;
                                        StringBuilder sbM779_a = _ib.m779_a("loadInteractionExpressAd 失败，");
                                        sbM779_a.append(e.getMessage());
                                        Logger.m1205e(sbM779_a.toString());
                                        StringBuilder sbM779_a2 = _ib.m779_a("loadInteractionExpressAd 失败，");
                                        sbM779_a2.append(e.getMessage());
                                        error2.onError(new AdErrorImpl(10011, sbM779_a2.toString(), (Object) null));
                                    }
                                } else {
                                    Logger.m1202d(str2 + _ciVar.f529_c + str);
                                }
                            }
                            _f4Var = _f4Var3;
                            _jqVar.m827_b();
                            return;
                        }
                        try {
                            adSlot.mo1133_o();
                            _jg _jgVar = new _jg(_chVar, _f4Var2);
                            AtomicInteger atomicInteger = new AtomicInteger();
                            ArrayList arrayList2 = new ArrayList();
                            for (_ci _ciVar2 : arrayList) {
                                AdSlot adSlotM814_a = _jg.m814_a(context, adSlot, _ciVar2);
                                adSlotM814_a.mo1106_a(i);
                                if (_jg.m816_a(adSlotM814_a, _chVar, _ciVar2)) {
                                    adSlotM814_a.mo1129_k();
                                    _bi _biVar = new _bi(_jgVar.f1520_b, adSlotM814_a.mo1127_i(), atomicInteger, _f4Var2.f932_a);
                                    _jgVar.f1519_a.add(_biVar);
                                    _biVar.m463_h();
                                    _f4 _f4Var4 = _f4Var2;
                                    ArrayList arrayList3 = arrayList2;
                                    AtomicInteger atomicInteger2 = atomicInteger;
                                    arrayList3.add(new RunnableC1953_g(c1949_c, _ciVar2, context, adSlotM814_a, _biVar));
                                    arrayList2 = arrayList3;
                                    atomicInteger = atomicInteger2;
                                    i = 7;
                                    _f4Var2 = _f4Var4;
                                } else {
                                    Logger.m1202d("abandon interaction ad request, consumer == " + _ciVar2.f529_c + ", weight == 0");
                                }
                            }
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            _jgVar.m817_a();
                            _jgVar.m819_b();
                        } catch (Exception e2) {
                            e = e2;
                            error = _f4Var2;
                            error2 = error;
                            StringBuilder sbM779_a3 = _ib.m779_a("loadInteractionExpressAd 失败，");
                            sbM779_a3.append(e.getMessage());
                            Logger.m1205e(sbM779_a3.toString());
                            StringBuilder sbM779_a22 = _ib.m779_a("loadInteractionExpressAd 失败，");
                            sbM779_a22.append(e.getMessage());
                            error2.onError(new AdErrorImpl(10011, sbM779_a22.toString(), (Object) null));
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    error2 = _f4Var2;
                }
            }
        }

        public _c(AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener, Context context) {
            this.f2583_a = adSlot;
            this.f2584_b = interactionExpressAdListener;
            this.f2585_c = context;
        }

        @Override // p007cj.mobile._ca.InterfaceC1481_c
        /* JADX INFO: renamed from: _a */
        public final void mo501_a() {
            _pa _paVar = _pa.f2348_e;
            if (!_paVar.m1097_a(this.f2583_a)) {
                C1697_x c1697_xMo383_a = _paVar.m1098_b(this.f2583_a).mo383_a(new _pc()).mo383_a(new _pb());
                c1697_xMo383_a.f2424_p = System.currentTimeMillis();
                c1697_xMo383_a.f2425_q = C1949_c.f2569_e.nextInt(100);
                this.f2583_a.mo1109_a(_ca.m497_c());
                this.f2583_a.mo1107_a(c1697_xMo383_a.f2424_p);
                this.f2583_a.mo1115_b(c1697_xMo383_a.f2425_q);
                if (_a9.m387_a()) {
                    this.f2583_a.mo1116_b(System.currentTimeMillis());
                    this.f2583_a.mo1112_a(ArbitraryManger.getId(this.f2584_b));
                }
            }
            _cf _cfVar = C1949_c.this.f2572_c;
            AdSlot adSlot = this.f2583_a;
            PtgAdNative.InteractionExpressAdListener interactionExpressAdListener = this.f2584_b;
            _a _aVar = new _a();
            _f4 _f4Var = new _f4(new _f3(_cfVar, adSlot, interactionExpressAdListener, _aVar));
            _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _f4Var);
            if (_chVarM401_a == null) {
                return;
            }
            StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
            sbM779_a.append(adSlot.mo1122_e());
            Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
            _aVar.mo616_a(adSlot, _chVarM401_a, _f4Var);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_d */
    public class _d implements _ca.InterfaceC1481_c {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdSlot f2588_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ PtgAdNative.NativeExpressAdListener f2589_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ Context f2590_c;

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_d$_a */
        public class _a implements _em<AdSlot, _d8> {
            public _a() {
            }

            @Override // p007cj.mobile._em
            /* JADX INFO: renamed from: _a */
            public final void mo616_a(Object obj, _ch _chVar, Error error) {
                AdSlot adSlot = (AdSlot) obj;
                _d8 _d8Var = (_d8) error;
                _d _dVar = _d.this;
                C1949_c c1949_c = C1949_c.this;
                Context context = _dVar.f2590_c;
                _kt _ktVar = C1949_c.f2568_d;
                c1949_c.getClass();
                try {
                    ArrayList<_ci> arrayList = _chVar.f504_c;
                    int i = 101;
                    if (1 == arrayList.size()) {
                        adSlot.mo1114_b();
                        adSlot.mo1119_c((_ci) arrayList.get(0));
                        adSlot.setCodeID(adSlot.mo1127_i().m515_e());
                        adSlot.mo1106_a(101);
                        if (adSlot.getTimeoutMs() < 500) {
                            adSlot.setTimeoutMs(3500);
                        }
                        _ci _ciVarMo1127_i = adSlot.mo1127_i();
                        c1949_c.m1195_a(_ciVarMo1127_i).loadDrawExpressAd(context, adSlot.mo1113_b(_ciVarMo1127_i), new C1954_h(_d8Var, adSlot));
                        return;
                    }
                    String str = ", weight == 0";
                    if (!_chVar.f505_d) {
                        _jq _jqVar = new _jq(_chVar.f506_e, _chVar.f503_b);
                        for (_ci _ciVar : arrayList) {
                            AdSlot adSlotM821_a = _jq.m821_a(context, adSlot, _ciVar);
                            adSlotM821_a.mo1106_a(101);
                            if (_jq.m823_a(adSlotM821_a, _chVar, _ciVar)) {
                                _jqVar.m824_a(new _n2(_jqVar, _ciVar, c1949_c.m1195_a(_ciVar), context, adSlotM821_a, _d8Var.f702_a));
                                str = str;
                            } else {
                                Logger.m1202d("abandon drawFeed ad request, consumer == " + _ciVar.f529_c + str);
                            }
                        }
                        _jqVar.m827_b();
                        return;
                    }
                    adSlot.mo1133_o();
                    _jg _jgVar = new _jg(_chVar, _d8Var);
                    AtomicInteger atomicInteger = new AtomicInteger();
                    ArrayList arrayList2 = new ArrayList();
                    for (_ci _ciVar2 : arrayList) {
                        AdSlot adSlotM814_a = _jg.m814_a(context, adSlot, _ciVar2);
                        adSlotM814_a.mo1106_a(i);
                        if (_jg.m816_a(adSlotM814_a, _chVar, _ciVar2)) {
                            adSlotM814_a.mo1129_k();
                            _bh _bhVar = new _bh(_jgVar.f1520_b, adSlotM814_a.mo1127_i(), atomicInteger, _d8Var.f702_a);
                            _jgVar.f1519_a.add(_bhVar);
                            _bhVar.m463_h();
                            ArrayList arrayList3 = arrayList2;
                            arrayList3.add(new RunnableC1955_i(c1949_c, _ciVar2, context, adSlotM814_a, _bhVar));
                            arrayList2 = arrayList3;
                            i = 101;
                        } else {
                            Logger.m1202d("abandon interaction ad request, consumer == " + _ciVar2.f529_c + ", weight == 0");
                        }
                    }
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    _jgVar.m817_a();
                    _jgVar.m819_b();
                } catch (Exception e) {
                    StringBuilder sbM779_a = _ib.m779_a("loadDrawFeedAd fail，");
                    sbM779_a.append(e.getMessage());
                    Logger.m1205e(sbM779_a.toString());
                    StringBuilder sbM779_a2 = _ib.m779_a("loadDrawFeedAd fail，");
                    sbM779_a2.append(e.getMessage());
                    _d8Var.onError(new AdErrorImpl(10019, sbM779_a2.toString(), (Object) null));
                }
            }
        }

        public _d(AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, Context context) {
            this.f2588_a = adSlot;
            this.f2589_b = nativeExpressAdListener;
            this.f2590_c = context;
        }

        @Override // p007cj.mobile._ca.InterfaceC1481_c
        /* JADX INFO: renamed from: _a */
        public final void mo501_a() {
            _pa _paVar = _pa.f2348_e;
            if (!_paVar.m1097_a(this.f2588_a)) {
                C1697_x c1697_xMo383_a = _paVar.m1098_b(this.f2588_a).mo383_a(new _pc()).mo383_a(new _pb());
                c1697_xMo383_a.f2424_p = System.currentTimeMillis();
                c1697_xMo383_a.f2425_q = C1949_c.f2569_e.nextInt(100);
                this.f2588_a.mo1109_a(_ca.m497_c());
                this.f2588_a.mo1107_a(c1697_xMo383_a.f2424_p);
                this.f2588_a.mo1115_b(c1697_xMo383_a.f2425_q);
            }
            _cf _cfVar = C1949_c.this.f2572_c;
            AdSlot adSlot = this.f2588_a;
            PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f2589_b;
            _a _aVar = new _a();
            _d8 _d8Var = new _d8(new _d7(_cfVar, adSlot, nativeExpressAdListener, _aVar));
            _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _d8Var);
            if (_chVarM401_a == null) {
                return;
            }
            StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
            sbM779_a.append(adSlot.mo1122_e());
            Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
            _aVar.mo616_a(adSlot, _chVarM401_a, _d8Var);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_e */
    public class _e implements _ca.InterfaceC1481_c {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdSlot f2593_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ PtgAdNative.NativeExpressAdListener f2594_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ Context f2595_c;

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_e$_a */
        public class _a implements _em<AdSlot, _gf> {
            public _a() {
            }

            @Override // p007cj.mobile._em
            /* JADX INFO: renamed from: _a */
            public final void mo616_a(Object obj, _ch _chVar, Error error) {
                Error error2;
                _gf _gfVar;
                AdSlot adSlot = (AdSlot) obj;
                _gf _gfVar2 = (_gf) error;
                _e _eVar = _e.this;
                C1949_c c1949_c = C1949_c.this;
                Context context = _eVar.f2595_c;
                _kt _ktVar = C1949_c.f2568_d;
                c1949_c.getClass();
                try {
                    ArrayList<_ci> arrayList = _chVar.f504_c;
                    int i = 8;
                    if (1 == arrayList.size()) {
                        adSlot.mo1114_b();
                        adSlot.mo1119_c((_ci) arrayList.get(0));
                        adSlot.setCodeID(adSlot.mo1127_i().m515_e());
                        adSlot.mo1106_a(8);
                        if (adSlot.getTimeoutMs() < 500) {
                            adSlot.setTimeoutMs(3500);
                        }
                        _ci _ciVarMo1127_i = adSlot.mo1127_i();
                        c1949_c.m1195_a(_ciVarMo1127_i).loadNativeExpressAd(context, adSlot.mo1113_b(_ciVarMo1127_i), new C1958_l(_gfVar2, adSlot));
                        return;
                    }
                    String str = ", weight == 0";
                    String str2 = "abandon nativeExpressAd request, consumer == ";
                    try {
                        if (!_chVar.f505_d) {
                            _gf _gfVar3 = _gfVar2;
                            _jq _jqVar = new _jq(_chVar.f506_e, _chVar.f503_b);
                            for (_ci _ciVar : arrayList) {
                                AdSlot adSlotM821_a = _jq.m821_a(context, adSlot, _ciVar);
                                adSlotM821_a.mo1106_a(8);
                                if (_jq.m823_a(adSlotM821_a, _chVar, _ciVar)) {
                                    _gfVar = _gfVar3;
                                    try {
                                        _jqVar.m824_a(new _n4(_jqVar, _ciVar, c1949_c.m1195_a(_ciVar), context, adSlotM821_a, _gfVar.f1148_a));
                                        _gfVar3 = _gfVar;
                                        str2 = str2;
                                        str = str;
                                    } catch (Exception e) {
                                        e = e;
                                        error2 = _gfVar;
                                        StringBuilder sbM779_a = _ib.m779_a("loadNativeExpressAd 失败，");
                                        sbM779_a.append(e.getMessage());
                                        Logger.m1205e(sbM779_a.toString());
                                        StringBuilder sbM779_a2 = _ib.m779_a("loadNativeExpressAd 失败，");
                                        sbM779_a2.append(e.getMessage());
                                        error2.onError(new AdErrorImpl(10011, sbM779_a2.toString(), (Object) null));
                                    }
                                } else {
                                    Logger.m1202d(str2 + _ciVar.f529_c + str);
                                }
                            }
                            _gfVar = _gfVar3;
                            _jqVar.m827_b();
                            return;
                        }
                        try {
                            adSlot.mo1133_o();
                            _jg _jgVar = new _jg(_chVar, _gfVar2);
                            AtomicInteger atomicInteger = new AtomicInteger();
                            ArrayList arrayList2 = new ArrayList();
                            for (_ci _ciVar2 : arrayList) {
                                AdSlot adSlotM814_a = _jg.m814_a(context, adSlot, _ciVar2);
                                adSlotM814_a.mo1106_a(i);
                                if (_jg.m816_a(adSlotM814_a, _chVar, _ciVar2)) {
                                    adSlotM814_a.mo1129_k();
                                    _bj _bjVar = new _bj(_jgVar.f1520_b, adSlotM814_a.mo1127_i(), atomicInteger, _gfVar2.f1148_a);
                                    _jgVar.f1519_a.add(_bjVar);
                                    _bjVar.m463_h();
                                    _gf _gfVar4 = _gfVar2;
                                    ArrayList arrayList3 = arrayList2;
                                    AtomicInteger atomicInteger2 = atomicInteger;
                                    arrayList3.add(new RunnableC1959_m(c1949_c, _ciVar2, context, adSlotM814_a, _bjVar));
                                    arrayList2 = arrayList3;
                                    atomicInteger = atomicInteger2;
                                    i = 8;
                                    _gfVar2 = _gfVar4;
                                } else {
                                    Logger.m1202d("abandon nativeExpressAd request, consumer == " + _ciVar2.f529_c + ", weight == 0");
                                }
                            }
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            _jgVar.m817_a();
                            _jgVar.m819_b();
                        } catch (Exception e2) {
                            e = e2;
                            error = _gfVar2;
                            error2 = error;
                            StringBuilder sbM779_a3 = _ib.m779_a("loadNativeExpressAd 失败，");
                            sbM779_a3.append(e.getMessage());
                            Logger.m1205e(sbM779_a3.toString());
                            StringBuilder sbM779_a22 = _ib.m779_a("loadNativeExpressAd 失败，");
                            sbM779_a22.append(e.getMessage());
                            error2.onError(new AdErrorImpl(10011, sbM779_a22.toString(), (Object) null));
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    error2 = _gfVar2;
                }
            }
        }

        public _e(AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener, Context context) {
            this.f2593_a = adSlot;
            this.f2594_b = nativeExpressAdListener;
            this.f2595_c = context;
        }

        @Override // p007cj.mobile._ca.InterfaceC1481_c
        /* JADX INFO: renamed from: _a */
        public final void mo501_a() {
            _pa _paVar = _pa.f2348_e;
            if (!_paVar.m1097_a(this.f2593_a)) {
                C1697_x c1697_xMo383_a = _paVar.m1098_b(this.f2593_a).mo383_a(new _pc()).mo383_a(new _pb());
                c1697_xMo383_a.f2424_p = System.currentTimeMillis();
                c1697_xMo383_a.f2425_q = C1949_c.f2569_e.nextInt(100);
                this.f2593_a.mo1109_a(_ca.m497_c());
                this.f2593_a.mo1107_a(c1697_xMo383_a.f2424_p);
                this.f2593_a.mo1115_b(c1697_xMo383_a.f2425_q);
                if (_a9.m387_a()) {
                    this.f2593_a.mo1116_b(System.currentTimeMillis());
                    this.f2593_a.mo1112_a(ArbitraryManger.getId(this.f2594_b));
                }
            }
            _cf _cfVar = C1949_c.this.f2572_c;
            AdSlot adSlot = this.f2593_a;
            PtgAdNative.NativeExpressAdListener nativeExpressAdListener = this.f2594_b;
            _a _aVar = new _a();
            _gf _gfVar = new _gf(new _ge(_cfVar, adSlot, nativeExpressAdListener, _aVar));
            _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _gfVar);
            if (_chVarM401_a == null) {
                return;
            }
            StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
            sbM779_a.append(adSlot.mo1122_e());
            Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
            _aVar.mo616_a(adSlot, _chVarM401_a, _gfVar);
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_f */
    public class _f implements _ca.InterfaceC1481_c {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdSlot f2598_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ PtgAdNative.RewardVideoAdListener f2599_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ Context f2600_c;

        /* JADX INFO: renamed from: cj.mobile.adsdk.lib.provider._c$_f$_a */
        public class _a implements _em<AdSlot, _m4> {
            public _a() {
            }

            @Override // p007cj.mobile._em
            /* JADX INFO: renamed from: _a */
            public final void mo616_a(Object obj, _ch _chVar, Error error) {
                Error error2;
                _m4 _m4Var;
                AdSlot adSlot = (AdSlot) obj;
                _m4 _m4Var2 = (_m4) error;
                _f _fVar = _f.this;
                C1949_c c1949_c = C1949_c.this;
                Context context = _fVar.f2600_c;
                _kt _ktVar = C1949_c.f2568_d;
                c1949_c.getClass();
                try {
                    ArrayList<_ci> arrayList = _chVar.f504_c;
                    int i = 100;
                    if (1 == arrayList.size()) {
                        adSlot.mo1114_b();
                        adSlot.mo1119_c((_ci) arrayList.get(0));
                        adSlot.setCodeID(adSlot.mo1127_i().m515_e());
                        adSlot.mo1106_a(100);
                        if (adSlot.getTimeoutMs() < 500) {
                            adSlot.setTimeoutMs(3500);
                        }
                        _ci _ciVarMo1127_i = adSlot.mo1127_i();
                        c1949_c.m1195_a(_ciVarMo1127_i).loadRewardVideoAd(context, adSlot.mo1113_b(_ciVarMo1127_i), new C1960_n(_m4Var2, adSlot));
                        return;
                    }
                    String str = ", weight == 0";
                    String str2 = "abandon rewardVideoAd request, consumer == ";
                    try {
                        if (!_chVar.f505_d) {
                            _m4 _m4Var3 = _m4Var2;
                            _jq _jqVar = new _jq(_chVar.f506_e, _chVar.f503_b);
                            for (_ci _ciVar : arrayList) {
                                AdSlot adSlotM821_a = _jq.m821_a(context, adSlot, _ciVar);
                                adSlotM821_a.mo1106_a(100);
                                if (_jq.m823_a(adSlotM821_a, _chVar, _ciVar)) {
                                    _m4Var = _m4Var3;
                                    try {
                                        _jqVar.m824_a(new _n5(_jqVar, _ciVar, c1949_c.m1195_a(_ciVar), context, adSlotM821_a, _m4Var.f1863_a));
                                        _m4Var3 = _m4Var;
                                        str2 = str2;
                                        str = str;
                                    } catch (Exception e) {
                                        e = e;
                                        error2 = _m4Var;
                                        StringBuilder sbM779_a = _ib.m779_a("loadRewardVideoAd 失败，");
                                        sbM779_a.append(e.getMessage());
                                        Logger.m1205e(sbM779_a.toString());
                                        StringBuilder sbM779_a2 = _ib.m779_a("loadRewardVideoAd 失败，");
                                        sbM779_a2.append(e.getMessage());
                                        error2.onError(new AdErrorImpl(10011, sbM779_a2.toString(), (Object) null));
                                    }
                                } else {
                                    Logger.m1202d(str2 + _ciVar.f529_c + str);
                                }
                            }
                            _m4Var = _m4Var3;
                            _jqVar.m827_b();
                            return;
                        }
                        try {
                            adSlot.mo1133_o();
                            _jg _jgVar = new _jg(_chVar, _m4Var2);
                            AtomicInteger atomicInteger = new AtomicInteger();
                            ArrayList arrayList2 = new ArrayList();
                            for (_ci _ciVar2 : arrayList) {
                                AdSlot adSlotM814_a = _jg.m814_a(context, adSlot, _ciVar2);
                                adSlotM814_a.mo1106_a(i);
                                if (_jg.m816_a(adSlotM814_a, _chVar, _ciVar2)) {
                                    adSlotM814_a.mo1129_k();
                                    _bk _bkVar = new _bk(_jgVar.f1520_b, adSlotM814_a.mo1127_i(), atomicInteger, _m4Var2.f1863_a);
                                    _jgVar.f1519_a.add(_bkVar);
                                    _bkVar.m463_h();
                                    _m4 _m4Var4 = _m4Var2;
                                    ArrayList arrayList3 = arrayList2;
                                    AtomicInteger atomicInteger2 = atomicInteger;
                                    arrayList3.add(new RunnableC1961_o(c1949_c, _ciVar2, context, adSlotM814_a, _bkVar));
                                    arrayList2 = arrayList3;
                                    atomicInteger = atomicInteger2;
                                    i = 100;
                                    _m4Var2 = _m4Var4;
                                } else {
                                    Logger.m1202d("abandon rewardVideoAd request, consumer == " + _ciVar2.f529_c + ", weight == 0");
                                }
                            }
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                ((Runnable) it.next()).run();
                            }
                            _jgVar.m817_a();
                            _jgVar.m819_b();
                        } catch (Exception e2) {
                            e = e2;
                            error = _m4Var2;
                            error2 = error;
                            StringBuilder sbM779_a3 = _ib.m779_a("loadRewardVideoAd 失败，");
                            sbM779_a3.append(e.getMessage());
                            Logger.m1205e(sbM779_a3.toString());
                            StringBuilder sbM779_a22 = _ib.m779_a("loadRewardVideoAd 失败，");
                            sbM779_a22.append(e.getMessage());
                            error2.onError(new AdErrorImpl(10011, sbM779_a22.toString(), (Object) null));
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    error2 = _m4Var2;
                }
            }
        }

        public _f(AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener, Context context) {
            this.f2598_a = adSlot;
            this.f2599_b = rewardVideoAdListener;
            this.f2600_c = context;
        }

        @Override // p007cj.mobile._ca.InterfaceC1481_c
        /* JADX INFO: renamed from: _a */
        public final void mo501_a() {
            _pa _paVar = _pa.f2348_e;
            if (!_paVar.m1097_a(this.f2598_a)) {
                C1697_x c1697_xMo383_a = _paVar.m1098_b(this.f2598_a).mo383_a(new _pc()).mo383_a(new _pb());
                c1697_xMo383_a.f2424_p = System.currentTimeMillis();
                c1697_xMo383_a.f2425_q = C1949_c.f2569_e.nextInt(100);
                this.f2598_a.mo1109_a(_ca.m497_c());
                this.f2598_a.mo1107_a(c1697_xMo383_a.f2424_p);
                this.f2598_a.mo1115_b(c1697_xMo383_a.f2425_q);
                if (_a9.m387_a()) {
                    this.f2598_a.mo1116_b(System.currentTimeMillis());
                    this.f2598_a.mo1112_a(ArbitraryManger.getId(this.f2599_b));
                }
            }
            _cf _cfVar = C1949_c.this.f2572_c;
            AdSlot adSlot = this.f2598_a;
            PtgAdNative.RewardVideoAdListener rewardVideoAdListener = this.f2599_b;
            _a _aVar = new _a();
            _m4 _m4Var = new _m4(new _m3(_cfVar, adSlot, rewardVideoAdListener, _aVar));
            _ch _chVarM401_a = _ak.m401_a(_cfVar, adSlot, _m4Var);
            if (_chVarM401_a == null) {
                return;
            }
            StringBuilder sbM779_a = _ib.m779_a("start req ... layer: ");
            sbM779_a.append(adSlot.mo1122_e());
            Logger.m1203d("LAYER_REQUEST", sbM779_a.toString());
            _aVar.mo616_a(adSlot, _chVarM401_a, _m4Var);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final PtgAdNative m1195_a(_ci _ciVar) {
        PtgAdNative ptgAdNative;
        return (_ciVar == null || (ptgAdNative = (PtgAdNative) this.f2570_a.get(_ciVar.f529_c)) == null) ? f2568_d : ptgAdNative;
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getBiddingToken(AdSlot adSlot, int i) {
        C1697_x c1697_xMo383_a = _pa.f2348_e.m1098_b(adSlot).mo383_a(new _pc()).mo383_a(new _pb());
        c1697_xMo383_a.f2424_p = System.currentTimeMillis();
        int i2 = 100;
        c1697_xMo383_a.f2425_q = f2569_e.nextInt(100);
        adSlot.mo1109_a(_ca.m497_c());
        adSlot.mo1107_a(c1697_xMo383_a.f2424_p);
        adSlot.mo1115_b(c1697_xMo383_a.f2425_q);
        if (i == 1) {
            i2 = 6;
        } else if (i == 2) {
            i2 = 8;
        } else if (i == 3) {
            i2 = 5;
        } else if (i == 4) {
            i2 = 7;
        } else if (i != 5) {
            i2 = -1;
        }
        adSlot.mo1106_a(i2);
        try {
            LinkedHashMap linkedHashMapM423_a = _av.m423_a(adSlot);
            if (!linkedHashMapM423_a.isEmpty()) {
                return C1973_a.m1213_a(new JSONObject((Map<?, ?>) linkedHashMapM423_a).toString(), _oa.m1014_a());
            }
        } catch (Exception e) {
            StringBuilder sbM779_a = _ib.m779_a("buildBiddingToken error: ");
            sbM779_a.append(e.getMessage());
            Logger.m1205e(sbM779_a.toString());
        }
        return "";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final String getName() {
        return "dispatcher";
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void init(Context context) {
        Iterator it = this.f2570_a.entrySet().iterator();
        while (it.hasNext()) {
            ((PtgAdNative) ((Map.Entry) it.next()).getValue()).init(context);
        }
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadBannerExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (m1194_a(nativeExpressAdListener)) {
            return;
        }
        _a9.m385_a(context);
        _ca.m495_a(new _b(adSlot, nativeExpressAdListener, context));
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadDrawExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (m1194_a(nativeExpressAdListener)) {
            return;
        }
        _ca.m495_a(new _d(adSlot, nativeExpressAdListener, context));
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadInteractionExpressAd(Context context, AdSlot adSlot, PtgAdNative.InteractionExpressAdListener interactionExpressAdListener) {
        if (m1194_a(interactionExpressAdListener)) {
            return;
        }
        _a9.m385_a(context);
        _ca.m495_a(new _c(adSlot, interactionExpressAdListener, context));
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadNativeExpressAd(Context context, AdSlot adSlot, PtgAdNative.NativeExpressAdListener nativeExpressAdListener) {
        if (m1194_a(nativeExpressAdListener)) {
            return;
        }
        _a9.m385_a(context);
        _ca.m495_a(new _e(adSlot, nativeExpressAdListener, context));
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadRewardVideoAd(Context context, AdSlot adSlot, PtgAdNative.RewardVideoAdListener rewardVideoAdListener) {
        if (m1194_a(rewardVideoAdListener)) {
            return;
        }
        _a9.m385_a(context);
        _ca.m495_a(new _f(adSlot, rewardVideoAdListener, context));
    }

    @Override // p007cj.mobile.adsdk.lib.provider.PtgAdNative
    public final void loadSplashAd(Context context, AdSlot adSlot, PtgAdNative.SplashAdListener splashAdListener) {
        if (m1194_a(splashAdListener)) {
            return;
        }
        _a9.m385_a(context);
        _ca.m495_a(new _a(adSlot, splashAdListener, context));
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m1194_a(Error error) {
        if (!C1973_a.m1225_g()) {
            return false;
        }
        if (error == null) {
            return true;
        }
        error.onError(new AdErrorImpl(10001, "No ad", (Object) null));
        return true;
    }
}

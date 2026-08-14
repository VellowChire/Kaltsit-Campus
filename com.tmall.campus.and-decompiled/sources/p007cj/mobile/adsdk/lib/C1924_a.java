package p007cj.mobile.adsdk.lib;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.C1464_b;
import p007cj.mobile._aw;
import p007cj.mobile._ce;
import p007cj.mobile._cf;
import p007cj.mobile._cg;
import p007cj.mobile._ci;
import p007cj.mobile._ck;
import p007cj.mobile._e0;
import p007cj.mobile._e6;
import p007cj.mobile._e9;
import p007cj.mobile._fp;
import p007cj.mobile._g7;
import p007cj.mobile._ho;
import p007cj.mobile._hy;
import p007cj.mobile._i3;
import p007cj.mobile._ic;
import p007cj.mobile._kt;
import p007cj.mobile._lq;
import p007cj.mobile._lr;
import p007cj.mobile._na;
import p007cj.mobile._o2;
import p007cj.mobile._o4;
import p007cj.mobile._oe;
import p007cj.mobile._om;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.provider.C1948_b;
import p007cj.mobile.adsdk.lib.provider.C1949_c;
import p007cj.mobile.adsdk.lib.provider.PtgAdNative;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib._a */
/* JADX INFO: loaded from: classes.dex */
public final class C1924_a {

    /* JADX INFO: renamed from: _a */
    public static final _a f2451_a = new _a();

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib._a$_a */
    public class _a implements Error {
        @Override // p007cj.mobile.adsdk.lib.interf.Error
        public final void onError(AdError adError) {
            Logger.m1205e(adError.getMessage());
        }
    }

    /* JADX INFO: renamed from: _a */
    public static C1949_c m1149_a(_cf _cfVar, PtgAdNative... ptgAdNativeArr) {
        C1949_c c1949_c = new C1949_c();
        for (PtgAdNative ptgAdNative : ptgAdNativeArr) {
            if (ptgAdNative != null) {
                c1949_c.f2571_b.put(ptgAdNative.getName(), ptgAdNative);
                c1949_c.f2570_a.put(ptgAdNative.getName(), new C1948_b(new _kt(new C1948_b(new _i3(ptgAdNative.getName(), new C1948_b(ptgAdNative))))));
            }
        }
        c1949_c.f2572_c = _cfVar;
        return c1949_c;
    }

    /* JADX INFO: renamed from: _a */
    public static void m1151_a(Context context, PtgSDKConfig ptgSDKConfig, PtgAdSdk.Callback callback, PtgAdNative[] ptgAdNativeArr) {
        try {
            C1464_b c1464_b = C1464_b.f327_a;
            _om _omVarM1056_a = _om.m1056_a();
            synchronized (_omVarM1056_a.f2281_a) {
                _omVarM1056_a.f2281_a.add(c1464_b);
            }
            _cf _cfVar = new _cf();
            C1949_c c1949_cM1149_a = m1149_a(_cfVar, ptgAdNativeArr);
            C1948_b c1948_b = new C1948_b(c1949_cM1149_a);
            PtgAdSdk.globalProvider = c1948_b;
            _cfVar.f489_a = new _na(new _g7(new _fp(), new _e9()), new C1927_d(callback));
            _e0 _e0Var = new _e0(new _e6(), new _ho(Build.VERSION.RELEASE), new _hy());
            _e0Var.start();
            _cfVar.f490_b = _e0Var;
            _ic.f1384_f.f1386_b = _cfVar;
            ArrayList arrayList = _o4.f2226_a;
            C1976_d.m1230_b(new _o2(context, ptgSDKConfig));
            _cfVar.f489_a.mo599_a(new _ce(_cfVar, _cfVar, new _oe(_cfVar, new C1928_e(context, _cfVar, c1949_cM1149_a, c1948_b, ptgSDKConfig))));
            m1150_a(context, _cfVar);
            m1152_a(_cfVar);
        } catch (Exception e) {
            if (callback != null) {
                callback.fail(10006, e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1150_a(Context context, _cf _cfVar) {
        PtgSDKConfig ptgSDKConfig;
        _ck _ckVar = _cfVar.f492_d;
        if (_ckVar == null || (ptgSDKConfig = PtgAdSdk.config) == null) {
            return;
        }
        if (!TextUtils.isEmpty(_ckVar.f598_b)) {
            ptgSDKConfig.setPackageName(_ckVar.f598_b);
        }
        if (!TextUtils.isEmpty(_ckVar.f599_c)) {
            ptgSDKConfig.setVendorId(_ckVar.f599_c);
        }
        ptgSDKConfig.setAppIdMap(_ckVar.f614_r);
        ptgSDKConfig.setAppKeyMap(_ckVar.f615_s);
        if (!TextUtils.isEmpty(_ckVar.f601_e)) {
            ptgSDKConfig.setPtgApiUrl(_ckVar.f601_e);
        }
        if (!TextUtils.isEmpty(_ckVar.f619_w)) {
            ptgSDKConfig.setWechatAppId(_ckVar.f619_w);
        }
        List<String> list = _ckVar.f620_x;
        if (list != null) {
            ptgSDKConfig.setQaList(list);
        }
        ptgSDKConfig.setDetectRule(_ckVar.f604_h);
        ptgSDKConfig.setDetectRuleInterval(_ckVar.f605_i);
        ptgSDKConfig.setFdRule(_ckVar.f606_j);
        if (!TextUtils.isEmpty(_ckVar.f602_f)) {
            ptgSDKConfig.setInitTrackingUrl(_ckVar.f602_f);
        }
        if (!TextUtils.isEmpty(_ckVar.f603_g)) {
            ptgSDKConfig.setPolicyVersion(_ckVar.f603_g);
        }
        ptgSDKConfig.setBaseTrackingUrl(_ckVar.f589_L);
        ptgSDKConfig.setQaNRTime(_ckVar.f607_k);
        ptgSDKConfig.setRtbLogInterval(context, _ckVar.f613_q);
        ptgSDKConfig.setRtbLogUrl(context, _ckVar.f612_p);
        ptgSDKConfig.setPUrl(context, _ckVar.f616_t);
        ptgSDKConfig.setLessThanVc(context, _ckVar.f621_y);
        ptgSDKConfig.setImageUpgrade(_ckVar.f609_m);
        ptgSDKConfig.setBlin(_ckVar.f591_N);
        ptgSDKConfig.setLin(_ckVar.f590_M);
        ptgSDKConfig.setDelayLin(_ckVar.f595_R);
        ptgSDKConfig.setLinc(_ckVar.f592_O);
        ptgSDKConfig.setLind(_ckVar.f593_P);
        ptgSDKConfig.setSlin(_ckVar.f594_Q);
        if (_ckVar.f596_S == null) {
            _ckVar.f596_S = new ArrayList();
        }
        ptgSDKConfig.setDpWhiteList(_ckVar.f596_S);
        ptgSDKConfig.setMediaStatus(_ckVar.f600_d);
        _ic _icVar = _ic.f1384_f;
        _icVar.f1385_a = _ckVar.f617_u;
        List<String> list2 = _ckVar.f618_v;
        synchronized (_icVar.f1389_e) {
            try {
                _icVar.f1389_e.clear();
                if (list2 != null) {
                    _icVar.f1389_e.addAll(list2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m1152_a(_cf _cfVar) {
        List listEmptyList;
        _cg _cgVar = _cfVar.f491_c;
        if (_cgVar == null) {
            listEmptyList = Collections.emptyList();
        } else {
            Collection<List> collectionValues = _cgVar.f494_a.values();
            ArrayList arrayList = new ArrayList();
            if (collectionValues != null) {
                for (List list : collectionValues) {
                    if (list != null) {
                        arrayList.addAll(list);
                    }
                }
            }
            listEmptyList = arrayList;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (listEmptyList != null) {
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                for (_aw _awVar : ((_ci) it.next()).f518_L) {
                    if (_awVar != null) {
                        linkedHashMap.put(_awVar.f322_b, _awVar.f323_c);
                    }
                }
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        Collection collectionValues2 = linkedHashMap.values();
        ConcurrentHashMap concurrentHashMap = _lq.f1810_a;
        if (collectionValues2 == null || collectionValues2.isEmpty()) {
            return;
        }
        _lq.f1811_b.execute(new _lr(collectionValues2));
    }
}

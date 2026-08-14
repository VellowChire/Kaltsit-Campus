package p007cj.mobile;

import android.text.TextUtils;
import com.anythink.core.common.p119f.C4582g;
import com.google.android.material.timepicker.TimeModel;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.C1936_a;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.model.AdBidLossReason;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: loaded from: classes.dex */
public final class _lt {
    /* JADX INFO: renamed from: _a */
    public static String m900_a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str3) ? str : str.replaceAll(str2, C1973_a.m1218_b(str3));
    }

    /* JADX INFO: renamed from: _b */
    public static JSONObject m902_b() {
        JSONObject jSONObject = new JSONObject();
        if (PtgAdSdk.getConfig() == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("mediaId", PtgAdSdk.getConfig().getMediaId());
            jSONObject.put("ptgAppId", PtgAdSdk.getConfig().getVendorId());
            jSONObject.put("policyVersion", PtgAdSdk.getConfig().getPolicyVersion());
            jSONObject.put("policyUrl", PtgAdSdk.getConfig().getPolicyUrl());
            jSONObject.put("sdkVersion", PtgAdSdk.getConfig().getSdkVersionCode());
            jSONObject.put("support", PtgAdSdk.getConfig().isSupport());
            jSONObject.put("channel", PtgAdSdk.getConfig().getChannel());
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: _c */
    public static JSONObject m903_c() {
        JSONObject jSONObject = new JSONObject();
        try {
            _c7 _c7Var = _mw.f2030_a;
            jSONObject.put("width", _c7Var.f462_n);
            jSONObject.put("height", _c7Var.f463_o);
            jSONObject.put("oaid", _c7Var.f449_a);
            jSONObject.put("gaid", _c7Var.f450_b);
            jSONObject.put("imei", _c7Var.f451_c);
            jSONObject.put("androidId", _c7Var.f452_d);
            jSONObject.put("udid", (Object) null);
            jSONObject.put("mac", _c7Var.f453_e);
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, _c7Var.f454_f);
            jSONObject.put("model", _c7Var.f455_g);
            jSONObject.put("os", _c7Var.f456_h);
            jSONObject.put("osVersion", _c7Var.f457_i);
            jSONObject.put("network", _c7Var.f458_j);
            jSONObject.put(ProtocolConst.KEY_OPERATOR, _c7Var.f459_k);
            jSONObject.put("operatorCode", _c7Var.f460_l);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: _a */
    public final void m904_a(long j) {
        C1976_d.m1230_b(new _ls(this, j));
    }

    /* JADX INFO: renamed from: _a */
    public final void m908_a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        NetUtils.m1156_a(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a1  */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m909_a(Collection<String> collection, String str, _ok _okVar, String str2) {
        try {
            if (TextUtils.isEmpty(_okVar.f2277_t.m1019_a("layer"))) {
                System.out.println();
            }
        } catch (Exception unused) {
        }
        if (str != null && _okVar != null) {
            ArrayList arrayList = new ArrayList();
            synchronized (_om.m1056_a().f2281_a) {
                try {
                    if (_om.m1056_a().f2281_a != null) {
                        arrayList.addAll(_om.m1056_a().f2281_a);
                    }
                    if (!arrayList.isEmpty()) {
                        switch (str) {
                            case "inAppBid":
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    ((_oi) it.next()).mo439_f(_okVar);
                                }
                                break;
                            case "inAppBidSuc":
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    ((_oi) it2.next()).mo434_a(_okVar);
                                }
                                break;
                            case "bidSel":
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    ((_oi) it3.next()).mo436_c(_okVar);
                                }
                                break;
                            case "inAppImp":
                                Iterator it4 = arrayList.iterator();
                                while (it4.hasNext()) {
                                    ((_oi) it4.next()).mo437_d(_okVar);
                                }
                                break;
                            case "inAppClick":
                                Iterator it5 = arrayList.iterator();
                                while (it5.hasNext()) {
                                    ((_oi) it5.next()).mo440_g(_okVar);
                                }
                                break;
                            case "inAppErr":
                                Iterator it6 = arrayList.iterator();
                                while (it6.hasNext()) {
                                    ((_oi) it6.next()).mo438_e(_okVar);
                                }
                                break;
                            case "inAppVp":
                                Iterator it7 = arrayList.iterator();
                                while (it7.hasNext()) {
                                    ((_oi) it7.next()).mo441_h(_okVar);
                                }
                                break;
                            case "inAppBidLoss":
                                Iterator it8 = arrayList.iterator();
                                while (it8.hasNext()) {
                                    ((_oi) it8.next()).mo435_b(_okVar);
                                }
                                break;
                            case "inAppBidWin":
                                Iterator it9 = arrayList.iterator();
                                while (it9.hasNext()) {
                                    ((_oi) it9.next()).mo442_i(_okVar);
                                }
                                break;
                        }
                    }
                } finally {
                }
            }
        }
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            if (!collection.isEmpty()) {
                _okVar.f2260_c = str;
                ArrayList arrayList2 = new ArrayList();
                Iterator<String> it10 = collection.iterator();
                while (it10.hasNext()) {
                    String strM899_a = m899_a(it10.next(), _okVar);
                    if (!TextUtils.isEmpty(strM899_a)) {
                        arrayList2.add(strM899_a);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    Logger.m1203d("TrackingManager:", String.format("DoTracking url [get] action :%s", str));
                    NetUtils.m1157_a(arrayList2, (HashMap<String, String>) null);
                }
            }
        } else if (!collection.isEmpty()) {
            _okVar.f2260_c = str;
            HashSet<String> hashSet = new HashSet();
            Iterator<String> it11 = collection.iterator();
            while (it11.hasNext()) {
                String strM899_a2 = m899_a(it11.next(), _okVar);
                if (!TextUtils.isEmpty(strM899_a2)) {
                    hashSet.add(strM899_a2);
                }
            }
            if (!hashSet.isEmpty()) {
                Logger.m1203d("TrackingManager:", String.format("DoTracking url [post] action :%s", str));
                hashSet.toArray(new String[hashSet.size()]);
                for (String str3 : hashSet) {
                    NetUtils.C1935_f c1935_f = NetUtils.f2476_a;
                    C1936_a c1936_a = new C1936_a(str3);
                    if (!TextUtils.isEmpty(str2)) {
                        c1936_a.f2489_e = str2;
                        c1936_a.f2488_d = "POST";
                    }
                    c1936_a.f2492_h = c1935_f;
                    NetUtils.f2477_b.offer(c1936_a);
                }
            }
        }
        if (!"inAppBidSuc".equals(str) || _okVar == null) {
            return;
        }
        _oj _ojVar = _okVar.f2277_t;
        _ojVar.getClass();
        try {
            synchronized (_ojVar.f2256_a) {
                try {
                    JSONObject jSONObject = _ojVar.f2256_a;
                    if (jSONObject != null) {
                        jSONObject.remove("successType");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: _b */
    public final void m910_b(C1522_f c1522_f) {
        ArrayList arrayList;
        if (c1522_f == null) {
            Logger.m1202d("Frequency api win err ad is null");
            return;
        }
        Logger.m1202d("Frequency api win");
        List arrayList2 = c1522_f.f877_I;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        int i = c1522_f.f904_m;
        synchronized (_lm.class) {
            arrayList = new ArrayList();
            if (TextUtil.isNotEmpty(arrayList2)) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList.add(_lm.m891_a((String) it.next(), "__WIN__PRICE__", String.valueOf(i)));
                }
            }
        }
        NetUtils.m1157_a(arrayList, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: _a */
    public final void m907_a(C1522_f c1522_f, AdSlot adSlot) {
        Map<String, String> map;
        if (c1522_f != null && adSlot != null) {
            Logger.m1202d("Frequency api clk");
            _ll _llVar = c1522_f.f912_u;
            List<String> listM894_a = (_llVar == null || (map = _llVar.f1802_b) == null || map.isEmpty()) ? _lm.m894_a(c1522_f.f898_g, (Map<String, String>) null, adSlot) : _lm.m894_a(c1522_f.f898_g, c1522_f.f912_u.f1802_b, adSlot);
            if (listM894_a != null) {
                NetUtils.m1157_a(listM894_a, (HashMap<String, String>) null);
                return;
            } else {
                NetUtils.C1935_f c1935_f = NetUtils.f2476_a;
                Logger.m1206e(Logger.ILogger.TAG, "reportUrlList is null");
                return;
            }
        }
        Logger.m1202d("Frequency api clk err ad is null");
    }

    /* JADX INFO: renamed from: _a */
    public final void m905_a(C1522_f c1522_f) {
        Map<String, String> map;
        if (c1522_f != null) {
            Logger.m1202d("Frequency api imp");
            _ll _llVar = c1522_f.f912_u;
            List<String> listM893_a = (_llVar == null || (map = _llVar.f1801_a) == null || map.isEmpty()) ? _lm.m893_a(c1522_f.f906_o, (Map<String, String>) null, c1522_f) : _lm.m893_a(c1522_f.f906_o, c1522_f.f912_u.f1801_a, c1522_f);
            if (listM893_a != null) {
                NetUtils.m1157_a(listM893_a, (HashMap<String, String>) null);
            } else {
                NetUtils.C1935_f c1935_f = NetUtils.f2476_a;
                Logger.m1206e(Logger.ILogger.TAG, "reportUrlList is null");
            }
            Map<Long, List<String>> map2 = c1522_f.f907_p;
            if (map2 == null || map2.isEmpty() || map2.isEmpty()) {
                return;
            }
            for (Map.Entry entry : new HashMap(map2).entrySet()) {
                Long l = (Long) entry.getKey();
                List list = (List) entry.getValue();
                if (l != null && l.longValue() >= 0) {
                    _fv.f1043_a.postDelayed(new NetUtils.RunnableC1934_e(list), l.longValue());
                }
            }
            return;
        }
        Logger.m1202d("Frequency api imp err ad is null");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075 A[Catch: all -> 0x0028, TryCatch #0 {all -> 0x0028, blocks: (B:9:0x0014, B:27:0x006a, B:29:0x0075, B:30:0x0079, B:32:0x007f, B:15:0x002b, B:18:0x003a, B:21:0x0049, B:24:0x0058, B:26:0x0064), top: B:40:0x0014 }] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m906_a(C1522_f c1522_f, AdBidLossReason adBidLossReason) {
        String str;
        ArrayList arrayList;
        if (c1522_f == null) {
            Logger.m1202d("Frequency api fail err ad is null");
            return;
        }
        Logger.m1202d("Frequency api fail");
        List arrayList2 = c1522_f.f876_H;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        synchronized (_lm.class) {
            try {
                String str2 = "";
                String lossOtherReason = "";
                if ("1001".equals(adBidLossReason.getLossCode())) {
                    str = "202";
                } else if ("1002".equals(adBidLossReason.getLossCode())) {
                    str = "203";
                } else if ("1003".equals(adBidLossReason.getLossCode())) {
                    str = "100";
                } else if ("1004".equals(adBidLossReason.getLossCode())) {
                    str = "201";
                } else {
                    if ("1005".equals(adBidLossReason.getLossCode())) {
                        str2 = "900";
                        lossOtherReason = adBidLossReason.getLossOtherReason();
                    }
                    arrayList = new ArrayList();
                    if (TextUtil.isNotEmpty(arrayList2)) {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            arrayList.add(_lm.m891_a(_lm.m891_a((String) it.next(), "__REASON__", str2), "__MSG__", lossOtherReason));
                        }
                    }
                }
                str2 = str;
                arrayList = new ArrayList();
                if (TextUtil.isNotEmpty(arrayList2)) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        NetUtils.m1157_a(arrayList, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: _a */
    public static JSONObject m901_a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_version", _ca.m496_b().f228_a);
            jSONObject.put("app_version_code", _ca.m496_b().f229_b);
            jSONObject.put("app_name", _ca.m496_b().f230_c);
            jSONObject.put(C4582g.a.f12055g, _ca.m496_b().f231_d);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: _a */
    public static String m899_a(String str, _ok _okVar) {
        _c7 _c7Var;
        _c7 _c7Var2;
        String str2;
        _a7 _a7Var;
        String str3;
        _c7 _c7Var3;
        String str4;
        _c7 _c7Var4;
        _dz _dzVar;
        String strM1213_a;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        _okVar.m1053_b();
        String strM900_a = m900_a(m900_a(m900_a(str, "__SDK_VERSION__", PtgAdSdk.getConfig().getSdkVersionCode()), "__ERR__", String.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(_okVar.f2263_f))), "__OS__", "1");
        TextUtils.isEmpty(_okVar.f2266_i);
        String strM900_a2 = m900_a(strM900_a, "__IMEI__", _okVar.f2266_i);
        String strM1048_a = (!TextUtils.isEmpty(_okVar.f2267_j) || (_c7Var = _okVar.f2261_d) == null || TextUtils.isEmpty(_c7Var.f453_e)) ? _okVar.f2267_j : _ok.m1048_a(_okVar.f2261_d.f453_e);
        String strM900_a3 = m900_a(strM900_a2, "__MAC__", strM1048_a);
        if (TextUtils.isEmpty(_okVar.f2268_k) && (_c7Var2 = _okVar.f2261_d) != null && !TextUtils.isEmpty(_c7Var2.f452_d)) {
            str2 = _okVar.f2261_d.f452_d;
        } else {
            str2 = _okVar.f2268_k;
        }
        String strM900_a4 = m900_a(m900_a(strM900_a3, "__ANDROIDID__", str2), "__REQUESTID__", _okVar.f2265_h);
        if (TextUtils.isEmpty(_okVar.f2270_m) && (_a7Var = _okVar.f2262_e) != null && !TextUtils.isEmpty(_a7Var.f231_d)) {
            str3 = _okVar.f2262_e.f231_d;
        } else {
            str3 = _okVar.f2270_m;
        }
        String strM900_a5 = m900_a(m900_a(m900_a(m900_a(m900_a(strM900_a4, "__APP__", str3), "__AD__", String.format(TimeModel.NUMBER_FORMAT, Long.valueOf(_okVar.f2272_o))), "__TS__", String.format(TimeModel.NUMBER_FORMAT, Long.valueOf(System.currentTimeMillis()))), "__SLOTID__", _okVar.f2258_a), "__CID__", _okVar.f2259_b);
        if (TextUtils.isEmpty(_okVar.f2269_l) && (_c7Var3 = _okVar.f2261_d) != null && !TextUtils.isEmpty(_c7Var3.f449_a)) {
            str4 = _okVar.f2261_d.f449_a;
        } else {
            str4 = _okVar.f2269_l;
        }
        String strM900_a6 = m900_a(m900_a(strM900_a5, "__OAID__", str4), "__ACTION__", _okVar.f2260_c);
        String str5 = (!TextUtils.isEmpty(_okVar.f2271_n) || (_c7Var4 = _okVar.f2261_d) == null || (_dzVar = _c7Var4.f461_m) == null) ? _okVar.f2271_n : String.format("%fx%f", Double.valueOf(_dzVar.f781_a), Double.valueOf(_dzVar.f782_b));
        String strM900_a7 = m900_a(m900_a(m900_a(strM900_a6, "__LBS__", str5), "__IP__", HttpProxyCacheServer.PROXY_HOST), "__CLIENTTYPE__", "2");
        _oj _ojVar = _okVar.f2277_t;
        _ojVar.getClass();
        try {
            synchronized (_ojVar.f2256_a) {
                try {
                    JSONObject jSONObject = _ojVar.f2256_a;
                    strM1213_a = C1973_a.m1213_a(jSONObject == null ? "" : jSONObject.toString(), _oa.m1014_a());
                } finally {
                }
            }
        } catch (Exception unused) {
            strM1213_a = "";
        }
        return m900_a(strM900_a7, "__DATA__", strM1213_a);
    }
}

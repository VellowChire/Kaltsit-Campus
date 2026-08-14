package p007cj.mobile;

import android.text.TextUtils;
import android.util.Base64;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.C1439_0;
import p007cj.mobile._ie;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.constants.PtgErrorCode;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.core.net.C1936_a;
import p007cj.mobile.adsdk.lib.core.net.C1937_b;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.model.PtgAdLoadType;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.oaid.OaidManager;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _lw {

    /* JADX INFO: renamed from: cj.mobile._lw$_a */
    public class C1643_a implements _a4 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ AdSlot f1835_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _b4 f1836_b;

        public C1643_a(AdSlot adSlot, _b4 _b4Var) {
            this.f1835_a = adSlot;
            this.f1836_b = _b4Var;
        }

        @Override // p007cj.mobile._a4
        /* JADX INFO: renamed from: _a */
        public final void mo379_a(String str) {
            _lw.m915_a(this.f1835_a, this.f1836_b);
        }
    }

    /* JADX INFO: renamed from: cj.mobile._lw$_c */
    public class C1645_c implements _ie.InterfaceC1590_a {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ C1439_0._a f1840_a;

        public C1645_c(C1439_0._a _aVar) {
            this.f1840_a = _aVar;
        }

        @Override // p007cj.mobile._ie.InterfaceC1590_a
        /* JADX INFO: renamed from: _a */
        public final void mo781_a() {
        }

        @Override // p007cj.mobile._ie.InterfaceC1590_a
        /* JADX INFO: renamed from: _b */
        public final void mo782_b() {
            C1691_r c1691_r;
            List<C1522_f> list;
            C1522_f c1522_f;
            C1439_0._a _aVar = this.f1840_a;
            if (_aVar == null || (c1691_r = _aVar.f196_b) == null || (list = c1691_r.f2358_a) == null || list.isEmpty() || (c1522_f = list.get(0)) == null) {
                return;
            }
            c1522_f.f878_J = true;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m914_a(_b4<C1691_r> _b4Var, AdSlot adSlot, C1439_0._a _aVar) {
        List<C1522_f> list;
        C1522_f c1522_f;
        if ((adSlot != null ? adSlot.getAdLoadType() : PtgAdLoadType.UNKNOWN) == PtgAdLoadType.PRELOAD) {
            _ie _ieVar = _ie.C1591_b.f1392_a;
            C1645_c c1645_c = new C1645_c(_aVar);
            _ieVar.getClass();
            try {
                C1691_r c1691_r = _aVar.f196_b;
                int i = 0;
                _ig _igVar = (c1691_r == null || (list = c1691_r.f2358_a) == null || list.isEmpty() || (c1522_f = list.get(0)) == null) ? null : c1522_f.f871_C;
                if (_igVar != null) {
                    if (_igVar.m783_a()) {
                        _kv _kvVar = _igVar.f1401_f;
                        String str = _kvVar.f1717_b;
                        if (TextUtils.isEmpty(str)) {
                            _ieVar.m780_a(_kvVar.f1716_a, c1645_c);
                        } else {
                            _ieVar.m780_a(str, c1645_c);
                        }
                    } else {
                        List<_jw> list2 = _igVar.f1400_e;
                        if (list2 != null && !list2.isEmpty()) {
                            int size = list2.size();
                            while (i < size) {
                                _ieVar.m780_a(list2.get(i).f1547_a, i == 0 ? c1645_c : null);
                                i++;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
        _b4Var.mo369_a(_aVar.f196_b);
    }

    /* JADX INFO: renamed from: _b */
    public static void m916_b(AdSlot adSlot, _b4<C1691_r> _b4Var) {
        AdError adErrorImpl;
        if (TextUtils.isEmpty(adSlot.getCodeId()) && TextUtils.isEmpty(adSlot.getPtgSlotID())) {
            if (_b4Var != null) {
                AdErrorImpl adErrorImpl2 = new AdErrorImpl();
                adErrorImpl2.f2470_a = 10003;
                adErrorImpl2.f2471_b = PtgErrorCode.APP_SLOT_ERROR();
                adErrorImpl2.f2472_c = PtgApiProvider.providerName;
                adErrorImpl2.f2473_d = 10003;
                adErrorImpl2.f2474_e = PtgErrorCode.APP_SLOT_ERROR();
                _b4Var.onError(adErrorImpl2);
                return;
            }
            return;
        }
        if (-1 == _gx.m727_b(PtgAdSdk.getContext())) {
            if (_b4Var != null) {
                AdErrorImpl adErrorImpl3 = new AdErrorImpl();
                adErrorImpl3.f2470_a = 10005;
                adErrorImpl3.f2471_b = PtgErrorCode.APP_NETWORK_ERROR();
                adErrorImpl3.f2472_c = PtgApiProvider.providerName;
                adErrorImpl3.f2473_d = 10005;
                adErrorImpl3.f2474_e = PtgErrorCode.APP_NETWORK_ERROR();
                _b4Var.onError(adErrorImpl3);
                return;
            }
            return;
        }
        try {
            _au _auVarMo1117_c = adSlot.mo1117_c();
            if (_auVarMo1117_c != null) {
                String str = _auVarMo1117_c.f319_b;
                if (!TextUtils.isEmpty(str)) {
                    String strM1214_a = C1973_a.m1214_a(_oa.m1014_a(), Base64.decode(str, 2));
                    if (TextUtils.isEmpty(strM1214_a)) {
                        if (_b4Var != null) {
                            AdErrorImpl adErrorImpl4 = new AdErrorImpl();
                            adErrorImpl4.f2470_a = 10002;
                            adErrorImpl4.f2471_b = "adm 数据异常！";
                            _b4Var.onError(adErrorImpl4);
                            return;
                        }
                        return;
                    }
                    String str2 = _auVarMo1117_c.f320_c;
                    if (!"__PRICE__".equals(str2)) {
                        strM1214_a = strM1214_a.replaceAll("__PRICE__", C1973_a.m1218_b(str2));
                    }
                    C1439_0._a _aVarM362_a = C1439_0.m362_a(adSlot, strM1214_a);
                    if (_b4Var != null) {
                        if (_aVarM362_a.f195_a) {
                            if (adSlot.getBasePrice() > 0) {
                                List<C1522_f> list = _aVarM362_a.f196_b.f2358_a;
                                int i = 0;
                                if (list != null && !list.isEmpty()) {
                                    i = list.get(0).f904_m;
                                }
                                if (i < adSlot.getBasePrice()) {
                                    adErrorImpl = new AdErrorImpl(10026, PtgErrorCode.SDK_BELOW_BASE_PRICE_STR, (Object) null);
                                }
                            }
                            m914_a(_b4Var, adSlot, _aVarM362_a);
                            return;
                        }
                        adErrorImpl = _aVarM362_a.f197_c;
                        _b4Var.onError(adErrorImpl);
                        return;
                    }
                    return;
                }
            }
            if (adSlot.mo1131_m() == null || !TextUtils.isEmpty(adSlot.mo1131_m().f449_a)) {
                m915_a(adSlot, _b4Var);
            } else {
                OaidManager.getOaidAsync(PtgAdSdk.getContext(), new C1643_a(adSlot, _b4Var));
            }
        } catch (Exception unused) {
            if (_b4Var != null) {
                AdErrorImpl adErrorImpl5 = new AdErrorImpl();
                adErrorImpl5.f2470_a = 10002;
                adErrorImpl5.f2471_b = "adm 数据异常！";
                _b4Var.onError(adErrorImpl5);
            }
        }
    }

    /* JADX INFO: renamed from: cj.mobile._lw$_b */
    public class C1644_b implements _e7 {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ String f1837_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ _b4 f1838_b;

        /* JADX INFO: renamed from: _c */
        public final /* synthetic */ AdSlot f1839_c;

        public C1644_b(AdSlot adSlot, _b4 _b4Var, String str) {
            this.f1837_a = str;
            this.f1838_b = _b4Var;
            this.f1839_c = adSlot;
        }

        @Override // p007cj.mobile._e7
        /* JADX INFO: renamed from: _a */
        public final void mo597_a(C1936_a c1936_a) {
            C1937_b c1937_b = C1937_b.f2493_b;
            String str = this.f1837_a;
            c1937_b.getClass();
            if (str == null || c1936_a == null) {
                return;
            }
            c1937_b.f2494_a.put(str, c1936_a);
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x00a5 A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x0010, B:11:0x001d, B:15:0x0026, B:18:0x003b, B:20:0x0041, B:22:0x0045, B:25:0x005b, B:27:0x0065, B:29:0x0069, B:31:0x0075, B:33:0x007c, B:35:0x0082, B:36:0x008a, B:38:0x0095, B:39:0x00a5, B:40:0x00ad, B:43:0x00b7, B:45:0x00bb, B:9:0x0018), top: B:50:0x0000 }] */
        @Override // p007cj.mobile._e7
        /* JADX INFO: renamed from: _a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void mo598_a(C1936_a c1936_a, int i, String str) {
            String strM1214_a;
            try {
                C1937_b c1937_b = C1937_b.f2493_b;
                String str2 = this.f1837_a;
                if (str2 != null) {
                    C1936_a c1936_a2 = (C1936_a) c1937_b.f2494_a.remove(str2);
                    if (c1936_a2 != null) {
                        c1936_a2.f2492_h = NetUtils.f2476_a;
                    }
                } else {
                    c1937_b.getClass();
                }
                if (i == 0 || TextUtils.isEmpty(str)) {
                    _b4 _b4Var = this.f1838_b;
                    if (_b4Var != null) {
                        AdErrorImpl adErrorImpl = new AdErrorImpl();
                        adErrorImpl.f2470_a = 10001;
                        adErrorImpl.f2471_b = PtgErrorCode.SDK_NO_AD_1;
                        _b4Var.onError(adErrorImpl);
                    }
                    c1936_a.f2492_h = NetUtils.f2476_a;
                    return;
                }
                try {
                    strM1214_a = C1973_a.m1214_a(_oa.m1014_a(), Base64.decode(str.getBytes("UTF-8"), 2));
                } catch (Exception unused) {
                    strM1214_a = null;
                }
                if (TextUtils.isEmpty(strM1214_a)) {
                    _b4 _b4Var2 = this.f1838_b;
                    if (_b4Var2 != null) {
                        AdErrorImpl adErrorImpl2 = new AdErrorImpl();
                        adErrorImpl2.f2470_a = 10002;
                        adErrorImpl2.f2471_b = "解析失败";
                        _b4Var2.onError(adErrorImpl2);
                    }
                    c1936_a.f2492_h = NetUtils.f2476_a;
                    return;
                }
                C1439_0._a _aVarM362_a = C1439_0.m362_a(this.f1839_c, strM1214_a);
                _b4 _b4Var3 = this.f1838_b;
                if (_b4Var3 != null) {
                    if (!_aVarM362_a.f195_a) {
                        _b4Var3.onError(_aVarM362_a.f197_c);
                    } else if (this.f1839_c.getBasePrice() > 0) {
                        List<C1522_f> list = _aVarM362_a.f196_b.f2358_a;
                        int i2 = 0;
                        if (list != null && !list.isEmpty()) {
                            i2 = list.get(0).f904_m;
                        }
                        if (i2 < this.f1839_c.getBasePrice()) {
                            this.f1838_b.onError(new AdErrorImpl(10026, PtgErrorCode.SDK_BELOW_BASE_PRICE_STR, (Object) null));
                        } else {
                            _lw.m914_a(this.f1838_b, this.f1839_c, _aVarM362_a);
                        }
                    }
                }
                c1936_a.f2492_h = NetUtils.f2476_a;
            } catch (Throwable th) {
                c1936_a.f2492_h = NetUtils.f2476_a;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m915_a(AdSlot adSlot, _b4<C1691_r> _b4Var) {
        String ptgApiUrl = PtgAdSdk.getConfig().getPtgApiUrl();
        StringBuilder sb = new StringBuilder(ptgApiUrl);
        String strMo1134_p = adSlot.mo1134_p();
        if (TextUtils.isEmpty(strMo1134_p) || "0".equals(strMo1134_p)) {
            strMo1134_p = PtgAdSdk.getConfig().getVendorId();
        }
        String strM1213_a = "";
        sb.append(ptgApiUrl.contains("?") ? ptgApiUrl.endsWith("?") ? "" : "&" : "?");
        sb.append("mid=");
        if (strMo1134_p == null) {
            strMo1134_p = "";
        }
        try {
            strMo1134_p = URLEncoder.encode(strMo1134_p, "UTF-8");
        } catch (Exception unused) {
        }
        sb.append(strMo1134_p);
        sb.append("&mt=1");
        String string = sb.toString();
        LinkedHashMap linkedHashMapM423_a = _av.m423_a(adSlot);
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : linkedHashMapM423_a.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            strM1213_a = C1973_a.m1213_a(jSONObject.toString(), _oa.m1014_a());
        } catch (Exception unused2) {
        }
        int timeoutMs = adSlot.getTimeoutMs();
        StringBuilder sbM779_a = _ib.m779_a("ad_request_");
        sbM779_a.append(adSlot.hashCode());
        C1644_b c1644_b = new C1644_b(adSlot, _b4Var, sbM779_a.toString());
        NetUtils.C1935_f c1935_f = NetUtils.f2476_a;
        C1936_a c1936_a = new C1936_a(string);
        if (!TextUtils.isEmpty(strM1213_a)) {
            c1936_a.f2489_e = strM1213_a;
            c1936_a.f2488_d = "POST";
        }
        c1936_a.f2491_g = timeoutMs;
        c1936_a.f2492_h = c1644_b;
        NetUtils.f2477_b.offer(c1936_a);
    }
}

package p007cj.mobile;

import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.provider.arb.ArbitraryManger;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _aa {
    /* JADX INFO: renamed from: _a */
    public static void m390_a(String str, String str2, Long l, long j, long j2, long j3, long j4) {
        String string;
        C1694_u c1694_uM776_b = _i7.m776_b();
        if (c1694_uM776_b == null || !c1694_uM776_b.f2387_l) {
            return;
        }
        try {
            List<Long> priceList = ArbitraryManger.getPriceList(str);
            if (priceList == null || priceList.isEmpty()) {
                string = "[]";
            } else {
                try {
                    string = new JSONArray((Collection<?>) priceList).toString();
                } catch (Exception unused) {
                    string = "[]";
                }
            }
            boolean z = j4 != j;
            _ok _okVar = new _ok(_mw.f2030_a);
            _okVar.f2260_c = "apd";
            _okVar.f2265_h = str2;
            _okVar.m1053_b().m1040_i(PtgAdSdk.config.getMediaId());
            _oj _ojVar = _okVar.f2277_t;
            _ojVar.f2256_a.put("reqKey", str != null ? str : "");
            _ojVar.f2256_a.put("reqId", str2 != null ? str2 : "");
            _ojVar.f2256_a.put("omav", l);
            _ojVar.f2256_a.put("sdv", j);
            _ojVar.f2256_a.put("frv", j2);
            _ojVar.f2256_a.put("cgv", j3);
            _ojVar.f2256_a.put(LiveConfigKey.FLV, j4);
            _ojVar.f2256_a.put("isAdjusted", z);
            _ojVar.f2256_a.put("otherPrices", string);
            String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
            if (TextUtil.isNotEmpty(strM899_a)) {
                NetUtils.m1156_a(strM899_a);
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m389_a(C1694_u c1694_u, int i, int i2) {
        if (c1694_u == null || !c1694_u.f2386_k) {
            return;
        }
        try {
            _ok _okVar = new _ok(_mw.f2030_a);
            _okVar.f2260_c = C13009t.f54755p;
            _okVar.m1053_b().m1040_i(PtgAdSdk.config.getMediaId());
            _oj _ojVar = _okVar.f2277_t;
            _ojVar.f2256_a.put("status", i == 2);
            _ojVar.f2256_a.put("errorCode", i2);
            String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
            if (TextUtil.isNotEmpty(strM899_a)) {
                NetUtils.m1156_a(strM899_a);
            }
        } catch (Throwable unused) {
        }
    }
}

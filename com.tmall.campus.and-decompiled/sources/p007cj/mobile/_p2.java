package p007cj.mobile;

import android.util.Pair;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.TextUtil;

/* JADX INFO: loaded from: classes.dex */
public final class _p2 {

    /* JADX INFO: renamed from: _a */
    public int f2333_a;

    /* JADX INFO: renamed from: _b */
    public long f2334_b;

    /* JADX INFO: renamed from: _c */
    public long f2335_c;

    /* JADX INFO: renamed from: _d */
    public int f2336_d = 0;

    /* JADX INFO: renamed from: _e */
    public boolean f2337_e;

    public _p2(String str, Map map) {
        this.f2333_a = 1;
        this.f2334_b = 0L;
        this.f2337_e = false;
        try {
            Pair pairM1082_a = m1082_a(map);
            this.f2337_e = ((Boolean) pairM1082_a.first).booleanValue();
            if (((Integer) pairM1082_a.second).intValue() > 0) {
                m1083_a(((Integer) pairM1082_a.second).intValue(), str);
            }
            if (!this.f2337_e) {
                this.f2333_a = 1;
                this.f2334_b = 0L;
                return;
            }
            this.f2335_c = System.currentTimeMillis();
            Object obj = map.get("maxTri");
            if (obj instanceof String) {
                this.f2333_a = Integer.parseInt(obj.toString());
            }
            Object obj2 = map.get("minSt");
            if (obj2 instanceof String) {
                this.f2334_b = Long.parseLong(obj2.toString());
            }
            int i = this.f2333_a;
            if (i > 1) {
                this.f2333_a = C1973_a.f2662_a.nextInt(i) + 1;
            } else {
                this.f2333_a = 1;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public static Pair m1082_a(Map map) {
        if (map == null) {
            return new Pair(Boolean.FALSE, -1);
        }
        try {
            Object obj = map.get("doWb");
            if (obj == null) {
                return new Pair(Boolean.FALSE, -3);
            }
            if (!Boolean.parseBoolean(obj.toString())) {
                return new Pair(Boolean.FALSE, -4);
            }
            Object obj2 = map.get("limit");
            Object obj3 = map.get("interval");
            boolean z = true;
            if (obj2 == null || obj3 == null) {
                return new Pair(Boolean.FALSE, 1);
            }
            int i = Integer.parseInt(obj2.toString());
            long j = ((long) Integer.parseInt(obj3.toString())) * 1000;
            long jM838_a = _kj.m838_a("sdk_local_web_limit", "limit");
            long jCurrentTimeMillis = System.currentTimeMillis() - _kj.m838_a("sdk_local_web_last_time", "lastTime");
            boolean z2 = jM838_a < ((long) i);
            if (jCurrentTimeMillis <= j) {
                z = false;
            }
            return (z2 && z) ? new Pair(Boolean.TRUE, 0) : new Pair(Boolean.FALSE, 2);
        } catch (Exception unused) {
            return new Pair(Boolean.FALSE, -2);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final synchronized boolean m1084_a() {
        boolean z = true;
        if (!this.f2337_e) {
            return true;
        }
        synchronized (this) {
            if (System.currentTimeMillis() - this.f2335_c <= this.f2334_b) {
                int i = this.f2336_d + 1;
                this.f2336_d = i;
                if (i <= this.f2333_a) {
                    z = false;
                }
            } else if (this.f2336_d == 0) {
                this.f2337_e = false;
            }
            if (z) {
                _kj.m843_a("sdk_local_web_limit", "limit", _kj.m838_a("sdk_local_web_limit", "limit") + 1);
                _kj.m843_a("sdk_local_web_last_time", "lastTime", System.currentTimeMillis());
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: _a */
    public static void m1083_a(int i, String str) {
        try {
            _ok _okVar = new _ok(_mw.f2030_a);
            _okVar.f2265_h = str;
            _okVar.f2260_c = "iwc";
            _oj _ojVarM1053_b = _okVar.m1053_b();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("state", i);
                _ojVarM1053_b.f2256_a.put("iwc", jSONObject);
            } catch (Exception unused) {
            }
            _ojVarM1053_b.m1040_i(PtgAdSdk.config.getMediaId());
            String strM899_a = _lt.m899_a(PtgAdSdk.config.getBaseTrackingUrl(), _okVar);
            if (TextUtil.isNotEmpty(strM899_a)) {
                NetUtils.m1156_a(strM899_a);
            }
        } catch (Exception unused2) {
        }
    }
}

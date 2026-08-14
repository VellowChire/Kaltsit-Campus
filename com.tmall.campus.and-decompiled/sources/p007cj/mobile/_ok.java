package p007cj.mobile;

import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;

/* JADX INFO: loaded from: classes.dex */
public final class _ok {

    /* JADX INFO: renamed from: _a */
    public String f2258_a;

    /* JADX INFO: renamed from: _b */
    public String f2259_b;

    /* JADX INFO: renamed from: _c */
    public String f2260_c;

    /* JADX INFO: renamed from: _d */
    public _c7 f2261_d;

    /* JADX INFO: renamed from: _e */
    public _a7 f2262_e;

    /* JADX INFO: renamed from: _f */
    public int f2263_f;

    /* JADX INFO: renamed from: _g */
    public String f2264_g;

    /* JADX INFO: renamed from: _h */
    public String f2265_h;

    /* JADX INFO: renamed from: _i */
    public String f2266_i;

    /* JADX INFO: renamed from: _j */
    public String f2267_j;

    /* JADX INFO: renamed from: _k */
    public String f2268_k;

    /* JADX INFO: renamed from: _l */
    public String f2269_l;

    /* JADX INFO: renamed from: _m */
    public String f2270_m;

    /* JADX INFO: renamed from: _n */
    public String f2271_n;

    /* JADX INFO: renamed from: _q */
    public int f2274_q;

    /* JADX INFO: renamed from: _r */
    public String f2275_r;

    /* JADX INFO: renamed from: _o */
    public long f2272_o = 0;

    /* JADX INFO: renamed from: _p */
    public boolean f2273_p = true;

    /* JADX INFO: renamed from: _s */
    public HashMap f2276_s = new HashMap();

    /* JADX INFO: renamed from: _t */
    public _oj f2277_t = new _oj(0);

    public _ok(_c7 _c7Var) {
        this.f2261_d = _c7Var;
    }

    public _ok(String str, String str2, AdSlot adSlot) {
        String strM422_a = "";
        String ptgSlotID = adSlot == null ? "" : adSlot.getPtgSlotID();
        long jMo1125_g = adSlot != null ? adSlot.mo1125_g() : 0L;
        int iMo1139_v = adSlot != null ? adSlot.mo1139_v() : 0;
        _c7 _c7VarMo1131_m = adSlot == null ? null : adSlot.mo1131_m();
        if (adSlot != null && adSlot.mo1117_c() != null) {
            strM422_a = adSlot.mo1117_c().m422_a();
        }
        this.f2259_b = str2;
        this.f2275_r = str;
        this.f2258_a = ptgSlotID;
        this.f2261_d = _c7VarMo1131_m;
        if (TextUtils.isEmpty(strM422_a)) {
            this.f2265_h = m1047_a(iMo1139_v, jMo1125_g, this.f2258_a);
        } else {
            this.f2265_h = strM422_a;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static _ok m1046_a(AdSlot adSlot, String str) {
        _ci _ciVarMo1127_i = adSlot.mo1127_i();
        if (_ciVarMo1127_i == null) {
            return null;
        }
        _ok _okVar = new _ok(_ciVarMo1127_i.f529_c, _ciVarMo1127_i.m515_e(), adSlot);
        _okVar.f2260_c = str;
        _oj _ojVarM1053_b = _okVar.m1053_b();
        _ojVarM1053_b.m1040_i(PtgAdSdk.getConfig().getMediaId());
        _ojVarM1053_b.m1035_f(_ciVarMo1127_i.f529_c);
        _ojVarM1053_b.m1033_e(_ciVarMo1127_i.m515_e());
        _ojVarM1053_b.m1026_b(_ciVarMo1127_i.f534_h);
        _ojVarM1053_b.m1022_a(_ciVarMo1127_i.f535_i);
        _ojVarM1053_b.m1045_n(adSlot.getUserID());
        _ojVarM1053_b.m1044_m(adSlot.getPtgSlotID());
        _ojVarM1053_b.m1028_c(_ciVarMo1127_i.f525_S);
        _ojVarM1053_b.m1030_d(_ciVarMo1127_i.f531_e);
        return _okVar;
    }

    /* JADX INFO: renamed from: _a */
    public static String m1047_a(int i, long j, String str) {
        return String.format("%s-%d-%d", str, Long.valueOf(j), Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: _a */
    public static String m1048_a(String str) {
        if (str != null) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes());
                StringBuilder sb = new StringBuilder(40);
                for (byte b : bArrDigest) {
                    int i = b & 255;
                    if ((i >> 4) == 0) {
                        sb.append("0");
                    }
                    sb.append(Integer.toHexString(i));
                }
                return sb.toString();
            } catch (NoSuchAlgorithmException e) {
                e.printStackTrace();
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: _a */
    public final void m1050_a(int i) {
        this.f2274_q = i;
        this.f2277_t.m1021_a(i);
    }

    /* JADX INFO: renamed from: _b */
    public final _oj m1053_b() {
        this.f2262_e = _ca.m496_b();
        _oj _ojVar = this.f2277_t;
        _ojVar.m1041_j(PtgAdSdk.getConfig().getPolicyVersion());
        _c7 _c7Var = this.f2261_d;
        if (_c7Var != null) {
            this.f2270_m = _c7Var.f465_q;
            this.f2266_i = m1048_a(_c7Var.f451_c);
            _c7 _c7Var2 = this.f2261_d;
            this.f2268_k = _c7Var2.f452_d;
            this.f2267_j = m1048_a(_c7Var2.f453_e);
            _dz _dzVar = this.f2261_d.f461_m;
            this.f2271_n = _dzVar != null ? _dzVar.toString() : null;
            _c7 _c7Var3 = this.f2261_d;
            this.f2269_l = _c7Var3.f449_a;
            _ojVar.m1027_b(_c7Var3.f467_s);
            _ojVar.m1029_c(this.f2261_d.f466_r);
            this.f2261_d.getClass();
            _ojVar.m1042_k(PtgAdSdk.getConfig().getSdkVersionCode());
            this.f2261_d.getClass();
            _ojVar.m1043_l(PtgAdSdk.getConfig().getSdkVersionName());
        }
        if ("inAppClick".equals(this.f2260_c)) {
            boolean z = Boolean.parseBoolean(m1049_a());
            try {
                synchronized (_ojVar.f2256_a) {
                    _ojVar.f2256_a.put("iReportM", z);
                }
            } catch (Exception e) {
                Error error = _ojVar.f2257_b;
                if (error != null) {
                    error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
                }
            }
        }
        return _ojVar;
    }

    /* JADX INFO: renamed from: _c */
    public final void m1054_c() {
        this.f2263_f = 0;
        this.f2277_t.m1032_e(0);
    }

    /* JADX INFO: renamed from: _d */
    public final void m1055_d() {
        this.f2273_p = false;
        _oj _ojVar = this.f2277_t;
        _ojVar.getClass();
        try {
            synchronized (_ojVar.f2256_a) {
                try {
                    JSONObject jSONObject = _ojVar.f2256_a;
                    if (jSONObject != null) {
                        jSONObject.remove("enBidPrice");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public final String m1049_a() {
        synchronized (this.f2276_s) {
            try {
                if (TextUtils.isEmpty("iReportM")) {
                    return "";
                }
                return (String) this.f2276_s.get("iReportM");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1051_a(AdError adError) {
        this.f2263_f = adError.getErrorCode();
        this.f2264_g = adError.getMessage();
        this.f2277_t.m1032_e(adError.getErrorCode());
        this.f2277_t.m1037_g(adError.getMessage());
        if (adError instanceof AdErrorImpl) {
            _oj _ojVar = this.f2277_t;
            StringBuilder sb = new StringBuilder();
            AdErrorImpl adErrorImpl = (AdErrorImpl) adError;
            sb.append(adErrorImpl.getConsumerErrCode());
            sb.append("（");
            sb.append(adErrorImpl.getConsumerErrMsg());
            sb.append("）");
            String string = sb.toString();
            _ojVar.getClass();
            try {
                synchronized (_ojVar.f2256_a) {
                    _ojVar.f2256_a.put("customerErrorMessage", string);
                }
            } catch (Exception e) {
                Error error = _ojVar.f2257_b;
                if (error != null) {
                    error.onError(new AdErrorImpl(10019, e.getMessage(), (Object) null));
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1052_a(AdSlot adSlot) {
        _ci _ciVarMo1127_i;
        if (!TextUtils.isEmpty(this.f2259_b) || adSlot == null || (_ciVarMo1127_i = adSlot.mo1127_i()) == null) {
            return;
        }
        String strM515_e = _ciVarMo1127_i.m515_e();
        this.f2259_b = strM515_e;
        _oj _ojVar = this.f2277_t;
        if (_ojVar != null) {
            _ojVar.m1033_e(strM515_e);
        }
    }
}

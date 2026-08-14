package p007cj.mobile;

import android.text.TextUtils;
import java.net.URLDecoder;
import java.util.concurrent.atomic.AtomicBoolean;
import p007cj.mobile.adsdk.lib.C1924_a;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.PtgSDKConfig;
import p007cj.mobile.adsdk.lib.core.model.AdErrorImpl;
import p007cj.mobile.adsdk.lib.core.net.C1936_a;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.interf.Error;
import p007cj.mobile.adsdk.lib.utils.C1973_a;
import p007cj.mobile.adsdk.lib.utils.C1974_b;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _e9 implements _hv {

    /* JADX INFO: renamed from: _a */
    public Error f812_a;

    /* JADX INFO: renamed from: _b */
    public String f813_b;

    /* JADX INFO: renamed from: _c */
    public final AtomicBoolean f814_c;

    public _e9() {
        C1924_a._a _aVar = C1924_a.f2451_a;
        this.f814_c = new AtomicBoolean(false);
        this.f812_a = _aVar;
        try {
            this.f813_b = URLDecoder.decode("https%3A%2F%2Fmpcfg.fancydsp.com%2FinAppBidding%2Fv5%2Fcdn%3Fplatform%3D5", "UTF-8");
        } catch (Exception unused) {
        }
    }

    @Override // p007cj.mobile._hv
    /* JADX INFO: renamed from: _a */
    public final void mo599_a(_hw _hwVar) {
        mo600_b(_hwVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p007cj.mobile._hv
    /* JADX INFO: renamed from: _b */
    public final void mo600_b(_hw _hwVar) {
        int iIntValue;
        if (this.f814_c.get()) {
            return;
        }
        String policyUrl = TextUtils.isEmpty(this.f813_b) ? PtgAdSdk.getConfig().getPolicyUrl() : this.f813_b;
        if (TextUtils.isEmpty(policyUrl)) {
            Error error = this.f812_a;
            if (error != null) {
                error.onError(new AdErrorImpl(10019, "Policy url无效", (Object) null));
            }
            _hwVar.mo506_c("Policy url无效");
            return;
        }
        StringBuilder sb = new StringBuilder();
        try {
            PtgSDKConfig config = PtgAdSdk.getConfig();
            if (config != null) {
                String strTrim = config.getMediaId().trim();
                if (TextUtils.isEmpty(strTrim) || !TextUtils.isDigitsOnly(strTrim)) {
                    Logger.m1205e("buildUrlWithParams MediaID is invalid");
                } else {
                    String keyToken = config.getKeyToken();
                    if (TextUtils.isEmpty(keyToken)) {
                        Logger.m1205e("buildUrlWithParams keyToken is null");
                    } else {
                        _c7 _c7Var = _mw.f2030_a;
                        _c7Var.getClass();
                        String sdkVersionName = PtgAdSdk.getConfig().getSdkVersionName();
                        String str = _c7Var.f466_r;
                        String str2 = _c7Var.f455_g;
                        String str3 = _c7Var.f457_i;
                        String str4 = _c7Var.f468_t;
                        sb.append("&i=");
                        sb.append(C1973_a.m1222_d(strTrim));
                        sb.append("&tk=");
                        if (keyToken == null) {
                            keyToken = "";
                        }
                        sb.append(C1973_a.m1222_d(keyToken));
                        sb.append("&sv=");
                        if (sdkVersionName == null) {
                            sdkVersionName = "";
                        }
                        sb.append(C1973_a.m1222_d(sdkVersionName));
                        sb.append("&svc=");
                        sb.append(C1973_a.m1222_d(PtgAdSdk.getConfig().getSdkVersionCode()));
                        sb.append("&avc=");
                        sb.append(C1973_a.m1222_d(_c7Var.f467_s));
                        sb.append("&av=");
                        if (str == null) {
                            str = "";
                        }
                        sb.append(C1973_a.m1222_d(str));
                        sb.append("&md=");
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(C1973_a.m1222_d(str2));
                        sb.append("&osv=");
                        if (str3 == null) {
                            str3 = "";
                        }
                        sb.append(C1973_a.m1222_d(str3));
                        sb.append("&ts=");
                        sb.append(System.currentTimeMillis());
                        sb.append("&d=");
                        String str5 = _c7Var.f452_d;
                        if (str5 == null) {
                            str5 = "";
                        }
                        sb.append(C1973_a.m1222_d(str5));
                        sb.append("&b=");
                        sb.append(_c7Var.f473_y);
                        sb.append("&w=");
                        sb.append(_c7Var.f462_n);
                        sb.append("&h=");
                        sb.append(_c7Var.f463_o);
                        sb.append("&n=");
                        sb.append(_gx.m726_a(PtgAdSdk.getContext()));
                        sb.append("&mcc=");
                        if (str4 == null) {
                            str4 = "";
                        }
                        sb.append(C1973_a.m1222_d(str4));
                        sb.append("&aa=");
                        sb.append(C1973_a.m1222_d(C1973_a.m1211_a()));
                        sb.append("&pb=");
                        sb.append(C1973_a.m1221_d());
                        sb.append("&sp=");
                        sb.append(config.isSupport());
                        sb.append("&sh=");
                        Boolean supportHttp = PtgAdSdk.getConfig().getSupportHttp();
                        if (supportHttp != null) {
                            iIntValue = supportHttp.booleanValue();
                        } else {
                            if (C1974_b.f2669_a == null) {
                                C1974_b.m1227_a();
                            }
                            iIntValue = C1974_b.f2669_a.intValue();
                        }
                        sb.append(iIntValue);
                        sb.append("&sg=");
                        String str6 = _c7Var.f446_A;
                        if (str6 == null) {
                            str6 = "";
                        }
                        sb.append(C1973_a.m1222_d(str6));
                        sb.append("&ch=");
                        sb.append(C1973_a.m1222_d(config.getChannel() != null ? config.getChannel() : ""));
                        sb.append("&os=2");
                        policyUrl = policyUrl + sb.toString();
                    }
                }
            }
        } catch (Exception e) {
            StringBuilder sbM779_a = _ib.m779_a("buildUrlWithParams error: ");
            sbM779_a.append(e.getMessage());
            Logger.m1205e(sbM779_a.toString());
            policyUrl = policyUrl + sb.toString();
        }
        if (TextUtils.isEmpty(policyUrl)) {
            Error error2 = this.f812_a;
            if (error2 != null) {
                error2.onError(new AdErrorImpl(10019, "Policy url参数拼接失败", (Object) null));
            }
            _hwVar.mo506_c("Policy url参数拼接失败");
            return;
        }
        this.f814_c.set(true);
        _e8 _e8Var = new _e8(this, _hwVar, policyUrl);
        NetUtils.C1935_f c1935_f = NetUtils.f2476_a;
        C1936_a c1936_a = new C1936_a(policyUrl);
        c1936_a.f2488_d = "GET";
        c1936_a.f2492_h = _e8Var;
        NetUtils.f2477_b.offer(c1936_a);
    }
}

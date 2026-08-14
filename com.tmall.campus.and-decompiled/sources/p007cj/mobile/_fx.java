package p007cj.mobile;

import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.model.AdError;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.p012fw.provider.PtgApiProvider;

/* JADX INFO: loaded from: classes.dex */
public final class _fx {
    /* JADX INFO: renamed from: _a */
    public static void m693_a(AdError adError, AdSlot adSlot) {
        if (adError == null || adSlot == null || adError.getErrorCode() == 10001) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("code = ");
        stringBuffer.append(adError.getErrorCode());
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
        stringBuffer.append("message = ");
        stringBuffer.append(adError.getMessage());
        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
        stringBuffer.append("domain = ");
        stringBuffer.append(adSlot.mo1127_i().f529_c);
        String string = stringBuffer.toString();
        _ok _okVar = new _ok("", adSlot.getCodeId(), adSlot);
        _okVar.f2265_h = _okVar.f2265_h;
        _oj _ojVar = _okVar.f2277_t;
        int errorCode = adError.getErrorCode();
        String str = adSlot.mo1127_i().f529_c;
        _ojVar.m1034_f(errorCode == 10001 ? 1 : errorCode == 10001 ? 2 : !PtgApiProvider.providerName.equals(str) || errorCode == 10001 ? 4 : 3);
        _okVar.f2277_t.m1032_e(10001);
        _okVar.f2277_t.m1037_g(string);
        _okVar.f2277_t.m1044_m(adSlot.getPtgSlotID());
        _okVar.f2277_t.m1021_a(adSlot.mo1128_j());
        _okVar.f2277_t.m1029_c(PtgAdSdk.getConfig().getAppVersionName());
        _okVar.f2277_t.m1027_b(PtgAdSdk.getConfig().getAppVersionCode());
        _okVar.f2277_t.m1043_l(PtgAdSdk.getConfig().getSdkVersionName());
        _okVar.f2277_t.m1042_k(PtgAdSdk.getConfig().getSdkVersionCode());
        _okVar.f2277_t.m1040_i(PtgAdSdk.getConfig().getMediaId());
        _okVar.f2277_t.m1041_j(PtgAdSdk.getConfig().getPolicyVersion());
        _okVar.f2277_t.m1028_c(adSlot.mo1127_i().f525_S);
        _om.m1056_a().m1057_a(adSlot.mo1127_i().m517_g(), "inAppErr", _okVar, null);
    }
}

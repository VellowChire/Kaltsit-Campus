package p007cj.mobile;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.p1478mm.opensdk.openapi.IWXAPI;
import com.tencent.p1478mm.opensdk.openapi.WXAPIFactory;
import java.util.HashMap;
import java.util.List;
import p007cj.mobile.adsdk.lib.PtgAdSdk;
import p007cj.mobile.adsdk.lib.core.net.NetUtils;
import p007cj.mobile.adsdk.lib.model.AdSlot;
import p007cj.mobile.adsdk.lib.tracking.ActionTrackManager;
import p007cj.mobile.adsdk.lib.utils.C1976_d;
import p007cj.mobile.adsdk.lib.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class _p0 {
    /* JADX INFO: renamed from: _a */
    public static void m1079_a(C1522_f c1522_f, AdSlot adSlot, String str) {
        _ci _ciVarMo1127_i;
        List<String> list;
        if (adSlot != null) {
            try {
                if (adSlot.mo1137_t() != null && adSlot.mo1127_i() != null && adSlot.mo1127_i().m516_f() != null && (!adSlot.mo1127_i().m516_f().isEmpty()) && (_ciVarMo1127_i = adSlot.mo1127_i()) != null) {
                    _om.m1056_a().m1057_a(_ciVarMo1127_i.m516_f(), "", adSlot.mo1137_t(), null);
                }
            } catch (Exception unused) {
                return;
            }
        }
        if (c1522_f != null && (list = c1522_f.f897_f) != null && !list.isEmpty()) {
            List<String> list2 = c1522_f.f897_f;
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(c1522_f.f909_r)) {
                map.put(RequestParamsUtils.USER_AGENT_KEY, c1522_f.f909_r);
                map.put("Referer", "");
            }
            NetUtils.m1157_a(list2, (HashMap<String, String>) map);
            Logger.m1204d("PtgAdTrackManager", "AdTrackManager do clk ", c1522_f.f897_f);
        }
        ActionTrackManager actionTrackManagerM1198_a = ActionTrackManager.m1198_a();
        String strM757_a = _hr.m757_a(c1522_f);
        actionTrackManagerM1198_a.getClass();
        C1976_d.m1230_b(new RunnableC1477_c(actionTrackManagerM1198_a, strM757_a, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0092 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:20:0x003f, B:22:0x004d, B:25:0x0054, B:27:0x005a, B:29:0x0060, B:38:0x0079, B:40:0x0092, B:41:0x0094), top: B:53:0x003f }] */
    /* JADX INFO: renamed from: _a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m1080_a(Context context, C1522_f c1522_f, AdSlot adSlot) {
        String str;
        int i;
        String strM1086_b;
        if (!_lp.m897_a(_ln.m895_a("MU5hfFVpPEJpPFUiP0wiPVFpPFJoOQ9jIkRiM1FlfHZUE3FFFEBvJk5+Kw=="))) {
            str = "call program, media wechat not support";
        } else if (context == null || c1522_f == null) {
            str = "call program, context or ad is null";
        } else {
            String strM895_a = _ln.m895_a("MU5hfFVpPEJpPFUiP0w=");
            if (!_c9.m493_a(context, strM895_a)) {
                str = "call program, wechat not installed";
            } else if (c1522_f.m638_b() == null) {
                str = "call program, app is null";
            } else {
                _p5 wechatExt = c1522_f.m638_b().getWechatExt();
                if (wechatExt != null) {
                    IWXAPI iwxapi = null;
                    try {
                        String wechatAppId = PtgAdSdk.getConfig().getWechatAppId();
                        if (TextUtils.isEmpty(wechatAppId)) {
                            wechatAppId = wechatExt.m1085_a();
                        }
                        if (TextUtils.isEmpty(wechatAppId)) {
                            Logger.m1205e("call program, weChatAppId is null");
                            return false;
                        }
                        String strM1087_c = wechatExt.m1087_c();
                        String strM1088_d = wechatExt.m1088_d();
                        int iM1089_e = wechatExt.m1089_e();
                        if (iM1089_e != 0) {
                            if (iM1089_e == 1) {
                                i = 1;
                            } else {
                                i = 2;
                                if (iM1089_e == 2) {
                                }
                            }
                            strM1086_b = wechatExt.m1086_b();
                            IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, wechatAppId);
                            WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                            req.userName = strM1087_c;
                            req.path = strM1088_d;
                            req.miniprogramType = i;
                            if (!TextUtils.isEmpty(strM1086_b)) {
                                req.extData = strM1086_b;
                            }
                            iwxapiCreateWXAPI.sendReq(req);
                            m1079_a(c1522_f, adSlot, strM895_a);
                            iwxapiCreateWXAPI.detach();
                            return true;
                        }
                        i = 0;
                        strM1086_b = wechatExt.m1086_b();
                        IWXAPI iwxapiCreateWXAPI2 = WXAPIFactory.createWXAPI(context, wechatAppId);
                        WXLaunchMiniProgram.Req req2 = new WXLaunchMiniProgram.Req();
                        req2.userName = strM1087_c;
                        req2.path = strM1088_d;
                        req2.miniprogramType = i;
                        if (!TextUtils.isEmpty(strM1086_b)) {
                        }
                        iwxapiCreateWXAPI2.sendReq(req2);
                        m1079_a(c1522_f, adSlot, strM895_a);
                        iwxapiCreateWXAPI2.detach();
                        return true;
                    } catch (Throwable th) {
                        try {
                            Logger.m1205e("call program, wechat error " + th.getMessage());
                            return false;
                        } finally {
                            if (0 != 0) {
                                iwxapi.detach();
                            }
                        }
                    }
                }
                str = "call program, wechatExt is null";
            }
        }
        Logger.m1205e(str);
        return false;
    }
}

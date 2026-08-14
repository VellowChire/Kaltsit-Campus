package p007cj.mobile.help.topon;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p007cj.mobile.CJInterstitial;
import p007cj.mobile.CJMobileAd;
import p007cj.mobile.CJNativeExpress;
import p007cj.mobile.CJRenderNative;
import p007cj.mobile.CJRewardVideo;
import p007cj.mobile.CJSplash;
import p007cj.mobile.listener.CJInitListener;
import p007cj.mobile.utils.Common;
import p007cj.mobile.utils.LogUtils;

/* JADX INFO: loaded from: classes.dex */
public class HelpUtils {
    public static Map<String, Boolean> isLoadBidding = new HashMap();
    public static Map<String, CJRewardVideo> cjRewardVideoMap = new HashMap();
    public static Map<String, CJNativeExpress> cjNativeExpressMap = new HashMap();
    public static Map<String, CJRenderNative> cjNativeRenderMap = new HashMap();
    public static Map<String, CJSplash> cjSplashMap = new HashMap();
    public static Map<String, CJInterstitial> cjInterstitialMap = new HashMap();
    public static List<CJInterstitial> cjInterstitialListOnShow = new ArrayList();

    public static void destroyShowInterstitial() {
        LogUtils.logI("Interstitial", "destroyShowInterstitial");
        for (int i = 0; i < cjInterstitialListOnShow.size(); i++) {
            cjInterstitialListOnShow.get(i).destroy();
            cjInterstitialListOnShow.remove(i);
        }
    }

    public static void init(Context context, String str) {
        if (Common.isInit) {
            return;
        }
        CJMobileAd.init(context, str, new CJInitListener() { // from class: cj.mobile.help.topon.HelpUtils.1
            @Override // p007cj.mobile.listener.CJInitListener
            public void initFailed(String str2) {
            }

            @Override // p007cj.mobile.listener.CJInitListener
            public void initSuccess() {
            }
        });
    }
}

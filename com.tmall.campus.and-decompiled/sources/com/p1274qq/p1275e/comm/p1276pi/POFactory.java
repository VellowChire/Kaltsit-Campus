package com.p1274qq.p1275e.comm.p1276pi;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerView;
import com.p1274qq.p1275e.ads.dfa.GDTAppDialogClickListener;
import com.p1274qq.p1275e.ads.dfa.IGDTApkListener;
import com.p1274qq.p1275e.ads.hybrid.HybridADListener;
import com.p1274qq.p1275e.ads.hybrid.HybridADSetting;
import com.p1274qq.p1275e.ads.nativ.ADSize;
import com.p1274qq.p1275e.comm.adevent.ADListener;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public interface POFactory extends InnerPOFactory {
    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ SVSD getAPKDownloadServiceDelegate(Service service);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ ACTD getActivityDelegate(String str, Activity activity);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ String getBuyerId(Map map);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ DFA getGDTApkDelegate(IGDTApkListener iGDTApkListener);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ HADI getHybridAD(HybridADSetting hybridADSetting, HybridADListener hybridADListener);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ IAFD getImmersiveADFlowDelegate(Context context, String str, String str2, String str3, ADListener aDListener, Map map);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ NUADI getNativeAdManagerDelegate(Context context, String str, String str2, String str3, ADListener aDListener);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ NEADI getNativeExpressADDelegate(Context context, ADSize aDSize, String str, String str2, String str3, ADListener aDListener);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ NSPVI getNativeSplashAdView(Context context, String str, String str2, String str3);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ RVADI getRewardVideoADDelegate(Context context, String str, String str2, String str3, ADListener aDListener);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ String getSDKInfo(String str);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ UBVI getUnifiedBannerViewDelegate(UnifiedBannerView unifiedBannerView, Activity activity, String str, String str2, String str3, ADListener aDListener);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ UIADI getUnifiedInterstitialADDelegate(Activity activity, String str, String str2, String str3, ADListener aDListener);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ int showOpenOrInstallAppDialog(GDTAppDialogClickListener gDTAppDialogClickListener);

    @Override // com.p1274qq.p1275e.comm.p1276pi.InnerPOFactory
    /* synthetic */ void start(JSONObject jSONObject);
}

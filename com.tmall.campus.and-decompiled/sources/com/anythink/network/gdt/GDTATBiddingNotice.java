package com.anythink.network.gdt;

import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.p1274qq.p1275e.ads.banner2.UnifiedBannerView;
import com.p1274qq.p1275e.ads.interstitial2.UnifiedInterstitialAD;
import com.p1274qq.p1275e.ads.rewardvideo.RewardVideoAD;
import com.p1274qq.p1275e.ads.splash.SplashAD;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATBiddingNotice implements ATBiddingNotice {

    /* JADX INFO: renamed from: a */
    Object f19358a;

    public GDTATBiddingNotice(Object obj) {
        this.f19358a = obj;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public ATAdConst.CURRENCY getNoticePriceCurrency() {
        return ATAdConst.CURRENCY.RMB_CENT;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidDisplay(boolean z, double d) {
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidLoss(String str, double d, Map<String, Object> map) {
        int i;
        Object obj;
        int i2 = 4;
        HashMap map2 = new HashMap(4);
        str.hashCode();
        switch (str) {
            case "2":
                i = 2;
                break;
            case "102":
            case "103":
            case "104":
                i = 1;
                break;
            default:
                i = 10001;
                break;
        }
        map2.put("winPrice", Integer.valueOf((int) Math.round(d)));
        map2.put("lossReason", Integer.valueOf(i));
        try {
            int intFromMap = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID, -1);
            if (intFromMap == 1) {
                i2 = 1;
            } else if (intFromMap != 2) {
                i2 = intFromMap != 3 ? intFromMap != 4 ? intFromMap : 2 : 3;
            }
            if (i2 != -1) {
                map2.put("adnId", Integer.valueOf(i2));
            }
        } catch (Throwable unused) {
        }
        if (ATSDK.isNetworkLogDebug()) {
            StringBuilder sb = new StringBuilder();
            Object obj2 = this.f19358a;
            sb.append(obj2 != null ? obj2.toString() : "");
            sb.append(": notifyBidLoss lossCode:");
            sb.append(str);
            sb.append(",lossReason:");
            sb.append(i);
            sb.append("\n");
            sb.append(map2.toString());
            Log.i("GDTATBiddingNotice", sb.toString());
        }
        try {
            Object obj3 = this.f19358a;
            if (obj3 instanceof RewardVideoAD) {
                ((RewardVideoAD) obj3).sendLossNotification(map2);
                return;
            }
        } catch (Throwable unused2) {
        }
        try {
            Object obj4 = this.f19358a;
            if (obj4 instanceof UnifiedInterstitialAD) {
                ((UnifiedInterstitialAD) obj4).sendLossNotification(map2);
                return;
            }
        } catch (Throwable unused3) {
        }
        try {
            Object obj5 = this.f19358a;
            if (obj5 instanceof SplashAD) {
                ((SplashAD) obj5).sendLossNotification(map2);
                return;
            }
        } catch (Throwable unused4) {
        }
        try {
            Object obj6 = this.f19358a;
            if (obj6 instanceof UnifiedBannerView) {
                ((UnifiedBannerView) obj6).sendLossNotification(map2);
                return;
            }
        } catch (Throwable unused5) {
        }
        try {
            obj = this.f19358a;
        } catch (Throwable unused6) {
        }
        if (obj instanceof GDTATNativeExpressAd) {
            ((GDTATNativeExpressAd) obj).f19416b.sendLossNotification(map2);
            return;
        }
        if (obj instanceof GDTATNativePatchAd) {
            ((GDTATNativePatchAd) obj).f19400c.sendLossNotification(map2);
            return;
        }
        if (obj instanceof GDTATNativeAd) {
            ((GDTATNativeAd) obj).f19400c.sendLossNotification(map2);
            return;
        }
        this.f19358a = null;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidWin(double d, double d2, Map<String, Object> map) {
        Object obj;
        HashMap map2 = new HashMap(4);
        map2.put("highestLossPrice", Integer.valueOf((int) Math.round(d2)));
        try {
            Object obj2 = this.f19358a;
            if (obj2 instanceof RewardVideoAD) {
                RewardVideoAD rewardVideoAD = (RewardVideoAD) obj2;
                map2.put("expectCostPrice", Integer.valueOf(rewardVideoAD.getECPM()));
                if (ATSDK.isNetworkLogDebug()) {
                    StringBuilder sb = new StringBuilder();
                    Object obj3 = this.f19358a;
                    sb.append(obj3 != null ? obj3.toString() : "");
                    sb.append(": notifyBidWin: ");
                    sb.append(map2.toString());
                    Log.i("GDTATBiddingNotice", sb.toString());
                }
                rewardVideoAD.sendWinNotification(map2);
                return;
            }
        } catch (Throwable unused) {
        }
        try {
            Object obj4 = this.f19358a;
            if (obj4 instanceof UnifiedInterstitialAD) {
                UnifiedInterstitialAD unifiedInterstitialAD = (UnifiedInterstitialAD) obj4;
                map2.put("expectCostPrice", Integer.valueOf(unifiedInterstitialAD.getECPM()));
                if (ATSDK.isNetworkLogDebug()) {
                    StringBuilder sb2 = new StringBuilder();
                    Object obj5 = this.f19358a;
                    sb2.append(obj5 != null ? obj5.toString() : "");
                    sb2.append(": notifyBidWin: ");
                    sb2.append(map2.toString());
                    Log.i("GDTATBiddingNotice", sb2.toString());
                }
                unifiedInterstitialAD.sendWinNotification(map2);
                return;
            }
        } catch (Throwable unused2) {
        }
        try {
            Object obj6 = this.f19358a;
            if (obj6 instanceof SplashAD) {
                SplashAD splashAD = (SplashAD) obj6;
                map2.put("expectCostPrice", Integer.valueOf(splashAD.getECPM()));
                if (ATSDK.isNetworkLogDebug()) {
                    StringBuilder sb3 = new StringBuilder();
                    Object obj7 = this.f19358a;
                    sb3.append(obj7 != null ? obj7.toString() : "");
                    sb3.append(": notifyBidWin: ");
                    sb3.append(map2.toString());
                    Log.i("GDTATBiddingNotice", sb3.toString());
                }
                splashAD.sendWinNotification(map2);
                return;
            }
        } catch (Throwable unused3) {
        }
        try {
            Object obj8 = this.f19358a;
            if (obj8 instanceof UnifiedBannerView) {
                UnifiedBannerView unifiedBannerView = (UnifiedBannerView) obj8;
                map2.put("expectCostPrice", Integer.valueOf(unifiedBannerView.getECPM()));
                if (ATSDK.isNetworkLogDebug()) {
                    StringBuilder sb4 = new StringBuilder();
                    Object obj9 = this.f19358a;
                    sb4.append(obj9 != null ? obj9.toString() : "");
                    sb4.append(": notifyBidWin: ");
                    sb4.append(map2.toString());
                    Log.i("GDTATBiddingNotice", sb4.toString());
                }
                unifiedBannerView.sendWinNotification(map2);
                return;
            }
        } catch (Throwable unused4) {
        }
        try {
            obj = this.f19358a;
        } catch (Throwable unused5) {
        }
        if (obj instanceof GDTATNativeExpressAd) {
            GDTATNativeExpressAd gDTATNativeExpressAd = (GDTATNativeExpressAd) obj;
            map2.put("expectCostPrice", Integer.valueOf(gDTATNativeExpressAd.f19416b.getECPM()));
            if (ATSDK.isNetworkLogDebug()) {
                StringBuilder sb5 = new StringBuilder();
                Object obj10 = this.f19358a;
                sb5.append(obj10 != null ? obj10.toString() : "");
                sb5.append(": notifyBidWin: ");
                sb5.append(map2.toString());
                Log.i("GDTATBiddingNotice", sb5.toString());
            }
            gDTATNativeExpressAd.f19416b.sendWinNotification(map2);
            return;
        }
        if (obj instanceof GDTATNativePatchAd) {
            GDTATNativePatchAd gDTATNativePatchAd = (GDTATNativePatchAd) obj;
            map2.put("expectCostPrice", Integer.valueOf(gDTATNativePatchAd.f19400c.getECPM()));
            if (ATSDK.isNetworkLogDebug()) {
                StringBuilder sb6 = new StringBuilder();
                Object obj11 = this.f19358a;
                sb6.append(obj11 != null ? obj11.toString() : "");
                sb6.append(": notifyBidWin: ");
                sb6.append(map2.toString());
                Log.i("GDTATBiddingNotice", sb6.toString());
            }
            gDTATNativePatchAd.f19400c.sendWinNotification(map2);
            return;
        }
        if (obj instanceof GDTATNativeAd) {
            GDTATNativeAd gDTATNativeAd = (GDTATNativeAd) obj;
            map2.put("expectCostPrice", Integer.valueOf(gDTATNativeAd.f19400c.getECPM()));
            if (ATSDK.isNetworkLogDebug()) {
                StringBuilder sb7 = new StringBuilder();
                Object obj12 = this.f19358a;
                sb7.append(obj12 != null ? obj12.toString() : "");
                sb7.append(": notifyBidWin: ");
                sb7.append(map2.toString());
                Log.i("GDTATBiddingNotice", sb7.toString());
            }
            gDTATNativeAd.f19400c.sendWinNotification(map2);
            return;
        }
        this.f19358a = null;
    }
}

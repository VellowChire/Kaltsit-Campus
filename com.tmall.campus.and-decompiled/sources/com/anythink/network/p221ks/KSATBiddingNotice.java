package com.anythink.network.p221ks;

import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.api.KsDrawAd;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsNativeAd;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATBiddingNotice implements ATBiddingNotice {

    /* JADX INFO: renamed from: a */
    Object f19506a;

    public KSATBiddingNotice(Object obj) {
        this.f19506a = obj;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public ATAdConst.CURRENCY getNoticePriceCurrency() {
        return ATAdConst.CURRENCY.RMB_CENT;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidDisplay(boolean z, double d) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.anythink.core.api.ATBiddingNotice
    public synchronized void notifyBidLoss(String str, double d, Map<String, Object> map) {
        try {
            byte b = -1;
            int intFromMap = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID, -1);
            int i = 3;
            int i2 = (intFromMap == 1 || intFromMap == 2) ? 1 : (intFromMap == 3 || intFromMap == 4) ? 2 : 3;
            String str2 = "other";
            int intFromMap2 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_EXTRA_NW_FIRM_ID, 0);
            if (intFromMap2 > 0) {
                if (intFromMap2 == 15) {
                    str2 = "chuanshanjia";
                } else if (intFromMap2 == 22) {
                    str2 = "baidu";
                }
            }
            int iRound = (int) Math.round(d);
            AdExposureFailedReason adExposureFailedReason = new AdExposureFailedReason();
            adExposureFailedReason.winEcpm = iRound;
            adExposureFailedReason.adnType = i2;
            adExposureFailedReason.adnName = str2;
            int iHashCode = str.hashCode();
            if (iHashCode != 50) {
                if (iHashCode != 53) {
                    switch (iHashCode) {
                        case 48627:
                            if (str.equals("102")) {
                                b = 1;
                            }
                            break;
                        case 48628:
                            if (str.equals("103")) {
                                b = 2;
                            }
                            break;
                        case 48629:
                            if (str.equals("104")) {
                                b = 0;
                            }
                            break;
                    }
                } else if (str.equals("5")) {
                    b = 3;
                }
            } else if (str.equals("2")) {
                b = 4;
            }
            if (b == 0) {
                i = 1;
            } else if (b == 1 || b == 2) {
                i = 2;
            } else if (b != 3) {
                i = 0;
            }
            String stringFromMap = "";
            String stringFromMap2 = "";
            Object obj = map.get(ATBiddingNotice.ADN_EXTRA_NATIVE_MATERIAL_INFO);
            if (obj != null) {
                try {
                    stringFromMap = ATInitMediation.getStringFromMap((Map) obj, "native_material_tittle", "");
                    stringFromMap2 = ATInitMediation.getStringFromMap((Map) obj, "native_material_publisher_name", "");
                } catch (Throwable unused) {
                }
            }
            adExposureFailedReason.adTitle = stringFromMap;
            adExposureFailedReason.adUserName = stringFromMap2;
            String stringFromMap3 = ATInitMediation.getStringFromMap(map, ATBiddingNotice.ADN_REQUEST_ID, "");
            adExposureFailedReason.adRequestId = stringFromMap3;
            int intFromMap3 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_REQUEST_IS_SHOW, 2);
            adExposureFailedReason.isShow = intFromMap3;
            int intFromMap4 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_REQUEST_IS_CLICK, 2);
            adExposureFailedReason.isClick = intFromMap4;
            if (ATSDK.isNetworkLogDebug()) {
                StringBuilder sb = new StringBuilder();
                Object obj2 = this.f19506a;
                sb.append(obj2 != null ? obj2.getClass().getSimpleName() : "");
                sb.append(": notifyBidLoss lossCode: ");
                sb.append(str);
                sb.append(", winPrice: ");
                sb.append(iRound);
                sb.append(", lossReason: ");
                sb.append(i);
                sb.append(", adnType: ");
                sb.append(i2);
                sb.append(", adnName: ");
                sb.append(str2);
                sb.append(", adTitle: ");
                sb.append(stringFromMap);
                sb.append(", adUserName: ");
                sb.append(stringFromMap2);
                sb.append(", adRequestId: ");
                sb.append(stringFromMap3);
                sb.append(", isShow: ");
                sb.append(intFromMap3);
                sb.append(", isClick: ");
                sb.append(intFromMap4);
                Log.i("KSATBiddingNotice", sb.toString());
            }
            try {
                Object obj3 = this.f19506a;
                if (obj3 instanceof KsRewardVideoAd) {
                    ((KsRewardVideoAd) obj3).reportAdExposureFailed(i, adExposureFailedReason);
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                Object obj4 = this.f19506a;
                if (obj4 instanceof KsInterstitialAd) {
                    ((KsInterstitialAd) obj4).reportAdExposureFailed(i, adExposureFailedReason);
                    return;
                }
            } catch (Throwable unused3) {
            }
            try {
                Object obj5 = this.f19506a;
                if (obj5 instanceof KsFullScreenVideoAd) {
                    ((KsFullScreenVideoAd) obj5).reportAdExposureFailed(i, adExposureFailedReason);
                    return;
                }
            } catch (Throwable unused4) {
            }
            try {
                Object obj6 = this.f19506a;
                if (obj6 instanceof KsDrawAd) {
                    ((KsDrawAd) obj6).reportAdExposureFailed(i, adExposureFailedReason);
                    return;
                }
            } catch (Throwable unused5) {
            }
            try {
                Object obj7 = this.f19506a;
                if (obj7 instanceof KsFeedAd) {
                    ((KsFeedAd) obj7).reportAdExposureFailed(i, adExposureFailedReason);
                    return;
                }
            } catch (Throwable unused6) {
            }
            try {
                Object obj8 = this.f19506a;
                if (obj8 instanceof KsNativeAd) {
                    ((KsNativeAd) obj8).reportAdExposureFailed(i, adExposureFailedReason);
                    return;
                }
            } catch (Throwable unused7) {
            }
            try {
                Object obj9 = this.f19506a;
                if (obj9 instanceof KsSplashScreenAd) {
                    ((KsSplashScreenAd) obj9).reportAdExposureFailed(i, adExposureFailedReason);
                    return;
                }
            } catch (Throwable unused8) {
            }
            try {
                Object obj10 = this.f19506a;
                if (obj10 instanceof KsBannerAd) {
                    ((KsBannerAd) obj10).reportAdExposureFailed(i, adExposureFailedReason);
                    return;
                }
            } catch (Throwable unused9) {
            }
            this.f19506a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public synchronized void notifyBidWin(double d, double d2, Map<String, Object> map) {
        try {
            int iRound = (int) Math.round(d);
            int iRound2 = (int) Math.round(d2);
            if (ATSDK.isNetworkLogDebug()) {
                StringBuilder sb = new StringBuilder();
                Object obj = this.f19506a;
                sb.append(obj != null ? obj.getClass().getSimpleName() : "");
                sb.append(": notifyBidWin : win price: ");
                sb.append(iRound);
                sb.append(", second price:");
                sb.append(iRound2);
                Log.i("KSATBiddingNotice", sb.toString());
            }
            try {
                if (this.f19506a instanceof KsRewardVideoAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("KSATBiddingNotice", "Origin price:" + ((KsRewardVideoAd) this.f19506a).getECPM());
                    }
                    ((KsRewardVideoAd) this.f19506a).setBidEcpm(iRound, iRound2);
                    return;
                }
            } catch (Throwable unused) {
            }
            try {
                if (this.f19506a instanceof KsInterstitialAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("KSATBiddingNotice", "Origin price:" + ((KsInterstitialAd) this.f19506a).getECPM());
                    }
                    ((KsInterstitialAd) this.f19506a).setBidEcpm(iRound, iRound2);
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                if (this.f19506a instanceof KsFullScreenVideoAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("KSATBiddingNotice", "Origin price:" + ((KsFullScreenVideoAd) this.f19506a).getECPM());
                    }
                    ((KsFullScreenVideoAd) this.f19506a).setBidEcpm(iRound, iRound2);
                    return;
                }
            } catch (Throwable unused3) {
            }
            try {
                if (this.f19506a instanceof KsDrawAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("KSATBiddingNotice", "Origin price:" + ((KsDrawAd) this.f19506a).getECPM());
                    }
                    ((KsDrawAd) this.f19506a).setBidEcpm(iRound, iRound2);
                    return;
                }
            } catch (Throwable unused4) {
            }
            try {
                if (this.f19506a instanceof KsFeedAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("KSATBiddingNotice", "Origin price:" + ((KsFeedAd) this.f19506a).getECPM());
                    }
                    ((KsFeedAd) this.f19506a).setBidEcpm(iRound, iRound2);
                    return;
                }
            } catch (Throwable unused5) {
            }
            try {
                if (this.f19506a instanceof KsNativeAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("KSATBiddingNotice", "Origin price:" + ((KsNativeAd) this.f19506a).getECPM());
                    }
                    ((KsNativeAd) this.f19506a).setBidEcpm(iRound, iRound2);
                    return;
                }
            } catch (Throwable unused6) {
            }
            try {
                if (this.f19506a instanceof KsSplashScreenAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("KSATBiddingNotice", "Origin price:" + ((KsSplashScreenAd) this.f19506a).getECPM());
                    }
                    ((KsSplashScreenAd) this.f19506a).setBidEcpm(iRound, iRound2);
                    return;
                }
            } catch (Throwable unused7) {
            }
            try {
                if (this.f19506a instanceof KsBannerAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("KSATBiddingNotice", "Origin price:" + ((KsBannerAd) this.f19506a).getECPM());
                    }
                    ((KsBannerAd) this.f19506a).setBidEcpm(iRound, iRound2);
                    return;
                }
            } catch (Throwable unused8) {
            }
            this.f19506a = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}

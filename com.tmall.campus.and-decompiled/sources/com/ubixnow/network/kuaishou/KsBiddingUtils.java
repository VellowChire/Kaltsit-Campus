package com.ubixnow.network.kuaishou;

import android.text.TextUtils;
import com.kwad.sdk.api.KsFeedAd;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.api.KsRewardVideoAd;
import com.kwad.sdk.api.KsSplashScreenAd;
import com.kwad.sdk.api.model.AdExposureFailedReason;
import com.kwad.sdk.api.model.AdnName;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.ooooo.oOO00O;

/* JADX INFO: loaded from: classes8.dex */
public class KsBiddingUtils {
    private static String OooO00o = "----KsBiddingUtils";

    private static void OooO00o(o00O00 o00o00, AdExposureFailedReason adExposureFailedReason) {
        try {
            if (!TextUtils.isEmpty(o00o00.OooO0OO)) {
                adExposureFailedReason.setAdRequestId(o00o00.OooO0OO);
            }
            o00O00o0 o00o00o0 = o00o00.OooO0Oo.OooO0OO;
            if (o00o00o0 != null) {
                if (!TextUtils.isEmpty(o00o00o0.OooO00o)) {
                    adExposureFailedReason.setAdTitle(o00o00o0.OooO00o);
                }
                if (TextUtils.isEmpty(o00o00o0.OooO0O0)) {
                    return;
                }
                adExposureFailedReason.setAdUserName(o00o00o0.OooO0O0);
            }
        } catch (Throwable unused) {
        }
    }

    public static AdExposureFailedReason getFailInfo(o00O00 o00o00) {
        AdExposureFailedReason adExposureFailedReason = new AdExposureFailedReason();
        try {
            OooO00o(o00o00, adExposureFailedReason);
            if (o00o00.OooO00o) {
                adExposureFailedReason.winEcpm = (int) o00o00.OooO0O0;
                adExposureFailedReason.adnType = 2;
                adExposureFailedReason.adnName = "other";
            } else {
                oOO00O ooo00o = o00o00.OooO0Oo;
                adExposureFailedReason.winEcpm = (int) ooo00o.OooO00o;
                int i = ooo00o.OooO0O0;
                if (i == 1) {
                    adExposureFailedReason.adnType = 2;
                    adExposureFailedReason.adnName = "chuanshanjia";
                } else if (i == 2) {
                    adExposureFailedReason.adnType = 2;
                    adExposureFailedReason.adnName = AdnName.GUANGDIANTONG;
                } else if (i == 3) {
                    adExposureFailedReason.adnType = 1;
                } else if (i == 5) {
                    adExposureFailedReason.adnType = 3;
                } else if (i != 6) {
                    adExposureFailedReason.adnType = 2;
                    adExposureFailedReason.adnName = "other";
                } else {
                    adExposureFailedReason.adnType = 2;
                    adExposureFailedReason.adnName = "baidu";
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        return adExposureFailedReason;
    }

    public static long getFirstPrice(o00O00 o00o00) {
        if (o00o00 != null) {
            long j = o00o00.OooO0Oo.OooO00o;
            if (j > 0) {
                return j;
            }
        }
        return 0L;
    }

    public static void notifyClick(String str, AdExposureFailedReason adExposureFailedReason, Object obj) {
        if (adExposureFailedReason == null || obj == null) {
            return;
        }
        try {
            if (adExposureFailedReason.isClick == 0) {
                adExposureFailedReason.setIsClick(1);
                if (obj instanceof KsSplashScreenAd) {
                    ((KsSplashScreenAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                } else if (obj instanceof KsInterstitialAd) {
                    ((KsInterstitialAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                } else if (obj instanceof KsRewardVideoAd) {
                    ((KsRewardVideoAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                } else if (obj instanceof com.kwad.sdk.api.KsNativeAd) {
                    ((com.kwad.sdk.api.KsNativeAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                } else if (obj instanceof KsFeedAd) {
                    ((KsFeedAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                }
                OooO00o(str, 2, "click", adExposureFailedReason);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    public static AdExposureFailedReason notifyLoss(String str, o00O00 o00o00, Object obj) {
        if (obj == null || o00o00 == null) {
            return null;
        }
        try {
            int i = o00o00.OooO00o ? 1 : 2;
            AdExposureFailedReason failInfo = getFailInfo(o00o00);
            if (obj instanceof KsSplashScreenAd) {
                ((KsSplashScreenAd) obj).reportAdExposureFailed(i, failInfo);
            } else if (obj instanceof KsInterstitialAd) {
                ((KsInterstitialAd) obj).reportAdExposureFailed(i, failInfo);
            } else if (obj instanceof KsRewardVideoAd) {
                ((KsRewardVideoAd) obj).reportAdExposureFailed(i, failInfo);
            } else if (obj instanceof com.kwad.sdk.api.KsNativeAd) {
                ((com.kwad.sdk.api.KsNativeAd) obj).reportAdExposureFailed(i, failInfo);
            } else if (obj instanceof KsFeedAd) {
                ((KsFeedAd) obj).reportAdExposureFailed(i, failInfo);
            }
            OooO00o(str, i, "loss", failInfo);
            return failInfo;
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
            return null;
        }
    }

    public static void notifyShow(String str, AdExposureFailedReason adExposureFailedReason, Object obj) {
        if (adExposureFailedReason == null || obj == null) {
            return;
        }
        try {
            if (adExposureFailedReason.isShow == 0) {
                adExposureFailedReason.setIsShow(1);
                if (obj instanceof KsSplashScreenAd) {
                    ((KsSplashScreenAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                } else if (obj instanceof KsInterstitialAd) {
                    ((KsInterstitialAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                } else if (obj instanceof KsRewardVideoAd) {
                    ((KsRewardVideoAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                } else if (obj instanceof com.kwad.sdk.api.KsNativeAd) {
                    ((com.kwad.sdk.api.KsNativeAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                } else if (obj instanceof KsFeedAd) {
                    ((KsFeedAd) obj).reportAdExposureFailed(2, adExposureFailedReason);
                }
                OooO00o(str, 2, "show", adExposureFailedReason);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    public static void notifyWin(o00O00 o00o00, Object obj) {
        try {
            long firstPrice = getFirstPrice(o00o00);
            oO00o00O.OooO0OO(OooO00o, "快手成功价格回传价格：" + firstPrice);
            if (obj instanceof KsSplashScreenAd) {
                ((KsSplashScreenAd) obj).setBidEcpm(firstPrice, firstPrice);
            } else if (obj instanceof KsInterstitialAd) {
                ((KsInterstitialAd) obj).setBidEcpm(firstPrice, firstPrice);
            } else if (obj instanceof KsRewardVideoAd) {
                ((KsRewardVideoAd) obj).setBidEcpm(firstPrice, firstPrice);
            } else if (obj instanceof com.kwad.sdk.api.KsNativeAd) {
                ((com.kwad.sdk.api.KsNativeAd) obj).setBidEcpm(firstPrice, firstPrice);
            } else if (obj instanceof KsFeedAd) {
                ((KsFeedAd) obj).setBidEcpm(firstPrice, firstPrice);
            }
        } catch (Throwable th) {
            oO00o00O.OooO00o(th);
        }
    }

    private static void OooO00o(String str, int i, String str2, AdExposureFailedReason adExposureFailedReason) {
        if (!oO00o00O.OooO00o || adExposureFailedReason == null) {
            return;
        }
        try {
            oO00o00O.OooO0OO(OooO00o, "竞价回传_notify: ads_slot_id='" + str + DinamicTokenizer.TokenSQ + ", event='" + str2 + DinamicTokenizer.TokenSQ + ", FailureCode='" + i + DinamicTokenizer.TokenSQ + ", adnName='" + adExposureFailedReason.adnName + DinamicTokenizer.TokenSQ + ", adnType='" + adExposureFailedReason.adnType + DinamicTokenizer.TokenSQ + ", winEcpm=" + adExposureFailedReason.winEcpm + ", adTitle='" + adExposureFailedReason.adTitle + DinamicTokenizer.TokenSQ + ", adUserName='" + adExposureFailedReason.adUserName + DinamicTokenizer.TokenSQ + ", adRequestId='" + adExposureFailedReason.adRequestId + DinamicTokenizer.TokenSQ + ", isShow=" + adExposureFailedReason.isShow + ", isClick=" + adExposureFailedReason.isClick);
        } catch (Throwable th) {
            oO00o00O.OooO0OO(OooO00o, "竞价回传_notify: ads_slot_id='" + str + DinamicTokenizer.TokenSQ + ", event='" + str2 + DinamicTokenizer.TokenSQ + ", FailureCode='" + i + DinamicTokenizer.TokenSQ + ", adnName='" + adExposureFailedReason.adnName + DinamicTokenizer.TokenSQ + ", adnType='" + adExposureFailedReason.adnType + DinamicTokenizer.TokenSQ + ", winEcpm=" + adExposureFailedReason.winEcpm + DinamicTokenizer.TokenSQ + ", Throwable=" + th);
        }
    }
}

package com.anythink.network.meishu;

import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.meishu.sdk.core.p1175ad.banner.IBannerAd;
import com.meishu.sdk.core.p1175ad.draw.IDrawAd;
import com.meishu.sdk.core.p1175ad.interstitial.InterstitialAd;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData;
import com.meishu.sdk.core.p1175ad.reward.RewardVideoAd;
import com.meishu.sdk.core.p1175ad.splash.ISplashAd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class MsATBiddingNotice implements ATBiddingNotice {

    /* JADX INFO: renamed from: a */
    Object f19716a;

    public MsATBiddingNotice(Object obj) {
        this.f19716a = obj;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public ATAdConst.CURRENCY getNoticePriceCurrency() {
        return ATAdConst.CURRENCY.RMB_CENT;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidDisplay(boolean z, double d) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    @Override // com.anythink.core.api.ATBiddingNotice
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void notifyBidLoss(String str, double d, Map<String, Object> map) {
        try {
            HashMap map2 = new HashMap();
            int iRound = (int) Math.round(d);
            map2.put("winPrice", Integer.valueOf(iRound));
            byte b = -1;
            int intFromMap = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID, -1);
            int i = 1;
            int i2 = intFromMap != 1 ? intFromMap != 2 ? intFromMap != 3 ? 2 : 3 : 4 : 1;
            map2.put("adnId", Integer.valueOf(i2));
            str.hashCode();
            int iHashCode = str.hashCode();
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
                            b = 3;
                        }
                        break;
                }
            } else if (str.equals("5")) {
                b = 0;
            }
            if (b == 0) {
                i = 101;
            } else if (b != 1 && b != 2) {
                if (b != 3) {
                    i = 10001;
                }
            }
            map2.put("lossReason", Integer.valueOf(i));
            if (ATSDK.isNetworkLogDebug()) {
                StringBuilder sb = new StringBuilder();
                Object obj = this.f19716a;
                sb.append(obj != null ? obj.getClass().getSimpleName() : "");
                sb.append(": notifyBidLoss winPrice: ");
                sb.append(iRound);
                sb.append(", lossReason: ");
                sb.append(i);
                sb.append(", adnType: ");
                sb.append(i2);
                Log.i("MsATBiddingNotice", sb.toString());
            }
            try {
                if (this.f19716a instanceof ISplashAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((ISplashAd) this.f19716a).getData().getEcpm());
                    }
                    ((ISplashAd) this.f19716a).sendLossNotification(map2);
                    return;
                }
            } catch (Throwable unused) {
            }
            try {
                if (this.f19716a instanceof RewardVideoAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((RewardVideoAd) this.f19716a).getData().getEcpm());
                    }
                    ((RewardVideoAd) this.f19716a).sendLossNotification(map2);
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                if (this.f19716a instanceof InterstitialAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((InterstitialAd) this.f19716a).getData().getEcpm());
                    }
                    ((InterstitialAd) this.f19716a).sendLossNotification(map2);
                    return;
                }
            } catch (Throwable unused3) {
            }
            try {
                if (this.f19716a instanceof IBannerAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((IBannerAd) this.f19716a).getData().getEcpm());
                    }
                    ((IBannerAd) this.f19716a).sendLossNotification(map2);
                    return;
                }
            } catch (Throwable unused4) {
            }
            try {
                if (this.f19716a instanceof RecyclerAdData) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((RecyclerAdData) this.f19716a).getData().getEcpm());
                    }
                    ((RecyclerAdData) this.f19716a).sendLossNotification(map2);
                    return;
                }
            } catch (Throwable unused5) {
            }
            try {
                if (this.f19716a instanceof IDrawAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((IDrawAd) this.f19716a).getData().getEcpm());
                    }
                    ((IDrawAd) this.f19716a).sendLossNotification(map2);
                    return;
                }
            } catch (Throwable unused6) {
            }
            this.f19716a = null;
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
                Object obj = this.f19716a;
                sb.append(obj != null ? obj.getClass().getSimpleName() : "");
                sb.append(": notifyBidWin : win price: ");
                sb.append(iRound);
                sb.append(", second price:");
                sb.append(iRound2);
                Log.i("MsATBiddingNotice", sb.toString());
            }
            HashMap map2 = new HashMap();
            map2.put("expectCostPrice", Integer.valueOf(iRound));
            map2.put("highestLossPrice", Integer.valueOf(iRound2));
            try {
                if (this.f19716a instanceof ISplashAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((ISplashAd) this.f19716a).getData().getEcpm());
                    }
                    ((ISplashAd) this.f19716a).sendWinNotification(map2);
                    return;
                }
            } catch (Throwable unused) {
            }
            try {
                if (this.f19716a instanceof RewardVideoAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((RewardVideoAd) this.f19716a).getData().getEcpm());
                    }
                    ((RewardVideoAd) this.f19716a).sendWinNotification(map2);
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                if (this.f19716a instanceof InterstitialAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((InterstitialAd) this.f19716a).getData().getEcpm());
                    }
                    ((InterstitialAd) this.f19716a).sendWinNotification(map2);
                    return;
                }
            } catch (Throwable unused3) {
            }
            try {
                if (this.f19716a instanceof IBannerAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((IBannerAd) this.f19716a).getData().getEcpm());
                    }
                    ((IBannerAd) this.f19716a).sendWinNotification(map2);
                    return;
                }
            } catch (Throwable unused4) {
            }
            try {
                if (this.f19716a instanceof RecyclerAdData) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((RecyclerAdData) this.f19716a).getData().getEcpm());
                    }
                    ((RecyclerAdData) this.f19716a).sendWinNotification(map2);
                    return;
                }
            } catch (Throwable unused5) {
            }
            try {
                if (this.f19716a instanceof IDrawAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i("MsATBiddingNotice", "Origin price:" + ((IDrawAd) this.f19716a).getData().getEcpm());
                    }
                    ((IDrawAd) this.f19716a).sendWinNotification(map2);
                    return;
                }
            } catch (Throwable unused6) {
            }
            this.f19716a = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}

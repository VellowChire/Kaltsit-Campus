package com.anythink.network.beizi;

import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.beizi.fusion.BeiZiBiddingConstant;
import com.beizi.fusion.InterstitialAd;
import com.beizi.fusion.NativeAd;
import com.beizi.fusion.NativeUnifiedAd;
import com.beizi.fusion.RewardedVideoAd;
import com.beizi.fusion.SplashAd;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BzATBiddingNotice implements ATBiddingNotice {

    /* JADX INFO: renamed from: a */
    private String f19248a = BzATBiddingNotice.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    Object f19249b;

    public BzATBiddingNotice(Object obj) {
        this.f19249b = obj;
    }

    /* JADX INFO: renamed from: a */
    private String m16128a(int i) {
        return i != 15 ? i != 22 ? i != 28 ? i != 39 ? i != 46 ? i != 72 ? i != 74 ? i != 95 ? "9999" : BeiZiBiddingConstant.Adn.ADN_BZ : BeiZiBiddingConstant.Adn.ADN_QM : BeiZiBiddingConstant.Adn.ADN_JD : BeiZiBiddingConstant.Adn.ADN_GM : BeiZiBiddingConstant.Adn.ADN_HW : BeiZiBiddingConstant.Adn.ADN_KS : BeiZiBiddingConstant.Adn.ADN_BD : BeiZiBiddingConstant.Adn.ADN_CSJ;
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
            HashMap map2 = new HashMap();
            int iRound = (int) Math.round(d);
            map2.put("winPrice", Integer.valueOf(iRound));
            int intFromMap = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID);
            String strM16128a = "9999";
            byte b = 0;
            int intFromMap2 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_EXTRA_NW_FIRM_ID, 0);
            if (intFromMap2 > 0) {
                strM16128a = m16128a(intFromMap2);
            } else if (intFromMap == 5) {
                strM16128a = BeiZiBiddingConstant.Adn.ADN_BZ;
            }
            map2.put("adnId", strM16128a);
            String str2 = BeiZiBiddingConstant.LossReason.OTHER;
            str.hashCode();
            int iHashCode = str.hashCode();
            if (iHashCode != 50) {
                if (iHashCode != 53) {
                    switch (iHashCode) {
                        case 48627:
                            if (str.equals("102")) {
                                b = 2;
                            }
                            break;
                        case 48628:
                            if (str.equals("103")) {
                                b = 3;
                            }
                            break;
                        case 48629:
                            if (str.equals("104")) {
                                b = 4;
                            }
                            break;
                        default:
                            break;
                    }
                } else {
                    b = !str.equals("5") ? (byte) -1 : (byte) 1;
                }
            } else if (!str.equals("2")) {
            }
            if (b == 0 || b == 1) {
                str2 = "2";
            } else if (b == 2 || b == 3 || b == 4) {
                str2 = "1";
            }
            map2.put("lossReason", str2);
            if (ATSDK.isNetworkLogDebug()) {
                String str3 = this.f19248a;
                StringBuilder sb = new StringBuilder();
                Object obj = this.f19249b;
                sb.append(obj != null ? obj.getClass().getSimpleName() : "");
                sb.append(": notifyBidLoss winPrice: ");
                sb.append(iRound);
                sb.append(", lossReason: ");
                sb.append(str2);
                sb.append(", adnType: ");
                sb.append(intFromMap);
                Log.i(str3, sb.toString());
            }
            try {
                if (this.f19249b instanceof SplashAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((SplashAd) this.f19249b).getECPM());
                    }
                    ((SplashAd) this.f19249b).sendLossNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused) {
            }
            try {
                if (this.f19249b instanceof RewardedVideoAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((RewardedVideoAd) this.f19249b).getECPM());
                    }
                    ((RewardedVideoAd) this.f19249b).sendLossNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                if (this.f19249b instanceof InterstitialAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((InterstitialAd) this.f19249b).getECPM());
                    }
                    ((InterstitialAd) this.f19249b).sendLossNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused3) {
            }
            try {
                if (this.f19249b instanceof NativeAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((NativeAd) this.f19249b).getECPM());
                    }
                    ((NativeAd) this.f19249b).sendLossNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused4) {
            }
            try {
                if (this.f19249b instanceof NativeUnifiedAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((NativeUnifiedAd) this.f19249b).getECPM());
                    }
                    ((NativeUnifiedAd) this.f19249b).sendLossNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused5) {
            }
            this.f19249b = null;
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
                String str = this.f19248a;
                StringBuilder sb = new StringBuilder();
                Object obj = this.f19249b;
                sb.append(obj != null ? obj.getClass().getSimpleName() : "");
                sb.append(": notifyBidWin : win price: ");
                sb.append(iRound);
                sb.append(", second price:");
                sb.append(iRound2);
                Log.i(str, sb.toString());
            }
            int intFromMap = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID);
            String strM16128a = "9999";
            int intFromMap2 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_EXTRA_NW_FIRM_ID, 0);
            if (intFromMap2 > 0) {
                strM16128a = m16128a(intFromMap2);
            } else if (intFromMap == 5) {
                strM16128a = BeiZiBiddingConstant.Adn.ADN_BZ;
            }
            HashMap map2 = new HashMap();
            map2.put("winPrice", String.valueOf(iRound));
            map2.put("highestLossPrice", String.valueOf(iRound2));
            map2.put("adnId", strM16128a);
            try {
                if (this.f19249b instanceof SplashAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((SplashAd) this.f19249b).getECPM());
                    }
                    ((SplashAd) this.f19249b).sendWinNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused) {
            }
            try {
                if (this.f19249b instanceof RewardedVideoAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((RewardedVideoAd) this.f19249b).getECPM());
                    }
                    ((RewardedVideoAd) this.f19249b).sendWinNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                if (this.f19249b instanceof InterstitialAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((InterstitialAd) this.f19249b).getECPM());
                    }
                    ((InterstitialAd) this.f19249b).sendWinNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused3) {
            }
            try {
                if (this.f19249b instanceof NativeAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((NativeAd) this.f19249b).getECPM());
                    }
                    ((NativeAd) this.f19249b).sendWinNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused4) {
            }
            try {
                if (this.f19249b instanceof NativeUnifiedAd) {
                    if (ATSDK.isNetworkLogDebug()) {
                        Log.i(this.f19248a, "Origin price:" + ((NativeUnifiedAd) this.f19249b).getECPM());
                    }
                    ((NativeUnifiedAd) this.f19249b).sendWinNotificationWithInfo(map2);
                    return;
                }
            } catch (Throwable unused5) {
            }
            this.f19249b = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}

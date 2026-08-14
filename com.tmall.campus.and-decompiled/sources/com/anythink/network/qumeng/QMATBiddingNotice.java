package com.anythink.network.qumeng;

import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.qumeng.advlib.core.IMultiAdObject;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class QMATBiddingNotice implements ATBiddingNotice {
    public static final String BAIDU = "baidu";
    public static final String BLACKLIST_FILTER = "102";
    public static final String COMPETE_FILTER = "103";
    public static final String CSJ = "toutiao";
    public static final String GDT = "gdt";
    public static final String JINGDONG = "jingdong";
    public static final String KUAISHOU = "kuaishou";
    public static final String OPPO = "oppo";
    public static final String OTHER = "other";
    public static final String PRICE_FILTER = "100";
    public static final String PRICE_LOW = "101";
    public static final String QUMENG = "qumeng";
    public static final String SIGMOB = "sigmob";
    public static final String TIMEOUT_FILTER = "104";
    public static final String VIVO = "vivo";
    public static final String XIAOMI = "xiaomi";

    /* JADX INFO: renamed from: ZS */
    public static final String f19937ZS = "zs";

    /* JADX INFO: renamed from: a */
    IMultiAdObject f19938a;

    public QMATBiddingNotice(IMultiAdObject iMultiAdObject) {
        this.f19938a = iMultiAdObject;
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
    public void notifyBidLoss(String str, double d, Map<String, Object> map) {
        byte b;
        if (this.f19938a != null) {
            int iHashCode = str.hashCode();
            String str2 = "104";
            if (iHashCode == 50) {
                b = str.equals("2") ? (byte) 1 : (byte) -1;
            } else if (iHashCode != 53) {
                switch (iHashCode) {
                    case 48627:
                        b = !str.equals("102") ? (byte) -1 : (byte) 3;
                        break;
                    case 48628:
                        b = !str.equals("103") ? (byte) -1 : (byte) 4;
                        break;
                    case 48629:
                        b = !str.equals("104") ? (byte) -1 : (byte) 2;
                        break;
                    default:
                        b = -1;
                        break;
                }
            } else {
                b = str.equals("5") ? (byte) 0 : (byte) -1;
            }
            if (b == 0) {
                str2 = "1001";
            } else if (b != 1) {
                str2 = "101";
            }
            int intFromMap = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID, -1);
            String str3 = (intFromMap == 1 || intFromMap == 2) ? "qumeng" : intFromMap != 3 ? "other" : "zs";
            int iRound = (int) Math.round(d);
            if (ATSDK.isNetworkLogDebug()) {
                Log.i("QMATBiddingNotice", "notifyBidLoss : win price: " + iRound + ", lossReason: " + str2 + ", winnerBidder: " + str3);
            }
            this.f19938a.lossNotice(iRound, str2, str3);
            this.f19938a = null;
        }
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidWin(double d, double d2, Map<String, Object> map) {
        if (this.f19938a != null) {
            int iRound = (int) Math.round(d2);
            if (ATSDK.isNetworkLogDebug()) {
                Log.i("QMATBiddingNotice", "notifyBidWin : second price: " + iRound);
            }
            this.f19938a.winNotice(iRound);
            this.f19938a = null;
        }
    }
}

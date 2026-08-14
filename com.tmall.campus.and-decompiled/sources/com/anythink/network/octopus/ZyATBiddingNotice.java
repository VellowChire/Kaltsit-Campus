package com.anythink.network.octopus;

import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.octopus.p1218ad.ADBidEvent;
import com.octopus.p1218ad.IBidding;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ZyATBiddingNotice implements ATBiddingNotice {

    /* JADX INFO: renamed from: b */
    private static final String f19860b = "ZyATBiddingNotice";

    /* JADX INFO: renamed from: a */
    private IBidding f19861a;

    public ZyATBiddingNotice(IBidding iBidding) {
        this.f19861a = iBidding;
    }

    /* JADX INFO: renamed from: a */
    private String m16693a(int i) {
        return i != 15 ? i != 22 ? i != 39 ? i != 49 ? i != 72 ? i != 74 ? i != 96 ? i != 28 ? i != 29 ? i != 79 ? i != 80 ? "OTHER" : "OPPO" : "VIVO" : ADBidEvent.SIGMOB : ADBidEvent.KUAISHOU : ADBidEvent.OCTOPUS : ADBidEvent.QUMENG : "JD" : "XIAOMI" : "HUAWEI" : "BAIDU" : "CSJ";
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public ATAdConst.CURRENCY getNoticePriceCurrency() {
        return ATAdConst.CURRENCY.RMB_CENT;
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public void notifyBidDisplay(boolean z, double d) {
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091 A[Catch: all -> 0x0020, TryCatch #1 {all -> 0x0020, blocks: (B:3:0x0001, B:5:0x000c, B:7:0x0017, B:11:0x0025, B:12:0x0037, B:14:0x0048, B:19:0x0054, B:23:0x0066, B:51:0x00b1, B:53:0x00b7, B:55:0x00c2, B:57:0x00cd, B:58:0x00ef, B:60:0x00f3, B:25:0x006a, B:28:0x0074, B:31:0x007e, B:34:0x0088, B:37:0x0091), top: B:70:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7 A[Catch: all -> 0x0020, TryCatch #1 {all -> 0x0020, blocks: (B:3:0x0001, B:5:0x000c, B:7:0x0017, B:11:0x0025, B:12:0x0037, B:14:0x0048, B:19:0x0054, B:23:0x0066, B:51:0x00b1, B:53:0x00b7, B:55:0x00c2, B:57:0x00cd, B:58:0x00ef, B:60:0x00f3, B:25:0x006a, B:28:0x0074, B:31:0x007e, B:34:0x0088, B:37:0x0091), top: B:70:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f3 A[Catch: all -> 0x0020, TRY_LEAVE, TryCatch #1 {all -> 0x0020, blocks: (B:3:0x0001, B:5:0x000c, B:7:0x0017, B:11:0x0025, B:12:0x0037, B:14:0x0048, B:19:0x0054, B:23:0x0066, B:51:0x00b1, B:53:0x00b7, B:55:0x00c2, B:57:0x00cd, B:58:0x00ef, B:60:0x00f3, B:25:0x006a, B:28:0x0074, B:31:0x007e, B:34:0x0088, B:37:0x0091), top: B:70:0x0001 }] */
    @Override // com.anythink.core.api.ATBiddingNotice
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void notifyBidLoss(String str, double d, Map<String, Object> map) {
        int iRound;
        int intFromMap;
        String str2;
        byte b;
        int intFromMap2;
        String strM16693a;
        int iHashCode;
        String str3;
        IBidding iBidding;
        try {
            iRound = (int) Math.round(d);
            if (ATSDK.isNetworkLogDebug()) {
                String str4 = f19860b;
                StringBuilder sb = new StringBuilder();
                IBidding iBidding2 = this.f19861a;
                sb.append(iBidding2 != null ? iBidding2.getClass().getSimpleName() : "");
                sb.append(": notifyBidLoss winPrice: ");
                sb.append(iRound);
                Log.i(str4, sb.toString());
            }
            intFromMap = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID);
            str2 = "OTHER";
            b = 0;
            intFromMap2 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_EXTRA_NW_FIRM_ID, 0);
        } finally {
        }
        if (intFromMap2 > 0) {
            strM16693a = m16693a(intFromMap2);
        } else {
            if (intFromMap == 5) {
                strM16693a = ADBidEvent.OCTOPUS;
            }
            String str5 = "1006";
            iHashCode = str.hashCode();
            if (iHashCode != 50) {
                if (str.equals("2")) {
                    b = 1;
                }
                if (b == 0) {
                }
            } else if (iHashCode != 53) {
                switch (iHashCode) {
                    case 48627:
                        b = !str.equals("102") ? (byte) -1 : (byte) 3;
                        break;
                    case 48628:
                        if (str.equals("103")) {
                            b = 4;
                            break;
                        }
                        break;
                    case 48629:
                        if (str.equals("104")) {
                            b = 2;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (b == 0 || b == 1) {
                    str3 = "1005";
                } else if (b == 2) {
                    str3 = "1001";
                } else if (b == 3 || b == 4) {
                    str3 = "1002";
                } else {
                    if (ATSDK.isNetworkLogDebug()) {
                        String str6 = f19860b;
                        StringBuilder sb2 = new StringBuilder();
                        IBidding iBidding3 = this.f19861a;
                        sb2.append(iBidding3 != null ? iBidding3.getClass().getSimpleName() : "");
                        sb2.append(": notifyBidLoss winPrice: ");
                        sb2.append(iRound);
                        sb2.append(", lossReason: ");
                        sb2.append(str5);
                        sb2.append(", adnType: ");
                        sb2.append(str2);
                        Log.i(str6, sb2.toString());
                    }
                    iBidding = this.f19861a;
                    if (iBidding != null) {
                        iBidding.sendLossNotice((int) d, str5, str2);
                        this.f19861a = null;
                    }
                }
                str5 = str3;
                if (ATSDK.isNetworkLogDebug()) {
                }
                iBidding = this.f19861a;
                if (iBidding != null) {
                }
            } else {
                if (str.equals("5")) {
                }
                if (b == 0) {
                    str3 = "1005";
                    str5 = str3;
                    if (ATSDK.isNetworkLogDebug()) {
                    }
                    iBidding = this.f19861a;
                    if (iBidding != null) {
                    }
                }
            }
        }
        str2 = strM16693a;
        String str52 = "1006";
        iHashCode = str.hashCode();
        if (iHashCode != 50) {
        }
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public synchronized void notifyBidWin(double d, double d2, Map<String, Object> map) {
        try {
            Math.round(d);
            int iRound = (int) Math.round(d2);
            ATSDK.isNetworkLogDebug();
            IBidding iBidding = this.f19861a;
            if (iBidding != null) {
                iBidding.sendWinNotice(iRound);
                this.f19861a = null;
            }
        } finally {
        }
    }
}

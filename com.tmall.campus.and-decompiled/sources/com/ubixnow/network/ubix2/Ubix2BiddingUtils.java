package com.ubixnow.network.ubix2;

import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.UBiXWinPlatform;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00O;
import com.ubixnow.ooooo.o00O00o0;
import com.ubixnow.ooooo.oO00o00O;
import com.ubixnow.ooooo.oOO00O;
import java.util.HashSet;

/* JADX INFO: loaded from: classes8.dex */
public class Ubix2BiddingUtils {
    private static void OooO00o(o00O00 o00o00, UBiXAdLossInfo uBiXAdLossInfo) {
        try {
            HashSet hashSet = new HashSet();
            o00O00o0 o00o00o0 = o00o00.OooO0Oo.OooO0OO;
            if (o00o00o0 != null && !o00o00o0.OooO0OO.isEmpty()) {
                hashSet.addAll(o00o00o0.OooO0OO);
            }
            uBiXAdLossInfo.adMeta = (String[]) hashSet.toArray(uBiXAdLossInfo.adMeta);
        } catch (Throwable unused) {
        }
    }

    public static UBiXAdLossInfo getFailInfo(o00O00 o00o00) {
        UBiXAdLossInfo uBiXAdLossInfo = new UBiXAdLossInfo();
        try {
            OooO00o(o00o00, uBiXAdLossInfo);
            if (o00o00.OooO00o) {
                uBiXAdLossInfo.winPrice = (int) o00o00.OooO0O0;
                uBiXAdLossInfo.lossReason = "103";
            } else {
                oOO00O ooo00o = o00o00.OooO0Oo;
                uBiXAdLossInfo.winPrice = (int) ooo00o.OooO00o;
                uBiXAdLossInfo.lossReason = "104";
                int i = ooo00o.OooO0O0;
                if (i == 17) {
                    uBiXAdLossInfo.winPlatform = UBiXWinPlatform.PLATFORM_GM;
                } else if (i != 23) {
                    switch (i) {
                        case 1:
                            uBiXAdLossInfo.winPlatform = "chuanshanjia";
                            break;
                        case 2:
                            uBiXAdLossInfo.winPlatform = UBiXWinPlatform.PLATFORM_GDT;
                            break;
                        case 3:
                            uBiXAdLossInfo.winPlatform = "kuaishou";
                            break;
                        case 4:
                            uBiXAdLossInfo.winPlatform = "jingdong";
                            break;
                        case 5:
                            uBiXAdLossInfo.winPlatform = UBiXWinPlatform.PLATFORM_UBIX;
                            break;
                        case 6:
                            uBiXAdLossInfo.winPlatform = UBiXWinPlatform.PLATFORM_BD;
                            break;
                        default:
                            uBiXAdLossInfo.winPlatform = "other";
                            break;
                    }
                } else {
                    uBiXAdLossInfo.winPlatform = "qumeng";
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        return uBiXAdLossInfo;
    }

    public static long getSecondPrice(o00O00 o00o00) {
        if (o00o00 != null) {
            long j = o00o00.OooO0o0.OooO00o;
            if (j > 0) {
                oO00o00O.OooO00o(o00O00O.OooO00o, "Merak成功价格回传价格：" + j);
                return j;
            }
        }
        long j2 = o00o00 != null ? o00o00.OooO0Oo.OooO00o : 0L;
        oO00o00O.OooO00o(o00O00O.OooO00o, "Merak成功价格回传价格：" + j2);
        return j2;
    }
}

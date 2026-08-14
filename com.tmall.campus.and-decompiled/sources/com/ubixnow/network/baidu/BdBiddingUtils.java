package com.ubixnow.network.baidu;

import com.baidu.mobads.sdk.api.SplashAd;
import com.ubixnow.ooooo.o00O00;
import com.ubixnow.ooooo.o00O00O;
import com.ubixnow.ooooo.o0O0oo00;
import com.ubixnow.ooooo.o0OO000o;
import com.ubixnow.ooooo.oO00o00O;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class BdBiddingUtils extends o0O0oo00 {
    public static LinkedHashMap<String, Object> getFailInfo(o00O00 o00o00) {
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>();
        try {
            if (o0OO000o.OooO00o(BdInitManager.getInstance().getVersion(), "9.34") >= 0) {
                if (o00o00.OooO00o) {
                    linkedHashMap.put("ecpm", Integer.valueOf((int) o00o00.OooO0O0));
                    linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                } else {
                    linkedHashMap.put("ecpm", Integer.valueOf((int) o00o00.OooO0Oo.OooO00o));
                    int i = o00o00.OooO0Oo.OooO0O0;
                    if (i == 1) {
                        linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 1);
                    } else if (i == 2) {
                        linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 2);
                    } else if (i == 3) {
                        linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 3);
                    } else if (i == 4) {
                        linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 8);
                    } else if (i != 6) {
                        linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 10);
                    } else {
                        linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 9);
                    }
                }
            } else if (o00o00.OooO00o) {
                linkedHashMap.put("ecpm", Integer.valueOf((int) o00o00.OooO0O0));
                linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 5);
            } else {
                linkedHashMap.put("ecpm", Integer.valueOf((int) o00o00.OooO0Oo.OooO00o));
                int i2 = o00o00.OooO0Oo.OooO0O0;
                if (i2 == 1) {
                    linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 1);
                } else if (i2 == 2) {
                    linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 3);
                } else if (i2 == 3) {
                    linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 4);
                } else if (i2 != 6) {
                    linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 5);
                } else {
                    linkedHashMap.put(SplashAd.KEY_BIDFAIL_ADN, 2);
                }
            }
        } catch (Exception e) {
            oO00o00O.OooO00o(e);
        }
        oO00o00O.OooO00o(o00O00O.OooO00o, "百度失败上报信息：" + linkedHashMap.toString());
        return linkedHashMap;
    }

    public static long getSecondPrice(o00O00 o00o00) {
        if (o00o00 != null) {
            long j = o00o00.OooO0o0.OooO00o;
            if (j > 0) {
                oO00o00O.OooO00o(o00O00O.OooO00o, "百度成功价格回传价格：" + j);
                return j;
            }
        }
        long j2 = o00o00 != null ? o00o00.OooO0Oo.OooO00o : 0L;
        oO00o00O.OooO00o(o00O00O.OooO00o, "百度成功价格回传价格：" + j2);
        return j2;
    }
}

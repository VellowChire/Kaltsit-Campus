package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.SplashAd;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.k */
/* JADX INFO: loaded from: classes2.dex */
public class C5800k {

    /* JADX INFO: renamed from: a */
    private static final String f21651a = "竞价参数格式错误，请检查参数是否为空";

    /* JADX INFO: renamed from: b */
    private static final String f21652b = "ecpm格式错误，请检查是否满足以下条件：ecpm需大于0，单位：分，无小数点";

    /* JADX INFO: renamed from: c */
    private static final String f21653c = "adn格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";

    /* JADX INFO: renamed from: d */
    private static final String f21654d = "ad_t格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";

    /* JADX INFO: renamed from: e */
    private static final String f21655e = "ad_time格式错误，请检查是否满足以下条件：秒级时间戳（10位数字）、无特殊符号";

    /* JADX INFO: renamed from: f */
    private static final String f21656f = "bid_t格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";

    /* JADX INFO: renamed from: g */
    private static final String f21657g = "reason格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";

    /* JADX INFO: renamed from: h */
    private static final String f21658h = "is_s格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";

    /* JADX INFO: renamed from: i */
    private static final String f21659i = "is_c格式错误，请检查是否满足以下条件：整型，不支持小数，需在枚举值范围内";

    /* JADX INFO: renamed from: a */
    public static boolean m18579a(boolean z, LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        if (linkedHashMap != null) {
            try {
                if (linkedHashMap.containsKey("ecpm")) {
                    String strValueOf = String.valueOf(linkedHashMap.get("ecpm"));
                    if (!TextUtils.isEmpty(strValueOf)) {
                        if (!strValueOf.contains(".")) {
                            if (Integer.parseInt(strValueOf) <= 0) {
                            }
                        }
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, f21652b, null);
                        }
                        return false;
                    }
                }
                if (linkedHashMap.containsKey(SplashAd.KEY_BIDFAIL_ADN)) {
                    String strValueOf2 = String.valueOf(linkedHashMap.get(SplashAd.KEY_BIDFAIL_ADN));
                    if (!TextUtils.isEmpty(strValueOf2) && (strValueOf2.contains(".") || Integer.parseInt(strValueOf2) < 0)) {
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, f21653c, null);
                        }
                        return false;
                    }
                }
                if (linkedHashMap.containsKey("ad_t")) {
                    String strValueOf3 = String.valueOf(linkedHashMap.get("ad_t"));
                    if (TextUtils.isEmpty(strValueOf3) && (strValueOf3.contains(".") || Integer.parseInt(strValueOf3) < 0)) {
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, f21654d, null);
                        }
                        return false;
                    }
                }
                if (linkedHashMap.containsKey("ad_time")) {
                    String strValueOf4 = String.valueOf(linkedHashMap.get("ad_time"));
                    if (strValueOf4.length() == 13) {
                        linkedHashMap.put("ad_time", strValueOf4.substring(0, 10));
                    }
                    if (TextUtils.isEmpty(strValueOf4) && (strValueOf4.contains(".") || Double.parseDouble(strValueOf4) < 1.0E9d)) {
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, f21655e, null);
                        }
                        return false;
                    }
                }
                if (linkedHashMap.containsKey("bid_t")) {
                    String strValueOf5 = String.valueOf(linkedHashMap.get("bid_t"));
                    if (TextUtils.isEmpty(strValueOf5) && (strValueOf5.contains(".") || Integer.parseInt(strValueOf5) < 0)) {
                        if (biddingListener != null) {
                            biddingListener.onBiddingResult(false, f21656f, null);
                        }
                        return false;
                    }
                }
                if (!z) {
                    if (linkedHashMap.containsKey("reason")) {
                        String strValueOf6 = String.valueOf(linkedHashMap.get("reason"));
                        if (TextUtils.isEmpty(strValueOf6) && (strValueOf6.contains(".") || Integer.parseInt(strValueOf6) < 0)) {
                            if (biddingListener != null) {
                                biddingListener.onBiddingResult(false, f21657g, null);
                            }
                            return false;
                        }
                    }
                    if (linkedHashMap.containsKey(C4902f.f15211bh)) {
                        String strValueOf7 = String.valueOf(linkedHashMap.get(C4902f.f15211bh));
                        if (TextUtils.isEmpty(strValueOf7) && (strValueOf7.contains(".") || Integer.parseInt(strValueOf7) < 0)) {
                            if (biddingListener != null) {
                                biddingListener.onBiddingResult(false, f21658h, null);
                            }
                            return false;
                        }
                    }
                    if (linkedHashMap.containsKey("is_c")) {
                        String strValueOf8 = String.valueOf(linkedHashMap.get("is_c"));
                        if (TextUtils.isEmpty(strValueOf8) && (strValueOf8.contains(".") || Integer.parseInt(strValueOf8) < 0)) {
                            if (biddingListener != null) {
                                biddingListener.onBiddingResult(false, f21659i, null);
                            }
                            return false;
                        }
                    }
                }
            } catch (Throwable th) {
                if (biddingListener != null) {
                    biddingListener.onBiddingResult(false, f21651a, null);
                }
                th.printStackTrace();
                return false;
            }
        }
        if (biddingListener != null) {
            biddingListener.onBiddingResult(true, "success", null);
        }
        return true;
    }
}

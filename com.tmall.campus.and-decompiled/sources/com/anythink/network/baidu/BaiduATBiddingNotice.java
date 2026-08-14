package com.anythink.network.baidu;

import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBiddingNotice;
import com.anythink.core.api.ATIBiddingResultListener;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.ATSDK;
import com.anythink.core.common.p157m.C4913q;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.ExpressResponse;
import com.baidu.mobads.sdk.api.FullScreenVideoAd;
import com.baidu.mobads.sdk.api.NativeResponse;
import com.baidu.mobads.sdk.api.RewardVideoAd;
import com.baidu.mobads.sdk.api.SplashAd;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BaiduATBiddingNotice implements ATBiddingNotice {

    /* JADX INFO: renamed from: c */
    private static final String f19088c = "adn";

    /* JADX INFO: renamed from: d */
    private static final String f19089d = "ad_t";

    /* JADX INFO: renamed from: e */
    private static final String f19090e = "ad_time";

    /* JADX INFO: renamed from: f */
    private static final String f19091f = "bid_t";

    /* JADX INFO: renamed from: g */
    private static final String f19092g = "is_s";

    /* JADX INFO: renamed from: h */
    private static final String f19093h = "is_c";

    /* JADX INFO: renamed from: a */
    Object f19094a;

    /* JADX INFO: renamed from: b */
    ATIBiddingResultListener f19095b = null;

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATBiddingNotice$a */
    public class C5334a implements BiddingListener {
        public C5334a() {
        }

        @Override // com.baidu.mobads.sdk.api.BiddingListener
        public void onBiddingResult(boolean z, String str, HashMap<String, Object> map) {
            BaiduATBiddingNotice.this.m15984a("onBiddingResult-win: " + z + " msg信息：" + str);
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.baidu.BaiduATBiddingNotice$b */
    public class C5335b implements BiddingListener {
        public C5335b() {
        }

        @Override // com.baidu.mobads.sdk.api.BiddingListener
        public void onBiddingResult(boolean z, String str, HashMap<String, Object> map) {
            BaiduATBiddingNotice.this.m15984a("onBiddingResult-loss: " + z + " msg信息：" + str);
            ATIBiddingResultListener aTIBiddingResultListener = BaiduATBiddingNotice.this.f19095b;
            if (aTIBiddingResultListener != null) {
                if (z) {
                    aTIBiddingResultListener.reportSuccess(map);
                } else {
                    aTIBiddingResultListener.reportFailed(C4913q.f15306l, str, map);
                }
            }
        }
    }

    public BaiduATBiddingNotice(Object obj) {
        this.f19094a = obj;
    }

    /* JADX INFO: renamed from: a */
    private int m15980a(int i) {
        if (i == 15) {
            return 1;
        }
        if (i == 22) {
            return 9;
        }
        if (i == 66) {
            return 5;
        }
        if (i == 78) {
            return 8;
        }
        if (i != 28) {
            return i != 29 ? 10 : 4;
        }
        return 3;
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
        byte b;
        int i;
        try {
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
            } else if (str.equals("2")) {
                b = 0;
            }
            if (b != 0) {
                i = 900;
                if (b != 1) {
                    if (b == 2 || b == 3) {
                        i = 203;
                    } else if (b == 4) {
                        i = 202;
                    }
                }
            } else {
                i = 100;
            }
            int iRound = (int) Math.round(d);
            StringBuilder sb = new StringBuilder();
            Object obj = this.f19094a;
            sb.append(obj != null ? obj.toString() : "");
            sb.append(": notifyBidLoss winPrice: ");
            sb.append(iRound);
            sb.append(", lossCode:");
            sb.append(str);
            sb.append(", lossReason:");
            sb.append(i);
            m15984a(sb.toString());
            LinkedHashMap<String, Object> linkedHashMapM15981a = m15981a(str, map);
            linkedHashMapM15981a.put("ecpm", Integer.valueOf(iRound));
            linkedHashMapM15981a.put("reason", Integer.valueOf(i));
            Object obj2 = map.get(ATBiddingNotice.ADN_BID_LISTENER_OBJECT);
            if (obj2 instanceof ATIBiddingResultListener) {
                ATIBiddingResultListener aTIBiddingResultListener = (ATIBiddingResultListener) obj2;
                this.f19095b = aTIBiddingResultListener;
                aTIBiddingResultListener.setNeedWait(true);
            }
            C5335b c5335b = new C5335b();
            try {
                Object obj3 = this.f19094a;
                if (obj3 != null && (obj3 instanceof RewardVideoAd)) {
                    ((RewardVideoAd) obj3).biddingFail(linkedHashMapM15981a, c5335b);
                    return;
                }
            } catch (Throwable unused) {
            }
            try {
                Object obj4 = this.f19094a;
                if (obj4 != null && (obj4 instanceof SplashAd)) {
                    ((SplashAd) obj4).biddingFail(linkedHashMapM15981a, c5335b);
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                Object obj5 = this.f19094a;
                if (obj5 != null && (obj5 instanceof NativeResponse)) {
                    ((NativeResponse) obj5).biddingFail(linkedHashMapM15981a, c5335b);
                    return;
                }
            } catch (Throwable unused3) {
            }
            try {
                Object obj6 = this.f19094a;
                if (obj6 != null && (obj6 instanceof ExpressResponse)) {
                    ((ExpressResponse) obj6).biddingFail(linkedHashMapM15981a, c5335b);
                    return;
                }
            } catch (Throwable unused4) {
            }
            try {
                Object obj7 = this.f19094a;
                if (obj7 != null && (obj7 instanceof ExpressInterstitialAd)) {
                    ((ExpressInterstitialAd) obj7).biddingFail(linkedHashMapM15981a, c5335b);
                    return;
                }
            } catch (Throwable unused5) {
            }
            try {
                Object obj8 = this.f19094a;
                if (obj8 != null && (obj8 instanceof FullScreenVideoAd)) {
                    ((FullScreenVideoAd) obj8).biddingFail(linkedHashMapM15981a, c5335b);
                    return;
                }
            } catch (Throwable unused6) {
            }
            this.f19094a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.anythink.core.api.ATBiddingNotice
    public synchronized void notifyBidWin(double d, double d2, Map<String, Object> map) {
        try {
            LinkedHashMap<String, Object> linkedHashMapM15982a = m15982a(map);
            int iRound = (int) Math.round(d2);
            String strValueOf = String.valueOf(iRound);
            linkedHashMapM15982a.put("ecpm", Integer.valueOf(iRound));
            StringBuilder sb = new StringBuilder();
            Object obj = this.f19094a;
            sb.append(obj != null ? obj.toString() : "");
            sb.append(": notifyBidWin : second price:");
            sb.append(strValueOf);
            m15984a(sb.toString());
            C5334a c5334a = new C5334a();
            try {
                Object obj2 = this.f19094a;
                if (obj2 != null && (obj2 instanceof RewardVideoAd)) {
                    ((RewardVideoAd) obj2).biddingSuccess(linkedHashMapM15982a, c5334a);
                    return;
                }
            } catch (Throwable unused) {
            }
            try {
                Object obj3 = this.f19094a;
                if (obj3 != null && (obj3 instanceof SplashAd)) {
                    ((SplashAd) obj3).biddingSuccess(linkedHashMapM15982a, c5334a);
                    return;
                }
            } catch (Throwable unused2) {
            }
            try {
                Object obj4 = this.f19094a;
                if (obj4 != null && (obj4 instanceof NativeResponse)) {
                    ((NativeResponse) obj4).biddingSuccess(linkedHashMapM15982a, c5334a);
                    return;
                }
            } catch (Throwable unused3) {
            }
            try {
                Object obj5 = this.f19094a;
                if (obj5 != null && (obj5 instanceof ExpressResponse)) {
                    ((ExpressResponse) obj5).biddingSuccess(linkedHashMapM15982a, c5334a);
                    return;
                }
            } catch (Throwable unused4) {
            }
            try {
                Object obj6 = this.f19094a;
                if (obj6 != null && (obj6 instanceof ExpressInterstitialAd)) {
                    ((ExpressInterstitialAd) obj6).biddingSuccess(linkedHashMapM15982a, c5334a);
                    return;
                }
            } catch (Throwable unused5) {
            }
            try {
                Object obj7 = this.f19094a;
                if (obj7 != null && (obj7 instanceof FullScreenVideoAd)) {
                    ((FullScreenVideoAd) obj7).biddingSuccess(linkedHashMapM15982a, c5334a);
                    return;
                }
            } catch (Throwable unused6) {
            }
            this.f19094a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private LinkedHashMap<String, Object> m15982a(Map<String, Object> map) {
        int iM15980a;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>(4);
        int intFromMap = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID);
        int intFromMap2 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_TYPE);
        int intFromMap3 = 0;
        int intFromMap4 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_EXTRA_NW_FIRM_ID, 0);
        if (intFromMap4 > 0) {
            iM15980a = m15980a(intFromMap4);
        } else {
            iM15980a = intFromMap == 5 ? 9 : 10;
        }
        int i = intFromMap2 == 101 ? 3 : 1;
        linkedHashMap.put("adn", Integer.valueOf(iM15980a));
        linkedHashMap.put(f19090e, Long.valueOf(System.currentTimeMillis() / 1000));
        linkedHashMap.put(f19091f, Integer.valueOf(i));
        Object obj = map.get(ATBiddingNotice.ADN_EXTRA_NATIVE_MATERIAL_INFO);
        if (obj != null) {
            try {
                intFromMap3 = ATInitMediation.getIntFromMap((Map) obj, "native_material_type", 0);
            } catch (Throwable unused) {
            }
        }
        if (intFromMap3 > 0 && intFromMap3 <= 7) {
            linkedHashMap.put(f19089d, Integer.valueOf(intFromMap3));
        } else {
            linkedHashMap.put(f19089d, 7);
        }
        m15985a((Map<String, Object>) linkedHashMap, true);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    private LinkedHashMap<String, Object> m15981a(String str, Map<String, Object> map) {
        int iM15980a;
        int intFromMap;
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<>(8);
        int intFromMap2 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_ID);
        int intFromMap3 = ATInitMediation.getIntFromMap(map, ATBiddingNotice.ADN_EXTRA_NW_FIRM_ID, 0);
        int i = 1;
        if (intFromMap3 > 0) {
            iM15980a = m15980a(intFromMap3);
        } else {
            iM15980a = (intFromMap2 == 1 || intFromMap2 == 2) ? 9 : 10;
        }
        str.hashCode();
        if (str.equals("102")) {
            i = 3;
        } else if (!str.equals("103")) {
            i = 4;
        }
        linkedHashMap.put("adn", Integer.valueOf(iM15980a));
        linkedHashMap.put(f19090e, Long.valueOf(System.currentTimeMillis() / 1000));
        linkedHashMap.put(f19091f, Integer.valueOf(i));
        linkedHashMap.put("is_s", 2);
        linkedHashMap.put(f19093h, 2);
        Object obj = map.get(ATBiddingNotice.ADN_EXTRA_NATIVE_MATERIAL_INFO);
        if (obj != null) {
            try {
                intFromMap = ATInitMediation.getIntFromMap((Map) obj, "native_material_type", 0);
            } catch (Throwable unused) {
                intFromMap = 0;
            }
        } else {
            intFromMap = 0;
        }
        if (intFromMap > 0 && intFromMap <= 7) {
            linkedHashMap.put(f19089d, Integer.valueOf(intFromMap));
        } else {
            linkedHashMap.put(f19089d, 7);
        }
        m15985a((Map<String, Object>) linkedHashMap, false);
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: a */
    private void m15985a(Map<String, Object> map, boolean z) {
        if (map == null || map.size() == 0 || !ATSDK.isNetworkLogDebug()) {
            return;
        }
        Iterator<String> it = map.keySet().iterator();
        while (it.hasNext()) {
            map.get(it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15984a(String str) {
        if (ATSDK.isNetworkLogDebug()) {
            Log.d(BaiduATBiddingNotice.class.getSimpleName(), str);
        }
    }
}

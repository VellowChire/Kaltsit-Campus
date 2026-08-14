package com.anythink.core.api;

import android.util.Log;
import android.util.Pair;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATWaterfallFilter;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4658cc;
import com.anythink.core.common.p202v.C5170aa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ATAdFilter {
    private static final String KEY_BIDDING_TYPE = "biddingType";
    private static final String KEY_E_CPM = "e_cpm";
    private static final String KEY_NETWORK_ID = "networkId";
    private static final String KEY_NETWORK_PLACEMENT_ID = "networkPlacementId";
    private static final String TAG = "anythink_ad_filter";
    private final Stack<Map<String, Object>> stack = new Stack<>();

    /* JADX INFO: renamed from: com.anythink.core.api.ATAdFilter$b */
    public interface InterfaceC4450b {
        Pair<Boolean, AdError> filter(Map<String, Object> map, C4658cc c4658cc);
    }

    private String getStackJson() {
        try {
            if (!this.stack.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.stack);
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < arrayList.size(); i++) {
                    Map map = (Map) arrayList.get(i);
                    if (map != null && !map.isEmpty()) {
                        JSONObject jSONObject = new JSONObject();
                        for (Map.Entry entry : map.entrySet()) {
                            String str = (String) entry.getKey();
                            Object value = entry.getValue();
                            if (value instanceof ATWaterfallFilter.PriceInterval) {
                                jSONObject.put(str, ((ATWaterfallFilter.PriceInterval) value).getJsonObject());
                            } else if (value instanceof List) {
                                JSONArray jSONArray2 = new JSONArray();
                                Iterator it = ((List) value).iterator();
                                while (it.hasNext()) {
                                    jSONArray2.put((String) it.next());
                                }
                                jSONObject.put(str, jSONArray2);
                            }
                        }
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray.toString();
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public ATAdFilter filterNetworkIds(List<String> list) {
        return filter(KEY_NETWORK_ID, list);
    }

    public ATAdFilter filterNetworkPlacementIds(List<String> list) {
        return filter(KEY_NETWORK_PLACEMENT_ID, list);
    }

    public ATAdFilter filterBidTypes(List<String> list) {
        return filter(KEY_BIDDING_TYPE, list);
    }

    public ATAdFilter filterAdPrice(ATWaterfallFilter.PriceInterval priceInterval) {
        return filter(KEY_E_CPM, priceInterval);
    }

    private synchronized ATAdFilter filter(String str, Object obj) {
        try {
            Map<String, Object> mapPop = !this.stack.isEmpty() ? this.stack.pop() : null;
            if (mapPop == null) {
                mapPop = new HashMap<>();
            }
            mapPop.put(str, obj);
            this.stack.push(mapPop);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized ATAdFilter orFilter() {
        this.stack.push(new HashMap());
        return this;
    }

    public final AdError doFilter(C4658cc c4658cc) {
        if (c4658cc == null) {
            return null;
        }
        try {
            if (this.stack.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList(this.stack);
            for (int i = 0; i < arrayList.size(); i++) {
                Map map = (Map) arrayList.get(i);
                if (map == null || map.isEmpty()) {
                    if (C4569s.m8182b().m8231H()) {
                        Log.e(TAG, "doFilter start filterData useless filterCondition" + i + SymbolExpUtil.SYMBOL_COLON + c4658cc);
                    }
                } else if (c4658cc.f13166c == 1 && map.containsKey(KEY_E_CPM)) {
                    if (C4569s.m8182b().m8231H()) {
                        Log.e(TAG, "doFilter start filterData continue:" + i + SymbolExpUtil.SYMBOL_COLON + c4658cc);
                    }
                } else {
                    C5170aa.m14284b(TAG, "doFilter start filterData:" + i + SymbolExpUtil.SYMBOL_COLON + c4658cc);
                    AdError adErrorFilter = new C4449a(map, c4658cc).filter();
                    if (adErrorFilter != null) {
                        if (C4569s.m8182b().m8231H()) {
                            Log.e(TAG, "doFilter  filter reason:".concat(String.valueOf(adErrorFilter)));
                        }
                        c4658cc.m9902a(getStackJson());
                        return adErrorFilter;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.api.ATAdFilter$a */
    public static class C4449a {
        Map<String, Object> filterCondition;
        C4658cc filterData;
        List<InterfaceC4450b> list;

        public C4449a(Map<String, Object> map, C4658cc c4658cc) {
            this.filterCondition = map;
            this.filterData = c4658cc;
            ArrayList arrayList = new ArrayList();
            this.list = arrayList;
            arrayList.add(new C4453e());
            this.list.add(new C4452d());
            this.list.add(new C4454f());
            this.list.add(new C4451c());
        }

        public final AdError filter() {
            Object obj;
            ArrayList arrayList = new ArrayList();
            List<InterfaceC4450b> list = this.list;
            if (list == null || list.isEmpty()) {
                return null;
            }
            Iterator<InterfaceC4450b> it = this.list.iterator();
            int i = 0;
            while (it.hasNext()) {
                Pair<Boolean, AdError> pairFilter = it.next().filter(this.filterCondition, this.filterData);
                if (pairFilter != null && (obj = pairFilter.first) != null && ((Boolean) obj).booleanValue()) {
                    i++;
                    Object obj2 = pairFilter.second;
                    if (obj2 != null) {
                        arrayList.add((AdError) obj2);
                    }
                }
            }
            if (arrayList.isEmpty() || arrayList.size() != i) {
                return null;
            }
            return (AdError) arrayList.get(arrayList.size() - 1);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.api.ATAdFilter$e */
    public static class C4453e implements InterfaceC4450b {
        @Override // com.anythink.core.api.ATAdFilter.InterfaceC4450b
        public final Pair<Boolean, AdError> filter(Map<String, Object> map, C4658cc c4658cc) {
            try {
                Object obj = map.get(ATAdFilter.KEY_NETWORK_ID);
                if (obj != null && c4658cc != null && (obj instanceof List)) {
                    List list = (List) obj;
                    if (!list.isEmpty()) {
                        if (list.contains(c4658cc.f13164a)) {
                            return new Pair<>(Boolean.TRUE, ErrorCode.getErrorCode(ErrorCode.networkFirmIdFilterSourceError, "", "Filter by network firm id."));
                        }
                        return new Pair<>(Boolean.TRUE, null);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new Pair<>(Boolean.FALSE, null);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.api.ATAdFilter$d */
    public static class C4452d implements InterfaceC4450b {
        @Override // com.anythink.core.api.ATAdFilter.InterfaceC4450b
        public final Pair<Boolean, AdError> filter(Map<String, Object> map, C4658cc c4658cc) {
            try {
                Object obj = map.get(ATAdFilter.KEY_BIDDING_TYPE);
                if (obj != null && c4658cc != null && (obj instanceof List)) {
                    List list = (List) obj;
                    if (!list.isEmpty()) {
                        if (list.contains(c4658cc.m9903b())) {
                            return new Pair<>(Boolean.TRUE, ErrorCode.getErrorCode(ErrorCode.adSourceLoadBidTypeFilterError, "", "Filter by bid type."));
                        }
                        return new Pair<>(Boolean.TRUE, null);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new Pair<>(Boolean.FALSE, null);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.api.ATAdFilter$f */
    public static class C4454f implements InterfaceC4450b {
        @Override // com.anythink.core.api.ATAdFilter.InterfaceC4450b
        public final Pair<Boolean, AdError> filter(Map<String, Object> map, C4658cc c4658cc) {
            ATWaterfallFilter.PriceInterval priceInterval;
            ATAdConst.CURRENCY scurrency;
            double rmbChangeToUsdRate;
            try {
                Object obj = map.get(ATAdFilter.KEY_E_CPM);
                if (obj != null && c4658cc != null && (obj instanceof ATWaterfallFilter.PriceInterval) && (scurrency = (priceInterval = (ATWaterfallFilter.PriceInterval) obj).getScurrency()) != null) {
                    if (scurrency == ATAdConst.CURRENCY.RMB) {
                        rmbChangeToUsdRate = ATSDKUtils.getRmbChangeToUsdRate();
                    } else {
                        rmbChangeToUsdRate = scurrency == ATAdConst.CURRENCY.RMB_CENT ? ATSDKUtils.getRmbChangeToUsdRate() * 100.0d : 1.0d;
                    }
                    C5170aa.m14284b(ATAdFilter.TAG, "filter price coefficient:".concat(String.valueOf(rmbChangeToUsdRate)));
                    if (rmbChangeToUsdRate != 0.0d) {
                        if (priceInterval.getMorePrice() != null && priceInterval.getLessPrice() != null) {
                            C5170aa.m14284b(ATAdFilter.TAG, "filter price getMorePrice:" + (priceInterval.getMorePrice().doubleValue() * rmbChangeToUsdRate));
                            C5170aa.m14284b(ATAdFilter.TAG, "filter price getLessPrice:" + (priceInterval.getLessPrice().doubleValue() * rmbChangeToUsdRate));
                            C5170aa.m14284b(ATAdFilter.TAG, "filter price getPrice:" + c4658cc.m9900a());
                            if (priceInterval.getMorePrice().doubleValue() == priceInterval.getLessPrice().doubleValue()) {
                                if (c4658cc.m9900a() == priceInterval.getMorePrice().doubleValue() * rmbChangeToUsdRate) {
                                    c4658cc.m9901a(priceInterval.getMorePrice().doubleValue() * rmbChangeToUsdRate);
                                    return new Pair<>(Boolean.TRUE, ErrorCode.getErrorCode(ErrorCode.adSourceLoadPriceFilterError, "", "Filter by bid price."));
                                }
                                return new Pair<>(Boolean.TRUE, null);
                            }
                            if (priceInterval.getLessPrice().doubleValue() > priceInterval.getMorePrice().doubleValue()) {
                                if (c4658cc.m9900a() >= priceInterval.getMorePrice().doubleValue() * rmbChangeToUsdRate && c4658cc.m9900a() <= priceInterval.getLessPrice().doubleValue() * rmbChangeToUsdRate) {
                                    c4658cc.m9901a(priceInterval.getLessPrice().doubleValue() * rmbChangeToUsdRate);
                                    return new Pair<>(Boolean.TRUE, ErrorCode.getErrorCode(ErrorCode.adSourceLoadPriceFilterError, "", "Filter by bid price."));
                                }
                                return new Pair<>(Boolean.TRUE, null);
                            }
                            if (C4569s.m8182b().m8231H()) {
                                Log.e(ATAdFilter.TAG, "filter price min and max is exception:" + priceInterval.getLessPrice() + SymbolExpUtil.SYMBOL_COLON + priceInterval.getMorePrice());
                            }
                            return new Pair<>(Boolean.TRUE, null);
                        }
                        if (priceInterval.getMorePrice() != null) {
                            C5170aa.m14284b(ATAdFilter.TAG, "filter price getMorePrice:" + (priceInterval.getMorePrice().doubleValue() * rmbChangeToUsdRate));
                            C5170aa.m14284b(ATAdFilter.TAG, "filter price getPrice:" + c4658cc.m9900a());
                            if (c4658cc.m9900a() >= priceInterval.getMorePrice().doubleValue() * rmbChangeToUsdRate) {
                                c4658cc.m9901a(priceInterval.getMorePrice().doubleValue() * rmbChangeToUsdRate);
                                return new Pair<>(Boolean.TRUE, ErrorCode.getErrorCode(ErrorCode.adSourceLoadPriceFilterError, "", "Filter by bid price."));
                            }
                            return new Pair<>(Boolean.TRUE, null);
                        }
                        if (priceInterval.getLessPrice() != null) {
                            C5170aa.m14284b(ATAdFilter.TAG, "filter price getLessPrice:" + (priceInterval.getLessPrice().doubleValue() * rmbChangeToUsdRate));
                            C5170aa.m14284b(ATAdFilter.TAG, "filter price getPrice:" + c4658cc.m9900a());
                            if (c4658cc.m9900a() > 0.0d && c4658cc.m9900a() <= priceInterval.getLessPrice().doubleValue() * rmbChangeToUsdRate) {
                                c4658cc.m9901a(priceInterval.getLessPrice().doubleValue() * rmbChangeToUsdRate);
                                return new Pair<>(Boolean.TRUE, ErrorCode.getErrorCode(ErrorCode.adSourceLoadPriceFilterError, "", "Filter by bid price."));
                            }
                            return new Pair<>(Boolean.TRUE, null);
                        }
                    } else if (C4569s.m8182b().m8231H()) {
                        Log.e(ATAdFilter.TAG, "filter price coefficient is exception:".concat(String.valueOf(rmbChangeToUsdRate)));
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new Pair<>(Boolean.FALSE, null);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.api.ATAdFilter$c */
    public static class C4451c implements InterfaceC4450b {
        @Override // com.anythink.core.api.ATAdFilter.InterfaceC4450b
        public final Pair<Boolean, AdError> filter(Map<String, Object> map, C4658cc c4658cc) {
            try {
                Object obj = map.get(ATAdFilter.KEY_NETWORK_PLACEMENT_ID);
                if (obj != null && c4658cc != null && (obj instanceof List)) {
                    List list = (List) obj;
                    if (!list.isEmpty()) {
                        if (list.contains(c4658cc.f13165b)) {
                            return new Pair<>(Boolean.TRUE, ErrorCode.getErrorCode(ErrorCode.adSourceLoadUnitFilterError, "", "Filter by network adUnitId."));
                        }
                        return new Pair<>(Boolean.TRUE, null);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return new Pair<>(Boolean.FALSE, null);
        }
    }
}

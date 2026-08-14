package com.alibaba.ability.impl.mtop;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.StrategyEventDBModel;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.intf.MtopPrefetch;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MtopComparator.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class MtopComparator implements MtopPrefetch.IPrefetchComparator {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Override // mtopsdk.mtop.intf.MtopPrefetch.IPrefetchComparator
    @NotNull
    public MtopPrefetch.CompareResult compare(@NotNull MtopBuilder biz, @NotNull MtopBuilder prefetch) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(prefetch, "prefetch");
        MtopRequest mtopRequest = biz.getMtopContext().mtopRequest;
        Intrinsics.checkNotNullExpressionValue(mtopRequest, "biz.mtopContext.mtopRequest");
        MtopRequest mtopRequest2 = prefetch.getMtopContext().mtopRequest;
        Intrinsics.checkNotNullExpressionValue(mtopRequest2, "prefetch.mtopContext.mtopRequest");
        List<String> list = prefetch.getMtopPrefetch().whiteListParams;
        Intrinsics.checkNotNullExpressionValue(list, "prefetch.mtopPrefetch.whiteListParams");
        return isSameRequest(mtopRequest, mtopRequest2, list);
    }

    public final MtopPrefetch.CompareResult isSameRequest(MtopRequest mtopRequest, MtopRequest mtopRequest2, List<String> list) {
        MtopPrefetch.CompareResult compareResult = new MtopPrefetch.CompareResult();
        if (TextUtils.isEmpty(mtopRequest.getKey()) || (!Intrinsics.areEqual(mtopRequest.getKey(), mtopRequest2.getKey()))) {
            HashMap<String, String> data = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data, "result.data");
            data.put("missKey", StrategyEventDBModel.COLUMN_API_KEY);
            HashMap<String, String> data2 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data2, "result.data");
            data2.put("missMsg", "missApi");
            HashMap<String, String> data3 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data3, "result.data");
            data3.put("prefetchValue", mtopRequest2.getKey());
            HashMap<String, String> data4 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data4, "result.data");
            data4.put("realValue", mtopRequest.getKey());
        } else if (mtopRequest.isNeedEcode() != mtopRequest2.isNeedEcode()) {
            HashMap<String, String> data5 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data5, "result.data");
            data5.put("missKey", "needEcode");
            HashMap<String, String> data6 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data6, "result.data");
            data6.put("missMsg", "missEcode");
            HashMap<String, String> data7 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data7, "result.data");
            data7.put("prefetchValue", String.valueOf(mtopRequest2.isNeedEcode()));
            HashMap<String, String> data8 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data8, "result.data");
            data8.put("realValue", String.valueOf(mtopRequest.isNeedEcode()));
        } else {
            String data9 = mtopRequest2.getData();
            Intrinsics.checkNotNullExpressionValue(data9, "last.data");
            String data10 = mtopRequest.getData();
            Intrinsics.checkNotNullExpressionValue(data10, "current.data");
            if (compareJsonStr("baseKey", data9, data10, list, compareResult)) {
                compareResult.setSame(true);
            }
        }
        return compareResult;
    }

    public final boolean compareJsonStr(String str, String str2, String str3, List<String> list, MtopPrefetch.CompareResult compareResult) {
        String str4;
        if (TextUtils.equals(str2, str3)) {
            return true;
        }
        String str5 = "result.data";
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            HashMap<String, String> data = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data, "result.data");
            data.put("missKey", str);
            HashMap<String, String> data2 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data2, "result.data");
            data2.put("missMsg", "emptyValue");
            HashMap<String, String> data3 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data3, "result.data");
            data3.put("prefetchValue", str2);
            HashMap<String, String> data4 = compareResult.getData();
            Intrinsics.checkNotNullExpressionValue(data4, "result.data");
            data4.put("realValue", str3);
            return false;
        }
        try {
            JSONObject object = JSON.parseObject(str2);
            JSONObject object2 = JSON.parseObject(str3);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (String key : object.keySet()) {
                if (!TextUtils.isEmpty(key) && (list == null || !list.contains(key))) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, object.get(key));
                }
            }
            for (String key2 : object2.keySet()) {
                if (!TextUtils.isEmpty(key2) && (list == null || !list.contains(key2))) {
                    Intrinsics.checkNotNullExpressionValue(key2, "key");
                    map2.put(key2, object2.get(key2));
                }
            }
            if (map.size() != map2.size()) {
                HashMap<String, String> data5 = compareResult.getData();
                Intrinsics.checkNotNullExpressionValue(data5, "result.data");
                data5.put("missKey", str);
                HashMap<String, String> data6 = compareResult.getData();
                Intrinsics.checkNotNullExpressionValue(data6, "result.data");
                data6.put("missMsg", "diffSize");
                HashMap<String, String> data7 = compareResult.getData();
                Intrinsics.checkNotNullExpressionValue(data7, "result.data");
                data7.put("prefetchValue", JSON.toJSONString(map));
                HashMap<String, String> data8 = compareResult.getData();
                Intrinsics.checkNotNullExpressionValue(data8, "result.data");
                data8.put("realValue", JSON.toJSONString(map2));
                return false;
            }
            for (String str6 : map.keySet()) {
                Object obj = map.get(str6);
                Object obj2 = map2.get(str6);
                if (obj != null && obj2 != null) {
                    if (!Intrinsics.areEqual(obj.getClass(), obj2.getClass())) {
                        HashMap<String, String> data9 = compareResult.getData();
                        Intrinsics.checkNotNullExpressionValue(data9, str5);
                        data9.put("missKey", str6);
                        HashMap<String, String> data10 = compareResult.getData();
                        Intrinsics.checkNotNullExpressionValue(data10, str5);
                        data10.put("missMsg", "diffType");
                        HashMap<String, String> data11 = compareResult.getData();
                        Intrinsics.checkNotNullExpressionValue(data11, str5);
                        data11.put("prefetchValue", obj.getClass().toString());
                        HashMap<String, String> data12 = compareResult.getData();
                        Intrinsics.checkNotNullExpressionValue(data12, str5);
                        data12.put("realValue", obj2.getClass().toString());
                        return false;
                    }
                }
                HashMap map3 = map2;
                HashMap map4 = map;
                str4 = str5;
                try {
                    if (!compareJsonStr(str6, String.valueOf(map.get(str6)), String.valueOf(map2.get(str6)), list, compareResult)) {
                        return false;
                    }
                    map = map4;
                    str5 = str4;
                    map2 = map3;
                } catch (Throwable unused) {
                    HashMap<String, String> data13 = compareResult.getData();
                    Intrinsics.checkNotNullExpressionValue(data13, str4);
                    data13.put("missKey", str);
                    HashMap<String, String> data14 = compareResult.getData();
                    Intrinsics.checkNotNullExpressionValue(data14, str4);
                    data14.put("missMsg", "parseError");
                    HashMap<String, String> data15 = compareResult.getData();
                    Intrinsics.checkNotNullExpressionValue(data15, str4);
                    data15.put("prefetchValue", str2);
                    HashMap<String, String> data16 = compareResult.getData();
                    Intrinsics.checkNotNullExpressionValue(data16, str4);
                    data16.put("realValue", str3);
                    return false;
                }
            }
            return true;
        } catch (Throwable unused2) {
            str4 = "result.data";
        }
    }

    /* JADX INFO: compiled from: MtopComparator.kt */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

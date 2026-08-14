package com.taobao.android.tbabilitykit;

import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.abilitykit.mega.Mapper;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppMonitorMapper.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AppMonitorMapper implements Mapper {
    @Override // com.taobao.android.abilitykit.mega.Mapper
    @NotNull
    public ExecuteResult convertResultWithAsyncCall(@NotNull ExecuteResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return result;
    }

    @Override // com.taobao.android.abilitykit.mega.Mapper
    @NotNull
    public ExecuteResult convertResultWithSyncCall(@NotNull ExecuteResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return result;
    }

    @Override // com.taobao.android.abilitykit.mega.Mapper
    @Nullable
    public JSONObject convertParams(@Nullable JSONObject jSONObject) {
        Map linkedHashMap;
        Map<String, ? extends Object> mapValue = MegaUtils.getMapValue(jSONObject, "data");
        if (jSONObject != null && mapValue != null) {
            replaceKey(jSONObject, "point", "monitorPoint");
            replaceKey(jSONObject, mapValue, "errorCode", "errorCode");
            replaceKey(jSONObject, mapValue, MediationConstant.KEY_ERROR_MSG, ErrorMessageInfo.KEY);
            replaceKey(jSONObject, mapValue, "value", "value");
            if (mapValue.containsKey("arg")) {
                Map<String, Object> mapValueOrDefault = MegaUtils.getMapValueOrDefault(jSONObject, "args");
                if (mapValueOrDefault == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(mapValueOrDefault)) == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put("_dx_arg_", MegaUtils.getStringValue(mapValue, "arg", ""));
                jSONObject.put("args", linkedHashMap);
            }
            jSONObject.remove("data");
        }
        return jSONObject;
    }

    private final void replaceKey(JSONObject jSONObject, String str, String str2) {
        if (jSONObject.containsKey(str)) {
            jSONObject.put(str2, jSONObject.get(str));
            jSONObject.remove(str);
        }
    }

    private final void replaceKey(JSONObject jSONObject, Map<String, ? extends Object> map, String str, String str2) {
        if (map.containsKey(str)) {
            jSONObject.put(str2, map.get(str));
        }
    }
}

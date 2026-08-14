package com.taobao.themis.utils;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSJsonExt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000e\u001a\u00020\r*\u00020\r2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\t¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m86443d2 = {"Lcom/alibaba/fastjson/JSONObject;", "", "key", "", "getBooleanSafely", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;)Ljava/lang/Boolean;", "default", "getBooleanWithDefault", "(Lcom/alibaba/fastjson/JSONObject;Ljava/lang/String;Z)Z", "Lkotlin/Function1;", "replacement", "processJsonObject", "(Lcom/alibaba/fastjson/JSONObject;Lkotlin/jvm/functions/Function1;)Lcom/alibaba/fastjson/JSONObject;", "Lcom/alibaba/fastjson/JSONArray;", "processJsonArray", "(Lcom/alibaba/fastjson/JSONArray;Lkotlin/jvm/functions/Function1;)Lcom/alibaba/fastjson/JSONArray;", "themis_utils_release"}, m86444k = 2, m86445mv = {1, 6, 0})
public final class TMSJsonExtKt {
    @Nullable
    public static final Boolean getBooleanSafely(@NotNull JSONObject jSONObject, @NotNull String key) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = jSONObject.get(key);
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            return Boolean.valueOf(Boolean.parseBoolean((String) obj));
        }
        return null;
    }

    public static final boolean getBooleanWithDefault(@NotNull JSONObject jSONObject, @NotNull String key, boolean z) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Boolean bool = jSONObject.getBoolean(key);
            return bool == null ? z : bool.booleanValue();
        } catch (Exception unused) {
            return z;
        }
    }

    @NotNull
    public static final JSONObject processJsonObject(@NotNull JSONObject jSONObject, @NotNull Function1<? super String, String> replacement) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        JSONObject jSONObject2 = new JSONObject();
        for (String key : jSONObject.keySet()) {
            Intrinsics.checkNotNullExpressionValue(key, "key");
            String strInvoke = replacement.invoke(key);
            Object obj = jSONObject.get(key);
            if (obj instanceof JSONObject) {
                jSONObject2.put(strInvoke, processJsonObject((JSONObject) obj, replacement));
            } else if (obj instanceof JSONArray) {
                jSONObject2.put(strInvoke, processJsonArray((JSONArray) obj, replacement));
            } else if (obj instanceof String) {
                jSONObject2.put(strInvoke, replacement.invoke(obj));
            } else {
                jSONObject2.put(strInvoke, replacement.invoke(String.valueOf(obj)));
            }
        }
        return jSONObject2;
    }

    @NotNull
    public static final JSONArray processJsonArray(@NotNull JSONArray jSONArray, @NotNull Function1<? super String, String> replacement) {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        Intrinsics.checkNotNullParameter(replacement, "replacement");
        JSONArray jSONArray2 = new JSONArray();
        int size = jSONArray.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            Object obj = jSONArray.get(i);
            if (obj instanceof JSONObject) {
                jSONArray2.add(processJsonObject((JSONObject) obj, replacement));
            } else if (obj instanceof JSONArray) {
                jSONArray2.add(processJsonArray((JSONArray) obj, replacement));
            } else if (obj instanceof String) {
                jSONArray2.add(replacement.invoke(obj));
            } else {
                jSONArray2.add(replacement.invoke(obj.toString()));
            }
            i = i2;
        }
        return jSONArray2;
    }
}

package com.taobao.android.stdpop.api;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: StdPopNativeParams.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class StdPopNativeParams extends JSONObject {
    @Override // com.alibaba.fastjson.JSONObject, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj == null || (obj instanceof String)) {
            return containsKey((String) obj);
        }
        return false;
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    @Override // com.alibaba.fastjson.JSONObject, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Object>> entrySet() {
        return getEntries();
    }

    @Override // com.alibaba.fastjson.JSONObject, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj == null || (obj instanceof String)) {
            return get((String) obj);
        }
        return null;
    }

    public /* bridge */ Object get(String str) {
        return super.get((Object) str);
    }

    public /* bridge */ Set getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set getKeys() {
        return super.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return (obj == null || (obj instanceof String)) ? getOrDefault((String) obj, obj2) : obj2;
    }

    public /* bridge */ Object getOrDefault(String str, Object obj) {
        return super.getOrDefault((Object) str, obj);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection getValues() {
        return super.values();
    }

    @Override // com.alibaba.fastjson.JSONObject, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // com.alibaba.fastjson.JSONObject, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj == null || (obj instanceof String)) {
            return remove((String) obj);
        }
        return null;
    }

    public /* bridge */ Object remove(String str) {
        return super.remove((Object) str);
    }

    @Override // java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (obj == null || (obj instanceof String)) {
            return remove((String) obj, obj2);
        }
        return false;
    }

    public /* bridge */ boolean remove(String str, Object obj) {
        return super.remove((Object) str, obj);
    }

    @Override // com.alibaba.fastjson.JSONObject, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // com.alibaba.fastjson.JSONObject, java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public StdPopNativeParams(@NotNull JSONObject popConfig) {
        Intrinsics.checkNotNullParameter(popConfig, "popConfig");
        put(AKPopParams.KEY_POP_CONFIG, popConfig);
    }

    @NotNull
    public final StdPopNativeParams extConfig(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            put(AKPopParams.KEY_EXT_CONFIG, jSONObject);
        }
        return this;
    }

    @NotNull
    public final StdPopNativeParams popId(@Nullable String str) {
        if (str != null) {
            put(AKPopParams.KEY_POP_ID, str);
        }
        return this;
    }

    @NotNull
    public final StdPopNativeParams url(@Nullable String str) {
        put("url", str);
        return this;
    }

    @NotNull
    public final StdPopNativeParams bizId(@Nullable String str) {
        if (str != null) {
            put("bizId", str);
        }
        return this;
    }

    @NotNull
    public final StdPopNativeParams namespace(@Nullable String str) {
        if (str != null) {
            put("namespace", str);
        }
        return this;
    }
}

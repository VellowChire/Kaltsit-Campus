package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CacheTracker.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class CacheTrackerCacheStatParams {

    @JvmField
    @Nullable
    public List<CacheTrackerResource> resources;

    public CacheTrackerCacheStatParams() {
    }

    public CacheTrackerCacheStatParams(@Nullable Map<String, ? extends Object> map) {
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "resources");
        ArrayList arrayList = null;
        if (listValueOrDefault != null) {
            List<Object> list = listValueOrDefault;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (Object obj : list) {
                try {
                    arrayList2.add(new CacheTrackerResource((Map) (obj instanceof Map ? obj : null)));
                } catch (Exception e) {
                    throw new RuntimeException("resources 参数类型错误，必须是 List<CacheTrackerResource> 类型！" + e.getMessage());
                }
            }
            arrayList = arrayList2;
        }
        this.resources = arrayList;
    }
}

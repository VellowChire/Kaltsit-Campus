package com.alibaba.ability.map;

import android.util.Log;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CategoryMapCenter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001d\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0002\u0010\rJ\u001c\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\f\u001a\u00020\u0006H\u0002J \u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u00110\u00102\u0006\u0010\f\u001a\u00020\u0006J#\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00062\u0014\u0010\u0017\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u0007J\u0006\u0010\u0018\u001a\u00020\u0013J\u000e\u0010\u0018\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u0006R(\u0010\u0004\u001a\u001c\u0012\u0004\u0012\u00020\u0006\u0012\u0012\u0012\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\b0\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\t\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00028\u00000\u00050\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/alibaba/ability/map/CategoryMapCenter;", "T", "", "()V", "nsBuilderClsMap", "", "", "Ljava/lang/Class;", "Lcom/alibaba/ability/map/IMapBuilder;", "objMap", "get", "key", "category", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;", "getMap", "getPairs", "", "Lkotlin/Pair;", "put", "", "value", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "putMapBuilder", "mapBuilder", "release", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public class CategoryMapCenter<T> {
    private final Map<String, Class<? extends IMapBuilder<T>>> nsBuilderClsMap = new LinkedHashMap();
    private Map<String, Map<String, T>> objMap = new LinkedHashMap();

    @Nullable
    public final T get(@NotNull String key, @NotNull String category) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(category, "category");
        return getMap(category).get(key);
    }

    public final void put(@NotNull String key, @NotNull String category, @NotNull T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(value, "value");
        Map<String, T> map = getMap(category);
        map.put(key, value);
        this.objMap.put(category, map);
    }

    public final void putMapBuilder(@NotNull String category, @NotNull Class<? extends IMapBuilder<T>> mapBuilder) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(mapBuilder, "mapBuilder");
        this.nsBuilderClsMap.put(category, mapBuilder);
    }

    private final Map<String, T> getMap(String category) {
        Class<? extends IMapBuilder<T>> cls;
        if (!this.objMap.containsKey(category) && (cls = this.nsBuilderClsMap.get(category)) != null) {
            try {
                this.objMap.put(category, MapsKt__MapsKt.toMutableMap(cls.newInstance().buildMap()));
                Unit unit = Unit.INSTANCE;
            } catch (Exception e) {
                Log.e("NsCenter", "ms map build exp : " + e);
            }
        }
        Map<String, T> map = this.objMap.get(category);
        return map != null ? map : new LinkedHashMap();
    }

    @NotNull
    public final List<Pair<String, T>> getPairs(@NotNull String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return MapsKt___MapsKt.toList(getMap(category));
    }

    public final void release() {
        this.objMap = new LinkedHashMap();
    }

    public final void release(@NotNull String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.objMap.remove(category);
    }
}

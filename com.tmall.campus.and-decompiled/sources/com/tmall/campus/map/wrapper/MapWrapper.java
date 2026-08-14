package com.tmall.campus.map.wrapper;

import com.amap.api.maps.AMap;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MapWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/map/wrapper/MapWrapper;", "", "Lcom/amap/api/maps/AMap;", AtomString.ATOM_EXT_map, "Lcom/amap/api/maps/AMap;", "getMap", "()Lcom/amap/api/maps/AMap;", "<init>", "(Lcom/amap/api/maps/AMap;)V", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public abstract class MapWrapper {

    @NotNull
    public final AMap map;

    public MapWrapper(@NotNull AMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.map = map;
    }

    @NotNull
    public final AMap getMap() {
        return this.map;
    }
}

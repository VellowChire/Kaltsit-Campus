package com.tmall.campus.map.wrapper.impl;

import com.amap.api.maps.AMap;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.wrapper.MapWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IconMarker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ-\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/map/wrapper/impl/IconMarker;", "Lcom/tmall/campus/map/wrapper/MapWrapper;", "Ljava/util/ArrayList;", "Lcom/amap/api/maps/model/MarkerOptions;", "Lkotlin/collections/ArrayList;", "markerOptionsList", "", "Lcom/amap/api/maps/model/Marker;", "mark", "(Ljava/util/ArrayList;)Ljava/util/List;", "Lcom/amap/api/maps/AMap;", AtomString.ATOM_EXT_map, "<init>", "(Lcom/amap/api/maps/AMap;)V", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class IconMarker extends MapWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IconMarker(@NotNull AMap map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Nullable
    public final List<Marker> mark(@NotNull ArrayList<MarkerOptions> markerOptionsList) {
        Intrinsics.checkNotNullParameter(markerOptionsList, "markerOptionsList");
        return getMap().addMarkers(markerOptionsList, false);
    }
}

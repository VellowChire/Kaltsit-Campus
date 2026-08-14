package com.tmall.campus.map.wrapper.impl;

import com.amap.api.maps.AMap;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.wrapper.MapWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CenterSwitcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001d\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/map/wrapper/impl/CenterSwitcher;", "Lcom/tmall/campus/map/wrapper/MapWrapper;", AtomString.ATOM_EXT_map, "Lcom/amap/api/maps/AMap;", "(Lcom/amap/api/maps/AMap;)V", "switchTo", "", "latLng", "Lcom/amap/api/maps/model/LatLng;", "zoomLevel", "", "(Lcom/amap/api/maps/model/LatLng;Ljava/lang/Float;)V", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CenterSwitcher extends MapWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenterSwitcher(@NotNull AMap map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public final void switchTo(@NotNull LatLng latLng, @Nullable Float zoomLevel) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        getMap().moveCamera(CameraUpdateFactory.newCameraPosition(new CameraPosition(latLng, zoomLevel != null ? zoomLevel.floatValue() : 16.0f, 0.0f, 0.0f)));
    }
}

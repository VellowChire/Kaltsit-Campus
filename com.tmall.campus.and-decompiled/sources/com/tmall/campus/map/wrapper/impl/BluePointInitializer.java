package com.tmall.campus.map.wrapper.impl;

import com.amap.api.maps.AMap;
import com.amap.api.maps.model.MyLocationStyle;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.wrapper.MapWrapper;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BluePointInitializer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/map/wrapper/impl/BluePointInitializer;", "Lcom/tmall/campus/map/wrapper/MapWrapper;", AtomString.ATOM_EXT_map, "Lcom/amap/api/maps/AMap;", "(Lcom/amap/api/maps/AMap;)V", "init", "", "showLocation", "", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BluePointInitializer extends MapWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BluePointInitializer(@NotNull AMap map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public final void init(boolean showLocation) {
        MyLocationStyle myLocationStyle = new MyLocationStyle();
        getMap().getUiSettings().setMyLocationButtonEnabled(false);
        myLocationStyle.myLocationType(1);
        myLocationStyle.showMyLocation(showLocation);
        myLocationStyle.strokeColor(0);
        myLocationStyle.radiusFillColor(0);
        myLocationStyle.myLocationType(5);
        getMap().setMyLocationStyle(myLocationStyle);
        getMap().setMyLocationEnabled(true);
    }
}

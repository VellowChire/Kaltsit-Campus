package com.tmall.campus.map.wrapper.impl;

import com.amap.api.maps.AMap;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.wrapper.MapWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: PathDrawer.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006J\u001e\u0010\u0005\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/map/wrapper/impl/PathDrawer;", "Lcom/tmall/campus/map/wrapper/MapWrapper;", AtomString.ATOM_EXT_map, "Lcom/amap/api/maps/AMap;", "(Lcom/amap/api/maps/AMap;)V", MediationConstant.RIT_TYPE_DRAW, "", "Lcom/amap/api/maps/model/Polyline;", "polylineOptionsList", "Lcom/amap/api/maps/model/PolylineOptions;", "", "arr", "Lorg/json/JSONArray;", "width", "", "color", "", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPathDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathDrawer.kt\ncom/tmall/campus/map/wrapper/impl/PathDrawer\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,40:1\n1855#2,2:41\n*S KotlinDebug\n*F\n+ 1 PathDrawer.kt\ncom/tmall/campus/map/wrapper/impl/PathDrawer\n*L\n35#1:41,2\n*E\n"})
public final class PathDrawer extends MapWrapper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PathDrawer(@NotNull AMap map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    public final void draw(@NotNull JSONArray arr, float width, int color) {
        Intrinsics.checkNotNullParameter(arr, "arr");
        ArrayList arrayList = new ArrayList();
        int length = arr.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = arr.getJSONObject(i);
            arrayList.add(new LatLng(jSONObject.getDouble("lat"), jSONObject.getDouble("lng")));
        }
        getMap().addPolyline(new PolylineOptions().addAll(arrayList).width(width).color(color));
    }

    @NotNull
    public final List<Polyline> draw(@NotNull List<PolylineOptions> polylineOptionsList) {
        Intrinsics.checkNotNullParameter(polylineOptionsList, "polylineOptionsList");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = polylineOptionsList.iterator();
        while (it.hasNext()) {
            arrayList.add(getMap().addPolyline((PolylineOptions) it.next()));
        }
        return arrayList;
    }
}

package com.tmall.campus.map.bean.mapper;

import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.PolylineOptions;
import com.tmall.campus.map.bean.MarkerInfo;
import com.tmall.campus.map.bean.PolylineInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.ResourceUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PolylineOptionsMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/map/bean/mapper/PolylineOptionsMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/amap/api/maps/model/PolylineOptions;", "Lcom/tmall/campus/map/bean/PolylineInfo;", "()V", "transform", "data", "index", "", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPolylineOptionsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolylineOptionsMapper.kt\ncom/tmall/campus/map/bean/mapper/PolylineOptionsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,22:1\n1855#2,2:23\n1#3:25\n*S KotlinDebug\n*F\n+ 1 PolylineOptionsMapper.kt\ncom/tmall/campus/map/bean/mapper/PolylineOptionsMapper\n*L\n14#1:23,2\n*E\n"})
public final class PolylineOptionsMapper extends BaseMapper<PolylineOptions, PolylineInfo> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public PolylineOptions transform(@NotNull PolylineInfo data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        List<MarkerInfo> points = data.getPoints();
        if (points != null) {
            for (MarkerInfo markerInfo : points) {
                arrayList.add(new LatLng(markerInfo.getLatitude(), markerInfo.getLongitude()));
            }
        }
        PolylineOptions polylineOptions = new PolylineOptions();
        Resource resource = Resource.INSTANCE;
        String color = data.getColor();
        PolylineOptions polylineOptionsWidth = polylineOptions.color(Resource.safeParseColor$default(resource, color != null ? ResourceUtils.INSTANCE.rgbaToArgb(color) : null, 0, 2, null)).addAll(arrayList).width(data.getWidth() != null ? r8.intValue() : 10.0f);
        Intrinsics.checkNotNullExpressionValue(polylineOptionsWidth, "width(...)");
        return polylineOptionsWidth;
    }
}

package com.tmall.campus.map.bean.mapper;

import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.PolygonOptions;
import com.tmall.campus.map.bean.MarkerInfo;
import com.tmall.campus.map.bean.PolygonInfo;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.ResourceUtils;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PolygonOptionsMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/map/bean/mapper/PolygonOptionsMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/amap/api/maps/model/PolygonOptions;", "Lcom/tmall/campus/map/bean/PolygonInfo;", "()V", "transform", "data", "index", "", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPolygonOptionsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PolygonOptionsMapper.kt\ncom/tmall/campus/map/bean/mapper/PolygonOptionsMapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1855#2,2:28\n1#3:30\n*S KotlinDebug\n*F\n+ 1 PolygonOptionsMapper.kt\ncom/tmall/campus/map/bean/mapper/PolygonOptionsMapper\n*L\n16#1:28,2\n*E\n"})
public final class PolygonOptionsMapper extends BaseMapper<PolygonOptions, PolygonInfo> {
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public PolygonOptions transform(@NotNull PolygonInfo data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        ArrayList arrayList = new ArrayList();
        List<MarkerInfo> points = data.getPoints();
        if (points != null) {
            for (MarkerInfo markerInfo : points) {
                arrayList.add(new LatLng(markerInfo.getLatitude(), markerInfo.getLongitude()));
            }
        }
        PolygonOptions polygonOptionsAddAll = new PolygonOptions().addAll(arrayList);
        String fillColor = data.getFillColor();
        PolygonOptions polygonOptionsFillColor = polygonOptionsAddAll.fillColor(fillColor != null ? Resource.safeParseColor$default(Resource.INSTANCE, ResourceUtils.INSTANCE.rgbaToArgb(fillColor), 0, 2, null) : 0);
        Integer strokeWidth = data.getStrokeWidth();
        PolygonOptions polygonOptionsStrokeWidth = polygonOptionsFillColor.strokeWidth(strokeWidth != null ? UnitExtensionsKt.getDp(strokeWidth.intValue()) : 10.0f);
        String strokeColor = data.getStrokeColor();
        PolygonOptions polygonOptionsStrokeColor = polygonOptionsStrokeWidth.strokeColor(strokeColor != null ? Resource.safeParseColor$default(Resource.INSTANCE, ResourceUtils.INSTANCE.rgbaToArgb(strokeColor), 0, 2, null) : -16776961);
        Intrinsics.checkNotNullExpressionValue(polygonOptionsStrokeColor, "strokeColor(...)");
        return polygonOptionsStrokeColor;
    }
}

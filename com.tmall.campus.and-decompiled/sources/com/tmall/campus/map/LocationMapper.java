package com.tmall.campus.map;

import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.model.LatLng;
import com.amap.api.services.core.PoiItem;
import com.tmall.campus.route.bean.LocationInfo;
import com.tmall.campus.utils.BaseMapper;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: LocationMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/map/LocationMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/tmall/campus/route/bean/LocationInfo;", "Lcom/amap/api/services/core/PoiItem;", "currentPoint", "Lcom/amap/api/maps/model/LatLng;", "(Lcom/amap/api/maps/model/LatLng;)V", "transform", "data", "index", "", "transformDistance", "", "startPoint", "endPoint", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LocationMapper extends BaseMapper<LocationInfo, PoiItem> {

    @NotNull
    public final LatLng currentPoint;

    public LocationMapper(@NotNull LatLng currentPoint) {
        Intrinsics.checkNotNullParameter(currentPoint, "currentPoint");
        this.currentPoint = currentPoint;
    }

    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    public LocationInfo transform(@NotNull PoiItem data, int index) {
        Intrinsics.checkNotNullParameter(data, "data");
        String title = data.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        return new LocationInfo(title, data.getLatLonPoint().getLatitude(), data.getLatLonPoint().getLongitude(), transformDistance(new LatLng(data.getLatLonPoint().getLatitude(), data.getLatLonPoint().getLongitude()), this.currentPoint), data.getSnippet());
    }

    public final String transformDistance(LatLng startPoint, LatLng endPoint) {
        int iCalculateLineDistance = (int) AMapUtils.calculateLineDistance(startPoint, endPoint);
        if (iCalculateLineDistance >= 1000) {
            DecimalFormat decimalFormat = new DecimalFormat("##########.#");
            decimalFormat.setRoundingMode(RoundingMode.CEILING);
            return decimalFormat.format(Float.valueOf(iCalculateLineDistance / 1000.0f)) + "公里";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(iCalculateLineDistance);
        sb.append((char) 31859);
        return sb.toString();
    }
}

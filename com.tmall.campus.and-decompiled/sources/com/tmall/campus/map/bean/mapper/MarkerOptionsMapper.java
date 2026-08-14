package com.tmall.campus.map.bean.mapper;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.MarkerOptions;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.R$drawable;
import com.tmall.campus.map.bean.MarkerInfo;
import com.tmall.campus.map.bean.MarkerType;
import com.tmall.campus.utils.BaseMapper;
import com.tmall.campus.utils.extensions.UnitExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MarkerOptionsMapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/map/bean/mapper/MarkerOptionsMapper;", "Lcom/tmall/campus/utils/BaseMapper;", "Lcom/amap/api/maps/model/MarkerOptions;", "Lcom/tmall/campus/map/bean/MarkerInfo;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "transform", "data", "index", "", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMarkerOptionsMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkerOptionsMapper.kt\ncom/tmall/campus/map/bean/mapper/MarkerOptionsMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,43:1\n1#2:44\n*E\n"})
public final class MarkerOptionsMapper extends BaseMapper<MarkerOptions, MarkerInfo> {

    @NotNull
    public final Context context;

    public MarkerOptionsMapper(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    @Override // com.tmall.campus.utils.BaseMapper
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MarkerOptions transform(@NotNull MarkerInfo data, int index) {
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(data, "data");
        String type = data.getType();
        if (Intrinsics.areEqual(type, MarkerType.START.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_start);
        } else if (Intrinsics.areEqual(type, MarkerType.END.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_end);
        } else if (Intrinsics.areEqual(type, MarkerType.VEHICLE.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_vehicle);
        } else if (Intrinsics.areEqual(type, MarkerType.PARKING.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_parking);
        } else if (Intrinsics.areEqual(type, MarkerType.NO_STOPPING.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_no_parking);
        } else if (Intrinsics.areEqual(type, MarkerType.SCOOTER.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_scooter);
        } else if (Intrinsics.areEqual(type, MarkerType.NO_RUNNING.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_no_running);
        } else if (Intrinsics.areEqual(type, MarkerType.BICYCLE.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_bicycle);
        } else if (Intrinsics.areEqual(type, MarkerType.CABINET.getValue())) {
            numValueOf = Integer.valueOf(R$drawable.ic_cabinet);
        } else {
            numValueOf = Intrinsics.areEqual(type, MarkerType.CHANGE_CAR_PARKING.getValue()) ? Integer.valueOf(R$drawable.ic_change_car_parking) : null;
        }
        ImageView imageView = new ImageView(this.context);
        Integer width = data.getWidth();
        if (width != null) {
            int iIntValue = width.intValue();
            Integer height = data.getHeight();
            layoutParams = height != null ? new ViewGroup.LayoutParams((int) UnitExtensionsKt.getDp(iIntValue), (int) UnitExtensionsKt.getDp(height.intValue())) : null;
        }
        imageView.setLayoutParams(layoutParams);
        imageView.setImageResource(numValueOf != null ? numValueOf.intValue() : R$drawable.ic_parking);
        MarkerOptions markerOptionsPeriod = new MarkerOptions().icon(BitmapDescriptorFactory.fromView(imageView)).period(index);
        MarkerInfo.CallOut callout = data.getCallout();
        MarkerOptions markerOptionsDraggable = markerOptionsPeriod.snippet(callout != null ? callout.getContent() : null).position(new LatLng(data.getLatitude(), data.getLongitude())).draggable(false);
        Intrinsics.checkNotNullExpressionValue(markerOptionsDraggable, "draggable(...)");
        return markerOptionsDraggable;
    }
}

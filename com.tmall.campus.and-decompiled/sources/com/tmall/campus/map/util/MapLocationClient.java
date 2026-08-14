package com.tmall.campus.map.util;

import android.content.Context;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.maps.model.LatLng;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MapLocationClient.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\bJ\u0012\u0010\u000e\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\b2\u0014\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006R\u001e\u0010\u0005\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/map/util/MapLocationClient;", "Lcom/amap/api/location/AMapLocationListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "listener", "Lkotlin/Function1;", "Lcom/amap/api/maps/model/LatLng;", "", "locationClient", "Lcom/amap/api/location/AMapLocationClient;", "locationOptions", "Lcom/amap/api/location/AMapLocationClientOption;", "destroy", "onLocationChanged", "amapLocation", "Lcom/amap/api/location/AMapLocation;", "startLocation", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MapLocationClient implements AMapLocationListener {

    @Nullable
    public Function1<? super LatLng, Unit> listener;

    @NotNull
    public AMapLocationClient locationClient;

    @NotNull
    public final AMapLocationClientOption locationOptions;

    public MapLocationClient(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.locationClient = new AMapLocationClient(context);
        AMapLocationClientOption aMapLocationClientOption = new AMapLocationClientOption();
        this.locationOptions = aMapLocationClientOption;
        aMapLocationClientOption.setLocationMode(AMapLocationClientOption.AMapLocationMode.Hight_Accuracy);
        aMapLocationClientOption.setOnceLocation(true);
        aMapLocationClientOption.setOnceLocationLatest(true);
        this.locationClient.setLocationListener(this);
    }

    public final void startLocation(@NotNull Function1<? super LatLng, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.locationClient.setLocationOption(this.locationOptions);
        this.locationClient.startLocation();
        this.listener = listener;
    }

    @Override // com.amap.api.location.AMapLocationListener
    public void onLocationChanged(@Nullable AMapLocation amapLocation) {
        if (amapLocation != null) {
            if (amapLocation.getErrorCode() == 0) {
                Function1<? super LatLng, Unit> function1 = this.listener;
                if (function1 != null) {
                    function1.invoke(new LatLng(amapLocation.getLatitude(), amapLocation.getLongitude()));
                    return;
                }
                return;
            }
            Logger.e$default(Logger.INSTANCE, "AmapError", "location Error, ErrCode:" + amapLocation.getErrorCode() + ", errInfo:" + amapLocation.getErrorInfo(), null, 4, null);
            Function1<? super LatLng, Unit> function12 = this.listener;
            if (function12 != null) {
                function12.invoke(null);
            }
        }
    }

    public final void destroy() {
        this.locationClient.stopLocation();
        this.locationClient.onDestroy();
    }
}

package com.tmall.campus.map.overlay;

import android.content.Context;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.PolylineOptions;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.RidePath;
import com.amap.api.services.route.RideStep;
import com.tmall.campus.map.util.AMapServicesUtil;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class RideRouteOverlay extends RouteOverlay {
    public PolylineOptions mPolylineOptions;
    public final RidePath ridePath;
    public BitmapDescriptor walkStationDescriptor;

    public RideRouteOverlay(Context context, AMap aMap, RidePath ridePath, LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        super(context);
        this.walkStationDescriptor = null;
        this.mAMap = aMap;
        this.ridePath = ridePath;
        this.startPoint = AMapServicesUtil.convertToLatLng(latLonPoint);
        this.endPoint = AMapServicesUtil.convertToLatLng(latLonPoint2);
    }

    public void addToMap() {
        initPolylineOptions();
        try {
            List<RideStep> steps = this.ridePath.getSteps();
            for (int i = 0; i < steps.size(); i++) {
                RideStep rideStep = steps.get(i);
                AMapServicesUtil.convertToLatLng(rideStep.getPolyline().get(0));
                addRidePolyLines(rideStep);
            }
            showPolyline();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void addRidePolyLines(RideStep rideStep) {
        this.mPolylineOptions.addAll(AMapServicesUtil.convertArrList(rideStep.getPolyline()));
    }

    public final void initPolylineOptions() {
        if (this.walkStationDescriptor == null) {
            this.walkStationDescriptor = BitmapDescriptorFactory.defaultMarker();
        }
        this.mPolylineOptions = null;
        PolylineOptions polylineOptions = new PolylineOptions();
        this.mPolylineOptions = polylineOptions;
        polylineOptions.color(getDriveColor()).width(getRouteWidth());
    }

    public final void showPolyline() {
        addPolyLine(this.mPolylineOptions);
    }
}

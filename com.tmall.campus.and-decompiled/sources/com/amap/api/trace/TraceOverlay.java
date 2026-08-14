package com.amap.api.trace;

import com.amap.api.maps.AMap;
import com.amap.api.maps.CameraUpdateFactory;
import com.amap.api.maps.model.BitmapDescriptorFactory;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.LatLngBounds;
import com.amap.api.maps.model.Polyline;
import com.amap.api.maps.model.PolylineOptions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TraceOverlay {
    public static final int TRACE_STATUS_FAILURE = 3;
    public static final int TRACE_STATUS_FINISH = 2;
    public static final int TRACE_STATUS_PREPARE = 4;
    public static final int TRACE_STATUS_PROCESSING = 1;

    /* JADX INFO: renamed from: a */
    private Polyline f10140a;

    /* JADX INFO: renamed from: b */
    private PolylineOptions f10141b;

    /* JADX INFO: renamed from: c */
    private AMap f10142c;

    /* JADX INFO: renamed from: d */
    private List<LatLng> f10143d;

    /* JADX INFO: renamed from: e */
    private int f10144e;

    /* JADX INFO: renamed from: f */
    private int f10145f;

    /* JADX INFO: renamed from: g */
    private int f10146g;

    public TraceOverlay(AMap aMap, List<LatLng> list) {
        this.f10143d = new ArrayList();
        this.f10144e = 4;
        this.f10142c = aMap;
        m7150a();
        this.f10143d = list;
        this.f10141b.addAll(list);
        this.f10140a = aMap.addPolyline(this.f10141b);
    }

    public TraceOverlay(AMap aMap) {
        this.f10143d = new ArrayList();
        this.f10144e = 4;
        this.f10142c = aMap;
        m7150a();
    }

    public void add(List<LatLng> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.f10143d.addAll(list);
        m7150a();
        if (this.f10140a == null) {
            this.f10140a = this.f10142c.addPolyline(this.f10141b);
        }
        Polyline polyline = this.f10140a;
        if (polyline != null) {
            polyline.setPoints(this.f10143d);
        }
    }

    public void remove() {
        Polyline polyline = this.f10140a;
        if (polyline != null) {
            polyline.remove();
        }
    }

    public void setProperCamera(List<LatLng> list) {
        LatLngBounds.Builder builder = LatLngBounds.builder();
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<LatLng> it = list.iterator();
        while (it.hasNext()) {
            builder.include(it.next());
        }
        try {
            this.f10142c.moveCamera(CameraUpdateFactory.newLatLngBounds(builder.build(), 20));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void zoopToSpan() {
        setProperCamera(this.f10141b.getPoints());
    }

    /* JADX INFO: renamed from: a */
    private PolylineOptions m7150a() {
        if (this.f10141b == null) {
            PolylineOptions polylineOptions = new PolylineOptions();
            this.f10141b = polylineOptions;
            polylineOptions.setCustomTexture(BitmapDescriptorFactory.fromAsset("tracelinetexture.png"));
            this.f10141b.width(40.0f);
        }
        return this.f10141b;
    }

    public int getTraceStatus() {
        return this.f10144e;
    }

    public void setTraceStatus(int i) {
        this.f10144e = i;
    }

    public int getDistance() {
        return this.f10145f;
    }

    public void setDistance(int i) {
        this.f10145f = i;
    }

    public int getWaitTime() {
        return this.f10146g;
    }

    public void setWaitTime(int i) {
        this.f10146g = i;
    }
}

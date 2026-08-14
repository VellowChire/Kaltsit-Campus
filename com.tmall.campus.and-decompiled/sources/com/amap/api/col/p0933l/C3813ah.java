package com.amap.api.col.p0933l;

import android.graphics.Point;
import android.util.Pair;
import com.autonavi.amap.api.mapcore.IGLMapState;
import com.autonavi.amap.mapcore.AbstractCameraUpdateMessage;
import com.autonavi.amap.mapcore.IPoint;

/* JADX INFO: renamed from: com.amap.api.col.3l.ah */
/* JADX INFO: compiled from: AbstractCameraBoundsMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3813ah extends AbstractCameraUpdateMessage {
    @Override // com.autonavi.amap.mapcore.AbstractCameraUpdateMessage
    public final void mergeCameraUpdateDelegate(AbstractCameraUpdateMessage abstractCameraUpdateMessage) {
    }

    @Override // com.autonavi.amap.mapcore.AbstractCameraUpdateMessage
    public final void runCameraUpdate(IGLMapState iGLMapState) {
        Pair<Float, IPoint> pairM3939a = C3908dx.m3939a(this, this.mapConfig);
        if (pairM3939a == null) {
            return;
        }
        iGLMapState.setMapZoomer(((Float) pairM3939a.first).floatValue());
        Object obj = pairM3939a.second;
        iGLMapState.setMapGeoCenter(((Point) ((IPoint) obj)).x, ((Point) ((IPoint) obj)).y);
        iGLMapState.setCameraDegree(0.0f);
        iGLMapState.setMapAngle(0.0f);
    }
}

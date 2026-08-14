package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRouteSearchV2;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RouteSearchV2;
import com.amap.api.services.route.WalkRouteResultV2;

/* JADX INFO: renamed from: com.amap.api.col.s.bn */
/* JADX INFO: compiled from: RouteSearchCoreV2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4157bn implements IRouteSearchV2 {

    /* JADX INFO: renamed from: a */
    public RouteSearchV2.OnRouteSearchListener f8276a;

    /* JADX INFO: renamed from: b */
    public Context f8277b;

    /* JADX INFO: renamed from: c */
    public Handler f8278c;

    public C4157bn(Context context) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8277b = context.getApplicationContext();
        this.f8278c = HandlerC4260u.m6747a();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5891a(RouteSearchV2.FromAndTo fromAndTo) {
        return (fromAndTo == null || fromAndTo.getFrom() == null || fromAndTo.getTo() == null) ? false : true;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void setRouteSearchListener(RouteSearchV2.OnRouteSearchListener onRouteSearchListener) {
        this.f8276a = onRouteSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final DriveRouteResultV2 calculateDriveRoute(RouteSearchV2.DriveRouteQuery driveRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8277b);
            if (driveRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5891a(driveRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            C4128al.m5753a();
            C4128al.m5754b(driveRouteQuery.getPassedByPoints());
            C4128al.m5753a().m5767c(driveRouteQuery.getAvoidpolygons());
            RouteSearchV2.DriveRouteQuery driveRouteQueryClone = driveRouteQuery.m86970clone();
            DriveRouteResultV2 driveRouteResultV2M5702b = new C4254o(this.f8277b, driveRouteQueryClone).m5702b();
            if (driveRouteResultV2M5702b != null) {
                driveRouteResultV2M5702b.setDriveQuery(driveRouteQueryClone);
            }
            return driveRouteResultV2M5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculateDriveRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateDriveRouteAsyn(final RouteSearchV2.DriveRouteQuery driveRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bn.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 101;
                    messageObtainMessage.arg1 = 101;
                    Bundle bundle = new Bundle();
                    DriveRouteResultV2 driveRouteResultV2CalculateDriveRoute = null;
                    try {
                        try {
                            driveRouteResultV2CalculateDriveRoute = C4157bn.this.calculateDriveRoute(driveRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4157bn.this.f8276a;
                        bundle.putParcelable("result", driveRouteResultV2CalculateDriveRoute);
                        messageObtainMessage.setData(bundle);
                        C4157bn.this.f8278c.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateDriveRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final WalkRouteResultV2 calculateWalkRoute(RouteSearchV2.WalkRouteQuery walkRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8277b);
            if (walkRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5891a(walkRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            C4128al.m5753a().m5764b(walkRouteQuery.getFromAndTo());
            RouteSearchV2.WalkRouteQuery walkRouteQueryClone = walkRouteQuery.m86973clone();
            WalkRouteResultV2 walkRouteResultV2M5702b = new C4139aw(this.f8277b, walkRouteQueryClone).m5702b();
            if (walkRouteResultV2M5702b != null) {
                walkRouteResultV2M5702b.setWalkQuery(walkRouteQueryClone);
            }
            return walkRouteResultV2M5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculateWalkRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateWalkRouteAsyn(final RouteSearchV2.WalkRouteQuery walkRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bn.2
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 102;
                    messageObtainMessage.arg1 = 101;
                    Bundle bundle = new Bundle();
                    WalkRouteResultV2 walkRouteResultV2CalculateWalkRoute = null;
                    try {
                        try {
                            walkRouteResultV2CalculateWalkRoute = C4157bn.this.calculateWalkRoute(walkRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4157bn.this.f8276a;
                        bundle.putParcelable("result", walkRouteResultV2CalculateWalkRoute);
                        messageObtainMessage.setData(bundle);
                        C4157bn.this.f8278c.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateWalkRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final RideRouteResultV2 calculateRideRoute(RouteSearchV2.RideRouteQuery rideRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8277b);
            if (rideRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5891a(rideRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            C4128al.m5753a().m5758a(rideRouteQuery.getFromAndTo());
            RouteSearchV2.RideRouteQuery rideRouteQueryClone = rideRouteQuery.m86972clone();
            RideRouteResultV2 rideRouteResultV2M5702b = new C4131ao(this.f8277b, rideRouteQueryClone).m5702b();
            if (rideRouteResultV2M5702b != null) {
                rideRouteResultV2M5702b.setRideQuery(rideRouteQueryClone);
            }
            return rideRouteResultV2M5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculaterideRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateRideRouteAsyn(final RouteSearchV2.RideRouteQuery rideRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bn.3
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 103;
                    messageObtainMessage.arg1 = 101;
                    Bundle bundle = new Bundle();
                    RideRouteResultV2 rideRouteResultV2CalculateRideRoute = null;
                    try {
                        try {
                            rideRouteResultV2CalculateRideRoute = C4157bn.this.calculateRideRoute(rideRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4157bn.this.f8276a;
                        bundle.putParcelable("result", rideRouteResultV2CalculateRideRoute);
                        messageObtainMessage.setData(bundle);
                        C4157bn.this.f8278c.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateRideRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final BusRouteResultV2 calculateBusRoute(RouteSearchV2.BusRouteQuery busRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8277b);
            if (busRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5891a(busRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            RouteSearchV2.BusRouteQuery busRouteQueryClone = busRouteQuery.m86969clone();
            BusRouteResultV2 busRouteResultV2M5702b = new C4197d(this.f8277b, busRouteQueryClone).m5702b();
            if (busRouteResultV2M5702b != null) {
                busRouteResultV2M5702b.setBusQuery(busRouteQueryClone);
            }
            return busRouteResultV2M5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculateBusRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateBusRouteAsyn(final RouteSearchV2.BusRouteQuery busRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bn.4
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 100;
                    messageObtainMessage.arg1 = 101;
                    Bundle bundle = new Bundle();
                    BusRouteResultV2 busRouteResultV2CalculateBusRoute = null;
                    try {
                        try {
                            busRouteResultV2CalculateBusRoute = C4157bn.this.calculateBusRoute(busRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4157bn.this.f8276a;
                        bundle.putParcelable("result", busRouteResultV2CalculateBusRoute);
                        messageObtainMessage.setData(bundle);
                        C4157bn.this.f8278c.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateBusRouteAsyn");
        }
    }
}

package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.amap.api.col.p094s.C4171ca;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRouteSearch;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;

/* JADX INFO: renamed from: com.amap.api.col.s.bm */
/* JADX INFO: compiled from: RouteSearchCore.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4156bm implements IRouteSearch {

    /* JADX INFO: renamed from: a */
    public RouteSearch.OnRouteSearchListener f8259a;

    /* JADX INFO: renamed from: b */
    public RouteSearch.OnTruckRouteSearchListener f8260b;

    /* JADX INFO: renamed from: c */
    public RouteSearch.OnRoutePlanSearchListener f8261c;

    /* JADX INFO: renamed from: d */
    public Context f8262d;

    /* JADX INFO: renamed from: e */
    public Handler f8263e;

    public C4156bm(Context context) throws AMapException {
        C4172cb c4172cbM6099a = C4171ca.m6099a(context, C4248i.m6603a(false));
        if (c4172cbM6099a.f8524a != C4171ca.c.SuccessCode) {
            String str = c4172cbM6099a.f8525b;
            throw new AMapException(str, 1, str, c4172cbM6099a.f8524a.m6124a());
        }
        this.f8262d = context.getApplicationContext();
        this.f8263e = HandlerC4260u.m6747a();
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void setRouteSearchListener(RouteSearch.OnRouteSearchListener onRouteSearchListener) {
        this.f8259a = onRouteSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void setOnTruckRouteSearchListener(RouteSearch.OnTruckRouteSearchListener onTruckRouteSearchListener) {
        this.f8260b = onTruckRouteSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void setOnRoutePlanSearchListener(RouteSearch.OnRoutePlanSearchListener onRoutePlanSearchListener) {
        this.f8261c = onRoutePlanSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final WalkRouteResult calculateWalkRoute(RouteSearch.WalkRouteQuery walkRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8262d);
            if (walkRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5886a(walkRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            C4128al.m5753a().m5763b(walkRouteQuery.getFromAndTo());
            RouteSearch.WalkRouteQuery walkRouteQueryClone = walkRouteQuery.m86968clone();
            WalkRouteResult walkRouteResultM5702b = new C4138av(this.f8262d, walkRouteQueryClone).m5702b();
            if (walkRouteResultM5702b != null) {
                walkRouteResultM5702b.setWalkQuery(walkRouteQueryClone);
            }
            return walkRouteResultM5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculateWalkRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateWalkRouteAsyn(final RouteSearch.WalkRouteQuery walkRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bm.1
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 102;
                    messageObtainMessage.arg1 = 1;
                    Bundle bundle = new Bundle();
                    WalkRouteResult walkRouteResultCalculateWalkRoute = null;
                    try {
                        try {
                            walkRouteResultCalculateWalkRoute = C4156bm.this.calculateWalkRoute(walkRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4156bm.this.f8259a;
                        bundle.putParcelable("result", walkRouteResultCalculateWalkRoute);
                        messageObtainMessage.setData(bundle);
                        C4156bm.this.f8263e.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateWalkRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final BusRouteResult calculateBusRoute(RouteSearch.BusRouteQuery busRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8262d);
            if (busRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5886a(busRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            RouteSearch.BusRouteQuery busRouteQueryClone = busRouteQuery.m86962clone();
            BusRouteResult busRouteResultM5702b = new C4170c(this.f8262d, busRouteQueryClone).m5702b();
            if (busRouteResultM5702b != null) {
                busRouteResultM5702b.setBusQuery(busRouteQueryClone);
            }
            return busRouteResultM5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculateBusRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateBusRouteAsyn(final RouteSearch.BusRouteQuery busRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bm.2
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 100;
                    messageObtainMessage.arg1 = 1;
                    Bundle bundle = new Bundle();
                    BusRouteResult busRouteResultCalculateBusRoute = null;
                    try {
                        try {
                            busRouteResultCalculateBusRoute = C4156bm.this.calculateBusRoute(busRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4156bm.this.f8259a;
                        bundle.putParcelable("result", busRouteResultCalculateBusRoute);
                        messageObtainMessage.setData(bundle);
                        C4156bm.this.f8263e.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateBusRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final DriveRouteResult calculateDriveRoute(RouteSearch.DriveRouteQuery driveRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8262d);
            if (driveRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5886a(driveRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            C4128al.m5753a().m5760a(driveRouteQuery.getPassedByPoints());
            C4128al.m5753a().m5767c(driveRouteQuery.getAvoidpolygons());
            RouteSearch.DriveRouteQuery driveRouteQueryClone = driveRouteQuery.m86964clone();
            DriveRouteResult driveRouteResultM5702b = new C4253n(this.f8262d, driveRouteQueryClone).m5702b();
            if (driveRouteResultM5702b != null) {
                driveRouteResultM5702b.setDriveQuery(driveRouteQueryClone);
            }
            return driveRouteResultM5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculateDriveRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateDriveRouteAsyn(final RouteSearch.DriveRouteQuery driveRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bm.3
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 101;
                    messageObtainMessage.arg1 = 1;
                    Bundle bundle = new Bundle();
                    DriveRouteResult driveRouteResultCalculateDriveRoute = null;
                    try {
                        try {
                            driveRouteResultCalculateDriveRoute = C4156bm.this.calculateDriveRoute(driveRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4156bm.this.f8259a;
                        bundle.putParcelable("result", driveRouteResultCalculateDriveRoute);
                        messageObtainMessage.setData(bundle);
                        C4156bm.this.f8263e.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateDriveRouteAsyn");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5886a(RouteSearch.FromAndTo fromAndTo) {
        return (fromAndTo == null || fromAndTo.getFrom() == null || fromAndTo.getTo() == null) ? false : true;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateRideRouteAsyn(final RouteSearch.RideRouteQuery rideRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bm.4
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 103;
                    messageObtainMessage.arg1 = 1;
                    Bundle bundle = new Bundle();
                    RideRouteResult rideRouteResultCalculateRideRoute = null;
                    try {
                        try {
                            rideRouteResultCalculateRideRoute = C4156bm.this.calculateRideRoute(rideRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4156bm.this.f8259a;
                        bundle.putParcelable("result", rideRouteResultCalculateRideRoute);
                        messageObtainMessage.setData(bundle);
                        C4156bm.this.f8263e.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateRideRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final RideRouteResult calculateRideRoute(RouteSearch.RideRouteQuery rideRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8262d);
            if (rideRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5886a(rideRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            C4128al.m5753a().m5756a(rideRouteQuery.getFromAndTo());
            RouteSearch.RideRouteQuery rideRouteQueryClone = rideRouteQuery.m86966clone();
            RideRouteResult rideRouteResultM5702b = new C4130an(this.f8262d, rideRouteQueryClone).m5702b();
            if (rideRouteResultM5702b != null) {
                rideRouteResultM5702b.setRideQuery(rideRouteQueryClone);
            }
            return rideRouteResultM5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculaterideRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final TruckRouteRestult calculateTruckRoute(RouteSearch.TruckRouteQuery truckRouteQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8262d);
            if (truckRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5886a(truckRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            C4128al.m5753a().m5757a(truckRouteQuery.getFromAndTo(), truckRouteQuery.getPassedByPoints());
            C4128al.m5753a();
            C4128al.m5754b(truckRouteQuery.getPassedByPoints());
            RouteSearch.TruckRouteQuery truckRouteQueryClone = truckRouteQuery.m86967clone();
            TruckRouteRestult truckRouteRestultM5702b = new C4137au(this.f8262d, truckRouteQueryClone).m5702b();
            if (truckRouteRestultM5702b != null) {
                truckRouteRestultM5702b.setTruckQuery(truckRouteQueryClone);
            }
            return truckRouteRestultM5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculateDriveRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateTruckRouteAsyn(final RouteSearch.TruckRouteQuery truckRouteQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bm.5
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 104;
                    messageObtainMessage.arg1 = 17;
                    Bundle bundle = new Bundle();
                    TruckRouteRestult truckRouteRestultCalculateTruckRoute = null;
                    try {
                        try {
                            truckRouteRestultCalculateTruckRoute = C4156bm.this.calculateTruckRoute(truckRouteQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4156bm.this.f8260b;
                        bundle.putParcelable("result", truckRouteRestultCalculateTruckRoute);
                        messageObtainMessage.setData(bundle);
                        C4156bm.this.f8263e.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateTruckRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final DriveRoutePlanResult calculateDrivePlan(RouteSearch.DrivePlanQuery drivePlanQuery) throws AMapException {
        try {
            C4258s.m6737a(this.f8262d);
            if (drivePlanQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!m5886a(drivePlanQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            DriveRoutePlanResult driveRoutePlanResultM5702b = new C4252m(this.f8262d, drivePlanQuery.m86963clone()).m5702b();
            if (driveRoutePlanResultM5702b != null) {
                driveRoutePlanResultM5702b.setDrivePlanQuery(drivePlanQuery);
            }
            return driveRoutePlanResultM5702b;
        } catch (AMapException e) {
            C4249j.m6618a(e, "RouteSearch", "calculateDrivePlan");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateDrivePlanAsyn(final RouteSearch.DrivePlanQuery drivePlanQuery) {
        try {
            C4136at.m5798a().m5800a(new Runnable() { // from class: com.amap.api.col.s.bm.6
                @Override // java.lang.Runnable
                public final void run() {
                    Message messageObtainMessage = HandlerC4260u.m6747a().obtainMessage();
                    messageObtainMessage.what = 105;
                    messageObtainMessage.arg1 = 18;
                    Bundle bundle = new Bundle();
                    DriveRoutePlanResult driveRoutePlanResultCalculateDrivePlan = null;
                    try {
                        try {
                            driveRoutePlanResultCalculateDrivePlan = C4156bm.this.calculateDrivePlan(drivePlanQuery);
                            bundle.putInt("errorCode", 1000);
                        } catch (AMapException e) {
                            bundle.putInt("errorCode", e.getErrorCode());
                        }
                    } finally {
                        messageObtainMessage.obj = C4156bm.this.f8261c;
                        bundle.putParcelable("result", driveRoutePlanResultCalculateDrivePlan);
                        messageObtainMessage.setData(bundle);
                        C4156bm.this.f8263e.sendMessage(messageObtainMessage);
                    }
                }
            });
        } catch (Throwable th) {
            C4249j.m6618a(th, "RouteSearch", "calculateTruckRouteAsyn");
        }
    }
}

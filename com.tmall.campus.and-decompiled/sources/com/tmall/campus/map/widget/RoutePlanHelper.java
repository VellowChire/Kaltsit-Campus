package com.tmall.campus.map.widget;

import com.amap.api.maps.model.Polyline;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RidePath;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.WalkPath;
import com.amap.api.services.route.WalkRouteResult;
import com.taobao.accs.common.Constants;
import com.tmall.campus.map.bean.DirectionType;
import com.tmall.campus.map.bean.MarkerInfo;
import com.tmall.campus.map.overlay.RideRouteOverlay;
import com.tmall.campus.map.overlay.WalkRouteOverlay;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RoutePlanHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b>\u0010?J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J!\u0010\n\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R2\u0010\u0016\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0002\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R2\u0010\u0012\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u0002\u0018\u0001038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00104\u001a\u0004\b9\u00106\"\u0004\b:\u00108¨\u0006@"}, m86443d2 = {"Lcom/tmall/campus/map/widget/RoutePlanHelper;", "Lcom/amap/api/services/route/RouteSearch$OnRouteSearchListener;", "", "startQueryRoute", "()V", "clearRoutePlan", "Lcom/amap/api/services/route/BusRouteResult;", "busRouteResult", "", "rCode", "onBusRouteSearched", "(Lcom/amap/api/services/route/BusRouteResult;I)V", "Lcom/amap/api/services/route/DriveRouteResult;", "driveRouteResult", "onDriveRouteSearched", "(Lcom/amap/api/services/route/DriveRouteResult;I)V", "Lcom/amap/api/services/route/WalkRouteResult;", "walkRouteResult", "onWalkRouteSearched", "(Lcom/amap/api/services/route/WalkRouteResult;I)V", "Lcom/amap/api/services/route/RideRouteResult;", "rideRouteResult", "onRideRouteSearched", "(Lcom/amap/api/services/route/RideRouteResult;I)V", "Lcom/tmall/campus/map/widget/CampusMapView;", "mapView", "Lcom/tmall/campus/map/widget/CampusMapView;", "Lcom/tmall/campus/map/bean/DirectionType;", Constants.KEY_MODE, "Lcom/tmall/campus/map/bean/DirectionType;", "Lcom/amap/api/services/route/RouteSearch;", "routeSearch", "Lcom/amap/api/services/route/RouteSearch;", "Lcom/amap/api/services/route/RouteSearch$FromAndTo;", "fromAndTo", "Lcom/amap/api/services/route/RouteSearch$FromAndTo;", "Lcom/amap/api/services/route/RouteSearch$WalkRouteQuery;", "walkRouteQuery", "Lcom/amap/api/services/route/RouteSearch$WalkRouteQuery;", "Lcom/amap/api/services/route/RouteSearch$DriveRouteQuery;", "driveRouteQuery", "Lcom/amap/api/services/route/RouteSearch$DriveRouteQuery;", "Lcom/amap/api/services/route/RouteSearch$RideRouteQuery;", "rideRouteQuery", "Lcom/amap/api/services/route/RouteSearch$RideRouteQuery;", "Lcom/tmall/campus/map/overlay/RideRouteOverlay;", "rideRouteOverlay", "Lcom/tmall/campus/map/overlay/RideRouteOverlay;", "Lcom/tmall/campus/map/overlay/WalkRouteOverlay;", "walkRouteOverlay", "Lcom/tmall/campus/map/overlay/WalkRouteOverlay;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "getOnRideRouteSearched", "()Lkotlin/jvm/functions/Function1;", "setOnRideRouteSearched", "(Lkotlin/jvm/functions/Function1;)V", "getOnWalkRouteSearched", "setOnWalkRouteSearched", "", "Lcom/tmall/campus/map/bean/MarkerInfo;", "points", "<init>", "(Lcom/tmall/campus/map/widget/CampusMapView;Ljava/util/List;Lcom/tmall/campus/map/bean/DirectionType;)V", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRoutePlanHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RoutePlanHelper.kt\ncom/tmall/campus/map/widget/RoutePlanHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,111:1\n1855#2,2:112\n1855#2,2:114\n*S KotlinDebug\n*F\n+ 1 RoutePlanHelper.kt\ncom/tmall/campus/map/widget/RoutePlanHelper\n*L\n57#1:112,2\n62#1:114,2\n*E\n"})
public final class RoutePlanHelper implements RouteSearch.OnRouteSearchListener {

    @Nullable
    public RouteSearch.DriveRouteQuery driveRouteQuery;

    @NotNull
    public RouteSearch.FromAndTo fromAndTo;

    @NotNull
    public final CampusMapView mapView;

    @Nullable
    public final DirectionType mode;

    @Nullable
    public Function1<? super Integer, Unit> onRideRouteSearched;

    @Nullable
    public Function1<? super Integer, Unit> onWalkRouteSearched;

    @Nullable
    public RideRouteOverlay rideRouteOverlay;

    @Nullable
    public RouteSearch.RideRouteQuery rideRouteQuery;

    @NotNull
    public final RouteSearch routeSearch;

    @Nullable
    public WalkRouteOverlay walkRouteOverlay;

    @Nullable
    public RouteSearch.WalkRouteQuery walkRouteQuery;

    /* JADX INFO: compiled from: RoutePlanHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DirectionType.values().length];
            try {
                iArr[DirectionType.DRIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DirectionType.BICYCLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DirectionType.WALK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public void onBusRouteSearched(@Nullable BusRouteResult busRouteResult, int rCode) {
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public void onDriveRouteSearched(@Nullable DriveRouteResult driveRouteResult, int rCode) {
    }

    public RoutePlanHelper(@NotNull CampusMapView mapView, @NotNull List<MarkerInfo> points, @Nullable DirectionType directionType) {
        Intrinsics.checkNotNullParameter(mapView, "mapView");
        Intrinsics.checkNotNullParameter(points, "points");
        this.mapView = mapView;
        this.mode = directionType;
        RouteSearch routeSearch = new RouteSearch(mapView.getContext());
        this.routeSearch = routeSearch;
        routeSearch.setRouteSearchListener(this);
        this.fromAndTo = new RouteSearch.FromAndTo(new LatLonPoint(points.get(0).getLatitude(), points.get(0).getLongitude()), new LatLonPoint(points.get(1).getLatitude(), points.get(1).getLongitude()));
        int i = directionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[directionType.ordinal()];
        if (i == 1) {
            this.driveRouteQuery = new RouteSearch.DriveRouteQuery();
        } else if (i == 2) {
            this.rideRouteQuery = new RouteSearch.RideRouteQuery(this.fromAndTo);
        } else {
            if (i != 3) {
                return;
            }
            this.walkRouteQuery = new RouteSearch.WalkRouteQuery(this.fromAndTo);
        }
    }

    public final void setOnRideRouteSearched(@Nullable Function1<? super Integer, Unit> function1) {
        this.onRideRouteSearched = function1;
    }

    public final void setOnWalkRouteSearched(@Nullable Function1<? super Integer, Unit> function1) {
        this.onWalkRouteSearched = function1;
    }

    public final void startQueryRoute() {
        DirectionType directionType = this.mode;
        int i = directionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[directionType.ordinal()];
        if (i == 2) {
            this.routeSearch.calculateRideRouteAsyn(this.rideRouteQuery);
        } else {
            if (i != 3) {
                return;
            }
            this.routeSearch.calculateWalkRouteAsyn(this.walkRouteQuery);
        }
    }

    public final void clearRoutePlan() {
        List<Polyline> allPolyLines;
        WalkRouteOverlay walkRouteOverlay;
        List<Polyline> allPolyLines2;
        DirectionType directionType = this.mode;
        int i = directionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[directionType.ordinal()];
        if (i != 2) {
            if (i != 3 || (walkRouteOverlay = this.walkRouteOverlay) == null || (allPolyLines2 = walkRouteOverlay.getAllPolyLines()) == null) {
                return;
            }
            Iterator<T> it = allPolyLines2.iterator();
            while (it.hasNext()) {
                ((Polyline) it.next()).remove();
            }
            return;
        }
        RideRouteOverlay rideRouteOverlay = this.rideRouteOverlay;
        if (rideRouteOverlay == null || (allPolyLines = rideRouteOverlay.getAllPolyLines()) == null) {
            return;
        }
        Iterator<T> it2 = allPolyLines.iterator();
        while (it2.hasNext()) {
            ((Polyline) it2.next()).remove();
        }
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public void onWalkRouteSearched(@Nullable WalkRouteResult walkRouteResult, int rCode) {
        List<WalkPath> paths;
        if (rCode != 1000) {
            Function1<? super Integer, Unit> function1 = this.onWalkRouteSearched;
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        if (walkRouteResult != null && (paths = walkRouteResult.getPaths()) != null && (!paths.isEmpty())) {
            WalkPath walkPath = walkRouteResult.getPaths().get(0);
            WalkRouteOverlay walkRouteOverlay = new WalkRouteOverlay(this.mapView.getContext(), this.mapView.getMap(), walkPath, walkRouteResult.getStartPos(), walkRouteResult.getTargetPos());
            this.walkRouteOverlay = walkRouteOverlay;
            walkRouteOverlay.removeFromMap();
            WalkRouteOverlay walkRouteOverlay2 = this.walkRouteOverlay;
            if (walkRouteOverlay2 != null) {
                walkRouteOverlay2.addToMap();
            }
            WalkRouteOverlay walkRouteOverlay3 = this.walkRouteOverlay;
            if (walkRouteOverlay3 != null) {
                walkRouteOverlay3.zoomToSpan();
            }
            Function1<? super Integer, Unit> function12 = this.onWalkRouteSearched;
            if (function12 != null) {
                function12.invoke(Integer.valueOf((int) walkPath.getDistance()));
                return;
            }
            return;
        }
        Function1<? super Integer, Unit> function13 = this.onWalkRouteSearched;
        if (function13 != null) {
            function13.invoke(null);
        }
    }

    @Override // com.amap.api.services.route.RouteSearch.OnRouteSearchListener
    public void onRideRouteSearched(@Nullable RideRouteResult rideRouteResult, int rCode) {
        List<RidePath> paths;
        if (rCode != 1000) {
            Function1<? super Integer, Unit> function1 = this.onRideRouteSearched;
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        if (rideRouteResult != null && (paths = rideRouteResult.getPaths()) != null && (!paths.isEmpty())) {
            RidePath ridePath = rideRouteResult.getPaths().get(0);
            RideRouteOverlay rideRouteOverlay = new RideRouteOverlay(this.mapView.getContext(), this.mapView.getMap(), ridePath, rideRouteResult.getStartPos(), rideRouteResult.getTargetPos());
            this.rideRouteOverlay = rideRouteOverlay;
            rideRouteOverlay.removeFromMap();
            RideRouteOverlay rideRouteOverlay2 = this.rideRouteOverlay;
            if (rideRouteOverlay2 != null) {
                rideRouteOverlay2.addToMap();
            }
            RideRouteOverlay rideRouteOverlay3 = this.rideRouteOverlay;
            if (rideRouteOverlay3 != null) {
                rideRouteOverlay3.zoomToSpan();
            }
            Function1<? super Integer, Unit> function12 = this.onRideRouteSearched;
            if (function12 != null) {
                function12.invoke(Integer.valueOf((int) ridePath.getDistance()));
                return;
            }
            return;
        }
        Function1<? super Integer, Unit> function13 = this.onRideRouteSearched;
        if (function13 != null) {
            function13.invoke(null);
        }
    }
}

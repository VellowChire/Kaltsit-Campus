package com.amap.api.col.p094s;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusLineSearch;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.busline.BusStationSearch;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.district.DistrictResult;
import com.amap.api.services.district.DistrictSearch;
import com.amap.api.services.geocoder.GeocodeResult;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.geocoder.RegeocodeResult;
import com.amap.api.services.help.Inputtips;
import com.amap.api.services.nearby.NearbySearch;
import com.amap.api.services.nearby.NearbySearchResult;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiResultV2;
import com.amap.api.services.poisearch.PoiSearch;
import com.amap.api.services.poisearch.PoiSearchV2;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RouteSearch;
import com.amap.api.services.route.RouteSearchV2;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;
import com.amap.api.services.route.WalkRouteResultV2;
import com.amap.api.services.routepoisearch.RoutePOISearch;
import com.amap.api.services.routepoisearch.RoutePOISearchResult;
import com.amap.api.services.share.ShareSearch;
import com.amap.api.services.weather.LocalWeatherForecastResult;
import com.amap.api.services.weather.LocalWeatherLiveResult;
import com.amap.api.services.weather.WeatherSearch;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.s.u */
/* JADX INFO: compiled from: MessageHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HandlerC4260u extends Handler {

    /* JADX INFO: renamed from: a */
    public static HandlerC4260u f8993a;

    /* JADX INFO: renamed from: com.amap.api.col.s.u$a */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public BusLineResult f8994a;

        /* JADX INFO: renamed from: b */
        public BusLineSearch.OnBusLineSearchListener f8995b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$b */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public BusStationResult f8996a;

        /* JADX INFO: renamed from: b */
        public BusStationSearch.OnBusStationSearchListener f8997b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$c */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public CloudItemDetail f8998a;

        /* JADX INFO: renamed from: b */
        public CloudSearch.OnCloudSearchListener f8999b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$d */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class d {

        /* JADX INFO: renamed from: a */
        public CloudResult f9000a;

        /* JADX INFO: renamed from: b */
        public CloudSearch.OnCloudSearchListener f9001b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$e */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class e {

        /* JADX INFO: renamed from: a */
        public GeocodeResult f9002a;

        /* JADX INFO: renamed from: b */
        public GeocodeSearch.OnGeocodeSearchListener f9003b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$f */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class f {

        /* JADX INFO: renamed from: a */
        public List<NearbySearch.NearbyListener> f9004a;

        /* JADX INFO: renamed from: b */
        public NearbySearchResult f9005b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$g */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class g {

        /* JADX INFO: renamed from: a */
        public PoiItem f9006a;

        /* JADX INFO: renamed from: b */
        public PoiSearch.OnPoiSearchListener f9007b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$h */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class h {

        /* JADX INFO: renamed from: a */
        public PoiItemV2 f9008a;

        /* JADX INFO: renamed from: b */
        public PoiSearchV2.OnPoiSearchListener f9009b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$i */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class i {

        /* JADX INFO: renamed from: a */
        public PoiResult f9010a;

        /* JADX INFO: renamed from: b */
        public PoiSearch.OnPoiSearchListener f9011b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$j */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class j {

        /* JADX INFO: renamed from: a */
        public PoiResultV2 f9012a;

        /* JADX INFO: renamed from: b */
        public PoiSearchV2.OnPoiSearchListener f9013b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$k */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class k {

        /* JADX INFO: renamed from: a */
        public RegeocodeResult f9014a;

        /* JADX INFO: renamed from: b */
        public GeocodeSearch.OnGeocodeSearchListener f9015b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$l */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class l {

        /* JADX INFO: renamed from: a */
        public RoutePOISearchResult f9016a;

        /* JADX INFO: renamed from: b */
        public RoutePOISearch.OnRoutePOISearchListener f9017b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$m */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class m {

        /* JADX INFO: renamed from: a */
        public LocalWeatherForecastResult f9018a;

        /* JADX INFO: renamed from: b */
        public WeatherSearch.OnWeatherSearchListener f9019b;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.u$n */
    /* JADX INFO: compiled from: MessageHandler.java */
    public static class n {

        /* JADX INFO: renamed from: a */
        public LocalWeatherLiveResult f9020a;

        /* JADX INFO: renamed from: b */
        public WeatherSearch.OnWeatherSearchListener f9021b;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized HandlerC4260u m6747a() {
        try {
            if (f8993a == null) {
                if (Looper.myLooper() == null || Looper.myLooper() != Looper.getMainLooper()) {
                    f8993a = new HandlerC4260u(Looper.getMainLooper());
                } else {
                    f8993a = new HandlerC4260u();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f8993a;
    }

    public HandlerC4260u() {
    }

    public HandlerC4260u(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            int i2 = message.arg1;
            if (i2 != 101) {
                switch (i2) {
                    case 1:
                        m6759l(message);
                        break;
                    case 2:
                        m6756i(message);
                        break;
                    case 3:
                        m6758k(message);
                        break;
                    case 4:
                        m6757j(message);
                        break;
                    case 5:
                        m6755h(message);
                        break;
                    case 6:
                        m6753f(message);
                        break;
                    case 7:
                        m6752e(message);
                        break;
                    case 8:
                        m6751d(message);
                        break;
                    case 9:
                        m6750c(message);
                        break;
                    case 10:
                        m6749b(message);
                        break;
                    case 11:
                        m6748a(message);
                        break;
                    case 12:
                        m6763p(message);
                        break;
                    case 13:
                        m6764q(message);
                        break;
                    case 14:
                        m6765r(message);
                        break;
                    default:
                        switch (i2) {
                            case 16:
                                m6766s(message);
                                break;
                            case 17:
                                m6761n(message);
                                break;
                            case 18:
                                m6762o(message);
                                break;
                            case 19:
                                m6754g(message);
                                break;
                        }
                        break;
                }
            }
            m6760m(message);
        } catch (Throwable th) {
            C4249j.m6618a(th, "MessageHandler", "handleMessage");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6748a(Message message) {
        int i2 = message.arg2;
        ShareSearch.OnShareSearchListener onShareSearchListener = (ShareSearch.OnShareSearchListener) message.obj;
        String string = message.getData().getString("shareurlkey");
        if (onShareSearchListener == null) {
        }
        switch (message.what) {
            case 1100:
                onShareSearchListener.onPoiShareUrlSearched(string, i2);
                break;
            case 1101:
                onShareSearchListener.onLocationShareUrlSearched(string, i2);
                break;
            case 1102:
                onShareSearchListener.onNaviShareUrlSearched(string, i2);
                break;
            case 1103:
                onShareSearchListener.onBusRouteShareUrlSearched(string, i2);
                break;
            case 1104:
                onShareSearchListener.onDrivingRouteShareUrlSearched(string, i2);
                break;
            case 1105:
                onShareSearchListener.onWalkRouteShareUrlSearched(string, i2);
                break;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6749b(Message message) {
        List list = (List) message.obj;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((NearbySearch.NearbyListener) it.next()).onNearbyInfoUploaded(message.what);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m6750c(Message message) {
        List<NearbySearch.NearbyListener> list;
        f fVar = (f) message.obj;
        if (fVar == null || (list = fVar.f9004a) == null || list.size() == 0) {
            return;
        }
        NearbySearchResult nearbySearchResult = message.what == 1000 ? fVar.f9005b : null;
        Iterator<NearbySearch.NearbyListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onNearbyInfoSearched(nearbySearchResult, message.what);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m6751d(Message message) {
        List list = (List) message.obj;
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((NearbySearch.NearbyListener) it.next()).onUserInfoCleared(message.what);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m6752e(Message message) {
        BusStationSearch.OnBusStationSearchListener onBusStationSearchListener;
        b bVar = (b) message.obj;
        if (bVar == null || (onBusStationSearchListener = bVar.f8997b) == null) {
            return;
        }
        int i2 = message.what;
        onBusStationSearchListener.onBusStationSearched(i2 == 1000 ? bVar.f8996a : null, i2);
    }

    /* JADX INFO: renamed from: f */
    public static void m6753f(Message message) {
        g gVar;
        PoiSearch.OnPoiSearchListener onPoiSearchListener;
        Bundle data;
        int i2 = message.what;
        if (i2 == 600) {
            i iVar = (i) message.obj;
            if (iVar == null || (onPoiSearchListener = iVar.f9011b) == null || (data = message.getData()) == null) {
                return;
            }
            onPoiSearchListener.onPoiSearched(iVar.f9010a, data.getInt("errorCode"));
            return;
        }
        if (i2 != 602 || (gVar = (g) message.obj) == null) {
            return;
        }
        PoiSearch.OnPoiSearchListener onPoiSearchListener2 = gVar.f9007b;
        Bundle data2 = message.getData();
        if (data2 != null) {
            onPoiSearchListener2.onPoiItemSearched(gVar.f9006a, data2.getInt("errorCode"));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m6754g(Message message) {
        h hVar;
        PoiSearchV2.OnPoiSearchListener onPoiSearchListener;
        Bundle data;
        int i2 = message.what;
        if (i2 == 603) {
            j jVar = (j) message.obj;
            if (jVar == null || (onPoiSearchListener = jVar.f9013b) == null || (data = message.getData()) == null) {
                return;
            }
            onPoiSearchListener.onPoiSearched(jVar.f9012a, data.getInt("errorCode"));
            return;
        }
        if (i2 != 604 || (hVar = (h) message.obj) == null) {
            return;
        }
        PoiSearchV2.OnPoiSearchListener onPoiSearchListener2 = hVar.f9009b;
        Bundle data2 = message.getData();
        if (data2 != null) {
            onPoiSearchListener2.onPoiItemSearched(hVar.f9008a, data2.getInt("errorCode"));
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m6755h(Message message) {
        Inputtips.InputtipsListener inputtipsListener = (Inputtips.InputtipsListener) message.obj;
        if (inputtipsListener == null) {
            return;
        }
        inputtipsListener.onGetInputtips(message.what == 1000 ? message.getData().getParcelableArrayList("result") : null, message.what);
    }

    /* JADX INFO: renamed from: i */
    public static void m6756i(Message message) {
        e eVar;
        GeocodeSearch.OnGeocodeSearchListener onGeocodeSearchListener;
        GeocodeSearch.OnGeocodeSearchListener onGeocodeSearchListener2;
        int i2 = message.what;
        if (i2 == 201) {
            k kVar = (k) message.obj;
            if (kVar == null || (onGeocodeSearchListener2 = kVar.f9015b) == null) {
                return;
            }
            onGeocodeSearchListener2.onRegeocodeSearched(kVar.f9014a, message.arg2);
            return;
        }
        if (i2 != 200 || (eVar = (e) message.obj) == null || (onGeocodeSearchListener = eVar.f9003b) == null) {
            return;
        }
        onGeocodeSearchListener.onGeocodeSearched(eVar.f9002a, message.arg2);
    }

    /* JADX INFO: renamed from: j */
    public static void m6757j(Message message) {
        DistrictSearch.OnDistrictSearchListener onDistrictSearchListener = (DistrictSearch.OnDistrictSearchListener) message.obj;
        if (onDistrictSearchListener == null) {
            return;
        }
        onDistrictSearchListener.onDistrictSearched((DistrictResult) message.getData().getParcelable("result"));
    }

    /* JADX INFO: renamed from: k */
    public static void m6758k(Message message) {
        BusLineSearch.OnBusLineSearchListener onBusLineSearchListener;
        a aVar = (a) message.obj;
        if (aVar == null || (onBusLineSearchListener = aVar.f8995b) == null) {
            return;
        }
        int i2 = message.what;
        onBusLineSearchListener.onBusLineSearched(i2 == 1000 ? aVar.f8994a : null, i2);
    }

    /* JADX INFO: renamed from: l */
    public static void m6759l(Message message) {
        Bundle data;
        RouteSearch.OnRouteSearchListener onRouteSearchListener = (RouteSearch.OnRouteSearchListener) message.obj;
        if (onRouteSearchListener == null) {
            return;
        }
        int i2 = message.what;
        if (i2 == 100) {
            Bundle data2 = message.getData();
            if (data2 != null) {
                onRouteSearchListener.onBusRouteSearched((BusRouteResult) message.getData().getParcelable("result"), data2.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 101) {
            Bundle data3 = message.getData();
            if (data3 != null) {
                onRouteSearchListener.onDriveRouteSearched((DriveRouteResult) message.getData().getParcelable("result"), data3.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 102) {
            Bundle data4 = message.getData();
            if (data4 != null) {
                onRouteSearchListener.onWalkRouteSearched((WalkRouteResult) message.getData().getParcelable("result"), data4.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 103) {
            Bundle data5 = message.getData();
            if (data5 != null) {
                onRouteSearchListener.onRideRouteSearched((RideRouteResult) message.getData().getParcelable("result"), data5.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 != 104 || (data = message.getData()) == null) {
            return;
        }
        onRouteSearchListener.onRideRouteSearched((RideRouteResult) message.getData().getParcelable("result"), data.getInt("errorCode"));
    }

    /* JADX INFO: renamed from: m */
    public static void m6760m(Message message) {
        Bundle data;
        RouteSearchV2.OnRouteSearchListener onRouteSearchListener = (RouteSearchV2.OnRouteSearchListener) message.obj;
        if (onRouteSearchListener == null) {
            return;
        }
        int i2 = message.what;
        if (i2 == 101) {
            Bundle data2 = message.getData();
            if (data2 != null) {
                onRouteSearchListener.onDriveRouteSearched((DriveRouteResultV2) message.getData().getParcelable("result"), data2.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 100) {
            Bundle data3 = message.getData();
            if (data3 != null) {
                onRouteSearchListener.onBusRouteSearched((BusRouteResultV2) message.getData().getParcelable("result"), data3.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 == 102) {
            Bundle data4 = message.getData();
            if (data4 != null) {
                onRouteSearchListener.onWalkRouteSearched((WalkRouteResultV2) message.getData().getParcelable("result"), data4.getInt("errorCode"));
                return;
            }
            return;
        }
        if (i2 != 103 || (data = message.getData()) == null) {
            return;
        }
        onRouteSearchListener.onRideRouteSearched((RideRouteResultV2) message.getData().getParcelable("result"), data.getInt("errorCode"));
    }

    /* JADX INFO: renamed from: n */
    public static void m6761n(Message message) {
        Bundle data;
        RouteSearch.OnTruckRouteSearchListener onTruckRouteSearchListener = (RouteSearch.OnTruckRouteSearchListener) message.obj;
        if (onTruckRouteSearchListener == null || message.what != 104 || (data = message.getData()) == null) {
            return;
        }
        onTruckRouteSearchListener.onTruckRouteSearched((TruckRouteRestult) message.getData().getParcelable("result"), data.getInt("errorCode"));
    }

    /* JADX INFO: renamed from: o */
    public static void m6762o(Message message) {
        Bundle data;
        RouteSearch.OnRoutePlanSearchListener onRoutePlanSearchListener = (RouteSearch.OnRoutePlanSearchListener) message.obj;
        if (onRoutePlanSearchListener == null || message.what != 105 || (data = message.getData()) == null) {
            return;
        }
        onRoutePlanSearchListener.onDriveRoutePlanSearched((DriveRoutePlanResult) message.getData().getParcelable("result"), data.getInt("errorCode"));
    }

    /* JADX INFO: renamed from: p */
    public static void m6763p(Message message) {
        c cVar;
        int i2 = message.what;
        if (i2 == 700) {
            d dVar = (d) message.obj;
            if (dVar == null) {
                return;
            }
            dVar.f9001b.onCloudSearched(dVar.f9000a, message.arg2);
            return;
        }
        if (i2 != 701 || (cVar = (c) message.obj) == null) {
            return;
        }
        cVar.f8999b.onCloudItemDetailSearched(cVar.f8998a, message.arg2);
    }

    /* JADX INFO: renamed from: q */
    public static void m6764q(Message message) {
        m mVar;
        WeatherSearch.OnWeatherSearchListener onWeatherSearchListener;
        Bundle data;
        WeatherSearch.OnWeatherSearchListener onWeatherSearchListener2;
        Bundle data2;
        int i2 = message.what;
        if (i2 == 1301) {
            n nVar = (n) message.obj;
            if (nVar == null || (onWeatherSearchListener2 = nVar.f9021b) == null || (data2 = message.getData()) == null) {
                return;
            }
            onWeatherSearchListener2.onWeatherLiveSearched(nVar.f9020a, data2.getInt("errorCode"));
            return;
        }
        if (i2 != 1302 || (mVar = (m) message.obj) == null || (onWeatherSearchListener = mVar.f9019b) == null || (data = message.getData()) == null) {
            return;
        }
        onWeatherSearchListener.onWeatherForecastSearched(mVar.f9018a, data.getInt("errorCode"));
    }

    /* JADX INFO: renamed from: r */
    public static void m6765r(Message message) {
        RoutePOISearch.OnRoutePOISearchListener onRoutePOISearchListener;
        Bundle data;
        l lVar = (l) message.obj;
        if (lVar == null || (onRoutePOISearchListener = lVar.f9017b) == null || (data = message.getData()) == null) {
            return;
        }
        onRoutePOISearchListener.onRoutePoiSearched(lVar.f9016a, data.getInt("errorCode"));
    }

    /* JADX INFO: renamed from: s */
    public static void m6766s(Message message) {
        Bundle data;
        DistanceSearch.OnDistanceSearchListener onDistanceSearchListener = (DistanceSearch.OnDistanceSearchListener) message.obj;
        if (onDistanceSearchListener == null || message.what != 400 || (data = message.getData()) == null) {
            return;
        }
        onDistanceSearchListener.onDistanceSearched((DistanceResult) message.getData().getParcelable("result"), data.getInt("errorCode"));
    }
}

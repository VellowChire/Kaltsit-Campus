package com.tmall.campus.map;

import android.content.Context;
import android.location.Address;
import android.location.Criteria;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.CoordinateConverter;
import com.amap.api.maps.model.LatLng;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.amap.api.services.poisearch.PoiResult;
import com.amap.api.services.poisearch.PoiSearch;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p157m.C4902f;
import com.didi.drouter.annotation.Service;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.bean.LatLon;
import com.tmall.campus.map.service.ILocationService;
import com.tmall.campus.map.util.MapLocationClient;
import com.tmall.campus.route.bean.LocationInfo;
import com.tmall.campus.utils.AppInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LocationService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {ILocationService.class})
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b,\u0010-J\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J@\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00192\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d¢\u0006\u0004\b \u0010!J#\u0010&\u001a\u00020%2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/map/LocationService;", "Lcom/tmall/campus/map/service/ILocationService;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "timeout", "Lcom/tmall/campus/map/bean/LatLon;", "getMyLocation", "(Landroid/content/Context;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "listener", "getMyLocationByThirdParty", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "latLon1", "latLon2", "", "calculateDistance", "(Lcom/tmall/campus/map/bean/LatLon;Lcom/tmall/campus/map/bean/LatLon;)F", "", "keyWord", "poiCode", "", "size", BQCCameraParam.FOCUS_AREA_RADIUS, "", "Lcom/tmall/campus/route/bean/LocationInfo;", "searchPoiNationwide", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "lat", C4902f.f15101D, "getLocationByLatLon", "(Landroid/content/Context;DD)Ljava/lang/String;", "Landroid/location/Location;", "location", "currentBestLocation", "", "isBetterLocation", "(Landroid/location/Location;Landroid/location/Location;)Z", "Lcom/amap/api/maps/model/LatLng;", "sourceLatLng", "convertLocation", "(Landroid/content/Context;Lcom/amap/api/maps/model/LatLng;)Lcom/tmall/campus/map/bean/LatLon;", "<init>", "()V", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLocationService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationService.kt\ncom/tmall/campus/map/LocationService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,294:1\n1#2:295\n*E\n"})
public final class LocationService implements ILocationService {

    /* JADX INFO: renamed from: com.tmall.campus.map.LocationService$getMyLocation$1 */
    /* JADX INFO: compiled from: LocationService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.LocationService", m86453f = "LocationService.kt", m86454i = {0, 0, 0, 0, 0, 0, 0, 0}, m86455l = {150}, m86456m = "getMyLocation", m86457n = {"this", AtomString.ATOM_EXT_context, "locationManager", "bestLocation", "hasSendResult", "gpsListener", "networkListener", "result"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
    public static final class C223571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C223571(Continuation<? super C223571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationService.this.getMyLocation(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.LocationService$searchPoiNationwide$1 */
    /* JADX INFO: compiled from: LocationService.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.LocationService", m86453f = "LocationService.kt", m86454i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, m86455l = {232, 234}, m86456m = "searchPoiNationwide", m86457n = {AtomString.ATOM_EXT_context, "keyWord", "poiCode", "size", BQCCameraParam.FOCUS_AREA_RADIUS, AtomString.ATOM_EXT_context, "keyWord", "poiCode", "myLocation", "size", BQCCameraParam.FOCUS_AREA_RADIUS}, m86458s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"})
    public static final class C223611 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C223611(Continuation<? super C223611> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LocationService.this.searchPoiNationwide(null, null, null, 0, 0, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, android.location.Location, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, android.location.Location] */
    /* JADX WARN: Type inference failed for: r14v1, types: [T, com.tmall.campus.map.LocationService$getMyLocation$4] */
    /* JADX WARN: Type inference failed for: r2v31, types: [T, com.tmall.campus.map.bean.LatLon] */
    /* JADX WARN: Type inference failed for: r6v2, types: [T, com.tmall.campus.map.LocationService$getMyLocation$5] */
    @Override // com.tmall.campus.map.service.ILocationService
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getMyLocation(@NotNull final Context context, long j, @NotNull Continuation<? super LatLon> continuation) {
        C223571 c223571;
        Ref.ObjectRef objectRef;
        Context context2;
        Ref.BooleanRef booleanRef;
        LocationManager locationManager;
        Ref.ObjectRef objectRef2;
        LocationService locationService;
        Ref.ObjectRef objectRef3;
        Ref.ObjectRef objectRef4;
        if (continuation instanceof C223571) {
            c223571 = (C223571) continuation;
            int i = c223571.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c223571.label = i - Integer.MIN_VALUE;
            } else {
                c223571 = new C223571(continuation);
            }
        }
        C223571 c2235712 = c223571;
        Object obj = c2235712.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2235712.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Object systemService = AppInfo.getAppContext().getSystemService("location");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                final LocationManager locationManager2 = (LocationManager) systemService;
                final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
                final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                final Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
                final Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
                Log.d("LocationService", "getMyLocation: " + locationManager2.getBestProvider(new Criteria(), true));
                if (locationManager2.isProviderEnabled(GeocodeSearch.GPS)) {
                    ?? lastKnownLocation = locationManager2.getLastKnownLocation(GeocodeSearch.GPS);
                    if (isBetterLocation(lastKnownLocation, (Location) objectRef5.element)) {
                        objectRef5.element = lastKnownLocation;
                        if (lastKnownLocation != 0) {
                            booleanRef2.element = true;
                        }
                    }
                }
                if (locationManager2.isProviderEnabled("network")) {
                    ?? lastKnownLocation2 = locationManager2.getLastKnownLocation("network");
                    Log.d("LocationService", "getMyLocation: location: " + ((Object) lastKnownLocation2) + " bestlOCATION: " + objectRef5.element);
                    if (isBetterLocation(lastKnownLocation2, (Location) objectRef5.element)) {
                        objectRef5.element = lastKnownLocation2;
                        if (lastKnownLocation2 != 0) {
                            booleanRef2.element = true;
                        }
                    }
                    Log.d("LocationService", "getMyLocation: " + ((Object) lastKnownLocation2) + ' ' + objectRef5.element);
                }
                objectRef6.element = new LocationListener() { // from class: com.tmall.campus.map.LocationService.getMyLocation.4
                    @Override // android.location.LocationListener
                    public void onProviderDisabled(@NotNull String provider) {
                        Intrinsics.checkNotNullParameter(provider, "provider");
                    }

                    @Override // android.location.LocationListener
                    public void onProviderEnabled(@NotNull String provider) {
                        Intrinsics.checkNotNullParameter(provider, "provider");
                    }

                    @Override // android.location.LocationListener
                    public void onStatusChanged(@NotNull String provider, int status, @Nullable Bundle extras) {
                        Intrinsics.checkNotNullParameter(provider, "provider");
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r9v14, types: [T, com.tmall.campus.map.bean.LatLon] */
                    @Override // android.location.LocationListener
                    public void onLocationChanged(@NotNull Location location) {
                        Intrinsics.checkNotNullParameter(location, "location");
                        if (LocationService.this.isBetterLocation(location, objectRef5.element)) {
                            objectRef5.element = location;
                        }
                        Log.d("LocationService", "on gps LocationChanged: " + location + ' ' + objectRef5.element);
                        locationManager2.removeUpdates(this);
                        objectRef6.element = null;
                        Location location2 = objectRef5.element;
                        if (location2 != null) {
                            Location location3 = location2;
                            if (location3 != null) {
                                objectRef8.element = LocationService.this.convertLocation(context, new LatLng(location3.getLatitude(), location3.getLongitude()));
                            }
                            booleanRef2.element = true;
                            LocationListener locationListener = objectRef7.element;
                            if (locationListener != null) {
                                locationManager2.removeUpdates(locationListener);
                            }
                        }
                    }
                };
                objectRef = objectRef7;
                objectRef.element = new LocationListener() { // from class: com.tmall.campus.map.LocationService.getMyLocation.5
                    @Override // android.location.LocationListener
                    public void onProviderDisabled(@NotNull String provider) {
                        Intrinsics.checkNotNullParameter(provider, "provider");
                    }

                    @Override // android.location.LocationListener
                    public void onProviderEnabled(@NotNull String provider) {
                        Intrinsics.checkNotNullParameter(provider, "provider");
                    }

                    @Override // android.location.LocationListener
                    public void onStatusChanged(@Nullable String provider, int status, @Nullable Bundle extras) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.location.LocationListener
                    public void onLocationChanged(@NotNull Location location) {
                        Intrinsics.checkNotNullParameter(location, "location");
                        if (LocationService.this.isBetterLocation(location, objectRef5.element)) {
                            objectRef5.element = location;
                            if (location != 0) {
                                booleanRef2.element = true;
                            }
                        }
                        locationManager2.removeUpdates(this);
                        objectRef7.element = null;
                        Log.d("LocationService", "on network LocationChanged: " + location + ' ' + objectRef5.element);
                    }
                };
                if (locationManager2.isProviderEnabled(GeocodeSearch.GPS)) {
                    Log.d("LocationService", "getMyLocation: gps provided");
                    LocationListener locationListener = (LocationListener) objectRef6.element;
                    if (locationListener != null) {
                        locationManager2.requestLocationUpdates(GeocodeSearch.GPS, 1000L, 10.0f, locationListener, Looper.getMainLooper());
                    }
                }
                if (locationManager2.isProviderEnabled("network")) {
                    Log.d("LocationService", "getMyLocation: network provided");
                    LocationListener locationListener2 = (LocationListener) objectRef.element;
                    if (locationListener2 != null) {
                        locationManager2.requestLocationUpdates("network", 1000L, 10.0f, locationListener2, Looper.getMainLooper());
                    }
                }
                c2235712.L$0 = this;
                context2 = context;
                c2235712.L$1 = context2;
                c2235712.L$2 = locationManager2;
                c2235712.L$3 = objectRef5;
                booleanRef = booleanRef2;
                c2235712.L$4 = booleanRef;
                c2235712.L$5 = objectRef6;
                c2235712.L$6 = objectRef;
                c2235712.L$7 = objectRef8;
                c2235712.label = 1;
                if (DelayKt.delay(j, c2235712) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                locationManager = locationManager2;
                objectRef2 = objectRef8;
                locationService = this;
                objectRef3 = objectRef5;
                objectRef4 = objectRef6;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                objectRef2 = (Ref.ObjectRef) c2235712.L$7;
                Ref.ObjectRef objectRef9 = (Ref.ObjectRef) c2235712.L$6;
                objectRef4 = (Ref.ObjectRef) c2235712.L$5;
                booleanRef = (Ref.BooleanRef) c2235712.L$4;
                objectRef3 = (Ref.ObjectRef) c2235712.L$3;
                locationManager = (LocationManager) c2235712.L$2;
                Context context3 = (Context) c2235712.L$1;
                LocationService locationService2 = (LocationService) c2235712.L$0;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef9;
                context2 = context3;
                locationService = locationService2;
            }
            if (booleanRef.element) {
                Location location = (Location) objectRef3.element;
                if (location != null) {
                    objectRef2.element = locationService.convertLocation(context2, new LatLng(location.getLatitude(), location.getLongitude()));
                }
                Log.d("LocationService", "getMyLocation: result: " + objectRef2.element);
            }
            LocationListener locationListener3 = (LocationListener) objectRef4.element;
            if (locationListener3 != null) {
                locationManager.removeUpdates(locationListener3);
            }
            LocationListener locationListener4 = (LocationListener) objectRef.element;
            if (locationListener4 != null) {
                locationManager.removeUpdates(locationListener4);
            }
            return objectRef2.element;
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.LocationService$getMyLocationByThirdParty$2 */
    /* JADX INFO: compiled from: LocationService.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.LocationService$getMyLocationByThirdParty$2", m86453f = "LocationService.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223602 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1<LatLon, Unit> $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C223602(Context context, Function1<? super LatLon, Unit> function1, Continuation<? super C223602> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$listener = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223602(this.$context, this.$listener, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223602) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final MapLocationClient mapLocationClient = new MapLocationClient(this.$context);
            final Function1<LatLon, Unit> function1 = this.$listener;
            mapLocationClient.startLocation(new Function1<LatLng, Unit>() { // from class: com.tmall.campus.map.LocationService$getMyLocationByThirdParty$2$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LatLng latLng) {
                    invoke2(latLng);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@Nullable LatLng latLng) {
                    if (latLng != null) {
                        Function1<LatLon, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(new LatLon(latLng.latitude, latLng.longitude));
                        }
                    } else {
                        Function1<LatLon, Unit> function13 = function1;
                        if (function13 != null) {
                            function13.invoke(null);
                        }
                    }
                    mapLocationClient.destroy();
                }
            });
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.map.service.ILocationService
    @Nullable
    public Object getMyLocationByThirdParty(@NotNull Context context, @Nullable Function1<? super LatLon, Unit> function1, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C223602(context, function1, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    @Override // com.tmall.campus.map.service.ILocationService
    public float calculateDistance(@NotNull LatLon latLon1, @NotNull LatLon latLon2) {
        Intrinsics.checkNotNullParameter(latLon1, "latLon1");
        Intrinsics.checkNotNullParameter(latLon2, "latLon2");
        return AMapUtils.calculateLineDistance(new LatLng(latLon1.getLatitude(), latLon1.getLongitude()), new LatLng(latLon2.getLatitude(), latLon2.getLongitude()));
    }

    public final boolean isBetterLocation(Location location, Location currentBestLocation) {
        if (location == null) {
            return false;
        }
        if (currentBestLocation == null) {
            return true;
        }
        long time = location.getTime() - currentBestLocation.getTime();
        boolean z = time > C4559i.l.f11441c;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            return true;
        }
        if (z2) {
            return false;
        }
        int accuracy = (int) (location.getAccuracy() - currentBestLocation.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        boolean zAreEqual = Intrinsics.areEqual(location.getProvider(), currentBestLocation.getProvider());
        if (z5) {
            return true;
        }
        if (!z3 || z4) {
            return z3 && !z6 && zAreEqual;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object searchPoiNationwide(@NotNull Context context, @NotNull String str, @NotNull String str2, int i, int i2, @NotNull Continuation<? super List<LocationInfo>> continuation) {
        C223611 c223611;
        Context context2;
        String str3;
        String str4;
        int i3;
        int i4;
        Object myLocation$default;
        if (continuation instanceof C223611) {
            c223611 = (C223611) continuation;
            int i5 = c223611.label;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                c223611.label = i5 - Integer.MIN_VALUE;
            } else {
                c223611 = new C223611(continuation);
            }
        }
        Object orThrow = c223611.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i6 = c223611.label;
        if (i6 == 0) {
            ResultKt.throwOnFailure(orThrow);
            context2 = context;
            c223611.L$0 = context2;
            str3 = str;
            c223611.L$1 = str3;
            str4 = str2;
            c223611.L$2 = str4;
            i3 = i;
            c223611.I$0 = i3;
            i4 = i2;
            c223611.I$1 = i4;
            c223611.label = 1;
            myLocation$default = ILocationService.DefaultImpls.getMyLocation$default(this, context, 0L, c223611, 2, null);
            if (myLocation$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i6 != 1) {
                if (i6 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(orThrow);
            }
            int i7 = c223611.I$1;
            int i8 = c223611.I$0;
            String str5 = (String) c223611.L$2;
            String str6 = (String) c223611.L$1;
            Context context3 = (Context) c223611.L$0;
            ResultKt.throwOnFailure(orThrow);
            i4 = i7;
            i3 = i8;
            str4 = str5;
            str3 = str6;
            myLocation$default = orThrow;
            context2 = context3;
        }
        final LatLon latLon = (LatLon) myLocation$default;
        c223611.L$0 = context2;
        c223611.L$1 = str3;
        c223611.L$2 = str4;
        c223611.L$3 = latLon;
        c223611.I$0 = i3;
        c223611.I$1 = i4;
        c223611.label = 2;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(c223611));
        final PoiSearch.Query query = new PoiSearch.Query(str3, str4, "");
        query.setPageSize(i3);
        query.setPageNum(0);
        PoiSearch poiSearch = new PoiSearch(context2, query);
        if (latLon != null) {
            poiSearch.setBound(new PoiSearch.SearchBound(new LatLonPoint(latLon.getLatitude(), latLon.getLongitude()), i4));
        }
        poiSearch.setOnPoiSearchListener(new PoiSearch.OnPoiSearchListener() { // from class: com.tmall.campus.map.LocationService$searchPoiNationwide$2$1
            @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
            public void onPoiItemSearched(@Nullable PoiItem item, int retCode) {
            }

            @Override // com.amap.api.services.poisearch.PoiSearch.OnPoiSearchListener
            public void onPoiSearched(@Nullable PoiResult result, int retCode) {
                if (retCode != 1000) {
                    safeContinuation.resumeWith(Result.m87511constructorimpl(null));
                    return;
                }
                if (!Intrinsics.areEqual(query, result != null ? result.getQuery() : null)) {
                    safeContinuation.resumeWith(Result.m87511constructorimpl(null));
                    return;
                }
                ArrayList<PoiItem> pois = result.getPois();
                Intrinsics.checkNotNullExpressionValue(pois, "getPois(...)");
                if (latLon != null) {
                    Continuation<List<LocationInfo>> continuation2 = safeContinuation;
                    Result.Companion companion = Result.INSTANCE;
                    continuation2.resumeWith(Result.m87511constructorimpl(new LocationMapper(new LatLng(latLon.getLatitude(), latLon.getLongitude())).transform(pois)));
                }
            }
        });
        poiSearch.searchPOIAsyn();
        orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(c223611);
        }
        return orThrow == coroutine_suspended ? coroutine_suspended : orThrow;
    }

    @Nullable
    public final String getLocationByLatLon(@NotNull Context context, double lat, double lon) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            List<Address> fromLocation = new Geocoder(context, Locale.getDefault()).getFromLocation(lat, lon, 1);
            if (fromLocation == null || !(!fromLocation.isEmpty())) {
                return null;
            }
            return fromLocation.get(0).getFeatureName();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final LatLon convertLocation(Context context, LatLng sourceLatLng) {
        CoordinateConverter coordinateConverter = new CoordinateConverter(context);
        coordinateConverter.from(CoordinateConverter.CoordType.GPS);
        coordinateConverter.coord(sourceLatLng);
        return new LatLon(coordinateConverter.convert().latitude, coordinateConverter.convert().longitude);
    }
}

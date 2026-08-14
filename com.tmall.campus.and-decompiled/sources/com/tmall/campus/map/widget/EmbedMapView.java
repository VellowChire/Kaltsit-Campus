package com.tmall.campus.map.widget;

import android.content.Context;
import android.location.Location;
import android.taobao.windvane.embed.BaseEmbedView;
import android.taobao.windvane.embed.WVEVManager;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import android.util.Log;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.amap.api.maps.AMap;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.Polyline;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.map.LocationService;
import com.tmall.campus.map.bean.DirectionType;
import com.tmall.campus.map.bean.LatLon;
import com.tmall.campus.map.bean.MarkerInfo;
import com.tmall.campus.map.bean.PolygonInfo;
import com.tmall.campus.map.bean.PolylineInfo;
import com.tmall.campus.map.bean.event.CameraPositionEvent;
import com.tmall.campus.map.bean.event.ClickEvent;
import com.tmall.campus.map.bean.event.LoadEvent;
import com.tmall.campus.map.util.GCJ2WGS;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.EmbedViewExtensionsKt;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import com.tmall.campus.webview.base.WebViewActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: compiled from: EmbedMapView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0010\b\u0007\u0018\u0000 G2\u00020\u0001:\u0001GB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u001c\u0010\u001f\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u001c\u0010 \u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u001c\u0010!\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u0012\u0010\"\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010#\u001a\u00020\u001aH\u0002J\b\u0010$\u001a\u00020\u001aH\u0002J\b\u0010%\u001a\u00020\u001aH\u0002J\b\u0010&\u001a\u00020\u001aH\u0002J&\u0010'\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0014J\u0012\u0010-\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010.\u001a\u00020\u001cH\u0014J\b\u0010/\u001a\u00020\u001aH\u0002J\b\u00100\u001a\u000201H\u0002J\u001c\u00102\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u00103\u001a\u00020\u001aH\u0016J\b\u00104\u001a\u00020\u001aH\u0016J\b\u00105\u001a\u00020\u001aH\u0016J1\u00106\u001a\u00020\u001a2\u0010\u00107\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u0001082\u0010\u00109\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u000108H\u0016¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020\u001aH\u0016J\b\u0010<\u001a\u00020\u001aH\u0016J\b\u0010=\u001a\u00020\u001aH\u0002J\b\u0010>\u001a\u00020\u001aH\u0002J\u001c\u0010?\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\u001c\u0010@\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010A\u001a\u00020\u001aH\u0002J\u000e\u0010B\u001a\u00020\u001aH\u0082@¢\u0006\u0002\u0010CJ\b\u0010D\u001a\u00020\u001aH\u0002J\b\u0010E\u001a\u00020\u001aH\u0002J\b\u0010F\u001a\u00020\u001aH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, m86443d2 = {"Lcom/tmall/campus/map/widget/EmbedMapView;", "Landroid/taobao/windvane/embed/BaseEmbedView;", "()V", "mapView", "Lcom/tmall/campus/map/widget/CampusMapView;", "markerList", "", "Lcom/amap/api/maps/model/Marker;", "maxZoomLevel", "", "minZoomLevel", "originLatLon", "Lcom/tmall/campus/map/bean/LatLon;", "originPolyLines", "Lcom/tmall/campus/map/bean/PolylineInfo;", "originPolygons", "Lcom/tmall/campus/map/bean/PolygonInfo;", "originShowLocation", "", "polygonList", "Lcom/amap/api/maps/model/Polygon;", "polylineList", "Lcom/amap/api/maps/model/Polyline;", "routePlanHelper", "Lcom/tmall/campus/map/widget/RoutePlanHelper;", "addMarkers", "", "params", "", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "addPolygon", "addPolyline", "calculateDistance", "clearAllPolyLine", "clearMarkers", "clearPlanedRoute", "clearPolygons", "clearPolyline", IMUSWeexWatchAdapter.RECORD_EXECUTE, "action", "generateView", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getMyLocation", "getViewType", "initParams", "locateMyPosition", "Lkotlinx/coroutines/Job;", "moveToLocation", "onAttachedToWebView", MessageID.onDestroy, "onDetachedFromWebView", "onParamChanged", "keys", "", AtomString.ATOM_values, "([Ljava/lang/String;[Ljava/lang/String;)V", MessageID.onPause, "onResume", "registerEventListener", "release", "reverseGeocoder", "routePlan", "updateLatLngAndZoom", "updateMapView", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMarkers", "updatePolygons", "updatePolyline", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nEmbedMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbedMapView.kt\ncom/tmall/campus/map/widget/EmbedMapView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,515:1\n1#2:516\n1864#3,3:517\n13374#4,3:520\n*S KotlinDebug\n*F\n+ 1 EmbedMapView.kt\ncom/tmall/campus/map/widget/EmbedMapView\n*L\n171#1:517,3\n472#1:520,3\n*E\n"})
public final class EmbedMapView extends BaseEmbedView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public CampusMapView mapView;

    @Nullable
    public LatLon originLatLon;
    public boolean originShowLocation;

    @Nullable
    public RoutePlanHelper routePlanHelper;

    @NotNull
    public final List<PolylineInfo> originPolyLines = new ArrayList();

    @NotNull
    public final List<PolygonInfo> originPolygons = new ArrayList();

    @NotNull
    public final List<Polyline> polylineList = new ArrayList();

    @NotNull
    public final List<Polygon> polygonList = new ArrayList();

    @NotNull
    public final List<Marker> markerList = new ArrayList();
    public float maxZoomLevel = 13.0f;
    public float minZoomLevel = 18.0f;

    /* JADX INFO: compiled from: EmbedMapView.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010#\u001a\u00020$R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/map/widget/EmbedMapView$Companion;", "", "()V", "ACTION_ADD_MARKERS", "", "ACTION_ADD_POLYGON", "ACTION_ADD_POLYLINE", "ACTION_CALCULATE_DISTANCE", "ACTION_CLEAR_ALL_POLYLINE", "ACTION_DIRECTION", "ACTION_GET_MY_LOCATION", "ACTION_MOVE_TO_LOCATION", "ACTION_REVERSE_GEOCODER", "EVENT_CAMERA_CHANGED", "EVENT_MAP_CLICK", "EVENT_MAP_LOADED", "EVENT_MARKER_CLICK", "KEY_LAT", "KEY_LON", "KEY_MARKERS", "KEY_MAX_SCALE", "KEY_MIN_SCALE", "KEY_POLYGON", "KEY_POLYLINE", "KEY_SCALE", "KEY_SHOW_LOCATION", "PARAM_CLEAR", "PARAM_FROM", "PARAM_MARKERS", "PARAM_MODE", "PARAM_TO", "RESULT_DISTANCE", "RESULT_RECOMMEND", "TAG", "TYPE", "register", "", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void register() {
            WVEVManager.registerEmbedView("campusMap", EmbedMapView.class, false);
        }
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView
    @NotNull
    public String getViewType() {
        return "campusMap";
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView
    @NotNull
    public View generateView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Logger.d$default(Logger.INSTANCE, "EmbedMapView", "generateView", null, 4, null);
        CampusMapView campusMapView = new CampusMapView(context, null, 0, 6, null);
        this.mapView = campusMapView;
        return campusMapView;
    }

    public final void registerEventListener() {
        this.webView.fireEvent("onLoadCompleted", JSON.toJSONString(new LoadEvent(true)));
        CampusMapView campusMapView = this.mapView;
        CampusMapView campusMapView2 = null;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        campusMapView.registerMarkerClickListener(new Function1<String, Unit>() { // from class: com.tmall.campus.map.widget.EmbedMapView.registerEventListener.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                EmbedMapView.this.webView.fireEvent("onMarkertap", JSON.toJSONString(new ClickEvent(it)));
            }
        });
        CampusMapView campusMapView3 = this.mapView;
        if (campusMapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView3 = null;
        }
        campusMapView3.registerMapClickListener(new Function1<LatLng, Unit>() { // from class: com.tmall.campus.map.widget.EmbedMapView.registerEventListener.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LatLng latLng) {
                invoke2(latLng);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull LatLng it) {
                Intrinsics.checkNotNullParameter(it, "it");
                EmbedMapView.this.webView.fireEvent(AtomString.ATOM_EXT_onClick, null);
            }
        });
        CampusMapView campusMapView4 = this.mapView;
        if (campusMapView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            campusMapView2 = campusMapView4;
        }
        campusMapView2.registerCameraChangeListener(new Function1<CameraPositionEvent, Unit>() { // from class: com.tmall.campus.map.widget.EmbedMapView.registerEventListener.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CameraPositionEvent cameraPositionEvent) {
                invoke2(cameraPositionEvent);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CameraPositionEvent it) {
                Intrinsics.checkNotNullParameter(it, "it");
                EmbedMapView.this.webView.fireEvent("onRegionChange", JSON.toJSONString(it));
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.widget.EmbedMapView$initParams$1 */
    /* JADX INFO: compiled from: EmbedMapView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.widget.EmbedMapView$initParams$1", m86453f = "EmbedMapView.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nEmbedMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EmbedMapView.kt\ncom/tmall/campus/map/widget/EmbedMapView$initParams$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,515:1\n1#2:516\n*E\n"})
    public static final class C223751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223751(Continuation<? super C223751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EmbedMapView.this.new C223751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EmbedMapViewKt.getOriginMarkers().clear();
                EmbedMapView.this.originPolyLines.clear();
                EmbedMapView.this.originPolygons.clear();
                double doubleParams = EmbedViewExtensionsKt.parseDoubleParams(EmbedMapView.this, "latitude");
                double doubleParams2 = EmbedViewExtensionsKt.parseDoubleParams(EmbedMapView.this, "longitude");
                if (doubleParams != 0.0d && doubleParams2 != 0.0d) {
                    EmbedMapView.this.originLatLon = new LatLon(doubleParams, doubleParams2);
                }
                EmbedMapView embedMapView = EmbedMapView.this;
                embedMapView.originShowLocation = EmbedViewExtensionsKt.parseBooleanParams(embedMapView, "show-location");
                EmbedMapViewKt.setCurrZoomLevel(Boxing.boxFloat(EmbedViewExtensionsKt.parseFloatParams(EmbedMapView.this, "scale")));
                EmbedMapView embedMapView2 = EmbedMapView.this;
                embedMapView2.minZoomLevel = EmbedViewExtensionsKt.parseFloatParams(embedMapView2, "min-scale");
                EmbedMapView embedMapView3 = EmbedMapView.this;
                embedMapView3.maxZoomLevel = EmbedViewExtensionsKt.parseFloatParams(embedMapView3, "max-scale");
                List jsonArrayParams = EmbedViewExtensionsKt.parseJsonArrayParams(EmbedMapView.this, "polyline", PolylineInfo.class);
                if (jsonArrayParams != null) {
                    Boxing.boxBoolean(EmbedMapView.this.originPolyLines.addAll(jsonArrayParams));
                }
                List jsonArrayParams2 = EmbedViewExtensionsKt.parseJsonArrayParams(EmbedMapView.this, "polygons", PolygonInfo.class);
                if (jsonArrayParams2 != null) {
                    Boxing.boxBoolean(EmbedMapView.this.originPolygons.addAll(jsonArrayParams2));
                }
                List jsonArrayParams3 = EmbedViewExtensionsKt.parseJsonArrayParams(EmbedMapView.this, "markers", MarkerInfo.class);
                if (jsonArrayParams3 != null) {
                    Boxing.boxBoolean(EmbedMapViewKt.getOriginMarkers().addAll(jsonArrayParams3));
                }
                EmbedMapView embedMapView4 = EmbedMapView.this;
                this.label = 1;
                if (embedMapView4.updateMapView(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void initParams() {
        Logger.d$default(Logger.INSTANCE, "EmbedMapView", "initParams", null, 4, null);
        IWVWebView webView = this.webView;
        Intrinsics.checkNotNullExpressionValue(webView, "webView");
        CoroutineExtensionsKt.launch$default(webView, Dispatchers.getIO(), (CoroutineStart) null, new C223751(null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.widget.EmbedMapView$updateMapView$2 */
    /* JADX INFO: compiled from: EmbedMapView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.widget.EmbedMapView$updateMapView$2", m86453f = "EmbedMapView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223812 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223812(Continuation<? super C223812> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EmbedMapView.this.new C223812(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223812) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                EmbedMapView.this.locateMyPosition();
                EmbedMapView.this.updatePolygons();
                EmbedMapView.this.updatePolyline();
                EmbedMapView.this.updateMarkers();
                EmbedMapView.this.updateLatLngAndZoom();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object updateMapView(Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C223812(null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.widget.EmbedMapView$locateMyPosition$1 */
    /* JADX INFO: compiled from: EmbedMapView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.widget.EmbedMapView$locateMyPosition$1", m86453f = "EmbedMapView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C223761(Continuation<? super C223761> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EmbedMapView.this.new C223761(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CampusMapView campusMapView = EmbedMapView.this.mapView;
                CampusMapView campusMapView2 = null;
                if (campusMapView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                    campusMapView = null;
                }
                campusMapView.locateMyLocation(true);
                CampusMapView campusMapView3 = EmbedMapView.this.mapView;
                if (campusMapView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                } else {
                    campusMapView2 = campusMapView3;
                }
                campusMapView2.startLocationUpdater();
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Job locateMyPosition() {
        Context context = this.webView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return CoroutineExtensionsKt.launch$default(context, Dispatchers.getMain(), (CoroutineStart) null, new C223761(null), 2, (Object) null);
    }

    public final void updateLatLngAndZoom() {
        CampusMapView campusMapView = this.mapView;
        CampusMapView campusMapView2 = null;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        campusMapView.setMaxZoomLevel(this.maxZoomLevel);
        CampusMapView campusMapView3 = this.mapView;
        if (campusMapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView3 = null;
        }
        campusMapView3.setMinZoomLevel(this.minZoomLevel);
        LatLon latLon = this.originLatLon;
        if (latLon != null) {
            CampusMapView campusMapView4 = this.mapView;
            if (campusMapView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
            } else {
                campusMapView2 = campusMapView4;
            }
            campusMapView2.centerSwitchTo(new LatLng(latLon.getLatitude(), latLon.getLongitude()), EmbedMapViewKt.getCurrZoomLevel());
            Logger.d$default(Logger.INSTANCE, "EmbedMapView", "updateLatLng: " + latLon.getLatitude() + ", " + latLon.getLongitude(), null, 4, null);
        }
    }

    public final void updateMarkers() {
        if (!EmbedMapViewKt.getOriginMarkers().isEmpty()) {
            CampusMapView campusMapView = this.mapView;
            if (campusMapView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                campusMapView = null;
            }
            List<Marker> listDrawMarkers = campusMapView.drawMarkers(EmbedMapViewKt.getOriginMarkers());
            if (listDrawMarkers != null) {
                this.markerList.addAll(listDrawMarkers);
            }
            int i = 0;
            for (Object obj : EmbedMapViewKt.getOriginMarkers()) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                MarkerInfo markerInfo = (MarkerInfo) obj;
                if (markerInfo.getCallout() != null && !Intrinsics.areEqual(markerInfo.getCallout().toString(), AtomString.ATOM_undefined)) {
                    this.markerList.get(i).showInfoWindow();
                } else {
                    this.markerList.get(i).hideInfoWindow();
                }
                i = i2;
            }
        }
    }

    public final void updatePolyline() {
        if (!this.originPolyLines.isEmpty()) {
            CampusMapView campusMapView = this.mapView;
            if (campusMapView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                campusMapView = null;
            }
            this.polylineList.addAll(campusMapView.drawPath(this.originPolyLines));
        }
    }

    public final void updatePolygons() {
        Log.d("EmbedMapView", "updatePolygons: " + this.originPolygons);
        if (!this.originPolygons.isEmpty()) {
            CampusMapView campusMapView = this.mapView;
            if (campusMapView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                campusMapView = null;
            }
            this.polygonList.addAll(campusMapView.drawArea(this.originPolygons));
        }
    }

    public final void clearPlanedRoute() {
        RoutePlanHelper routePlanHelper = this.routePlanHelper;
        if (routePlanHelper != null) {
            routePlanHelper.clearRoutePlan();
        }
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onAttachedToWebView() {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("onAttachedToWebView: ");
        CampusMapView campusMapView = this.mapView;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        sb.append(campusMapView);
        Logger.d$default(logger, "EmbedMapView", sb.toString(), null, 4, null);
        super.onAttachedToWebView();
        CampusMapView campusMapView2 = this.mapView;
        if (campusMapView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView2 = null;
        }
        campusMapView2.onCreate(null);
        CampusMapView campusMapView3 = this.mapView;
        if (campusMapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView3 = null;
        }
        campusMapView3.getMap().setOnMapLoadedListener(new AMap.OnMapLoadedListener() { // from class: com.tmall.campus.map.widget.EmbedMapView$$ExternalSyntheticLambda0
            @Override // com.amap.api.maps.AMap.OnMapLoadedListener
            public final void onMapLoaded() {
                EmbedMapView.onAttachedToWebView$lambda$5(this.f$0);
            }
        });
        Context context = this.webView.getContext();
        WebViewActivity webViewActivity = context instanceof WebViewActivity ? (WebViewActivity) context : null;
        if (webViewActivity == null) {
            return;
        }
        webViewActivity.setEmbedWebViewUrl(true);
    }

    public static final void onAttachedToWebView$lambda$5(EmbedMapView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.INSTANCE.info("mixComponent", AtomString.ATOM_EXT_map, 1500, true, new String[0]);
        this$0.initParams();
        this$0.registerEventListener();
        CampusMapView campusMapView = this$0.mapView;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        campusMapView.onResume();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onPause() {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("onPause: ");
        CampusMapView campusMapView = this.mapView;
        CampusMapView campusMapView2 = null;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        sb.append(campusMapView);
        Logger.d$default(logger, "EmbedMapView", sb.toString(), null, 4, null);
        super.onPause();
        CampusMapView campusMapView3 = this.mapView;
        if (campusMapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            campusMapView2 = campusMapView3;
        }
        campusMapView2.onPause();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onResume() {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("onResume: ");
        CampusMapView campusMapView = this.mapView;
        CampusMapView campusMapView2 = null;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        sb.append(campusMapView);
        Logger.d$default(logger, "EmbedMapView", sb.toString(), null, 4, null);
        super.onResume();
        CampusMapView campusMapView3 = this.mapView;
        if (campusMapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            campusMapView2 = campusMapView3;
        }
        campusMapView2.onResume();
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDetachedFromWebView() {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("onDetachedFromWebView: ");
        CampusMapView campusMapView = this.mapView;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        sb.append(campusMapView);
        Logger.d$default(logger, "EmbedMapView", sb.toString(), null, 4, null);
        Context context = this.webView.getContext();
        WebViewActivity webViewActivity = context instanceof WebViewActivity ? (WebViewActivity) context : null;
        if (webViewActivity != null) {
            webViewActivity.setEmbedWebViewUrl(false);
        }
        super.onDetachedFromWebView();
    }

    @Override // android.taobao.windvane.embed.BaseEmbedView, android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        Logger logger = Logger.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("onDestroy: ");
        CampusMapView campusMapView = this.mapView;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        sb.append(campusMapView);
        Logger.d$default(logger, "EmbedMapView", sb.toString(), null, 4, null);
        super.onDestroy();
        release();
    }

    public final void release() {
        EmbedMapViewKt.getOriginMarkers().clear();
        this.originPolyLines.clear();
        this.originPolygons.clear();
        this.markerList.clear();
        this.polylineList.clear();
        this.polygonList.clear();
        CampusMapView campusMapView = this.mapView;
        CampusMapView campusMapView2 = null;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        campusMapView.clear();
        CampusMapView campusMapView3 = this.mapView;
        if (campusMapView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView3 = null;
        }
        campusMapView3.stopLocationUpdater();
        CampusMapView campusMapView4 = this.mapView;
        if (campusMapView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView4 = null;
        }
        campusMapView4.onPause();
        CampusMapView campusMapView5 = this.mapView;
        if (campusMapView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
        } else {
            campusMapView2 = campusMapView5;
        }
        campusMapView2.onDestroy();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.taobao.windvane.embed.BaseEmbedView, android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        Logger.d$default(Logger.INSTANCE, "EmbedMapView", "execute: " + action, null, 4, null);
        if (action != null) {
            switch (action.hashCode()) {
                case -1669325324:
                    if (action.equals("clearAllPolyline")) {
                        clearAllPolyLine(callback);
                        return true;
                    }
                    break;
                case -1547482216:
                    if (action.equals("addMarkers")) {
                        addMarkers(params, callback);
                        return true;
                    }
                    break;
                case -962590849:
                    if (action.equals("direction")) {
                        routePlan(params, callback);
                        return true;
                    }
                    break;
                case -951407103:
                    if (action.equals("moveToLocation")) {
                        moveToLocation(params, callback);
                        return true;
                    }
                    break;
                case -602264197:
                    if (action.equals("calculateDistance")) {
                        calculateDistance(params, callback);
                        return true;
                    }
                    break;
                case -412484038:
                    if (action.equals("addPolygons")) {
                        addPolygon(params, callback);
                        return true;
                    }
                    break;
                case -412340863:
                    if (action.equals("addPolyline")) {
                        addPolyline(params, callback);
                        return true;
                    }
                    break;
                case 350232694:
                    if (action.equals("reverseGeocoder")) {
                        reverseGeocoder(params, callback);
                        return true;
                    }
                    break;
                case 2064145783:
                    if (action.equals("getMyLocation")) {
                        getMyLocation(callback);
                        return true;
                    }
                    break;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the action: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.widget.EmbedMapView$getMyLocation$1 */
    /* JADX INFO: compiled from: EmbedMapView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.widget.EmbedMapView$getMyLocation$1", m86453f = "EmbedMapView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ WVResult $wvResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223741(WVResult wVResult, WVCallBackContext wVCallBackContext, Continuation<? super C223741> continuation) {
            super(2, continuation);
            this.$wvResult = wVResult;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return EmbedMapView.this.new C223741(this.$wvResult, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CampusMapView campusMapView = EmbedMapView.this.mapView;
                if (campusMapView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                    campusMapView = null;
                }
                Location currentLocation = campusMapView.getCurrentLocation();
                if (currentLocation != null) {
                    WVResult wVResult = this.$wvResult;
                    WVCallBackContext wVCallBackContext = this.$callback;
                    wVResult.addData("latitude", Boxing.boxDouble(currentLocation.getLatitude()));
                    wVResult.addData("longitude", Boxing.boxDouble(currentLocation.getLongitude()));
                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext, wVResult);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void getMyLocation(WVCallBackContext callback) {
        WVResult wVResult = new WVResult();
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C223741(wVResult, callback, null), 2, null);
        }
    }

    public final void addMarkers(String params, WVCallBackContext callback) {
        WVResult wVResult = new WVResult();
        try {
            JSONObject object = JSON.parseObject(params);
            List array = JSON.parseArray(object.getJSONArray("markers").toString(), MarkerInfo.class);
            Boolean bool = object.getBoolean(AtomString.ATOM_EXT_clear);
            Intrinsics.checkNotNull(bool);
            if (bool.booleanValue()) {
                clearMarkers();
            }
            List<MarkerInfo> originMarkers = EmbedMapViewKt.getOriginMarkers();
            Intrinsics.checkNotNull(array);
            originMarkers.addAll(array);
            updateMarkers();
            if (!this.markerList.isEmpty()) {
                if (callback != null) {
                    WindVaneExtensionsKt.safeSuccess(callback, wVResult);
                }
            } else if (callback != null) {
                WindVaneExtensionsKt.safeError$default(callback, "markerList is Empty", null, null, 6, null);
            }
        } catch (Exception e) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.map.widget.EmbedMapView$moveToLocation$1 */
    /* JADX INFO: compiled from: EmbedMapView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.map.widget.EmbedMapView$moveToLocation$1", m86453f = "EmbedMapView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223771 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        final /* synthetic */ WVResult $wvResult;
        int label;
        final /* synthetic */ EmbedMapView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223771(String str, EmbedMapView embedMapView, WVCallBackContext wVCallBackContext, WVResult wVResult, Continuation<? super C223771> continuation) {
            super(2, continuation);
            this.$params = str;
            this.this$0 = embedMapView;
            this.$callback = wVCallBackContext;
            this.$wvResult = wVResult;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C223771(this.$params, this.this$0, this.$callback, this.$wvResult, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223771) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                JSONObject object = JSON.parseObject(this.$params);
                Double d = object.getDouble("latitude");
                Double d2 = object.getDouble("longitude");
                CampusMapView campusMapView = null;
                if (d == null || d2 == null) {
                    CampusMapView campusMapView2 = this.this$0.mapView;
                    if (campusMapView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mapView");
                        campusMapView2 = null;
                    }
                    Location currentLocation = campusMapView2.getCurrentLocation();
                    if (currentLocation != null) {
                        EmbedMapView embedMapView = this.this$0;
                        WVCallBackContext wVCallBackContext = this.$callback;
                        WVResult wVResult = this.$wvResult;
                        CampusMapView campusMapView3 = embedMapView.mapView;
                        if (campusMapView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mapView");
                        } else {
                            campusMapView = campusMapView3;
                        }
                        campusMapView.centerSwitchTo(new LatLng(currentLocation.getLatitude(), currentLocation.getLongitude()), EmbedMapViewKt.getCurrZoomLevel());
                        WindVaneExtensionsKt.safeSuccess(wVCallBackContext, wVResult);
                    }
                } else {
                    CampusMapView campusMapView4 = this.this$0.mapView;
                    if (campusMapView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mapView");
                    } else {
                        campusMapView = campusMapView4;
                    }
                    campusMapView.centerSwitchTo(new LatLng(d.doubleValue(), d2.doubleValue()), EmbedMapViewKt.getCurrZoomLevel());
                    WindVaneExtensionsKt.safeSuccess(this.$callback, this.$wvResult);
                }
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            return Unit.INSTANCE;
        }
    }

    public final void moveToLocation(String params, WVCallBackContext callback) {
        WVResult wVResult = new WVResult();
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C223771(params, this, callback, wVResult, null), 2, null);
        }
    }

    public final void routePlan(String params, final WVCallBackContext callback) {
        final WVResult wVResult = new WVResult();
        try {
            JSONObject object = JSON.parseObject(params);
            String string = object.getString(Constants.KEY_MODE);
            MarkerInfo markerInfo = (MarkerInfo) JSON.parseObject(object.getString("from"), MarkerInfo.class);
            MarkerInfo markerInfo2 = (MarkerInfo) JSON.parseObject(object.getString("to"), MarkerInfo.class);
            if (markerInfo != null && markerInfo2 != null) {
                DirectionType directionType = DirectionType.WALK;
                if (!Intrinsics.areEqual(string, directionType.getValue())) {
                    directionType = DirectionType.BICYCLE;
                }
                RoutePlanHelper routePlanHelper = this.routePlanHelper;
                if (routePlanHelper != null) {
                    routePlanHelper.clearRoutePlan();
                }
                CampusMapView campusMapView = this.mapView;
                if (campusMapView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                    campusMapView = null;
                }
                RoutePlanHelper routePlanHelper2 = new RoutePlanHelper(campusMapView, CollectionsKt__CollectionsKt.listOf((Object[]) new MarkerInfo[]{markerInfo, markerInfo2}), directionType);
                routePlanHelper2.setOnRideRouteSearched(new Function1<Integer, Unit>() { // from class: com.tmall.campus.map.widget.EmbedMapView$routePlan$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke2(num);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable Integer num) {
                        if (num != null) {
                            wVResult.addData("distance", num);
                            WVCallBackContext wVCallBackContext = callback;
                            if (wVCallBackContext != null) {
                                WindVaneExtensionsKt.safeSuccess(wVCallBackContext, wVResult);
                                return;
                            }
                            return;
                        }
                        WVCallBackContext wVCallBackContext2 = callback;
                        if (wVCallBackContext2 != null) {
                            WindVaneExtensionsKt.safeError$default(wVCallBackContext2, "ride route is null", null, null, 6, null);
                        }
                    }
                });
                routePlanHelper2.setOnWalkRouteSearched(new Function1<Integer, Unit>() { // from class: com.tmall.campus.map.widget.EmbedMapView$routePlan$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        invoke2(num);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable Integer num) {
                        if (num != null) {
                            wVResult.addData("distance", num);
                            WVCallBackContext wVCallBackContext = callback;
                            if (wVCallBackContext != null) {
                                WindVaneExtensionsKt.safeSuccess(wVCallBackContext, wVResult);
                                return;
                            }
                            return;
                        }
                        WVCallBackContext wVCallBackContext2 = callback;
                        if (wVCallBackContext2 != null) {
                            WindVaneExtensionsKt.safeError$default(wVCallBackContext2, "walkRoute is null", null, null, 6, null);
                        }
                    }
                });
                this.routePlanHelper = routePlanHelper2;
                routePlanHelper2.startQueryRoute();
            }
        } catch (Exception e) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, e.getMessage());
            }
        }
    }

    public final void addPolyline(String params, WVCallBackContext callback) {
        WVResult wVResult = new WVResult();
        try {
            List<PolylineInfo> array = JSON.parseArray(JSON.parseObject(params).getJSONArray("polyline").toString(), PolylineInfo.class);
            List<PolylineInfo> list = array;
            if (list != null && !list.isEmpty()) {
                RoutePlanHelper routePlanHelper = this.routePlanHelper;
                if (routePlanHelper != null) {
                    routePlanHelper.clearRoutePlan();
                }
                clearPolyline();
                CampusMapView campusMapView = this.mapView;
                if (campusMapView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                    campusMapView = null;
                }
                Intrinsics.checkNotNull(array);
                this.polylineList.addAll(campusMapView.drawPath(array));
                if (this.polylineList.isEmpty()) {
                    if (callback != null) {
                        WindVaneExtensionsKt.safeError$default(callback, "polylineList is empty", null, null, 6, null);
                        return;
                    }
                    return;
                } else {
                    if (callback != null) {
                        WindVaneExtensionsKt.safeSuccess(callback, wVResult);
                        return;
                    }
                    return;
                }
            }
            if (callback != null) {
                WindVaneExtensionsKt.safeError$default(callback, "invalid params, polyline doesn't exist", null, null, 6, null);
            }
        } catch (Exception e) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, e.getMessage());
            }
        }
    }

    public final void clearPolyline() {
        this.originPolyLines.clear();
        CampusMapView campusMapView = this.mapView;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        campusMapView.clearPolyline(this.polylineList);
        this.polylineList.clear();
    }

    public final void clearPolygons() {
        this.originPolygons.clear();
        CampusMapView campusMapView = this.mapView;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        campusMapView.clearPolygons(this.polygonList);
        this.polygonList.clear();
    }

    public final void clearMarkers() {
        EmbedMapViewKt.getOriginMarkers().clear();
        CampusMapView campusMapView = this.mapView;
        if (campusMapView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mapView");
            campusMapView = null;
        }
        campusMapView.clearMarkers(this.markerList);
        this.markerList.clear();
    }

    public final void addPolygon(String params, WVCallBackContext callback) {
        WVResult wVResult = new WVResult();
        try {
            List<PolygonInfo> array = JSON.parseArray(JSON.parseObject(params).getJSONArray("polygons").toString(), PolygonInfo.class);
            List<PolygonInfo> list = array;
            if (list != null && !list.isEmpty()) {
                clearPolygons();
                CampusMapView campusMapView = this.mapView;
                if (campusMapView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                    campusMapView = null;
                }
                Intrinsics.checkNotNull(array);
                this.polygonList.addAll(campusMapView.drawArea(array));
                if (this.polygonList.isEmpty()) {
                    if (callback != null) {
                        WindVaneExtensionsKt.safeError$default(callback, "polygonList is Empty", null, null, 6, null);
                        return;
                    }
                    return;
                } else {
                    if (callback != null) {
                        WindVaneExtensionsKt.safeSuccess(callback, wVResult);
                        return;
                    }
                    return;
                }
            }
            if (callback != null) {
                WindVaneExtensionsKt.safeError$default(callback, "invalid params, polygons doesn't exist", null, null, 6, null);
            }
        } catch (Exception e) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, e.getMessage());
            }
        }
    }

    public final void calculateDistance(String params, final WVCallBackContext callback) {
        List list;
        final WVResult wVResult = new WVResult();
        try {
            JSONObject object = JSON.parseObject(params);
            String string = object.getString(Constants.KEY_MODE);
            MarkerInfo markerInfo = (MarkerInfo) JSON.parseObject(object.getString("from"), MarkerInfo.class);
            List array = JSON.parseArray(object.getString("to"), MarkerInfo.class);
            if (markerInfo != null && (list = array) != null && !list.isEmpty()) {
                DirectionType directionType = DirectionType.WALK;
                if (!Intrinsics.areEqual(string, directionType.getValue())) {
                    directionType = DirectionType.DRIVE;
                }
                CampusMapView campusMapView = this.mapView;
                DistanceHelper distanceHelper = null;
                if (campusMapView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                    campusMapView = null;
                }
                Context context = campusMapView.getContext();
                if (context != null) {
                    Intrinsics.checkNotNull(array);
                    distanceHelper = new DistanceHelper(context, markerInfo, array, directionType);
                    distanceHelper.setOnDistanceResultReturn(new Function1<List<? extends Integer>, Unit>() { // from class: com.tmall.campus.map.widget.EmbedMapView$calculateDistance$distanceHelper$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list2) {
                            invoke2((List<Integer>) list2);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@Nullable List<Integer> list2) {
                            if (list2 != null && (!list2.isEmpty())) {
                                wVResult.addData("distance", new JSONArray((Collection<?>) list2));
                                WVCallBackContext wVCallBackContext = callback;
                                if (wVCallBackContext != null) {
                                    WindVaneExtensionsKt.safeSuccess(wVCallBackContext, wVResult);
                                    return;
                                }
                                return;
                            }
                            WVCallBackContext wVCallBackContext2 = callback;
                            if (wVCallBackContext2 != null) {
                                WindVaneExtensionsKt.safeError$default(wVCallBackContext2, "distance result is null", null, null, 6, null);
                            }
                        }
                    });
                }
                if (distanceHelper != null) {
                    distanceHelper.startQueryDistance();
                }
            }
        } catch (Exception e) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, e.getMessage());
            }
        }
    }

    public final void reverseGeocoder(String params, WVCallBackContext callback) {
        Double d;
        WVResult wVResult = new WVResult();
        try {
            JSONObject object = JSON.parseObject(params);
            Double d2 = object.getDouble("latitude");
            Double d3 = object.getDouble("longitude");
            Intrinsics.checkNotNull(d2);
            double dDoubleValue = d2.doubleValue();
            Intrinsics.checkNotNull(d3);
            HashMap<String, Double> mapDelta = GCJ2WGS.delta(dDoubleValue, d3.doubleValue());
            CampusMapView campusMapView = this.mapView;
            String locationByLatLon = null;
            CampusMapView campusMapView2 = null;
            locationByLatLon = null;
            if (campusMapView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mapView");
                campusMapView = null;
            }
            if (campusMapView.getContext() == null) {
                if (callback != null) {
                    WindVaneExtensionsKt.safeError$default(callback, "mapView context is null", null, null, 6, null);
                    return;
                }
                return;
            }
            Double d4 = mapDelta.get("latitude");
            if (d4 != null && (d = mapDelta.get("longitude")) != null) {
                LocationService locationService = new LocationService();
                CampusMapView campusMapView3 = this.mapView;
                if (campusMapView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mapView");
                } else {
                    campusMapView2 = campusMapView3;
                }
                Context context = campusMapView2.getContext();
                Intrinsics.checkNotNull(context);
                double dDoubleValue2 = d4.doubleValue();
                Intrinsics.checkNotNull(d);
                locationByLatLon = locationService.getLocationByLatLon(context, dDoubleValue2, d.doubleValue());
            }
            if (locationByLatLon == null) {
                if (callback != null) {
                    WindVaneExtensionsKt.safeError$default(callback, "transformed location error, location is null", null, null, 6, null);
                }
            } else {
                wVResult.addData("recommend", locationByLatLon);
                if (callback != null) {
                    WindVaneExtensionsKt.safeSuccess(callback, wVResult);
                }
            }
        } catch (Exception e) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, e.getMessage());
            }
        }
    }

    public final void clearAllPolyLine(WVCallBackContext callback) {
        WVResult wVResult = new WVResult();
        clearPlanedRoute();
        clearPolyline();
        if (callback != null) {
            WindVaneExtensionsKt.safeSuccess(callback, wVResult);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010f A[Catch: Exception -> 0x0048, TryCatch #0 {Exception -> 0x0048, blocks: (B:4:0x0007, B:6:0x000c, B:7:0x0031, B:59:0x0103, B:61:0x010f, B:62:0x0111, B:9:0x0036, B:12:0x0040, B:14:0x0045, B:17:0x004b, B:18:0x0062, B:21:0x006c, B:23:0x0074, B:24:0x0076, B:25:0x008b, B:28:0x0095, B:30:0x009a, B:31:0x009c, B:32:0x00b1, B:35:0x00ba, B:40:0x00c3, B:42:0x00c7, B:44:0x00cd, B:45:0x00d1, B:46:0x00d4, B:47:0x00d8, B:51:0x00e4, B:53:0x00e8, B:56:0x00f4, B:55:0x00ee, B:57:0x00fb, B:63:0x0120, B:68:0x0129, B:70:0x012d, B:72:0x0133, B:73:0x0137, B:74:0x013a), top: B:78:0x0007 }] */
    @Override // android.taobao.windvane.embed.BaseEmbedView, com.uc.webview.export.extension.IEmbedViewContainer.OnParamChangedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onParamChanged(@Nullable String[] keys, @Nullable String[] values) {
        int length;
        int i;
        int i2;
        String str;
        Double doubleOrNull;
        Float fValueOf;
        String str2;
        String str3;
        Double doubleOrNull2;
        super.onParamChanged(keys, values);
        if (keys != null) {
            try {
                length = keys.length;
                i = 0;
                i2 = 0;
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
            while (i < length) {
                String str4 = keys[i];
                int i3 = i2 + 1;
                Logger logger = Logger.INSTANCE;
                Logger.d$default(logger, "EmbedMapView", "onParamChanged: " + str4, null, 4, null);
                double dDoubleValue = 0.0d;
                switch (str4.hashCode()) {
                    case -1439978388:
                        if (str4.equals("latitude")) {
                            LatLon latLon = this.originLatLon;
                            if (latLon != null && latLon != null) {
                                if (values != null && (str = values[i2]) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str)) != null) {
                                    dDoubleValue = doubleOrNull.doubleValue();
                                }
                                latLon.setLatitude(dDoubleValue);
                            }
                            updateLatLngAndZoom();
                        } else {
                            StringBuilder sb = new StringBuilder();
                            sb.append("onParamChanged: ");
                            sb.append(values != null ? values[i2] : null);
                            Logger.d$default(logger, "EmbedMapView", sb.toString(), null, 4, null);
                        }
                        i++;
                        i2 = i3;
                        break;
                    case 109250890:
                        if (!str4.equals("scale")) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("onParamChanged: ");
                            sb2.append(values != null ? values[i2] : null);
                            Logger.d$default(logger, "EmbedMapView", sb2.toString(), null, 4, null);
                            i++;
                            i2 = i3;
                        } else {
                            if (values == null || (str2 = values[i2]) == null || (fValueOf = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str2)) == null) {
                                fValueOf = Float.valueOf(16.0f);
                            }
                            EmbedMapViewKt.setCurrZoomLevel(fValueOf);
                            updateLatLngAndZoom();
                            i++;
                            i2 = i3;
                        }
                        break;
                    case 137365935:
                        if (!str4.equals("longitude")) {
                            StringBuilder sb22 = new StringBuilder();
                            sb22.append("onParamChanged: ");
                            sb22.append(values != null ? values[i2] : null);
                            Logger.d$default(logger, "EmbedMapView", sb22.toString(), null, 4, null);
                            i++;
                            i2 = i3;
                        } else {
                            LatLon latLon2 = this.originLatLon;
                            if (latLon2 != null && latLon2 != null) {
                                if (values != null && (str3 = values[i2]) != null && (doubleOrNull2 = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str3)) != null) {
                                    dDoubleValue = doubleOrNull2.doubleValue();
                                }
                                latLon2.setLongitude(dDoubleValue);
                            }
                            updateLatLngAndZoom();
                            i++;
                            i2 = i3;
                        }
                        break;
                    case 561795705:
                        if (!str4.equals("polygons")) {
                            StringBuilder sb222 = new StringBuilder();
                            sb222.append("onParamChanged: ");
                            sb222.append(values != null ? values[i2] : null);
                            Logger.d$default(logger, "EmbedMapView", sb222.toString(), null, 4, null);
                            i++;
                            i2 = i3;
                        } else {
                            clearPolygons();
                            List array = JSON.parseArray(values != null ? values[i2] : null, PolygonInfo.class);
                            List<PolygonInfo> list = this.originPolygons;
                            Intrinsics.checkNotNull(array);
                            list.addAll(array);
                            updatePolygons();
                            i++;
                            i2 = i3;
                        }
                        break;
                    case 561938880:
                        if (!str4.equals("polyline")) {
                            StringBuilder sb2222 = new StringBuilder();
                            sb2222.append("onParamChanged: ");
                            sb2222.append(values != null ? values[i2] : null);
                            Logger.d$default(logger, "EmbedMapView", sb2222.toString(), null, 4, null);
                            i++;
                            i2 = i3;
                        } else {
                            clearPolyline();
                            clearPlanedRoute();
                            List array2 = JSON.parseArray(values != null ? values[i2] : null, PolylineInfo.class);
                            List<PolylineInfo> list2 = this.originPolyLines;
                            Intrinsics.checkNotNull(array2);
                            list2.addAll(array2);
                            updatePolyline();
                            i++;
                            i2 = i3;
                        }
                        break;
                    case 839250809:
                        if (!str4.equals("markers")) {
                            StringBuilder sb22222 = new StringBuilder();
                            sb22222.append("onParamChanged: ");
                            sb22222.append(values != null ? values[i2] : null);
                            Logger.d$default(logger, "EmbedMapView", sb22222.toString(), null, 4, null);
                            i++;
                            i2 = i3;
                        } else {
                            clearMarkers();
                            List array3 = JSON.parseArray(values != null ? values[i2] : null, MarkerInfo.class);
                            List<MarkerInfo> originMarkers = EmbedMapViewKt.getOriginMarkers();
                            Intrinsics.checkNotNull(array3);
                            originMarkers.addAll(array3);
                            updateMarkers();
                            i++;
                            i2 = i3;
                        }
                        break;
                    default:
                        StringBuilder sb222222 = new StringBuilder();
                        sb222222.append("onParamChanged: ");
                        sb222222.append(values != null ? values[i2] : null);
                        Logger.d$default(logger, "EmbedMapView", sb222222.toString(), null, 4, null);
                        i++;
                        i2 = i3;
                        break;
                }
                return;
            }
        }
    }
}

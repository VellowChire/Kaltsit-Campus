package com.tmall.campus.map.widget;

import android.content.Context;
import android.location.Location;
import android.util.AttributeSet;
import android.util.Log;
import androidx.core.internal.view.SupportMenu;
import com.amap.api.maps.AMap;
import com.amap.api.maps.MapView;
import com.amap.api.maps.UiSettings;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.amap.api.maps.model.MarkerOptions;
import com.amap.api.maps.model.Polygon;
import com.amap.api.maps.model.Polyline;
import com.amap.api.services.district.DistrictSearchQuery;
import com.amap.api.services.help.Tip;
import com.kuaishou.weapon.p887p0.C12995g;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.map.bean.CauseByType;
import com.tmall.campus.map.bean.LatLon;
import com.tmall.campus.map.bean.MarkerInfo;
import com.tmall.campus.map.bean.PolygonInfo;
import com.tmall.campus.map.bean.PolylineInfo;
import com.tmall.campus.map.bean.event.CameraPositionEvent;
import com.tmall.campus.map.bean.mapper.MarkerOptionsMapper;
import com.tmall.campus.map.bean.mapper.PolygonOptionsMapper;
import com.tmall.campus.map.bean.mapper.PolylineOptionsMapper;
import com.tmall.campus.map.wrapper.impl.AreaDrawer;
import com.tmall.campus.map.wrapper.impl.BluePointInitializer;
import com.tmall.campus.map.wrapper.impl.CenterSwitcher;
import com.tmall.campus.map.wrapper.impl.IconMarker;
import com.tmall.campus.map.wrapper.impl.LocationUpdater;
import com.tmall.campus.map.wrapper.impl.POISearch;
import com.tmall.campus.map.wrapper.impl.PathDrawer;
import com.tmall.campus.permission.RTPermissions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: compiled from: CampusMapView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Y2\u00020\u0001:\u0001YB'\b\u0007\u0012\u0006\u0010S\u001a\u00020R\u0012\n\b\u0002\u0010U\u001a\u0004\u0018\u00010T\u0012\b\b\u0002\u0010V\u001a\u00020\t¢\u0006\u0004\bW\u0010XJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001b\u001a\u00020\u000f2\b\b\u0002\u0010\u001c\u001a\u00020\t¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020!0\u00132\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0013¢\u0006\u0004\b\u001d\u0010\u0018J\r\u0010\"\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u0004J'\u0010'\u001a\u00020\u00022\u0018\u0010&\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010$\u0012\u0004\u0012\u00020\u00020#j\u0002`%¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u0004\u0018\u00010$¢\u0006\u0004\b*\u0010+J3\u0010/\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010,\u001a\u00020\u000f2\b\b\u0002\u0010-\u001a\u00020\t2\b\b\u0002\u0010.\u001a\u00020\t¢\u0006\u0004\b/\u00100J!\u0010/\u001a\b\u0012\u0004\u0012\u0002030\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u0002010\u0013¢\u0006\u0004\b/\u0010\u0018J(\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u00010\u00132\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u000204H\u0086@¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020\u0002¢\u0006\u0004\b:\u0010\u0004J\u001d\u0010<\u001a\u00020\u00022\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0013¢\u0006\u0004\b<\u0010=J\u001d\u0010?\u001a\u00020\u00022\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u0013¢\u0006\u0004\b?\u0010=J\u001d\u0010A\u001a\u00020\u00022\u000e\u0010@\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0013¢\u0006\u0004\bA\u0010=J!\u0010B\u001a\u00020\u00022\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020\u00020#¢\u0006\u0004\bB\u0010(J!\u0010C\u001a\u00020\u00022\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00020#¢\u0006\u0004\bC\u0010(J!\u0010E\u001a\u00020\u00022\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020D\u0012\u0004\u0012\u00020\u00020#¢\u0006\u0004\bE\u0010(J\u0015\u0010G\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u000f¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\u00022\u0006\u0010I\u001a\u00020\u000f¢\u0006\u0004\bJ\u0010HR\u0018\u0010K\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010M\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010P\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006Z"}, m86443d2 = {"Lcom/tmall/campus/map/widget/CampusMapView;", "Lcom/amap/api/maps/MapView;", "", "setupMap", "()V", "", "showLocation", "locateMyLocation", "(Z)Z", "", AtomString.ATOM_EXT_margin, "setLogoBottomMargin", "(I)V", "Lcom/amap/api/maps/model/LatLng;", "latLng", "", "zoomLevel", "centerSwitchTo", "(Lcom/amap/api/maps/model/LatLng;Ljava/lang/Float;)V", "", "Lcom/tmall/campus/map/bean/MarkerInfo;", "markerInfoList", "Lcom/amap/api/maps/model/Marker;", "drawMarkers", "(Ljava/util/List;)Ljava/util/List;", "Lorg/json/JSONArray;", "data", "width", "color", "drawPath", "(Lorg/json/JSONArray;FI)V", "Lcom/tmall/campus/map/bean/PolylineInfo;", "polylineList", "Lcom/amap/api/maps/model/Polyline;", "startLocationUpdater", "Lkotlin/Function1;", "Landroid/location/Location;", "Lcom/tmall/campus/map/wrapper/impl/OnceLocationListener;", "listener", "registerOnceListener", "(Lkotlin/jvm/functions/Function1;)V", "stopLocationUpdater", "getCurrentLocation", "()Landroid/location/Location;", "strokeWidth", "strokeColor", "fillColor", "drawArea", "(Lorg/json/JSONArray;FII)V", "Lcom/tmall/campus/map/bean/PolygonInfo;", "polygonInfoList", "Lcom/amap/api/maps/model/Polygon;", "", "keyword", DistrictSearchQuery.KEYWORDS_CITY, "Lcom/amap/api/services/help/Tip;", "getInputTips", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AtomString.ATOM_EXT_clear, "markerList", "clearMarkers", "(Ljava/util/List;)V", "polyLineList", "clearPolyline", "polygonList", "clearPolygons", "registerMarkerClickListener", "registerMapClickListener", "Lcom/tmall/campus/map/bean/event/CameraPositionEvent;", "registerCameraChangeListener", "minLevel", "setMinZoomLevel", "(F)V", "maxLevel", "setMaxZoomLevel", "centerPoint", "Lcom/amap/api/maps/model/LatLng;", "isFirstChange", "Ljava/lang/Boolean;", "Lcom/tmall/campus/map/wrapper/impl/LocationUpdater;", "locationUpdater", "Lcom/tmall/campus/map/wrapper/impl/LocationUpdater;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCampusMapView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusMapView.kt\ncom/tmall/campus/map/widget/CampusMapView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1855#2,2:255\n1855#2,2:257\n1855#2,2:259\n1#3:261\n*S KotlinDebug\n*F\n+ 1 CampusMapView.kt\ncom/tmall/campus/map/widget/CampusMapView\n*L\n147#1:255,2\n156#1:257,2\n162#1:259,2\n*E\n"})
public final class CampusMapView extends MapView {

    @Nullable
    public LatLng centerPoint;

    @Nullable
    public Boolean isFirstChange;

    @Nullable
    public LocationUpdater locationUpdater;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CampusMapView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CampusMapView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CampusMapView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CampusMapView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setupMap();
    }

    public static /* synthetic */ boolean locateMyLocation$default(CampusMapView campusMapView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return campusMapView.locateMyLocation(z);
    }

    public final boolean locateMyLocation(boolean showLocation) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!RTPermissions.checkPermission(context, new String[]{C12995g.f54646g})) {
            return false;
        }
        AMap map = getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        new BluePointInitializer(map).init(showLocation);
        return true;
    }

    public final void setLogoBottomMargin(int margin) {
        getMap().getUiSettings().setLogoBottomMargin(margin);
    }

    public final void centerSwitchTo(@NotNull LatLng latLng, @Nullable Float zoomLevel) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        AMap map = getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        new CenterSwitcher(map).switchTo(latLng, zoomLevel);
        Logger.d$default(Logger.INSTANCE, "CampusMapView", "centerSwitchTo: " + latLng, null, 4, null);
    }

    @Nullable
    public final List<Marker> drawMarkers(@NotNull List<MarkerInfo> markerInfoList) {
        Intrinsics.checkNotNullParameter(markerInfoList, "markerInfoList");
        AMap map = getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        IconMarker iconMarker = new IconMarker(map);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        List<MarkerOptions> listTransform = new MarkerOptionsMapper(context).transform(markerInfoList);
        Intrinsics.checkNotNull(listTransform, "null cannot be cast to non-null type java.util.ArrayList<com.amap.api.maps.model.MarkerOptions>{ kotlin.collections.TypeAliasesKt.ArrayList<com.amap.api.maps.model.MarkerOptions> }");
        return iconMarker.mark((ArrayList) listTransform);
    }

    public static /* synthetic */ void drawPath$default(CampusMapView campusMapView, JSONArray jSONArray, float f, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 10.0f;
        }
        if ((i2 & 4) != 0) {
            i = -16776961;
        }
        campusMapView.drawPath(jSONArray, f, i);
    }

    public final void drawPath(@NotNull JSONArray data, float width, int color) {
        Intrinsics.checkNotNullParameter(data, "data");
        AMap map = getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        new PathDrawer(map).draw(data, width, color);
    }

    @NotNull
    public final List<Polyline> drawPath(@NotNull List<PolylineInfo> polylineList) {
        Intrinsics.checkNotNullParameter(polylineList, "polylineList");
        AMap map = getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        return new PathDrawer(map).draw(new PolylineOptionsMapper().transform(polylineList));
    }

    public final void startLocationUpdater() {
        if (this.locationUpdater == null) {
            AMap map = getMap();
            Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
            this.locationUpdater = new LocationUpdater(map);
        }
        LocationUpdater locationUpdater = this.locationUpdater;
        if (locationUpdater != null) {
            locationUpdater.startUpdate();
        }
    }

    public final void registerOnceListener(@NotNull Function1<? super Location, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LocationUpdater locationUpdater = this.locationUpdater;
        if (locationUpdater != null) {
            locationUpdater.registerOnceListener(listener);
        }
    }

    public final void stopLocationUpdater() {
        LocationUpdater locationUpdater = this.locationUpdater;
        if (locationUpdater != null) {
            locationUpdater.stop();
        }
    }

    @Nullable
    public final Location getCurrentLocation() {
        LocationUpdater locationUpdater = this.locationUpdater;
        if (locationUpdater != null) {
            return locationUpdater.getLocation();
        }
        return null;
    }

    public static /* synthetic */ void drawArea$default(CampusMapView campusMapView, JSONArray jSONArray, float f, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f = 10.0f;
        }
        if ((i3 & 4) != 0) {
            i = SupportMenu.CATEGORY_MASK;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        campusMapView.drawArea(jSONArray, f, i, i2);
    }

    public final void drawArea(@NotNull JSONArray data, float strokeWidth, int strokeColor, int fillColor) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.length() == 0) {
            Logger.e$default(Logger.INSTANCE, "CampusMapView", "drawArea: data is empty!", null, 4, null);
            return;
        }
        AMap map = getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        new AreaDrawer(map).draw(data, strokeWidth, strokeColor, fillColor);
    }

    @NotNull
    public final List<Polygon> drawArea(@NotNull List<PolygonInfo> polygonInfoList) {
        Intrinsics.checkNotNullParameter(polygonInfoList, "polygonInfoList");
        AMap map = getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        return new AreaDrawer(map).draw(new PolygonOptionsMapper().transform(polygonInfoList));
    }

    @Nullable
    public final Object getInputTips(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super List<? extends Tip>> continuation) {
        AMap map = getMap();
        Intrinsics.checkNotNullExpressionValue(map, "getMap(...)");
        POISearch pOISearch = new POISearch(map);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return pOISearch.getInputTips(context, str, str2, continuation);
    }

    public final void clear() {
        getMap().clear();
    }

    public final void clearMarkers(@Nullable List<Marker> markerList) {
        if (markerList != null) {
            for (Marker marker : markerList) {
                if (marker.getPeriod() != 20) {
                    Log.d("CampusMapView", "clearMarkers: " + marker.getPeriod());
                    marker.remove();
                }
            }
        }
    }

    public final void clearPolyline(@Nullable List<? extends Polyline> polyLineList) {
        if (polyLineList != null) {
            Iterator<T> it = polyLineList.iterator();
            while (it.hasNext()) {
                ((Polyline) it.next()).remove();
            }
        }
    }

    public final void clearPolygons(@Nullable List<Polygon> polygonList) {
        if (polygonList != null) {
            Iterator<T> it = polygonList.iterator();
            while (it.hasNext()) {
                ((Polygon) it.next()).remove();
            }
        }
    }

    public final void setupMap() {
        UiSettings uiSettings = getMap().getUiSettings();
        uiSettings.setZoomControlsEnabled(false);
        uiSettings.setTiltGesturesEnabled(false);
        uiSettings.setRotateGesturesEnabled(false);
        getMap().setMapLanguage("zh_cn");
        getMap().showBuildings(false);
        AMap map = getMap();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        map.setInfoWindowAdapter(new CInfoWindowAdapter(context));
    }

    public final void registerMarkerClickListener(@NotNull final Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMap().setOnMarkerClickListener(new AMap.OnMarkerClickListener() { // from class: com.tmall.campus.map.widget.CampusMapView$$ExternalSyntheticLambda1
            @Override // com.amap.api.maps.AMap.OnMarkerClickListener
            public final boolean onMarkerClick(Marker marker) {
                return CampusMapView.registerMarkerClickListener$lambda$5(listener, marker);
            }
        });
    }

    public static final boolean registerMarkerClickListener$lambda$5(Function1 listener, Marker marker) {
        String id;
        Intrinsics.checkNotNullParameter(listener, "$listener");
        int size = EmbedMapViewKt.getOriginMarkers().size() + 10000;
        int period = marker.getPeriod();
        if (10000 > period || period >= size || (id = EmbedMapViewKt.getOriginMarkers().get(marker.getPeriod() - 10000).getId()) == null) {
            return true;
        }
        listener.invoke(id);
        return true;
    }

    public final void registerMapClickListener(@NotNull final Function1<? super LatLng, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMap().setOnMapClickListener(new AMap.OnMapClickListener() { // from class: com.tmall.campus.map.widget.CampusMapView$$ExternalSyntheticLambda0
            @Override // com.amap.api.maps.AMap.OnMapClickListener
            public final void onMapClick(LatLng latLng) {
                CampusMapView.registerMapClickListener$lambda$6(listener, latLng);
            }
        });
    }

    public static final void registerMapClickListener$lambda$6(Function1 listener, LatLng latLng) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNull(latLng);
        listener.invoke(latLng);
    }

    public final void registerCameraChangeListener(@NotNull final Function1<? super CameraPositionEvent, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getMap().setOnCameraChangeListener(new AMap.OnCameraChangeListener() { // from class: com.tmall.campus.map.widget.CampusMapView.registerCameraChangeListener.1
            @Override // com.amap.api.maps.AMap.OnCameraChangeListener
            public void onCameraChange(@Nullable CameraPosition cameraPosition) {
            }

            @Override // com.amap.api.maps.AMap.OnCameraChangeListener
            public void onCameraChangeFinish(@Nullable CameraPosition cameraPosition) {
                LatLng latLng;
                LatLng latLng2;
                Log.d("CampusMapView", "onCameraChangeFinish: " + cameraPosition);
                latLon = null;
                LatLon latLon = null;
                if (Intrinsics.areEqual(EmbedMapViewKt.getCurrZoomLevel(), cameraPosition != null ? Float.valueOf(cameraPosition.zoom) : null)) {
                    Boolean bool = this.isFirstChange;
                    Boolean bool2 = Boolean.TRUE;
                    if (Intrinsics.areEqual(bool, bool2)) {
                        if (!Intrinsics.areEqual(this.centerPoint, cameraPosition != null ? cameraPosition.target : null)) {
                            listener.invoke(new CameraPositionEvent("end", CauseByType.DRAG.getValue(), (cameraPosition == null || (latLng = cameraPosition.target) == null) ? null : new LatLon(latLng.latitude, latLng.longitude)));
                        }
                    } else {
                        this.isFirstChange = bool2;
                    }
                    this.centerPoint = cameraPosition != null ? cameraPosition.target : null;
                    return;
                }
                EmbedMapViewKt.setCurrZoomLevel(cameraPosition != null ? Float.valueOf(cameraPosition.zoom) : null);
                String value = CauseByType.SCALE.getValue();
                if (cameraPosition != null && (latLng2 = cameraPosition.target) != null) {
                    latLon = new LatLon(latLng2.latitude, latLng2.longitude);
                }
                listener.invoke(new CameraPositionEvent("end", value, latLon));
            }
        });
    }

    public final void setMinZoomLevel(float minLevel) {
        getMap().setMinZoomLevel(minLevel);
    }

    public final void setMaxZoomLevel(float maxLevel) {
        getMap().setMaxZoomLevel(maxLevel);
    }
}

package com.tmall.campus.map.wrapper.impl;

import android.location.Location;
import com.amap.api.maps.AMap;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.map.wrapper.MapWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LocationUpdater.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\t\u001a\u00020\u00022\u0018\u0010\b\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00020\u0005j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0004R,\u0010\r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00020\u0005j\u0002`\u00070\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR$\u0010\u000f\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/map/wrapper/impl/LocationUpdater;", "Lcom/tmall/campus/map/wrapper/MapWrapper;", "", "startUpdate", "()V", "Lkotlin/Function1;", "Landroid/location/Location;", "Lcom/tmall/campus/map/wrapper/impl/OnceLocationListener;", "listener", "registerOnceListener", "(Lkotlin/jvm/functions/Function1;)V", DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX, "", "onceLocationList", "Ljava/util/List;", "location", "Landroid/location/Location;", "getLocation", "()Landroid/location/Location;", "setLocation", "(Landroid/location/Location;)V", "Lcom/amap/api/maps/AMap;", AtomString.ATOM_EXT_map, "<init>", "(Lcom/amap/api/maps/AMap;)V", "Companion", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLocationUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocationUpdater.kt\ncom/tmall/campus/map/wrapper/impl/LocationUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1855#2,2:42\n*S KotlinDebug\n*F\n+ 1 LocationUpdater.kt\ncom/tmall/campus/map/wrapper/impl/LocationUpdater\n*L\n28#1:42,2\n*E\n"})
public final class LocationUpdater extends MapWrapper {

    @Nullable
    public volatile Location location;

    @NotNull
    public final List<Function1<Location, Unit>> onceLocationList;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationUpdater(@NotNull AMap map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
        this.onceLocationList = new ArrayList();
    }

    @Nullable
    public final Location getLocation() {
        return this.location;
    }

    public final void startUpdate() {
        getMap().setOnMyLocationChangeListener(new AMap.OnMyLocationChangeListener() { // from class: com.tmall.campus.map.wrapper.impl.LocationUpdater$$ExternalSyntheticLambda0
            @Override // com.amap.api.maps.AMap.OnMyLocationChangeListener
            public final void onMyLocationChange(Location location) {
                LocationUpdater.startUpdate$lambda$1(this.f$0, location);
            }
        });
    }

    public static final void startUpdate$lambda$1(LocationUpdater this$0, Location location) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.location = location;
        Iterator<T> it = this$0.onceLocationList.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(this$0.location);
        }
        this$0.onceLocationList.clear();
        Logger.d$default(Logger.INSTANCE, "LocationUpdater", "curr location: " + this$0.location, null, 4, null);
    }

    public final void registerOnceListener(@NotNull Function1<? super Location, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onceLocationList.add(listener);
    }

    public final void stop() {
        getMap().setOnMyLocationChangeListener(null);
    }
}

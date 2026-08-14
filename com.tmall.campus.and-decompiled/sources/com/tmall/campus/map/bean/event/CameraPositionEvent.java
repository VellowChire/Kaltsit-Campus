package com.tmall.campus.map.bean.event;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.map.bean.LatLon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CameraPositionEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/map/bean/event/CameraPositionEvent;", "", "type", "", "causedBy", "centerLocation", "Lcom/tmall/campus/map/bean/LatLon;", "(Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/map/bean/LatLon;)V", "getCausedBy", "()Ljava/lang/String;", "getCenterLocation", "()Lcom/tmall/campus/map/bean/LatLon;", "getType", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CameraPositionEvent {

    @Nullable
    private final String causedBy;

    @Nullable
    private final LatLon centerLocation;

    @NotNull
    private final String type;

    public static /* synthetic */ CameraPositionEvent copy$default(CameraPositionEvent cameraPositionEvent, String str, String str2, LatLon latLon, int i, Object obj) {
        if ((i & 1) != 0) {
            str = cameraPositionEvent.type;
        }
        if ((i & 2) != 0) {
            str2 = cameraPositionEvent.causedBy;
        }
        if ((i & 4) != 0) {
            latLon = cameraPositionEvent.centerLocation;
        }
        return cameraPositionEvent.copy(str, str2, latLon);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCausedBy() {
        return this.causedBy;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LatLon getCenterLocation() {
        return this.centerLocation;
    }

    @NotNull
    public final CameraPositionEvent copy(@NotNull String type, @Nullable String causedBy, @Nullable LatLon centerLocation) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new CameraPositionEvent(type, causedBy, centerLocation);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraPositionEvent)) {
            return false;
        }
        CameraPositionEvent cameraPositionEvent = (CameraPositionEvent) other;
        return Intrinsics.areEqual(this.type, cameraPositionEvent.type) && Intrinsics.areEqual(this.causedBy, cameraPositionEvent.causedBy) && Intrinsics.areEqual(this.centerLocation, cameraPositionEvent.centerLocation);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.causedBy;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LatLon latLon = this.centerLocation;
        return iHashCode2 + (latLon != null ? latLon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CameraPositionEvent(type=" + this.type + ", causedBy=" + this.causedBy + ", centerLocation=" + this.centerLocation + DinamicTokenizer.TokenRPR;
    }

    public CameraPositionEvent(@NotNull String type, @Nullable String str, @Nullable LatLon latLon) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.causedBy = str;
        this.centerLocation = latLon;
    }

    public /* synthetic */ CameraPositionEvent(String str, String str2, LatLon latLon, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "end" : str, str2, latLon);
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getCausedBy() {
        return this.causedBy;
    }

    @Nullable
    public final LatLon getCenterLocation() {
        return this.centerLocation;
    }
}

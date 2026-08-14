package com.tmall.campus.map.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MarkerInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0001.B[\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010\"\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000eHÆ\u0003Jv\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010(J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\bHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u001d\u0010\u0013¨\u0006/"}, m86443d2 = {"Lcom/tmall/campus/map/bean/MarkerInfo;", "", "id", "", "latitude", "", "longitude", "width", "", "height", "iconPath", "type", "name", "callout", "Lcom/tmall/campus/map/bean/MarkerInfo$CallOut;", "(Ljava/lang/String;DDLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/map/bean/MarkerInfo$CallOut;)V", "getCallout", "()Lcom/tmall/campus/map/bean/MarkerInfo$CallOut;", "getHeight", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getIconPath", "()Ljava/lang/String;", "getId", "getLatitude", "()D", "getLongitude", "getName", "getType", "getWidth", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;DDLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/map/bean/MarkerInfo$CallOut;)Lcom/tmall/campus/map/bean/MarkerInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "CallOut", "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MarkerInfo {

    @Nullable
    private final CallOut callout;

    @Nullable
    private final Integer height;

    @Nullable
    private final String iconPath;

    @Nullable
    private final String id;
    private final double latitude;
    private final double longitude;

    @Nullable
    private final String name;

    @Nullable
    private final String type;

    @Nullable
    private final Integer width;

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getLatitude() {
        return this.latitude;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getLongitude() {
        return this.longitude;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getWidth() {
        return this.width;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getIconPath() {
        return this.iconPath;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final CallOut getCallout() {
        return this.callout;
    }

    @NotNull
    public final MarkerInfo copy(@Nullable String id, double latitude, double longitude, @Nullable Integer width, @Nullable Integer height, @Nullable String iconPath, @Nullable String type, @Nullable String name, @Nullable CallOut callout) {
        return new MarkerInfo(id, latitude, longitude, width, height, iconPath, type, name, callout);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MarkerInfo)) {
            return false;
        }
        MarkerInfo markerInfo = (MarkerInfo) other;
        return Intrinsics.areEqual(this.id, markerInfo.id) && Double.compare(this.latitude, markerInfo.latitude) == 0 && Double.compare(this.longitude, markerInfo.longitude) == 0 && Intrinsics.areEqual(this.width, markerInfo.width) && Intrinsics.areEqual(this.height, markerInfo.height) && Intrinsics.areEqual(this.iconPath, markerInfo.iconPath) && Intrinsics.areEqual(this.type, markerInfo.type) && Intrinsics.areEqual(this.name, markerInfo.name) && Intrinsics.areEqual(this.callout, markerInfo.callout);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + Double.hashCode(this.latitude)) * 31) + Double.hashCode(this.longitude)) * 31;
        Integer num = this.width;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.height;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.iconPath;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.type;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.name;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        CallOut callOut = this.callout;
        return iHashCode6 + (callOut != null ? callOut.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MarkerInfo(id=" + this.id + ", latitude=" + this.latitude + ", longitude=" + this.longitude + ", width=" + this.width + ", height=" + this.height + ", iconPath=" + this.iconPath + ", type=" + this.type + ", name=" + this.name + ", callout=" + this.callout + DinamicTokenizer.TokenRPR;
    }

    public MarkerInfo(@Nullable String str, double d, double d2, @Nullable Integer num, @Nullable Integer num2, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable CallOut callOut) {
        this.id = str;
        this.latitude = d;
        this.longitude = d2;
        this.width = num;
        this.height = num2;
        this.iconPath = str2;
        this.type = str3;
        this.name = str4;
        this.callout = callOut;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    public final double getLatitude() {
        return this.latitude;
    }

    public final double getLongitude() {
        return this.longitude;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    @Nullable
    public final String getIconPath() {
        return this.iconPath;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final CallOut getCallout() {
        return this.callout;
    }

    /* JADX INFO: compiled from: MarkerInfo.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jl\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0006HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000e¨\u0006("}, m86443d2 = {"Lcom/tmall/campus/map/bean/MarkerInfo$CallOut;", "", "content", "", "color", "fontSize", "", "borderRadius", "bgColor", "padding", "display", MUSConstants.TEXT_ALIGN, "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getBgColor", "()Ljava/lang/String;", "getBorderRadius", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getColor", "getContent", "getDisplay", "getFontSize", "()I", "getPadding", "getTextAlign", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/map/bean/MarkerInfo$CallOut;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_map_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CallOut {

        @Nullable
        private final String bgColor;

        @Nullable
        private final Integer borderRadius;

        @Nullable
        private final String color;

        @Nullable
        private final String content;

        @Nullable
        private final String display;
        private final int fontSize;

        @Nullable
        private final Integer padding;

        @Nullable
        private final String textAlign;

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getContent() {
            return this.content;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getColor() {
            return this.color;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getFontSize() {
            return this.fontSize;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final Integer getBorderRadius() {
            return this.borderRadius;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getBgColor() {
            return this.bgColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Integer getPadding() {
            return this.padding;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDisplay() {
            return this.display;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getTextAlign() {
            return this.textAlign;
        }

        @NotNull
        public final CallOut copy(@Nullable String content, @Nullable String color, int fontSize, @Nullable Integer borderRadius, @Nullable String bgColor, @Nullable Integer padding, @Nullable String display, @Nullable String textAlign) {
            return new CallOut(content, color, fontSize, borderRadius, bgColor, padding, display, textAlign);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CallOut)) {
                return false;
            }
            CallOut callOut = (CallOut) other;
            return Intrinsics.areEqual(this.content, callOut.content) && Intrinsics.areEqual(this.color, callOut.color) && this.fontSize == callOut.fontSize && Intrinsics.areEqual(this.borderRadius, callOut.borderRadius) && Intrinsics.areEqual(this.bgColor, callOut.bgColor) && Intrinsics.areEqual(this.padding, callOut.padding) && Intrinsics.areEqual(this.display, callOut.display) && Intrinsics.areEqual(this.textAlign, callOut.textAlign);
        }

        public int hashCode() {
            String str = this.content;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.color;
            int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.fontSize)) * 31;
            Integer num = this.borderRadius;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            String str3 = this.bgColor;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num2 = this.padding;
            int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str4 = this.display;
            int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.textAlign;
            return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CallOut(content=" + this.content + ", color=" + this.color + ", fontSize=" + this.fontSize + ", borderRadius=" + this.borderRadius + ", bgColor=" + this.bgColor + ", padding=" + this.padding + ", display=" + this.display + ", textAlign=" + this.textAlign + DinamicTokenizer.TokenRPR;
        }

        public CallOut(@Nullable String str, @Nullable String str2, int i, @Nullable Integer num, @Nullable String str3, @Nullable Integer num2, @Nullable String str4, @Nullable String str5) {
            this.content = str;
            this.color = str2;
            this.fontSize = i;
            this.borderRadius = num;
            this.bgColor = str3;
            this.padding = num2;
            this.display = str4;
            this.textAlign = str5;
        }

        @Nullable
        public final String getContent() {
            return this.content;
        }

        @Nullable
        public final String getColor() {
            return this.color;
        }

        public final int getFontSize() {
            return this.fontSize;
        }

        @Nullable
        public final Integer getBorderRadius() {
            return this.borderRadius;
        }

        @Nullable
        public final String getBgColor() {
            return this.bgColor;
        }

        @Nullable
        public final Integer getPadding() {
            return this.padding;
        }

        @Nullable
        public final String getDisplay() {
            return this.display;
        }

        @Nullable
        public final String getTextAlign() {
            return this.textAlign;
        }
    }
}

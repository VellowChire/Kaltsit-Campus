package com.tmall.campus.home.popup;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PopupInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004BA\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\fJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003JQ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\u0018\u0010#\u001a\u00020$2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010%\u001a\u00020\u001cH\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000e¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/home/popup/PopupInfo;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "taskId", "", AtomString.ATOM_EXT_img, "jumpUrl", "miaozhenStatistics", "miaozhenActivityId", "miaozhenSpid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getImg", "()Ljava/lang/String;", "getJumpUrl", "getMiaozhenActivityId", "getMiaozhenSpid", "getMiaozhenStatistics", "getTaskId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "flags", "CREATOR", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PopupInfo implements Parcelable {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String img;

    @Nullable
    private final String jumpUrl;

    @Nullable
    private final String miaozhenActivityId;

    @Nullable
    private final String miaozhenSpid;

    @Nullable
    private final String miaozhenStatistics;

    @Nullable
    private final String taskId;

    public static /* synthetic */ PopupInfo copy$default(PopupInfo popupInfo, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = popupInfo.taskId;
        }
        if ((i & 2) != 0) {
            str2 = popupInfo.img;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = popupInfo.jumpUrl;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = popupInfo.miaozhenStatistics;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = popupInfo.miaozhenActivityId;
        }
        String str10 = str5;
        if ((i & 32) != 0) {
            str6 = popupInfo.miaozhenSpid;
        }
        return popupInfo.copy(str, str7, str8, str9, str10, str6);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getImg() {
        return this.img;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMiaozhenStatistics() {
        return this.miaozhenStatistics;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMiaozhenActivityId() {
        return this.miaozhenActivityId;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getMiaozhenSpid() {
        return this.miaozhenSpid;
    }

    @NotNull
    public final PopupInfo copy(@Nullable String taskId, @Nullable String img, @Nullable String jumpUrl, @Nullable String miaozhenStatistics, @Nullable String miaozhenActivityId, @Nullable String miaozhenSpid) {
        return new PopupInfo(taskId, img, jumpUrl, miaozhenStatistics, miaozhenActivityId, miaozhenSpid);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopupInfo)) {
            return false;
        }
        PopupInfo popupInfo = (PopupInfo) other;
        return Intrinsics.areEqual(this.taskId, popupInfo.taskId) && Intrinsics.areEqual(this.img, popupInfo.img) && Intrinsics.areEqual(this.jumpUrl, popupInfo.jumpUrl) && Intrinsics.areEqual(this.miaozhenStatistics, popupInfo.miaozhenStatistics) && Intrinsics.areEqual(this.miaozhenActivityId, popupInfo.miaozhenActivityId) && Intrinsics.areEqual(this.miaozhenSpid, popupInfo.miaozhenSpid);
    }

    public int hashCode() {
        String str = this.taskId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.img;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.jumpUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.miaozhenStatistics;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.miaozhenActivityId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.miaozhenSpid;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PopupInfo(taskId=" + this.taskId + ", img=" + this.img + ", jumpUrl=" + this.jumpUrl + ", miaozhenStatistics=" + this.miaozhenStatistics + ", miaozhenActivityId=" + this.miaozhenActivityId + ", miaozhenSpid=" + this.miaozhenSpid + DinamicTokenizer.TokenRPR;
    }

    public PopupInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6) {
        this.taskId = str;
        this.img = str2;
        this.jumpUrl = str3;
        this.miaozhenStatistics = str4;
        this.miaozhenActivityId = str5;
        this.miaozhenSpid = str6;
    }

    @Nullable
    public final String getTaskId() {
        return this.taskId;
    }

    @Nullable
    public final String getImg() {
        return this.img;
    }

    @Nullable
    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    @Nullable
    public final String getMiaozhenStatistics() {
        return this.miaozhenStatistics;
    }

    @Nullable
    public final String getMiaozhenActivityId() {
        return this.miaozhenActivityId;
    }

    @Nullable
    public final String getMiaozhenSpid() {
        return this.miaozhenSpid;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PopupInfo(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.taskId);
        parcel.writeString(this.img);
        parcel.writeString(this.jumpUrl);
        parcel.writeString(this.miaozhenStatistics);
        parcel.writeString(this.miaozhenActivityId);
        parcel.writeString(this.miaozhenSpid);
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.popup.PopupInfo$CREATOR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PopupInfo.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/home/popup/PopupInfo$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/tmall/campus/home/popup/PopupInfo;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/tmall/campus/home/popup/PopupInfo;", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion implements Parcelable.Creator<PopupInfo> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public PopupInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PopupInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public PopupInfo[] newArray(int size) {
            return new PopupInfo[size];
        }
    }
}

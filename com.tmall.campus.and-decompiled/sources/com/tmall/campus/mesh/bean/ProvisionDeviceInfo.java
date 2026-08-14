package com.tmall.campus.mesh.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.accs.common.Constants;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: JSRequestBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\bHÆ\u0003JM\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\bHÆ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0018HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0018HÖ\u0001R\u001b\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r¨\u0006$"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/ProvisionDeviceInfo;", "Landroid/os/Parcelable;", AlipayConstant.SSO_ALIPAY_UUID_KEY, "", "name", Constants.KYE_MAC_ADDRESS, "unicastAddress", "groupAdds", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getGroupAdds", "()Ljava/util/List;", "getMacAddress", "()Ljava/lang/String;", "getName", "getUnicastAddress", "getUuid", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ProvisionDeviceInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ProvisionDeviceInfo> CREATOR = new Creator();

    @Nullable
    private final List<String> groupAdds;

    @Nullable
    private final String macAddress;

    @Nullable
    private final String name;

    @Nullable
    private final String unicastAddress;

    @Nullable
    private final String uuid;

    /* JADX INFO: compiled from: JSRequestBean.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<ProvisionDeviceInfo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ProvisionDeviceInfo createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProvisionDeviceInfo(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ProvisionDeviceInfo[] newArray(int i) {
            return new ProvisionDeviceInfo[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProvisionDeviceInfo copy$default(ProvisionDeviceInfo provisionDeviceInfo, String str, String str2, String str3, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = provisionDeviceInfo.uuid;
        }
        if ((i & 2) != 0) {
            str2 = provisionDeviceInfo.name;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = provisionDeviceInfo.macAddress;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            str4 = provisionDeviceInfo.unicastAddress;
        }
        String str7 = str4;
        if ((i & 16) != 0) {
            list = provisionDeviceInfo.groupAdds;
        }
        return provisionDeviceInfo.copy(str, str5, str6, str7, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMacAddress() {
        return this.macAddress;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUnicastAddress() {
        return this.unicastAddress;
    }

    @Nullable
    public final List<String> component5() {
        return this.groupAdds;
    }

    @NotNull
    public final ProvisionDeviceInfo copy(@Nullable String uuid, @Nullable String name, @Nullable String macAddress, @Nullable String unicastAddress, @Nullable List<String> groupAdds) {
        return new ProvisionDeviceInfo(uuid, name, macAddress, unicastAddress, groupAdds);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProvisionDeviceInfo)) {
            return false;
        }
        ProvisionDeviceInfo provisionDeviceInfo = (ProvisionDeviceInfo) other;
        return Intrinsics.areEqual(this.uuid, provisionDeviceInfo.uuid) && Intrinsics.areEqual(this.name, provisionDeviceInfo.name) && Intrinsics.areEqual(this.macAddress, provisionDeviceInfo.macAddress) && Intrinsics.areEqual(this.unicastAddress, provisionDeviceInfo.unicastAddress) && Intrinsics.areEqual(this.groupAdds, provisionDeviceInfo.groupAdds);
    }

    public int hashCode() {
        String str = this.uuid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.macAddress;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.unicastAddress;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.groupAdds;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ProvisionDeviceInfo(uuid=" + this.uuid + ", name=" + this.name + ", macAddress=" + this.macAddress + ", unicastAddress=" + this.unicastAddress + ", groupAdds=" + this.groupAdds + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeString(this.uuid);
        parcel.writeString(this.name);
        parcel.writeString(this.macAddress);
        parcel.writeString(this.unicastAddress);
        parcel.writeStringList(this.groupAdds);
    }

    public ProvisionDeviceInfo(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<String> list) {
        this.uuid = str;
        this.name = str2;
        this.macAddress = str3;
        this.unicastAddress = str4;
        this.groupAdds = list;
    }

    @Nullable
    public final String getUuid() {
        return this.uuid;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getMacAddress() {
        return this.macAddress;
    }

    @Nullable
    public final String getUnicastAddress() {
        return this.unicastAddress;
    }

    @Nullable
    public final List<String> getGroupAdds() {
        return this.groupAdds;
    }
}

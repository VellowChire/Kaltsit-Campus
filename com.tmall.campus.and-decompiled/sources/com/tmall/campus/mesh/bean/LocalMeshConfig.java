package com.tmall.campus.mesh.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.mesh.bean.MeshConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LocalMeshConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB)\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0013\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0003J1\u0010\r\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\u0019\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u000fHÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/LocalMeshConfig;", "Landroid/os/Parcelable;", "netKeys", "", "Lcom/tmall/campus/mesh/bean/LocalMeshConfig$LocalNetKey;", "nodes", "Lcom/tmall/campus/mesh/bean/LocalMeshConfig$Nodes;", "(Ljava/util/List;Ljava/util/List;)V", "getNetKeys", "()Ljava/util/List;", "getNodes", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "LocalNetKey", "Nodes", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class LocalMeshConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LocalMeshConfig> CREATOR = new Creator();

    @Nullable
    private final List<LocalNetKey> netKeys;

    @Nullable
    private final List<Nodes> nodes;

    /* JADX INFO: compiled from: LocalMeshConfig.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<LocalMeshConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final LocalMeshConfig createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readInt() == 0 ? null : LocalNetKey.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList3.add(parcel.readInt() == 0 ? null : Nodes.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList3;
            }
            return new LocalMeshConfig(arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final LocalMeshConfig[] newArray(int i) {
            return new LocalMeshConfig[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalMeshConfig copy$default(LocalMeshConfig localMeshConfig, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = localMeshConfig.netKeys;
        }
        if ((i & 2) != 0) {
            list2 = localMeshConfig.nodes;
        }
        return localMeshConfig.copy(list, list2);
    }

    @Nullable
    public final List<LocalNetKey> component1() {
        return this.netKeys;
    }

    @Nullable
    public final List<Nodes> component2() {
        return this.nodes;
    }

    @NotNull
    public final LocalMeshConfig copy(@Nullable List<LocalNetKey> netKeys, @Nullable List<Nodes> nodes) {
        return new LocalMeshConfig(netKeys, nodes);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalMeshConfig)) {
            return false;
        }
        LocalMeshConfig localMeshConfig = (LocalMeshConfig) other;
        return Intrinsics.areEqual(this.netKeys, localMeshConfig.netKeys) && Intrinsics.areEqual(this.nodes, localMeshConfig.nodes);
    }

    public int hashCode() {
        List<LocalNetKey> list = this.netKeys;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Nodes> list2 = this.nodes;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LocalMeshConfig(netKeys=" + this.netKeys + ", nodes=" + this.nodes + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        List<LocalNetKey> list = this.netKeys;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (LocalNetKey localNetKey : list) {
                if (localNetKey == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    localNetKey.writeToParcel(parcel, flags);
                }
            }
        }
        List<Nodes> list2 = this.nodes;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        for (Nodes nodes : list2) {
            if (nodes == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                nodes.writeToParcel(parcel, flags);
            }
        }
    }

    public LocalMeshConfig(@Nullable List<LocalNetKey> list, @Nullable List<Nodes> list2) {
        this.netKeys = list;
        this.nodes = list2;
    }

    @Nullable
    public final List<LocalNetKey> getNetKeys() {
        return this.netKeys;
    }

    @Nullable
    public final List<Nodes> getNodes() {
        return this.nodes;
    }

    /* JADX INFO: compiled from: LocalMeshConfig.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0012HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/LocalMeshConfig$LocalNetKey;", "Landroid/os/Parcelable;", "key", "", "appKeys", "", "IVIndex", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getIVIndex", "()Ljava/lang/String;", "getAppKeys", "()Ljava/util/List;", "getKey", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class LocalNetKey implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<LocalNetKey> CREATOR = new Creator();

        @Nullable
        private final String IVIndex;

        @Nullable
        private final List<String> appKeys;

        @Nullable
        private final String key;

        /* JADX INFO: compiled from: LocalMeshConfig.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<LocalNetKey> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final LocalNetKey createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new LocalNetKey(parcel.readString(), parcel.createStringArrayList(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final LocalNetKey[] newArray(int i) {
                return new LocalNetKey[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ LocalNetKey copy$default(LocalNetKey localNetKey, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = localNetKey.key;
            }
            if ((i & 2) != 0) {
                list = localNetKey.appKeys;
            }
            if ((i & 4) != 0) {
                str2 = localNetKey.IVIndex;
            }
            return localNetKey.copy(str, list, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final List<String> component2() {
            return this.appKeys;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIVIndex() {
            return this.IVIndex;
        }

        @NotNull
        public final LocalNetKey copy(@Nullable String key, @Nullable List<String> appKeys, @Nullable String IVIndex) {
            return new LocalNetKey(key, appKeys, IVIndex);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LocalNetKey)) {
                return false;
            }
            LocalNetKey localNetKey = (LocalNetKey) other;
            return Intrinsics.areEqual(this.key, localNetKey.key) && Intrinsics.areEqual(this.appKeys, localNetKey.appKeys) && Intrinsics.areEqual(this.IVIndex, localNetKey.IVIndex);
        }

        public int hashCode() {
            String str = this.key;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.appKeys;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.IVIndex;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "LocalNetKey(key=" + this.key + ", appKeys=" + this.appKeys + ", IVIndex=" + this.IVIndex + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.key);
            parcel.writeStringList(this.appKeys);
            parcel.writeString(this.IVIndex);
        }

        public LocalNetKey(@Nullable String str, @Nullable List<String> list, @Nullable String str2) {
            this.key = str;
            this.appKeys = list;
            this.IVIndex = str2;
        }

        @Nullable
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final List<String> getAppKeys() {
            return this.appKeys;
        }

        @Nullable
        public final String getIVIndex() {
            return this.IVIndex;
        }
    }

    /* JADX INFO: compiled from: LocalMeshConfig.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0003JU\u0010\u0017\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\u0019\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/LocalMeshConfig$Nodes;", "Landroid/os/Parcelable;", "appKeys", "", "Lcom/tmall/campus/mesh/bean/MeshConfig$AppKey;", "unicastAddress", "", "deviceUUID", "deviceKey", "groupAdds", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAppKeys", "()Ljava/util/List;", "getDeviceKey", "()Ljava/lang/String;", "getDeviceUUID", "getGroupAdds", "getUnicastAddress", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Nodes implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Nodes> CREATOR = new Creator();

        @Nullable
        private final List<MeshConfig.AppKey> appKeys;

        @Nullable
        private final String deviceKey;

        @Nullable
        private final String deviceUUID;

        @Nullable
        private final List<String> groupAdds;

        @Nullable
        private final String unicastAddress;

        /* JADX INFO: compiled from: LocalMeshConfig.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<Nodes> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Nodes createFromParcel(@NotNull Parcel parcel) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                if (parcel.readInt() == 0) {
                    arrayList = null;
                } else {
                    int i = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList2.add(parcel.readInt() == 0 ? null : MeshConfig.AppKey.CREATOR.createFromParcel(parcel));
                    }
                    arrayList = arrayList2;
                }
                return new Nodes(arrayList, parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Nodes[] newArray(int i) {
                return new Nodes[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Nodes copy$default(Nodes nodes, List list, String str, String str2, String str3, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = nodes.appKeys;
            }
            if ((i & 2) != 0) {
                str = nodes.unicastAddress;
            }
            String str4 = str;
            if ((i & 4) != 0) {
                str2 = nodes.deviceUUID;
            }
            String str5 = str2;
            if ((i & 8) != 0) {
                str3 = nodes.deviceKey;
            }
            String str6 = str3;
            if ((i & 16) != 0) {
                list2 = nodes.groupAdds;
            }
            return nodes.copy(list, str4, str5, str6, list2);
        }

        @Nullable
        public final List<MeshConfig.AppKey> component1() {
            return this.appKeys;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUnicastAddress() {
            return this.unicastAddress;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDeviceUUID() {
            return this.deviceUUID;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDeviceKey() {
            return this.deviceKey;
        }

        @Nullable
        public final List<String> component5() {
            return this.groupAdds;
        }

        @NotNull
        public final Nodes copy(@Nullable List<MeshConfig.AppKey> appKeys, @Nullable String unicastAddress, @Nullable String deviceUUID, @Nullable String deviceKey, @Nullable List<String> groupAdds) {
            return new Nodes(appKeys, unicastAddress, deviceUUID, deviceKey, groupAdds);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Nodes)) {
                return false;
            }
            Nodes nodes = (Nodes) other;
            return Intrinsics.areEqual(this.appKeys, nodes.appKeys) && Intrinsics.areEqual(this.unicastAddress, nodes.unicastAddress) && Intrinsics.areEqual(this.deviceUUID, nodes.deviceUUID) && Intrinsics.areEqual(this.deviceKey, nodes.deviceKey) && Intrinsics.areEqual(this.groupAdds, nodes.groupAdds);
        }

        public int hashCode() {
            List<MeshConfig.AppKey> list = this.appKeys;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.unicastAddress;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.deviceUUID;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.deviceKey;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<String> list2 = this.groupAdds;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Nodes(appKeys=" + this.appKeys + ", unicastAddress=" + this.unicastAddress + ", deviceUUID=" + this.deviceUUID + ", deviceKey=" + this.deviceKey + ", groupAdds=" + this.groupAdds + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            List<MeshConfig.AppKey> list = this.appKeys;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                for (MeshConfig.AppKey appKey : list) {
                    if (appKey == null) {
                        parcel.writeInt(0);
                    } else {
                        parcel.writeInt(1);
                        appKey.writeToParcel(parcel, flags);
                    }
                }
            }
            parcel.writeString(this.unicastAddress);
            parcel.writeString(this.deviceUUID);
            parcel.writeString(this.deviceKey);
            parcel.writeStringList(this.groupAdds);
        }

        public Nodes(@Nullable List<MeshConfig.AppKey> list, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list2) {
            this.appKeys = list;
            this.unicastAddress = str;
            this.deviceUUID = str2;
            this.deviceKey = str3;
            this.groupAdds = list2;
        }

        @Nullable
        public final List<MeshConfig.AppKey> getAppKeys() {
            return this.appKeys;
        }

        @Nullable
        public final String getUnicastAddress() {
            return this.unicastAddress;
        }

        @Nullable
        public final String getDeviceUUID() {
            return this.deviceUUID;
        }

        @Nullable
        public final String getDeviceKey() {
            return this.deviceKey;
        }

        @Nullable
        public final List<String> getGroupAdds() {
            return this.groupAdds;
        }
    }
}

package com.tmall.campus.mesh.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MeshConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0004%&'(B=\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0013\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003JI\u0010\u0017\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\nHÖ\u0001J\u0019\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/MeshConfig;", "Landroid/os/Parcelable;", "netKeys", "", "Lcom/tmall/campus/mesh/bean/MeshConfig$NetKey;", "nodes", "Lcom/tmall/campus/mesh/bean/MeshConfig$Nodes;", "provisioner", "Lcom/tmall/campus/mesh/bean/MeshConfig$Provisioner;", "meshId", "", "(Ljava/util/List;Ljava/util/List;Lcom/tmall/campus/mesh/bean/MeshConfig$Provisioner;Ljava/lang/String;)V", "getMeshId", "()Ljava/lang/String;", "getNetKeys", "()Ljava/util/List;", "getNodes", "getProvisioner", "()Lcom/tmall/campus/mesh/bean/MeshConfig$Provisioner;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "AppKey", "NetKey", "Nodes", "Provisioner", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MeshConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MeshConfig> CREATOR = new Creator();

    @Nullable
    private final String meshId;

    @Nullable
    private final List<NetKey> netKeys;

    @Nullable
    private final List<Nodes> nodes;

    @Nullable
    private final Provisioner provisioner;

    /* JADX INFO: compiled from: MeshConfig.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Creator implements Parcelable.Creator<MeshConfig> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final MeshConfig createFromParcel(@NotNull Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readInt() == 0 ? null : NetKey.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(parcel.readInt() == 0 ? null : Nodes.CREATOR.createFromParcel(parcel));
                }
            }
            return new MeshConfig(arrayList, arrayList2, parcel.readInt() != 0 ? Provisioner.CREATOR.createFromParcel(parcel) : null, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final MeshConfig[] newArray(int i) {
            return new MeshConfig[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MeshConfig copy$default(MeshConfig meshConfig, List list, List list2, Provisioner provisioner, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = meshConfig.netKeys;
        }
        if ((i & 2) != 0) {
            list2 = meshConfig.nodes;
        }
        if ((i & 4) != 0) {
            provisioner = meshConfig.provisioner;
        }
        if ((i & 8) != 0) {
            str = meshConfig.meshId;
        }
        return meshConfig.copy(list, list2, provisioner, str);
    }

    @Nullable
    public final List<NetKey> component1() {
        return this.netKeys;
    }

    @Nullable
    public final List<Nodes> component2() {
        return this.nodes;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Provisioner getProvisioner() {
        return this.provisioner;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMeshId() {
        return this.meshId;
    }

    @NotNull
    public final MeshConfig copy(@Nullable List<NetKey> netKeys, @Nullable List<Nodes> nodes, @Nullable Provisioner provisioner, @Nullable String meshId) {
        return new MeshConfig(netKeys, nodes, provisioner, meshId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MeshConfig)) {
            return false;
        }
        MeshConfig meshConfig = (MeshConfig) other;
        return Intrinsics.areEqual(this.netKeys, meshConfig.netKeys) && Intrinsics.areEqual(this.nodes, meshConfig.nodes) && Intrinsics.areEqual(this.provisioner, meshConfig.provisioner) && Intrinsics.areEqual(this.meshId, meshConfig.meshId);
    }

    public int hashCode() {
        List<NetKey> list = this.netKeys;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Nodes> list2 = this.nodes;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Provisioner provisioner = this.provisioner;
        int iHashCode3 = (iHashCode2 + (provisioner == null ? 0 : provisioner.hashCode())) * 31;
        String str = this.meshId;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MeshConfig(netKeys=" + this.netKeys + ", nodes=" + this.nodes + ", provisioner=" + this.provisioner + ", meshId=" + this.meshId + DinamicTokenizer.TokenRPR;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        List<NetKey> list = this.netKeys;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (NetKey netKey : list) {
                if (netKey == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    netKey.writeToParcel(parcel, flags);
                }
            }
        }
        List<Nodes> list2 = this.nodes;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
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
        Provisioner provisioner = this.provisioner;
        if (provisioner == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            provisioner.writeToParcel(parcel, flags);
        }
        parcel.writeString(this.meshId);
    }

    public MeshConfig(@Nullable List<NetKey> list, @Nullable List<Nodes> list2, @Nullable Provisioner provisioner, @Nullable String str) {
        this.netKeys = list;
        this.nodes = list2;
        this.provisioner = provisioner;
        this.meshId = str;
    }

    @Nullable
    public final List<NetKey> getNetKeys() {
        return this.netKeys;
    }

    @Nullable
    public final List<Nodes> getNodes() {
        return this.nodes;
    }

    @Nullable
    public final Provisioner getProvisioner() {
        return this.provisioner;
    }

    @Nullable
    public final String getMeshId() {
        return this.meshId;
    }

    /* JADX INFO: compiled from: MeshConfig.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/MeshConfig$NetKey;", "Landroid/os/Parcelable;", "key", "", "appKeys", "", "Lcom/tmall/campus/mesh/bean/MeshConfig$AppKey;", "IVIndex", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getIVIndex", "()Ljava/lang/String;", "getAppKeys", "()Ljava/util/List;", "getKey", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class NetKey implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<NetKey> CREATOR = new Creator();

        @Nullable
        private final String IVIndex;

        @Nullable
        private final List<AppKey> appKeys;

        @Nullable
        private final String key;

        /* JADX INFO: compiled from: MeshConfig.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<NetKey> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final NetKey createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                ArrayList arrayList = null;
                if (parcel.readInt() != 0) {
                    int i = parcel.readInt();
                    ArrayList arrayList2 = new ArrayList(i);
                    for (int i2 = 0; i2 != i; i2++) {
                        arrayList2.add(parcel.readInt() == 0 ? null : AppKey.CREATOR.createFromParcel(parcel));
                    }
                    arrayList = arrayList2;
                }
                return new NetKey(string, arrayList, parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final NetKey[] newArray(int i) {
                return new NetKey[i];
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ NetKey copy$default(NetKey netKey, String str, List list, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = netKey.key;
            }
            if ((i & 2) != 0) {
                list = netKey.appKeys;
            }
            if ((i & 4) != 0) {
                str2 = netKey.IVIndex;
            }
            return netKey.copy(str, list, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final List<AppKey> component2() {
            return this.appKeys;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getIVIndex() {
            return this.IVIndex;
        }

        @NotNull
        public final NetKey copy(@Nullable String key, @Nullable List<AppKey> appKeys, @Nullable String IVIndex) {
            return new NetKey(key, appKeys, IVIndex);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NetKey)) {
                return false;
            }
            NetKey netKey = (NetKey) other;
            return Intrinsics.areEqual(this.key, netKey.key) && Intrinsics.areEqual(this.appKeys, netKey.appKeys) && Intrinsics.areEqual(this.IVIndex, netKey.IVIndex);
        }

        public int hashCode() {
            String str = this.key;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<AppKey> list = this.appKeys;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.IVIndex;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NetKey(key=" + this.key + ", appKeys=" + this.appKeys + ", IVIndex=" + this.IVIndex + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.key);
            List<AppKey> list = this.appKeys;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                for (AppKey appKey : list) {
                    if (appKey == null) {
                        parcel.writeInt(0);
                    } else {
                        parcel.writeInt(1);
                        appKey.writeToParcel(parcel, flags);
                    }
                }
            }
            parcel.writeString(this.IVIndex);
        }

        public NetKey(@Nullable String str, @Nullable List<AppKey> list, @Nullable String str2) {
            this.key = str;
            this.appKeys = list;
            this.IVIndex = str2;
        }

        @Nullable
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final List<AppKey> getAppKeys() {
            return this.appKeys;
        }

        @Nullable
        public final String getIVIndex() {
            return this.IVIndex;
        }
    }

    /* JADX INFO: compiled from: MeshConfig.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u0010\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0003JU\u0010\u0017\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003HÆ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\u0019\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e¨\u0006%"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/MeshConfig$Nodes;", "Landroid/os/Parcelable;", "appKeys", "", "Lcom/tmall/campus/mesh/bean/MeshConfig$AppKey;", "unicastAddress", "", AlipayConstant.SSO_ALIPAY_UUID_KEY, "deviceKey", "groupAdds", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAppKeys", "()Ljava/util/List;", "getDeviceKey", "()Ljava/lang/String;", "getGroupAdds", "getUnicastAddress", "getUuid", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Nodes implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Nodes> CREATOR = new Creator();

        @Nullable
        private final List<AppKey> appKeys;

        @Nullable
        private final String deviceKey;

        @Nullable
        private final List<String> groupAdds;

        @Nullable
        private final String unicastAddress;

        @Nullable
        private final String uuid;

        /* JADX INFO: compiled from: MeshConfig.kt */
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
                        arrayList2.add(parcel.readInt() == 0 ? null : AppKey.CREATOR.createFromParcel(parcel));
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
                str2 = nodes.uuid;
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
        public final List<AppKey> component1() {
            return this.appKeys;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUnicastAddress() {
            return this.unicastAddress;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getUuid() {
            return this.uuid;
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
        public final Nodes copy(@Nullable List<AppKey> appKeys, @Nullable String unicastAddress, @Nullable String uuid, @Nullable String deviceKey, @Nullable List<String> groupAdds) {
            return new Nodes(appKeys, unicastAddress, uuid, deviceKey, groupAdds);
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
            return Intrinsics.areEqual(this.appKeys, nodes.appKeys) && Intrinsics.areEqual(this.unicastAddress, nodes.unicastAddress) && Intrinsics.areEqual(this.uuid, nodes.uuid) && Intrinsics.areEqual(this.deviceKey, nodes.deviceKey) && Intrinsics.areEqual(this.groupAdds, nodes.groupAdds);
        }

        public int hashCode() {
            List<AppKey> list = this.appKeys;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.unicastAddress;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.uuid;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.deviceKey;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            List<String> list2 = this.groupAdds;
            return iHashCode4 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Nodes(appKeys=" + this.appKeys + ", unicastAddress=" + this.unicastAddress + ", uuid=" + this.uuid + ", deviceKey=" + this.deviceKey + ", groupAdds=" + this.groupAdds + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            List<AppKey> list = this.appKeys;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                for (AppKey appKey : list) {
                    if (appKey == null) {
                        parcel.writeInt(0);
                    } else {
                        parcel.writeInt(1);
                        appKey.writeToParcel(parcel, flags);
                    }
                }
            }
            parcel.writeString(this.unicastAddress);
            parcel.writeString(this.uuid);
            parcel.writeString(this.deviceKey);
            parcel.writeStringList(this.groupAdds);
        }

        public Nodes(@Nullable List<AppKey> list, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable List<String> list2) {
            this.appKeys = list;
            this.unicastAddress = str;
            this.uuid = str2;
            this.deviceKey = str3;
            this.groupAdds = list2;
        }

        @Nullable
        public final List<AppKey> getAppKeys() {
            return this.appKeys;
        }

        @Nullable
        public final String getUnicastAddress() {
            return this.unicastAddress;
        }

        @Nullable
        public final String getUuid() {
            return this.uuid;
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

    /* JADX INFO: compiled from: MeshConfig.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\nHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/MeshConfig$Provisioner;", "Landroid/os/Parcelable;", "unicastAddress", "", "(Ljava/lang/String;)V", "getUnicastAddress", "()Ljava/lang/String;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class Provisioner implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Provisioner> CREATOR = new Creator();

        @Nullable
        private final String unicastAddress;

        /* JADX INFO: compiled from: MeshConfig.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<Provisioner> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Provisioner createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Provisioner(parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final Provisioner[] newArray(int i) {
                return new Provisioner[i];
            }
        }

        public static /* synthetic */ Provisioner copy$default(Provisioner provisioner, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = provisioner.unicastAddress;
            }
            return provisioner.copy(str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUnicastAddress() {
            return this.unicastAddress;
        }

        @NotNull
        public final Provisioner copy(@Nullable String unicastAddress) {
            return new Provisioner(unicastAddress);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Provisioner) && Intrinsics.areEqual(this.unicastAddress, ((Provisioner) other).unicastAddress);
        }

        public int hashCode() {
            String str = this.unicastAddress;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Provisioner(unicastAddress=" + this.unicastAddress + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.unicastAddress);
        }

        public Provisioner(@Nullable String str) {
            this.unicastAddress = str;
        }

        @Nullable
        public final String getUnicastAddress() {
            return this.unicastAddress;
        }
    }

    /* JADX INFO: compiled from: MeshConfig.kt */
    @Keep
    @Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010\f\u001a\u00020\rHÖ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\rHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/mesh/bean/MeshConfig$AppKey;", "Landroid/os/Parcelable;", "key", "", "netKey", "(Ljava/lang/String;Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "getNetKey", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", AtomString.ATOM_toString, "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "biz_mesh_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class AppKey implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<AppKey> CREATOR = new Creator();

        @Nullable
        private final String key;

        @Nullable
        private final String netKey;

        /* JADX INFO: compiled from: MeshConfig.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public static final class Creator implements Parcelable.Creator<AppKey> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final AppKey createFromParcel(@NotNull Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new AppKey(parcel.readString(), parcel.readString());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @NotNull
            public final AppKey[] newArray(int i) {
                return new AppKey[i];
            }
        }

        public static /* synthetic */ AppKey copy$default(AppKey appKey, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = appKey.key;
            }
            if ((i & 2) != 0) {
                str2 = appKey.netKey;
            }
            return appKey.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNetKey() {
            return this.netKey;
        }

        @NotNull
        public final AppKey copy(@Nullable String key, @Nullable String netKey) {
            return new AppKey(key, netKey);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AppKey)) {
                return false;
            }
            AppKey appKey = (AppKey) other;
            return Intrinsics.areEqual(this.key, appKey.key) && Intrinsics.areEqual(this.netKey, appKey.netKey);
        }

        public int hashCode() {
            String str = this.key;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.netKey;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AppKey(key=" + this.key + ", netKey=" + this.netKey + DinamicTokenizer.TokenRPR;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel parcel, int flags) {
            Intrinsics.checkNotNullParameter(parcel, "out");
            parcel.writeString(this.key);
            parcel.writeString(this.netKey);
        }

        public AppKey(@Nullable String str, @Nullable String str2) {
            this.key = str;
            this.netKey = str2;
        }

        @Nullable
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final String getNetKey() {
            return this.netKey;
        }
    }
}

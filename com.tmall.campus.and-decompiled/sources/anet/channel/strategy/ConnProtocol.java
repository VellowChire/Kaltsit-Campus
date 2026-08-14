package anet.channel.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import anet.channel.strategy.StrategyResultParser;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ConnProtocol implements Serializable, Parcelable {
    private static final long serialVersionUID = -3523201990674557001L;
    final int isHttp;
    final int isHttp3;
    public final String name;
    public final String protocol;
    public final String publicKey;
    public final String rtt;
    private static Map<String, ConnProtocol> protocolMap = new HashMap();
    public static final ConnProtocol HTTP = valueOf("http", null, null);
    public static final ConnProtocol HTTPS = valueOf("https", null, null);
    public static final Parcelable.Creator<ConnProtocol> CREATOR = new Parcelable.Creator<ConnProtocol>() { // from class: anet.channel.strategy.ConnProtocol.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConnProtocol createFromParcel(Parcel parcel) {
            return new ConnProtocol(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConnProtocol[] newArray(int i) {
            return new ConnProtocol[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConnProtocol(Parcel parcel) {
        int i = parcel.readInt();
        if (i == 1) {
            this.protocol = parcel.readString();
            this.rtt = parcel.readString();
            this.publicKey = parcel.readString();
            this.name = parcel.readString();
            this.isHttp = parcel.readInt();
            this.isHttp3 = parcel.readInt();
            return;
        }
        throw new IllegalArgumentException("ConnProtocol Unsupported Parcelable version: " + i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        parcel.writeString(this.protocol);
        parcel.writeString(this.rtt);
        parcel.writeString(this.publicKey);
        parcel.writeString(this.name);
        parcel.writeInt(this.isHttp);
        parcel.writeInt(this.isHttp3);
    }

    public static ConnProtocol valueOf(StrategyResultParser.Aisles aisles) {
        if (aisles == null) {
            return null;
        }
        return valueOf(aisles.protocol, aisles.rtt, aisles.publicKey);
    }

    public static ConnProtocol valueOf(StrategyResultParser.ChannelAttribute channelAttribute) {
        if (channelAttribute == null) {
            return null;
        }
        return valueOf(channelAttribute.protocol, channelAttribute.rtt, channelAttribute.publicKey);
    }

    @Deprecated
    public static ConnProtocol valueOf(String str, String str2, String str3, @Deprecated boolean z) {
        return valueOf(str, str2, str3);
    }

    public static ConnProtocol valueOf(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strBuildName = buildName(str, str2, str3);
        synchronized (protocolMap) {
            try {
                if (protocolMap.containsKey(strBuildName)) {
                    return protocolMap.get(strBuildName);
                }
                ConnProtocol connProtocol = new ConnProtocol(strBuildName, str, str2, str3);
                protocolMap.put(strBuildName, connProtocol);
                return connProtocol;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private ConnProtocol(String str, String str2, String str3, String str4) {
        this.name = str;
        this.protocol = str2;
        this.rtt = str3;
        this.publicKey = str4;
        this.isHttp = ("http".equalsIgnoreCase(str2) || "https".equalsIgnoreCase(str2)) ? 1 : 0;
        this.isHttp3 = ("http3".equalsIgnoreCase(str2) || "http3_1rtt".equalsIgnoreCase(str2) || "http3plain".equalsIgnoreCase(str2)) ? 1 : 0;
    }

    private static String buildName(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return str;
        }
        StringBuilder sb = new StringBuilder(18);
        sb.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb.append("_");
            sb.append(str2);
        } else {
            sb.append("_0rtt");
        }
        sb.append("_");
        sb.append(str3);
        return sb.toString();
    }

    public String toString() {
        return this.name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ConnProtocol)) {
            return false;
        }
        return this.name.equals(((ConnProtocol) obj).name);
    }

    public int hashCode() {
        int iHashCode = 527 + this.protocol.hashCode();
        String str = this.rtt;
        if (str != null) {
            iHashCode = (iHashCode * 31) + str.hashCode();
        }
        String str2 = this.publicKey;
        return str2 != null ? (iHashCode * 31) + str2.hashCode() : iHashCode;
    }
}

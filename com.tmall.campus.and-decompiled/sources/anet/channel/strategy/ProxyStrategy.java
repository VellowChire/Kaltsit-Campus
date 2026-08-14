package anet.channel.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ProxyStrategy implements Serializable, Parcelable {
    public static final Parcelable.Creator<ProxyStrategy> CREATOR = new Parcelable.Creator<ProxyStrategy>() { // from class: anet.channel.strategy.ProxyStrategy.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProxyStrategy createFromParcel(Parcel parcel) {
            return new ProxyStrategy(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProxyStrategy[] newArray(int i) {
            return new ProxyStrategy[i];
        }
    };
    private static final long serialVersionUID = -9024837279783197261L;
    public ConnHistoryItem connHistoryItem;

    /* JADX INFO: renamed from: ip */
    public volatile String f151ip;
    public volatile int port;
    public volatile String protocol;
    public volatile int status;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ProxyStrategy(Parcel parcel) {
        this.status = -1;
        this.connHistoryItem = new ConnHistoryItem();
        int i = parcel.readInt();
        if (i == 1) {
            this.f151ip = parcel.readString();
            this.protocol = parcel.readString();
            this.port = parcel.readInt();
            this.status = parcel.readInt();
            this.connHistoryItem = (ConnHistoryItem) parcel.readParcelable(ConnHistoryItem.class.getClassLoader());
            return;
        }
        throw new IllegalArgumentException("ProxyStrategy Unsupported Parcelable version: " + i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        parcel.writeString(this.f151ip);
        parcel.writeString(this.protocol);
        parcel.writeInt(this.port);
        parcel.writeInt(this.status);
        parcel.writeParcelable(this.connHistoryItem, i);
    }

    public static ProxyStrategy create(String str, int i, String str2) {
        return new ProxyStrategy(str, i, str2);
    }

    private ProxyStrategy(String str, int i, String str2) {
        this.status = -1;
        this.connHistoryItem = new ConnHistoryItem();
        this.f151ip = str;
        this.port = i;
        this.protocol = str2;
    }

    public String toString() {
        return "{" + this.f151ip + ' ' + this.port + ' ' + this.protocol + " historyFail=" + this.connHistoryItem.countFail() + C3781i.f5608d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ProxyStrategy)) {
            return false;
        }
        ProxyStrategy proxyStrategy = (ProxyStrategy) obj;
        return this.port == proxyStrategy.port && this.f151ip.equals(proxyStrategy.f151ip) && this.protocol.equals(proxyStrategy.protocol);
    }

    public int hashCode() {
        return ((((527 + this.f151ip.hashCode()) * 31) + this.port) * 31) + this.protocol.hashCode();
    }
}

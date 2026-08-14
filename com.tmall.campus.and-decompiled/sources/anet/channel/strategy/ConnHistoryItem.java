package anet.channel.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.strategy.utils.SerialLruCache;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class ConnHistoryItem implements Serializable, Parcelable {
    private static final int BAN_THRESHOLD = 3;
    private static final int BAN_TIME = 300000;
    public static final Parcelable.Creator<ConnHistoryItem> CREATOR = new Parcelable.Creator<ConnHistoryItem>() { // from class: anet.channel.strategy.ConnHistoryItem.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConnHistoryItem createFromParcel(Parcel parcel) {
            return new ConnHistoryItem(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConnHistoryItem[] newArray(int i) {
            return new ConnHistoryItem[i];
        }
    };
    private static final long UPDATE_INTERVAL = 10000;
    private static final long VALID_PERIOD = 86400000;
    private static final long serialVersionUID = 5245740801355223771L;
    public Map<Integer, ConnHistoryItem> fgHistoryItemMap;
    public Map<Integer, ConnHistoryItem> forceCellHistoryItemMap;
    byte history;
    long lastFail;
    long lastSuccess;
    public Map<Integer, ConnHistoryItem> proxyHistoryItemMap;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ConnHistoryItem() {
        this.proxyHistoryItemMap = null;
        this.forceCellHistoryItemMap = null;
        this.fgHistoryItemMap = null;
        this.history = (byte) 0;
        this.lastSuccess = 0L;
        this.lastFail = 0L;
    }

    public ConnHistoryItem(Parcel parcel) {
        this.proxyHistoryItemMap = null;
        this.forceCellHistoryItemMap = null;
        this.fgHistoryItemMap = null;
        this.history = (byte) 0;
        this.lastSuccess = 0L;
        this.lastFail = 0L;
        int i = parcel.readInt();
        if (i == 1) {
            this.history = parcel.readByte();
            this.lastSuccess = parcel.readLong();
            this.lastFail = parcel.readLong();
            if (this.proxyHistoryItemMap == null) {
                this.proxyHistoryItemMap = new SerialLruCache(5);
            }
            parcel.readMap(this.proxyHistoryItemMap, ConnHistoryItem.class.getClassLoader());
            if (this.forceCellHistoryItemMap == null) {
                this.forceCellHistoryItemMap = new SerialLruCache(5);
            }
            parcel.readMap(this.forceCellHistoryItemMap, ConnHistoryItem.class.getClassLoader());
            if (this.fgHistoryItemMap == null) {
                this.fgHistoryItemMap = new SerialLruCache(5);
            }
            parcel.readMap(this.fgHistoryItemMap, ConnHistoryItem.class.getClassLoader());
            return;
        }
        throw new IllegalArgumentException("ConnHistoryItem Unsupported Parcelable version: " + i);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
        parcel.writeByte(this.history);
        parcel.writeLong(this.lastSuccess);
        parcel.writeLong(this.lastFail);
        parcel.writeMap(this.proxyHistoryItemMap);
        parcel.writeMap(this.forceCellHistoryItemMap);
        parcel.writeMap(this.fgHistoryItemMap);
    }

    public void update(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - (z ? this.lastSuccess : this.lastFail) > 10000) {
            this.history = (byte) ((this.history << 1) | (!z ? 1 : 0));
            if (z) {
                this.lastSuccess = jCurrentTimeMillis;
            } else {
                this.lastFail = jCurrentTimeMillis;
            }
        }
    }

    public int countFail() {
        int i = 0;
        for (int i2 = this.history & 255; i2 > 0; i2 >>= 1) {
            i += i2 & 1;
        }
        return i;
    }

    public boolean latestFail() {
        return (this.history & 1) == 1;
    }

    public boolean shouldBan() {
        return countFail() >= 3 && System.currentTimeMillis() - this.lastFail <= 300000;
    }

    public boolean isExpire() {
        long j = this.lastSuccess;
        long j2 = this.lastFail;
        if (j <= j2) {
            j = j2;
        }
        return j != 0 && System.currentTimeMillis() - j > 86400000;
    }

    public boolean isExpireStrategy() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.lastFail;
        if (j == 0 || j <= this.lastSuccess) {
            return false;
        }
        return jCurrentTimeMillis - j <= 600000 || shouldBan();
    }

    public boolean isUsed() {
        return (this.lastFail == 0 && this.lastSuccess == 0) ? false : true;
    }
}

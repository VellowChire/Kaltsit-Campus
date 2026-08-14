package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anetwork.channel.NetworkEvent$ProgressEvent;

/* JADX INFO: loaded from: classes.dex */
public class DefaultProgressEvent implements NetworkEvent$ProgressEvent, Parcelable {
    public static final Parcelable.Creator<DefaultProgressEvent> CREATOR = new Parcelable.Creator<DefaultProgressEvent>() { // from class: anetwork.channel.aidl.DefaultProgressEvent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DefaultProgressEvent createFromParcel(Parcel parcel) {
            return DefaultProgressEvent.readFromParcel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DefaultProgressEvent[] newArray(int i) {
            return new DefaultProgressEvent[i];
        }
    };
    private static final String TAG = "anet.DefaultProgressEvent";
    Object context;
    int fragmentIndex;
    int index;
    byte[] out;
    int size;
    int total;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DefaultProgressEvent() {
    }

    public DefaultProgressEvent(int i, int i2, int i3, byte[] bArr) {
        this.index = i;
        this.size = i2;
        this.total = i3;
        this.out = bArr;
    }

    public DefaultProgressEvent(int i, int i2, int i3, byte[] bArr, int i4) {
        this.index = i;
        this.size = i2;
        this.total = i3;
        this.out = bArr;
        this.fragmentIndex = i4;
    }

    public String getDesc() {
        return "";
    }

    @Override // anetwork.channel.NetworkEvent$ProgressEvent
    public int getSize() {
        return this.size;
    }

    @Override // anetwork.channel.NetworkEvent$ProgressEvent
    public int getTotal() {
        return this.total;
    }

    public Object getContext() {
        return this.context;
    }

    public void setContext(Object obj) {
        this.context = obj;
    }

    @Override // anetwork.channel.NetworkEvent$ProgressEvent
    public byte[] getBytedata() {
        return this.out;
    }

    public int getIndex() {
        return this.index;
    }

    public int getFragmentIndex() {
        return this.fragmentIndex;
    }

    public String toString() {
        return "DefaultProgressEvent [index=" + this.index + ", size=" + this.size + ", total=" + this.total + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.index);
        parcel.writeInt(this.size);
        parcel.writeInt(this.total);
        byte[] bArr = this.out;
        parcel.writeInt(bArr != null ? bArr.length : 0);
        parcel.writeByteArray(this.out);
        parcel.writeInt(this.fragmentIndex);
    }

    public static DefaultProgressEvent readFromParcel(Parcel parcel) {
        DefaultProgressEvent defaultProgressEvent = new DefaultProgressEvent();
        try {
            defaultProgressEvent.index = parcel.readInt();
            defaultProgressEvent.size = parcel.readInt();
            defaultProgressEvent.total = parcel.readInt();
            int i = parcel.readInt();
            if (i > 0) {
                byte[] bArr = new byte[i];
                parcel.readByteArray(bArr);
                defaultProgressEvent.out = bArr;
            }
            defaultProgressEvent.fragmentIndex = parcel.readInt();
        } catch (Exception unused) {
        }
        return defaultProgressEvent;
    }
}

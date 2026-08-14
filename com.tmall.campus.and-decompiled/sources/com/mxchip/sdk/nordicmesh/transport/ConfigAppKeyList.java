package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigAppKeyList extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigAppKeyList> CREATOR = new Parcelable.Creator<ConfigAppKeyList>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigAppKeyList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigAppKeyList createFromParcel(Parcel parcel) {
            return new ConfigAppKeyList((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigAppKeyList[] newArray(int i) {
            return new ConfigAppKeyList[i];
        }
    };
    private static final int OP_CODE = 32770;
    private static final String TAG = "ConfigAppKeyList";
    private final List<Integer> mKeyIndexes;
    private int mNetKeyIndex;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getOpCode() {
        return OP_CODE;
    }

    public ConfigAppKeyList(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mKeyIndexes = new ArrayList();
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        byte b = this.mParameters[0];
        this.mStatusCode = b;
        this.mStatusCodeName = getStatusCodeName(b);
        this.mNetKeyIndex = decode(3, 1).get(0).intValue();
        MeshLogger.debug(TAG, "NetKey Index: " + Integer.toHexString(this.mNetKeyIndex));
        this.mKeyIndexes.addAll(decode(this.mParameters.length, 3));
        Iterator<Integer> it = this.mKeyIndexes.iterator();
        while (it.hasNext()) {
            MeshLogger.debug(TAG, "AppKey Index: " + Integer.toHexString(it.next().intValue()));
        }
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }

    public int getNetKeyIndex() {
        return this.mNetKeyIndex;
    }

    public List<Integer> getKeyIndexes() {
        return this.mKeyIndexes;
    }
}

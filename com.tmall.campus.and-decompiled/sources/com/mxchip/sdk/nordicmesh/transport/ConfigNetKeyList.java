package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ConfigNetKeyList extends ConfigStatusMessage implements Parcelable {
    public static final Parcelable.Creator<ConfigNetKeyList> CREATOR = new Parcelable.Creator<ConfigNetKeyList>() { // from class: com.mxchip.sdk.nordicmesh.transport.ConfigNetKeyList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigNetKeyList createFromParcel(Parcel parcel) {
            return new ConfigNetKeyList((AccessMessage) parcel.readParcelable(AccessMessage.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ConfigNetKeyList[] newArray(int i) {
            return new ConfigNetKeyList[i];
        }
    };
    private static final int OP_CODE = 32835;
    private static final String TAG = "ConfigNetKeyList";
    private final List<Integer> mKeyIndexes;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.MeshMessage
    public final int getOpCode() {
        return OP_CODE;
    }

    public ConfigNetKeyList(@NonNull AccessMessage accessMessage) {
        super(accessMessage);
        this.mKeyIndexes = new ArrayList();
        this.mParameters = accessMessage.getParameters();
        parseStatusParameters();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ConfigStatusMessage
    public final void parseStatusParameters() {
        this.mKeyIndexes.addAll(decode(this.mParameters.length, 0));
        for (Integer num : this.mKeyIndexes) {
            MeshLogger.debug(TAG, "Key Index: " + Integer.toHexString(num.intValue()));
        }
    }

    public final boolean isSuccessful() {
        return this.mStatusCode == 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((AccessMessage) this.mMessage, i);
    }

    public List<Integer> getKeyIndexes() {
        return this.mKeyIndexes;
    }
}

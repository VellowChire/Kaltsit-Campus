package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.Features;
import com.mxchip.sdk.nordicmesh.NodeKey;
import com.mxchip.sdk.nordicmesh.utils.NetworkTransmitSettings;
import com.mxchip.sdk.nordicmesh.utils.RelaySettings;
import com.mxchip.sdk.nordicmesh.utils.SparseIntArrayParcelable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
abstract class ProvisionedBaseMeshNode implements Parcelable {
    public static final int DISABLED = 0;
    public static final int ENABLED = 1;
    public static final int HIGH = 1;
    public static final int LOW = 0;
    protected static final String TAG = "ProvisionedBaseMeshNode";
    public static final int UNSUPPORTED = 2;
    byte[] deviceKey;
    boolean isConfigured;
    byte[] mFlags;
    public long mTimeStampInMillis;
    String meshUuid;
    protected NetworkTransmitSettings networkTransmitSettings;
    int nodeIdentityState;
    protected RelaySettings relaySettings;
    protected Boolean secureNetworkBeaconSupported;
    int unicastAddress;

    @NonNull
    String uuid;
    protected String nodeName = "My Node";
    protected Integer ttl = 4;
    int security = 0;
    int sequenceNumber = 0;

    @Nullable
    Integer companyIdentifier = null;

    @Nullable
    Integer productIdentifier = null;

    @Nullable
    Integer versionIdentifier = null;

    @Nullable
    Integer crpl = null;
    Features nodeFeatures = null;
    SparseIntArrayParcelable mSeqAuth = new SparseIntArrayParcelable();
    List<NodeKey> mAddedNetKeys = new ArrayList();
    List<NodeKey> mAddedAppKeys = new ArrayList();
    Map<Integer, Element> mElements = new LinkedHashMap();
    boolean excluded = false;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisionedBaseMeshNode() {
    }

    public String getMeshUuid() {
        return this.meshUuid;
    }

    public void setMeshUuid(String str) {
        this.meshUuid = str;
    }

    @NonNull
    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(@NonNull String str) {
        this.uuid = str;
    }

    public final boolean isConfigured() {
        return this.isConfigured;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final void setConfigured(boolean z) {
        this.isConfigured = z;
    }

    public final String getNodeName() {
        return this.nodeName;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setNodeName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.nodeName = str;
    }

    public int getUnicastAddress() {
        return this.unicastAddress;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setUnicastAddress(int i) {
        this.unicastAddress = i;
    }

    public int getNumberOfElements() {
        return this.mElements.size();
    }

    public int getLastUnicastAddress() {
        int numberOfElements = getNumberOfElements();
        if (numberOfElements == 1) {
            return this.unicastAddress;
        }
        return (numberOfElements - 1) + this.unicastAddress;
    }

    public final Integer getTtl() {
        return this.ttl;
    }

    public final void setTtl(Integer num) {
        this.ttl = num;
    }

    public final byte[] getFlags() {
        return this.mFlags;
    }

    public final void setFlags(byte[] bArr) {
        this.mFlags = bArr;
    }

    public long getTimeStamp() {
        return this.mTimeStampInMillis;
    }

    public void setTimeStamp(long j) {
        this.mTimeStampInMillis = j;
    }

    public int getSecurity() {
        return this.security;
    }

    public boolean isSecurelyProvisioned() {
        return this.security == 1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setSecurity(int i) {
        this.security = i;
    }

    public Boolean isSecureNetworkBeaconSupported() {
        return this.secureNetworkBeaconSupported;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setSecureNetworkBeaconSupported(Boolean bool) {
        this.secureNetworkBeaconSupported = bool;
    }

    public NetworkTransmitSettings getNetworkTransmitSettings() {
        return this.networkTransmitSettings;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setNetworkTransmitSettings(NetworkTransmitSettings networkTransmitSettings) {
        this.networkTransmitSettings = networkTransmitSettings;
    }

    public RelaySettings getRelaySettings() {
        return this.relaySettings;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setRelaySettings(RelaySettings relaySettings) {
        this.relaySettings = relaySettings;
    }

    public boolean isExcluded() {
        return this.excluded;
    }

    public int getNodeIdentityState() {
        return this.nodeIdentityState;
    }

    public void setExcluded(boolean z) {
        this.excluded = z;
    }
}

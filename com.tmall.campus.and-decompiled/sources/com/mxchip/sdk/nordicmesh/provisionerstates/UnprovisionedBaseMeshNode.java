package com.mxchip.sdk.nordicmesh.provisionerstates;

import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
abstract class UnprovisionedBaseMeshNode implements Parcelable {
    protected static final String TAG = "UnprovisionedBaseMeshNode";
    short authActionUsed;
    byte[] authenticationValue;
    byte[] deviceKey;
    UUID deviceUuid;
    byte[] identityKey;
    byte[] inputAuthentication;
    boolean isConfigured;
    boolean isProvisioned;
    protected byte[] ivIndex;
    protected int keyIndex;
    byte[] mFlags;
    long mTimeStampInMillis;
    protected byte[] networkKey;
    int numberOfElements;
    byte[] provisioneeConfirmation;
    byte[] provisioneePublicKeyXY;
    byte[] provisioneeRandom;
    byte[] provisionerPublicKeyXY;
    byte[] provisionerRandom;
    ProvisioningCapabilities provisioningCapabilities;
    byte[] provisioningCapabilitiesPdu;
    byte[] provisioningInvitePdu;
    byte[] provisioningStartPdu;
    byte[] sharedECDHSecret;
    protected int unicastAddress;
    protected String nodeName = "My Node";
    protected int ttl = 4;
    AuthenticationOOBMethods authMethodUsed = AuthenticationOOBMethods.NO_OOB_AUTHENTICATION;
    boolean secure = false;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UnprovisionedBaseMeshNode(UUID uuid) {
        this.deviceUuid = uuid;
    }

    public boolean isProvisioned() {
        return this.isProvisioned;
    }

    public final boolean isConfigured() {
        return this.isConfigured;
    }

    public final void setConfigured(boolean z) {
        this.isConfigured = z;
    }

    public String getNodeName() {
        return this.nodeName;
    }

    public final void setNodeName(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.nodeName = str;
    }

    public int getUnicastAddress() {
        return this.unicastAddress;
    }

    public void setUnicastAddress(int i) {
        this.unicastAddress = i;
    }

    public byte[] getDeviceKey() {
        return this.deviceKey;
    }

    public int getTtl() {
        return this.ttl;
    }

    public final byte[] getIdentityKey() {
        return this.identityKey;
    }

    public int getKeyIndex() {
        return this.keyIndex;
    }

    public void setKeyIndex(int i) {
        this.keyIndex = i;
    }

    public byte[] getFlags() {
        return this.mFlags;
    }

    public void setFlags(byte[] bArr) {
        this.mFlags = bArr;
    }

    public final byte[] getIvIndex() {
        return this.ivIndex;
    }

    public void setIvIndex(byte[] bArr) {
        this.ivIndex = bArr;
    }

    public void setTtl(int i) {
        this.ttl = i;
    }

    public long getTimeStamp() {
        return this.mTimeStampInMillis;
    }

    public ProvisioningCapabilities getProvisioningCapabilities() {
        return this.provisioningCapabilities;
    }

    public int getNumberOfElements() {
        return this.numberOfElements;
    }

    public UUID getDeviceUuid() {
        return this.deviceUuid;
    }

    public byte[] getProvisioningInvitePdu() {
        return this.provisioningInvitePdu;
    }

    public void setProvisioningInvitePdu(byte[] bArr) {
        this.provisioningInvitePdu = bArr;
    }

    public byte[] getProvisioningStartPdu() {
        return this.provisioningStartPdu;
    }

    public void setProvisioningStartPdu(byte[] bArr) {
        this.provisioningStartPdu = bArr;
    }

    public byte[] getProvisioningCapabilitiesPdu() {
        return this.provisioningCapabilitiesPdu;
    }

    public void setProvisioningCapabilitiesPdu(byte[] bArr) {
        this.provisioningCapabilitiesPdu = bArr;
    }

    public AuthenticationOOBMethods getAuthMethodUsed() {
        return this.authMethodUsed;
    }

    public void setAuthMethodUsed(AuthenticationOOBMethods authenticationOOBMethods) {
        this.authMethodUsed = authenticationOOBMethods;
    }

    public short getAuthActionUsed() {
        return this.authActionUsed;
    }

    public void setAuthActionUsed(short s) {
        this.authActionUsed = s;
    }

    @Nullable
    public byte[] getInputAuthentication() {
        return this.inputAuthentication;
    }

    public void setInputAuthentication(byte[] bArr) {
        this.inputAuthentication = bArr;
    }

    public void markAsSecure() {
        this.secure = true;
    }

    public boolean isSecure() {
        return this.secure;
    }
}

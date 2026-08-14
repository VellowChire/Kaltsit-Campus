package com.mxchip.sdk.nordicmesh.transport;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshNetwork;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.utils.ExtendedInvalidCipherTextException;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseMeshMessageHandler implements InternalMeshMsgHandlerCallbacks {
    public final Context mContext;
    public final InternalTransportCallbacks mInternalTransportCallbacks;
    public MeshStatusCallbacks mStatusCallbacks;
    public final NetworkLayerCallbacks networkLayerCallbacks;
    public final UpperTransportLayerCallbacks upperTransportLayerCallbacks;
    public final SparseArray<MeshTransport> transportSparseArray = new SparseArray<>();
    public final SparseArray<MeshMessageState> stateSparseArray = new SparseArray<>();

    public BaseMeshMessageHandler(@NonNull Context context, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull NetworkLayerCallbacks networkLayerCallbacks, @NonNull UpperTransportLayerCallbacks upperTransportLayerCallbacks) {
        this.mContext = context;
        this.mInternalTransportCallbacks = internalTransportCallbacks;
        this.networkLayerCallbacks = networkLayerCallbacks;
        this.upperTransportLayerCallbacks = upperTransportLayerCallbacks;
    }

    public void parseMeshPduNotifications(@NonNull byte[] bArr, @NonNull MeshNetwork meshNetwork) throws ExtendedInvalidCipherTextException {
        List<NetworkKey> list;
        int i;
        int i2;
        int i3;
        MeshMessageState state;
        byte[] bArrDecryptCCM;
        List<NetworkKey> netKeys = meshNetwork.getNetKeys();
        int i4 = bArr[1] & ByteCompanionObject.MAX_VALUE;
        int ivIndex = meshNetwork.getIvIndex().getIvIndex();
        int i5 = 0;
        int i6 = ivIndex == 0 ? 0 : ivIndex - 1;
        SecureUtils.K2Output matchingK2Output = null;
        int i7 = i6;
        int iUnsignedBytesToInt = 0;
        byte b = 0;
        int i8 = 0;
        byte[] bArr2 = null;
        ProvisionedMeshNode provisionedMeshNode = null;
        NetworkKey networkKey = null;
        while (i7 <= i6 + 1) {
            int i9 = i5;
            while (true) {
                if (i9 >= netKeys.size()) {
                    break;
                }
                networkKey = netKeys.get(i9);
                matchingK2Output = getMatchingK2Output(networkKey, i4);
                if (matchingK2Output != null) {
                    byte[] bArrDeObfuscateNetworkHeader = NetworkLayer.deObfuscateNetworkHeader(bArr, MeshParserUtils.intToBytes(i7), matchingK2Output.getPrivacyKey());
                    byte b2 = bArrDeObfuscateNetworkHeader[i5];
                    iUnsignedBytesToInt = MeshParserUtils.unsignedBytesToInt(bArrDeObfuscateNetworkHeader[5], bArrDeObfuscateNetworkHeader[4]);
                    ProvisionedMeshNode node = meshNetwork.getNode(Integer.valueOf(iUnsignedBytesToInt));
                    i8 = (b2 >> 7) & 1;
                    provisionedMeshNode = node;
                    if (node != null) {
                        b = b2;
                        bArr2 = bArrDeObfuscateNetworkHeader;
                        break;
                    } else {
                        b = b2;
                        bArr2 = bArrDeObfuscateNetworkHeader;
                    }
                }
                i9++;
            }
            if (provisionedMeshNode == null || matchingK2Output == null) {
                list = netKeys;
                i = i4;
                i2 = i6;
                i3 = i5;
            } else {
                byte[] bArrArray = ByteBuffer.allocate(3).order(ByteOrder.BIG_ENDIAN).put(bArr2, 1, 3).array();
                MeshLogger.debug("BaseMeshMessageHandler", "Sequence number of received Network PDU: " + MeshParserUtils.convert24BitsToInt(bArrArray));
                try {
                    list = netKeys;
                    int length = bArr.length - (bArr2.length + 2);
                    byte[] bArr3 = new byte[length];
                    i = i4;
                    i2 = i6;
                    System.arraycopy(bArr, 8, bArr3, 0, length);
                    if (bArr[0] == 0) {
                        bArrDecryptCCM = SecureUtils.decryptCCM(bArr3, matchingK2Output.getEncryptionKey(), NetworkLayer.createNetworkNonce(b, bArrArray, iUnsignedBytesToInt, MeshParserUtils.intToBytes(i7)), SecureUtils.getNetMicLength(i8));
                        state = getState(iUnsignedBytesToInt);
                        i3 = 0;
                    } else {
                        byte[] bArrDecryptCCM2 = SecureUtils.decryptCCM(bArr3, matchingK2Output.getEncryptionKey(), NetworkLayer.createProxyNonce(bArrArray, iUnsignedBytesToInt, MeshParserUtils.intToBytes(i7)), SecureUtils.getNetMicLength(i8));
                        i3 = 0;
                        state = getState(0);
                        bArrDecryptCCM = bArrDecryptCCM2;
                    }
                    if (state != null) {
                        ((DefaultNoOperationMessageState) state).parseMeshPdu(networkKey, provisionedMeshNode, bArr, bArr2, bArrDecryptCCM, i7, bArrArray);
                        return;
                    }
                } catch (Exception e) {
                    throw new ExtendedInvalidCipherTextException(e.getMessage(), e.getCause(), "BaseMeshMessageHandler");
                }
            }
            i7++;
            i5 = i3;
            netKeys = list;
            i4 = i;
            i6 = i2;
        }
    }

    public final SecureUtils.K2Output getMatchingK2Output(@NonNull NetworkKey networkKey, int i) {
        if (i == networkKey.getDerivatives().getNid()) {
            return networkKey.getDerivatives();
        }
        if (networkKey.getOldDerivatives() == null || i != networkKey.getOldDerivatives().getNid()) {
            return null;
        }
        return networkKey.getOldDerivatives();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.InternalMeshMsgHandlerCallbacks
    public final void onIncompleteTimerExpired(int i) {
        this.stateSparseArray.put(i, toggleState(getTransport(i), getState(i).getMeshMessage()));
    }

    public final DefaultNoOperationMessageState toggleState(@NonNull MeshTransport meshTransport, @Nullable MeshMessage meshMessage) {
        return new DefaultNoOperationMessageState(meshMessage, meshTransport, this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
    }

    public MeshMessageState getState(int i) {
        MeshMessageState meshMessageState = this.stateSparseArray.get(i);
        if (meshMessageState != null) {
            return meshMessageState;
        }
        DefaultNoOperationMessageState defaultNoOperationMessageState = new DefaultNoOperationMessageState(null, getTransport(i), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        this.stateSparseArray.put(i, defaultNoOperationMessageState);
        return defaultNoOperationMessageState;
    }

    public final MeshTransport getTransport(int i) {
        MeshTransport meshTransport = this.transportSparseArray.get(i);
        if (meshTransport != null) {
            return meshTransport;
        }
        MeshTransport meshTransport2 = new MeshTransport(this.mContext);
        meshTransport2.setNetworkLayerCallbacks(this.networkLayerCallbacks);
        meshTransport2.setUpperTransportLayerCallbacks(this.upperTransportLayerCallbacks);
        this.transportSparseArray.put(i, meshTransport2);
        return meshTransport2;
    }

    public void resetState(int i) {
        this.stateSparseArray.remove(i);
        this.transportSparseArray.remove(i);
    }

    public void createMeshMessage(int i, int i2, @Nullable UUID uuid, @NonNull MeshMessage meshMessage) {
        if (meshMessage instanceof ProxyConfigMessage) {
            createProxyConfigMeshMessage(i, i2, (ProxyConfigMessage) meshMessage);
            return;
        }
        if (meshMessage instanceof ConfigMessage) {
            createConfigMeshMessage(i, i2, (ConfigMessage) meshMessage);
        } else if (meshMessage instanceof ApplicationMessage) {
            if (uuid == null) {
                createAppMeshMessage(i, i2, (ApplicationMessage) meshMessage);
            } else {
                createAppMeshMessage(i, i2, uuid, (ApplicationMessage) meshMessage);
            }
        }
    }

    public final void createProxyConfigMeshMessage(int i, int i2, @NonNull ProxyConfigMessage proxyConfigMessage) {
        ProxyConfigMessageState proxyConfigMessageState = new ProxyConfigMessageState(i, i2, proxyConfigMessage, getTransport(i2), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        this.stateSparseArray.put(i2, toggleState(proxyConfigMessageState.getMeshTransport(), proxyConfigMessage));
        proxyConfigMessageState.executeSend();
    }

    public final void createConfigMeshMessage(int i, int i2, @NonNull ConfigMessage configMessage) {
        ProvisionedMeshNode node = this.mInternalTransportCallbacks.getNode(i2);
        if (node == null) {
            return;
        }
        ConfigMessageState configMessageState = new ConfigMessageState(i, i2, node.getDeviceKey(), configMessage, getTransport(i2), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        if (MeshAddress.isValidUnicastAddress(i2)) {
            this.stateSparseArray.put(i2, toggleState(getTransport(i2), configMessage));
        }
        configMessageState.executeSend();
    }

    public final void createAppMeshMessage(int i, int i2, @NonNull ApplicationMessage applicationMessage) {
        MeshMessageState applicationMessageState;
        if (applicationMessage instanceof VendorModelMessageAcked) {
            applicationMessageState = new VendorModelMessageAckedState(i, i2, (VendorModelMessageAcked) applicationMessage, getTransport(i2), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        } else if (applicationMessage instanceof VendorModelMessageUnacked) {
            applicationMessageState = new VendorModelMessageUnackedState(i, i2, (VendorModelMessageUnacked) applicationMessage, getTransport(i2), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        } else {
            applicationMessageState = new ApplicationMessageState(i, i2, applicationMessage, getTransport(i2), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        }
        if (MeshAddress.isValidUnicastAddress(i2)) {
            this.stateSparseArray.put(i2, toggleState(getTransport(i2), applicationMessage));
        }
        applicationMessageState.executeSend();
    }

    public final void createAppMeshMessage(int i, int i2, @NonNull UUID uuid, @NonNull ApplicationMessage applicationMessage) {
        MeshMessageState applicationMessageState;
        if (applicationMessage instanceof VendorModelMessageAcked) {
            applicationMessageState = new VendorModelMessageAckedState(i, i2, uuid, (VendorModelMessageAcked) applicationMessage, getTransport(i2), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        } else if (applicationMessage instanceof VendorModelMessageUnacked) {
            applicationMessageState = new VendorModelMessageUnackedState(i, i2, uuid, (VendorModelMessageUnacked) applicationMessage, getTransport(i2), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        } else {
            applicationMessageState = new ApplicationMessageState(i, i2, uuid, applicationMessage, getTransport(i2), this, this.mInternalTransportCallbacks, this.mStatusCallbacks);
        }
        if (MeshAddress.isValidUnicastAddress(i2)) {
            this.stateSparseArray.put(i2, toggleState(getTransport(i2), applicationMessage));
        }
        applicationMessageState.executeSend();
    }
}

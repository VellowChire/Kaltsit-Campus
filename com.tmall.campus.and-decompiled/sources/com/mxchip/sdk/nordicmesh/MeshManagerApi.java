package com.mxchip.sdk.nordicmesh;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.ArrayMap;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.provisionerstates.ProvisioningState;
import com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedMeshNode;
import com.mxchip.sdk.nordicmesh.transport.MeshMessage;
import com.mxchip.sdk.nordicmesh.transport.NetworkLayerCallbacks;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.transport.UpperTransportLayerCallbacks;
import com.mxchip.sdk.nordicmesh.utils.AuthenticationOOBMethods;
import com.mxchip.sdk.nordicmesh.utils.ExtendedInvalidCipherTextException;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.ProxyFilter;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.nio.ByteBuffer;
import java.security.Security;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.spongy.jce.provider.BouncyCastleProvider;

/* JADX INFO: loaded from: classes6.dex */
public class MeshManagerApi {
    public final MeshNetworkCallbacks callbacks;
    public final InternalTransportCallbacks internalTransportCallbacks;
    public final Handler mHandler;
    public byte[] mIncomingBuffer;
    public int mIncomingBufferOffset;
    public MeshManagerCallbacks mMeshManagerCallbacks;
    public final MeshMessageHandler mMeshMessageHandler;
    public MeshNetwork mMeshNetwork;
    public final Map<String, MeshProvisioningHandler> mMeshProvisioningHandlerMap;
    public MeshProvisioningStatusCallbacks mMeshProvisioningStatusCallbacks;
    public byte[] mOutgoingBuffer;
    public int mOutgoingBufferOffset;
    public final Runnable mProxyProtocolTimeoutRunnable = new Runnable() { // from class: com.mxchip.sdk.nordicmesh.MeshManagerApi.1
        @Override // java.lang.Runnable
        public void run() {
            MeshManagerApi.this.mMeshMessageHandler.onIncompleteTimerExpired(0);
        }
    };
    public final NetworkLayerCallbacks networkLayerCallbacks;
    public final UpperTransportLayerCallbacks upperTransportLayerCallbacks;

    public MeshManagerApi(Context context) {
        InternalTransportCallbacks internalTransportCallbacks = new InternalTransportCallbacks() { // from class: com.mxchip.sdk.nordicmesh.MeshManagerApi.2
            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public List<ApplicationKey> getApplicationKeys(int i) {
                return MeshManagerApi.this.mMeshNetwork.getAppKeys(i);
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public ProvisionedMeshNode getNode(int i) {
                return MeshManagerApi.this.mMeshNetwork.getNode(Integer.valueOf(i));
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public void sendProvisioningPdu(UnprovisionedMeshNode unprovisionedMeshNode, byte[] bArr) {
                MeshManagerApi.this.mMeshManagerCallbacks.sendProvisioningPdu(unprovisionedMeshNode, MeshManagerApi.this.applySegmentation(MeshManagerApi.this.mMeshManagerCallbacks.getMtu(unprovisionedMeshNode.getDeviceUuid().toString()), bArr));
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public void onMeshPduCreated(int i, byte[] bArr) {
                String uuid;
                ProvisionedMeshNode node = MeshManagerApi.this.mMeshNetwork.getNode(Integer.valueOf(i));
                updateNetwork(node);
                if (node != null) {
                    uuid = node.getUuid();
                } else {
                    uuid = "";
                }
                MeshManagerApi.this.mMeshManagerCallbacks.onMeshPduCreated(uuid, MeshManagerApi.this.applySegmentation(MeshManagerApi.this.mMeshManagerCallbacks.getMtu(uuid), bArr));
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public ProxyFilter getProxyFilter() {
                return MeshManagerApi.this.mMeshNetwork.getProxyFilter();
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public void setProxyFilter(ProxyFilter proxyFilter) {
                MeshManagerApi.this.mMeshNetwork.setProxyFilter(proxyFilter);
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public void updateMeshNetwork(MeshMessage meshMessage) {
                updateNetwork(MeshManagerApi.this.mMeshNetwork.getNode(Integer.valueOf(meshMessage.getSrc())));
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public void onMeshNodeReset(ProvisionedMeshNode provisionedMeshNode) {
                if (provisionedMeshNode != null) {
                    MeshLogger.info("MeshManagerApi", "Node reset: " + provisionedMeshNode.getMeshUuid());
                    MeshManagerApi.this.mMeshNetwork.deleteNode(provisionedMeshNode);
                }
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public MeshNetwork getMeshNetwork() {
                return MeshManagerApi.this.mMeshNetwork;
            }

            @Override // com.mxchip.sdk.nordicmesh.InternalTransportCallbacks
            public void addGroup(Group group) {
                MeshManagerApi.this.mMeshNetwork.addGroup(group);
            }

            public final void updateNetwork(ProvisionedMeshNode provisionedMeshNode) {
                if (provisionedMeshNode != null) {
                    for (int i = 0; i < MeshManagerApi.this.mMeshNetwork.nodes.size(); i++) {
                        if (provisionedMeshNode.getUnicastAddress() == MeshManagerApi.this.mMeshNetwork.nodes.get(i).getUnicastAddress()) {
                            MeshManagerApi.this.mMeshNetwork.nodes.set(i, provisionedMeshNode);
                            return;
                        }
                    }
                }
            }
        };
        this.internalTransportCallbacks = internalTransportCallbacks;
        NetworkLayerCallbacks networkLayerCallbacks = new NetworkLayerCallbacks() { // from class: com.mxchip.sdk.nordicmesh.MeshManagerApi.3
            @Override // com.mxchip.sdk.nordicmesh.transport.NetworkLayerCallbacks
            public Provisioner getProvisioner() {
                return MeshManagerApi.this.mMeshNetwork.getSelectedProvisioner();
            }

            @Override // com.mxchip.sdk.nordicmesh.transport.NetworkLayerCallbacks
            public NetworkKey getPrimaryNetworkKey() {
                return MeshManagerApi.this.mMeshNetwork.getPrimaryNetworkKey();
            }

            @Override // com.mxchip.sdk.nordicmesh.transport.NetworkLayerCallbacks
            public NetworkKey getNetworkKey(int i) {
                return MeshManagerApi.this.mMeshNetwork.getNetKey(i);
            }
        };
        this.networkLayerCallbacks = networkLayerCallbacks;
        UpperTransportLayerCallbacks upperTransportLayerCallbacks = new UpperTransportLayerCallbacks() { // from class: com.mxchip.sdk.nordicmesh.MeshManagerApi.4
            @Override // com.mxchip.sdk.nordicmesh.transport.UpperTransportLayerCallbacks
            public ProvisionedMeshNode getNode(int i) {
                return MeshManagerApi.this.mMeshNetwork.getNode(Integer.valueOf(i));
            }

            @Override // com.mxchip.sdk.nordicmesh.transport.UpperTransportLayerCallbacks
            public byte[] getIvIndex() {
                int transmitIvIndex = MeshManagerApi.this.mMeshNetwork.getIvIndex().getTransmitIvIndex();
                MeshLogger.info("MeshManagerApi", "IV Index of Mesh Network: " + transmitIvIndex);
                return ByteBuffer.allocate(4).putInt(transmitIvIndex).array();
            }

            @Override // com.mxchip.sdk.nordicmesh.transport.UpperTransportLayerCallbacks
            public List<ApplicationKey> getApplicationKeys(int i) {
                ArrayList arrayList = new ArrayList();
                for (ApplicationKey applicationKey : MeshManagerApi.this.mMeshNetwork.getAppKeys()) {
                    if (applicationKey.getBoundNetKeyIndex() == i) {
                        arrayList.add(applicationKey);
                    }
                }
                return arrayList;
            }

            @Override // com.mxchip.sdk.nordicmesh.transport.UpperTransportLayerCallbacks
            public List<Group> gerVirtualGroups() {
                return MeshManagerApi.this.mMeshNetwork.getGroups();
            }
        };
        this.upperTransportLayerCallbacks = upperTransportLayerCallbacks;
        this.callbacks = new MeshNetworkCallbacks() { // from class: com.mxchip.sdk.nordicmesh.MeshManagerApi.5
            @Override // com.mxchip.sdk.nordicmesh.MeshNetworkCallbacks
            public void onMeshNetworkUpdated() {
                MeshManagerApi.this.mMeshNetwork.setTimestamp(System.currentTimeMillis());
            }

            @Override // com.mxchip.sdk.nordicmesh.MeshNetworkCallbacks
            public void onNodeDeleted(ProvisionedMeshNode provisionedMeshNode) {
                MeshManagerApi.this.mMeshMessageHandler.resetState(provisionedMeshNode.getUnicastAddress());
            }
        };
        this.mHandler = new Handler(Looper.getMainLooper());
        this.mMeshProvisioningHandlerMap = new ArrayMap();
        this.mMeshMessageHandler = new MeshMessageHandler(context, internalTransportCallbacks, networkLayerCallbacks, upperTransportLayerCallbacks);
        initBouncyCastle();
    }

    public void clearMeshProvisioningHandler() {
        this.mMeshProvisioningHandlerMap.clear();
    }

    public void removeMeshProvisioningHandler(String str) {
        this.mMeshProvisioningHandlerMap.remove(str.toUpperCase());
    }

    public void setMeshManagerCallbacks(MeshManagerCallbacks meshManagerCallbacks) {
        this.mMeshManagerCallbacks = meshManagerCallbacks;
    }

    public void setProvisioningStatusCallbacks(MeshProvisioningStatusCallbacks meshProvisioningStatusCallbacks) {
        this.mMeshProvisioningStatusCallbacks = meshProvisioningStatusCallbacks;
    }

    public void setMeshStatusCallbacks(MeshStatusCallbacks meshStatusCallbacks) {
        this.mMeshMessageHandler.setMeshStatusCallbacks(meshStatusCallbacks);
    }

    public void loadMeshNetwork() {
        MeshNetwork meshNetwork = this.mMeshNetwork;
        if (meshNetwork == null) {
            MeshNetwork meshNetworkGenerateMeshNetwork = generateMeshNetwork();
            this.mMeshNetwork = meshNetworkGenerateMeshNetwork;
            insertNetwork(meshNetworkGenerateMeshNetwork);
        } else {
            meshNetwork.loadSequenceNumbers();
        }
        this.mMeshManagerCallbacks.onNetworkLoaded(this.mMeshNetwork);
    }

    public final void initBouncyCastle() {
        Security.insertProviderAt(new BouncyCastleProvider(), 1);
    }

    public final void insertNetwork(MeshNetwork meshNetwork) {
        meshNetwork.setLastSelected(true);
        if (meshNetwork.getProvisioners().size() == 1) {
            ((Provisioner) meshNetwork.getProvisioners().get(0)).setLastSelected(true);
        }
    }

    public final void handleNotifications(String str, int i, byte[] bArr) {
        if (isGattSegmented(bArr)) {
            byte[] bArrAppendPdu = appendPdu(i, bArr);
            toggleProxyProtocolSarTimeOut(bArr);
            if (bArrAppendPdu == null) {
                return;
            } else {
                bArr = removeSegmentation(i, bArrAppendPdu);
            }
        }
        parseNotifications(str, bArr);
    }

    public final void toggleProxyProtocolSarTimeOut(byte[] bArr) {
        int iUnsignedByteToInt = MeshParserUtils.unsignedByteToInt(bArr[0]);
        if (iUnsignedByteToInt == 66) {
            this.mHandler.postDelayed(this.mProxyProtocolTimeoutRunnable, 20000L);
        } else if (iUnsignedByteToInt == 194) {
            this.mHandler.removeCallbacks(this.mProxyProtocolTimeoutRunnable);
        }
    }

    public final void parseNotifications(String str, byte[] bArr) {
        try {
            byte b = bArr[0];
            if (b == 0) {
                MeshLogger.debug("MeshManagerApi", "Received network pdu: " + MeshParserUtils.bytesToHex(bArr, true));
                this.mMeshMessageHandler.parseMeshPduNotifications(bArr, this.mMeshNetwork);
                return;
            }
            if (b != 1) {
                if (b == 2) {
                    MeshLogger.info("MeshManagerApi", "Received proxy configuration message: " + MeshParserUtils.bytesToHex(bArr, true));
                    this.mMeshMessageHandler.parseMeshPduNotifications(bArr, this.mMeshNetwork);
                    return;
                }
                if (b != 3) {
                    return;
                }
                MeshLogger.info("MeshManagerApi", "Received provisioning message: " + MeshParserUtils.bytesToHex(bArr, true));
                MeshProvisioningHandler meshProvisioningHandler = this.mMeshProvisioningHandlerMap.get(str.toUpperCase());
                if (meshProvisioningHandler == null) {
                    MeshLogger.error("MeshManagerApi", "meshProvisioningHandler is null,uuid-> " + str);
                    this.mMeshProvisioningStatusCallbacks.onProvisioningFailed(str, ProvisioningState.States.PROVISIONING_FAILED, null);
                    return;
                }
                meshProvisioningHandler.parseProvisioningNotifications(bArr);
                return;
            }
            for (int i = 0; i < this.mMeshNetwork.getNetKeys().size(); i++) {
                NetworkKey networkKey = this.mMeshNetwork.getNetKeys().get(i);
                int length = bArr.length - 1;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 1, bArr2, 0, length);
                SecureNetworkBeacon secureNetworkBeacon = new SecureNetworkBeacon(bArr2);
                byte[] txNetworkKey = networkKey.getTxNetworkKey();
                int flags = secureNetworkBeacon.getFlags();
                byte[] bArrCalculateK3 = SecureUtils.calculateK3(txNetworkKey);
                int ivIndex = secureNetworkBeacon.getIvIndex().getIvIndex();
                MeshLogger.info("MeshManagerApi", "Received mesh beacon: " + secureNetworkBeacon);
                if (Arrays.equals(secureNetworkBeacon.getAuthenticationValue(), SecureUtils.createSecureNetworkBeacon(txNetworkKey, flags, bArrCalculateK3, ivIndex).getAuthenticationValue())) {
                    MeshLogger.info("MeshManagerApi", "Secure Network Beacon authenticated.");
                    IvIndex ivIndex2 = this.mMeshNetwork.getIvIndex();
                    MeshLogger.debug("MeshManagerApi", "Last IV Index: " + ivIndex2.getIvIndex());
                    Calendar transitionDate = ivIndex2.getTransitionDate();
                    if (!secureNetworkBeacon.canOverwrite(ivIndex2, transitionDate, ivIndex2.getIvRecoveryFlag(), false, false)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append((Calendar.getInstance().getTimeInMillis() - (transitionDate != null ? transitionDate.getTimeInMillis() : 0L)) / C12930bg.f54279s);
                        sb.append(IAdInterListener.AdReqParam.HEIGHT);
                        MeshLogger.warn("MeshManagerApi", "Discarding beacon " + secureNetworkBeacon.getIvIndex() + ", last " + ivIndex2.getIvIndex() + ", changed: " + sb.toString() + " ago, test mode");
                        return;
                    }
                    IvIndex ivIndex3 = secureNetworkBeacon.getIvIndex();
                    if (ivIndex3.getIvIndex() > ivIndex2.getIvIndex()) {
                        this.mMeshNetwork.ivIndex = ivIndex3;
                        int ivIndex4 = ivIndex3.getIvIndex();
                        MeshLogger.info("MeshManagerApi", "Applying: " + ivIndex4);
                        this.mMeshManagerCallbacks.ivIndexChanged(ivIndex4);
                    } else {
                        this.mMeshNetwork.ivIndex.setIvUpdateActive(ivIndex3.isIvUpdateActive());
                        MeshLogger.debug("MeshManagerApi", "Setting IV Update Active to: " + ivIndex3.isIvUpdateActive());
                    }
                    if (this.mMeshNetwork.ivIndex.getTransmitIvIndex() > ivIndex2.getTransmitIvIndex()) {
                        MeshLogger.info("MeshManagerApi", "Resetting local sequence numbers to 0");
                        this.mMeshNetwork.getNode(this.mMeshNetwork.getSelectedProvisioner().getProvisionerUuid()).setSequenceNumber(0);
                    }
                    MeshNetwork meshNetwork = this.mMeshNetwork;
                    if (ivIndex2 != meshNetwork.ivIndex) {
                        this.mMeshNetwork.getIvIndex().setIvRecoveryFlag(meshNetwork.getIvIndex().getIvIndex() > ivIndex2.getIvIndex() + 1 && !secureNetworkBeacon.getIvIndex().isIvUpdateActive());
                    }
                    if (!this.mMeshNetwork.ivIndex.getIvRecoveryFlag()) {
                        Iterator<Map.Entry<Integer, List<Integer>>> it = this.mMeshNetwork.networkExclusions.entrySet().iterator();
                        while (it.hasNext()) {
                            if (this.mMeshNetwork.ivIndex.getIvIndex() >= it.next().getKey().intValue() + 2) {
                                it.remove();
                            }
                        }
                    }
                }
            }
        } catch (ExtendedInvalidCipherTextException unused) {
        } catch (IllegalArgumentException e) {
            MeshLogger.error("MeshManagerApi", "Parsing notification failed: " + MeshParserUtils.bytesToHex(bArr, true) + " - " + e.getMessage());
        }
    }

    public final void handleWriteCallbacks(String str, int i, byte[] bArr) {
        if (isGattSegmented(bArr)) {
            byte[] bArrAppendWritePdu = appendWritePdu(i, bArr);
            if (bArrAppendWritePdu == null) {
                return;
            } else {
                bArr = removeSegmentation(i, bArrAppendWritePdu);
            }
        }
        handleWriteCallbacks(str, bArr);
    }

    public final void handleWriteCallbacks(String str, byte[] bArr) {
        byte b = bArr[0];
        if (b == 0) {
            MeshLogger.debug("MeshManagerApi", "MeshNetwork pdu sent: " + MeshParserUtils.bytesToHex(bArr, true));
            return;
        }
        if (b == 1) {
            MeshLogger.debug("MeshManagerApi", "Mesh beacon pdu sent: " + MeshParserUtils.bytesToHex(bArr, true));
            return;
        }
        if (b == 2) {
            MeshLogger.debug("MeshManagerApi", "Proxy configuration pdu sent: " + MeshParserUtils.bytesToHex(bArr, true));
            return;
        }
        if (b != 3) {
            return;
        }
        MeshLogger.debug("MeshManagerApi", "Provisioning pdu sent: " + MeshParserUtils.bytesToHex(bArr, true));
        MeshProvisioningHandler meshProvisioningHandler = this.mMeshProvisioningHandlerMap.get(str.toUpperCase());
        if (meshProvisioningHandler == null) {
            MeshLogger.error("MeshManagerApi", "meshProvisioningHandler is null,uuid-> " + str);
            return;
        }
        meshProvisioningHandler.handleProvisioningWriteCallbacks();
    }

    public final boolean isGattSegmented(byte[] bArr) {
        int i = (bArr[0] & 192) >> 6;
        return i == 1 || i == 2 || i == 3;
    }

    public final byte[] appendPdu(int i, byte[] bArr) {
        int iMin = Math.min(bArr.length, i);
        byte[] bArr2 = this.mIncomingBuffer;
        if (bArr2 == null) {
            this.mIncomingBufferOffset = iMin;
            this.mIncomingBuffer = bArr;
        } else {
            byte[] bArr3 = new byte[bArr2.length + iMin];
            System.arraycopy(bArr2, 0, bArr3, 0, this.mIncomingBufferOffset);
            System.arraycopy(bArr, 0, bArr3, this.mIncomingBufferOffset, iMin);
            this.mIncomingBufferOffset += iMin;
            this.mIncomingBuffer = bArr3;
            if ((MeshParserUtils.unsignedByteToInt(bArr[0]) >> 6) == 3) {
                byte[] bArr4 = this.mIncomingBuffer;
                this.mIncomingBuffer = null;
                return bArr4;
            }
        }
        return null;
    }

    public final byte[] appendWritePdu(int i, byte[] bArr) {
        if (this.mOutgoingBuffer == null) {
            this.mOutgoingBufferOffset = Math.min(bArr.length, i);
            this.mOutgoingBuffer = bArr;
        } else {
            int iMin = Math.min(bArr.length, i);
            byte[] bArr2 = this.mOutgoingBuffer;
            byte[] bArr3 = new byte[bArr2.length + iMin];
            System.arraycopy(bArr2, 0, bArr3, 0, this.mOutgoingBufferOffset);
            System.arraycopy(bArr, 0, bArr3, this.mOutgoingBufferOffset, iMin);
            this.mOutgoingBufferOffset += iMin;
            this.mOutgoingBuffer = bArr3;
            if (iMin < i) {
                this.mOutgoingBuffer = null;
                return bArr3;
            }
        }
        return null;
    }

    public final byte[] applySegmentation(int i, byte[] bArr) {
        int iMin;
        int i2 = i - 1;
        int length = (bArr.length + i2) / i;
        byte b = bArr[0];
        if (length <= 1) {
            return bArr;
        }
        byte[] bArr2 = new byte[(bArr.length + length) - 1];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            if (i5 == 0) {
                iMin = Math.min(bArr.length - i3, i);
                System.arraycopy(bArr, i3, bArr2, i4, iMin);
                bArr2[0] = (byte) (b | InterfaceC5106c.f17081b);
            } else if (i5 == length - 1) {
                iMin = Math.min(bArr.length - i3, i);
                bArr2[i4] = (byte) (b | 192);
                System.arraycopy(bArr, i3, bArr2, i4 + 1, iMin);
            } else {
                iMin = Math.min(bArr.length - i3, i2);
                bArr2[i4] = (byte) (b | 128);
                System.arraycopy(bArr, i3, bArr2, i4 + 1, iMin);
            }
            i3 += iMin;
            i4 += i;
        }
        return bArr2;
    }

    public final byte[] removeSegmentation(int i, byte[] bArr) {
        int length = (bArr.length + (i - 1)) / i;
        if (length <= 1) {
            return bArr;
        }
        int i2 = length - 1;
        int length2 = bArr.length - i2;
        byte[] bArr2 = new byte[length2];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < length; i5++) {
            int iMin = Math.min(length2 - i3, i);
            if (i5 == 0) {
                System.arraycopy(bArr, i4, bArr2, i3, iMin);
                bArr2[0] = (byte) (bArr2[0] & InterfaceC5106c.f17082c);
            } else if (i5 == i2) {
                System.arraycopy(bArr, i4 + 1, bArr2, i3, iMin);
            } else {
                iMin--;
                System.arraycopy(bArr, i4 + 1, bArr2, i3, iMin);
            }
            i4 += i;
            i3 += iMin;
        }
        return bArr2;
    }

    public void identifyNode(UUID uuid) throws IllegalArgumentException {
        identifyNode(uuid, 5);
    }

    public void identifyNode(UUID uuid, int i) throws IllegalArgumentException {
        NetworkKey primaryNetworkKey = this.mMeshNetwork.getPrimaryNetworkKey();
        if (primaryNetworkKey == null) {
            MeshLogger.error("MeshManagerApi", "identifyNode() getPrimaryNetworkKey is null");
            this.mMeshProvisioningStatusCallbacks.onProvisioningFailed(uuid.toString(), ProvisioningState.States.PROVISIONING_FAILED, null);
        } else {
            MeshProvisioningHandler meshProvisioningHandler = new MeshProvisioningHandler(this.internalTransportCallbacks);
            meshProvisioningHandler.setProvisioningCallbacks(this.mMeshProvisioningStatusCallbacks);
            meshProvisioningHandler.identify(uuid, primaryNetworkKey, this.mMeshNetwork.getProvisioningFlags(), this.mMeshNetwork.getIvIndex().getIvIndex(), this.mMeshNetwork.getGlobalTtl(), i);
            this.mMeshProvisioningHandlerMap.put(uuid.toString().toUpperCase(), meshProvisioningHandler);
        }
    }

    public void startProvisioning(String str, int i, AuthenticationOOBMethods authenticationOOBMethods) throws IllegalArgumentException {
        MeshProvisioningHandler meshProvisioningHandler = this.mMeshProvisioningHandlerMap.get(str.toUpperCase());
        if (meshProvisioningHandler == null) {
            MeshLogger.error("MeshManagerApi", "startProvisioning() meshProvisioningHandler is null,uuid-> " + str);
            this.mMeshProvisioningStatusCallbacks.onProvisioningFailed(str, ProvisioningState.States.PROVISIONING_FAILED, null);
            return;
        }
        meshProvisioningHandler.startProvisioning(i, authenticationOOBMethods);
    }

    public String generateConfirmationKey(String str) {
        MeshProvisioningHandler meshProvisioningHandler = this.mMeshProvisioningHandlerMap.get(str.toUpperCase());
        if (meshProvisioningHandler == null) {
            MeshLogger.error("MeshManagerApi", "generateConfirmationKey() meshProvisioningHandler is null,uuid-> " + str);
            return "";
        }
        return meshProvisioningHandler.generateConfirmationKey();
    }

    public final MeshNetwork generateMeshNetwork() {
        MeshNetwork meshNetwork = new MeshNetwork(UUID.randomUUID().toString().toUpperCase(Locale.US));
        Provisioner provisionerCreateProvisioner = meshNetwork.createProvisioner("nRF Mesh Provisioner", new AllocatedUnicastRange(1, 32767), new AllocatedGroupRange(49152, 52378));
        int lowAddress = provisionerCreateProvisioner.getAllocatedUnicastRanges().get(0).getLowAddress();
        provisionerCreateProvisioner.assignProvisionerAddress(Integer.valueOf(lowAddress));
        meshNetwork.selectProvisioner(provisionerCreateProvisioner);
        meshNetwork.addProvisioner(provisionerCreateProvisioner);
        ProvisionedMeshNode node = meshNetwork.getNode(Integer.valueOf(lowAddress));
        if (node != null) {
            meshNetwork.unicastAddress = node.getUnicastAddress() + (node.getNumberOfElements() - 1);
        } else {
            meshNetwork.unicastAddress = 1;
        }
        meshNetwork.lastSelected = true;
        meshNetwork.sequenceNumbers.clear();
        meshNetwork.loadSequenceNumbers();
        return meshNetwork;
    }

    public void createMeshPdu(int i, MeshMessage meshMessage) {
        UUID labelUuid;
        if (!MeshAddress.isAddressInRange(i)) {
            MeshLogger.error("MeshManagerApi", "Invalid address, destination address must be a valid 16-bit value.");
            return;
        }
        if (this.mMeshNetwork.getNetKeys().isEmpty()) {
            MeshLogger.error("MeshManagerApi", "Network not imported");
            return;
        }
        Provisioner selectedProvisioner = this.mMeshNetwork.getSelectedProvisioner();
        if (selectedProvisioner != null && selectedProvisioner.getProvisionerAddress() != null) {
            if (MeshAddress.isValidVirtualAddress(i)) {
                labelUuid = this.mMeshNetwork.getLabelUuid(i);
                if (labelUuid == null) {
                    MeshLogger.error("MeshManagerApi", "Label UUID unavailable for the virtual address provided");
                }
            } else {
                labelUuid = null;
            }
            this.mMeshMessageHandler.createMeshMessage(selectedProvisioner.getProvisionerAddress().intValue(), i, labelUuid, meshMessage);
            return;
        }
        MeshLogger.error("MeshManagerApi", "Provisioner address not set, please assign an address to the provisioner.");
    }
}

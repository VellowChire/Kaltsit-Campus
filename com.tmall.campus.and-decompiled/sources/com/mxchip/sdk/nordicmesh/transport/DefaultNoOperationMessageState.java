package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.Group;
import com.mxchip.sdk.nordicmesh.InternalTransportCallbacks;
import com.mxchip.sdk.nordicmesh.MeshNetwork;
import com.mxchip.sdk.nordicmesh.MeshStatusCallbacks;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.control.BlockAcknowledgementMessage;
import com.mxchip.sdk.nordicmesh.control.TransportControlMessage;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.models.ConfigurationServerModel;
import com.mxchip.sdk.nordicmesh.utils.AddressArray;
import com.mxchip.sdk.nordicmesh.utils.ExtendedInvalidCipherTextException;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.NetworkTransmitSettings;
import com.mxchip.sdk.nordicmesh.utils.ProxyFilter;
import com.mxchip.sdk.nordicmesh.utils.ProxyFilterType;
import com.mxchip.sdk.nordicmesh.utils.RelaySettings;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultNoOperationMessageState extends MeshMessageState {
    public DefaultNoOperationMessageState(@Nullable MeshMessage meshMessage, @NonNull MeshTransport meshTransport, @NonNull InternalMeshMsgHandlerCallbacks internalMeshMsgHandlerCallbacks, @NonNull InternalTransportCallbacks internalTransportCallbacks, @NonNull MeshStatusCallbacks meshStatusCallbacks) {
        super(meshMessage, meshTransport, internalMeshMsgHandlerCallbacks, internalTransportCallbacks, meshStatusCallbacks);
    }

    public void parseMeshPdu(@NonNull NetworkKey networkKey, @NonNull ProvisionedMeshNode provisionedMeshNode, @NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, int i, @NonNull byte[] bArr4) {
        try {
            Message meshMessage = this.mMeshTransport.parseMeshMessage(networkKey, provisionedMeshNode, bArr, bArr2, bArr3, i, bArr4);
            if (meshMessage == null) {
                MeshLogger.debug("DefaultNoOperationMessageState", "Message reassembly may not be completed yet!");
            } else if (meshMessage instanceof AccessMessage) {
                parseAccessMessage((AccessMessage) meshMessage);
            } else {
                parseControlMessage((ControlMessage) meshMessage);
            }
        } catch (ExtendedInvalidCipherTextException e) {
            MeshLogger.error("DefaultNoOperationMessageState", "Decryption failed in " + e.getTag() + " : " + e.getMessage());
        }
    }

    public final void parseAccessMessage(AccessMessage accessMessage) {
        ConfigurationServerModel configurationServerModel;
        MeshModel meshModel;
        MeshModel meshModel2;
        MeshModel meshModel3;
        MeshModel meshModel4;
        MeshModel meshModel5;
        ProvisionedMeshNode node = this.mInternalTransportCallbacks.getNode(accessMessage.getSrc());
        int opCodeLength = MeshParserUtils.getOpCodeLength(accessMessage.getAccessPdu()[0] & 255);
        if (opCodeLength == 1) {
            if (accessMessage.getOpCode() == 2) {
                ConfigCompositionDataStatus configCompositionDataStatus = new ConfigCompositionDataStatus(accessMessage);
                if (!isReceivedViaProxyFilter(accessMessage)) {
                    node.setCompositionData(configCompositionDataStatus);
                }
                this.mInternalTransportCallbacks.updateMeshNetwork(configCompositionDataStatus);
                this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configCompositionDataStatus);
                return;
            }
            if (accessMessage.getOpCode() == 6) {
                ConfigHeartbeatPublicationStatus configHeartbeatPublicationStatus = new ConfigHeartbeatPublicationStatus(accessMessage);
                if (!isReceivedViaProxyFilter(accessMessage) && configHeartbeatPublicationStatus.isSuccessful() && (configurationServerModel = (ConfigurationServerModel) getMeshModel(node, configHeartbeatPublicationStatus.getSrc(), 0)) != null) {
                    configurationServerModel.setHeartbeatPublication(MeshAddress.isValidUnassignedAddress(configHeartbeatPublicationStatus.getHeartbeatPublication().getDst()) ? null : configHeartbeatPublicationStatus.getHeartbeatPublication());
                }
                this.mInternalTransportCallbacks.updateMeshNetwork(configHeartbeatPublicationStatus);
                this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configHeartbeatPublicationStatus);
                return;
            }
            MeshLogger.debug("DefaultNoOperationMessageState", "Unknown Access PDU Received: " + MeshParserUtils.bytesToHex(accessMessage.getAccessPdu(), false));
            return;
        }
        if (opCodeLength != 2) {
            if (opCodeLength != 3) {
                return;
            }
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), new VendorModelMessageStatus(accessMessage, 0));
            return;
        }
        if (accessMessage.getOpCode() == 32782) {
            ConfigDefaultTtlStatus configDefaultTtlStatus = new ConfigDefaultTtlStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage)) {
                node.setTtl(Integer.valueOf(configDefaultTtlStatus.getTtl()));
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configDefaultTtlStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configDefaultTtlStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32836) {
            ConfigNetKeyStatus configNetKeyStatus = new ConfigNetKeyStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage)) {
                configNetKeyStatus.isSuccessful();
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configNetKeyStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configNetKeyStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32835) {
            ConfigNetKeyList configNetKeyList = new ConfigNetKeyList(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configNetKeyList.isSuccessful()) {
                node.updateNetKeyList(configNetKeyList.getKeyIndexes());
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configNetKeyList);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configNetKeyList);
            return;
        }
        if (accessMessage.getOpCode() == 32771) {
            ConfigAppKeyStatus configAppKeyStatus = new ConfigAppKeyStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configAppKeyStatus.isSuccessful() && (this.mMeshMessage instanceof ConfigAppKeyAdd)) {
                node.setAddedAppKeyIndex(configAppKeyStatus.getAppKeyIndex());
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configAppKeyStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configAppKeyStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32770) {
            ConfigAppKeyList configAppKeyList = new ConfigAppKeyList(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configAppKeyList.isSuccessful()) {
                node.updateAppKeyList(configAppKeyList.getNetKeyIndex(), configAppKeyList.getKeyIndexes(), this.mInternalTransportCallbacks.getApplicationKeys(configAppKeyList.getNetKeyIndex()));
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configAppKeyList);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configAppKeyList);
            return;
        }
        if (accessMessage.getOpCode() == 32830) {
            ConfigModelAppStatus configModelAppStatus = new ConfigModelAppStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configModelAppStatus.isSuccessful()) {
                node.setAppKeyUnbindStatus(configModelAppStatus);
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configModelAppStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configModelAppStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32844) {
            ConfigSigModelAppList configSigModelAppList = new ConfigSigModelAppList(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configSigModelAppList.isSuccessful() && (meshModel5 = getMeshModel(node, configSigModelAppList.getElementAddress(), configSigModelAppList.getModelIdentifier())) != null) {
                meshModel5.setBoundAppKeyIndexes(configSigModelAppList.getKeyIndexes());
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configSigModelAppList);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configSigModelAppList);
            return;
        }
        if (accessMessage.getOpCode() == 32846) {
            ConfigVendorModelAppList configVendorModelAppList = new ConfigVendorModelAppList(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configVendorModelAppList.isSuccessful() && (meshModel4 = getMeshModel(node, configVendorModelAppList.getElementAddress(), configVendorModelAppList.getModelIdentifier())) != null) {
                meshModel4.setBoundAppKeyIndexes(configVendorModelAppList.getKeyIndexes());
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configVendorModelAppList);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configVendorModelAppList);
            return;
        }
        if (accessMessage.getOpCode() == 32793) {
            ConfigModelPublicationStatus configModelPublicationStatus = new ConfigModelPublicationStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configModelPublicationStatus.isSuccessful() && (meshModel3 = getMeshModel(node, configModelPublicationStatus.getElementAddress(), configModelPublicationStatus.getModelIdentifier())) != null) {
                MeshMessage meshMessage = this.mMeshMessage;
                if (meshMessage instanceof ConfigModelPublicationVirtualAddressSet) {
                    meshModel3.setPublicationStatus(configModelPublicationStatus, ((ConfigModelPublicationVirtualAddressSet) meshMessage).getLabelUuid());
                }
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configModelPublicationStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configModelPublicationStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32799) {
            ConfigModelSubscriptionStatus configModelSubscriptionStatus = new ConfigModelSubscriptionStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configModelSubscriptionStatus.isSuccessful() && (meshModel2 = getMeshModel(node, configModelSubscriptionStatus.getElementAddress(), configModelSubscriptionStatus.getModelIdentifier())) != null) {
                MeshMessage meshMessage2 = this.mMeshMessage;
                if (meshMessage2 instanceof ConfigModelSubscriptionVirtualAddressAdd) {
                    meshModel2.addSubscriptionAddress(((ConfigModelSubscriptionVirtualAddressAdd) meshMessage2).getLabelUuid(), configModelSubscriptionStatus.getSubscriptionAddress());
                } else if (meshMessage2 instanceof ConfigModelSubscriptionVirtualAddressOverwrite) {
                    meshModel2.overwriteSubscriptionAddress(((ConfigModelSubscriptionVirtualAddressOverwrite) meshMessage2).getLabelUuid(), Integer.valueOf(configModelSubscriptionStatus.getSubscriptionAddress()));
                } else if (meshMessage2 instanceof ConfigModelSubscriptionVirtualAddressDelete) {
                    meshModel2.removeSubscriptionAddress(((ConfigModelSubscriptionVirtualAddressDelete) meshMessage2).getLabelUuid(), Integer.valueOf(configModelSubscriptionStatus.getSubscriptionAddress()));
                }
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configModelSubscriptionStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configModelSubscriptionStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32810) {
            ConfigSigModelSubscriptionList configSigModelSubscriptionList = new ConfigSigModelSubscriptionList(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configSigModelSubscriptionList.isSuccessful()) {
                MeshModel meshModel6 = getMeshModel(node, configSigModelSubscriptionList.getElementAddress(), configSigModelSubscriptionList.getModelIdentifier());
                if (meshModel6 != null) {
                    meshModel6.updateSubscriptionAddressesList(configSigModelSubscriptionList.getSubscriptionAddresses());
                }
                createGroups(configSigModelSubscriptionList.getSubscriptionAddresses());
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configSigModelSubscriptionList);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configSigModelSubscriptionList);
            return;
        }
        if (accessMessage.getOpCode() == 32812) {
            ConfigVendorModelSubscriptionList configVendorModelSubscriptionList = new ConfigVendorModelSubscriptionList(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configVendorModelSubscriptionList.isSuccessful()) {
                MeshModel meshModel7 = getMeshModel(node, configVendorModelSubscriptionList.getElementAddress(), configVendorModelSubscriptionList.getModelIdentifier());
                if (meshModel7 != null) {
                    meshModel7.updateSubscriptionAddressesList(configVendorModelSubscriptionList.getSubscriptionAddresses());
                }
                createGroups(configVendorModelSubscriptionList.getSubscriptionAddresses());
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configVendorModelSubscriptionList);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configVendorModelSubscriptionList);
            return;
        }
        if (accessMessage.getOpCode() == 32828) {
            ConfigHeartbeatSubscriptionStatus configHeartbeatSubscriptionStatus = new ConfigHeartbeatSubscriptionStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage) && configHeartbeatSubscriptionStatus.isSuccessful() && (meshModel = getMeshModel(node, accessMessage.getSrc(), 0)) != null) {
                ((ConfigurationServerModel) meshModel).setHeartbeatSubscription((MeshAddress.isValidUnassignedAddress(configHeartbeatSubscriptionStatus.getHeartbeatSubscription().getSrc()) && MeshAddress.isValidUnassignedAddress(configHeartbeatSubscriptionStatus.getHeartbeatSubscription().getDst())) ? null : configHeartbeatSubscriptionStatus.getHeartbeatSubscription());
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configHeartbeatSubscriptionStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configHeartbeatSubscriptionStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32840) {
            ConfigNodeIdentityStatus configNodeIdentityStatus = new ConfigNodeIdentityStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage)) {
                node.nodeIdentityState = configNodeIdentityStatus.getNodeIdentityState();
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configNodeIdentityStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configNodeIdentityStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32842) {
            ConfigNodeResetStatus configNodeResetStatus = new ConfigNodeResetStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage)) {
                this.mInternalTransportCallbacks.onMeshNodeReset(node);
            }
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configNodeResetStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32805) {
            ConfigNetworkTransmitStatus configNetworkTransmitStatus = new ConfigNetworkTransmitStatus(accessMessage);
            node.setNetworkTransmitSettings(new NetworkTransmitSettings(configNetworkTransmitStatus.getNetworkTransmitCount(), configNetworkTransmitStatus.getNetworkTransmitIntervalSteps()));
            this.mInternalTransportCallbacks.updateMeshNetwork(configNetworkTransmitStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configNetworkTransmitStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32808) {
            ConfigRelayStatus configRelayStatus = new ConfigRelayStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage)) {
                node.setRelaySettings(new RelaySettings(configRelayStatus.getRelayRetransmitCount(), configRelayStatus.getRelayRetransmitIntervalSteps()));
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configRelayStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configRelayStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32779) {
            ConfigBeaconStatus configBeaconStatus = new ConfigBeaconStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage)) {
                node.setSecureNetworkBeaconSupported(Boolean.valueOf(configBeaconStatus.isEnable()));
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configBeaconStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configBeaconStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32785) {
            ConfigFriendStatus configFriendStatus = new ConfigFriendStatus(accessMessage);
            if (!isReceivedViaProxyFilter(accessMessage)) {
                node.getNodeFeatures().setFriend(configFriendStatus.isEnable() ? 1 : 0);
            }
            this.mInternalTransportCallbacks.updateMeshNetwork(configFriendStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configFriendStatus);
            return;
        }
        if (accessMessage.getOpCode() == 32791) {
            ConfigKeyRefreshPhaseStatus configKeyRefreshPhaseStatus = new ConfigKeyRefreshPhaseStatus(accessMessage);
            this.mInternalTransportCallbacks.updateMeshNetwork(configKeyRefreshPhaseStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configKeyRefreshPhaseStatus);
        } else if (accessMessage.getOpCode() == 32788) {
            ConfigProxyStatus configProxyStatus = new ConfigProxyStatus(accessMessage);
            this.mInternalTransportCallbacks.updateMeshNetwork(configProxyStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configProxyStatus);
        } else if (accessMessage.getOpCode() == 32814) {
            ConfigLowPowerNodePollTimeoutStatus configLowPowerNodePollTimeoutStatus = new ConfigLowPowerNodePollTimeoutStatus(accessMessage);
            this.mInternalTransportCallbacks.updateMeshNetwork(configLowPowerNodePollTimeoutStatus);
            this.mMeshStatusCallbacks.onMeshMessageReceived(accessMessage.getSrc(), configLowPowerNodePollTimeoutStatus);
        } else {
            MeshLogger.debug("DefaultNoOperationMessageState", "Unknown Access PDU Received: " + MeshParserUtils.bytesToHex(accessMessage.getAccessPdu(), false));
        }
    }

    public final void parseControlMessage(ControlMessage controlMessage) {
        if (controlMessage.getPduType() == 0) {
            if (controlMessage.getTransportControlMessage().getState() == TransportControlMessage.TransportControlMessageState.LOWER_TRANSPORT_BLOCK_ACKNOWLEDGEMENT) {
                int size = this.message.getNetworkLayerPdu().size();
                MeshLogger.debug("DefaultNoOperationMessageState", "Acknowledgement payload: " + MeshParserUtils.bytesToHex(controlMessage.getTransportControlPdu(), false));
                executeResend(BlockAcknowledgementMessage.getSegmentsToBeRetransmitted(controlMessage.getTransportControlPdu(), size));
                return;
            }
            MeshLogger.debug("DefaultNoOperationMessageState", "Unexpected control message received, ignoring message");
            return;
        }
        if (controlMessage.getPduType() == 2 && controlMessage.getOpCode() == 3) {
            ProxyConfigFilterStatus proxyConfigFilterStatus = new ProxyConfigFilterStatus(controlMessage);
            MeshMessage meshMessage = this.mMeshMessage;
            if (meshMessage instanceof ProxyConfigAddAddressToFilter) {
                ProxyFilter proxyFilterUpdateProxyFilter = updateProxyFilter(this.mInternalTransportCallbacks.getProxyFilter(), proxyConfigFilterStatus.getFilterType());
                Iterator<AddressArray> it = ((ProxyConfigAddAddressToFilter) this.mMeshMessage).getAddresses().iterator();
                while (it.hasNext()) {
                    proxyFilterUpdateProxyFilter.addAddress(it.next());
                }
                this.mInternalTransportCallbacks.setProxyFilter(proxyFilterUpdateProxyFilter);
                this.mInternalTransportCallbacks.updateMeshNetwork(proxyConfigFilterStatus);
                this.mMeshStatusCallbacks.onMeshMessageReceived(controlMessage.getSrc(), proxyConfigFilterStatus);
                return;
            }
            if (meshMessage instanceof ProxyConfigRemoveAddressFromFilter) {
                ProxyFilter proxyFilterUpdateProxyFilter2 = updateProxyFilter(this.mInternalTransportCallbacks.getProxyFilter(), proxyConfigFilterStatus.getFilterType());
                Iterator<AddressArray> it2 = ((ProxyConfigRemoveAddressFromFilter) this.mMeshMessage).getAddresses().iterator();
                while (it2.hasNext()) {
                    proxyFilterUpdateProxyFilter2.removeAddress(it2.next());
                }
                this.mInternalTransportCallbacks.setProxyFilter(proxyFilterUpdateProxyFilter2);
                this.mInternalTransportCallbacks.updateMeshNetwork(proxyConfigFilterStatus);
                this.mMeshStatusCallbacks.onMeshMessageReceived(controlMessage.getSrc(), proxyConfigFilterStatus);
            }
        }
    }

    public final ProxyFilter updateProxyFilter(ProxyFilter proxyFilter, ProxyFilterType proxyFilterType) {
        return (proxyFilter == null || proxyFilter.getFilterType().getType() != proxyFilterType.getType()) ? new ProxyFilter(proxyFilterType) : proxyFilter;
    }

    public final boolean isReceivedViaProxyFilter(@NonNull Message message) {
        ProxyFilter proxyFilter = this.mInternalTransportCallbacks.getProxyFilter();
        if (proxyFilter == null || proxyFilter.getAddresses().isEmpty()) {
            return false;
        }
        if (proxyFilter.getFilterType().getType() == 0) {
            return filterAddressMatches(proxyFilter, message.getDst());
        }
        return !filterAddressMatches(proxyFilter, message.getDst());
    }

    public final boolean filterAddressMatches(@NonNull ProxyFilter proxyFilter, int i) {
        for (AddressArray addressArray : proxyFilter.getAddresses()) {
            if (MeshParserUtils.unsignedBytesToInt(addressArray.getAddress()[1], addressArray.getAddress()[0]) == i) {
                return true;
            }
        }
        return false;
    }

    public final void createGroups(@NonNull List<Integer> list) {
        MeshNetwork meshNetwork = this.mInternalTransportCallbacks.getMeshNetwork();
        for (Integer num : list) {
            if (num.intValue() < 65532 && meshNetwork.getGroup(num.intValue()) == null) {
                Group group = new Group(num.intValue(), meshNetwork.getMeshUUID());
                group.setName("Unknown Group");
                this.mInternalTransportCallbacks.addGroup(group);
            }
        }
    }

    public final MeshModel getMeshModel(ProvisionedMeshNode provisionedMeshNode, int i, int i2) {
        Element element = provisionedMeshNode.getElements().get(Integer.valueOf(i));
        if (element != null) {
            return element.getMeshModels().get(Integer.valueOf(i2));
        }
        return null;
    }
}

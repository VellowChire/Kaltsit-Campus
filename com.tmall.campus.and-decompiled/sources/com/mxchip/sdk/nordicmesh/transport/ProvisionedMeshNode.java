package com.mxchip.sdk.nordicmesh.transport;

import android.annotation.SuppressLint;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.ApplicationKey;
import com.mxchip.sdk.nordicmesh.Features;
import com.mxchip.sdk.nordicmesh.NetworkKey;
import com.mxchip.sdk.nordicmesh.NodeKey;
import com.mxchip.sdk.nordicmesh.Provisioner;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.models.ConfigurationServerModel;
import com.mxchip.sdk.nordicmesh.models.SigModel;
import com.mxchip.sdk.nordicmesh.models.SigModelParser;
import com.mxchip.sdk.nordicmesh.provisionerstates.UnprovisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.NetworkTransmitSettings;
import com.mxchip.sdk.nordicmesh.utils.RelaySettings;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import com.mxchip.sdk.nordicmesh.utils.SparseIntArrayParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class ProvisionedMeshNode extends ProvisionedBaseMeshNode {
    public static final Parcelable.Creator<ProvisionedMeshNode> CREATOR = new Parcelable.Creator<ProvisionedMeshNode>() { // from class: com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProvisionedMeshNode createFromParcel(Parcel parcel) {
            return new ProvisionedMeshNode(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProvisionedMeshNode[] newArray(int i) {
            return new ProvisionedMeshNode[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getUnicastAddress() {
        return super.getUnicastAddress();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ void setNodeName(String str) {
        super.setNodeName(str);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ void setUnicastAddress(int i) {
        super.setUnicastAddress(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getLastUnicastAddress() {
        return super.getLastUnicastAddress();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ String getMeshUuid() {
        return super.getMeshUuid();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ NetworkTransmitSettings getNetworkTransmitSettings() {
        return super.getNetworkTransmitSettings();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getNodeIdentityState() {
        return super.getNodeIdentityState();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getNumberOfElements() {
        return super.getNumberOfElements();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ RelaySettings getRelaySettings() {
        return super.getRelaySettings();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ int getSecurity() {
        return super.getSecurity();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ long getTimeStamp() {
        return super.getTimeStamp();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    @NonNull
    public /* bridge */ /* synthetic */ String getUuid() {
        return super.getUuid();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ boolean isExcluded() {
        return super.isExcluded();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ Boolean isSecureNetworkBeaconSupported() {
        return super.isSecureNetworkBeaconSupported();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ boolean isSecurelyProvisioned() {
        return super.isSecurelyProvisioned();
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setExcluded(boolean z) {
        super.setExcluded(z);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setMeshUuid(String str) {
        super.setMeshUuid(str);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ void setNetworkTransmitSettings(NetworkTransmitSettings networkTransmitSettings) {
        super.setNetworkTransmitSettings(networkTransmitSettings);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ void setRelaySettings(RelaySettings relaySettings) {
        super.setRelaySettings(relaySettings);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ void setSecureNetworkBeaconSupported(Boolean bool) {
        super.setSecureNetworkBeaconSupported(bool);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public /* bridge */ /* synthetic */ void setSecurity(int i) {
        super.setSecurity(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setTimeStamp(long j) {
        super.setTimeStamp(j);
    }

    @Override // com.mxchip.sdk.nordicmesh.transport.ProvisionedBaseMeshNode
    public /* bridge */ /* synthetic */ void setUuid(@NonNull String str) {
        super.setUuid(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisionedMeshNode() {
    }

    public int hashCode() {
        return this.uuid.toUpperCase(Locale.US).hashCode();
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof ProvisionedMeshNode) {
            return ((ProvisionedMeshNode) obj).uuid.equalsIgnoreCase(this.uuid);
        }
        return false;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisionedMeshNode(UnprovisionedMeshNode unprovisionedMeshNode) {
        this.uuid = unprovisionedMeshNode.getDeviceUuid().toString();
        this.nodeName = unprovisionedMeshNode.getNodeName();
        this.mAddedNetKeys.add(new NodeKey(unprovisionedMeshNode.getKeyIndex()));
        this.mFlags = unprovisionedMeshNode.getFlags();
        this.unicastAddress = unprovisionedMeshNode.getUnicastAddress();
        this.deviceKey = unprovisionedMeshNode.getDeviceKey();
        this.ttl = Integer.valueOf(unprovisionedMeshNode.getTtl());
        this.mTimeStampInMillis = unprovisionedMeshNode.getTimeStamp();
        for (int i = 0; i < unprovisionedMeshNode.getProvisioningCapabilities().getNumberOfElements(); i++) {
            this.mElements.put(Integer.valueOf(this.unicastAddress + i), new Element(this.unicastAddress + i, 0, new HashMap()));
        }
        this.security = unprovisionedMeshNode.isSecure() ? 1 : 0;
    }

    @SuppressLint({"UseSparseArrays"})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ProvisionedMeshNode(@NonNull Provisioner provisioner, @NonNull List<NetworkKey> list, @NonNull List<ApplicationKey> list2) {
        this.meshUuid = provisioner.getMeshUuid();
        this.uuid = provisioner.getProvisionerUuid();
        this.nodeName = provisioner.getProvisionerName();
        Iterator<NetworkKey> it = list.iterator();
        while (it.hasNext()) {
            this.mAddedNetKeys.add(new NodeKey(it.next().getKeyIndex(), false));
        }
        Iterator<ApplicationKey> it2 = list2.iterator();
        while (it2.hasNext()) {
            this.mAddedAppKeys.add(new NodeKey(it2.next().getKeyIndex(), false));
        }
        if (provisioner.getProvisionerAddress() != null) {
            this.unicastAddress = provisioner.getProvisionerAddress().intValue();
        }
        this.sequenceNumber = 0;
        this.deviceKey = SecureUtils.generateRandomNumber();
        this.ttl = Integer.valueOf(provisioner.getGlobalTtl());
        this.mTimeStampInMillis = System.currentTimeMillis();
        SigModel sigModel = SigModelParser.getSigModel(1);
        HashMap map = new HashMap();
        map.put(Integer.valueOf(sigModel.getModelId()), sigModel);
        Element element = new Element(this.unicastAddress, 0, map);
        HashMap map2 = new HashMap();
        map2.put(Integer.valueOf(this.unicastAddress), element);
        this.mElements = map2;
        this.nodeFeatures = new Features(2, 2, 2, 2);
    }

    public ProvisionedMeshNode(Parcel parcel) {
        this.uuid = parcel.readString();
        this.isConfigured = parcel.readByte() != 1;
        this.nodeName = parcel.readString();
        parcel.readList(this.mAddedNetKeys, NodeKey.class.getClassLoader());
        this.mFlags = parcel.createByteArray();
        this.unicastAddress = parcel.readInt();
        this.deviceKey = parcel.createByteArray();
        this.ttl = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.sequenceNumber = parcel.readInt();
        this.companyIdentifier = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.productIdentifier = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.versionIdentifier = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.crpl = (Integer) parcel.readValue(Integer.class.getClassLoader());
        this.nodeFeatures = (Features) parcel.readValue(Features.class.getClassLoader());
        parcel.readMap(this.mElements, Element.class.getClassLoader());
        sortElements(this.mElements);
        parcel.readList(this.mAddedAppKeys, NodeKey.class.getClassLoader());
        this.mTimeStampInMillis = parcel.readLong();
        this.mSeqAuth = (SparseIntArrayParcelable) parcel.readParcelable(SparseIntArrayParcelable.class.getClassLoader());
        this.secureNetworkBeaconSupported = (Boolean) parcel.readValue(Boolean.class.getClassLoader());
        this.networkTransmitSettings = (NetworkTransmitSettings) parcel.readParcelable(NetworkTransmitSettings.class.getClassLoader());
        this.relaySettings = (RelaySettings) parcel.readParcelable(RelaySettings.class.getClassLoader());
        this.excluded = parcel.readInt() != 1;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.uuid);
        parcel.writeByte(this.isConfigured ? (byte) 1 : (byte) 0);
        parcel.writeString(this.nodeName);
        parcel.writeList(this.mAddedNetKeys);
        parcel.writeByteArray(this.mFlags);
        parcel.writeInt(this.unicastAddress);
        parcel.writeByteArray(this.deviceKey);
        parcel.writeValue(this.ttl);
        parcel.writeInt(this.sequenceNumber);
        parcel.writeValue(this.companyIdentifier);
        parcel.writeValue(this.productIdentifier);
        parcel.writeValue(this.versionIdentifier);
        parcel.writeValue(this.crpl);
        parcel.writeValue(this.nodeFeatures);
        parcel.writeMap(this.mElements);
        parcel.writeList(this.mAddedAppKeys);
        parcel.writeLong(this.mTimeStampInMillis);
        parcel.writeParcelable(this.mSeqAuth, i);
        parcel.writeValue(this.secureNetworkBeaconSupported);
        parcel.writeParcelable(this.networkTransmitSettings, i);
        parcel.writeParcelable(this.relaySettings, i);
        parcel.writeInt(this.excluded ? 1 : 0);
    }

    public Map<Integer, Element> getElements() {
        return this.mElements;
    }

    public boolean hasUnicastAddress(int i) {
        if (i == getUnicastAddress()) {
            return true;
        }
        Iterator<Element> it = this.mElements.values().iterator();
        while (it.hasNext()) {
            if (it.next().getElementAddress() == i) {
                return true;
            }
        }
        return false;
    }

    public int getElementIndexByAddress(int i) {
        if (i == getUnicastAddress()) {
            return 0;
        }
        for (int i2 = 0; i2 < getNumberOfElements(); i2++) {
            if (getUnicastAddress() + i2 == i) {
                return i2;
            }
        }
        return -1;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setElements(Map<Integer, Element> map) {
        this.mElements = map;
    }

    public byte[] getDeviceKey() {
        return this.deviceKey;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setDeviceKey(byte[] bArr) {
        this.deviceKey = bArr;
    }

    public int getSequenceNumber() {
        return this.sequenceNumber;
    }

    public void setSequenceNumber(int i) {
        this.sequenceNumber = i;
    }

    public Integer getCompanyIdentifier() {
        return this.companyIdentifier;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setCompanyIdentifier(Integer num) {
        this.companyIdentifier = num;
    }

    public Integer getProductIdentifier() {
        return this.productIdentifier;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setProductIdentifier(Integer num) {
        this.productIdentifier = num;
    }

    public Integer getVersionIdentifier() {
        return this.versionIdentifier;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setVersionIdentifier(Integer num) {
        this.versionIdentifier = num;
    }

    public Integer getCrpl() {
        return this.crpl;
    }

    public void setCrpl(Integer num) {
        this.crpl = num;
    }

    public Features getNodeFeatures() {
        return this.nodeFeatures;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setNodeFeatures(Features features) {
        this.nodeFeatures = features;
    }

    public List<NodeKey> getAddedNetKeys() {
        return Collections.unmodifiableList(this.mAddedNetKeys);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setAddedNetKeys(List<NodeKey> list) {
        this.mAddedNetKeys = list;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setAddedNetKeyIndex(int i) {
        if (MeshParserUtils.isNodeKeyExists(this.mAddedNetKeys, i)) {
            return;
        }
        this.mAddedNetKeys.add(new NodeKey(i));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void updateAddedNetKey(int i) {
        NodeKey nodeKey = MeshParserUtils.getNodeKey(this.mAddedNetKeys, i);
        if (nodeKey != null) {
            nodeKey.setUpdated(true);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void updateNetKeyList(List<Integer> list) {
        this.mAddedNetKeys.clear();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            this.mAddedNetKeys.add(new NodeKey(it.next().intValue(), false));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void removeAddedNetKeyIndex(int i) {
        for (int i2 = 0; i2 < this.mAddedNetKeys.size(); i2++) {
            if (this.mAddedNetKeys.get(i2).getIndex() == i) {
                this.mAddedNetKeys.remove(i2);
                Iterator<Element> it = this.mElements.values().iterator();
                while (it.hasNext()) {
                    for (MeshModel meshModel : it.next().getMeshModels().values()) {
                        if (meshModel.getModelId() == 0) {
                            ConfigurationServerModel configurationServerModel = (ConfigurationServerModel) meshModel;
                            if (configurationServerModel.getHeartbeatPublication() != null && configurationServerModel.getHeartbeatPublication().getNetKeyIndex() == i) {
                                configurationServerModel.setHeartbeatPublication(null);
                            }
                        }
                    }
                }
                return;
            }
        }
    }

    public List<NodeKey> getAddedAppKeys() {
        return this.mAddedAppKeys;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setAddedAppKeys(List<NodeKey> list) {
        this.mAddedAppKeys = list;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setAddedAppKeyIndex(int i) {
        if (MeshParserUtils.isNodeKeyExists(this.mAddedAppKeys, i)) {
            return;
        }
        this.mAddedAppKeys.add(new NodeKey(i));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void updateAddedAppKey(int i) {
        NodeKey nodeKey = MeshParserUtils.getNodeKey(this.mAddedNetKeys, i);
        if (nodeKey != null) {
            nodeKey.setUpdated(true);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void updateAppKeyList(int i, @NonNull List<Integer> list, @NonNull List<ApplicationKey> list2) {
        if (this.mAddedAppKeys.isEmpty()) {
            this.mAddedAppKeys.addAll(addAppKeyList(list, new ArrayList<>()));
            return;
        }
        ArrayList<NodeKey> arrayList = new ArrayList<>(this.mAddedAppKeys);
        for (ApplicationKey applicationKey : list2) {
            if (applicationKey.getBoundNetKeyIndex() == i) {
                for (NodeKey nodeKey : this.mAddedAppKeys) {
                    if (nodeKey.getIndex() == applicationKey.getKeyIndex()) {
                        arrayList.remove(nodeKey);
                    }
                }
            }
        }
        this.mAddedAppKeys.clear();
        addAppKeyList(list, arrayList);
        this.mAddedAppKeys.addAll(arrayList);
    }

    private List<NodeKey> addAppKeyList(@NonNull List<Integer> list, @NonNull ArrayList<NodeKey> arrayList) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new NodeKey(it.next().intValue(), false));
        }
        return arrayList;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void removeAddedAppKeyIndex(int i) {
        for (int i2 = 0; i2 < this.mAddedAppKeys.size(); i2++) {
            if (this.mAddedAppKeys.get(i2).getIndex() == i) {
                this.mAddedAppKeys.remove(i2);
                Iterator<Map.Entry<Integer, Element>> it = getElements().entrySet().iterator();
                while (it.hasNext()) {
                    Iterator<Map.Entry<Integer, MeshModel>> it2 = it.next().getValue().getMeshModels().entrySet().iterator();
                    while (it2.hasNext()) {
                        MeshModel value = it2.next().getValue();
                        if (value != null) {
                            int i3 = 0;
                            while (true) {
                                if (i3 >= value.getBoundAppKeyIndexes().size()) {
                                    break;
                                }
                                if (value.getBoundAppKeyIndexes().get(i3).intValue() == i) {
                                    value.mBoundAppKeyIndexes.remove(i3);
                                    break;
                                }
                                i3++;
                            }
                        }
                    }
                }
                return;
            }
        }
    }

    public void setCompositionData(@NonNull ConfigCompositionDataStatus configCompositionDataStatus) {
        this.companyIdentifier = Integer.valueOf(configCompositionDataStatus.getCompanyIdentifier());
        this.productIdentifier = Integer.valueOf(configCompositionDataStatus.getProductIdentifier());
        this.versionIdentifier = Integer.valueOf(configCompositionDataStatus.getVersionIdentifier());
        this.crpl = Integer.valueOf(configCompositionDataStatus.getCrpl());
        boolean zIsRelayFeatureSupported = configCompositionDataStatus.isRelayFeatureSupported();
        boolean zIsProxyFeatureSupported = configCompositionDataStatus.isProxyFeatureSupported();
        this.nodeFeatures = new Features(configCompositionDataStatus.isFriendFeatureSupported() ? 0 : 2, configCompositionDataStatus.isLowPowerFeatureSupported() ? 0 : 2, zIsProxyFeatureSupported ? 0 : 2, zIsRelayFeatureSupported ? 0 : 2);
        this.mElements.putAll(configCompositionDataStatus.getElements());
    }

    public void setAppKeyBindStatus(@NonNull ConfigModelAppStatus configModelAppStatus) {
        Element element;
        if (!configModelAppStatus.isSuccessful() || (element = this.mElements.get(Integer.valueOf(configModelAppStatus.getElementAddress()))) == null) {
            return;
        }
        MeshModel meshModel = element.getMeshModels().get(Integer.valueOf(configModelAppStatus.getModelIdentifier()));
        if (meshModel != null) {
            meshModel.setBoundAppKeyIndex(configModelAppStatus.getAppKeyIndex());
        }
    }

    public void setAppKeyUnbindStatus(@NonNull ConfigModelAppStatus configModelAppStatus) {
        Element element;
        if (!configModelAppStatus.isSuccessful() || (element = this.mElements.get(Integer.valueOf(configModelAppStatus.getElementAddress()))) == null) {
            return;
        }
        MeshModel meshModel = element.getMeshModels().get(Integer.valueOf(configModelAppStatus.getModelIdentifier()));
        int appKeyIndex = configModelAppStatus.getAppKeyIndex();
        if (meshModel != null) {
            meshModel.removeBoundAppKeyIndex(appKeyIndex);
        }
    }

    private void sortElements(Map<Integer, Element> map) {
        ArrayList<Integer> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (Integer num : arrayList) {
            num.intValue();
            this.mElements.put(num, map.get(num));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setSeqAuth(int i, int i2) {
        MeshLogger.debug("ProvisionedBaseMeshNode", "setSeqAuth: " + i2);
        this.mSeqAuth.put(i, i2);
    }

    public Integer getSeqAuth(int i) {
        if (this.mSeqAuth.size() == 0) {
            return null;
        }
        return Integer.valueOf(this.mSeqAuth.get(i));
    }

    public boolean isExist(int i) {
        Iterator<Map.Entry<Integer, Element>> it = this.mElements.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<Map.Entry<Integer, MeshModel>> it2 = it.next().getValue().getMeshModels().entrySet().iterator();
            while (it2.hasNext()) {
                MeshModel value = it2.next().getValue();
                if (value != null && value.getModelId() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public int incrementSequenceNumber() {
        int i = this.sequenceNumber + 1;
        this.sequenceNumber = i;
        return i;
    }
}

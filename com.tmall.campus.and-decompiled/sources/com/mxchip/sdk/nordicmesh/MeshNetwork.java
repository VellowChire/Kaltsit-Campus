package com.mxchip.sdk.nordicmesh;

import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.transport.Element;
import com.mxchip.sdk.nordicmesh.transport.MeshModel;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.ProxyFilter;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public final class MeshNetwork extends BaseMeshNetwork {
    public final String TAG;
    public String currentNetworkKey;

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ boolean isProvisionerSelected() {
        return super.isProvisionerSelected();
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ void selectProvisioner(Provisioner provisioner) {
        super.selectProvisioner(provisioner);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ boolean addAppKey(@NonNull ApplicationKey applicationKey) {
        return super.addAppKey(applicationKey);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ boolean addNetKey(@NonNull NetworkKey networkKey) {
        return super.addNetKey(networkKey);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ boolean addProvisioner(@NonNull Provisioner provisioner) throws IllegalArgumentException {
        return super.addProvisioner(provisioner);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ ApplicationKey createAppKey() throws IllegalArgumentException {
        return super.createAppKey();
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ ApplicationKey createAppKey(byte[] bArr) throws IllegalArgumentException {
        return super.createAppKey(bArr);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ NetworkKey createNetworkKey(byte[] bArr) {
        return super.createNetworkKey(bArr);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ Provisioner createProvisioner(@NonNull String str, @NonNull AllocatedUnicastRange allocatedUnicastRange, @NonNull AllocatedGroupRange allocatedGroupRange) throws IllegalArgumentException {
        return super.createProvisioner(str, allocatedUnicastRange, allocatedGroupRange);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ boolean deleteNode(@NonNull ProvisionedMeshNode provisionedMeshNode) {
        return super.deleteNode(provisionedMeshNode);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ ApplicationKey getAppKey(int i) {
        return super.getAppKey(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ int getGlobalTtl() {
        return super.getGlobalTtl();
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ NetworkKey getNetKey(int i) {
        return super.getNetKey(i);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ ProvisionedMeshNode getNode(Integer num) {
        return super.getNode(num);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ ProvisionedMeshNode getNode(String str) {
        return super.getNode(str);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ List getNodes() {
        return super.getNodes();
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ List getProvisioners() {
        return super.getProvisioners();
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    @Nullable
    public /* bridge */ /* synthetic */ ProxyFilter getProxyFilter() {
        return super.getProxyFilter();
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ Provisioner getSelectedProvisioner() {
        return super.getSelectedProvisioner();
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ SparseIntArray getSequenceNumbers() {
        return super.getSequenceNumbers();
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ boolean isAppKeyExists(@NonNull byte[] bArr) {
        return super.isAppKeyExists(bArr);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ boolean isNetKeyExists(@NonNull byte[] bArr) {
        return super.isNetKeyExists(bArr);
    }

    @Override // com.mxchip.sdk.nordicmesh.BaseMeshNetwork
    public /* bridge */ /* synthetic */ void setProxyFilter(@Nullable ProxyFilter proxyFilter) {
        super.setProxyFilter(proxyFilter);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public MeshNetwork(String str) {
        super(str);
        this.TAG = "MeshNetwork";
    }

    public void setIvIndex(IvIndex ivIndex) {
        this.ivIndex = ivIndex;
        notifyNetworkUpdated();
    }

    public IvIndex getIvIndex() {
        return this.ivIndex;
    }

    public String getMeshUUID() {
        return this.meshUUID;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public List<Group> getGroups() {
        return Collections.unmodifiableList(this.groups);
    }

    public boolean addGroup(@NonNull Group group) throws IllegalArgumentException {
        Provisioner selectedProvisioner = getSelectedProvisioner();
        if (selectedProvisioner.getAllocatedGroupRanges().isEmpty()) {
            throw new IllegalArgumentException("Unable to create group, there is no group range allocated to the current provisioner");
        }
        if (group.getAddressLabel() == null && !AddressRange.isAddressInAnyRanges(selectedProvisioner.getAllocatedGroupRanges(), group.getAddress()).booleanValue()) {
            throw new IllegalArgumentException("Unable to create group, the address is outside the range allocated to the provisioner");
        }
        return insertGroup(group);
    }

    public final boolean insertGroup(@NonNull Group group) {
        if (!isGroupExist(group)) {
            this.groups.add(group);
            return true;
        }
        throw new IllegalArgumentException("Group already exists");
    }

    @Nullable
    public Group getGroup(int i) {
        for (Group group : this.groups) {
            if (i == group.getAddress()) {
                return group;
            }
        }
        return null;
    }

    public boolean isGroupExist(@NonNull Group group) {
        Iterator<Group> it = this.groups.iterator();
        while (it.hasNext()) {
            if (group.getAddress() == it.next().getAddress()) {
                return true;
            }
        }
        return false;
    }

    public void setLastSelected(boolean z) {
        this.lastSelected = z;
    }

    public List<NetworkKey> getNetKeys() {
        return Collections.unmodifiableList(this.netKeys);
    }

    public NetworkKey getPrimaryNetworkKey() {
        for (NetworkKey networkKey : this.netKeys) {
            if (MeshParserUtils.bytesToHex(networkKey.key, false).equalsIgnoreCase(this.currentNetworkKey)) {
                return networkKey;
            }
        }
        for (NetworkKey networkKey2 : this.netKeys) {
            if (networkKey2.getKeyIndex() == 0) {
                return networkKey2;
            }
        }
        return null;
    }

    public List<ApplicationKey> getAppKeys() {
        return Collections.unmodifiableList(this.appKeys);
    }

    public int getProvisioningFlags() {
        NetworkKey primaryNetworkKey = getPrimaryNetworkKey();
        if (primaryNetworkKey == null) {
            return 0;
        }
        int i = primaryNetworkKey.getPhase() == 2 ? 1 : 0;
        return this.ivIndex.isIvUpdateActive() ? i | 2 : i;
    }

    public UUID getLabelUuid(int i) throws IllegalArgumentException {
        if (!MeshAddress.isValidVirtualAddress(i)) {
            throw new IllegalArgumentException("Address type must be a virtual address ");
        }
        Iterator<ProvisionedMeshNode> it = this.nodes.iterator();
        while (it.hasNext()) {
            Iterator<Map.Entry<Integer, Element>> it2 = it.next().getElements().entrySet().iterator();
            while (it2.hasNext()) {
                Iterator<Map.Entry<Integer, MeshModel>> it3 = it2.next().getValue().getMeshModels().entrySet().iterator();
                while (it3.hasNext()) {
                    MeshModel value = it3.next().getValue();
                    if (value != null) {
                        if (value.getPublicationSettings() != null && value.getPublicationSettings().getLabelUUID() != null && i == MeshAddress.generateVirtualAddress(value.getPublicationSettings().getLabelUUID()).intValue()) {
                            return value.getPublicationSettings().getLabelUUID();
                        }
                        UUID labelUUID = value.getLabelUUID(i);
                        if (labelUUID != null) {
                            return labelUUID;
                        }
                    }
                }
            }
        }
        return null;
    }

    public void importProvisionedMeshNode(List<ProvisionedMeshNode> list, List<ProvisionedMeshNode> list2) {
        if (!list.isEmpty()) {
            this.nodes.addAll(list);
        }
        for (ProvisionedMeshNode provisionedMeshNode : list2) {
            Iterator<ProvisionedMeshNode> it = this.nodes.iterator();
            while (true) {
                if (it.hasNext()) {
                    ProvisionedMeshNode next = it.next();
                    if (next.getUuid().equalsIgnoreCase(provisionedMeshNode.getUuid())) {
                        next.setMeshUuid(provisionedMeshNode.getMeshUuid());
                        next.setUnicastAddress(provisionedMeshNode.getUnicastAddress());
                        next.setDeviceKey(provisionedMeshNode.getDeviceKey());
                        next.setElements(provisionedMeshNode.getElements());
                        next.setAddedNetKeys(provisionedMeshNode.getAddedNetKeys());
                        next.setAddedAppKeys(provisionedMeshNode.getAddedAppKeys());
                        break;
                    }
                }
            }
        }
    }

    public void setCurrentNetworkKey(String str) {
        this.currentNetworkKey = str;
    }
}

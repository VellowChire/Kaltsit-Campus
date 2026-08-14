package com.mxchip.sdk.nordicmesh;

import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.logger.MeshLogger;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import com.mxchip.sdk.nordicmesh.utils.ProxyFilter;
import com.mxchip.sdk.nordicmesh.utils.SecureUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseMeshNetwork {
    public boolean lastSelected;
    public MeshNetworkCallbacks mCallbacks;

    @NonNull
    public final String meshUUID;
    public ProxyFilter proxyFilter;
    public final String TAG = "BaseMeshNetwork";
    public final Comparator<ApplicationKey> appKeyComparator = new Comparator() { // from class: com.mxchip.sdk.nordicmesh.BaseMeshNetwork$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return BaseMeshNetwork.lambda$new$0((ApplicationKey) obj, (ApplicationKey) obj2);
        }
    };
    public final Comparator<NetworkKey> netKeyComparator = new Comparator() { // from class: com.mxchip.sdk.nordicmesh.BaseMeshNetwork$$ExternalSyntheticLambda1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return BaseMeshNetwork.lambda$new$1((NetworkKey) obj, (NetworkKey) obj2);
        }
    };
    public String schema = "http://json-schema.org/draft-04/schema#";

    /* JADX INFO: renamed from: id */
    public String f62196id = "http://www.bluetooth.com/specifications/assigned-numbers/mesh-profile/cdb-schema.json#";
    public String version = "1.0.0";
    public String meshName = "nRF Mesh Network";
    public long timestamp = System.currentTimeMillis();
    public boolean partial = false;

    @NonNull
    public IvIndex ivIndex = new IvIndex(0, false, null);
    public List<NetworkKey> netKeys = new CopyOnWriteArrayList();
    public List<ApplicationKey> appKeys = new CopyOnWriteArrayList();
    public List<Provisioner> provisioners = new CopyOnWriteArrayList();
    public List<ProvisionedMeshNode> nodes = new CopyOnWriteArrayList();
    public List<Group> groups = new ArrayList();

    @NonNull
    public Map<Integer, List<Integer>> networkExclusions = new HashMap();
    public int unicastAddress = 1;
    public SparseIntArray sequenceNumbers = new SparseIntArray();
    public final Comparator<ProvisionedMeshNode> nodeComparator = new Comparator() { // from class: com.mxchip.sdk.nordicmesh.BaseMeshNetwork$$ExternalSyntheticLambda2
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return BaseMeshNetwork.lambda$new$2((ProvisionedMeshNode) obj, (ProvisionedMeshNode) obj2);
        }
    };
    public final Comparator<Group> groupComparator = new Comparator() { // from class: com.mxchip.sdk.nordicmesh.BaseMeshNetwork$$ExternalSyntheticLambda3
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return BaseMeshNetwork.lambda$new$3((Group) obj, (Group) obj2);
        }
    };
    public final Comparator<AllocatedUnicastRange> unicastRangeComparator = new Comparator() { // from class: com.mxchip.sdk.nordicmesh.BaseMeshNetwork$$ExternalSyntheticLambda4
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return BaseMeshNetwork.lambda$new$4((AllocatedUnicastRange) obj, (AllocatedUnicastRange) obj2);
        }
    };
    public final Comparator<AllocatedGroupRange> groupRangeComparator = new Comparator() { // from class: com.mxchip.sdk.nordicmesh.BaseMeshNetwork$$ExternalSyntheticLambda5
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return BaseMeshNetwork.lambda$new$5((AllocatedGroupRange) obj, (AllocatedGroupRange) obj2);
        }
    };

    public final void excludeNode(@NonNull ProvisionedMeshNode provisionedMeshNode) {
    }

    public static /* synthetic */ int lambda$new$0(ApplicationKey applicationKey, ApplicationKey applicationKey2) {
        return Integer.compare(applicationKey.getKeyIndex(), applicationKey2.getKeyIndex());
    }

    public static /* synthetic */ int lambda$new$1(NetworkKey networkKey, NetworkKey networkKey2) {
        return Integer.compare(networkKey.getKeyIndex(), networkKey2.getKeyIndex());
    }

    public static /* synthetic */ int lambda$new$2(ProvisionedMeshNode provisionedMeshNode, ProvisionedMeshNode provisionedMeshNode2) {
        return Integer.compare(provisionedMeshNode.getUnicastAddress(), provisionedMeshNode2.getUnicastAddress());
    }

    public static /* synthetic */ int lambda$new$3(Group group, Group group2) {
        return Integer.compare(group.getAddress(), group2.getAddress());
    }

    public static /* synthetic */ int lambda$new$4(AllocatedUnicastRange allocatedUnicastRange, AllocatedUnicastRange allocatedUnicastRange2) {
        return Integer.compare(allocatedUnicastRange.getLowAddress(), allocatedUnicastRange2.getLowAddress());
    }

    public static /* synthetic */ int lambda$new$5(AllocatedGroupRange allocatedGroupRange, AllocatedGroupRange allocatedGroupRange2) {
        return Integer.compare(allocatedGroupRange.getLowAddress(), allocatedGroupRange2.getLowAddress());
    }

    public BaseMeshNetwork(@NonNull String str) {
        this.meshUUID = str;
    }

    public boolean isNetKeyExists(@NonNull byte[] bArr) {
        for (int i = 0; i < this.netKeys.size(); i++) {
            if (Arrays.equals(bArr, this.netKeys.get(i).getKey())) {
                return true;
            }
        }
        return false;
    }

    public NetworkKey createNetworkKey(byte[] bArr) {
        NetworkKey networkKey = new NetworkKey(getAvailableNetKeyIndex(), bArr);
        networkKey.setMeshUuid(this.meshUUID);
        return networkKey;
    }

    public boolean addNetKey(@NonNull NetworkKey networkKey) {
        if (isNetKeyExists(networkKey.getKey())) {
            throw new IllegalArgumentException("Net key already exists, check the contents of the key!");
        }
        networkKey.setMeshUuid(this.meshUUID);
        this.netKeys.add(networkKey);
        return true;
    }

    public final int getAvailableNetKeyIndex() {
        if (this.netKeys.isEmpty()) {
            return 0;
        }
        Collections.sort(this.netKeys, this.netKeyComparator);
        return this.netKeys.get(this.netKeys.size() - 1).getKeyIndex() + 1;
    }

    public NetworkKey getNetKey(int i) {
        for (NetworkKey networkKey : this.netKeys) {
            if (i == networkKey.getKeyIndex()) {
                try {
                    return networkKey.mo87144clone();
                } catch (CloneNotSupportedException e) {
                    MeshLogger.error("BaseMeshNetwork", "Error while cloning key: " + e.getMessage());
                }
            }
        }
        return null;
    }

    public ApplicationKey createAppKey() throws IllegalArgumentException {
        if (this.netKeys.isEmpty()) {
            throw new IllegalStateException("Cannot create an App Key without a Network key. Consider creating a network key first");
        }
        ApplicationKey applicationKey = new ApplicationKey(getAvailableAppKeyIndex(), MeshParserUtils.toByteArray(SecureUtils.generateRandomApplicationKey()));
        applicationKey.setMeshUuid(this.meshUUID);
        return applicationKey;
    }

    public ApplicationKey createAppKey(byte[] bArr) throws IllegalArgumentException {
        if (this.netKeys.isEmpty()) {
            throw new IllegalStateException("Cannot create an App Key without a Network key. Consider creating a network key first");
        }
        ApplicationKey applicationKey = new ApplicationKey(getAvailableAppKeyIndex(), bArr);
        applicationKey.setMeshUuid(this.meshUUID);
        return applicationKey;
    }

    public boolean addAppKey(@NonNull ApplicationKey applicationKey) {
        if (this.netKeys.isEmpty()) {
            throw new IllegalStateException("Cannot create an App Key without a Network key. Consider creating a network key first");
        }
        if (isAppKeyExists(applicationKey.getKey())) {
            throw new IllegalArgumentException("App key already exists, check the contents of the key!");
        }
        applicationKey.setMeshUuid(this.meshUUID);
        this.appKeys.add(applicationKey);
        return true;
    }

    public final int getAvailableAppKeyIndex() {
        if (this.appKeys.isEmpty()) {
            return 0;
        }
        this.appKeys.sort(this.appKeyComparator);
        return this.appKeys.get(this.appKeys.size() - 1).getKeyIndex() + 1;
    }

    public ApplicationKey getAppKey(int i) {
        for (ApplicationKey applicationKey : this.appKeys) {
            if (i == applicationKey.getKeyIndex()) {
                try {
                    return applicationKey.mo87144clone();
                } catch (CloneNotSupportedException e) {
                    MeshLogger.error("BaseMeshNetwork", "Error while cloning key: " + e.getMessage());
                }
            }
        }
        return null;
    }

    public List<ApplicationKey> getAppKeys(int i) {
        ArrayList arrayList = new ArrayList();
        for (ApplicationKey applicationKey : this.appKeys) {
            if (applicationKey.getBoundNetKeyIndex() == i) {
                arrayList.add(applicationKey);
            }
        }
        return arrayList;
    }

    public boolean isAppKeyExists(@NonNull byte[] bArr) {
        for (int i = 0; i < this.appKeys.size(); i++) {
            if (Arrays.equals(this.appKeys.get(i).getKey(), bArr)) {
                return true;
            }
        }
        return false;
    }

    public final boolean isAddressInUse(@Nullable Integer num) {
        if (num == null) {
            return false;
        }
        Iterator<ProvisionedMeshNode> it = this.nodes.iterator();
        while (it.hasNext()) {
            if (num.intValue() == it.next().getUnicastAddress()) {
                return true;
            }
        }
        return false;
    }

    public int getGlobalTtl() {
        return getSelectedProvisioner().getGlobalTtl();
    }

    public List<Provisioner> getProvisioners() {
        return Collections.unmodifiableList(this.provisioners);
    }

    public Provisioner createProvisioner(@NonNull String str, @NonNull AllocatedUnicastRange allocatedUnicastRange, @NonNull AllocatedGroupRange allocatedGroupRange) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.add(allocatedUnicastRange);
        arrayList2.add(allocatedGroupRange);
        Provisioner provisioner = new Provisioner(UUID.randomUUID().toString(), arrayList, arrayList2, this.meshUUID);
        provisioner.setProvisionerName(str);
        return provisioner;
    }

    public boolean addProvisioner(@NonNull Provisioner provisioner) throws IllegalArgumentException {
        if (provisioner.allocatedUnicastRanges.isEmpty() && provisioner.getProvisionerAddress() != null) {
            throw new IllegalArgumentException("Provisioner has no allocated unicast range assigned.");
        }
        for (Provisioner provisioner2 : this.provisioners) {
            if (provisioner.hasOverlappingUnicastRanges(provisioner2.getAllocatedUnicastRanges()) || provisioner.hasOverlappingGroupRanges(provisioner2.getAllocatedGroupRanges())) {
                throw new IllegalArgumentException("Provisioner ranges overlap.");
            }
        }
        if (!provisioner.isAddressWithinAllocatedRange(provisioner.getProvisionerAddress())) {
            throw new IllegalArgumentException("Unicast address assigned to a provisioner must be within an allocated unicast address range.");
        }
        if (isAddressInUse(provisioner.getProvisionerAddress())) {
            throw new IllegalArgumentException("Unicast address is in use by another node.");
        }
        if (provisioner.isNodeAddressInUse(this.nodes)) {
            throw new IllegalArgumentException("Unicast address is already in use.");
        }
        if (isProvisionerUuidInUse(provisioner.getProvisionerUuid())) {
            throw new IllegalArgumentException("Provisioner uuid already in use.");
        }
        provisioner.assignProvisionerAddress(provisioner.getProvisionerAddress());
        this.provisioners.add(provisioner);
        if (provisioner.isLastSelected()) {
            selectProvisioner(provisioner);
        }
        if (provisioner.getProvisionerAddress() == null) {
            return true;
        }
        this.nodes.add(new ProvisionedMeshNode(provisioner, this.netKeys, this.appKeys));
        return true;
    }

    public void selectProvisioner(Provisioner provisioner) {
        provisioner.setLastSelected(true);
        for (Provisioner provisioner2 : this.provisioners) {
            if (!provisioner2.getProvisionerUuid().equalsIgnoreCase(provisioner.getProvisionerUuid())) {
                provisioner2.setLastSelected(false);
            }
        }
    }

    public boolean isProvisionerSelected() {
        if (this.provisioners.size() == 1) {
            if (!this.provisioners.get(0).isLastSelected()) {
                selectProvisioner(this.provisioners.get(0));
            }
            return true;
        }
        Iterator<Provisioner> it = this.provisioners.iterator();
        while (it.hasNext()) {
            if (it.next().isLastSelected()) {
                return true;
            }
        }
        return false;
    }

    public Provisioner getSelectedProvisioner() {
        for (Provisioner provisioner : this.provisioners) {
            if (provisioner.isLastSelected()) {
                return provisioner;
            }
        }
        return null;
    }

    public boolean isProvisionerUuidInUse(@NonNull String str) {
        Iterator<Provisioner> it = this.provisioners.iterator();
        while (it.hasNext()) {
            if (it.next().getProvisionerUuid().equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public List<ProvisionedMeshNode> getNodes() {
        return Collections.unmodifiableList(this.nodes);
    }

    public ProvisionedMeshNode getNode(Integer num) {
        if (num == null) {
            return null;
        }
        for (ProvisionedMeshNode provisionedMeshNode : this.nodes) {
            if (provisionedMeshNode.hasUnicastAddress(num.intValue())) {
                return provisionedMeshNode;
            }
        }
        return null;
    }

    public ProvisionedMeshNode getNode(String str) {
        for (ProvisionedMeshNode provisionedMeshNode : this.nodes) {
            if (provisionedMeshNode.getUuid().equalsIgnoreCase(str)) {
                return provisionedMeshNode;
            }
        }
        return null;
    }

    public boolean deleteNode(@NonNull ProvisionedMeshNode provisionedMeshNode) {
        Provisioner next;
        Iterator<Provisioner> it = this.provisioners.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.getProvisionerUuid().equalsIgnoreCase(provisionedMeshNode.getUuid())) {
                break;
            }
        }
        return removeProvisionerAndNode(provisionedMeshNode, next);
    }

    public final boolean removeProvisionerAndNode(@Nullable ProvisionedMeshNode provisionedMeshNode, @Nullable Provisioner provisioner) {
        if (provisioner != null && this.provisioners.remove(provisioner)) {
            if (provisionedMeshNode != null) {
                excludeNode(provisionedMeshNode);
                if (this.nodes.remove(provisionedMeshNode)) {
                    notifyNodeDeleted(provisionedMeshNode);
                }
            }
            notifyNetworkUpdated();
            return true;
        }
        if (provisionedMeshNode == null || !this.nodes.remove(provisionedMeshNode)) {
            return false;
        }
        excludeNode(provisionedMeshNode);
        if (provisioner != null) {
            this.provisioners.remove(provisioner);
        } else {
            notifyNodeDeleted(provisionedMeshNode);
        }
        notifyNetworkUpdated();
        return true;
    }

    public SparseIntArray getSequenceNumbers() {
        return this.sequenceNumbers.clone();
    }

    public void loadSequenceNumbers() {
        for (ProvisionedMeshNode provisionedMeshNode : this.nodes) {
            this.sequenceNumbers.put(provisionedMeshNode.getUnicastAddress(), provisionedMeshNode.getSequenceNumber());
        }
    }

    @Nullable
    public ProxyFilter getProxyFilter() {
        return this.proxyFilter;
    }

    public void setProxyFilter(@Nullable ProxyFilter proxyFilter) {
        this.proxyFilter = proxyFilter;
    }

    public final void notifyNetworkUpdated() {
        MeshNetworkCallbacks meshNetworkCallbacks = this.mCallbacks;
        if (meshNetworkCallbacks != null) {
            meshNetworkCallbacks.onMeshNetworkUpdated();
        }
    }

    public final void notifyNodeDeleted(@NonNull ProvisionedMeshNode provisionedMeshNode) {
        MeshNetworkCallbacks meshNetworkCallbacks = this.mCallbacks;
        if (meshNetworkCallbacks != null) {
            meshNetworkCallbacks.onNodeDeleted(provisionedMeshNode);
        }
    }
}

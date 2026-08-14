package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.transport.ProvisionedMeshNode;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import com.mxchip.sdk.nordicmesh.utils.MeshParserUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class Provisioner implements Parcelable, Cloneable {
    public static final Parcelable.Creator<Provisioner> CREATOR = new Parcelable.Creator<Provisioner>() { // from class: com.mxchip.sdk.nordicmesh.Provisioner.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Provisioner createFromParcel(Parcel parcel) {
            return new Provisioner(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Provisioner[] newArray(int i) {
            return new Provisioner[i];
        }
    };
    private final Comparator<AddressRange> addressRangeComparator;

    @NonNull
    List<AllocatedGroupRange> allocatedGroupRanges;

    @NonNull
    List<AllocatedUnicastRange> allocatedUnicastRanges;
    private int globalTtl;
    private boolean lastSelected;

    @NonNull
    private String meshUuid;
    private Integer provisionerAddress;
    private String provisionerName;

    @NonNull
    private String provisionerUuid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$new$0(AddressRange addressRange, AddressRange addressRange2) {
        return Integer.compare(addressRange.getLowAddress(), addressRange2.getLowAddress());
    }

    public Provisioner(@NonNull String str, @NonNull List<AllocatedUnicastRange> list, @NonNull List<AllocatedGroupRange> list2, @NonNull String str2) {
        this.provisionerName = "nRF Mesh Provisioner";
        this.allocatedUnicastRanges = new ArrayList();
        this.allocatedGroupRanges = new ArrayList();
        this.provisionerAddress = null;
        this.globalTtl = 4;
        this.addressRangeComparator = new Comparator() { // from class: com.mxchip.sdk.nordicmesh.Provisioner$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Provisioner.lambda$new$0((AddressRange) obj, (AddressRange) obj2);
            }
        };
        this.provisionerUuid = str.toUpperCase(Locale.US);
        this.allocatedUnicastRanges = list;
        this.allocatedGroupRanges = list2;
        this.meshUuid = str2;
    }

    public Provisioner(Parcel parcel) {
        this.provisionerName = "nRF Mesh Provisioner";
        this.allocatedUnicastRanges = new ArrayList();
        this.allocatedGroupRanges = new ArrayList();
        this.provisionerAddress = null;
        this.globalTtl = 4;
        this.addressRangeComparator = new Comparator() { // from class: com.mxchip.sdk.nordicmesh.Provisioner$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Provisioner.lambda$new$0((AddressRange) obj, (AddressRange) obj2);
            }
        };
        this.meshUuid = parcel.readString();
        this.provisionerUuid = parcel.readString();
        this.provisionerName = parcel.readString();
        parcel.readTypedList(this.allocatedUnicastRanges, AllocatedUnicastRange.CREATOR);
        parcel.readTypedList(this.allocatedGroupRanges, AllocatedGroupRange.CREATOR);
        this.provisionerAddress = Integer.valueOf(parcel.readInt());
        this.globalTtl = parcel.readInt();
        this.lastSelected = parcel.readByte() != 0;
    }

    @NonNull
    public String getMeshUuid() {
        return this.meshUuid;
    }

    public void setMeshUuid(@NonNull String str) {
        this.meshUuid = str;
    }

    public String getProvisionerName() {
        return this.provisionerName;
    }

    public void setProvisionerName(@NonNull String str) throws IllegalArgumentException {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.provisionerName = str;
    }

    @NonNull
    public String getProvisionerUuid() {
        return this.provisionerUuid;
    }

    public void setProvisionerUuid(@NonNull String str) {
        this.provisionerUuid = str;
    }

    public List<AllocatedGroupRange> getAllocatedGroupRanges() {
        return Collections.unmodifiableList(this.allocatedGroupRanges);
    }

    public void setAllocatedGroupRanges(@NonNull List<AllocatedGroupRange> list) {
        this.allocatedGroupRanges = list;
    }

    public List<AllocatedUnicastRange> getAllocatedUnicastRanges() {
        return Collections.unmodifiableList(this.allocatedUnicastRanges);
    }

    public void setAllocatedUnicastRanges(@NonNull List<AllocatedUnicastRange> list) {
        this.allocatedUnicastRanges = list;
    }

    @Nullable
    public Integer getProvisionerAddress() {
        return this.provisionerAddress;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setProvisionerAddress(@Nullable Integer num) throws IllegalArgumentException {
        if (num != null && !MeshAddress.isValidUnicastAddress(num.intValue())) {
            throw new IllegalArgumentException("Unicast address must range between 0x0001 to 0x7FFF.");
        }
        this.provisionerAddress = num;
    }

    public boolean assignProvisionerAddress(@Nullable Integer num) throws IllegalArgumentException {
        if (num != null && !MeshAddress.isValidUnicastAddress(num.intValue())) {
            throw new IllegalArgumentException("Unicast address must range between 0x0001 to 0x7FFF.");
        }
        if (isAddressWithinAllocatedRange(num)) {
            this.provisionerAddress = num;
            return true;
        }
        throw new IllegalArgumentException("Address must be within the allocated address range.");
    }

    public int getGlobalTtl() {
        return this.globalTtl;
    }

    public boolean supportsConfiguration() {
        return this.provisionerAddress != null;
    }

    public void setGlobalTtl(int i) throws IllegalArgumentException {
        if (!MeshParserUtils.isValidTtl(i)) {
            throw new IllegalArgumentException("Invalid ttl, ttl must range from 0 - 127");
        }
        this.globalTtl = i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean isLastSelected() {
        return this.lastSelected;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setLastSelected(boolean z) {
        this.lastSelected = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.meshUuid);
        parcel.writeString(this.provisionerUuid);
        parcel.writeString(this.provisionerName);
        parcel.writeTypedList(this.allocatedUnicastRanges);
        parcel.writeTypedList(this.allocatedGroupRanges);
        parcel.writeInt(this.provisionerAddress.intValue());
        parcel.writeInt(this.globalTtl);
        parcel.writeByte(this.lastSelected ? (byte) 1 : (byte) 0);
    }

    public boolean addRange(@NonNull Range range) {
        if (range instanceof AllocatedUnicastRange) {
            this.allocatedUnicastRanges.add((AllocatedUnicastRange) range);
            ArrayList arrayList = new ArrayList(this.allocatedUnicastRanges);
            Collections.sort(arrayList, this.addressRangeComparator);
            this.allocatedUnicastRanges.clear();
            this.allocatedUnicastRanges.addAll(Range.mergeUnicastRanges(arrayList));
            return true;
        }
        if (!(range instanceof AllocatedGroupRange)) {
            return false;
        }
        this.allocatedGroupRanges.add((AllocatedGroupRange) range);
        ArrayList arrayList2 = new ArrayList(this.allocatedGroupRanges);
        Collections.sort(arrayList2, this.addressRangeComparator);
        this.allocatedGroupRanges.clear();
        this.allocatedGroupRanges.addAll(Range.mergeGroupRanges(arrayList2));
        return true;
    }

    public boolean updateRange(@NonNull Range range, @NonNull Range range2) {
        int iIndexOf;
        if (range instanceof AllocatedUnicastRange) {
            int iIndexOf2 = this.allocatedUnicastRanges.indexOf((AllocatedUnicastRange) range);
            if (iIndexOf2 <= -1) {
                return false;
            }
            this.allocatedUnicastRanges.get(iIndexOf2);
            this.allocatedUnicastRanges.set(iIndexOf2, (AllocatedUnicastRange) range2);
            ArrayList arrayList = new ArrayList(this.allocatedUnicastRanges);
            Collections.sort(arrayList, this.addressRangeComparator);
            this.allocatedUnicastRanges.clear();
            this.allocatedUnicastRanges.addAll(Range.mergeUnicastRanges(arrayList));
            return true;
        }
        if (!(range instanceof AllocatedGroupRange) || (iIndexOf = this.allocatedGroupRanges.indexOf((AllocatedGroupRange) range)) <= -1) {
            return false;
        }
        this.allocatedGroupRanges.get(iIndexOf);
        this.allocatedGroupRanges.set(iIndexOf, (AllocatedGroupRange) range2);
        ArrayList arrayList2 = new ArrayList(this.allocatedGroupRanges);
        Collections.sort(arrayList2, this.addressRangeComparator);
        this.allocatedGroupRanges.clear();
        this.allocatedGroupRanges.addAll(Range.mergeGroupRanges(arrayList2));
        return true;
    }

    public boolean removeRange(@NonNull Range range) {
        if (range instanceof AllocatedUnicastRange) {
            return this.allocatedUnicastRanges.remove(range);
        }
        if (range instanceof AllocatedGroupRange) {
            return this.allocatedGroupRanges.remove(range);
        }
        return false;
    }

    public boolean isAddressWithinAllocatedRange(Integer num) throws IllegalArgumentException {
        if (num == null) {
            return true;
        }
        if (!MeshAddress.isValidUnicastAddress(num.intValue())) {
            throw new IllegalArgumentException("Unicast address must range from 0x0001 - 0x7FFF");
        }
        for (AllocatedUnicastRange allocatedUnicastRange : this.allocatedUnicastRanges) {
            if (num.intValue() >= allocatedUnicastRange.getLowAddress() && num.intValue() <= allocatedUnicastRange.getHighAddress()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasOverlappingUnicastRanges(@NonNull List<AllocatedUnicastRange> list) {
        for (AllocatedUnicastRange allocatedUnicastRange : this.allocatedUnicastRanges) {
            Iterator<AllocatedUnicastRange> it = list.iterator();
            while (it.hasNext()) {
                if (allocatedUnicastRange.overlaps(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean hasOverlappingGroupRanges(@NonNull List<AllocatedGroupRange> list) {
        for (AllocatedGroupRange allocatedGroupRange : this.allocatedGroupRanges) {
            Iterator<AllocatedGroupRange> it = list.iterator();
            while (it.hasNext()) {
                if (allocatedGroupRange.overlaps(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isNodeAddressInUse(@NonNull List<ProvisionedMeshNode> list) {
        if (this.provisionerAddress == null) {
            return false;
        }
        for (ProvisionedMeshNode provisionedMeshNode : list) {
            if (!provisionedMeshNode.getUuid().equalsIgnoreCase(this.provisionerUuid) && provisionedMeshNode.getUnicastAddress() == this.provisionerAddress.intValue()) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Provisioner provisioner = (Provisioner) obj;
        if (this.globalTtl != provisioner.globalTtl || this.lastSelected != provisioner.lastSelected || !this.meshUuid.equals(provisioner.meshUuid) || !this.provisionerUuid.equals(provisioner.provisionerUuid) || !this.provisionerName.equals(provisioner.provisionerName) || !this.allocatedUnicastRanges.equals(provisioner.allocatedUnicastRanges) || !this.allocatedGroupRanges.equals(provisioner.allocatedGroupRanges)) {
            return false;
        }
        Integer num2 = this.provisionerAddress;
        if (num2 == null || (num = provisioner.provisionerAddress) == null) {
            return true;
        }
        return num2.equals(num);
    }

    public int hashCode() {
        return (((((((((((((this.meshUuid.hashCode() * 31) + this.provisionerUuid.hashCode()) * 31) + this.provisionerName.hashCode()) * 31) + this.allocatedUnicastRanges.hashCode()) * 31) + this.allocatedGroupRanges.hashCode()) * 31) + this.provisionerAddress.hashCode()) * 31) + this.globalTtl) * 31) + (this.lastSelected ? 1 : 0);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Provisioner m87150clone() throws CloneNotSupportedException {
        return (Provisioner) super.clone();
    }
}

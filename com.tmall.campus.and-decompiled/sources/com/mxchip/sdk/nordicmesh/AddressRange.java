package com.mxchip.sdk.nordicmesh;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AddressRange extends Range {
    int highAddress;
    int lowAddress;

    public abstract int getHighAddress();

    public abstract int getLowAddress();

    @Override // com.mxchip.sdk.nordicmesh.Range
    public int range() {
        return this.highAddress - this.lowAddress;
    }

    @Override // com.mxchip.sdk.nordicmesh.Range
    public boolean overlaps(@NonNull Range range) {
        if (!(range instanceof AddressRange)) {
            return false;
        }
        AddressRange addressRange = (AddressRange) range;
        return overlaps(this.lowAddress, this.highAddress, addressRange.getLowAddress(), addressRange.getHighAddress());
    }

    @NonNull
    public static List<AllocatedGroupRange> minus(@NonNull List<AllocatedGroupRange> list, @NonNull AllocatedGroupRange allocatedGroupRange) {
        List<AllocatedGroupRange> arrayList = new ArrayList<>();
        Iterator<AllocatedGroupRange> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().minus(allocatedGroupRange));
            arrayList = Range.mergeGroupRanges(arrayList);
        }
        return arrayList;
    }

    public List<AllocatedGroupRange> minus(AllocatedGroupRange allocatedGroupRange) {
        ArrayList arrayList = new ArrayList();
        if (allocatedGroupRange.lowAddress > this.lowAddress) {
            arrayList.add(new AllocatedGroupRange(this.lowAddress, Math.min(this.highAddress, allocatedGroupRange.lowAddress - 1)));
        }
        if (allocatedGroupRange.highAddress < this.highAddress) {
            arrayList.add(new AllocatedGroupRange(Math.max(allocatedGroupRange.highAddress + 1, this.lowAddress), this.highAddress));
        }
        return arrayList;
    }

    @NonNull
    public static List<AllocatedUnicastRange> minus(@NonNull List<AllocatedUnicastRange> list, @NonNull AllocatedUnicastRange allocatedUnicastRange) {
        List<AllocatedUnicastRange> arrayList = new ArrayList<>();
        Iterator<AllocatedUnicastRange> it = list.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().minus(allocatedUnicastRange));
            arrayList = Range.mergeUnicastRanges(arrayList);
        }
        return arrayList;
    }

    public List<AllocatedUnicastRange> minus(AllocatedUnicastRange allocatedUnicastRange) {
        ArrayList arrayList = new ArrayList();
        if (allocatedUnicastRange.lowAddress > this.lowAddress) {
            arrayList.add(new AllocatedUnicastRange(this.lowAddress, Math.min(this.highAddress, allocatedUnicastRange.lowAddress - 1)));
        }
        if (allocatedUnicastRange.highAddress < this.highAddress) {
            arrayList.add(new AllocatedUnicastRange(Math.max(allocatedUnicastRange.highAddress + 1, this.lowAddress), this.highAddress));
        }
        return arrayList;
    }

    public Boolean isInRange(int i) {
        return Boolean.valueOf(i >= this.lowAddress && i <= this.highAddress);
    }

    public static Boolean isAddressInAnyRanges(List<? extends AddressRange> list, int i) {
        Iterator<? extends AddressRange> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isInRange(i).booleanValue()) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    @Override // com.mxchip.sdk.nordicmesh.Range
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        AddressRange addressRange = (AddressRange) obj;
        return this.lowAddress == addressRange.lowAddress && this.highAddress == addressRange.highAddress;
    }

    @Override // com.mxchip.sdk.nordicmesh.Range
    public int hashCode() {
        return (this.lowAddress * 31) + this.highAddress;
    }
}

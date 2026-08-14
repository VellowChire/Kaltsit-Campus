package com.mxchip.sdk.nordicmesh;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public class Group implements Parcelable {
    public static final Parcelable.Creator<Group> CREATOR = new Parcelable.Creator<Group>() { // from class: com.mxchip.sdk.nordicmesh.Group.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Group createFromParcel(Parcel parcel) {
            return new Group(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Group[] newArray(int i) {
            return new Group[i];
        }
    };
    private int address;
    private UUID addressLabel;

    /* JADX INFO: renamed from: id */
    public int f62197id;
    private String meshUuid;
    private String name;
    private int parentAddress;
    private UUID parentAddressLabel;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Group(int i, int i2, @Nullable UUID uuid, int i3, @Nullable UUID uuid2, @NonNull String str) throws IllegalArgumentException {
        this(i2, uuid, i3, uuid2, str);
        this.f62197id = i;
    }

    public Group(int i, @NonNull String str) throws IllegalArgumentException {
        this(i, null, 0, null, str);
    }

    public Group(int i, int i2, @NonNull String str) throws IllegalArgumentException {
        this(i, null, i2, null, str);
    }

    public Group(int i, @NonNull UUID uuid, @NonNull String str) throws IllegalArgumentException {
        this(i, null, 0, uuid, str);
    }

    public Group(@NonNull UUID uuid, int i, @NonNull String str) throws IllegalArgumentException {
        this(0, uuid, i, null, str);
    }

    public Group(@NonNull UUID uuid, @Nullable UUID uuid2, @NonNull String str) throws IllegalArgumentException {
        this(0, uuid, 0, uuid2, str);
    }

    private Group(int i, @Nullable UUID uuid, int i2, @Nullable UUID uuid2, @NonNull String str) throws IllegalArgumentException {
        this.f62197id = 0;
        this.name = "Mesh Group";
        if (!MeshAddress.isValidUnassignedAddress(i) && MeshAddress.isValidUnassignedAddress(i2) && i == i2) {
            throw new IllegalArgumentException("The value of the parentAddress property shall not be equal to the value of the address property");
        }
        if (uuid == null) {
            if (MeshAddress.isValidVirtualAddress(i)) {
                throw new IllegalArgumentException("Please provide a Label UUID when creating groups using virtual addresses");
            }
            if (!MeshAddress.isValidGroupAddress(i)) {
                throw new IllegalArgumentException("Address of the group must be a valid group address or a virtual address");
            }
            this.address = i;
            generateParentAddressLabel(uuid2, i2);
        } else {
            this.addressLabel = uuid;
            this.address = MeshAddress.generateVirtualAddress(uuid).intValue();
            generateParentAddressLabel(uuid2, i2);
        }
        this.meshUuid = str;
    }

    private void generateParentAddressLabel(@Nullable UUID uuid, int i) throws IllegalArgumentException {
        this.parentAddressLabel = uuid;
        if (uuid == null) {
            if (MeshAddress.isValidVirtualAddress(i)) {
                throw new IllegalArgumentException("Please provide a Label UUID for the parent address of this group");
            }
            if (!MeshAddress.isValidGroupAddress(i) && !MeshAddress.isValidUnassignedAddress(i)) {
                throw new IllegalArgumentException("parentAddress value must be a group address, virtual address or an unassigned address");
            }
            this.parentAddress = i;
            return;
        }
        this.parentAddress = MeshAddress.generateVirtualAddress(uuid).intValue();
    }

    public Group(Parcel parcel) {
        this.f62197id = 0;
        this.name = "Mesh Group";
        this.f62197id = parcel.readInt();
        this.name = parcel.readString();
        int i = parcel.readInt();
        this.address = i;
        this.addressLabel = readVirtualLabelFromParcelable(parcel, i);
        int i2 = parcel.readInt();
        this.parentAddress = i2;
        this.parentAddressLabel = readVirtualLabelFromParcelable(parcel, i2);
        this.meshUuid = parcel.readString();
    }

    private UUID readVirtualLabelFromParcelable(Parcel parcel, int i) {
        ParcelUuid parcelUuid;
        if (!MeshAddress.isValidVirtualAddress(i) || (parcelUuid = (ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader())) == null) {
            return null;
        }
        return parcelUuid.getUuid();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f62197id);
        parcel.writeString(this.name);
        parcel.writeInt(this.address);
        writeVirtualLabelToParcel(parcel, i, this.address, this.addressLabel);
        parcel.writeInt(this.parentAddress);
        writeVirtualLabelToParcel(parcel, i, this.parentAddress, this.parentAddressLabel);
        parcel.writeString(this.meshUuid);
    }

    private void writeVirtualLabelToParcel(Parcel parcel, int i, int i2, UUID uuid) {
        if (MeshAddress.isValidVirtualAddress(i2)) {
            parcel.writeParcelable(new ParcelUuid(uuid), i);
        }
    }

    public String getMeshUuid() {
        return this.meshUuid;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setMeshUuid(String str) {
        this.meshUuid = str;
    }

    public int getAddress() {
        return this.address;
    }

    @Nullable
    public UUID getAddressLabel() {
        return this.addressLabel;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setAddressLabel(@Nullable UUID uuid) {
        this.addressLabel = uuid;
        if (uuid != null) {
            this.address = MeshAddress.generateVirtualAddress(uuid).intValue();
        }
    }

    public UUID getParentAddressLabel() {
        return this.parentAddressLabel;
    }

    public void setParentAddressLabel(@Nullable UUID uuid) {
        this.parentAddressLabel = uuid;
        if (uuid != null) {
            this.parentAddress = MeshAddress.generateVirtualAddress(uuid).intValue();
        }
    }

    public int getParentAddress() {
        return this.parentAddress;
    }

    public void setParentAddress(int i) {
        if (MeshAddress.isValidVirtualAddress(i)) {
            throw new IllegalArgumentException("Assigning a virtual address to parentAddress can be done only by setting a parent address label");
        }
        if (!MeshAddress.isValidGroupAddress(i)) {
            throw new IllegalArgumentException("parentAddress must be a group address value");
        }
        this.parentAddress = i;
        this.parentAddressLabel = null;
    }

    public String getName() {
        return this.name;
    }

    public void setName(@NonNull String str) {
        this.name = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Group group = (Group) obj;
        if (this.f62197id != group.f62197id || this.address != group.address || this.parentAddress != group.parentAddress || !this.name.equals(group.name)) {
            return false;
        }
        UUID uuid = this.addressLabel;
        if (uuid == null ? group.addressLabel != null : !uuid.equals(group.addressLabel)) {
            return false;
        }
        UUID uuid2 = this.parentAddressLabel;
        if (uuid2 == null ? group.parentAddressLabel == null : uuid2.equals(group.parentAddressLabel)) {
            return this.meshUuid.equals(group.meshUuid);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.f62197id * 31) + this.name.hashCode()) * 31) + this.address) * 31;
        UUID uuid = this.addressLabel;
        int iHashCode2 = (((iHashCode + (uuid != null ? uuid.hashCode() : 0)) * 31) + this.parentAddress) * 31;
        UUID uuid2 = this.parentAddressLabel;
        return ((iHashCode2 + (uuid2 != null ? uuid2.hashCode() : 0)) * 31) + this.meshUuid.hashCode();
    }
}

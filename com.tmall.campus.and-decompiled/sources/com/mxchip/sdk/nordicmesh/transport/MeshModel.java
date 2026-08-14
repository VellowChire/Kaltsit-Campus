package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MeshModel implements Parcelable {
    final List<UUID> labelUuids;
    final List<Integer> mBoundAppKeyIndexes;
    final Map<Integer, String> mBoundAppKeys;
    protected int mModelId;
    PublicationSettings mPublicationSettings;
    protected List<Integer> sceneNumbers;
    final List<Integer> subscriptionAddresses;

    public abstract int getModelId();

    public abstract String getModelName();

    public MeshModel(int i) {
        this.mBoundAppKeyIndexes = new ArrayList();
        this.mBoundAppKeys = new LinkedHashMap();
        this.subscriptionAddresses = new ArrayList();
        this.labelUuids = new ArrayList();
        this.sceneNumbers = new ArrayList();
        this.mModelId = i;
    }

    public MeshModel(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.mBoundAppKeyIndexes = arrayList;
        this.mBoundAppKeys = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        this.subscriptionAddresses = arrayList2;
        ArrayList arrayList3 = new ArrayList();
        this.labelUuids = arrayList3;
        this.sceneNumbers = new ArrayList();
        this.mModelId = parcel.readInt();
        parcel.readList(arrayList, Integer.class.getClassLoader());
        this.mPublicationSettings = (PublicationSettings) parcel.readValue(PublicationSettings.class.getClassLoader());
        parcel.readList(arrayList2, Integer.class.getClassLoader());
        parcel.readList(arrayList3, UUID.class.getClassLoader());
        parcel.readList(this.sceneNumbers, Integer.class.getClassLoader());
    }

    public final void parcelMeshModel(Parcel parcel, int i) {
        parcel.writeInt(this.mModelId);
        parcel.writeList(this.mBoundAppKeyIndexes);
        parcel.writeValue(this.mPublicationSettings);
        parcel.writeList(this.subscriptionAddresses);
        parcel.writeList(this.labelUuids);
        parcel.writeList(this.sceneNumbers);
    }

    public List<Integer> getBoundAppKeyIndexes() {
        return Collections.unmodifiableList(this.mBoundAppKeyIndexes);
    }

    public void setBoundAppKeyIndex(int i) {
        if (this.mBoundAppKeyIndexes.contains(Integer.valueOf(i))) {
            return;
        }
        this.mBoundAppKeyIndexes.add(Integer.valueOf(i));
    }

    public void setBoundAppKeyIndexes(@NonNull List<Integer> list) {
        this.mBoundAppKeyIndexes.clear();
        this.mBoundAppKeyIndexes.addAll(list);
    }

    public void removeBoundAppKeyIndex(int i) {
        if (this.mBoundAppKeyIndexes.contains(Integer.valueOf(i))) {
            this.mBoundAppKeyIndexes.remove(this.mBoundAppKeyIndexes.indexOf(Integer.valueOf(i)));
        }
    }

    public List<Integer> getSubscribedAddresses() {
        return Collections.unmodifiableList(this.subscriptionAddresses);
    }

    public List<UUID> getLabelUUID() {
        return Collections.unmodifiableList(this.labelUuids);
    }

    public UUID getLabelUUID(int i) {
        return MeshAddress.getLabelUuid(this.labelUuids, i);
    }

    public void setPublicationStatus(@NonNull ConfigModelPublicationStatus configModelPublicationStatus, @Nullable UUID uuid) {
        if (configModelPublicationStatus.isSuccessful()) {
            if (!MeshAddress.isValidUnassignedAddress(configModelPublicationStatus.getPublishAddress())) {
                this.mPublicationSettings = new PublicationSettings(configModelPublicationStatus.getPublishAddress(), uuid, configModelPublicationStatus.getAppKeyIndex(), configModelPublicationStatus.getCredentialFlag(), configModelPublicationStatus.getPublishTtl(), configModelPublicationStatus.getPublicationSteps(), configModelPublicationStatus.getPublicationResolution(), configModelPublicationStatus.getPublishRetransmitCount(), configModelPublicationStatus.getPublishRetransmitIntervalSteps());
            } else {
                this.mPublicationSettings = null;
            }
        }
    }

    public void updatePublicationStatus(@NonNull ConfigModelPublicationStatus configModelPublicationStatus) {
        PublicationSettings publicationSettings;
        if (!configModelPublicationStatus.isSuccessful() || (publicationSettings = this.mPublicationSettings) == null) {
            return;
        }
        publicationSettings.setPublishAddress(configModelPublicationStatus.getPublishAddress());
        if (!MeshAddress.isValidVirtualAddress(configModelPublicationStatus.getPublishAddress())) {
            this.mPublicationSettings.setLabelUUID(null);
        }
        this.mPublicationSettings.setAppKeyIndex(configModelPublicationStatus.getAppKeyIndex());
        this.mPublicationSettings.setCredentialFlag(configModelPublicationStatus.getCredentialFlag());
        this.mPublicationSettings.setPublishTtl(configModelPublicationStatus.getPublishTtl());
        this.mPublicationSettings.setPublicationSteps(configModelPublicationStatus.getPublicationSteps());
        this.mPublicationSettings.setPublicationResolution(configModelPublicationStatus.getPublicationResolution());
        this.mPublicationSettings.setPublishRetransmitCount(configModelPublicationStatus.getPublishRetransmitCount());
        this.mPublicationSettings.setPublishRetransmitIntervalSteps(configModelPublicationStatus.getPublishRetransmitIntervalSteps());
    }

    public PublicationSettings getPublicationSettings() {
        return this.mPublicationSettings;
    }

    public void setPublicationSettings(PublicationSettings publicationSettings) {
        this.mPublicationSettings = publicationSettings;
    }

    public void addSubscriptionAddress(int i) {
        if (this.subscriptionAddresses.contains(Integer.valueOf(i))) {
            return;
        }
        this.subscriptionAddresses.add(Integer.valueOf(i));
    }

    public void addSubscriptionAddress(@NonNull UUID uuid, int i) {
        if (!this.labelUuids.contains(uuid)) {
            this.labelUuids.add(uuid);
        }
        if (this.subscriptionAddresses.contains(Integer.valueOf(i))) {
            return;
        }
        this.subscriptionAddresses.add(Integer.valueOf(i));
    }

    public void removeSubscriptionAddress(@NonNull Integer num) {
        this.subscriptionAddresses.remove(num);
    }

    public void removeSubscriptionAddress(@NonNull UUID uuid, @NonNull Integer num) {
        this.labelUuids.remove(uuid);
        removeSubscriptionAddress(num);
    }

    public void removeAllSubscriptionAddresses() {
        this.labelUuids.clear();
        this.subscriptionAddresses.clear();
    }

    public void overwriteSubscriptionAddress(@NonNull Integer num) {
        this.subscriptionAddresses.clear();
        addSubscriptionAddress(num.intValue());
    }

    public void overwriteSubscriptionAddress(@NonNull UUID uuid, @NonNull Integer num) {
        this.labelUuids.clear();
        addSubscriptionAddress(uuid, num.intValue());
        overwriteSubscriptionAddress(num);
    }

    public void updateSubscriptionAddressesList(@NonNull List<Integer> list) {
        this.subscriptionAddresses.clear();
        this.subscriptionAddresses.addAll(list);
    }
}

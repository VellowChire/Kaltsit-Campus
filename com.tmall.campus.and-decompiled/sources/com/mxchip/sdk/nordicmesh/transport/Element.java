package com.mxchip.sdk.nordicmesh.transport;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.mxchip.sdk.nordicmesh.models.SigModel;
import com.mxchip.sdk.nordicmesh.models.VendorModel;
import com.mxchip.sdk.nordicmesh.utils.MeshAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class Element implements Parcelable, Cloneable {
    public static final Parcelable.Creator<Element> CREATOR = new Parcelable.Creator<Element>() { // from class: com.mxchip.sdk.nordicmesh.transport.Element.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Element createFromParcel(Parcel parcel) {
            return new Element(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Element[] newArray(int i) {
            return new Element[i];
        }
    };
    int elementAddress;
    int locationDescriptor;
    final Map<Integer, MeshModel> meshModels;
    String name;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Element(int i, int i2, @NonNull Map<Integer, MeshModel> map) {
        this(i, i2, map, "Element: " + MeshAddress.formatAddress(i));
    }

    public Element(int i, int i2, @NonNull Map<Integer, MeshModel> map, @NonNull String str) {
        this.elementAddress = i;
        this.locationDescriptor = i2;
        this.meshModels = map;
        this.name = str;
    }

    public Element(int i, @NonNull Map<Integer, MeshModel> map) {
        this.locationDescriptor = i;
        this.meshModels = map;
    }

    public Element(Parcel parcel) {
        this.elementAddress = parcel.readInt();
        this.locationDescriptor = parcel.readInt();
        this.meshModels = new LinkedHashMap();
        sortModels(parcel.readHashMap(MeshModel.class.getClassLoader()));
        this.name = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.elementAddress);
        parcel.writeInt(this.locationDescriptor);
        parcel.writeMap(this.meshModels);
        parcel.writeString(this.name);
    }

    private void sortModels(HashMap<Integer, MeshModel> map) {
        ArrayList<Integer> arrayList = new ArrayList(map.keySet());
        Collections.sort(arrayList);
        for (Integer num : arrayList) {
            num.intValue();
            this.meshModels.put(num, map.get(num));
        }
    }

    public int getElementAddress() {
        return this.elementAddress;
    }

    public void setElementAddress(int i) {
        this.elementAddress = i;
    }

    public int getLocationDescriptor() {
        return this.locationDescriptor;
    }

    public void setLocationDescriptor(int i) {
        this.locationDescriptor = i;
    }

    public String getName() {
        return this.name;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void setName(@NonNull String str) {
        this.name = str;
    }

    public int getSigModelCount() {
        Iterator<Map.Entry<Integer, MeshModel>> it = this.meshModels.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getValue() instanceof SigModel) {
                i++;
            }
        }
        return i;
    }

    public int getVendorModelCount() {
        Iterator<Map.Entry<Integer, MeshModel>> it = this.meshModels.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getValue() instanceof VendorModel) {
                i++;
            }
        }
        return i;
    }

    public Map<Integer, MeshModel> getMeshModels() {
        return Collections.unmodifiableMap(this.meshModels);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Element.class != obj.getClass()) {
            return false;
        }
        Element element = (Element) obj;
        return this.locationDescriptor == element.locationDescriptor && this.elementAddress == element.elementAddress && this.meshModels.equals(element.meshModels) && this.name.equals(element.name);
    }

    public int hashCode() {
        return (((((this.locationDescriptor * 31) + this.meshModels.hashCode()) * 31) + this.elementAddress) * 31) + this.name.hashCode();
    }

    @NonNull
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Element m87152clone() throws CloneNotSupportedException {
        return (Element) super.clone();
    }
}

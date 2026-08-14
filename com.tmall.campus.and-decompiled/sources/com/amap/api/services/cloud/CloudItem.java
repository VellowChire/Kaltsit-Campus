package com.amap.api.services.cloud;

import android.os.Parcel;
import android.os.Parcelable;
import com.amap.api.services.core.LatLonPoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CloudItem implements Parcelable {
    public static final Parcelable.Creator<CloudItem> CREATOR = new Parcelable.Creator<CloudItem>() { // from class: com.amap.api.services.cloud.CloudItem.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CloudItem createFromParcel(Parcel parcel) {
            return m6982a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CloudItem[] newArray(int i) {
            return m6983a(i);
        }

        /* JADX INFO: renamed from: a */
        private static CloudItem m6982a(Parcel parcel) {
            return new CloudItem(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static CloudItem[] m6983a(int i) {
            return new CloudItem[i];
        }
    };

    /* JADX INFO: renamed from: a */
    private String f9405a;

    /* JADX INFO: renamed from: b */
    private int f9406b;

    /* JADX INFO: renamed from: c */
    private String f9407c;

    /* JADX INFO: renamed from: d */
    private String f9408d;

    /* JADX INFO: renamed from: e */
    private HashMap<String, String> f9409e;

    /* JADX INFO: renamed from: f */
    private List<CloudImage> f9410f;
    protected final LatLonPoint mPoint;
    protected final String mSnippet;
    protected final String mTitle;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CloudItem(String str, LatLonPoint latLonPoint, String str2, String str3) {
        this.f9406b = -1;
        this.f9405a = str;
        this.mPoint = latLonPoint;
        this.mTitle = str2;
        this.mSnippet = str3;
    }

    public String getID() {
        return this.f9405a;
    }

    public int getDistance() {
        return this.f9406b;
    }

    public void setDistance(int i) {
        this.f9406b = i;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getSnippet() {
        return this.mSnippet;
    }

    public LatLonPoint getLatLonPoint() {
        return this.mPoint;
    }

    public String getCreatetime() {
        return this.f9407c;
    }

    public void setCreatetime(String str) {
        this.f9407c = str;
    }

    public String getUpdatetime() {
        return this.f9408d;
    }

    public void setUpdatetime(String str) {
        this.f9408d = str;
    }

    public HashMap<String, String> getCustomfield() {
        return this.f9409e;
    }

    public void setCustomfield(HashMap<String, String> map) {
        this.f9409e = map;
    }

    public List<CloudImage> getCloudImage() {
        return this.f9410f;
    }

    public void setmCloudImage(List<CloudImage> list) {
        this.f9410f = list;
    }

    public CloudItem(Parcel parcel) {
        this.f9406b = -1;
        this.f9405a = parcel.readString();
        this.f9406b = parcel.readInt();
        this.mPoint = (LatLonPoint) parcel.readValue(LatLonPoint.class.getClassLoader());
        this.mTitle = parcel.readString();
        this.mSnippet = parcel.readString();
        this.f9407c = parcel.readString();
        this.f9408d = parcel.readString();
        HashMap<String, String> map = new HashMap<>();
        this.f9409e = map;
        parcel.readMap(map, HashMap.class.getClassLoader());
        List arrayList = new ArrayList();
        this.f9410f = arrayList;
        parcel.readList(arrayList, getClass().getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f9405a);
        parcel.writeInt(this.f9406b);
        parcel.writeValue(this.mPoint);
        parcel.writeString(this.mTitle);
        parcel.writeString(this.mSnippet);
        parcel.writeString(this.f9407c);
        parcel.writeString(this.f9408d);
        parcel.writeMap(this.f9409e);
        parcel.writeList(this.f9410f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CloudItem)) {
            return false;
        }
        CloudItem cloudItem = (CloudItem) obj;
        String str = this.f9405a;
        if (str == null) {
            if (cloudItem.f9405a != null) {
                return false;
            }
        } else if (!str.equals(cloudItem.f9405a)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f9405a;
        return (str == null ? 0 : str.hashCode()) + 31;
    }

    public String toString() {
        return this.mTitle;
    }
}

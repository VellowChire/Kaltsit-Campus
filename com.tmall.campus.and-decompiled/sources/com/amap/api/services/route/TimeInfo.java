package com.amap.api.services.route;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TimeInfo implements Parcelable {
    public static final Parcelable.Creator<TimeInfo> CREATOR = new Parcelable.Creator<TimeInfo>() { // from class: com.amap.api.services.route.TimeInfo.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ TimeInfo[] newArray(int i) {
            return null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TimeInfo createFromParcel(Parcel parcel) {
            return m7128a(parcel);
        }

        /* JADX INFO: renamed from: a */
        private static TimeInfo m7128a(Parcel parcel) {
            return new TimeInfo(parcel);
        }
    };

    /* JADX INFO: renamed from: a */
    private long f10026a;

    /* JADX INFO: renamed from: b */
    private List<TimeInfosElement> f10027b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getStartTime() {
        return this.f10026a;
    }

    public void setStartTime(long j) {
        this.f10026a = j;
    }

    public List<TimeInfosElement> getElements() {
        return this.f10027b;
    }

    public void setElements(List<TimeInfosElement> list) {
        this.f10027b = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f10026a);
        parcel.writeTypedList(this.f10027b);
    }

    public TimeInfo(Parcel parcel) {
        this.f10027b = new ArrayList();
        this.f10026a = parcel.readInt();
        this.f10027b = parcel.createTypedArrayList(TimeInfosElement.CREATOR);
    }

    public TimeInfo() {
        this.f10027b = new ArrayList();
    }
}

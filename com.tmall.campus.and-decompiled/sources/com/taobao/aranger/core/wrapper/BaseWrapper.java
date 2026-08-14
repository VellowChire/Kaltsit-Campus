package com.taobao.aranger.core.wrapper;

import android.os.Parcel;

/* JADX INFO: loaded from: classes6.dex */
public class BaseWrapper {
    private String mName;

    public void setName(String str) {
        this.mName = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.mName);
    }

    public void readFromParcel(Parcel parcel) {
        this.mName = parcel.readString();
    }

    public String getName() {
        return this.mName;
    }
}

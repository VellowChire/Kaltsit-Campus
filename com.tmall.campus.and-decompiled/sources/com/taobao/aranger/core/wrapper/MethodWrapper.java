package com.taobao.aranger.core.wrapper;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public class MethodWrapper extends BaseWrapper implements Parcelable {
    public static final Parcelable.Creator<MethodWrapper> CREATOR = new Parcelable.Creator<MethodWrapper>() { // from class: com.taobao.aranger.core.wrapper.MethodWrapper.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MethodWrapper createFromParcel(Parcel parcel) {
            MethodWrapper methodWrapperObtain = MethodWrapper.obtain();
            methodWrapperObtain.readFromParcel(parcel);
            return methodWrapperObtain;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MethodWrapper[] newArray(int i) {
            return new MethodWrapper[i];
        }
    };
    private String mReturnType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static MethodWrapper obtain() {
        return new MethodWrapper();
    }

    private MethodWrapper() {
    }

    public String getReturnType() {
        return this.mReturnType;
    }

    @Override // com.taobao.aranger.core.wrapper.BaseWrapper, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        String str = this.mReturnType;
        if (str != null && !"void".equals(str)) {
            parcel.writeByte((byte) 0);
            parcel.writeString(this.mReturnType);
        } else {
            parcel.writeByte((byte) 1);
        }
    }

    @Override // com.taobao.aranger.core.wrapper.BaseWrapper
    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        if (parcel.readByte() == 0) {
            this.mReturnType = parcel.readString();
        }
    }

    public MethodWrapper setReturnType(String str) {
        this.mReturnType = str;
        return this;
    }

    public MethodWrapper setMethodName(String str) {
        setName(str);
        return this;
    }
}

package com.taobao.aranger.core.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.utils.SerializeUtils;

/* JADX INFO: loaded from: classes6.dex */
public class Reply implements Parcelable {
    public static final Parcelable.Creator<Reply> CREATOR = new Parcelable.Creator<Reply>() { // from class: com.taobao.aranger.core.entity.Reply.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Reply createFromParcel(Parcel parcel) {
            Reply replyObtain = Reply.obtain();
            replyObtain.readFromParcel(parcel);
            return replyObtain;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Reply[] newArray(int i) {
            return new Reply[i];
        }
    };
    private int mErrorCode;
    private String mErrorMessage;
    private ParameterWrapper[] mFlowParameterWrappers;
    private long mInvokeTime;
    private Object mResult;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static Reply obtain() {
        return new Reply();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte((byte) this.mErrorCode);
        if (!TextUtils.isEmpty(this.mErrorMessage)) {
            parcel.writeByte((byte) 0);
            parcel.writeString(this.mErrorMessage);
        } else {
            parcel.writeByte((byte) 1);
        }
        if (this.mFlowParameterWrappers != null) {
            parcel.writeByte((byte) 0);
            SerializeUtils.writeToParcel(parcel, this.mFlowParameterWrappers, i, true);
        } else {
            parcel.writeByte((byte) 1);
        }
        parcel.writeInt((int) this.mInvokeTime);
        SerializeUtils.writeToParcel(parcel, this.mResult, i, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readFromParcel(Parcel parcel) {
        this.mErrorCode = parcel.readByte();
        if (parcel.readByte() == 0) {
            this.mErrorMessage = parcel.readString();
        }
        if (parcel.readByte() == 0) {
            this.mFlowParameterWrappers = (ParameterWrapper[]) SerializeUtils.readFromParcel(getClass().getClassLoader(), parcel);
        }
        this.mInvokeTime = parcel.readInt();
        this.mResult = SerializeUtils.readFromParcel(getClass().getClassLoader(), parcel);
    }

    private Reply() {
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getErrorMessage() {
        return this.mErrorMessage;
    }

    public boolean isError() {
        return this.mErrorCode != 0;
    }

    public Object getResult() {
        return this.mResult;
    }

    public ParameterWrapper[] getFlowParameterWrappers() {
        return this.mFlowParameterWrappers;
    }

    public Reply setFlowParameterWrappers(ParameterWrapper[] parameterWrapperArr) {
        this.mFlowParameterWrappers = parameterWrapperArr;
        return this;
    }

    public long getInvokeTime() {
        return this.mInvokeTime;
    }

    public Reply setInvokeTime(long j) {
        this.mInvokeTime = j;
        return this;
    }

    public Reply setErrorCode(int i) {
        this.mErrorCode = i;
        return this;
    }

    public Reply setErrorMessage(String str) {
        this.mErrorMessage = str;
        return this;
    }

    public Reply setResult(Object obj) {
        this.mResult = obj;
        return this;
    }
}

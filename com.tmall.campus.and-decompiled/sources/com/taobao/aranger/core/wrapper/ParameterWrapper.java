package com.taobao.aranger.core.wrapper;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.SerializeUtils;
import com.taobao.aranger.utils.TypeUtils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class ParameterWrapper extends BaseWrapper implements Parcelable {
    public static final Parcelable.Creator<ParameterWrapper> CREATOR = new Parcelable.Creator<ParameterWrapper>() { // from class: com.taobao.aranger.core.wrapper.ParameterWrapper.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParameterWrapper createFromParcel(Parcel parcel) {
            ParameterWrapper parameterWrapperObtain = ParameterWrapper.obtain();
            parameterWrapperObtain.readFromParcel(parcel);
            return parameterWrapperObtain;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ParameterWrapper[] newArray(int i) {
            return new ParameterWrapper[i];
        }
    };
    private static final String TAG = "ParameterWrapper";
    private IBinder mClientServiceBinder;
    private Object mData;
    private int mFlowFlag = 0;
    private String mTimeStamp;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public static ParameterWrapper obtain() {
        return new ParameterWrapper();
    }

    private ParameterWrapper() {
    }

    @Override // com.taobao.aranger.core.wrapper.BaseWrapper, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte((byte) this.mFlowFlag);
        if (this.mTimeStamp != null) {
            parcel.writeByte((byte) 0);
            parcel.writeString(this.mTimeStamp);
        } else {
            parcel.writeByte((byte) 1);
        }
        if (this.mClientServiceBinder != null) {
            parcel.writeByte((byte) 0);
            parcel.writeStrongBinder(this.mClientServiceBinder);
        } else {
            parcel.writeByte((byte) 1);
        }
        SerializeUtils.writeToParcel(parcel, this.mData, i, false);
    }

    @Override // com.taobao.aranger.core.wrapper.BaseWrapper
    public void readFromParcel(Parcel parcel) {
        super.readFromParcel(parcel);
        this.mFlowFlag = parcel.readByte();
        if (parcel.readByte() == 0) {
            this.mTimeStamp = parcel.readString();
        }
        if (parcel.readByte() == 0) {
            this.mClientServiceBinder = parcel.readStrongBinder();
        }
        this.mData = SerializeUtils.readFromParcel(getClass().getClassLoader(), parcel);
    }

    public Object getData() {
        return this.mData;
    }

    public int getFlowFlag() {
        return this.mFlowFlag;
    }

    public IBinder getClientServiceBinder() {
        return this.mClientServiceBinder;
    }

    public ParameterWrapper setData(Object obj) {
        this.mData = obj;
        if (obj == null) {
            return this;
        }
        Class<?> cls = obj.getClass();
        if (this.mFlowFlag == 1) {
            if (cls.isArray()) {
                this.mData = Array.newInstance(cls.getComponentType(), TypeUtils.getObjectArraySize(cls.getName(), this.mData));
            } else if (List.class.isAssignableFrom(cls)) {
                this.mData = new ArrayList();
            } else if (Map.class.isAssignableFrom(cls)) {
                this.mData = new HashMap();
            } else {
                try {
                    this.mData = cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Exception e) {
                    IPCLog.m78545e(TAG, "[setData][newInstance]", e, new Object[0]);
                }
            }
        }
        return this;
    }

    public ParameterWrapper setFlowFlag(int i) {
        this.mFlowFlag = i;
        return this;
    }

    public ParameterWrapper setClientServiceBinder(IBinder iBinder) {
        this.mClientServiceBinder = iBinder;
        return this;
    }

    public ParameterWrapper setParameterName(String str) {
        setName(str);
        return this;
    }

    public ParameterWrapper setTimeStamp(String str) {
        this.mTimeStamp = str;
        return this;
    }

    public String getTimeStamp() {
        return this.mTimeStamp;
    }
}

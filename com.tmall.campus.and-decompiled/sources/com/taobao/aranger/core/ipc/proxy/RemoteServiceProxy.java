package com.taobao.aranger.core.ipc.proxy;

import android.os.IBinder;
import android.os.Parcel;
import androidx.annotation.Keep;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.core.ipc.provider.ARangerProvider;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IRemoteService;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RemoteServiceProxy implements IRemoteService {
    public static volatile IRemoteService sLocalRemoteService;
    public final IBinder mRemote;

    public static IRemoteService getProxy(IBinder iBinder) {
        if (iBinder.queryLocalInterface(Constants.DEFAULT_CONTENT_DESCRIPTOR) != null) {
            if (sLocalRemoteService == null) {
                synchronized (RemoteServiceProxy.class) {
                    try {
                        if (sLocalRemoteService == null) {
                            sLocalRemoteService = new ARangerProvider();
                        }
                    } finally {
                    }
                }
            }
            return sLocalRemoteService;
        }
        return new RemoteServiceProxy(iBinder);
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public boolean isRemote() {
        return this.mRemote.queryLocalInterface(Constants.DEFAULT_CONTENT_DESCRIPTOR) == null;
    }

    public RemoteServiceProxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public Reply sendCall(Call call) throws Exception {
        Parcel parcelObtain;
        Parcel parcelObtain2 = Parcel.obtain();
        Parcel parcel = null;
        try {
            parcelObtain = !call.isVoid() ? Parcel.obtain() : null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            call.writeToParcel(parcelObtain2, 0);
            this.mRemote.transact(0, parcelObtain2, parcelObtain, (call.isOneWay() && call.isVoid()) ? 1 : 0);
            if (call.isVoid()) {
                Reply result = Reply.obtain().setResult(null);
                parcelObtain2.recycle();
                if (parcelObtain != null) {
                    parcelObtain.recycle();
                }
                return result;
            }
            if (parcelObtain == null || parcelObtain.dataSize() == 0) {
                throw new IPCException(32, "reply data decode error from hook remote channel!");
            }
            Reply replyCreateFromParcel = Reply.CREATOR.createFromParcel(parcelObtain);
            parcelObtain2.recycle();
            parcelObtain.recycle();
            return replyCreateFromParcel;
        } catch (Throwable th2) {
            th = th2;
            parcel = parcelObtain;
            parcelObtain2.recycle();
            if (parcel != null) {
                parcel.recycle();
            }
            throw th;
        }
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public void connect() throws Exception {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.mRemote.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.taobao.aranger.intf.IService
    public void recycle(List<String> list) throws Exception {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeStringList(list);
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    @Keep
    public IBinder asBinder() {
        return this.mRemote;
    }
}

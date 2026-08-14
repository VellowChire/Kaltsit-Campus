package com.taobao.aranger.core.ipc.proxy;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.annotation.Keep;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Callback;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IClientService;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ClientServiceProxy extends Binder implements IClientService {
    public final IBinder mRemote;

    public static IClientService getProxy(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(Constants.CLIENT_SERVICE_DESCRIPTOR);
        if (iInterfaceQueryLocalInterface instanceof IClientService) {
            return (IClientService) iInterfaceQueryLocalInterface;
        }
        return new ClientServiceProxy(iBinder);
    }

    public ClientServiceProxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // com.taobao.aranger.intf.IService
    public void recycle(List<String> list) throws Exception {
        if (this.mRemote.isBinderAlive()) {
            Parcel parcelObtain = Parcel.obtain();
            try {
                parcelObtain.writeStringList(list);
                this.mRemote.transact(4, parcelObtain, null, 1);
                return;
            } finally {
                parcelObtain.recycle();
            }
        }
        throw new IPCException(5, "the remote binder is not alive");
    }

    @Override // com.taobao.aranger.intf.IClientService
    public Reply sendCallback(Callback callback) throws Exception {
        Parcel parcelObtain;
        int i;
        if (this.mRemote.isBinderAlive()) {
            Parcel parcelObtain2 = Parcel.obtain();
            Parcel parcel = null;
            try {
                parcelObtain = !callback.isVoid() ? Parcel.obtain() : null;
                i = 0;
            } catch (Throwable th) {
                th = th;
            }
            try {
                callback.writeToParcel(parcelObtain2, 0);
                IBinder iBinder = this.mRemote;
                if (callback.isOneWay() && callback.isVoid()) {
                    i = 1;
                }
                iBinder.transact(3, parcelObtain2, parcelObtain, i);
                if (callback.isVoid()) {
                    Reply result = Reply.obtain().setResult(null);
                    parcelObtain2.recycle();
                    if (parcelObtain != null) {
                        parcelObtain.recycle();
                    }
                    return result;
                }
                if (parcelObtain == null || parcelObtain.dataSize() == 0) {
                    throw new IPCException(31, "reply data decode error from client channel!");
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
        throw new IPCException(5, "the remote binder is not alive");
    }

    @Override // android.os.IInterface
    @Keep
    public IBinder asBinder() {
        return this.mRemote;
    }
}

package com.taobao.aranger.core.ipc.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.IContentProvider;
import android.content.Intent;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.core.handler.reply.ReplyHandlerFactory;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IRemoteService;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.IPCThreadCaller;
import com.taobao.aranger.utils.IPCUtils;
import com.taobao.aranger.utils.ServiceCenter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public class ARangerProvider extends ContentProvider implements IRemoteService {
    private static final String TAG = "ARangerProvider";
    private static final AtomicBoolean isConnectFlag = new AtomicBoolean(false);
    private final RemoteService mRemoteService = new RemoteService();

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public boolean isRemote() {
        return false;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        connect();
        return false;
    }

    @Keep
    public IContentProvider getIContentProvider() {
        return this.mRemoteService;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        str.hashCode();
        if (str.equals("call")) {
            bundle.setClassLoader(ARanger.class.getClassLoader());
            try {
                bundle2.putParcelable(Constants.PARAM_REPLY, sendCall((Call) bundle.getParcelable("call")));
            } catch (Exception e) {
                IPCLog.m78545e(TAG, "[call][sendCall]", e, new Object[0]);
                bundle2.putParcelable(Constants.PARAM_REPLY, Reply.obtain().setErrorCode(10).setErrorMessage(e.getMessage()));
            }
        } else if (str.equals(Constants.METHOD_RECYCLE_REMOTE)) {
            final ArrayList<String> stringArrayList = bundle.getStringArrayList("keys");
            IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ARangerProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ARangerProvider.this.recycle(stringArrayList);
                    } catch (Exception e2) {
                        IPCLog.m78545e(ARangerProvider.TAG, "[call][recycle]", e2, new Object[0]);
                    }
                }
            });
        }
        return bundle2;
    }

    @Override // android.content.ContentProvider
    public Bundle call(String str, String str2, @Nullable String str3, @Nullable Bundle bundle) {
        return call(str, null, "unknown", str2, str3, bundle);
    }

    @Keep
    public Bundle call(String str, @Nullable String str2, String str3, String str4, @Nullable String str5, @Nullable Bundle bundle) {
        return call(str4, str5, bundle);
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public Reply sendCall(Call call) {
        try {
            return ReplyHandlerFactory.createReplyHandler(call).handleReply();
        } catch (Exception e) {
            IPCLog.m78545e(TAG, "[sendCall][handleReply]", e, new Object[0]);
            if (e instanceof IPCException) {
                return Reply.obtain().setErrorCode(((IPCException) e).getErrorCode()).setErrorMessage(e.getMessage());
            }
            return Reply.obtain().setErrorCode(11).setErrorMessage(e.getMessage());
        }
    }

    @Override // com.taobao.aranger.intf.IService
    public void recycle(List<String> list) {
        ServiceCenter.getInstance().deleteService(list);
    }

    @Override // com.taobao.aranger.intf.IRemoteService
    public void connect() {
        if (isConnectFlag.compareAndSet(false, true)) {
            IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ARangerProvider.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent();
                        intent.setAction(Constants.ACTION_CONNECT);
                        intent.putExtra(Constants.PARAM_PROCESS_NAME, IPCUtils.getCurrentProcessName());
                        ARanger.getContext().sendBroadcast(intent);
                    } catch (Throwable th) {
                        IPCLog.m78545e(ARangerProvider.TAG, "[connect][sendBroadcast]", th, new Object[0]);
                    }
                }
            });
        }
    }

    public class RemoteService extends Binder implements IContentProvider {
        public IBinder asBinder() {
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public RemoteService() {
            attachInterface(this, Constants.DEFAULT_CONTENT_DESCRIPTOR);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, @NonNull Parcel parcel, Parcel parcel2, int i2) {
            if (i == 0) {
                final Call callCreateFromParcel = Call.CREATOR.createFromParcel(parcel);
                if (i2 == 1) {
                    IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ARangerProvider.RemoteService.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ARangerProvider.this.sendCall(callCreateFromParcel);
                            } catch (Exception e) {
                                IPCLog.m78545e(ARangerProvider.TAG, "[onTransact][sendCall][oneway]", e, new Object[0]);
                            }
                        }
                    });
                } else {
                    try {
                        Reply replySendCall = ARangerProvider.this.sendCall(callCreateFromParcel);
                        if (!TextUtils.isEmpty(callCreateFromParcel.getMethodWrapper().getReturnType()) || replySendCall.isError() || replySendCall.getFlowParameterWrappers() != null) {
                            replySendCall.writeToParcel(parcel2, 0);
                        }
                    } catch (Exception e) {
                        IPCLog.m78545e(ARangerProvider.TAG, "[onTransact][sendCall]", e, new Object[0]);
                        Reply.obtain().setErrorCode(10).setErrorMessage(e.getMessage()).writeToParcel(parcel2, i2);
                    }
                }
                return true;
            }
            if (i == 1) {
                try {
                    final ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                    IPCThreadCaller.post(false, false, new Runnable() { // from class: com.taobao.aranger.core.ipc.provider.ARangerProvider.RemoteService.2
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                ARangerProvider.this.recycle(arrayListCreateStringArrayList);
                            } catch (Exception e2) {
                                IPCLog.m78545e(ARangerProvider.TAG, "[onTransact][recycle]", e2, new Object[0]);
                            }
                        }
                    });
                } catch (Exception e2) {
                    IPCLog.m78545e(ARangerProvider.TAG, "[onTransact][recycle] create string array list error", e2, new Object[0]);
                }
                return true;
            }
            if (i != 21) {
                return true;
            }
            try {
                parcel.enforceInterface(Constants.DEFAULT_CONTENT_DESCRIPTOR);
                String str = Build.VERSION.CODENAME;
                if (str.equalsIgnoreCase("S")) {
                    parcel.readInt();
                }
                int i3 = Build.VERSION.SDK_INT;
                parcel.readString();
                if (i3 >= 29) {
                    parcel.readString();
                }
                if (i3 >= 30) {
                    parcel.readString();
                }
                if (str.equalsIgnoreCase("S")) {
                    parcel.readString();
                }
                Bundle bundleCall = ARangerProvider.this.call(parcel.readString(), parcel.readString(), parcel.readBundle(getClass().getClassLoader()));
                parcel2.writeNoException();
                parcel2.writeBundle(bundleCall);
            } catch (Exception e3) {
                IPCLog.m78545e(ARangerProvider.TAG, "[onTransact][callTransaction]", e3, new Object[0]);
                DatabaseUtils.writeExceptionToParcel(parcel2, e3);
            }
            return true;
        }
    }
}

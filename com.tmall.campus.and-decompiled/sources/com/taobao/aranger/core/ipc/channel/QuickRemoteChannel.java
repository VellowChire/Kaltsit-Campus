package com.taobao.aranger.core.ipc.channel;

import android.app.ActivityThread;
import android.content.ContentResolver;
import android.content.Context;
import android.content.IContentProvider;
import android.content.Intent;
import android.net.Uri;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.constant.Constants;
import com.taobao.aranger.core.entity.Call;
import com.taobao.aranger.core.entity.Reply;
import com.taobao.aranger.core.ipc.proxy.RemoteServiceProxy;
import com.taobao.aranger.exception.IPCException;
import com.taobao.aranger.intf.IRemoteService;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.IPCUtils;
import com.taobao.aranger.utils.ReflectUtils;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes6.dex */
public class QuickRemoteChannel extends BaseRemoteChannel {
    public static final String TAG = "QuickRemoteChannel";
    public static final Set<String> sProcessDeathSet = new CopyOnWriteArraySet();
    public final ActivityThread mActivityThread = ActivityThread.currentActivityThread();
    public final ContentResolver mContentResolver = ARanger.getContext().getContentResolver();
    public final String mProcessName;
    public final Uri mRemoteProviderUri;
    public IRemoteService remoteService;

    public static class QuickBinderDeathRecipient implements IBinder.DeathRecipient {
        private final IBinder iBinder;
        private final String processName;

        public QuickBinderDeathRecipient(IBinder iBinder, String str) {
            this.iBinder = iBinder;
            this.processName = str;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            try {
                this.iBinder.unlinkToDeath(this, 0);
                synchronized (QuickRemoteChannel.class) {
                    try {
                        if (!TextUtils.isEmpty(this.processName) && QuickRemoteChannel.sProcessDeathSet.contains(this.processName)) {
                            Intent intent = new Intent();
                            intent.setAction(Constants.ACTION_DISCONNECT);
                            intent.putExtra(Constants.PARAM_PROCESS_NAME, this.processName);
                            ARanger.getContext().sendBroadcast(intent);
                            QuickRemoteChannel.sProcessDeathSet.remove(this.processName);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Exception e) {
                IPCLog.m78545e(QuickRemoteChannel.TAG, "[QuickBinderDeathRecipient][binderDied]", e, new Object[0]);
            }
        }
    }

    public QuickRemoteChannel(Uri uri) {
        this.mRemoteProviderUri = uri;
        this.mProcessName = IPCUtils.getProcessNameFromUri(uri);
    }

    @Override // com.taobao.aranger.core.ipc.channel.BaseRemoteChannel
    public Reply internalSendCall(Call call) throws IPCException {
        try {
            return getRemoteService(this.mRemoteProviderUri).sendCall(call);
        } catch (Exception e) {
            if (e instanceof IPCException) {
                throw ((IPCException) e);
            }
            if (e instanceof RemoteException) {
                throw new IPCException(1, e);
            }
            throw new IPCException(9, e);
        }
    }

    @Override // com.taobao.aranger.core.ipc.channel.BaseRemoteChannel
    public void internalConnect() throws IPCException {
        try {
            getRemoteService(this.mRemoteProviderUri).connect();
        } catch (Exception e) {
            if (e instanceof IPCException) {
                throw ((IPCException) e);
            }
            if (e instanceof RemoteException) {
                throw new IPCException(1, e);
            }
            throw new IPCException(9, e);
        }
    }

    @Override // com.taobao.aranger.core.ipc.channel.IChannel
    public void internalRecycle(List<String> list) throws IPCException {
        try {
            getRemoteService(this.mRemoteProviderUri).recycle(list);
        } catch (Exception e) {
            if (e instanceof IPCException) {
                throw ((IPCException) e);
            }
            if (e instanceof RemoteException) {
                throw new IPCException(1, e);
            }
            throw new IPCException(9, e);
        }
    }

    public final IRemoteService getRemoteService(Uri uri) throws Exception {
        IContentProvider iContentProviderAcquireProvider;
        IRemoteService iRemoteService = this.remoteService;
        if (iRemoteService == null || (iRemoteService.isRemote() && !this.remoteService.asBinder().isBinderAlive())) {
            try {
                try {
                    Method hideMethod = ReflectUtils.getHideMethod(ContentResolver.class, Constants.ACQUIRE_UNSTABLE_PROVIDER, Uri.class);
                    hideMethod.setAccessible(true);
                    iContentProviderAcquireProvider = (IContentProvider) hideMethod.invoke(this.mContentResolver, uri);
                } catch (Exception e) {
                    IPCLog.m78545e(TAG, "[getRemoteService][acquireUnstableProvider]", e, new Object[0]);
                    iContentProviderAcquireProvider = null;
                }
                if (iContentProviderAcquireProvider == null) {
                    try {
                        String authority = uri.getAuthority();
                        Method hideMethod2 = ReflectUtils.getHideMethod(ContentResolver.class, Constants.ACQUIRE_UNSTABLE_PROVIDER, Context.class, String.class);
                        hideMethod2.setAccessible(true);
                        iContentProviderAcquireProvider = (IContentProvider) hideMethod2.invoke(this.mContentResolver, ARanger.getContext(), authority);
                    } catch (Exception e2) {
                        IPCLog.m78545e(TAG, "[getRemoteService][acquireUnstableProvider]", e2, new Object[0]);
                    }
                }
                if (iContentProviderAcquireProvider == null) {
                    iContentProviderAcquireProvider = this.mActivityThread.acquireProvider(ARanger.getContext(), IPCUtils.getAuthorityWithoutUserId(uri.getAuthority()), IPCUtils.getUserIdFromAuthority(uri.getAuthority(), Process.myUserHandle().hashCode()), false);
                }
                if (iContentProviderAcquireProvider != null) {
                    this.remoteService = RemoteServiceProxy.getProxy(iContentProviderAcquireProvider.asBinder());
                } else {
                    throw new IPCException(17, "can't get content provider");
                }
            } catch (Exception e3) {
                throw new IPCException(17, e3);
            }
        }
        if (this.remoteService.isRemote()) {
            Set<String> set = sProcessDeathSet;
            if (!set.contains(this.mProcessName)) {
                set.add(this.mProcessName);
                IBinder iBinderAsBinder = this.remoteService.asBinder();
                try {
                    iBinderAsBinder.linkToDeath(new QuickBinderDeathRecipient(iBinderAsBinder, this.mProcessName), 0);
                } catch (RemoteException e4) {
                    IPCLog.m78545e(TAG, "[getRemoteService][linkToDeath]", e4, new Object[0]);
                }
            }
        }
        return this.remoteService;
    }
}

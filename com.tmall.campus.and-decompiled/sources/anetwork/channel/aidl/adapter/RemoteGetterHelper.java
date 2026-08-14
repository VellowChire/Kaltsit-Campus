package anetwork.channel.aidl.adapter;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.PublicErrorStatistic;
import anet.channel.util.ALog;
import anetwork.channel.aidl.IRemoteNetworkGetter;
import anetwork.channel.aidl.NetworkService;
import anetwork.channel.config.NetworkConfigCenter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class RemoteGetterHelper {
    public static volatile boolean bBindFailed = false;
    public static volatile boolean bBinding = false;
    public static volatile IRemoteNetworkGetter mGetter;
    public static volatile CountDownLatch mServiceBindLock;
    public static Handler handler = new Handler(Looper.getMainLooper());
    public static ServiceConnection conn = new ServiceConnection() { // from class: anetwork.channel.aidl.adapter.RemoteGetterHelper.1
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (ALog.isPrintLog(2)) {
                ALog.m357i("anet.RemoteGetter", "ANet_Service Disconnected", null, new Object[0]);
            }
            RemoteGetterHelper.mGetter = null;
            RemoteGetterHelper.bBinding = false;
            RemoteGetterHelper.commitBindServiceRet(0);
            if (RemoteGetterHelper.mServiceBindLock != null) {
                RemoteGetterHelper.mServiceBindLock.countDown();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (ALog.isPrintLog(2)) {
                ALog.m357i("anet.RemoteGetter", "[onServiceConnected]ANet_Service start success. ANet run with service mode", null, new Object[0]);
            }
            synchronized (RemoteGetterHelper.class) {
                try {
                    RemoteGetterHelper.mGetter = IRemoteNetworkGetter.Stub.asInterface(iBinder);
                    if (RemoteGetterHelper.mServiceBindLock != null) {
                        RemoteGetterHelper.mServiceBindLock.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            RemoteGetterHelper.commitBindServiceRet(1);
            RemoteGetterHelper.bBindFailed = false;
            RemoteGetterHelper.bBinding = false;
        }
    };

    public static void commitBindServiceRet(int i) {
        PublicErrorStatistic publicErrorStatistic = new PublicErrorStatistic("service_bind");
        publicErrorStatistic.ret = i;
        AppMonitor.getInstance().commitStat(publicErrorStatistic);
        ALog.m356e("anet.RemoteGetter", "commitBindServiceRet ps=" + publicErrorStatistic.toString(), null, "ret", Integer.valueOf(i));
    }

    public static void initRemoteGetterAndWait(Context context, boolean z) {
        if (mGetter == null && !bBindFailed) {
            asyncBindService(context);
            if (bBindFailed || !z) {
                return;
            }
            try {
                synchronized (RemoteGetterHelper.class) {
                    try {
                        if (mGetter != null) {
                            return;
                        }
                        if (mServiceBindLock == null) {
                            mServiceBindLock = new CountDownLatch(1);
                        }
                        ALog.m357i("anet.RemoteGetter", "[initRemoteGetterAndWait]begin to wait", null, new Object[0]);
                        if (mServiceBindLock.await(NetworkConfigCenter.getServiceBindWaitTime(), TimeUnit.SECONDS)) {
                            ALog.m357i("anet.RemoteGetter", "mServiceBindLock count down to 0", null, new Object[0]);
                        } else {
                            ALog.m357i("anet.RemoteGetter", "mServiceBindLock wait timeout", null, new Object[0]);
                        }
                    } finally {
                    }
                }
            } catch (InterruptedException unused) {
                ALog.m356e("anet.RemoteGetter", "mServiceBindLock wait interrupt", null, new Object[0]);
            }
        }
    }

    public static IRemoteNetworkGetter getRemoteGetter() {
        return mGetter;
    }

    public static void asyncBindService(Context context) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.RemoteGetter", "[asyncBindService] mContext:" + context + " bBindFailed:" + bBindFailed + " bBinding:" + bBinding, null, new Object[0]);
        }
        if (context == null || bBindFailed || bBinding) {
            return;
        }
        bBinding = true;
        Intent intent = new Intent(context, (Class<?>) NetworkService.class);
        intent.setAction(IRemoteNetworkGetter.class.getName());
        intent.addCategory("android.intent.category.DEFAULT");
        bBindFailed = !context.bindService(intent, conn, 1);
        if (bBindFailed) {
            bBinding = false;
            ALog.m356e("anet.RemoteGetter", "[asyncBindService]ANet_Service start not success. ANet run with local mode!", null, new Object[0]);
        }
        handler.postDelayed(new Runnable() { // from class: anetwork.channel.aidl.adapter.RemoteGetterHelper.2
            @Override // java.lang.Runnable
            public void run() {
                if (RemoteGetterHelper.bBinding) {
                    RemoteGetterHelper.bBinding = false;
                    ALog.m356e("anet.RemoteGetter", "binding service timeout. reset status!", null, new Object[0]);
                }
            }
        }, 10000L);
    }
}

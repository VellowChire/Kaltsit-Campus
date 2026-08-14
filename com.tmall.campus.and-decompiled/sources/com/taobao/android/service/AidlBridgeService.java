package com.taobao.android.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.RemoteException;
import com.taobao.android.modular.IAidlServiceBridge;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AidlBridgeService extends Service {
    private static final String KBridgeServiceName = "com.taobao.android.service.AidlBridgeService";
    private static final BroadcastReceiver sDummyReceiver = new BroadcastReceiver() { // from class: com.taobao.android.service.AidlBridgeService.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
        }
    };
    private IAidlServiceBridge mBridgeBinder = new IAidlServiceBridge.Stub() { // from class: com.taobao.android.service.AidlBridgeService.1
        private Map<ComponentName, SingletonServiceConnection> mServices = new HashMap();

        @Override // com.taobao.android.modular.IAidlServiceBridge
        public synchronized IBinder bindService(Intent intent) {
            try {
                ComponentName component = intent.getComponent();
                if (component == null) {
                    ResolveInfo resolveInfoResolveService = AidlBridgeService.this.getPackageManager().resolveService(intent, 0);
                    if (resolveInfoResolveService == null) {
                        return null;
                    }
                    ServiceInfo serviceInfo = resolveInfoResolveService.serviceInfo;
                    component = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                }
                SingletonServiceConnection singletonServiceConnection = this.mServices.get(component);
                if (singletonServiceConnection != null) {
                    return singletonServiceConnection.mBinder;
                }
                intent.setComponent(component);
                SingletonServiceConnection singletonServiceConnection2 = new SingletonServiceConnection();
                try {
                    if (LocalAidlServices.bindService(AidlBridgeService.this, intent, singletonServiceConnection2)) {
                        this.mServices.put(component, singletonServiceConnection2);
                        return singletonServiceConnection2.mBinder;
                    }
                } catch (ClassNotFoundException unused) {
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.taobao.android.modular.IAidlServiceBridge
        public synchronized void unbindService(IBinder iBinder) {
            Iterator<Map.Entry<ComponentName, SingletonServiceConnection>> it = this.mServices.entrySet().iterator();
            while (it.hasNext()) {
                SingletonServiceConnection value = it.next().getValue();
                if (value.mBinder == iBinder) {
                    LocalAidlServices.unbindService(AidlBridgeService.this, value);
                    it.remove();
                }
            }
        }
    };

    public static boolean init(Context context, ServiceConnection serviceConnection) {
        return context.getApplicationContext().bindService(new Intent(context, (Class<?>) AidlBridgeService.class), serviceConnection, 1);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        if (intent.getAction() == null) {
            return (IBinder) this.mBridgeBinder;
        }
        intent.setComponent(null).setPackage(getPackageName());
        List<ResolveInfo> listQueryIntentServices = getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
            Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ResolveInfo next = it.next();
                if (!KBridgeServiceName.equals(next.serviceInfo.name)) {
                    ServiceInfo serviceInfo = next.serviceInfo;
                    intent.setComponent(new ComponentName(serviceInfo.packageName, serviceInfo.name));
                    try {
                        IBinder iBinderBindService = this.mBridgeBinder.bindService(intent);
                        intent.setComponent(null);
                        return iBinderBindService;
                    } catch (RemoteException unused) {
                    }
                }
            }
        }
        return null;
    }

    public static class SingletonServiceConnection implements ServiceConnection {
        IBinder mBinder;

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        private SingletonServiceConnection() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.mBinder = iBinder;
        }
    }

    public static IBinder peekMe(Context context) {
        return sDummyReceiver.peekService(context, new Intent(context, (Class<?>) AidlBridgeService.class));
    }
}

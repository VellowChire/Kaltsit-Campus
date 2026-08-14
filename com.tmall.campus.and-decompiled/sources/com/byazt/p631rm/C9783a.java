package com.byazt.p631rm;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.InterfaceC10768i;
import com.byazt.xml.InterfaceC10772t;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.service.client.ServiceManagerNative;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.rm.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 212, 63})
public class C9783a {

    /* JADX INFO: renamed from: w */
    public static InterfaceC10772t f44024w;

    /* JADX INFO: renamed from: vf */
    public static final Object f44023vf = new Object();

    /* JADX INFO: renamed from: a */
    public static final Object f44019a = new Object();

    /* JADX INFO: renamed from: t */
    public static final Object f44022t = new Object();

    /* JADX INFO: renamed from: dt */
    public static final Map<String, Boolean> f44020dt = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public static final Map<String, InterfaceC10768i> f44021i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10768i m47158vf(String str) {
        Boolean bool = f44020dt.get(str);
        if (bool == null || !bool.booleanValue()) {
            f44021i.remove(str);
        }
        Map<String, InterfaceC10768i> map = f44021i;
        if (map.get(str) == null) {
            synchronized (f44019a) {
                try {
                    InterfaceC10768i interfaceC10768i = (InterfaceC10768i) m47157vf("service", str);
                    if (interfaceC10768i == null) {
                        ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "getServiceManager failed!!!");
                        return null;
                    }
                    map.put(str, interfaceC10768i);
                } finally {
                }
            }
        }
        return map.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10772t m47159vf() {
        Boolean bool = f44020dt.get("main");
        if (bool == null || !bool.booleanValue()) {
            f44024w = null;
        }
        if (f44024w == null) {
            synchronized (f44022t) {
                try {
                    InterfaceC10772t interfaceC10772t = (InterfaceC10772t) m47157vf("package", "main");
                    if (interfaceC10772t == null) {
                        ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "getPackageManager failed!!!");
                        return null;
                    }
                    f44024w = interfaceC10772t;
                } finally {
                }
            }
        }
        return f44024w;
    }

    /* JADX INFO: renamed from: vf */
    private static IBinder m47156vf(Uri uri, String str) {
        Bundle bundleCall = Zeus.getAppApplication().getContentResolver().call(uri, AbsServerManager.METHOD_QUERY_BINDER, str, (Bundle) null);
        if (bundleCall != null) {
            bundleCall.setClassLoader(AbsServerManager.class.getClassLoader());
            C9784vf c9784vf = (C9784vf) bundleCall.getParcelable(AbsServerManager.BUNDLE_BINDER);
            if (c9784vf != null) {
                return c9784vf.m47160vf();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static IInterface m47157vf(String str, final String str2) {
        if (!Zeus.hasInit()) {
            throw new RuntimeException("generateServerManager 请先初始化Zeus, processName:".concat(String.valueOf(str2)));
        }
        ProviderInfo providerInfo = Zeus.getServerManagerHashMap().get(str2);
        if (providerInfo == null) {
            throw new RuntimeException("宿主中没有找对对应进程的serverManager ".concat(String.valueOf(str2)));
        }
        final IBinder iBinderM47156vf = m47156vf(Uri.parse("content://" + providerInfo.authority), str);
        if (iBinderM47156vf == null || !iBinderM47156vf.isBinderAlive()) {
            return null;
        }
        try {
            byte b = 0;
            iBinderM47156vf.linkToDeath(new IBinder.DeathRecipient() { // from class: com.byazt.rm.a.1
                @Override // android.os.IBinder.DeathRecipient
                public void binderDied() {
                    C9783a.f44020dt.put(str2, Boolean.FALSE);
                    ZeusLogger.m55334w(ZeusLogger.TAG_SERVER, "generateServerManager binderDied.");
                    HashMap<ServiceConnection, HashSet<ComponentName>> map = ServiceManagerNative.getInstance().process2ConnAndService.get(iBinderM47156vf);
                    if (map != null) {
                        for (ServiceConnection serviceConnection : map.keySet()) {
                            Iterator<ComponentName> it = map.get(serviceConnection).iterator();
                            while (it.hasNext()) {
                                serviceConnection.onServiceDisconnected(it.next());
                            }
                        }
                    }
                }
            }, 0);
            f44020dt.put(str2, Boolean.TRUE);
            int iHashCode = str.hashCode();
            if (iHashCode != -807062458) {
                b = (iHashCode == 1984153269 && str.equals("service")) ? (byte) 1 : (byte) -1;
            } else if (str.equals("package")) {
            }
            if (b == 0) {
                return InterfaceC10772t.vf.m52838vf(iBinderM47156vf);
            }
            if (b != 1) {
                return null;
            }
            return InterfaceC10768i.vf.m52831vf(iBinderM47156vf);
        } catch (RemoteException e) {
            ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "generateServerManager failed.", e);
            return null;
        }
    }
}

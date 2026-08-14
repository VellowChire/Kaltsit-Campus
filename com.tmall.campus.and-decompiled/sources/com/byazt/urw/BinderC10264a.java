package com.byazt.urw;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.p352eo.BinderC7665w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.InterfaceC9392cz;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.urw.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2340, 63})
public class BinderC10264a extends AbstractBinderC10269vf {

    /* JADX INFO: renamed from: a */
    public static volatile BinderC10264a f46555a;

    /* JADX INFO: renamed from: vf */
    public static Map<String, RemoteCallbackList<InterfaceC9392cz>> f46556vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a */
    public static BinderC10264a m50257a() {
        if (f46555a == null) {
            synchronized (BinderC10264a.class) {
                try {
                    if (f46555a == null) {
                        f46555a = new BinderC10264a();
                    }
                } finally {
                }
            }
        }
        return f46555a;
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public void mo44637vf(String str, InterfaceC9392cz interfaceC9392cz) throws RemoteException {
        RemoteCallbackList<InterfaceC9392cz> remoteCallbackList = f46556vf.get(str);
        if (remoteCallbackList == null) {
            remoteCallbackList = new RemoteCallbackList<>();
        }
        remoteCallbackList.register(interfaceC9392cz);
        f46556vf.put(str, remoteCallbackList);
        C8826qa.m41125dt("DMLibManager", "aidl registerTTAppDownloadListener, materialMd5:".concat(String.valueOf(str)));
        C8826qa.m41125dt("DMLibManager", "aidl registerTTAppDownloadListener, mListenerMap size:" + f46556vf.size());
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: a */
    public void mo44633a(String str, InterfaceC9392cz interfaceC9392cz) throws RemoteException {
        Map<String, RemoteCallbackList<InterfaceC9392cz>> map = f46556vf;
        if (map == null) {
            C8826qa.m41125dt("DMLibManager", "aidl unregisterTTAppDownloadListener mListenerMap = null, materialMd5:".concat(String.valueOf(str)));
            return;
        }
        RemoteCallbackList<InterfaceC9392cz> remoteCallbackListRemove = map.remove(str);
        if (remoteCallbackListRemove == null) {
            C8826qa.m41125dt("DMLibManager", "aidl unregisterTTAppDownloadListener cbs = null, materialMd5:".concat(String.valueOf(str)));
            return;
        }
        m50259vf(remoteCallbackListRemove);
        C8826qa.m41125dt("DMLibManager", "aidl unregisterTTAppDownloadListener, materialMd5:".concat(String.valueOf(str)));
        C8826qa.m41125dt("DMLibManager", "aidl unregisterTTAppDownloadListener, mListenerMap size:" + f46556vf.size());
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public void mo44644vf(String str, String str2, long j, long j2, String str3, String str4) throws RemoteException {
        m50258a(str, str2, j, j2, str3, str4);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m50258a(String str, String str2, long j, long j2, String str3, String str4) {
        try {
            if (f46556vf == null) {
                return;
            }
            if ("recycleRes".equals(str2)) {
                m50259vf(f46556vf.remove(str));
                C8826qa.m41125dt("DMLibManager", "aidl executeMultiProcessAppDownloadCallBack recycle res, materialMd5:".concat(String.valueOf(str)));
                C8826qa.m41125dt("DMLibManager", "aidl executeMultiProcessAppDownloadCallBack recycle res, mListenerMap sizee:" + f46556vf.size());
                return;
            }
            RemoteCallbackList<InterfaceC9392cz> remoteCallbackList = f46556vf.get(str);
            if (remoteCallbackList != null) {
                int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        InterfaceC9392cz interfaceC9392cz = (InterfaceC9392cz) remoteCallbackList.getBroadcastItem(i);
                        if (interfaceC9392cz != null) {
                            if ("onIdle".equals(str2)) {
                                interfaceC9392cz.mo33286vf();
                            } else if ("onDownloadActive".equals(str2)) {
                                interfaceC9392cz.mo33287vf(j, j2, str3, str4);
                            } else if ("onDownloadPaused".equals(str2)) {
                                interfaceC9392cz.mo33283a(j, j2, str3, str4);
                            } else if ("onDownloadFailed".equals(str2)) {
                                interfaceC9392cz.mo33285t(j, j2, str3, str4);
                            } else if ("onDownloadFinished".equals(str2)) {
                                try {
                                    interfaceC9392cz.mo33288vf(j, str3, str4);
                                } catch (Throwable th) {
                                    th = th;
                                    C8826qa.m41128t("MultiProcess", "AppDownloadListenerManagerImpl MultiProcess1: " + str2 + " throws Exception :", th);
                                }
                            } else if ("onInstalled".equals(str2)) {
                                interfaceC9392cz.mo33289vf(str3, str4);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                remoteCallbackList.finishBroadcast();
            }
        } catch (Throwable th3) {
            C8826qa.m41128t("MultiProcess", "AppDownloadListenerManagerImpl MultiProcess2: " + str2 + " throws Exception :", th3);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50259vf(RemoteCallbackList<InterfaceC9392cz> remoteCallbackList) {
        if (remoteCallbackList != null) {
            try {
                int iBeginBroadcast = remoteCallbackList.beginBroadcast();
                for (int i = 0; i < iBeginBroadcast; i++) {
                    try {
                        InterfaceC9392cz interfaceC9392cz = (InterfaceC9392cz) remoteCallbackList.getBroadcastItem(i);
                        if (interfaceC9392cz != null) {
                            ((BinderC7665w) interfaceC9392cz).m33284t();
                        }
                    } catch (Throwable th) {
                        C8826qa.m41128t("MultiProcess", "recycleRes1 throw Exception : ", th);
                    }
                }
                remoteCallbackList.finishBroadcast();
                remoteCallbackList.kill();
            } catch (Throwable th2) {
                C8826qa.m41128t("MultiProcess", "recycleRes2 throw Exception : ", th2);
            }
        }
    }
}

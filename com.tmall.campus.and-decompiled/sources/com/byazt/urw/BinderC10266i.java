package com.byazt.urw;

import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.InterfaceC9401ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.urw.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2340, 73})
public class BinderC10266i extends AbstractBinderC10269vf {

    /* JADX INFO: renamed from: a */
    public static volatile BinderC10266i f46559a;

    /* JADX INFO: renamed from: vf */
    public static Map<String, RemoteCallbackList<InterfaceC9401ju>> f46560vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a */
    public static BinderC10266i m50261a() {
        if (f46559a == null) {
            synchronized (BinderC10266i.class) {
                try {
                    if (f46559a == null) {
                        f46559a = new BinderC10266i();
                    }
                } finally {
                }
            }
        }
        return f46559a;
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public synchronized void mo44638vf(String str, InterfaceC9401ju interfaceC9401ju) throws RemoteException {
        RemoteCallbackList<InterfaceC9401ju> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(interfaceC9401ju);
        f46560vf.put(str, remoteCallbackList);
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: a */
    public void mo44634a(String str, String str2, Bundle bundle) throws RemoteException {
        m50262dt(str, str2, bundle);
    }

    /* JADX INFO: renamed from: dt */
    private synchronized void m50262dt(String str, String str2, Bundle bundle) {
        RemoteCallbackList<InterfaceC9401ju> remoteCallbackListRemove;
        try {
            if (f46560vf != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackListRemove = f46560vf.remove(str);
                } else {
                    remoteCallbackListRemove = f46560vf.get(str);
                }
                if (remoteCallbackListRemove != null) {
                    int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            InterfaceC9401ju interfaceC9401ju = (InterfaceC9401ju) remoteCallbackListRemove.getBroadcastItem(i);
                            if (interfaceC9401ju != null) {
                                if ("onAdShow".equals(str2)) {
                                    interfaceC9401ju.mo33273vf(bundle);
                                } else if ("onAdClose".equals(str2)) {
                                    interfaceC9401ju.mo33271t();
                                } else if ("onVideoComplete".equals(str2)) {
                                    interfaceC9401ju.mo33269dt();
                                } else if ("onSkippedVideo".equals(str2)) {
                                    interfaceC9401ju.mo33270i();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    interfaceC9401ju.mo33268a();
                                } else if ("recycleRes".equals(str2)) {
                                    interfaceC9401ju.mo33272vf();
                                }
                            }
                        } catch (Throwable th) {
                            C8826qa.m41128t("MultiProcess", "fullScreen2 method " + str2 + " throws Exception :", th);
                        }
                    }
                    remoteCallbackListRemove.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackListRemove.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            C8826qa.m41128t("MultiProcess", "fullScreen1 method " + str2 + " throws Exception :", th2);
        }
    }
}

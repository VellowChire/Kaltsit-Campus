package com.byazt.urw;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.p575oy.InterfaceC9422z;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.urw.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2340, 15})
public class BinderC10268t extends AbstractBinderC10269vf {

    /* JADX INFO: renamed from: a */
    public static volatile BinderC10268t f46563a;

    /* JADX INFO: renamed from: vf */
    public static HashMap<String, RemoteCallbackList<InterfaceC9422z>> f46564vf = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static BinderC10268t m50267a() {
        if (f46563a == null) {
            synchronized (BinderC10268t.class) {
                try {
                    if (f46563a == null) {
                        f46563a = new BinderC10268t();
                    }
                } finally {
                }
            }
        }
        return f46563a;
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public void mo44642vf(String str, InterfaceC9422z interfaceC9422z) throws RemoteException {
        if (interfaceC9422z == null) {
            return;
        }
        RemoteCallbackList<InterfaceC9422z> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(interfaceC9422z);
        f46564vf.put(str, remoteCallbackList);
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public void mo44636vf(String str, int i) throws RemoteException {
        RemoteCallbackList<InterfaceC9422z> remoteCallbackListRemove = f46564vf.remove(str);
        if (remoteCallbackListRemove == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
        for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
            InterfaceC9422z interfaceC9422z = (InterfaceC9422z) remoteCallbackListRemove.getBroadcastItem(i2);
            if (interfaceC9422z != null) {
                if (i == 1) {
                    interfaceC9422z.mo33278vf();
                } else if (i == 2) {
                    interfaceC9422z.mo33276a();
                } else if (i == 3) {
                    interfaceC9422z.mo33277t();
                } else {
                    interfaceC9422z.mo33277t();
                }
            }
        }
        remoteCallbackListRemove.finishBroadcast();
        remoteCallbackListRemove.kill();
    }
}

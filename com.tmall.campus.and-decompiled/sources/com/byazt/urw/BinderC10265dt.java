package com.byazt.urw;

import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.p575oy.InterfaceC9402l;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;

/* JADX INFO: renamed from: com.byazt.urw.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2340, 71})
public class BinderC10265dt extends AbstractBinderC10269vf {

    /* JADX INFO: renamed from: a */
    public static volatile BinderC10265dt f46557a;

    /* JADX INFO: renamed from: vf */
    public static HashMap<String, RemoteCallbackList<InterfaceC9402l>> f46558vf = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public static BinderC10265dt m50260a() {
        if (f46557a == null) {
            synchronized (BinderC10265dt.class) {
                try {
                    if (f46557a == null) {
                        f46557a = new BinderC10265dt();
                    }
                } finally {
                }
            }
        }
        return f46557a;
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public void mo44639vf(String str, InterfaceC9402l interfaceC9402l) throws RemoteException {
        if (interfaceC9402l == null) {
            return;
        }
        RemoteCallbackList<InterfaceC9402l> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(interfaceC9402l);
        f46558vf.put(str, remoteCallbackList);
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public void mo44643vf(String str, String str2) throws RemoteException {
        RemoteCallbackList<InterfaceC9402l> remoteCallbackListRemove = f46558vf.remove(str);
        if (remoteCallbackListRemove == null) {
            return;
        }
        int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
        for (int i = 0; i < iBeginBroadcast; i++) {
            InterfaceC9402l interfaceC9402l = (InterfaceC9402l) remoteCallbackListRemove.getBroadcastItem(i);
            if (interfaceC9402l != null) {
                if (str2 == null) {
                    interfaceC9402l.mo33250vf();
                } else {
                    interfaceC9402l.mo33251vf(str2);
                }
            }
        }
        remoteCallbackListRemove.finishBroadcast();
        remoteCallbackListRemove.kill();
    }
}

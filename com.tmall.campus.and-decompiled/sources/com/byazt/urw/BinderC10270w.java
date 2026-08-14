package com.byazt.urw;

import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.p575oy.InterfaceC9403lg;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.urw.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2340, 80})
public class BinderC10270w extends AbstractBinderC10269vf {

    /* JADX INFO: renamed from: a */
    public static volatile BinderC10270w f46565a;

    /* JADX INFO: renamed from: vf */
    public static final Map<String, RemoteCallbackList<InterfaceC9403lg>> f46566vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a */
    public static BinderC10270w m50268a() {
        if (f46565a == null) {
            synchronized (BinderC10270w.class) {
                try {
                    if (f46565a == null) {
                        f46565a = new BinderC10270w();
                    }
                } finally {
                }
            }
        }
        return f46565a;
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public void mo44640vf(String str, InterfaceC9403lg interfaceC9403lg) throws RemoteException {
        RemoteCallbackList<InterfaceC9403lg> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(interfaceC9403lg);
        f46566vf.put(str, remoteCallbackList);
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: t */
    public Bundle mo44635t(String str, String str2, Bundle bundle) throws RemoteException {
        return m50269dt(str, str2, bundle);
    }

    /* JADX INFO: renamed from: dt */
    private synchronized Bundle m50269dt(String str, String str2, Bundle bundle) {
        Bundle bundle2;
        RemoteCallbackList<InterfaceC9403lg> remoteCallbackListRemove;
        bundle2 = new Bundle();
        try {
            Map<String, RemoteCallbackList<InterfaceC9403lg>> map = f46566vf;
            if (map != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackListRemove = map.remove(str);
                } else {
                    remoteCallbackListRemove = map.get(str);
                }
                if (remoteCallbackListRemove != null) {
                    int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            InterfaceC9403lg interfaceC9403lg = (InterfaceC9403lg) remoteCallbackListRemove.getBroadcastItem(i);
                            if (interfaceC9403lg != null && "getPlayAgainCondition".equals(str2)) {
                                bundle2 = interfaceC9403lg.mo33252vf(bundle.getInt("callback_extra_key_next_play_again_count"));
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    remoteCallbackListRemove.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackListRemove.kill();
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return bundle2;
    }
}

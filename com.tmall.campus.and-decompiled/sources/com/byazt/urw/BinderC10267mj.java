package com.byazt.urw;

import android.os.Bundle;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import com.byazt.p271az.C7127yq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.InterfaceC9410qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.urw.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2340, 120})
public class BinderC10267mj extends AbstractBinderC10269vf {

    /* JADX INFO: renamed from: a */
    public static volatile BinderC10267mj f46561a;

    /* JADX INFO: renamed from: vf */
    public static Map<String, RemoteCallbackList<InterfaceC9410qa>> f46562vf = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: a */
    public static BinderC10267mj m50263a() {
        if (f46561a == null) {
            synchronized (BinderC10267mj.class) {
                try {
                    if (f46561a == null) {
                        f46561a = new BinderC10267mj();
                    }
                } finally {
                }
            }
        }
        return f46561a;
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public synchronized void mo44641vf(String str, InterfaceC9410qa interfaceC9410qa) throws RemoteException {
        RemoteCallbackList<InterfaceC9410qa> remoteCallbackList = new RemoteCallbackList<>();
        remoteCallbackList.register(interfaceC9410qa);
        f46562vf.put(str, remoteCallbackList);
    }

    @Override // com.byazt.urw.AbstractBinderC10269vf, com.byazt.p575oy.InterfaceC9398h
    /* JADX INFO: renamed from: vf */
    public void mo44645vf(String str, String str2, Bundle bundle) throws RemoteException {
        m50265dt(str, str2, bundle);
    }

    /* JADX INFO: renamed from: dt */
    private synchronized void m50265dt(String str, String str2, Bundle bundle) {
        RemoteCallbackList<InterfaceC9410qa> remoteCallbackListRemove;
        RemoteCallbackList<InterfaceC9410qa> remoteCallbackListRemove2;
        try {
            if (f46562vf != null) {
                if ("recycleRes".equals(str2)) {
                    remoteCallbackListRemove = f46562vf.remove(str);
                    remoteCallbackListRemove2 = f46562vf.remove(C7127yq.m29113vf(str));
                } else {
                    remoteCallbackListRemove = f46562vf.get(str);
                    remoteCallbackListRemove2 = null;
                }
                if (remoteCallbackListRemove != null) {
                    int iBeginBroadcast = remoteCallbackListRemove.beginBroadcast();
                    for (int i = 0; i < iBeginBroadcast; i++) {
                        try {
                            InterfaceC9410qa interfaceC9410qa = (InterfaceC9410qa) remoteCallbackListRemove.getBroadcastItem(i);
                            if (interfaceC9410qa != null) {
                                if ("onAdShow".equals(str2)) {
                                    interfaceC9410qa.mo33261vf(bundle);
                                } else if ("onAdClose".equals(str2)) {
                                    interfaceC9410qa.mo33259t();
                                } else if ("onVideoComplete".equals(str2)) {
                                    interfaceC9410qa.mo33257dt();
                                } else if ("onVideoError".equals(str2)) {
                                    interfaceC9410qa.mo33258i();
                                } else if ("onAdVideoBarClick".equals(str2)) {
                                    interfaceC9410qa.mo33256a();
                                } else if ("onRewardVerify".equals(str2)) {
                                    m50266vf(interfaceC9410qa, bundle);
                                } else if ("onRewardArrived".equals(str2)) {
                                    m50264a(interfaceC9410qa, bundle);
                                } else if ("onSkippedVideo".equals(str2)) {
                                    interfaceC9410qa.mo33264w();
                                } else if ("recycleRes".equals(str2)) {
                                    interfaceC9410qa.mo33260vf();
                                }
                            }
                        } catch (Throwable th) {
                            C8826qa.m41128t("MultiProcess", "reward1 '" + str2 + "'  throws Exception :", th);
                        }
                    }
                    remoteCallbackListRemove.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackListRemove.kill();
                    }
                }
                if (remoteCallbackListRemove2 != null) {
                    int iBeginBroadcast2 = remoteCallbackListRemove2.beginBroadcast();
                    for (int i2 = 0; i2 < iBeginBroadcast2; i2++) {
                        try {
                            InterfaceC9410qa interfaceC9410qa2 = (InterfaceC9410qa) remoteCallbackListRemove2.getBroadcastItem(i2);
                            if (interfaceC9410qa2 != null && "recycleRes".equals(str2)) {
                                interfaceC9410qa2.mo33260vf();
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    remoteCallbackListRemove2.finishBroadcast();
                    if ("recycleRes".equals(str2)) {
                        remoteCallbackListRemove2.kill();
                    }
                }
            }
        } catch (Throwable th2) {
            C8826qa.m41128t("MultiProcess", "reward2 '" + str2 + "'  throws Exception :", th2);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m50266vf(InterfaceC9410qa interfaceC9410qa, Bundle bundle) throws RemoteException {
        boolean z = bundle.getBoolean("callback_extra_key_reward_valid");
        int i = bundle.getInt("callback_extra_key_reward_amount");
        String string = bundle.getString("callback_extra_key_reward_name");
        int i2 = bundle.getInt("callback_extra_key_error_code");
        String string2 = bundle.getString("callback_extra_key_error_msg");
        interfaceC9410qa.mo33263vf(z, i, string != null ? string : "", i2, string2 != null ? string2 : "");
    }

    /* JADX INFO: renamed from: a */
    private void m50264a(InterfaceC9410qa interfaceC9410qa, Bundle bundle) throws RemoteException {
        boolean z = bundle.getBoolean("callback_extra_key_reward_valid");
        int i = bundle.getInt("callback_extra_key_reward_type");
        interfaceC9410qa.mo33262vf(z, i, C11136po.m54550vf(i, bundle));
    }
}

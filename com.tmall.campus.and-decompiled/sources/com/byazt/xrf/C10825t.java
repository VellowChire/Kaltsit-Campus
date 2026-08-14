package com.byazt.xrf;

import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.InterfaceC10764dt;
import com.bytedance.pangle.ZeusPluginStateListener;

/* JADX INFO: renamed from: com.byazt.xrf.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2273, 15})
public class C10825t extends ZeusPluginStateListener {

    /* JADX INFO: renamed from: a */
    public final int f49327a;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC10764dt f49328vf;

    public C10825t(InterfaceC10764dt interfaceC10764dt, int i) {
        this.f49328vf = interfaceC10764dt;
        this.f49327a = i;
    }

    /* JADX INFO: renamed from: vf */
    public int m52903vf() {
        return this.f49327a;
    }

    @Override // com.bytedance.pangle.ZeusPluginStateListener
    public void onStateChangeOnCurThread(String str, int i, Object... objArr) {
        if (i == 5 || i == 7 || i == 6) {
            String strValueOf = "";
            if (objArr != null) {
                try {
                    if (objArr.length > 0) {
                        strValueOf = String.valueOf(objArr[0]);
                    }
                } catch (RemoteException unused) {
                    return;
                }
            }
            this.f49328vf.mo52827vf(str, i, strValueOf);
        }
    }
}

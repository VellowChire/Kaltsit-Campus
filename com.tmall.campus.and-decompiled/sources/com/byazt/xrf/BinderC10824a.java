package com.byazt.xrf;

import android.os.RemoteException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xml.InterfaceC10764dt;
import com.byazt.xml.InterfaceC10767h;

/* JADX INFO: renamed from: com.byazt.xrf.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2273, 63})
public class BinderC10824a extends InterfaceC10764dt.vf {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC10767h f49326vf;

    public BinderC10824a(InterfaceC10767h interfaceC10767h) {
        this.f49326vf = interfaceC10767h;
    }

    @Override // com.byazt.xml.InterfaceC10764dt
    /* JADX INFO: renamed from: vf */
    public void mo52827vf(String str, int i, String str2) throws RemoteException {
        InterfaceC10767h interfaceC10767h = this.f49326vf;
        if (interfaceC10767h != null) {
            interfaceC10767h.mo43017vf(str, i, str2);
        }
    }
}

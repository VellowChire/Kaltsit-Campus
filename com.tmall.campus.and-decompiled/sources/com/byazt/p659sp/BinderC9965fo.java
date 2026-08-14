package com.byazt.p659sp;

import android.os.Bundle;
import android.os.RemoteException;
import com.byazt.kun.InterfaceC8703vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 88})
public class BinderC9965fo extends InterfaceC8703vf.vf {

    /* JADX INFO: renamed from: vf */
    public volatile String f44850vf = "";

    @Override // com.byazt.kun.InterfaceC8703vf
    /* JADX INFO: renamed from: vf */
    public void mo40344vf(int i, long j, boolean z, float f, double d, String str) throws RemoteException {
    }

    @Override // com.byazt.kun.InterfaceC8703vf
    /* JADX INFO: renamed from: vf */
    public void mo40345vf(int i, Bundle bundle) throws RemoteException {
        if (i != 0 || bundle == null) {
            return;
        }
        this.f44850vf = bundle.getString("oa_id_flag");
    }

    /* JADX INFO: renamed from: vf */
    public String m48111vf() {
        return this.f44850vf;
    }
}

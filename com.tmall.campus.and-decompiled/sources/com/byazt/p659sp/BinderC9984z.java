package com.byazt.p659sp;

import android.os.Bundle;
import android.os.RemoteException;
import com.byazt.kun.InterfaceC8703vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.sp.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class BinderC9984z extends InterfaceC8703vf.vf {

    /* JADX INFO: renamed from: vf */
    public volatile boolean f44907vf = false;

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
        this.f44907vf = bundle.getBoolean("oa_id_limit_state");
    }

    /* JADX INFO: renamed from: vf */
    public boolean m48167vf() {
        return this.f44907vf;
    }
}

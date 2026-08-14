package com.byazt.p369fl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.fl.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 705, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class HandlerC7792g extends Handler {

    /* JADX INFO: renamed from: vf */
    public final WeakReference<vf> f33273vf;

    /* JADX INFO: renamed from: com.byazt.fl.g$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo34317vf(Message message);
    }

    public HandlerC7792g(Looper looper, vf vfVar) {
        super(looper);
        this.f33273vf = new WeakReference<>(vfVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        vf vfVar = this.f33273vf.get();
        if (vfVar == null || message == null) {
            return;
        }
        vfVar.mo34317vf(message);
    }
}

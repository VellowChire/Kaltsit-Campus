package com.byazt.p384gb;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.byazt.gb.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 988, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class HandlerC7960y extends Handler {

    /* JADX INFO: renamed from: vf */
    public final WeakReference<vf> f34318vf;

    /* JADX INFO: renamed from: com.byazt.gb.y$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo32724vf(Message message);
    }

    public HandlerC7960y(Looper looper, vf vfVar) {
        super(looper);
        this.f34318vf = new WeakReference<>(vfVar);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        vf vfVar = this.f34318vf.get();
        if (vfVar == null || message == null) {
            return;
        }
        vfVar.mo32724vf(message);
    }
}

package com.byazt.p340e;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.byazt.p356et.C7702vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.AbstractC9020vf;
import com.byazt.p532mx.CSJDownloadService;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.e.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C7610y extends AbstractC9020vf {

    /* JADX INFO: renamed from: i */
    public static final String f32446i = "y";

    @Override // com.byazt.p532mx.AbstractC9020vf
    public void startService(Context context, ServiceConnection serviceConnection) {
        try {
            context.startService(new Intent(context, (Class<?>) CSJDownloadService.class));
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    @Override // com.byazt.p532mx.AbstractC9020vf
    public void stopService(Context context, ServiceConnection serviceConnection) {
        context.stopService(new Intent(context, (Class<?>) CSJDownloadService.class));
        this.f40115a = false;
    }

    @Override // com.byazt.p532mx.AbstractC9020vf, com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: t */
    public void mo32951t() {
        if (C7702vf.m33461vf(262144)) {
            this.f40115a = true;
            this.f40116dt = false;
            if (C8763vf.m40744vf()) {
                C8763vf.m40734a(f32446i, "onStartCommandOnMainThread");
            }
        }
    }

    @Override // com.byazt.p532mx.AbstractC9020vf, com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo32952vf(Intent intent, int i, int i2) {
        if (C8763vf.m40744vf()) {
            C8763vf.m40734a(f32446i, "onStartCommand");
        }
        if (!C7702vf.m33461vf(262144)) {
            this.f40115a = true;
        }
        m42308i();
    }
}

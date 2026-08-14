package com.byazt.efs;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.efs.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT, 16})
public class C7629vf extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public vf f32483a;

    /* JADX INFO: renamed from: vf */
    public Context f32484vf;

    /* JADX INFO: renamed from: com.byazt.efs.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo33041vf(int i);
    }

    public C7629vf(Context context, Handler handler, vf vfVar) {
        super(handler);
        this.f32484vf = context;
        this.f32483a = vfVar;
    }

    @Override // android.database.ContentObserver
    public void onChange(final boolean z, final Uri uri) {
        super.onChange(z, uri);
        C8075y.m36204vf(new AbstractRunnableC10183mj("brightness onChange") { // from class: com.byazt.efs.vf.1
            @Override // java.lang.Runnable
            public void run() {
                if (uri.equals(Settings.System.getUriFor("screen_brightness"))) {
                    try {
                        int i = Settings.System.getInt(C7629vf.this.f32484vf.getContentResolver(), "screen_brightness", 0);
                        if (C7629vf.this.f32483a != null) {
                            C7629vf.this.f32483a.mo33041vf(i);
                        }
                    } catch (Throwable th) {
                        C8826qa.m41125dt("BrightnessObserver", "get screen brightness error: ".concat(String.valueOf(th)));
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m33040vf() {
        this.f32484vf.getContentResolver().registerContentObserver(Settings.System.getUriFor("screen_brightness"), true, this);
    }

    /* JADX INFO: renamed from: a */
    public void m33039a() {
        this.f32484vf.getContentResolver().unregisterContentObserver(this);
    }
}

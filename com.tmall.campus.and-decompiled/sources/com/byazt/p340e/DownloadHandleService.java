package com.byazt.p340e;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 2130})
public class DownloadHandleService extends Service {

    /* JADX INFO: renamed from: vf */
    public static final String f32344vf = "DownloadHandleService";

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C9018t.m42271vf(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        m32673vf(intent);
        return 2;
    }

    /* JADX INFO: renamed from: vf */
    private void m32673vf(Intent intent) {
        final int intExtra;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action) || (intExtra = intent.getIntExtra("extra_download_id", 0)) == 0) {
            return;
        }
        if (action.equals("com.ss.android.downloader.action.DOWNLOAD_WAKEUP")) {
            C9018t.m42239l().execute(new Runnable() { // from class: com.byazt.e.DownloadHandleService.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C9006dt.m42128vf().m42153lg(intExtra);
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                    }
                }
            });
        } else if (action.equals("com.ss.android.downloader.action.PROCESS_NOTIFY")) {
            C9006dt.m42128vf().m42139cz(intExtra);
        } else if (action.equals("com.ss.android.downloader.action.MULTI_PROCESS_NOTIFY")) {
            C9018t.m42208a();
        }
    }
}

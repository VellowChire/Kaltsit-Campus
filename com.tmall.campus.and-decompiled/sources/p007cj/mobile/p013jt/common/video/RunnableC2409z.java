package p007cj.mobile.p013jt.common.video;

import android.media.MediaPlayer;
import android.util.Log;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.AdSettings;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.z */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2409z implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f3474a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2385h0 f3475b;

    public RunnableC2409z(C2385h0 c2385h0, String str) {
        this.f3475b = c2385h0;
        this.f3474a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f3475b.f3398l == null) {
                C2168a.m1336a("PlayerController", "MediaPlayer is null, initializing...");
                this.f3475b.m1584d();
            }
            MediaPlayer mediaPlayer = this.f3475b.f3398l;
            if (mediaPlayer == null) {
                C2168a.m1339b("PlayerController", "MediaPlayer initialization failed");
                C2385h0 c2385h0 = this.f3475b;
                c2385h0.getClass();
                c2385h0.m1563a(new RunnableC2406w(c2385h0, -1, "播放器初始化失败"));
                return;
            }
            try {
                mediaPlayer.reset();
            } catch (Exception e) {
                if (AdSettings.isDebug()) {
                    Log.w("PlayerController", C2168a.m1340c("Reset MediaPlayer failed"), e);
                }
            }
            this.f3475b.f3398l.setAudioStreamType(3);
            C2385h0 c2385h02 = this.f3475b;
            c2385h02.f3398l.setOnPreparedListener(c2385h02);
            C2385h0 c2385h03 = this.f3475b;
            c2385h03.f3398l.setOnCompletionListener(c2385h03);
            C2385h0 c2385h04 = this.f3475b;
            c2385h04.f3398l.setOnBufferingUpdateListener(c2385h04);
            C2385h0 c2385h05 = this.f3475b;
            c2385h05.f3398l.setOnSeekCompleteListener(c2385h05);
            C2385h0 c2385h06 = this.f3475b;
            c2385h06.f3398l.setOnErrorListener(c2385h06);
            C2385h0 c2385h07 = this.f3475b;
            c2385h07.f3398l.setOnInfoListener(c2385h07);
            C2385h0 c2385h08 = this.f3475b;
            c2385h08.f3398l.setOnVideoSizeChangedListener(c2385h08);
            this.f3475b.f3398l.setScreenOnWhilePlaying(true);
            C2385h0 c2385h09 = this.f3475b;
            if (c2385h09.f3399m != null) {
                C2168a.m1336a("PlayerController", "Setting surface for TextureView");
                C2385h0 c2385h010 = this.f3475b;
                c2385h010.f3398l.setSurface(c2385h010.f3399m);
            } else if (c2385h09.f3346a == null) {
                C2168a.m1341c("PlayerController", "No surface available, waiting for surface creation");
                this.f3475b.f3400n = this.f3474a;
                return;
            } else {
                C2168a.m1336a("PlayerController", "Setting display for SurfaceView");
                C2385h0 c2385h011 = this.f3475b;
                c2385h011.f3398l.setDisplay(c2385h011.f3346a);
            }
            C2168a.m1336a("PlayerController", "Setting data source: " + this.f3474a);
            this.f3475b.f3398l.setDataSource(this.f3474a);
            C2168a.m1336a("PlayerController", "Starting async prepare");
            this.f3475b.f3398l.prepareAsync();
        } catch (Exception e2) {
            C2168a.m1337a("PlayerController", "setDataSource error: " + e2.getMessage(), e2);
            C2385h0 c2385h012 = this.f3475b;
            String str = "设置数据源失败: " + e2.getMessage();
            c2385h012.getClass();
            c2385h012.m1563a(new RunnableC2406w(c2385h012, -1, str));
        }
    }
}

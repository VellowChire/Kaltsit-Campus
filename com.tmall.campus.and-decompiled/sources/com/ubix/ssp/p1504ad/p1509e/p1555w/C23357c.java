package com.ubix.ssp.p1504ad.p1509e.p1555w;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.p1574uc.webview.export.media.CommandID;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23357c extends AbstractTextureViewSurfaceTextureListenerC23356b implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnVideoSizeChangedListener {

    /* JADX INFO: renamed from: g */
    private MediaPlayer f73100g;

    /* JADX INFO: renamed from: h */
    private boolean f73101h;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f73102a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f73103b;

        public a(int i, int i2) {
            this.f73102a = i;
            this.f73103b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.m80340f() != null) {
                C23357c.this.m80340f().getMediaPlayerCallback().m80377c(this.f73102a, this.f73103b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f73105a;

        public b(int i) {
            this.f73105a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.m80340f() != null) {
                C23357c.this.m80340f().getMediaPlayerCallback().m80370a(this.f73105a);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$c */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.m80340f() != null) {
                C23357c.this.m80340f().getMediaPlayerCallback().m80373b();
                C23357c.this.m80340f().getMediaPlayerCallback().m80374b(9090, 9090);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.m80340f() != null) {
                C23357c.this.m80340f().getMediaPlayerCallback().m80372a(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$e */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f73109a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f73110b;

        public e(int i, int i2) {
            this.f73109a = i;
            this.f73110b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.m80340f() != null) {
                C23357c.this.m80340f().getMediaPlayerCallback().m80374b(this.f73109a, this.f73110b);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$f */
    public class f implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23355a f73112a;

        public f(C23355a c23355a) {
            this.f73112a = c23355a;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C23357c.this.f73100g == null) {
                    return;
                }
                Method declaredMethod = MediaPlayer.class.getDeclaredMethod(CommandID.setDataSource, String.class, Map.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(C23357c.this.f73100g, this.f73112a.m80324a().toString(), this.f73112a.f73092d);
                C23357c.this.f73100g.prepareAsync();
                C23357c.this.f73101h = true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$g */
    public class g implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SurfaceTexture f73114a;

        public g(SurfaceTexture surfaceTexture) {
            this.f73114a = surfaceTexture;
        }

        @Override // java.lang.Runnable
        public void run() {
            SurfaceTexture surfaceTexture = this.f73114a;
            AbstractTextureViewSurfaceTextureListenerC23356b.f73094a = surfaceTexture;
            if (surfaceTexture != null) {
                C23357c.this.m80341a(new Surface(AbstractTextureViewSurfaceTextureListenerC23356b.f73094a));
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$h */
    public class h implements Runnable {
        public h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23357c c23357c = C23357c.this;
            c23357c.onError(c23357c.f73100g, -1, -1);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$i */
    public class i implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ SurfaceHolder f73117a;

        public i(SurfaceHolder surfaceHolder) {
            this.f73117a = surfaceHolder;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23357c.this.f73100g.setDisplay(this.f73117a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$j */
    public class j implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f73119a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f73120b;

        public j(int i, int i2) {
            this.f73119a = i;
            this.f73120b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            C23357c c23357c = C23357c.this;
            c23357c.onVideoSizeChanged(c23357c.f73100g, this.f73119a, this.f73120b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$k */
    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23357c.this.f73100g = new MediaPlayer();
                C23357c.this.f73100g.setAudioStreamType(3);
                C23357c.this.f73100g.setVolume(0.0f, 0.0f);
                C23357c.this.f73100g.setOnPreparedListener(C23357c.this);
                C23357c.this.f73100g.setOnCompletionListener(C23357c.this);
                C23357c.this.f73100g.setOnBufferingUpdateListener(C23357c.this);
                C23357c.this.f73100g.setScreenOnWhilePlaying(true);
                C23357c.this.f73100g.setOnSeekCompleteListener(C23357c.this);
                C23357c.this.f73100g.setOnErrorListener(C23357c.this);
                C23357c.this.f73100g.setOnInfoListener(C23357c.this);
                C23357c.this.f73100g.setOnVideoSizeChangedListener(C23357c.this);
                if (C23357c.this.m80340f().f73156h == null || C23357c.this.m80340f().f73156h.m80324a() == null || C23357c.this.f73100g == null || C23357c.this.f73101h) {
                    return;
                }
                C23357c c23357c = C23357c.this;
                c23357c.mo80329a(c23357c.m80340f().f73156h);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$l */
    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C23357c c23357c = C23357c.this;
            c23357c.onError(c23357c.f73100g, -1, -1);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$m */
    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.f73100g == null || C23357c.this.m80340f() == null || !C23357c.this.m80340f().mo80348f()) {
                return;
            }
            C23357c.this.f73100g.start();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$n */
    public class n implements Runnable {
        public n() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.m80340f() != null) {
                C23357c.this.m80340f().m80365k();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$o */
    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C23357c.this.f73100g != null) {
                    C23357c.this.f73100g.pause();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$p */
    public class p implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f73127a;

        public p(long j) {
            this.f73127a = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C23357c.this.f73100g != null) {
                    C23357c.this.f73100g.seekTo((int) this.f73127a, 2);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$q */
    public class q implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MediaPlayer f73129a;

        public q(MediaPlayer mediaPlayer) {
            this.f73129a = mediaPlayer;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f73129a.reset();
                this.f73129a.release();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$r */
    public class r implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float f73131a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ float f73132b;

        public r(float f, float f2) {
            this.f73131a = f;
            this.f73132b = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            if (C23357c.this.f73100g != null) {
                C23357c.this.f73100g.setVolume(this.f73131a, this.f73132b);
                str = "---setVolume";
            } else {
                str = "--mediaPlayer---null";
            }
            C23329t.m80216b(str);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$s */
    public class s implements Runnable {
        public s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.m80340f() != null) {
                C23357c.this.m80340f().getMediaPlayerCallback().m80369a();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.c$t */
    public class t implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f73135a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f73136b;

        public t(int i, int i2) {
            this.f73135a = i;
            this.f73136b = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23357c.this.m80340f() != null) {
                C23357c.this.m80340f().getMediaPlayerCallback().m80371a(this.f73135a, this.f73136b);
            }
        }
    }

    public C23357c(AbstractViewOnClickListenerC23359e abstractViewOnClickListenerC23359e) {
        super(abstractViewOnClickListenerC23359e);
        this.f73101h = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public AbstractViewOnClickListenerC23359e m80340f() {
        return this.f73099f.get();
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: a */
    public long mo80326a() {
        if (this.f73100g != null) {
            try {
                return r0.getCurrentPosition();
            } catch (Exception e2) {
                C23329t.m80220d(e2.toString());
            }
        }
        return -1L;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: a */
    public void mo80327a(float f2, float f3) {
        if (this.f73097d == null) {
            C23329t.m80216b("---mMediaHandler null");
        } else {
            this.f73098e.post(new r(f2, f3));
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: a */
    public void mo80328a(long j2) {
        this.f73097d.post(new p(j2));
    }

    /* JADX INFO: renamed from: a */
    public void m80341a(Surface surface) {
        try {
            this.f73100g.setSurface(surface);
        } catch (Throwable th) {
            C23329t.m80220d(th.toString());
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: a */
    public synchronized void mo80329a(C23355a c23355a) {
        Handler handler = this.f73097d;
        if (handler == null) {
            return;
        }
        handler.post(new f(c23355a));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: a */
    public void mo80330a(boolean z) {
        if (z) {
            try {
                mo80327a(0.0f, 0.0f);
            } catch (Exception e2) {
                e2.printStackTrace();
                Handler handler = this.f73098e;
                if (handler != null) {
                    handler.post(new n());
                    return;
                }
                return;
            }
        }
        this.f73097d.post(new m());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: b */
    public long mo80331b() {
        if (this.f73100g != null) {
            return r0.getDuration();
        }
        return 0L;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: c */
    public boolean mo80332c() {
        return this.f73101h;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: d */
    public void mo80333d() {
        try {
            Handler handler = this.f73097d;
            if (handler != null) {
                handler.post(new o());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1555w.AbstractTextureViewSurfaceTextureListenerC23356b
    /* JADX INFO: renamed from: e */
    public void mo80334e() {
        MediaPlayer mediaPlayer;
        C23329t.m80216b("notifyVideoRelease " + hashCode());
        try {
            Handler handler = this.f73097d;
            if (handler == null || this.f73096c == null || (mediaPlayer = this.f73100g) == null) {
                return;
            }
            AbstractTextureViewSurfaceTextureListenerC23356b.f73094a = null;
            this.f73095b = null;
            handler.post(new q(mediaPlayer));
            this.f73100g = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m80342g() {
        mo80334e();
        HandlerThread handlerThread = new HandlerThread("UbiXVideo");
        this.f73096c = handlerThread;
        handlerThread.start();
        this.f73097d = new Handler(this.f73096c.getLooper());
        this.f73098e = new Handler();
        this.f73097d.post(new k());
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
        this.f73098e.post(new b(i2));
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        this.f73098e.post(new d());
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        this.f73098e.post(new t(i2, i3));
        return true;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
        C23329t.m80212a("onInfo what= " + i2 + ";extra= " + i3);
        this.f73098e.post(new e(i2, i3));
        return false;
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        this.f73098e.post(new s());
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        this.f73098e.post(new c());
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        if (AbstractTextureViewSurfaceTextureListenerC23356b.f73094a == null) {
            AbstractTextureViewSurfaceTextureListenerC23356b.f73094a = surfaceTexture;
            m80342g();
            this.f73097d.post(new g(surfaceTexture));
            return;
        }
        try {
            if (AbstractTextureViewSurfaceTextureListenerC23356b.f73094a.isReleased()) {
                AbstractTextureViewSurfaceTextureListenerC23356b.f73094a = surfaceTexture;
            }
            if (AbstractTextureViewSurfaceTextureListenerC23356b.f73094a != null) {
                m80341a(new Surface(AbstractTextureViewSurfaceTextureListenerC23356b.f73094a));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        AbstractTextureViewSurfaceTextureListenerC23356b.f73094a = null;
        this.f73101h = false;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
        this.f73098e.post(new a(i2, i3));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i2, int i3, int i4) {
        this.f73097d.post(new j(i3, i4));
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        SurfaceHolder surfaceHolder2 = this.f73095b;
        if (surfaceHolder2 == null) {
            this.f73095b = surfaceHolder;
            m80342g();
            this.f73097d.post(new i(surfaceHolder));
        } else if (surfaceHolder2 != surfaceHolder) {
            this.f73095b = surfaceHolder;
            this.f73100g.setDisplay(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        C23329t.m80216b("surfaceDestroyed");
        this.f73095b = null;
        this.f73101h = false;
    }
}

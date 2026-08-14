package com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.beizi.fusion.AbstractC6318jn;
import com.beizi.fusion.AbstractC6821zi;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6013aq;
import com.beizi.fusion.C6310jf;
import com.beizi.fusion.EnumC6579sh;
import com.beizi.fusion.InterfaceC6309je;
import com.beizi.fusion.InterfaceC6338kf;
import com.beizi.fusion.InterfaceC6437ne;
import com.beizi.fusion.InterfaceC6465oe;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.VideoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.view.ViewModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ScopeVideoView extends ScopeViewGroup {

    /* JADX INFO: renamed from: e */
    private VideoView f23002e;

    /* JADX INFO: renamed from: f */
    private MediaPlayer f23003f;

    /* JADX INFO: renamed from: g */
    private ImageView f23004g;

    /* JADX INFO: renamed from: h */
    private ImageView f23005h;

    /* JADX INFO: renamed from: i */
    private ProgressBar f23006i;

    /* JADX INFO: renamed from: j */
    private EnumC6051i f23007j;

    /* JADX INFO: renamed from: k */
    private ImageView f23008k;

    /* JADX INFO: renamed from: l */
    private View f23009l;

    /* JADX INFO: renamed from: m */
    private int f23010m;

    /* JADX INFO: renamed from: n */
    private boolean f23011n;

    /* JADX INFO: renamed from: o */
    private boolean f23012o;

    /* JADX INFO: renamed from: p */
    private boolean f23013p;

    /* JADX INFO: renamed from: q */
    private boolean f23014q;

    /* JADX INFO: renamed from: r */
    private C6050h f23015r;

    /* JADX INFO: renamed from: s */
    private InterfaceC6046d f23016s;

    /* JADX INFO: renamed from: t */
    private final C6052j f23017t;

    /* JADX INFO: renamed from: u */
    private final C6310jf f23018u;

    /* JADX INFO: renamed from: v */
    private final C6049g f23019v;

    /* JADX INFO: renamed from: w */
    private final Handler f23020w;

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class HandlerC6043a extends Handler {
        public HandlerC6043a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1 && ScopeVideoView.this.f23002e != null && (message.obj instanceof File)) {
                ScopeVideoView.this.f23002e.setVideoPath(((File) message.obj).getAbsolutePath());
                ScopeVideoView.this.m19812a((File) message.obj);
            }
            if (message.what == 2 && ScopeVideoView.this.f23002e != null && (message.obj instanceof String)) {
                ScopeVideoView.this.f23002e.setVideoURI(Uri.parse((String) message.obj));
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC6044b implements View.OnClickListener {
        public ViewOnClickListenerC6044b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScopeVideoView.this.mo19613h();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC6045c implements View.OnClickListener {

        /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6047e {
            public a() {
            }

            @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView.InterfaceC6047e
            /* JADX INFO: renamed from: a */
            public void mo19619a(boolean z) {
                if (z) {
                    ScopeVideoView.this.f23008k.setImageResource(C5985R.drawable.asnp_voice_off);
                } else {
                    ScopeVideoView.this.f23008k.setImageResource(C5985R.drawable.asnp_voice_on);
                }
            }
        }

        public ViewOnClickListenerC6045c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ScopeVideoView.this.switchVoice(new a());
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6046d {
        /* JADX INFO: renamed from: a */
        boolean mo19845a();

        /* JADX INFO: renamed from: b */
        boolean mo19846b();

        /* JADX INFO: renamed from: c */
        boolean mo19847c();

        /* JADX INFO: renamed from: d */
        int mo19848d();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6047e {
        /* JADX INFO: renamed from: a */
        void mo19619a(boolean z);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class C6049g {

        /* JADX INFO: renamed from: a */
        private final ScopeVideoView f23027a;

        public /* synthetic */ C6049g(ScopeVideoView scopeVideoView, HandlerC6043a handlerC6043a) {
            this(scopeVideoView);
        }

        private C6049g(ScopeVideoView scopeVideoView) {
            this.f23027a = scopeVideoView;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class C6050h {

        /* JADX INFO: renamed from: a */
        private final MediaPlayer f23028a;

        /* JADX INFO: renamed from: c */
        private final C6310jf f23030c;

        /* JADX INFO: renamed from: e */
        private final b f23032e;

        /* JADX INFO: renamed from: f */
        private View f23033f;

        /* JADX INFO: renamed from: g */
        private Handler f23034g;

        /* JADX INFO: renamed from: b */
        private final int f23029b = 1;

        /* JADX INFO: renamed from: h */
        private boolean f23035h = false;

        /* JADX INFO: renamed from: d */
        private final HandlerThread f23031d = new HandlerThread("VideoProgressHandlerThread");

        /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$h$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends Handler {
            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    if (C6050h.this.f23028a != null) {
                        C6050h c6050h = C6050h.this;
                        int iM19856b = c6050h.m19856b(c6050h.f23028a);
                        if (C6050h.this.f23030c != null) {
                            C6050h.this.f23030c.m22421a(InterfaceC6338kf.a.VIDEO_PROCESS, C6050h.this.f23033f, Integer.valueOf(iM19856b));
                        }
                        if (C6050h.this.f23032e != null) {
                            C6050h.this.f23032e.mo19867a(iM19856b);
                        }
                        if (iM19856b < C6050h.this.f23028a.getDuration()) {
                            C6050h.this.m19860c();
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$h$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public interface b {
            /* JADX INFO: renamed from: a */
            void mo19867a(int i);
        }

        public C6050h(View view, MediaPlayer mediaPlayer, C6310jf c6310jf, b bVar) {
            this.f23028a = mediaPlayer;
            this.f23033f = view;
            this.f23030c = c6310jf;
            this.f23032e = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public int m19856b(MediaPlayer mediaPlayer) {
            if (mediaPlayer == null) {
                return 0;
            }
            try {
                return mediaPlayer.getCurrentPosition();
            } catch (IllegalStateException unused) {
                return 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m19860c() {
            Handler handler;
            if (!m19855a(this.f23028a) || (handler = this.f23034g) == null) {
                return;
            }
            handler.sendEmptyMessageDelayed(1, 1000L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m19862d() {
            if (this.f23035h) {
                return;
            }
            this.f23035h = true;
            this.f23031d.start();
            this.f23034g = new a(this.f23031d.getLooper());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m19854a() {
            Handler handler = this.f23034g;
            if (handler == null || !handler.hasMessages(1)) {
                return;
            }
            this.f23034g.removeMessages(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m19858b() {
            this.f23035h = false;
            this.f23031d.quitSafely();
            Handler handler = this.f23034g;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            this.f23033f = null;
        }

        /* JADX INFO: renamed from: a */
        private boolean m19855a(MediaPlayer mediaPlayer) {
            if (mediaPlayer == null) {
                return false;
            }
            try {
                return mediaPlayer.isPlaying();
            } catch (IllegalStateException unused) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum EnumC6051i {
        VIDEO_PLAYING,
        VIDEO_PAUSE,
        VIDEO_STANDBY,
        VIDEO_IDLE,
        VIDEO_RESUME
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6052j implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {

        /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$j$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements C6050h.b {

            /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public class RunnableC25922a implements Runnable {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ int f23045a;

                public RunnableC25922a(int i) {
                    this.f23045a = i;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ScopeVideoView.this.f23006i.setProgress(this.f23045a);
                }
            }

            public a() {
            }

            @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView.C6050h.b
            /* JADX INFO: renamed from: a */
            public void mo19867a(int i) {
                ScopeVideoView.this.f23006i.post(new RunnableC25922a(i));
            }
        }

        private C6052j() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            ScopeVideoView.this.f23011n = true;
            ScopeVideoView.this.f23010m = 0;
            ScopeVideoView.this.f23018u.m22421a(InterfaceC6338kf.a.VIDEO_FINISHED, ScopeVideoView.this, Integer.valueOf(mediaPlayer.getDuration()));
            ScopeVideoView.this.f23007j = EnumC6051i.VIDEO_STANDBY;
            if (ScopeVideoView.this.f23004g.getVisibility() != 0 && (ScopeVideoView.this.f23016s == null || ScopeVideoView.this.f23016s.mo19846b())) {
                ScopeVideoView.this.f23004g.setVisibility(0);
                ScopeVideoView.this.f23004g.setImageResource(C5985R.drawable.asnp_video_replay_icon);
            }
            ScopeVideoView.this.m19825e();
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            ScopeVideoView.this.m19840m();
            C6310jf c6310jf = ScopeVideoView.this.f23018u;
            InterfaceC6338kf.a aVar = InterfaceC6338kf.a.VIDEO_ERROR;
            ScopeVideoView scopeVideoView = ScopeVideoView.this;
            c6310jf.m22421a(aVar, scopeVideoView, Integer.valueOf(scopeVideoView.m19801a(mediaPlayer)));
            return true;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            if (ScopeVideoView.this.f23009l != null) {
                ScopeVideoView scopeVideoView = ScopeVideoView.this;
                scopeVideoView.removeView(scopeVideoView.f23009l);
            }
            ScopeVideoView.this.f23003f = mediaPlayer;
            ScopeVideoView scopeVideoView2 = ScopeVideoView.this;
            scopeVideoView2.f23015r = new C6050h(scopeVideoView2, mediaPlayer, scopeVideoView2.f23018u, new a());
            ScopeVideoView.this.f23015r.m19862d();
            ScopeVideoView.this.f23006i.setMax(mediaPlayer.getDuration());
            if (ScopeVideoView.this.f23012o) {
                mediaPlayer.setVolume(0.0f, 0.0f);
            } else {
                mediaPlayer.setVolume(1.0f, 1.0f);
            }
            if (ScopeVideoView.this.f23007j == EnumC6051i.VIDEO_IDLE) {
                ScopeVideoView.this.f23007j = EnumC6051i.VIDEO_STANDBY;
            }
            ScopeVideoView.this.f23003f.seekTo(ScopeVideoView.this.f23010m, 3);
            if (ScopeVideoView.this.f23007j == EnumC6051i.VIDEO_RESUME) {
                ScopeVideoView.this.f23007j = EnumC6051i.VIDEO_STANDBY;
                ScopeVideoView.this.m19832i();
            } else if (!ScopeVideoView.this.m19823d()) {
                ScopeVideoView.this.f23004g.setImageResource(R.drawable.ic_media_play);
            } else {
                ScopeVideoView.this.m19819c();
                ScopeVideoView.this.m19832i();
            }
        }

        public /* synthetic */ C6052j(ScopeVideoView scopeVideoView, HandlerC6043a handlerC6043a) {
            this();
        }
    }

    public ScopeVideoView(Context context) {
        super(context);
        this.f23007j = EnumC6051i.VIDEO_IDLE;
        this.f23010m = 0;
        this.f23011n = false;
        this.f23012o = false;
        this.f23013p = false;
        this.f23014q = false;
        HandlerC6043a handlerC6043a = null;
        this.f23017t = new C6052j(this, handlerC6043a);
        this.f23018u = new C6310jf();
        this.f23019v = new C6049g(this, handlerC6043a);
        this.f23020w = new HandlerC6043a(Looper.getMainLooper());
        m19827f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlayVideoFilePath(File file) {
        if (!m19828g()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = file;
            this.f23020w.sendMessage(messageObtain);
            return;
        }
        VideoView videoView = this.f23002e;
        if (videoView != null) {
            videoView.setVideoPath(file.getAbsolutePath());
            m19812a(file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlayVideoUrl(String str) {
        if (m19828g()) {
            VideoView videoView = this.f23002e;
            if (videoView != null) {
                videoView.setVideoURI(Uri.parse(str));
                return;
            }
            return;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 2;
        messageObtain.obj = str;
        this.f23020w.sendMessage(messageObtain);
    }

    public boolean alreadyPlay() {
        return this.f23007j == EnumC6051i.VIDEO_PLAYING;
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void bindRenderModel(RenderModel renderModel) {
        super.bindRenderModel(renderModel);
        ViewModel viewModel = renderModel.getViewModel();
        if (viewModel != null) {
            this.f23014q = viewModel.getReplay() == 1;
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void fillContent(InterfaceC6309je.a aVar) {
        m19811a(aVar);
    }

    public C6049g getVideoController() {
        return this.f23019v;
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewDestroy() {
        VideoView videoView = this.f23002e;
        if (videoView != null) {
            videoView.stopPlayback();
        }
        C6050h c6050h = this.f23015r;
        if (c6050h != null) {
            c6050h.m19858b();
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewPause(boolean z) {
        m19820c(false);
        this.f23018u.m22422b();
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void onViewResume(boolean z) {
        m19822d(false);
        this.f23018u.mo21044a();
    }

    public void registerVideoObserver(InterfaceC6338kf interfaceC6338kf) {
        C6310jf c6310jf = this.f23018u;
        if (c6310jf != null) {
            c6310jf.mo21045a(interfaceC6338kf);
        }
    }

    @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeViewGroup, com.beizi.fusion.InterfaceC6309je
    public void setExpressRoot(ScopeExpressContainer scopeExpressContainer) {
        super.setExpressRoot(scopeExpressContainer);
        ScopeExpressContainer.C6040d.m19751a(scopeExpressContainer, this);
    }

    public void setMediaConfig(InterfaceC6046d interfaceC6046d) {
        if (interfaceC6046d != null) {
            this.f23016s = interfaceC6046d;
            if (!interfaceC6046d.mo19846b()) {
                this.f23004g.setVisibility(8);
                this.f23006i.setVisibility(8);
            }
            if (this.f23002e != null) {
                if (interfaceC6046d.mo19845a()) {
                    m19833j();
                    this.f23008k.setImageResource(C5985R.drawable.asnp_voice_off);
                } else {
                    m19835k();
                    this.f23008k.setImageResource(C5985R.drawable.asnp_voice_on);
                }
            }
        }
    }

    public void switchVoice(InterfaceC6047e interfaceC6047e) {
        if (this.f23012o) {
            m19835k();
        } else {
            m19833j();
        }
        if (interfaceC6047e != null) {
            interfaceC6047e.mo19619a(this.f23012o);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.asnp.adn.ad.ad.nativead.render.view.asnp.render.ScopeVideoView$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6048f implements InterfaceC6437ne, InterfaceC6465oe {

        /* JADX INFO: renamed from: a */
        private boolean f23025a;

        private C6048f() {
            this.f23025a = false;
        }

        @Override // com.beizi.fusion.InterfaceC6437ne
        /* JADX INFO: renamed from: a */
        public synchronized void mo19850a(String str, File file) {
            if (file != null) {
                if (file.exists()) {
                    try {
                        file.setLastModified(System.currentTimeMillis());
                    } catch (IllegalArgumentException | SecurityException unused) {
                    }
                    if (!this.f23025a) {
                        ScopeVideoView.this.setPlayVideoFilePath(file);
                    }
                    ScopeVideoView.this.f23018u.m22421a(InterfaceC6338kf.a.VIDEO_PREPARED, ScopeVideoView.this, 0);
                }
            }
        }

        @Override // com.beizi.fusion.InterfaceC6465oe
        /* JADX INFO: renamed from: b */
        public synchronized void mo19851b(String str) {
            this.f23025a = true;
            ScopeVideoView.this.setPlayVideoUrl(str);
        }

        public /* synthetic */ C6048f(ScopeVideoView scopeVideoView, HandlerC6043a handlerC6043a) {
            this();
        }

        @Override // com.beizi.fusion.InterfaceC6437ne
        /* JADX INFO: renamed from: a */
        public void mo19849a(String str) {
            if (this.f23025a) {
                return;
            }
            ScopeVideoView.this.f23018u.m22421a(InterfaceC6338kf.a.VIDEO_ERROR, ScopeVideoView.this, 0);
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m19820c(boolean z) {
        InterfaceC6046d interfaceC6046d;
        if (z) {
            try {
                this.f23013p = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f23007j == EnumC6051i.VIDEO_PLAYING) {
            this.f23007j = EnumC6051i.VIDEO_PAUSE;
            int currentPosition = this.f23002e.getCurrentPosition();
            if (this.f23010m == 0 || currentPosition != 0) {
                this.f23010m = currentPosition;
            }
            this.f23002e.pause();
            if (this.f23004g.getVisibility() != 0 && ((interfaceC6046d = this.f23016s) == null || interfaceC6046d.mo19846b())) {
                this.f23004g.setImageResource(R.drawable.ic_media_play);
                this.f23004g.setVisibility(0);
            }
            C6050h c6050h = this.f23015r;
            if (c6050h != null) {
                c6050h.m19854a();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m19822d(boolean z) {
        if (z) {
            try {
                this.f23013p = true;
            } finally {
            }
        }
        if (!this.f23011n && this.f23013p) {
            EnumC6051i enumC6051i = this.f23007j;
            if (enumC6051i == EnumC6051i.VIDEO_STANDBY) {
                m19819c();
                m19832i();
            } else if (enumC6051i == EnumC6051i.VIDEO_PAUSE) {
                this.f23002e.resume();
                this.f23007j = EnumC6051i.VIDEO_RESUME;
                if (this.f23004g.getVisibility() == 0) {
                    this.f23004g.setVisibility(8);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m19825e() {
        InterfaceC6046d interfaceC6046d = this.f23016s;
        if (interfaceC6046d != null) {
            this.f23014q = interfaceC6046d.mo19847c();
        }
        if (!this.f23014q) {
            this.f23005h.setVisibility(0);
            return;
        }
        this.f23011n = false;
        m19819c();
        m19832i();
    }

    /* JADX INFO: renamed from: f */
    private void m19827f() {
        this.f23002e = new VideoView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        View view = new View(getContext());
        this.f23009l = view;
        view.setBackgroundColor(-1);
        layoutParams.addRule(13, -1);
        addView(this.f23002e, layoutParams);
        addView(this.f23009l, new ViewGroup.LayoutParams(-1, -1));
        this.f23006i = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, AbstractC6318jn.a.m22449a(getContext(), 2.0f));
        layoutParams2.addRule(12, -1);
        addView(this.f23006i, layoutParams2);
        ImageView imageView = new ImageView(getContext());
        this.f23005h = imageView;
        addView(imageView, new ViewGroup.LayoutParams(-1, -1));
        this.f23005h.setVisibility(8);
        m19808a();
        m19816b();
    }

    /* JADX INFO: renamed from: g */
    private boolean m19828g() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public synchronized void m19832i() {
        if (!this.f23011n && this.f23013p && this.f23007j == EnumC6051i.VIDEO_STANDBY && AbstractC6318jn.a.m22450a(this.f23002e, 50)) {
            m19837l();
            if (this.f23004g.getVisibility() == 0) {
                this.f23004g.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m19833j() {
        MediaPlayer mediaPlayer = this.f23003f;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        }
        this.f23012o = true;
    }

    /* JADX INFO: renamed from: k */
    private void m19835k() {
        MediaPlayer mediaPlayer = this.f23003f;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
        this.f23012o = false;
    }

    /* JADX INFO: renamed from: l */
    private synchronized void m19837l() {
        try {
            if (this.f23010m == 0) {
                this.f23018u.m22421a(InterfaceC6338kf.a.VIDEO_START, this, 0);
            }
            this.f23005h.setVisibility(8);
            this.f23002e.start();
            this.f23007j = EnumC6051i.VIDEO_PLAYING;
            C6050h c6050h = this.f23015r;
            if (c6050h != null) {
                c6050h.m19860c();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public synchronized void m19840m() {
        this.f23002e.stopPlayback();
    }

    /* JADX INFO: renamed from: h */
    public void mo19613h() {
        if (this.f23007j == EnumC6051i.VIDEO_PLAYING) {
            m19820c(true);
        }
        if (this.f23007j == EnumC6051i.VIDEO_STANDBY) {
            if (this.f23011n) {
                this.f23011n = false;
            }
            m19819c();
            m19832i();
        }
        if (this.f23007j == EnumC6051i.VIDEO_PAUSE) {
            m19822d(true);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19816b() {
        ImageView imageView = new ImageView(getContext());
        this.f23008k = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC6045c());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC6318jn.a.m22449a(getContext(), 20.0f), AbstractC6318jn.a.m22449a(getContext(), 20.0f));
        layoutParams.leftMargin = AbstractC6318jn.a.m22449a(getContext(), 5.0f);
        layoutParams.topMargin = AbstractC6318jn.a.m22449a(getContext(), 5.0f);
        this.f23008k.setImageResource(C5985R.drawable.asnp_voice_off);
        addView(this.f23008k, layoutParams);
        this.f23008k.setVisibility(8);
    }

    /* JADX INFO: renamed from: a */
    private void m19808a() {
        ImageView imageView = new ImageView(getContext());
        this.f23004g = imageView;
        imageView.setOnClickListener(new ViewOnClickListenerC6044b());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC6318jn.a.m22449a(getContext(), 50.0f), AbstractC6318jn.a.m22449a(getContext(), 50.0f));
        layoutParams.addRule(13, -1);
        addView(this.f23004g, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public boolean m19823d() {
        InterfaceC6046d interfaceC6046d = this.f23016s;
        if (interfaceC6046d == null) {
            return false;
        }
        int iMo19848d = interfaceC6046d.mo19848d();
        return iMo19848d == 0 || (iMo19848d == 1 && AbstractC6821zi.m26329b(getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19819c() {
        this.f23013p = true;
    }

    /* JADX INFO: renamed from: a */
    private String m19807a(AssetModel assetModel) {
        if (assetModel != null && assetModel.getVideo() != null) {
            VideoModel video = assetModel.getVideo();
            String url = video.getUrl();
            String adm = video.getAdm();
            String curl = video.getCurl();
            return !TextUtils.isEmpty(url) ? url : !TextUtils.isEmpty(adm) ? adm : !TextUtils.isEmpty(curl) ? curl : "";
        }
        return "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19812a(File file) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            try {
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                Bitmap frameAtTime = mediaMetadataRetriever.getFrameAtTime(10000L, 2);
                if (frameAtTime != null) {
                    this.f23005h.setImageBitmap(frameAtTime);
                    this.f23005h.setVisibility(0);
                }
                mediaMetadataRetriever.release();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    public ScopeVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f23007j = EnumC6051i.VIDEO_IDLE;
        this.f23010m = 0;
        this.f23011n = false;
        this.f23012o = false;
        this.f23013p = false;
        this.f23014q = false;
        HandlerC6043a handlerC6043a = null;
        this.f23017t = new C6052j(this, handlerC6043a);
        this.f23018u = new C6310jf();
        this.f23019v = new C6049g(this, handlerC6043a);
        this.f23020w = new HandlerC6043a(Looper.getMainLooper());
        m19827f();
    }

    /* JADX INFO: renamed from: a */
    private void m19811a(InterfaceC6309je.a aVar) {
        RenderModel renderModel = this.f23048b;
        if (renderModel != null && renderModel.getViewModel() != null) {
            if (this.f23048b.getViewModel().isMute()) {
                m19833j();
            } else {
                m19835k();
            }
        }
        VideoView videoView = this.f23002e;
        if (videoView != null) {
            videoView.setOnPreparedListener(this.f23017t);
            this.f23002e.setOnCompletionListener(this.f23017t);
            this.f23002e.setOnErrorListener(this.f23017t);
            String strM19807a = m19807a(this.f23049c);
            if (TextUtils.isEmpty(strM19807a)) {
                if (aVar != null) {
                    aVar.mo20499a(this.f23048b.getId());
                }
            } else {
                if (aVar != null) {
                    aVar.mo20500b(this.f23048b.getId());
                }
                C6048f c6048f = new C6048f(this, null);
                C6013aq.m19573b().m24979a(getContext(), strM19807a, EnumC6579sh.TEMPORARY, c6048f, c6048f);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m19801a(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null) {
            return 0;
        }
        try {
            return mediaPlayer.getCurrentPosition();
        } catch (IllegalStateException unused) {
            return 0;
        }
    }

    public ScopeVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f23007j = EnumC6051i.VIDEO_IDLE;
        this.f23010m = 0;
        this.f23011n = false;
        this.f23012o = false;
        this.f23013p = false;
        this.f23014q = false;
        HandlerC6043a handlerC6043a = null;
        this.f23017t = new C6052j(this, handlerC6043a);
        this.f23018u = new C6310jf();
        this.f23019v = new C6049g(this, handlerC6043a);
        this.f23020w = new HandlerC6043a(Looper.getMainLooper());
        m19827f();
    }

    public ScopeVideoView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f23007j = EnumC6051i.VIDEO_IDLE;
        this.f23010m = 0;
        this.f23011n = false;
        this.f23012o = false;
        this.f23013p = false;
        this.f23014q = false;
        HandlerC6043a handlerC6043a = null;
        this.f23017t = new C6052j(this, handlerC6043a);
        this.f23018u = new C6310jf();
        this.f23019v = new C6049g(this, handlerC6043a);
        this.f23020w = new HandlerC6043a(Looper.getMainLooper());
        m19827f();
    }
}

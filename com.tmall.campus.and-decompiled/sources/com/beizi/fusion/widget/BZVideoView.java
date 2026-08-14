package com.beizi.fusion.widget;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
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
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.beizi.fusion.AbstractC6670vo;
import com.beizi.fusion.C5985R;
import com.beizi.fusion.C6508q1;
import com.beizi.fusion.C6549rf;
import com.beizi.fusion.C6750x3;
import com.beizi.fusion.C6800yp;
import java.io.File;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class BZVideoView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    private VideoView f27130a;

    /* JADX INFO: renamed from: b */
    private View f27131b;

    /* JADX INFO: renamed from: c */
    private MediaPlayer f27132c;

    /* JADX INFO: renamed from: d */
    private ImageView f27133d;

    /* JADX INFO: renamed from: e */
    private ImageView f27134e;

    /* JADX INFO: renamed from: f */
    private ProgressBar f27135f;

    /* JADX INFO: renamed from: g */
    private EnumC6713l f27136g;

    /* JADX INFO: renamed from: h */
    private ImageView f27137h;

    /* JADX INFO: renamed from: i */
    private int f27138i;

    /* JADX INFO: renamed from: j */
    private boolean f27139j;

    /* JADX INFO: renamed from: k */
    private boolean f27140k;

    /* JADX INFO: renamed from: l */
    private boolean f27141l;

    /* JADX INFO: renamed from: m */
    private boolean f27142m;

    /* JADX INFO: renamed from: n */
    private C6712k f27143n;

    /* JADX INFO: renamed from: o */
    private final C6714m f27144o;

    /* JADX INFO: renamed from: p */
    private final C6711j f27145p;

    /* JADX INFO: renamed from: q */
    private int f27146q;

    /* JADX INFO: renamed from: r */
    private InterfaceC6710i f27147r;

    /* JADX INFO: renamed from: s */
    private final Handler f27148s;

    /* JADX INFO: renamed from: t */
    private int f27149t;

    /* JADX INFO: renamed from: u */
    private long f27150u;

    /* JADX INFO: renamed from: v */
    private ViewTreeObserver.OnScrollChangedListener f27151v;

    /* JADX INFO: renamed from: w */
    private ScheduledFuture f27152w;

    /* JADX INFO: renamed from: x */
    private ScheduledThreadPoolExecutor f27153x;

    /* JADX INFO: renamed from: y */
    private boolean f27154y;

    /* JADX INFO: renamed from: z */
    private Runnable f27155z;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class HandlerC6702a extends Handler {
        public HandlerC6702a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                if (message.what == 1 && BZVideoView.this.f27130a != null && (message.obj instanceof File)) {
                    BZVideoView.this.f27130a.setVideoPath(((File) message.obj).getAbsolutePath());
                    BZVideoView.this.m25346a((File) message.obj);
                }
                if (message.what == 2 && BZVideoView.this.f27130a != null && (message.obj instanceof String)) {
                    BZVideoView.this.f27130a.setVideoURI(Uri.parse((String) message.obj));
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewOnClickListenerC6703b implements View.OnClickListener {
        public ViewOnClickListenerC6703b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BZVideoView.this.m25386j();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6704c implements C6549rf.f {
        public C6704c() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18936a() {
        }

        @Override // com.beizi.fusion.C6549rf.f
        /* JADX INFO: renamed from: a */
        public void mo18937a(Bitmap bitmap) {
            try {
                if (BZVideoView.this.f27136g == EnumC6713l.VIDEO_PLAYING || bitmap == null || BZVideoView.this.f27134e == null) {
                    return;
                }
                BZVideoView.this.f27134e.setImageBitmap(bitmap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6705d implements C6800yp.e {
        public C6705d() {
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19107a(String str) {
            BZVideoView.this.setPlayVideoUrl(str);
        }

        @Override // com.beizi.fusion.C6800yp.e
        /* JADX INFO: renamed from: a */
        public void mo19106a() {
            if (BZVideoView.this.f27134e != null) {
                if (BZVideoView.this.f27130a != null) {
                    BZVideoView.this.f27130a.setVisibility(8);
                }
                BZVideoView.this.f27134e.setVisibility(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class ViewTreeObserverOnScrollChangedListenerC6706e implements ViewTreeObserver.OnScrollChangedListener {
        public ViewTreeObserverOnScrollChangedListenerC6706e() {
        }

        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
        public void onScrollChanged() {
            try {
                if (AbstractC6670vo.m25098a() - BZVideoView.this.f27150u < 1000) {
                    return;
                }
                int[] iArr = new int[2];
                if (BZVideoView.this.f27130a != null) {
                    BZVideoView.this.f27130a.getLocationOnScreen(iArr);
                    int i = iArr[1];
                    if (i >= BZVideoView.this.f27149t || i <= 0) {
                        BZVideoView.this.onViewPause(true);
                    } else {
                        BZVideoView.this.onViewResume(true);
                    }
                }
                BZVideoView.this.f27150u = AbstractC6670vo.m25098a();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class RunnableC6707f implements Runnable {

        /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$f$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BZVideoView.this.onViewResume(true);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$f$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BZVideoView.this.onViewPause(true);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$f$c */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BZVideoView.this.onViewPause(true);
            }
        }

        public RunnableC6707f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (BZVideoView.this.m25363h()) {
                    if (!BZVideoView.this.f27154y && BZVideoView.this.f27148s != null) {
                        BZVideoView.this.f27148s.post(new a());
                    }
                    BZVideoView.this.f27154y = true;
                    return;
                }
                if (BZVideoView.this.f27154y && BZVideoView.this.f27148s != null) {
                    BZVideoView.this.f27148s.post(new b());
                }
                BZVideoView.this.f27154y = false;
                if (BZVideoView.this.f27136g != EnumC6713l.VIDEO_PLAYING || BZVideoView.this.f27148s == null) {
                    return;
                }
                BZVideoView.this.f27148s.post(new c());
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6708g {
        /* JADX INFO: renamed from: a */
        boolean m25387a();

        /* JADX INFO: renamed from: b */
        boolean m25388b();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6709h {
        /* JADX INFO: renamed from: a */
        void m25389a(boolean z);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6710i {
        /* JADX INFO: renamed from: a */
        void mo20979a();

        /* JADX INFO: renamed from: a */
        void mo20980a(int i, int i2);

        /* JADX INFO: renamed from: b */
        void mo20981b();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class C6711j {

        /* JADX INFO: renamed from: a */
        private final BZVideoView f27165a;

        public /* synthetic */ C6711j(BZVideoView bZVideoView, HandlerC6702a handlerC6702a) {
            this(bZVideoView);
        }

        private C6711j(BZVideoView bZVideoView) {
            this.f27165a = bZVideoView;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class C6712k {

        /* JADX INFO: renamed from: a */
        private final MediaPlayer f27166a;

        /* JADX INFO: renamed from: d */
        private final b f27169d;

        /* JADX INFO: renamed from: e */
        private Handler f27170e;

        /* JADX INFO: renamed from: b */
        private final int f27167b = 1;

        /* JADX INFO: renamed from: f */
        private boolean f27171f = false;

        /* JADX INFO: renamed from: c */
        private final HandlerThread f27168c = new HandlerThread("VideoProgressHandlerThread");

        /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$k$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends Handler {
            public a(Looper looper) {
                super(looper);
            }

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                try {
                    if (C6712k.this.f27166a != null) {
                        int currentPosition = C6712k.this.f27166a.getCurrentPosition();
                        if (C6712k.this.f27169d != null) {
                            C6712k.this.f27169d.mo25401a(currentPosition);
                        }
                        if (currentPosition < C6712k.this.f27166a.getDuration()) {
                            C6712k.this.m25395c();
                        }
                    }
                } catch (Exception unused) {
                }
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$k$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public interface b {
            /* JADX INFO: renamed from: a */
            void mo25401a(int i);
        }

        public C6712k(MediaPlayer mediaPlayer, b bVar) {
            this.f27166a = mediaPlayer;
            this.f27169d = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m25391a() {
            try {
                Handler handler = this.f27170e;
                if (handler == null || !handler.hasMessages(1)) {
                    return;
                }
                this.f27170e.removeMessages(1);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m25394b() {
            try {
                this.f27171f = false;
                HandlerThread handlerThread = this.f27168c;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
                Handler handler = this.f27170e;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m25395c() {
            Handler handler;
            try {
                if (!m25392a(this.f27166a) || (handler = this.f27170e) == null) {
                    return;
                }
                handler.sendEmptyMessageDelayed(1, 1000L);
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m25397d() {
            try {
                if (this.f27171f) {
                    return;
                }
                this.f27171f = true;
                HandlerThread handlerThread = this.f27168c;
                if (handlerThread != null) {
                    handlerThread.start();
                    this.f27170e = new a(this.f27168c.getLooper());
                }
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        private boolean m25392a(MediaPlayer mediaPlayer) {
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

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$l */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum EnumC6713l {
        VIDEO_PLAYING,
        VIDEO_PAUSE,
        VIDEO_STANDBY,
        VIDEO_IDLE,
        VIDEO_RESUME
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$m */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6714m implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {

        /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$m$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements C6712k.b {

            /* JADX INFO: renamed from: com.beizi.fusion.widget.BZVideoView$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
            public class RunnableC25946a implements Runnable {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ int f27181a;

                public RunnableC25946a(int i) {
                    this.f27181a = i;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (BZVideoView.this.f27135f != null) {
                        BZVideoView.this.f27135f.setProgress(this.f27181a);
                    }
                    if (BZVideoView.this.f27147r != null) {
                        BZVideoView.this.f27147r.mo20980a(BZVideoView.this.f27146q, this.f27181a);
                    }
                }
            }

            public a() {
            }

            @Override // com.beizi.fusion.widget.BZVideoView.C6712k.b
            /* JADX INFO: renamed from: a */
            public void mo25401a(int i) {
                try {
                    if (BZVideoView.this.f27135f != null) {
                        BZVideoView.this.f27135f.post(new RunnableC25946a(i));
                    }
                } catch (Exception unused) {
                }
            }
        }

        private C6714m() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                BZVideoView.this.f27139j = true;
                BZVideoView.this.f27138i = 0;
                BZVideoView.this.f27136g = EnumC6713l.VIDEO_STANDBY;
                if (BZVideoView.this.f27133d != null && BZVideoView.this.f27133d.getVisibility() != 0) {
                    BZVideoView.m25371m(BZVideoView.this);
                    BZVideoView.this.f27133d.setVisibility(0);
                    BZVideoView.this.f27133d.setImageResource(C5985R.mipmap.beizi_icon_video_replay);
                }
                if (BZVideoView.this.f27147r != null) {
                    BZVideoView.this.f27147r.mo20979a();
                }
                BZVideoView.this.m25353c();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
            BZVideoView.this.m25380q();
            return true;
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                BZVideoView.this.f27132c = mediaPlayer;
                BZVideoView.this.f27143n = new C6712k(mediaPlayer, new a());
                if (BZVideoView.this.f27143n != null) {
                    BZVideoView.this.f27143n.m25397d();
                }
                if (mediaPlayer != null) {
                    BZVideoView.this.f27146q = mediaPlayer.getDuration();
                    if (BZVideoView.this.f27135f != null) {
                        BZVideoView.this.f27135f.setMax(BZVideoView.this.f27146q);
                    }
                    if (BZVideoView.this.f27140k) {
                        mediaPlayer.setVolume(0.0f, 0.0f);
                    } else {
                        mediaPlayer.setVolume(1.0f, 1.0f);
                    }
                    if (BZVideoView.this.f27147r != null) {
                        BZVideoView.this.f27147r.mo20981b();
                    }
                }
                if (BZVideoView.this.f27136g == EnumC6713l.VIDEO_IDLE) {
                    BZVideoView.this.f27136g = EnumC6713l.VIDEO_STANDBY;
                }
                if (mediaPlayer != null) {
                    mediaPlayer.seekTo(BZVideoView.this.f27138i, 3);
                }
                if (BZVideoView.this.f27136g == EnumC6713l.VIDEO_RESUME) {
                    BZVideoView.this.f27136g = EnumC6713l.VIDEO_STANDBY;
                    BZVideoView.this.m25368k();
                } else if (BZVideoView.this.m25350b()) {
                    BZVideoView.this.m25343a();
                    BZVideoView.this.m25368k();
                } else if (BZVideoView.this.f27133d != null) {
                    BZVideoView.this.f27133d.setImageResource(C5985R.mipmap.beizi_icon_video_replay);
                }
                if (BZVideoView.this.f27131b != null) {
                    BZVideoView.this.f27131b.setVisibility(8);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public /* synthetic */ C6714m(BZVideoView bZVideoView, HandlerC6702a handlerC6702a) {
            this();
        }
    }

    public BZVideoView(Context context) {
        super(context);
        this.f27136g = EnumC6713l.VIDEO_IDLE;
        this.f27138i = 0;
        this.f27139j = false;
        this.f27140k = false;
        this.f27141l = false;
        this.f27142m = true;
        HandlerC6702a handlerC6702a = null;
        this.f27144o = new C6714m(this, handlerC6702a);
        this.f27145p = new C6711j(this, handlerC6702a);
        this.f27148s = new HandlerC6702a(Looper.getMainLooper());
        this.f27151v = new ViewTreeObserverOnScrollChangedListenerC6706e();
        m25359f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25346a(File file) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m25350b() {
        return true;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ InterfaceC6708g m25371m(BZVideoView bZVideoView) {
        bZVideoView.getClass();
        return null;
    }

    private void setPlayVideoFilePath(File file) {
        try {
            if (!m25361g()) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = file;
                this.f27148s.sendMessage(messageObtain);
                return;
            }
            VideoView videoView = this.f27130a;
            if (videoView != null) {
                videoView.setVideoPath(file.getAbsolutePath());
                m25346a(file);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlayVideoUrl(String str) {
        try {
            ImageView imageView = this.f27134e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            if (m25361g()) {
                VideoView videoView = this.f27130a;
                if (videoView != null) {
                    videoView.setVideoURI(Uri.parse(str));
                    return;
                }
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 2;
            messageObtain.obj = str;
            this.f27148s.sendMessage(messageObtain);
        } catch (Exception unused) {
        }
    }

    public void addPlayButton() {
        try {
            ImageView imageView = new ImageView(getContext());
            this.f27133d = imageView;
            imageView.setOnClickListener(new ViewOnClickListenerC6703b());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC6670vo.m25097a(getContext(), 60.0f), AbstractC6670vo.m25097a(getContext(), 60.0f));
            layoutParams.addRule(13, -1);
            addView(this.f27133d, layoutParams);
        } catch (Exception unused) {
        }
    }

    public boolean alreadyPlay() {
        return this.f27136g == EnumC6713l.VIDEO_PLAYING;
    }

    public C6711j getVideoController() {
        return this.f27145p;
    }

    public void initVideoResource(String str, String str2, boolean z) {
        try {
            if (z) {
                m25373n();
            } else {
                m25375o();
            }
            if (this.f27134e != null && !TextUtils.isEmpty(str2)) {
                C6549rf.m24132a(getContext()).m24138a(str2, new C6704c());
            }
            VideoView videoView = this.f27130a;
            if (videoView != null) {
                videoView.setOnPreparedListener(this.f27144o);
                this.f27130a.setOnCompletionListener(this.f27144o);
                this.f27130a.setOnErrorListener(this.f27144o);
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (this.f27130a != null) {
                    this.f27149t = AbstractC6670vo.m25113g(getContext());
                    this.f27130a.getViewTreeObserver().addOnScrollChangedListener(this.f27151v);
                }
                C6800yp.m26184c().m26186a(getContext(), str, new C6705d());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m25372m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onViewPause(true);
        m25355d();
    }

    public void onViewDestroy() {
        try {
            VideoView videoView = this.f27130a;
            if (videoView != null) {
                videoView.stopPlayback();
                if (this.f27151v != null) {
                    this.f27130a.getViewTreeObserver().removeOnScrollChangedListener(this.f27151v);
                }
            }
            C6712k c6712k = this.f27143n;
            if (c6712k != null) {
                c6712k.m25394b();
            }
            m25356e();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onViewPause(boolean z) {
        m25364i();
    }

    public void onViewResume(boolean z) {
        m25370l();
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            onViewResume(true);
        } else if (i == 4 || i == 8) {
            onViewPause(true);
        }
    }

    public void setMediaConfig(InterfaceC6708g interfaceC6708g) {
        if (interfaceC6708g != null) {
            try {
                if (!interfaceC6708g.m25388b()) {
                    ImageView imageView = this.f27133d;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    ProgressBar progressBar = this.f27135f;
                    if (progressBar != null) {
                        progressBar.setVisibility(8);
                    }
                }
                if (this.f27130a != null) {
                    if (interfaceC6708g.m25387a()) {
                        m25373n();
                        ImageView imageView2 = this.f27137h;
                        if (imageView2 != null) {
                            imageView2.setImageResource(C5985R.drawable.beizi_voice_off);
                            return;
                        }
                        return;
                    }
                    m25375o();
                    ImageView imageView3 = this.f27137h;
                    if (imageView3 != null) {
                        imageView3.setImageResource(C5985R.drawable.beizi_voice_on);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setPlayProgressCallback(InterfaceC6710i interfaceC6710i) {
        this.f27147r = interfaceC6710i;
    }

    public void switchVoice(InterfaceC6709h interfaceC6709h) {
        try {
            if (this.f27140k) {
                m25375o();
            } else {
                m25373n();
            }
            if (interfaceC6709h != null) {
                interfaceC6709h.m25389a(this.f27140k);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m25353c() {
        try {
            if (this.f27142m) {
                this.f27139j = false;
                m25343a();
                m25368k();
            } else {
                ImageView imageView = this.f27134e;
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    private synchronized void m25355d() {
        try {
            ScheduledFuture scheduledFuture = this.f27152w;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
                this.f27152w = null;
            }
            this.f27155z = null;
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private synchronized void m25356e() {
        m25355d();
    }

    /* JADX INFO: renamed from: f */
    private void m25359f() {
        try {
            this.f27130a = new VideoView(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13, -1);
            addView(this.f27130a, layoutParams);
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.f27131b = frameLayout;
            frameLayout.setBackgroundColor(Color.parseColor("#000000"));
            addView(this.f27131b, layoutParams);
            this.f27135f = new ProgressBar(getContext(), null, R.attr.progressBarStyleHorizontal);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, AbstractC6670vo.m25097a(getContext(), 2.0f));
            layoutParams2.addRule(12, -1);
            addView(this.f27135f, layoutParams2);
            ImageView imageView = new ImageView(getContext());
            this.f27134e = imageView;
            addView(imageView, new ViewGroup.LayoutParams(-1, -1));
            this.f27134e.setVisibility(8);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m25361g() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m25363h() {
        try {
            VideoView videoView = this.f27130a;
            if (videoView != null && videoView.getVisibility() == 0 && this.f27130a.getParent() != null) {
                if (!C6508q1.m23854i().m23882w() && !this.f27130a.hasWindowFocus()) {
                    return false;
                }
                Rect rect = new Rect();
                if (!this.f27130a.getGlobalVisibleRect(rect)) {
                    return false;
                }
                int iHeight = rect.height() * rect.width();
                int height = this.f27130a.getHeight() * this.f27130a.getWidth();
                return height > 0 && iHeight * 100 >= height * 50;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m25364i() {
        try {
            if (this.f27136g == EnumC6713l.VIDEO_PLAYING) {
                this.f27136g = EnumC6713l.VIDEO_PAUSE;
                VideoView videoView = this.f27130a;
                if (videoView != null) {
                    int currentPosition = videoView.getCurrentPosition();
                    if (this.f27138i == 0 || currentPosition != 0) {
                        this.f27138i = currentPosition;
                    }
                    this.f27130a.pause();
                }
                ImageView imageView = this.f27133d;
                if (imageView != null && imageView.getVisibility() != 0) {
                    this.f27133d.setImageResource(C5985R.mipmap.beizi_icon_video_replay);
                    this.f27133d.setVisibility(0);
                }
                C6712k c6712k = this.f27143n;
                if (c6712k != null) {
                    c6712k.m25391a();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public void m25368k() {
        try {
            if (!this.f27139j && this.f27141l && this.f27136g == EnumC6713l.VIDEO_STANDBY && m25363h()) {
                m25378p();
                ImageView imageView = this.f27133d;
                if (imageView != null && imageView.getVisibility() == 0) {
                    this.f27133d.setVisibility(8);
                }
                C6712k c6712k = this.f27143n;
                if (c6712k != null) {
                    c6712k.m25395c();
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: l */
    private void m25370l() {
        try {
            if (!this.f27139j && this.f27141l && m25363h()) {
                EnumC6713l enumC6713l = this.f27136g;
                if (enumC6713l == EnumC6713l.VIDEO_STANDBY) {
                    m25343a();
                    m25368k();
                    return;
                }
                if (enumC6713l == EnumC6713l.VIDEO_PAUSE) {
                    VideoView videoView = this.f27130a;
                    if (videoView != null) {
                        videoView.resume();
                    }
                    this.f27136g = EnumC6713l.VIDEO_RESUME;
                    ImageView imageView = this.f27133d;
                    if (imageView == null || imageView.getVisibility() != 0) {
                        return;
                    }
                    this.f27133d.setVisibility(8);
                }
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: m */
    private synchronized void m25372m() {
        try {
            m25355d();
            if (this.f27153x == null) {
                this.f27153x = C6750x3.m25674c().m25678d();
            }
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f27153x;
            if (scheduledThreadPoolExecutor != null && (scheduledThreadPoolExecutor.isShutdown() || this.f27153x.isTerminated())) {
                this.f27153x = C6750x3.m25674c().m25678d();
            }
            RunnableC6707f runnableC6707f = new RunnableC6707f();
            this.f27155z = runnableC6707f;
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor2 = this.f27153x;
            if (scheduledThreadPoolExecutor2 != null) {
                this.f27152w = scheduledThreadPoolExecutor2.scheduleWithFixedDelay(runnableC6707f, 0L, 1000L, TimeUnit.MILLISECONDS);
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: n */
    private void m25373n() {
        try {
            MediaPlayer mediaPlayer = this.f27132c;
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(0.0f, 0.0f);
            }
            this.f27140k = true;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    private void m25375o() {
        try {
            MediaPlayer mediaPlayer = this.f27132c;
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(1.0f, 1.0f);
            }
            this.f27140k = false;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: p */
    private void m25378p() {
        try {
            ImageView imageView = this.f27134e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            VideoView videoView = this.f27130a;
            if (videoView != null) {
                videoView.start();
            }
            this.f27136g = EnumC6713l.VIDEO_PLAYING;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m25380q() {
        try {
            VideoView videoView = this.f27130a;
            if (videoView != null) {
                videoView.stopPlayback();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m25386j() {
        try {
            if (this.f27136g == EnumC6713l.VIDEO_PLAYING) {
                m25364i();
            }
            if (this.f27136g == EnumC6713l.VIDEO_STANDBY) {
                if (this.f27139j) {
                    this.f27139j = false;
                }
                m25343a();
                m25368k();
            }
            if (this.f27136g == EnumC6713l.VIDEO_PAUSE) {
                m25370l();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25343a() {
        this.f27141l = true;
    }

    public BZVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27136g = EnumC6713l.VIDEO_IDLE;
        this.f27138i = 0;
        this.f27139j = false;
        this.f27140k = false;
        this.f27141l = false;
        this.f27142m = true;
        HandlerC6702a handlerC6702a = null;
        this.f27144o = new C6714m(this, handlerC6702a);
        this.f27145p = new C6711j(this, handlerC6702a);
        this.f27148s = new HandlerC6702a(Looper.getMainLooper());
        this.f27151v = new ViewTreeObserverOnScrollChangedListenerC6706e();
        m25359f();
    }

    public BZVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27136g = EnumC6713l.VIDEO_IDLE;
        this.f27138i = 0;
        this.f27139j = false;
        this.f27140k = false;
        this.f27141l = false;
        this.f27142m = true;
        HandlerC6702a handlerC6702a = null;
        this.f27144o = new C6714m(this, handlerC6702a);
        this.f27145p = new C6711j(this, handlerC6702a);
        this.f27148s = new HandlerC6702a(Looper.getMainLooper());
        this.f27151v = new ViewTreeObserverOnScrollChangedListenerC6706e();
        m25359f();
    }
}

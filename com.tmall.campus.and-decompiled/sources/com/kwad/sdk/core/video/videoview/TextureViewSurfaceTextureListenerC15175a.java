package com.kwad.sdk.core.video.videoview;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.internal.view.SupportMenu;
import com.kwad.framework.p1062c.C14252a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14530a;
import com.kwad.sdk.contentalliance.p1098a.p1099a.C14531b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.VideoPlayerStatus;
import com.kwad.sdk.core.video.C15167a;
import com.kwad.sdk.core.video.p1127a.C15173e;
import com.kwad.sdk.core.video.p1127a.InterfaceC15171c;
import com.kwad.sdk.core.video.p1127a.InterfaceC15174f;
import com.kwad.sdk.core.video.p1127a.p1128a.C15169a;
import com.kwad.sdk.core.view.AdBasePvFrameLayout;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15531i;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15599by;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.core.video.videoview.a */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class TextureViewSurfaceTextureListenerC15175a extends AdBasePvFrameLayout implements TextureView.SurfaceTextureListener, InterfaceC15177c {
    private static AtomicBoolean aZC = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Vl */
    private int f59648Vl;
    private AbstractC15176b aZA;
    private boolean aZB;
    private boolean aZD;
    private boolean aZE;
    private ImageView aZF;
    private boolean aZG;
    private AudioManager aZy;
    private C15167a aZz;
    private long amA;
    private C14531b amC;
    private InterfaceC15171c.e amN;
    private InterfaceC15171c.i amO;
    private InterfaceC15171c.b amP;
    private InterfaceC15171c.c amQ;
    private InterfaceC15171c.d amR;
    private InterfaceC15171c.a amS;
    private InterfaceC15171c amy;
    private int amz;
    private SurfaceTexture ana;
    private TextView anb;
    private Surface anc;

    /* JADX INFO: renamed from: cK */
    private a f59649cK;

    /* JADX INFO: renamed from: dG */
    private FrameLayout f59650dG;

    /* JADX INFO: renamed from: fy */
    private C14530a f59651fy;
    private Context mContext;
    private Map<String, String> mHeaders;
    private String mUrl;
    private final long maxTimeOut;

    /* JADX INFO: renamed from: com.kwad.sdk.core.video.videoview.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        InterfaceC15171c mo59087a(C14531b c14531b);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    public TextureViewSurfaceTextureListenerC15175a(Context context) {
        this(context, null);
    }

    private TextureViewSurfaceTextureListenerC15175a(Context context, AttributeSet attributeSet) {
        super(context, null);
        this.f59648Vl = 0;
        this.aZB = false;
        this.aZD = false;
        this.aZE = false;
        this.maxTimeOut = 10000L;
        this.amN = new InterfaceC15171c.e() { // from class: com.kwad.sdk.core.video.videoview.a.1
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.e
            /* JADX INFO: renamed from: a */
            public final void mo59298a(InterfaceC15171c interfaceC15171c) {
                try {
                    TextureViewSurfaceTextureListenerC15175a.this.f59648Vl = 2;
                    TextureViewSurfaceTextureListenerC15175a.this.aZA.onPlayStateChanged(TextureViewSurfaceTextureListenerC15175a.this.f59648Vl);
                    C14994c.m68254i("KSVideoPlayerViewView", "onPrepared ——> STATE_PREPARED");
                    if (TextureViewSurfaceTextureListenerC15175a.this.aZG) {
                        TextureViewSurfaceTextureListenerC15175a.this.release();
                        return;
                    }
                    interfaceC15171c.start();
                    if (TextureViewSurfaceTextureListenerC15175a.this.aZB) {
                        interfaceC15171c.seekTo((int) C15554ai.m70897ab(TextureViewSurfaceTextureListenerC15175a.this.mContext, TextureViewSurfaceTextureListenerC15175a.this.mUrl));
                    }
                    if (TextureViewSurfaceTextureListenerC15175a.this.amA != 0) {
                        interfaceC15171c.seekTo((int) TextureViewSurfaceTextureListenerC15175a.this.amA);
                    }
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
        this.amO = new InterfaceC15171c.i() { // from class: com.kwad.sdk.core.video.videoview.a.2
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.i
            /* JADX INFO: renamed from: n */
            public final void mo64070n(int i, int i2) {
                if (!TextureViewSurfaceTextureListenerC15175a.this.aZE || i2 <= i) {
                    TextureViewSurfaceTextureListenerC15175a.this.aZz.adaptVideoSize(i, i2);
                    C14994c.m68254i("KSVideoPlayerViewView", "onVideoSizeChanged ——> width：" + i + "， height：" + i2);
                }
            }
        };
        this.amP = new InterfaceC15171c.b() { // from class: com.kwad.sdk.core.video.videoview.a.3
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.b
            /* JADX INFO: renamed from: tK */
            public final void mo64067tK() {
                if (TextureViewSurfaceTextureListenerC15175a.this.f59648Vl != 9) {
                    TextureViewSurfaceTextureListenerC15175a.this.f59648Vl = 9;
                    TextureViewSurfaceTextureListenerC15175a.this.aZA.onPlayStateChanged(TextureViewSurfaceTextureListenerC15175a.this.f59648Vl);
                    C14994c.m68254i("KSVideoPlayerViewView", "onCompletion ——> STATE_COMPLETED");
                    TextureViewSurfaceTextureListenerC15175a.this.f59650dG.setKeepScreenOn(false);
                }
            }
        };
        this.amQ = new InterfaceC15171c.c() { // from class: com.kwad.sdk.core.video.videoview.a.4
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.c
            /* JADX INFO: renamed from: o */
            public final boolean mo64071o(int i, int i2) {
                if (i == -38) {
                    return true;
                }
                TextureViewSurfaceTextureListenerC15175a.this.f59648Vl = -1;
                TextureViewSurfaceTextureListenerC15175a.this.aZA.mo64801q(i, i2);
                TextureViewSurfaceTextureListenerC15175a.this.aZA.onPlayStateChanged(TextureViewSurfaceTextureListenerC15175a.this.f59648Vl);
                C14994c.m68254i("KSVideoPlayerViewView", "onError ——> STATE_ERROR ———— what：" + i + ", extra: " + i2);
                return true;
            }
        };
        this.amR = new InterfaceC15171c.d() { // from class: com.kwad.sdk.core.video.videoview.a.5
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.d
            /* JADX INFO: renamed from: m */
            public final boolean mo64048m(int i, int i2) {
                if (i == 3) {
                    TextureViewSurfaceTextureListenerC15175a.this.f59648Vl = 4;
                    TextureViewSurfaceTextureListenerC15175a.this.aZA.onPlayStateChanged(TextureViewSurfaceTextureListenerC15175a.this.f59648Vl);
                    C14994c.m68254i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_VIDEO_RENDERING_START：STATE_PLAYING");
                    return true;
                }
                if (i == 701) {
                    if (TextureViewSurfaceTextureListenerC15175a.this.f59648Vl == 5 || TextureViewSurfaceTextureListenerC15175a.this.f59648Vl == 7) {
                        TextureViewSurfaceTextureListenerC15175a.this.f59648Vl = 7;
                        C14994c.m68254i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PAUSED");
                    } else {
                        TextureViewSurfaceTextureListenerC15175a.this.f59648Vl = 6;
                        C14994c.m68254i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_BUFFERING_START：STATE_BUFFERING_PLAYING");
                    }
                    TextureViewSurfaceTextureListenerC15175a.this.aZA.onPlayStateChanged(TextureViewSurfaceTextureListenerC15175a.this.f59648Vl);
                    return true;
                }
                if (i == 702) {
                    if (TextureViewSurfaceTextureListenerC15175a.this.f59648Vl == 6) {
                        TextureViewSurfaceTextureListenerC15175a.this.f59648Vl = 4;
                        TextureViewSurfaceTextureListenerC15175a.this.aZA.onPlayStateChanged(TextureViewSurfaceTextureListenerC15175a.this.f59648Vl);
                        C14994c.m68254i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PLAYING");
                    }
                    if (TextureViewSurfaceTextureListenerC15175a.this.f59648Vl != 7) {
                        return true;
                    }
                    TextureViewSurfaceTextureListenerC15175a.this.f59648Vl = 5;
                    TextureViewSurfaceTextureListenerC15175a.this.aZA.onPlayStateChanged(TextureViewSurfaceTextureListenerC15175a.this.f59648Vl);
                    C14994c.m68254i("KSVideoPlayerViewView", "onInfo ——> MEDIA_INFO_BUFFERING_END： STATE_PAUSED");
                    return true;
                }
                if (i == 10001) {
                    if (TextureViewSurfaceTextureListenerC15175a.this.aZz == null) {
                        return true;
                    }
                    TextureViewSurfaceTextureListenerC15175a.this.aZz.setRotation(i2);
                    C14994c.m68254i("KSVideoPlayerViewView", "视频旋转角度：" + i2);
                    return true;
                }
                if (i == 801) {
                    C14994c.m68254i("KSVideoPlayerViewView", "视频不能seekTo，为直播视频");
                    return true;
                }
                C14994c.m68254i("KSVideoPlayerViewView", "onInfo ——> what：" + i);
                return true;
            }
        };
        this.amS = new InterfaceC15171c.a() { // from class: com.kwad.sdk.core.video.videoview.a.6
            @Override // com.kwad.sdk.core.video.p1127a.InterfaceC15171c.a
            /* JADX INFO: renamed from: br */
            public final void mo64068br(int i) {
                TextureViewSurfaceTextureListenerC15175a.this.amz = i;
            }
        };
        this.mContext = context;
        init();
    }

    private void init() {
        this.aZF = m69301OM();
        this.f59650dG = new FrameLayout(this.mContext);
        addView(this.f59650dG, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void setExternalPlayerListener(a aVar) {
        this.f59649cK = aVar;
    }

    /* JADX INFO: renamed from: OM */
    private ImageView m69301OM() {
        ImageView imageView = new ImageView(this.mContext);
        addView(imageView, new FrameLayout.LayoutParams(-1, -1));
        return imageView;
    }

    /* JADX INFO: renamed from: a */
    public final void m69324a(@NonNull C14531b c14531b, Map<String, String> map) {
        this.amC = c14531b;
        this.mUrl = c14531b.videoUrl;
        this.mHeaders = null;
        m69314fn(c14531b.adTemplate);
    }

    /* JADX INFO: renamed from: fn */
    private void m69314fn(AdTemplate adTemplate) {
        InterfaceC15531i interfaceC15531i = (InterfaceC15531i) ServiceProvider.get(InterfaceC15531i.class);
        if (interfaceC15531i != null) {
            interfaceC15531i.load(this.aZF, C15136e.m69172eS(adTemplate), adTemplate);
        }
    }

    public final void setVideoSoundEnable(boolean z) {
        this.aZD = z;
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            if (z) {
                interfaceC15171c.setVolume(1.0f, 1.0f);
            } else {
                interfaceC15171c.setVolume(0.0f, 0.0f);
            }
        }
    }

    public final void setPortraitFullscreen(boolean z) {
        this.aZE = z;
    }

    public final AbstractC15176b getController() {
        return this.aZA;
    }

    public final void setController(AbstractC15176b abstractC15176b) {
        this.f59650dG.removeView(this.aZA);
        this.aZA = abstractC15176b;
        abstractC15176b.reset();
        this.f59650dG.addView(this.aZA, new FrameLayout.LayoutParams(-1, -1));
    }

    public final AbstractC15176b getVideoController() {
        return this.aZA;
    }

    private void setPlayType(int i) {
        VideoPlayerStatus videoPlayerStatus;
        C14531b c14531b = this.amC;
        if (c14531b == null || (videoPlayerStatus = c14531b.videoPlayerStatus) == null) {
            return;
        }
        videoPlayerStatus.mVideoPlayerType = i;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final void start() {
        VideoPlayerStatus videoPlayerStatus;
        if (this.f59648Vl == 0) {
            m69303OP();
            m69321xu();
            m69304OQ();
            m69305OR();
            C14531b c14531b = this.amC;
            if (c14531b != null && (videoPlayerStatus = c14531b.videoPlayerStatus) != null) {
                if (videoPlayerStatus.mVideoPlayerType == 0) {
                    setPlayType(1);
                } else {
                    setPlayType(3);
                }
            }
            C15169a.m69272fs("videoStartPlay");
            return;
        }
        C14994c.m68254i("KSVideoPlayerViewView", "KSVideoPlayer只有在状态为STATE_IDLE时才能调用start方法.");
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final void restart() {
        int i = this.f59648Vl;
        if (i == 5) {
            this.amy.start();
            C15169a.m69272fs("videoResumePlay");
            this.f59648Vl = 4;
            this.aZA.onPlayStateChanged(4);
            setPlayType(2);
            C14994c.m68254i("KSVideoPlayerViewView", "STATE_PLAYING");
            return;
        }
        if (i == 7) {
            this.amy.start();
            C15169a.m69272fs("videoResumePlay");
            this.f59648Vl = 6;
            this.aZA.onPlayStateChanged(6);
            C14994c.m68254i("KSVideoPlayerViewView", "STATE_BUFFERING_PLAYING");
            return;
        }
        if (i == 9 || i == -1) {
            this.amy.reset();
            m69306OS();
            setPlayType(3);
        } else {
            C14994c.m68254i("KSVideoPlayerViewView", "KSVideoPlayer在状态为 " + this.f59648Vl + " 时不能调用restart()方法.");
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final void pause() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c == null) {
            return;
        }
        int i = this.f59648Vl;
        if (i == 4) {
            interfaceC15171c.pause();
            C15169a.m69272fs("videoPausePlay");
            this.f59648Vl = 5;
            this.aZA.onPlayStateChanged(5);
            C14994c.m68254i("KSVideoPlayerViewView", "STATE_PAUSED");
            return;
        }
        if (i == 6) {
            interfaceC15171c.pause();
            C15169a.m69272fs("videoPausePlay");
            this.f59648Vl = 7;
            this.aZA.onPlayStateChanged(7);
            C14994c.m68254i("KSVideoPlayerViewView", "STATE_BUFFERING_PAUSED");
        }
    }

    public final void seekTo(int i) {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            interfaceC15171c.seekTo(i);
        }
    }

    public final void setVolume(int i) {
        AudioManager audioManager = this.aZy;
        if (audioManager != null) {
            audioManager.setStreamVolume(3, i, 0);
        }
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final boolean isIdle() {
        return this.f59648Vl == 0;
    }

    private boolean isPreparing() {
        return this.f59648Vl == 1;
    }

    /* JADX INFO: renamed from: ON */
    private boolean m69302ON() {
        return this.f59648Vl == 6;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    /* JADX INFO: renamed from: OO */
    public final boolean mo69322OO() {
        return this.f59648Vl == 7;
    }

    public final boolean isPlaying() {
        return this.f59648Vl == 4;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final boolean isPaused() {
        return this.f59648Vl == 5;
    }

    public final boolean isCompleted() {
        return this.f59648Vl == 9;
    }

    public final void setLooping(boolean z) {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            interfaceC15171c.setLooping(z);
        }
    }

    public final int getMaxVolume() {
        AudioManager audioManager = this.aZy;
        if (audioManager != null) {
            return audioManager.getStreamMaxVolume(3);
        }
        return 0;
    }

    public final int getVolume() {
        AudioManager audioManager = this.aZy;
        if (audioManager != null) {
            return audioManager.getStreamVolume(3);
        }
        return 0;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final long getDuration() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getDuration();
        }
        return 0L;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final long getCurrentPosition() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getCurrentPosition();
        }
        return 0L;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final int getBufferPercentage() {
        return this.amz;
    }

    /* JADX INFO: renamed from: OP */
    private void m69303OP() {
        if (this.amy == null) {
            InterfaceC15174f interfaceC15174f = (InterfaceC15174f) ServiceProvider.get(InterfaceC15174f.class);
            boolean z = interfaceC15174f != null && interfaceC15174f.mo69297Fs();
            boolean z2 = interfaceC15174f != null && interfaceC15174f.mo69298Ft();
            a aVar = this.f59649cK;
            InterfaceC15171c interfaceC15171cMo59087a = aVar != null ? aVar.mo59087a(this.amC) : null;
            if ((!z || !C15173e.m69291HZ() || !C15173e.m69293OL()) && interfaceC15171cMo59087a != null) {
                this.amy = interfaceC15171cMo59087a;
            } else {
                this.amy = C15173e.m69294a(this.mContext, false, z, z2, 0);
            }
            this.amy.setAudioStreamType(3);
            if (this.aZD) {
                return;
            }
            this.amy.setVolume(0.0f, 0.0f);
        }
    }

    /* JADX INFO: renamed from: xu */
    private void m69321xu() {
        if (this.aZz == null) {
            C15167a c15167a = new C15167a(this.mContext);
            this.aZz = c15167a;
            c15167a.setSurfaceTextureListener(this);
        }
    }

    /* JADX INFO: renamed from: OQ */
    private void m69304OQ() {
        this.f59650dG.removeView(this.aZz);
        this.f59650dG.addView(this.aZz, 0, new FrameLayout.LayoutParams(-1, -1, 17));
    }

    /* JADX INFO: renamed from: OR */
    private void m69305OR() {
        if (!C14252a.f59545pe.booleanValue() || this.amy == null || this.f59650dG == null) {
            return;
        }
        if (this.anb == null) {
            this.anb = new TextView(this.mContext);
        }
        this.f59650dG.removeView(this.anb);
        this.anb.setText(String.valueOf(this.amy.getMediaPlayerType()));
        this.anb.setTextColor(SupportMenu.CATEGORY_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 53;
        this.f59650dG.addView(this.anb, r1.getChildCount() - 1, layoutParams);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        SurfaceTexture surfaceTexture2 = this.ana;
        if (surfaceTexture2 == null) {
            this.ana = surfaceTexture;
            m69306OS();
        } else {
            this.aZz.setSurfaceTexture(surfaceTexture2);
        }
    }

    /* JADX INFO: renamed from: OS */
    private void m69306OS() {
        C14530a c14530a;
        this.f59650dG.setKeepScreenOn(true);
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c == null) {
            C14994c.m68256w("KSVideoPlayerViewView", "mMediaPlayer is null");
            return;
        }
        interfaceC15171c.mo69270b(this.amN);
        this.amy.mo69268a(this.amO);
        this.amy.mo69263a(this.amP);
        this.amy.mo69264a(this.amQ);
        this.amy.mo69271c(this.amR);
        this.amy.mo69262a(this.amS);
        try {
            C14531b c14531b = this.amC;
            if (c14531b != null && (c14530a = this.f59651fy) != null) {
                c14531b.aKK = c14530a;
            }
            this.amy.mo64902b(c14531b);
            if (this.anc == null) {
                this.anc = new Surface(this.ana);
            }
            this.amy.setSurface(this.anc);
            if (this.amy.prepareAsync()) {
                this.f59648Vl = 1;
                this.aZA.onPlayStateChanged(1);
                C14994c.m68254i("KSVideoPlayerViewView", "STATE_PREPARING");
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            C14994c.m68250e("KSVideoPlayerViewView", "打开播放器发生错误", e);
        }
    }

    /* JADX INFO: renamed from: OT */
    private void m69307OT() {
        AudioManager audioManager = this.aZy;
        if (audioManager != null) {
            audioManager.abandonAudioFocus(null);
            this.aZy = null;
        }
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            interfaceC15171c.release();
            this.amy = null;
            C15169a.m69272fs("videoFinishPlay");
        }
        C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.video.videoview.a.7
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                TextureViewSurfaceTextureListenerC15175a.this.f59650dG.removeView(TextureViewSurfaceTextureListenerC15175a.this.aZz);
            }
        });
        Surface surface = this.anc;
        if (surface != null) {
            surface.release();
            this.anc = null;
        }
        SurfaceTexture surfaceTexture = this.ana;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.ana = null;
        }
        this.f59648Vl = 0;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final void release() {
        if (isPreparing()) {
            this.aZG = true;
            postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.video.videoview.a.8
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    if (TextureViewSurfaceTextureListenerC15175a.this.aZG) {
                        TextureViewSurfaceTextureListenerC15175a.this.m69323OU();
                    }
                }
            }, 10000L);
            return;
        }
        if (this.aZB) {
            if (isPlaying() || m69302ON() || mo69322OO() || isPaused()) {
                C15554ai.m70942e(this.mContext, this.mUrl, getCurrentPosition());
            } else if (isCompleted()) {
                C15554ai.m70942e(this.mContext, this.mUrl, 0L);
            }
        }
        m69307OT();
        AbstractC15176b abstractC15176b = this.aZA;
        if (abstractC15176b != null) {
            abstractC15176b.reset();
        }
        this.aZG = false;
    }

    /* JADX INFO: renamed from: OU */
    public final void m69323OU() {
        if (this.aZB) {
            if (isPlaying() || m69302ON() || mo69322OO() || isPaused()) {
                C15554ai.m70942e(this.mContext, this.mUrl, getCurrentPosition());
            } else if (isCompleted()) {
                C15554ai.m70942e(this.mContext, this.mUrl, 0L);
            }
        }
        m69307OT();
        AbstractC15176b abstractC15176b = this.aZA;
        if (abstractC15176b != null) {
            abstractC15176b.reset();
        }
        this.aZG = false;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final void setKsPlayLogParam(@NonNull C14530a c14530a) {
        this.f59651fy = c14530a;
    }

    @Override // com.kwad.sdk.core.video.videoview.InterfaceC15177c
    public final int getMediaPlayerType() {
        InterfaceC15171c interfaceC15171c = this.amy;
        if (interfaceC15171c != null) {
            return interfaceC15171c.getMediaPlayerType();
        }
        return 0;
    }
}

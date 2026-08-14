package com.octopus.p1218ad;

import android.annotation.SuppressLint;
import android.content.res.AssetFileDescriptor;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.google.android.material.badge.BadgeDrawable;
import com.luck.picture.lib.config.PictureMimeType;
import com.octopus.p1218ad.C17098c;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.p1259b.C17230f;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import com.octopus.p1218ad.internal.p1261d.C17272h;
import com.octopus.p1218ad.internal.p1264e.AbstractViewTreeObserverOnGlobalLayoutListenerC17287a;
import com.octopus.p1218ad.internal.p1264e.C17288b;
import com.octopus.p1218ad.internal.p1264e.C17292f;
import com.octopus.p1218ad.internal.p1264e.InterfaceC17289c;
import com.octopus.p1218ad.internal.p1264e.ViewOnTouchListenerC17294h;
import com.octopus.p1218ad.internal.utilities.ViewUtil;
import com.octopus.p1218ad.internal.video.VideoStateListener;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1220b.C17095a;
import com.octopus.p1218ad.p1220b.InterfaceC17096b;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.io.FileDescriptor;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.octopus.ad.d */
/* JADX INFO: compiled from: AdVideoView.java */
/* JADX INFO: loaded from: classes6.dex */
public class TextureViewSurfaceTextureListenerC17138d extends TextureView implements MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener, InterfaceC17289c {

    /* JADX INFO: renamed from: A */
    private a f62953A;

    /* JADX INFO: renamed from: B */
    private int f62954B;

    /* JADX INFO: renamed from: a */
    public C17288b f62955a;

    /* JADX INFO: renamed from: b */
    protected MediaPlayer f62956b;

    /* JADX INFO: renamed from: c */
    protected C17098c.b f62957c;

    /* JADX INFO: renamed from: d */
    private final AbstractViewTreeObserverOnGlobalLayoutListenerC17287a f62958d;

    /* JADX INFO: renamed from: e */
    private final C17230f f62959e;

    /* JADX INFO: renamed from: f */
    private boolean f62960f;

    /* JADX INFO: renamed from: g */
    private boolean f62961g;

    /* JADX INFO: renamed from: h */
    private boolean f62962h;

    /* JADX INFO: renamed from: i */
    private boolean f62963i;

    /* JADX INFO: renamed from: j */
    private int f62964j;

    /* JADX INFO: renamed from: k */
    private int f62965k;

    /* JADX INFO: renamed from: l */
    private int f62966l;

    /* JADX INFO: renamed from: m */
    private int f62967m;

    /* JADX INFO: renamed from: n */
    private int f62968n;

    /* JADX INFO: renamed from: o */
    private int f62969o;

    /* JADX INFO: renamed from: p */
    private boolean f62970p;

    /* JADX INFO: renamed from: q */
    private boolean f62971q;

    /* JADX INFO: renamed from: r */
    private boolean f62972r;

    /* JADX INFO: renamed from: s */
    private boolean f62973s;

    /* JADX INFO: renamed from: t */
    private ViewOnTouchListenerC17294h f62974t;

    /* JADX INFO: renamed from: u */
    private VideoStateListener f62975u;

    /* JADX INFO: renamed from: v */
    private C17095a f62976v;

    /* JADX INFO: renamed from: w */
    private C17095a f62977w;

    /* JADX INFO: renamed from: x */
    private String f62978x;

    /* JADX INFO: renamed from: y */
    private Handler f62979y;

    /* JADX INFO: renamed from: z */
    private Runnable f62980z;

    /* JADX INFO: renamed from: com.octopus.ad.d$a */
    /* JADX INFO: compiled from: AdVideoView.java */
    public enum a {
        NRF_NONE,
        NRF_START,
        NRF_PAUSE
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    public View getView() {
        return this;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
    }

    public TextureViewSurfaceTextureListenerC17138d(C17288b c17288b) {
        super(c17288b.m75474a());
        this.f62961g = false;
        this.f62962h = false;
        this.f62963i = false;
        this.f62969o = -1;
        this.f62970p = false;
        this.f62971q = false;
        this.f62972r = true;
        this.f62973s = false;
        this.f62953A = a.NRF_NONE;
        this.f62957c = C17098c.b.FIT_CENTER;
        this.f62954B = 0;
        this.f62955a = c17288b;
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = c17288b.f64072a;
        this.f62958d = abstractViewTreeObserverOnGlobalLayoutListenerC17287a;
        C17230f c17230f = c17288b.f64073b;
        this.f62959e = c17230f;
        if (c17230f != null) {
            this.f62960f = c17230f.m74958N();
        }
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a != null) {
            abstractViewTreeObserverOnGlobalLayoutListenerC17287a.setAdVideoView(this);
            if (this.f62960f) {
                return;
            }
            this.f62975u = abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getVideoStateListener();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        MediaPlayer mediaPlayer = this.f62956b;
        if (mediaPlayer != null) {
            mediaPlayer.setSurface(surface);
            m74306h();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f62956b == null) {
            return;
        }
        if (m74299a()) {
            m74302d();
        }
        m74304f();
    }

    /* JADX INFO: renamed from: a */
    private void m74274a(int i, int i2) {
        Matrix matrixM74117a;
        if (i == 0 || i2 == 0 || (matrixM74117a = new C17098c(new C17098c.c(getWidth(), getHeight()), new C17098c.c(i, i2)).m74117a(this.f62957c)) == null) {
            return;
        }
        setTransform(matrixM74117a);
    }

    /* JADX INFO: renamed from: p */
    private void m74290p() {
        if (this.f62956b == null) {
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.f62956b = mediaPlayer;
            mediaPlayer.setOnVideoSizeChangedListener(this);
            setSurfaceTextureListener(this);
            return;
        }
        m74303e();
    }

    public void setRawData(@RawRes int i) throws IOException {
        setDataSource(getResources().openRawResourceFd(i));
    }

    public void setAssetData(@NonNull String str) throws IOException {
        setDataSource(getContext().getAssets().openFd(str));
    }

    private void setDataSource(@NonNull AssetFileDescriptor assetFileDescriptor) throws IOException {
        m74297a(assetFileDescriptor.getFileDescriptor(), assetFileDescriptor.getStartOffset(), assetFileDescriptor.getLength());
        assetFileDescriptor.close();
    }

    public void setDataSource(@NonNull String str) throws IOException {
        m74290p();
        this.f62956b.setDataSource(str);
    }

    /* JADX INFO: renamed from: a */
    public void m74297a(@NonNull FileDescriptor fileDescriptor, long j, long j2) throws IOException {
        m74290p();
        this.f62956b.setDataSource(fileDescriptor, j, j2);
    }

    public void setDataSource(@NonNull FileDescriptor fileDescriptor) throws IOException {
        m74290p();
        this.f62956b.setDataSource(fileDescriptor);
    }

    public void setScalableType(C17098c.b bVar) {
        this.f62957c = bVar;
        m74274a(getVideoWidth(), getVideoHeight());
    }

    /* JADX INFO: renamed from: a */
    public void m74296a(@Nullable MediaPlayer.OnPreparedListener onPreparedListener) throws IllegalStateException {
        this.f62956b.setOnPreparedListener(onPreparedListener);
        this.f62956b.prepareAsync();
        VideoStateListener videoStateListener = this.f62975u;
        if (videoStateListener != null) {
            videoStateListener.onVideoReady();
        }
    }

    public void setOnErrorListener(@Nullable MediaPlayer.OnErrorListener onErrorListener) {
        this.f62956b.setOnErrorListener(onErrorListener);
    }

    public void setOnCompletionListener(@Nullable MediaPlayer.OnCompletionListener onCompletionListener) {
        this.f62956b.setOnCompletionListener(onCompletionListener);
    }

    public void setOnInfoListener(@Nullable MediaPlayer.OnInfoListener onInfoListener) {
        this.f62956b.setOnInfoListener(onInfoListener);
    }

    public int getCurrentPosition() {
        return this.f62956b.getCurrentPosition();
    }

    public int getDuration() {
        return this.f62956b.getDuration();
    }

    public int getVideoHeight() {
        return this.f62956b.getVideoHeight();
    }

    public int getVideoWidth() {
        return this.f62956b.getVideoWidth();
    }

    /* JADX INFO: renamed from: a */
    public boolean m74299a() {
        return this.f62956b.isPlaying();
    }

    /* JADX INFO: renamed from: b */
    public void m74300b() {
        MediaPlayer mediaPlayer = this.f62956b;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    public void setLooping(boolean z) {
        MediaPlayer mediaPlayer = this.f62956b;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74295a(float f, float f2) {
        MediaPlayer mediaPlayer = this.f62956b;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f2);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m74301c() {
        MediaPlayer mediaPlayer = this.f62956b;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m74302d() {
        MediaPlayer mediaPlayer = this.f62956b;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m74303e() {
        this.f62956b.reset();
    }

    /* JADX INFO: renamed from: f */
    public void m74304f() {
        m74303e();
        Handler handler = this.f62979y;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f62979y = null;
        }
        this.f62980z = null;
        this.f62956b.release();
        this.f62956b = null;
    }

    /* JADX INFO: renamed from: a */
    private void m74277a(HashMap map) {
        String str;
        if (map.isEmpty() || !map.containsKey("SCALE") || (str = (String) map.get("SCALE")) == null) {
            return;
        }
        switch (str) {
            case "RIGHT_TOP_CROP":
                this.f62957c = C17098c.b.RIGHT_TOP_CROP;
                break;
            case "RIGHT_BOTTOM":
                this.f62957c = C17098c.b.RIGHT_BOTTOM;
                break;
            case "RIGHT_CENTER":
                this.f62957c = C17098c.b.RIGHT_CENTER;
                break;
            case "LEFT_TOP":
                this.f62957c = C17098c.b.LEFT_TOP;
                break;
            case "RIGHT_CENTER_CROP":
                this.f62957c = C17098c.b.RIGHT_CENTER_CROP;
                break;
            case "LEFT_TOP_CROP":
                this.f62957c = C17098c.b.LEFT_TOP_CROP;
                break;
            case "END_INSIDE":
                this.f62957c = C17098c.b.END_INSIDE;
                break;
            case "LEFT_BOTTOM":
                this.f62957c = C17098c.b.LEFT_BOTTOM;
                break;
            case "LEFT_CENTER":
                this.f62957c = C17098c.b.LEFT_CENTER;
                break;
            case "CENTER_CROP":
                this.f62957c = C17098c.b.CENTER_CROP;
                break;
            case "CENTER_BOTTOM_CROP":
                this.f62957c = C17098c.b.CENTER_BOTTOM_CROP;
                break;
            case "CENTER_TOP_CROP":
                this.f62957c = C17098c.b.CENTER_TOP_CROP;
                break;
            case "LEFT_CENTER_CROP":
                this.f62957c = C17098c.b.LEFT_CENTER_CROP;
                break;
            case "FIT_END":
                this.f62957c = C17098c.b.FIT_END;
                break;
            case "START_INSIDE":
                this.f62957c = C17098c.b.START_INSIDE;
                break;
            case "RIGHT_BOTTOM_CROP":
                this.f62957c = C17098c.b.RIGHT_BOTTOM_CROP;
                break;
            case "FIT_START":
                this.f62957c = C17098c.b.FIT_START;
                break;
            case "FIT_CENTER":
                this.f62957c = C17098c.b.FIT_CENTER;
                break;
            case "RIGHT_TOP":
                this.f62957c = C17098c.b.RIGHT_TOP;
                break;
            case "CENTER_BOTTOM":
                this.f62957c = C17098c.b.CENTER_BOTTOM;
                break;
            case "CENTER_TOP":
                this.f62957c = C17098c.b.CENTER_TOP;
                break;
            case "CENTER_INSIDE":
                this.f62957c = C17098c.b.CENTER_INSIDE;
                break;
            case "LEFT_BOTTOM_CROP":
                this.f62957c = C17098c.b.LEFT_BOTTOM_CROP;
                break;
            case "CENTER":
                this.f62957c = C17098c.b.CENTER;
                break;
            case "FIT_XY":
                this.f62957c = C17098c.b.FIT_XY;
                break;
            default:
                this.f62957c = C17098c.b.FIT_CENTER;
                break;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m74305g() {
        boolean z = !this.f62972r;
        this.f62972r = z;
        if (z) {
            m74295a(0.0f, 0.0f);
        } else {
            m74295a(1.0f, 1.0f);
        }
        return this.f62972r;
    }

    public String getVideoUrl() {
        return this.f62978x;
    }

    /* JADX INFO: renamed from: a */
    public void m74298a(String str) {
        int creativeWidth;
        int creativeHeight;
        if (C17248p.m75148a(str)) {
            m74307i();
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f62958d;
            if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a != null) {
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a.m75438b(80200);
                return;
            }
            return;
        }
        if (str.endsWith(PictureMimeType.JPG) || str.endsWith(".jpeg") || str.endsWith(PictureMimeType.PNG)) {
            m74307i();
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 = this.f62958d;
            if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 != null) {
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a2.m75438b(80201);
                return;
            }
            return;
        }
        C17288b c17288b = this.f62955a;
        if (c17288b != null) {
            this.f62967m = c17288b.getCreativeHeight();
            this.f62966l = this.f62955a.getCreativeWidth();
            this.f62965k = this.f62955a.m75486f();
            this.f62964j = this.f62955a.m75484e();
            this.f62968n = this.f62955a.m75496s();
        }
        try {
            new URI(str);
            this.f62957c = C17098c.b.FIT_CENTER;
            C17288b c17288b2 = this.f62955a;
            if (c17288b2 != null) {
                m74277a(c17288b2.m75478b());
                this.f62972r = this.f62955a.m75490i() && C17306q.m75560a().m75594h();
            }
            this.f62978x = str;
            m74290p();
            float fM75593g = C17306q.m75560a().m75593g();
            if (this.f62972r) {
                m74295a(0.0f, 0.0f);
            } else if (fM75593g > 0.0f) {
                m74295a(fM75593g, fM75593g);
            } else {
                m74295a(1.0f, 1.0f);
            }
            float fM75602p = C17306q.m75560a().m75602p();
            float fM75603q = C17306q.m75560a().m75603q();
            if (getCreativeWidth() == 1 && getCreativeHeight() == 1) {
                creativeHeight = -1;
                creativeWidth = -1;
            } else {
                creativeWidth = (int) ((getCreativeWidth() * fM75602p) + 0.5f);
                creativeHeight = (int) ((getCreativeHeight() * fM75603q) + 0.5f);
            }
            if (getCreativeLeft() == 0 && getCreativeTop() == 0) {
                setLayoutParams(new FrameLayout.LayoutParams(creativeWidth, creativeHeight, 17));
            } else {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(creativeWidth, creativeHeight, BadgeDrawable.TOP_START);
                layoutParams.setMargins((int) ((getCreativeLeft() * fM75602p) + 0.5f), (int) ((getCreativeTop() * fM75603q) + 0.5f), 0, 0);
                setLayoutParams(layoutParams);
            }
            setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.octopus.ad.d.1
                @Override // android.media.MediaPlayer.OnCompletionListener
                public void onCompletion(MediaPlayer mediaPlayer) {
                    TextureViewSurfaceTextureListenerC17138d.this.f62963i = true;
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62959e != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62959e.m74992aj();
                    }
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62958d != null && !TextureViewSurfaceTextureListenerC17138d.this.f62960f) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62958d.m75458o();
                    }
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62975u != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62975u.onVideoCompleted();
                    }
                    C17288b c17288b3 = TextureViewSurfaceTextureListenerC17138d.this.f62955a;
                    if (c17288b3 == null || c17288b3.m75477a(1)) {
                        if (TextureViewSurfaceTextureListenerC17138d.this.f62958d instanceof C17292f) {
                            if (((C17292f) TextureViewSurfaceTextureListenerC17138d.this.f62958d).getAdImplementation() != null) {
                                ((C17191e) ((C17292f) TextureViewSurfaceTextureListenerC17138d.this.f62958d).getAdImplementation()).m74612f();
                            } else {
                                Log.d("OctopusAd", "Error in incentive video ad adaptation model !");
                            }
                        }
                    } else {
                        Log.d("OctopusAd", "We can't go next, just stand here");
                    }
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62958d != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62958d.m75462s();
                    }
                }
            });
            setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.octopus.ad.d.2
                @Override // android.media.MediaPlayer.OnInfoListener
                public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                    if (i == 3 || i == 702) {
                        if (TextureViewSurfaceTextureListenerC17138d.this.f62958d != null && TextureViewSurfaceTextureListenerC17138d.this.f62958d.getAdDispatcher() != null) {
                            TextureViewSurfaceTextureListenerC17138d.this.m74292r();
                            TextureViewSurfaceTextureListenerC17138d.this.f62958d.m75452i();
                            TextureViewSurfaceTextureListenerC17138d.this.f62958d.getAdDispatcher().mo74691d();
                        }
                        if (TextureViewSurfaceTextureListenerC17138d.this.f62976v != null) {
                            TextureViewSurfaceTextureListenerC17138d.this.f62976v.m74096c();
                        }
                        if (TextureViewSurfaceTextureListenerC17138d.this.f62977w == null) {
                            return false;
                        }
                        TextureViewSurfaceTextureListenerC17138d.this.f62977w.m74098e();
                        return false;
                    }
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62976v == null || !TextureViewSurfaceTextureListenerC17138d.this.f62976v.m74099f()) {
                        return false;
                    }
                    TextureViewSurfaceTextureListenerC17138d.this.f62976v.m74095b();
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62975u != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62975u.onVideoStart();
                    }
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62958d != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62958d.m75427a(TextureViewSurfaceTextureListenerC17138d.this);
                    }
                    TextureViewSurfaceTextureListenerC17138d.this.m74291q();
                    return false;
                }
            });
            setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.octopus.ad.d.3
                @Override // android.media.MediaPlayer.OnErrorListener
                public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                    Log.e("OctopusAd_Video", "MediaPlayer OnErrorListener: what: " + i + " extra: " + i2);
                    if (i != -38) {
                        if (TextureViewSurfaceTextureListenerC17138d.this.f62958d != null) {
                            TextureViewSurfaceTextureListenerC17138d.this.f62958d.m75438b(80202);
                        }
                    } else {
                        TextureViewSurfaceTextureListenerC17138d.this.m74301c();
                    }
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62975u == null) {
                        return false;
                    }
                    TextureViewSurfaceTextureListenerC17138d.this.f62975u.onVideoError(i, i2);
                    return false;
                }
            });
        } catch (NullPointerException | URISyntaxException unused) {
            m74307i();
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a3 = this.f62958d;
            if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a3 != null) {
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a3.m75438b(80201);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m74291q() {
        if (this.f62977w == null) {
            C17095a c17095a = new C17095a(10000L, 50L);
            this.f62977w = c17095a;
            c17095a.m74094a(new InterfaceC17096b() { // from class: com.octopus.ad.d.4
                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74102a(long j) {
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: b */
                public void mo74103b() {
                }

                @Override // com.octopus.p1218ad.p1220b.InterfaceC17096b
                /* JADX INFO: renamed from: a */
                public void mo74101a() {
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62976v != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62976v.m74096c();
                        return;
                    }
                    TextureViewSurfaceTextureListenerC17138d textureViewSurfaceTextureListenerC17138d = TextureViewSurfaceTextureListenerC17138d.this;
                    if (textureViewSurfaceTextureListenerC17138d.f62955a == null || !textureViewSurfaceTextureListenerC17138d.f62958d.m75445d()) {
                        return;
                    }
                    TextureViewSurfaceTextureListenerC17138d.this.m74292r();
                }
            });
        }
        this.f62977w.m74093a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public void m74292r() {
        if (this.f62962h) {
            return;
        }
        this.f62962h = true;
        if (this.f62955a != null && this.f62958d.m75445d() && this.f62976v == null) {
            if (this.f62969o <= 0) {
                this.f62969o = 10;
                this.f62970p = true;
            }
            this.f62958d.m75419a(this.f62969o, this.f62955a.m75488g(), this.f62955a.m75489h());
        }
    }

    /* JADX INFO: renamed from: s */
    private void m74293s() {
        this.f62979y = new Handler();
        this.f62980z = new Runnable() { // from class: com.octopus.ad.d.5
            @Override // java.lang.Runnable
            public void run() {
                int i;
                MediaPlayer mediaPlayer = TextureViewSurfaceTextureListenerC17138d.this.f62956b;
                if (mediaPlayer == null || !mediaPlayer.isPlaying() || TextureViewSurfaceTextureListenerC17138d.this.f62956b.getDuration() <= 0) {
                    return;
                }
                int duration = TextureViewSurfaceTextureListenerC17138d.this.f62956b.getDuration();
                int currentPosition = TextureViewSurfaceTextureListenerC17138d.this.f62956b.getCurrentPosition();
                C17177f.m74449a("OctopusAd", "currentPosition:" + currentPosition + "/" + duration);
                int i2 = currentPosition / 1000;
                if (i2 == duration / 4000) {
                    i = 1;
                } else if (i2 == duration / 2000) {
                    i = 2;
                } else {
                    i = i2 == (duration * 3) / 4000 ? 3 : 0;
                }
                if (i > 0 && TextureViewSurfaceTextureListenerC17138d.this.f62959e != null) {
                    TextureViewSurfaceTextureListenerC17138d.this.f62959e.m75004c(i);
                }
                C17177f.m74449a("OctopusAd", "video progress:" + i);
                TextureViewSurfaceTextureListenerC17138d.this.m74294t();
            }
        };
        m74296a(new MediaPlayer.OnPreparedListener() { // from class: com.octopus.ad.d.6
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                TextureViewSurfaceTextureListenerC17138d.this.setScalableType(C17098c.b.FIT_CENTER);
                TextureViewSurfaceTextureListenerC17138d.this.f62969o = mediaPlayer.getDuration() / 1000;
                Log.d("OctopusAd", "mPlayTime:" + TextureViewSurfaceTextureListenerC17138d.this.f62969o);
                if (TextureViewSurfaceTextureListenerC17138d.this.f62971q) {
                    C17238f.m75102e(C17238f.f63732a, "Video start called!");
                    TextureViewSurfaceTextureListenerC17138d.this.m74301c();
                    TextureViewSurfaceTextureListenerC17138d.this.f62953A = a.NRF_START;
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62959e != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62959e.m74990ah();
                    }
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62975u != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62975u.onVideoStart();
                    }
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62958d != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62958d.m75456m();
                    }
                    TextureViewSurfaceTextureListenerC17138d.this.m74294t();
                } else {
                    TextureViewSurfaceTextureListenerC17138d.this.f62953A = a.NRF_PAUSE;
                }
                if (TextureViewSurfaceTextureListenerC17138d.this.f62969o <= 0) {
                    Log.e("OctopusAd_Video", "Video Play Time = 0");
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62958d != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62958d.m75438b(80202);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m74294t() {
        Handler handler = this.f62979y;
        if (handler == null || this.f62980z == null) {
            return;
        }
        handler.removeCallbacksAndMessages(null);
        this.f62979y.postDelayed(this.f62980z, 1000L);
    }

    /* JADX INFO: renamed from: h */
    public void m74306h() {
        C17230f c17230f;
        if (TextUtils.isEmpty(this.f62978x)) {
            return;
        }
        try {
            C17272h c17272hM75584b = C17306q.m75560a().m75584b();
            if (c17272hM75584b != null && c17272hM75584b.m75261b(this.f62978x)) {
                setDataSource(c17272hM75584b.m75257a(this.f62978x));
            } else {
                setDataSource(this.f62978x);
            }
            m74293s();
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f62958d;
            if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a == null || abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getMediaType() == EnumC17305p.SPLASH || (c17230f = this.f62959e) == null) {
                return;
            }
            c17230f.m74982a(this.f62958d.m75450g(), new InterfaceC17084a() { // from class: com.octopus.ad.d.7
                @Override // com.octopus.p1218ad.InterfaceC17084a
                /* JADX INFO: renamed from: a */
                public void mo73445a(boolean z) {
                    if (TextureViewSurfaceTextureListenerC17138d.this.f62958d.getAdDispatcher() != null) {
                        TextureViewSurfaceTextureListenerC17138d.this.f62958d.getAdDispatcher().mo74688a(z);
                    }
                }
            });
        } catch (Exception e) {
            Log.e("OctopusAd_Video", "video play fail：" + e.getMessage());
            AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 = this.f62958d;
            if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 != null) {
                abstractViewTreeObserverOnGlobalLayoutListenerC17287a2.m75438b(80202);
            }
        }
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    public C17288b getAdWebView() {
        return this.f62955a;
    }

    /* JADX INFO: renamed from: i */
    public void m74307i() {
        C17288b c17288b = this.f62955a;
        if (c17288b != null) {
            c17288b.m75493p();
        }
        this.f62961g = true;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    /* JADX INFO: renamed from: j */
    public boolean mo74308j() {
        return this.f62961g;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    /* JADX INFO: renamed from: k */
    public void mo74309k() {
        m74302d();
        C17095a c17095a = this.f62977w;
        if (c17095a != null) {
            c17095a.m74097d();
        }
        ViewUtil.removeChildFromParent(this);
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    /* JADX INFO: renamed from: l */
    public void mo74310l() {
        if (this.f62958d != null) {
            C17230f c17230f = this.f62959e;
            if (c17230f != null) {
                this.f62973s = c17230f.m74964T();
            }
            this.f62974t = new ViewOnTouchListenerC17294h(this, this.f62973s, new ViewOnTouchListenerC17294h.a() { // from class: com.octopus.ad.d.8
                @Override // com.octopus.p1218ad.internal.p1264e.ViewOnTouchListenerC17294h.a
                /* JADX INFO: renamed from: a */
                public void mo74314a(View view, C17088d c17088d) {
                    TextureViewSurfaceTextureListenerC17138d.this.m74275a(c17088d);
                }
            });
            if (this.f62960f) {
                this.f62958d.m75446e(this);
            } else {
                this.f62958d.m75444d(this);
                this.f62958d.m75428a(this, this.f62972r);
            }
            this.f62958d.m75441c(this);
            this.f62958d.m75448f(this);
            C17288b c17288b = this.f62955a;
            if (c17288b != null && c17288b.m75483d()) {
                if (this.f62958d.getMediaType() == EnumC17305p.INTERSTITIAL || this.f62958d.getMediaType() == EnumC17305p.FULLSCREEN) {
                    this.f62958d.m75421a(this.f62955a.m75488g(), this.f62955a.m75489h(), this);
                } else if (this.f62958d.getMediaType() == EnumC17305p.REWARD) {
                    this.f62958d.m75419a(this.f62969o, this.f62955a.m75488g(), Math.min(this.f62955a.m75489h(), this.f62969o));
                }
                this.f62958d.setAdWebView(this.f62955a);
                this.f62958d.m75427a(this);
            }
            if (this.f62955a == null || !this.f62958d.m75445d()) {
                return;
            }
            m74291q();
        }
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    public int getCreativeWidth() {
        return this.f62966l;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    public int getCreativeHeight() {
        return this.f62967m;
    }

    public int getCreativeLeft() {
        return this.f62964j;
    }

    public void setCreativeLeft(int i) {
        this.f62964j = i;
    }

    public int getCreativeTop() {
        return this.f62965k;
    }

    public void setCreativeTop(int i) {
        this.f62965k = i;
    }

    public int getRefreshInterval() {
        return this.f62968n;
    }

    public void setRefreshInterval(int i) {
        this.f62968n = i;
    }

    /* JADX INFO: renamed from: m */
    public void m74311m() {
        if (this.f62970p) {
            C17095a c17095a = this.f62976v;
            if (c17095a != null) {
                c17095a.m74095b();
                return;
            }
            return;
        }
        if (this.f62963i || this.f62953A != a.NRF_START) {
            return;
        }
        m74300b();
        C17095a c17095a2 = this.f62976v;
        if (c17095a2 != null) {
            c17095a2.m74095b();
        }
        C17230f c17230f = this.f62959e;
        if (c17230f != null) {
            c17230f.m74991ai();
        }
        VideoStateListener videoStateListener = this.f62975u;
        if (videoStateListener != null) {
            videoStateListener.onVideoPause();
        }
        this.f62953A = a.NRF_PAUSE;
    }

    /* JADX INFO: renamed from: n */
    public void m74312n() {
        if (this.f62970p) {
            C17095a c17095a = this.f62976v;
            if (c17095a != null) {
                c17095a.m74096c();
                return;
            }
            return;
        }
        if (this.f62963i || this.f62953A != a.NRF_PAUSE) {
            return;
        }
        m74301c();
        C17095a c17095a2 = this.f62976v;
        if (c17095a2 != null) {
            c17095a2.m74096c();
        }
        VideoStateListener videoStateListener = this.f62975u;
        if (videoStateListener != null) {
            videoStateListener.onVideoResume();
        }
        this.f62953A = a.NRF_START;
    }

    @Override // com.octopus.p1218ad.internal.p1264e.InterfaceC17289c
    /* JADX INFO: renamed from: o */
    public void mo74313o() {
        mo74309k();
    }

    /* JADX INFO: renamed from: b */
    private void m74280b(int i, int i2) {
        this.f62971q = i == 0 && i2 == 0;
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        m74280b(i, getVisibility());
    }

    @Override // android.view.TextureView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        m74280b(getWindowVisibility(), i);
    }

    public void setOpt(int i) {
        this.f62954B = i;
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        ViewOnTouchListenerC17294h viewOnTouchListenerC17294h = this.f62974t;
        if (viewOnTouchListenerC17294h != null) {
            return viewOnTouchListenerC17294h.onTouch(this, motionEvent);
        }
        return super.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74275a(C17088d c17088d) {
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a = this.f62958d;
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a == null || abstractViewTreeObserverOnGlobalLayoutListenerC17287a.getAdDispatcher() == null) {
            return;
        }
        AbstractViewTreeObserverOnGlobalLayoutListenerC17287a abstractViewTreeObserverOnGlobalLayoutListenerC17287a2 = this.f62958d;
        abstractViewTreeObserverOnGlobalLayoutListenerC17287a2.f63980i++;
        if (abstractViewTreeObserverOnGlobalLayoutListenerC17287a2.m75450g()) {
            this.f62958d.getAdDispatcher().mo74689b();
        }
        C17230f c17230f = this.f62959e;
        if (c17230f != null) {
            c17230f.m74981a(this.f62958d.getOpensNativeBrowser());
            this.f62959e.m74975a(this, this.f62954B, this.f62958d.m75450g(), c17088d);
        }
    }

    public void setCountDownTimer(C17095a c17095a) {
        this.f62976v = c17095a;
    }
}

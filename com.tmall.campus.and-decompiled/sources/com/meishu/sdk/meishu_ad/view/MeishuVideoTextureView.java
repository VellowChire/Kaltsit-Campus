package com.meishu.sdk.meishu_ad.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.meishu.sdk.core.safe.C16028d;
import com.meishu.sdk.core.safe.C16029e;
import com.meishu.sdk.core.safe.C16031g;
import com.meishu.sdk.core.safe.C16032h;
import com.meishu.sdk.core.safe.C16035k;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.TextureViewSurfaceTextureListenerC16037m;
import com.meishu.sdk.core.utils.LogUtil;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuVideoTextureView extends TextureView {

    /* JADX INFO: renamed from: a */
    public String f60985a;

    /* JADX INFO: renamed from: b */
    public MediaPlayer f60986b;

    /* JADX INFO: renamed from: c */
    public MediaPlayer.OnPreparedListener f60987c;

    /* JADX INFO: renamed from: d */
    public MediaPlayer.OnCompletionListener f60988d;

    /* JADX INFO: renamed from: e */
    public MediaPlayer.OnInfoListener f60989e;

    /* JADX INFO: renamed from: f */
    public MediaPlayer.OnVideoSizeChangedListener f60990f;

    /* JADX INFO: renamed from: g */
    public boolean f60991g;

    /* JADX INFO: renamed from: h */
    public Surface f60992h;

    /* JADX INFO: renamed from: i */
    public int f60993i;

    /* JADX INFO: renamed from: j */
    public int f60994j;

    /* JADX INFO: renamed from: k */
    public boolean f60995k;

    /* JADX INFO: renamed from: l */
    public Surface f60996l;

    /* JADX INFO: renamed from: m */
    public int f60997m;

    /* JADX INFO: renamed from: n */
    public SurfaceTexture f60998n;

    /* JADX INFO: renamed from: o */
    public TextureView.SurfaceTextureListener f60999o;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView$a */
    public class C16277a extends C16032h {
        public C16277a() {
        }

        @Override // com.meishu.sdk.core.safe.C16032h
        /* JADX INFO: renamed from: a */
        public void mo71783a(MediaPlayer mediaPlayer) {
            MeishuVideoTextureView meishuVideoTextureView = MeishuVideoTextureView.this;
            meishuVideoTextureView.f60991g = true;
            MediaPlayer.OnPreparedListener onPreparedListener = meishuVideoTextureView.f60987c;
            if (onPreparedListener != null) {
                onPreparedListener.onPrepared(mediaPlayer);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView$b */
    public class C16278b extends C16029e {
        public C16278b() {
        }

        @Override // com.meishu.sdk.core.safe.C16029e
        /* JADX INFO: renamed from: a */
        public void mo71781a(MediaPlayer mediaPlayer) {
            MediaPlayer.OnCompletionListener onCompletionListener = MeishuVideoTextureView.this.f60988d;
            if (onCompletionListener != null) {
                onCompletionListener.onCompletion(mediaPlayer);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView$c */
    public class C16279c extends C16028d {
        public C16279c() {
        }

        @Override // com.meishu.sdk.core.safe.C16028d
        /* JADX INFO: renamed from: a */
        public void mo71780a(MediaPlayer mediaPlayer, int i) {
            LogUtil.m71801d(MeishuVideoTextureView.this.f60985a, "video buffer: " + i);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView$d */
    public class C16280d extends C16031g {
        public C16280d() {
        }

        @Override // com.meishu.sdk.core.safe.C16031g
        public boolean safeOnInfo(MediaPlayer mediaPlayer, int i, int i2) {
            LogUtil.m71801d(MeishuVideoTextureView.this.f60985a, "media player info: " + i + TextNode.PADDING_TEXT + i2);
            MediaPlayer.OnInfoListener onInfoListener = MeishuVideoTextureView.this.f60989e;
            if (onInfoListener != null) {
                return onInfoListener.onInfo(mediaPlayer, i, i2);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView$e */
    public class C16281e extends C16035k {
        public C16281e() {
        }

        @Override // com.meishu.sdk.core.safe.C16035k
        public void safeOnVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2) {
            int measuredWidth;
            int measuredHeight;
            MeishuVideoTextureView meishuVideoTextureView = MeishuVideoTextureView.this;
            meishuVideoTextureView.f60993i = i;
            meishuVideoTextureView.f60994j = i2;
            MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener = meishuVideoTextureView.f60990f;
            if (onVideoSizeChangedListener != null) {
                onVideoSizeChangedListener.onVideoSizeChanged(mediaPlayer, i, i2);
            }
            MeishuVideoTextureView meishuVideoTextureView2 = MeishuVideoTextureView.this;
            if (meishuVideoTextureView2.f60996l != null) {
                return;
            }
            LogUtil.m71804i(meishuVideoTextureView2.f60985a, "" + i + TextNode.PADDING_TEXT + i2);
            if (MeishuVideoTextureView.this.getParent() instanceof View) {
                measuredWidth = ((View) MeishuVideoTextureView.this.getParent()).getMeasuredWidth();
                measuredHeight = ((View) MeishuVideoTextureView.this.getParent()).getMeasuredHeight();
            } else {
                measuredWidth = MeishuVideoTextureView.this.getMeasuredWidth();
                measuredHeight = MeishuVideoTextureView.this.getMeasuredHeight();
            }
            Matrix matrixM72179a = MeishuVideoTextureView.this.m72179a(measuredWidth, measuredHeight);
            MeishuVideoTextureView meishuVideoTextureView3 = MeishuVideoTextureView.this;
            if (!meishuVideoTextureView3.f60995k) {
                meishuVideoTextureView3.m72181a(measuredWidth, measuredHeight, matrixM72179a);
            } else {
                meishuVideoTextureView3.setTransform(matrixM72179a);
                MeishuVideoTextureView.this.postInvalidate();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView$f */
    public class C16282f extends TextureViewSurfaceTextureListenerC16037m {
        public C16282f() {
        }

        @Override // com.meishu.sdk.core.safe.TextureViewSurfaceTextureListenerC16037m
        public void safeOnSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            try {
                MeishuVideoTextureView meishuVideoTextureView = MeishuVideoTextureView.this;
                meishuVideoTextureView.f60998n = surfaceTexture;
                if (meishuVideoTextureView.f60986b != null) {
                    meishuVideoTextureView.f60992h = new Surface(surfaceTexture);
                    MeishuVideoTextureView meishuVideoTextureView2 = MeishuVideoTextureView.this;
                    meishuVideoTextureView2.f60986b.setSurface(meishuVideoTextureView2.f60992h);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.core.safe.TextureViewSurfaceTextureListenerC16037m
        public boolean safeOnSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return false;
        }

        @Override // com.meishu.sdk.core.safe.TextureViewSurfaceTextureListenerC16037m
        public void safeOnSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // com.meishu.sdk.core.safe.TextureViewSurfaceTextureListenerC16037m
        public void safeOnSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView$g */
    public class C16283g extends RunnableC16036l {
        public C16283g() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            MeishuVideoTextureView.this.requestLayout();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView$h */
    public class C16284h extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f61007a;

        public C16284h(MeishuVideoTextureView meishuVideoTextureView, int i) {
            this.f61007a = i;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            try {
                outline.setRoundRect(new Rect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight()), this.f61007a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public MeishuVideoTextureView(Context context) {
        super(context);
        this.f60985a = getClass().getSimpleName();
        this.f60991g = false;
        this.f60995k = true;
        this.f60997m = 1;
        this.f60999o = new C16282f();
        m72180a();
    }

    /* JADX INFO: renamed from: a */
    public void m72180a() {
        m72182a(new MediaPlayer());
    }

    /* JADX INFO: renamed from: b */
    public boolean m72183b() {
        try {
            MediaPlayer mediaPlayer = this.f60986b;
            if (mediaPlayer != null) {
                return mediaPlayer.isPlaying();
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m72184c() {
        LogUtil.m71801d(this.f60985a, "pause");
        MediaPlayer mediaPlayer = this.f60986b;
        if (mediaPlayer == null || !this.f60991g) {
            return;
        }
        try {
            mediaPlayer.pause();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m72185d() {
        LogUtil.m71801d(this.f60985a, "resume");
        try {
            MediaPlayer mediaPlayer = this.f60986b;
            if (mediaPlayer == null || !this.f60991g) {
                return;
            }
            mediaPlayer.start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m72186e() {
        LogUtil.m71801d(this.f60985a, "start");
        try {
            MediaPlayer mediaPlayer = this.f60986b;
            if (mediaPlayer == null || !this.f60991g) {
                return;
            }
            mediaPlayer.start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public int getCurrentPosition() {
        try {
            MediaPlayer mediaPlayer = this.f60986b;
            if (mediaPlayer == null || !this.f60991g) {
                return 0;
            }
            return mediaPlayer.getCurrentPosition();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public int getDuration() {
        try {
            MediaPlayer mediaPlayer = this.f60986b;
            if (mediaPlayer == null || !this.f60991g) {
                return 0;
            }
            return mediaPlayer.getDuration();
        } catch (Throwable th) {
            th.printStackTrace();
            return 0;
        }
    }

    public MediaPlayer getMediaPlayer() {
        return this.f60986b;
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth;
        int measuredHeight;
        super.onLayout(z, i, i2, i3, i4);
        if (z) {
            if (getParent() instanceof View) {
                measuredWidth = ((View) getParent()).getMeasuredWidth();
                measuredHeight = ((View) getParent()).getMeasuredHeight();
            } else {
                measuredWidth = getMeasuredWidth();
                measuredHeight = getMeasuredHeight();
            }
            if (this.f60995k) {
                return;
            }
            m72181a(measuredWidth, measuredHeight, m72179a(measuredWidth, measuredHeight));
        }
    }

    @Override // android.view.TextureView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    public void setDisplayMode(int i) {
        if (i == 1 || i == 2) {
            this.f60997m = i;
        }
    }

    public void setInitMute(boolean z) {
        if (z) {
            this.f60986b.setVolume(0.0f, 0.0f);
        } else {
            this.f60986b.setVolume(1.0f, 1.0f);
        }
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        if (this.f60986b != null) {
            this.f60988d = onCompletionListener;
        }
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        MediaPlayer mediaPlayer = this.f60986b;
        if (mediaPlayer != null) {
            mediaPlayer.setOnErrorListener(onErrorListener);
        }
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        if (this.f60986b != null) {
            this.f60989e = onInfoListener;
        }
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        if (this.f60986b != null) {
            this.f60987c = onPreparedListener;
        }
    }

    public void setOnVideoSizeChangedListener(MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        this.f60990f = onVideoSizeChangedListener;
    }

    public void setUseTransform(boolean z) {
        this.f60995k = z;
    }

    public void setVideoPath(String str) {
        MediaPlayer mediaPlayer = this.f60986b;
        if (mediaPlayer == null) {
            return;
        }
        try {
            mediaPlayer.setDataSource(str);
            this.f60986b.prepareAsync();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72182a(MediaPlayer mediaPlayer) {
        this.f60986b = mediaPlayer;
        mediaPlayer.setAudioStreamType(3);
        this.f60986b.setScreenOnWhilePlaying(true);
        this.f60986b.setOnPreparedListener(new C16277a());
        this.f60986b.setOnCompletionListener(new C16278b());
        this.f60986b.setOnBufferingUpdateListener(new C16279c());
        this.f60986b.setOnInfoListener(new C16280d());
        this.f60986b.setOnVideoSizeChangedListener(new C16281e());
        setSurfaceTextureListener(this.f60999o);
    }

    public void setRadius(int i) {
        try {
            setOutlineProvider(new C16284h(this, i));
            setClipToOutline(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public Matrix m72179a(float f, float f2) {
        if (f == 0.0f || f2 == 0.0f || this.f60993i == 0 || this.f60994j == 0) {
            return null;
        }
        LogUtil.m71801d(this.f60985a, "adjustVideoRadio " + f + TextNode.PADDING_TEXT + f2 + TextNode.PADDING_TEXT + this.f60993i + TextNode.PADDING_TEXT + this.f60994j);
        float f3 = f / ((float) this.f60993i);
        float f4 = f2 / ((float) this.f60994j);
        Matrix matrix = new Matrix();
        matrix.preTranslate((f - ((float) this.f60993i)) / 2.0f, (f2 - ((float) this.f60994j)) / 2.0f);
        matrix.preScale(((float) this.f60993i) / f, ((float) this.f60994j) / f2);
        if (2 == this.f60997m) {
            matrix.postScale(f3, f4, f / 2.0f, f2 / 2.0f);
        } else if (f3 >= f4) {
            matrix.postScale(f4, f4, f / 2.0f, f2 / 2.0f);
        } else {
            matrix.postScale(f3, f3, f / 2.0f, f2 / 2.0f);
        }
        return matrix;
    }

    /* JADX INFO: renamed from: a */
    public final void m72181a(int i, int i2, Matrix matrix) {
        if (matrix == null) {
            return;
        }
        RectF rectF = new RectF(0.0f, 0.0f, i, i2);
        matrix.mapRect(rectF);
        LogUtil.m71804i(this.f60985a, "changeViewSize " + matrix + TextNode.PADDING_TEXT + ((int) rectF.width()) + TextNode.PADDING_TEXT + ((int) rectF.height()));
        getLayoutParams().width = (int) rectF.width();
        getLayoutParams().height = ((int) rectF.height()) + 1;
        post(new C16283g());
    }

    public MeishuVideoTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f60985a = getClass().getSimpleName();
        this.f60991g = false;
        this.f60995k = true;
        this.f60997m = 1;
        this.f60999o = new C16282f();
        m72180a();
    }

    public MeishuVideoTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f60985a = getClass().getSimpleName();
        this.f60991g = false;
        this.f60995k = true;
        this.f60997m = 1;
        this.f60999o = new C16282f();
        m72180a();
    }
}

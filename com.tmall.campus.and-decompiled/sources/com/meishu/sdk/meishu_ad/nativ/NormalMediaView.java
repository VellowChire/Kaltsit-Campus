package com.meishu.sdk.meishu_ad.nativ;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.activity.MeishuDetailActivity;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import com.meishu.sdk.core.safe.HandlerC16027c;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.SafeBroadcastReceiver;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.view.RoundImageView;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.meishu_ad.lifecycle.C16218c;
import com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class NormalMediaView extends FrameLayout implements InterfaceC16223n0 {

    /* JADX INFO: renamed from: b0 */
    public static final /* synthetic */ int f60612b0 = 0;

    /* JADX INFO: renamed from: A */
    public InterfaceC16223n0.c f60613A;

    /* JADX INFO: renamed from: B */
    public InterfaceC16223n0.b f60614B;

    /* JADX INFO: renamed from: C */
    public InterfaceC16232e f60615C;

    /* JADX INFO: renamed from: D */
    public MediaPlayer.OnInfoListener f60616D;

    /* JADX INFO: renamed from: E */
    public InterfaceC16228a f60617E;

    /* JADX INFO: renamed from: F */
    public boolean f60618F;

    /* JADX INFO: renamed from: G */
    public C16218c f60619G;

    /* JADX INFO: renamed from: H */
    public volatile boolean f60620H;

    /* JADX INFO: renamed from: I */
    public volatile boolean f60621I;

    /* JADX INFO: renamed from: J */
    public volatile boolean f60622J;

    /* JADX INFO: renamed from: K */
    public volatile boolean f60623K;

    /* JADX INFO: renamed from: L */
    @SuppressLint({"HandlerLeak"})
    public Handler f60624L;

    /* JADX INFO: renamed from: M */
    public int f60625M;

    /* JADX INFO: renamed from: N */
    public int f60626N;

    /* JADX INFO: renamed from: O */
    public boolean f60627O;

    /* JADX INFO: renamed from: P */
    public RecylcerAdInteractionListener f60628P;

    /* JADX INFO: renamed from: Q */
    public String f60629Q;

    /* JADX INFO: renamed from: R */
    public ImageView f60630R;

    /* JADX INFO: renamed from: S */
    public boolean f60631S;

    /* JADX INFO: renamed from: T */
    public boolean f60632T;

    /* JADX INFO: renamed from: U */
    public boolean f60633U;

    /* JADX INFO: renamed from: V */
    public List<InterfaceC16223n0.a> f60634V;

    /* JADX INFO: renamed from: W */
    public BroadcastReceiver f60635W;

    /* JADX INFO: renamed from: a */
    public final String f60636a;

    /* JADX INFO: renamed from: a0 */
    public InterfaceC16227d f60637a0;

    /* JADX INFO: renamed from: b */
    public MeishuVideoTextureView f60638b;

    /* JADX INFO: renamed from: c */
    public C15950i f60639c;

    /* JADX INFO: renamed from: d */
    public TextView f60640d;

    /* JADX INFO: renamed from: e */
    public TextView f60641e;

    /* JADX INFO: renamed from: f */
    public ProgressBar f60642f;

    /* JADX INFO: renamed from: g */
    public boolean f60643g;

    /* JADX INFO: renamed from: h */
    public int f60644h;

    /* JADX INFO: renamed from: i */
    public int f60645i;

    /* JADX INFO: renamed from: j */
    public long f60646j;

    /* JADX INFO: renamed from: k */
    public String f60647k;

    /* JADX INFO: renamed from: l */
    public String f60648l;

    /* JADX INFO: renamed from: m */
    public boolean f60649m;

    /* JADX INFO: renamed from: n */
    public boolean f60650n;

    /* JADX INFO: renamed from: o */
    public boolean f60651o;

    /* JADX INFO: renamed from: p */
    public int f60652p;

    /* JADX INFO: renamed from: q */
    public InterfaceC16229b f60653q;

    /* JADX INFO: renamed from: r */
    public boolean f60654r;

    /* JADX INFO: renamed from: s */
    public boolean f60655s;

    /* JADX INFO: renamed from: t */
    public boolean f60656t;

    /* JADX INFO: renamed from: u */
    public boolean f60657u;

    /* JADX INFO: renamed from: v */
    public boolean f60658v;

    /* JADX INFO: renamed from: w */
    public boolean f60659w;

    /* JADX INFO: renamed from: x */
    public float f60660x;

    /* JADX INFO: renamed from: y */
    public float f60661y;

    /* JADX INFO: renamed from: z */
    public boolean f60662z;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.NormalMediaView$a */
    public class C16224a extends RunnableC16036l {
        public C16224a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            InterfaceC16228a interfaceC16228a;
            NormalMediaView normalMediaView = NormalMediaView.this;
            if (!normalMediaView.f60618F && (interfaceC16228a = normalMediaView.f60617E) != null) {
                interfaceC16228a.onADExposure();
            }
            RecylcerAdInteractionListener recylcerAdInteractionListener = NormalMediaView.this.f60628P;
            if (recylcerAdInteractionListener != null) {
                recylcerAdInteractionListener.onAdExposure();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.NormalMediaView$b */
    public class C16225b extends SafeBroadcastReceiver {
        public C16225b() {
        }

        @Override // com.meishu.sdk.core.safe.SafeBroadcastReceiver
        /* JADX INFO: renamed from: a */
        public void mo71691a(Context context, Intent intent) {
            C16078f.m71872b(NormalMediaView.this.getContext(), NormalMediaView.this.f60653q);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.NormalMediaView$c */
    public class HandlerC16226c extends HandlerC16027c {
        public HandlerC16226c() {
        }

        @Override // com.meishu.sdk.core.safe.HandlerC16027c
        /* JADX INFO: renamed from: a */
        public void mo71779a(Message message) {
            super.mo71779a(message);
            int currentPosition = NormalMediaView.this.f60638b.getCurrentPosition();
            NormalMediaView normalMediaView = NormalMediaView.this;
            normalMediaView.m72087a(normalMediaView.f60640d, currentPosition);
            NormalMediaView.this.f60642f.setProgress(currentPosition);
            long duration = NormalMediaView.this.f60638b.getDuration();
            NormalMediaView normalMediaView2 = NormalMediaView.this;
            if (normalMediaView2.f60646j > duration) {
                normalMediaView2.f60646j = duration - 100;
            }
            InterfaceC16232e interfaceC16232e = normalMediaView2.f60615C;
            if (interfaceC16232e != null && normalMediaView2.f60652p == 1 && currentPosition > 0 && duration > 0) {
                interfaceC16232e.onProgressUpdate(currentPosition, duration);
            }
            NormalMediaView normalMediaView3 = NormalMediaView.this;
            long j = normalMediaView3.f60646j;
            if (j > 0 && currentPosition >= j && !normalMediaView3.f60620H) {
                NormalMediaView.this.f60620H = true;
                InterfaceC16223n0.b bVar = NormalMediaView.this.f60614B;
                if (bVar != null) {
                    bVar.onKeepTimeFinished();
                }
            }
            double d = (currentPosition * 1.0f) / duration;
            if (d < 0.25d || d >= 0.5d) {
                if (d < 0.5d || d >= 0.75d) {
                    if (d >= 0.75d && d < 1.0d && !NormalMediaView.this.f60623K) {
                        InterfaceC16232e interfaceC16232e2 = NormalMediaView.this.f60615C;
                        if (interfaceC16232e2 != null) {
                            interfaceC16232e2.onVideoThreeQuarter();
                        }
                        NormalMediaView.this.f60623K = true;
                    }
                } else if (!NormalMediaView.this.f60622J) {
                    InterfaceC16232e interfaceC16232e3 = NormalMediaView.this.f60615C;
                    if (interfaceC16232e3 != null) {
                        interfaceC16232e3.onVideoOneHalf();
                    }
                    NormalMediaView.this.f60622J = true;
                }
            } else if (!NormalMediaView.this.f60621I) {
                InterfaceC16232e interfaceC16232e4 = NormalMediaView.this.f60615C;
                if (interfaceC16232e4 != null) {
                    interfaceC16232e4.onVideoOneQuarter();
                }
                NormalMediaView.this.f60621I = true;
            }
            NormalMediaView.this.f60624L.sendEmptyMessageDelayed(1, 100L);
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.nativ.NormalMediaView$d */
    public interface InterfaceC16227d {
    }

    public NormalMediaView(Context context) {
        super(context);
        this.f60636a = getClass().getSimpleName();
        this.f60643g = true;
        this.f60646j = -1L;
        this.f60652p = 0;
        this.f60654r = false;
        this.f60655s = false;
        this.f60656t = false;
        this.f60657u = false;
        this.f60658v = false;
        this.f60659w = false;
        this.f60618F = false;
        this.f60624L = new HandlerC16226c();
        this.f60634V = new ArrayList();
        this.f60635W = new C16225b();
        m72086a(context);
    }

    public int getCurrentPosition() {
        try {
            this.f60626N = this.f60638b.getCurrentPosition();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.f60626N;
    }

    public int getDuration() {
        return this.f60638b.getDuration();
    }

    public MeishuVideoTextureView getMeishuVideoView() {
        return this.f60638b;
    }

    public int getPlayState() {
        return this.f60652p;
    }

    public Bitmap getVideoThumb() {
        try {
            if (TextUtils.isEmpty(this.f60629Q)) {
                return null;
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(this.f60629Q);
            return mediaMetadataRetriever.getFrameAtTime();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public View getVideoView() {
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final void m72096h() {
        if (this.f60649m) {
            this.f60639c.m71670b(C15841R.id.ms_center_play_button).m71672d(0);
        }
        if (this.f60624L.hasMessages(1)) {
            this.f60624L.removeMessages(1);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m72097i() {
        String str = this.f60636a;
        StringBuilder sbM71655a = C15897a.m71655a("onPlay ");
        sbM71655a.append(hashCode());
        LogUtil.m71801d(str, sbM71655a.toString());
        if (this.f60655s && !this.f60654r && !this.f60657u) {
            this.f60654r = true;
            this.f60638b.post(new C16235h(this));
        }
        this.f60639c.m71670b(C15841R.id.ms_center_play_button).m71672d(8);
        if (this.f60655s) {
            this.f60639c.m71670b(C15841R.id.ms_video_cover).m71672d(4);
            this.f60639c.m71670b(C15841R.id.ms_progress_loading).m71672d(8);
        }
        this.f60642f.setMax(this.f60638b.getDuration());
        m72087a(this.f60641e, this.f60638b.getDuration());
        if (this.f60624L.hasMessages(1)) {
            return;
        }
        this.f60624L.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: j */
    public void m72098j() {
        if (this.f60638b.getMediaPlayer() != null) {
            try {
                this.f60638b.getMediaPlayer().setVolume(1.0f, 1.0f);
                this.f60659w = false;
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f60639c.m71670b(C15841R.id.ms_video_volume_mute).m71672d(8);
            this.f60639c.m71670b(C15841R.id.ms_video_volume).m71672d(0);
            InterfaceC16232e interfaceC16232e = this.f60615C;
            if (interfaceC16232e != null) {
                interfaceC16232e.onVideoUnmute();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m72099k() {
        InterfaceC16223n0.c cVar = this.f60613A;
        if (cVar != null) {
            cVar.onLoaded(this);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m72100l() {
        try {
            MediaPlayer mediaPlayer = this.f60638b.getMediaPlayer();
            String str = this.f60636a;
            StringBuilder sb = new StringBuilder();
            sb.append("stop(), mediaPlayer=");
            sb.append(mediaPlayer);
            sb.append(",isPlaying=");
            sb.append(mediaPlayer != null && mediaPlayer.isPlaying());
            LogUtil.m71801d(str, sb.toString());
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                try {
                    mediaPlayer.stop();
                    mediaPlayer.reset();
                    mediaPlayer.release();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        m72096h();
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void mute() {
        m72095g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f60650n = true;
        if (this.f60657u) {
            if (!this.f60654r) {
                MeishuVideoTextureView meishuVideoTextureView = this.f60638b;
                if (meishuVideoTextureView.f60991g) {
                    this.f60654r = true;
                    meishuVideoTextureView.post(new C16224a());
                }
            }
            int i = this.f60652p;
            if (i == 0 && this.f60643g) {
                start();
            } else if (i == 1 || (i == 2 && this.f60643g)) {
                resume();
            }
        }
        if (this.f60643g) {
            LocalBroadcastManager.getInstance(getContext()).registerReceiver(this.f60635W, new IntentFilter("ACTION_DOWNLOAD_CLICKED"));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f60650n = false;
        if (this.f60657u && this.f60652p == 1 && !this.f60651o && this.f60643g) {
            pause();
        }
        if (this.f60643g) {
            LocalBroadcastManager.getInstance(getContext()).unregisterReceiver(this.f60635W);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = this.f60660x;
        if (0.0f < f) {
            float f2 = this.f60661y;
            if (0.0f >= f2) {
                int i4 = this.f60644h;
                if (i4 > 0 && (i3 = this.f60645i) > 0) {
                    if (size > 0 && size2 == 0) {
                        i2 = View.MeasureSpec.makeMeasureSpec((int) ((i3 * size) / i4), 1073741824);
                    } else if (size == 0 && size2 > 0) {
                        i = View.MeasureSpec.makeMeasureSpec((int) ((i4 * size2) / i3), 1073741824);
                    } else if (size > 0 && size2 > 0) {
                        i = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
                        i2 = View.MeasureSpec.makeMeasureSpec((int) ((this.f60645i * size) / this.f60644h), 1073741824);
                    }
                }
            } else if (size > 0 && size2 == 0) {
                i2 = View.MeasureSpec.makeMeasureSpec((int) ((f2 * size) / f), 1073741824);
            } else if (size == 0 && size2 > 0) {
                i = View.MeasureSpec.makeMeasureSpec((int) ((f * size2) / f2), 1073741824);
            }
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        int i;
        super.onWindowFocusChanged(z);
        if (this.f60632T) {
            return;
        }
        if (!z && (i = this.f60652p) != 3 && i != 0 && this.f60650n && !this.f60651o && this.f60625M != 1) {
            LogUtil.m71801d(this.f60636a, "onWindowFocusChanged,onPause");
            pause();
            return;
        }
        if (z) {
            int i2 = this.f60652p;
            if (i2 == 2 || (this.f60651o && i2 != 3 && this.f60650n)) {
                String str = this.f60636a;
                StringBuilder sbM71655a = C15897a.m71655a("onResume,playState=");
                sbM71655a.append(this.f60652p);
                LogUtil.m71801d(str, sbM71655a.toString());
                resume();
            }
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void pause() {
        int i;
        InterfaceC16232e interfaceC16232e;
        if ((this.f60656t && this.f60652p == 3) || (i = this.f60652p) == 0) {
            return;
        }
        this.f60658v = true;
        this.f60652p = 2;
        this.f60638b.m72184c();
        m72096h();
        if (i == 2 || (interfaceC16232e = this.f60615C) == null) {
            return;
        }
        interfaceC16232e.onVideoPause();
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void replay() {
        if (this.f60656t && this.f60652p == 3) {
            return;
        }
        this.f60652p = 0;
        this.f60658v = false;
        this.f60633U = false;
        start();
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void resume() {
        if ((this.f60656t && this.f60652p == 3) || this.f60652p == 0) {
            return;
        }
        this.f60658v = false;
        this.f60652p = 1;
        this.f60638b.m72185d();
        m72097i();
        InterfaceC16232e interfaceC16232e = this.f60615C;
        if (interfaceC16232e != null) {
            interfaceC16232e.onVideoResume();
        }
    }

    public void setActivityForLifecycle(Activity activity) {
        if (this.f60619G == null) {
            C16218c c16218c = new C16218c();
            this.f60619G = c16218c;
            c16218c.f60595b = activity;
        }
    }

    public void setAdListener(InterfaceC16228a interfaceC16228a) {
        this.f60617E = interfaceC16228a;
        this.f60618F = false;
    }

    public void setAutoStart(boolean z) {
        this.f60643g = z;
        if (z) {
            return;
        }
        this.f60639c.m71670b(C15841R.id.ms_center_play_button).m71672d(0);
    }

    public void setConfigHeight(int i) {
        this.f60645i = i;
    }

    public void setConfigWidth(int i) {
        this.f60644h = i;
    }

    public void setContainerHeight(float f) {
        this.f60661y = f;
    }

    public void setContainerWidth(float f) {
        this.f60660x = f;
    }

    public void setDisplayMode(int i) {
        this.f60638b.setDisplayMode(i);
    }

    public void setFromLogo(String str) {
        if (str != null) {
            this.f60639c.m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(str, false);
        }
    }

    public void setFromLogoVisibility(int i) {
        C15950i c15950iM71670b = this.f60639c.m71670b(C15841R.id.ms_img_meishu_ad_tag);
        View view = c15950iM71670b.f59810d;
        if (view == null || view.getVisibility() == i) {
            return;
        }
        c15950iM71670b.f59810d.setVisibility(i);
    }

    public void setInitMute(boolean z) {
        if (z) {
            this.f60639c.m71670b(C15841R.id.ms_video_volume_mute).m71672d(0);
            this.f60639c.m71670b(C15841R.id.ms_video_volume).m71672d(8);
        } else {
            this.f60639c.m71670b(C15841R.id.ms_video_volume_mute).m71672d(8);
            this.f60639c.m71670b(C15841R.id.ms_video_volume).m71672d(0);
        }
        this.f60638b.setInitMute(z);
    }

    public void setIsEyes(int i) {
        this.f60625M = i;
    }

    public void setMsAd(InterfaceC16229b interfaceC16229b) {
        this.f60653q = interfaceC16229b;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void setNativeAdMediaListener(InterfaceC16232e interfaceC16232e) {
        this.f60615C = interfaceC16232e;
    }

    public void setOnExposureListener(RecylcerAdInteractionListener recylcerAdInteractionListener) {
        this.f60628P = recylcerAdInteractionListener;
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        this.f60616D = onInfoListener;
    }

    public void setOnPreparedListener(InterfaceC16227d interfaceC16227d) {
        this.f60637a0 = interfaceC16227d;
    }

    public void setOnVideoLoadedListener(InterfaceC16223n0.c cVar) {
        this.f60613A = cVar;
    }

    public void setPlayOnce(boolean z) {
        this.f60656t = z;
    }

    public void setProgressLoadingVisible(boolean z) {
        if (z) {
            this.f60639c.m71670b(C15841R.id.ms_progress_loading).m71672d(0);
        } else {
            this.f60639c.m71670b(C15841R.id.ms_progress_loading).m71672d(8);
        }
    }

    public void setRadius(int i) {
        try {
            ImageView imageView = this.f60630R;
            if (imageView instanceof RoundImageView) {
                ((RoundImageView) imageView).setCornerRadius(i);
            }
            this.f60638b.setRadius((int) C16099m.m71929a(getContext(), i));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setRecycler(boolean z) {
        this.f60657u = z;
    }

    public void setRewardWeb(boolean z) {
        this.f60632T = z;
    }

    public void setUseTransform(boolean z) {
        this.f60638b.setUseTransform(z);
    }

    public void setVideoCover(String str) {
        this.f60647k = str;
        this.f60639c.m71670b(C15841R.id.ms_video_cover).m71668a(str, false);
    }

    public void setVideoCoverScaleType(ImageView.ScaleType scaleType) {
        ImageView imageView = this.f60630R;
        if (imageView == null || scaleType == null) {
            return;
        }
        imageView.setScaleType(scaleType);
    }

    public void setVideoEndCover(String str) {
        this.f60648l = str;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void setVideoPath(String str) {
        this.f60629Q = str;
        this.f60638b.setVideoPath(str);
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void start() {
        int i = this.f60652p;
        if (i == 0 || i == 3) {
            if (this.f60656t && i == 3) {
                return;
            }
            this.f60652p = 1;
            this.f60621I = false;
            this.f60622J = false;
            this.f60623K = false;
            if (this.f60658v) {
                return;
            }
            this.f60638b.m72186e();
            m72097i();
            InterfaceC16232e interfaceC16232e = this.f60615C;
            if (interfaceC16232e == null || !this.f60638b.f60991g || this.f60633U) {
                return;
            }
            this.f60633U = true;
            interfaceC16232e.onVideoStart();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void unmute() {
        m72098j();
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    /* JADX INFO: renamed from: a */
    public void mo72077a(InterfaceC16223n0.b bVar, long j) {
        this.f60614B = bVar;
        if (j > 0) {
            this.f60646j = j;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m72089b() {
        try {
            ImageView imageView = this.f60630R;
            if (imageView == null) {
                return;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.width = getMeishuVideoView().getMeasuredWidth();
            if (getMeishuVideoView() == null) {
                return;
            }
            layoutParams.height = getMeishuVideoView().getMeasuredHeight();
            this.f60630R.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m72091c() {
        MediaPlayer mediaPlayer = this.f60638b.getMediaPlayer();
        if (mediaPlayer == null) {
            return;
        }
        if (this.f60644h <= 0 || this.f60645i <= 0) {
            this.f60644h = mediaPlayer.getVideoWidth();
            this.f60645i = mediaPlayer.getVideoHeight();
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: d */
    public void m72092d() {
        MeishuVideoTextureView meishuVideoTextureView = this.f60638b;
        if (meishuVideoTextureView != null) {
            LogUtil.m71801d(meishuVideoTextureView.f60985a, "destroy");
            try {
                MediaPlayer mediaPlayer = meishuVideoTextureView.f60986b;
                if (mediaPlayer != null) {
                    try {
                        mediaPlayer.stop();
                        meishuVideoTextureView.f60986b.reset();
                        meishuVideoTextureView.f60986b.release();
                        meishuVideoTextureView.f60986b = null;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                SurfaceTexture surfaceTexture = meishuVideoTextureView.f60998n;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        try {
            if (this.f60624L.hasMessages(1)) {
                this.f60624L.removeMessages(1);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        C16218c c16218c = this.f60619G;
        if (c16218c != null) {
            c16218c.f60595b = null;
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m72093e() {
        try {
            if (this.f60638b.getMediaPlayer() != null) {
                return this.f60638b.getMediaPlayer().isPlaying();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m72094f() {
        Bitmap bitmap;
        try {
            try {
                this.f60652p = 3;
                String str = !TextUtils.isEmpty(this.f60648l) ? this.f60648l : this.f60647k;
                if (str == null) {
                    MeishuVideoTextureView meishuVideoTextureView = this.f60638b;
                    if (meishuVideoTextureView != null && (bitmap = meishuVideoTextureView.getBitmap()) != null && !this.f60631S) {
                        m72089b();
                        C15950i c15950iM71670b = this.f60639c.m71670b(C15841R.id.ms_video_cover);
                        View view = c15950iM71670b.f59810d;
                        if (view instanceof ImageView) {
                            ((ImageView) view).setImageBitmap(bitmap);
                        }
                        c15950iM71670b.m71672d(0);
                    }
                } else if (!this.f60631S) {
                    m72089b();
                    this.f60639c.m71670b(C15841R.id.ms_video_cover).m71668a(str, false).m71672d(0);
                }
                View view2 = this.f60639c.m71670b(C15841R.id.ms_video_cover).f59810d;
                if (view2 != null && view2.getVisibility() == 0 && this.f60656t) {
                    this.f60639c.m71670b(C15841R.id.ms_video_view).m71672d(8);
                }
                m72096h();
                int duration = this.f60638b.getDuration();
                m72087a(this.f60640d, duration);
                this.f60642f.setProgress(duration);
                if (!this.f60643g) {
                    this.f60639c.m71670b(C15841R.id.ms_center_play_button).m71672d(0);
                }
                if (this.f60627O) {
                    m72092d();
                    return;
                }
                if (this.f60646j <= 0 && this.f60614B != null && !this.f60620H) {
                    this.f60620H = true;
                    this.f60614B.onKeepTimeFinished();
                }
                Iterator<InterfaceC16223n0.a> it = this.f60634V.iterator();
                while (it.hasNext()) {
                    it.next().onCompleted();
                }
                InterfaceC16232e interfaceC16232e = this.f60615C;
                if (interfaceC16232e != null) {
                    interfaceC16232e.onVideoComplete();
                }
                m72092d();
            } catch (Exception e) {
                e.printStackTrace();
                m72092d();
            }
        } catch (Throwable th) {
            m72092d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public void m72095g() {
        if (this.f60638b.getMediaPlayer() != null) {
            try {
                this.f60638b.getMediaPlayer().setVolume(0.0f, 0.0f);
                this.f60659w = true;
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.f60639c.m71670b(C15841R.id.ms_video_volume_mute).m71672d(0);
            this.f60639c.m71670b(C15841R.id.ms_video_volume).m71672d(8);
            InterfaceC16232e interfaceC16232e = this.f60615C;
            if (interfaceC16232e != null) {
                interfaceC16232e.onVideoMute();
            }
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    /* JADX INFO: renamed from: a */
    public void mo72076a(InterfaceC16223n0.a aVar) {
        this.f60634V.add(aVar);
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    /* JADX INFO: renamed from: a */
    public boolean mo72078a() {
        return this.f60638b.f60991g;
    }

    /* JADX INFO: renamed from: a */
    public final void m72087a(TextView textView, int i) {
        int i2 = i / 1000;
        textView.setText(String.format(Locale.CHINA, "%02d:%02d", Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60)));
    }

    /* JADX INFO: renamed from: a */
    public final void m72086a(Context context) {
        View viewInflate;
        setTag("meishu_media_view");
        if (this.f60662z) {
            viewInflate = LayoutInflater.from(context).inflate(C15841R.layout.ms_normal_video_player_layout2, (ViewGroup) null);
        } else {
            viewInflate = LayoutInflater.from(context).inflate(C15841R.layout.ms_normal_video_player_layout, (ViewGroup) null);
        }
        addView(viewInflate, -1, -2);
        this.f60638b = (MeishuVideoTextureView) viewInflate.findViewById(C15841R.id.ms_video_view);
        this.f60630R = (ImageView) viewInflate.findViewById(C15841R.id.ms_video_cover);
        C15950i c15950i = new C15950i(this);
        this.f60639c = c15950i;
        this.f60640d = (TextView) c15950i.m71670b(C15841R.id.ms_video_currentTime).f59810d;
        this.f60641e = (TextView) this.f60639c.m71670b(C15841R.id.ms_video_endTime).f59810d;
        this.f60642f = (ProgressBar) this.f60639c.m71670b(C15841R.id.ms_video_seekBar).f59810d;
        C15950i c15950iM71670b = this.f60639c.m71670b(C15841R.id.ms_center_play_button);
        C16236i c16236i = new C16236i(this);
        View view = c15950iM71670b.f59810d;
        if (view != null) {
            view.setOnClickListener(c16236i);
        }
        C15950i c15950iM71670b2 = this.f60639c.m71670b(C15841R.id.ms_controlbar_video_play_button);
        C16237j c16237j = new C16237j(this);
        View view2 = c15950iM71670b2.f59810d;
        if (view2 != null) {
            view2.setOnClickListener(c16237j);
        }
        C15950i c15950iM71670b3 = this.f60639c.m71670b(C15841R.id.ms_controlbar_video_pause_button);
        C16238k c16238k = new C16238k(this);
        View view3 = c15950iM71670b3.f59810d;
        if (view3 != null) {
            view3.setOnClickListener(c16238k);
        }
        C15950i c15950iM71670b4 = this.f60639c.m71670b(C15841R.id.ms_video_volume_mute);
        C16239l c16239l = new C16239l(this);
        View view4 = c15950iM71670b4.f59810d;
        if (view4 != null) {
            view4.setOnClickListener(c16239l);
        }
        C15950i c15950iM71670b5 = this.f60639c.m71670b(C15841R.id.ms_video_volume);
        C16240m c16240m = new C16240m(this);
        View view5 = c15950iM71670b5.f59810d;
        if (view5 != null) {
            view5.setOnClickListener(c16240m);
        }
        this.f60638b.setOnErrorListener(new C16241n(this));
        this.f60638b.setOnPreparedListener(new C16242o(this));
        this.f60638b.setOnCompletionListener(new C16243p(this));
        this.f60638b.setOnInfoListener(new C16234g(this));
        if (getContext() instanceof Activity) {
            C16218c c16218c = new C16218c();
            this.f60619G = c16218c;
            c16218c.f60595b = (Activity) getContext();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m72090b(boolean z) {
        this.f60649m = z;
        if (z) {
            this.f60639c.m71670b(C15841R.id.ms_control).m71672d(0);
        } else {
            this.f60639c.m71670b(C15841R.id.ms_control).m71672d(8);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72088a(boolean z) {
        this.f60651o = true;
        C16233f c16233fMo72070a = this.f60653q.mo72070a();
        MeishuDetailActivity.setMeishuVideoView(this);
        MeishuDetailActivity.setNativeAdData(this.f60653q);
        Intent intent = new Intent(getContext(), (Class<?>) MeishuDetailActivity.class);
        intent.setFlags(TTAdConstant.KEY_CLICK_AREA);
        intent.putExtra(MeishuDetailActivity.EXTRA_INTERACTION_TYPE, c16233fMo72070a.getInteractionType());
        intent.putExtra(MeishuDetailActivity.EXTRA_DURL, c16233fMo72070a.getdUrl());
        intent.putExtra(MeishuDetailActivity.EXTRA_APP_NAME, c16233fMo72070a.getAppName());
        intent.putExtra(MeishuDetailActivity.EXTRA_ICON_URL, c16233fMo72070a.iconUrl);
        intent.putExtra(MeishuDetailActivity.EXTRA_CONTENT, c16233fMo72070a.f60689c);
        intent.putExtra(MeishuDetailActivity.EXTRA_SCORE, c16233fMo72070a.getScore());
        intent.putExtra(MeishuDetailActivity.EXTRA_DOWN_NUM, c16233fMo72070a.getDownNum());
        intent.putExtra(MeishuDetailActivity.EXTRA_VIDEO_WIDTH, c16233fMo72070a.f60687a);
        intent.putExtra(MeishuDetailActivity.EXTRA_VIDEO_HEIGHT, c16233fMo72070a.f60688b);
        intent.putExtra(MeishuDetailActivity.EXTRA_STRONG_ACTION, z);
        intent.putExtra(MeishuDetailActivity.EXTRA_VIDEO_COVER, c16233fMo72070a.getVideo_cover());
        intent.putExtra(MeishuDetailActivity.EXTRA_VIDEO_END_COVER, c16233fMo72070a.f60694h);
        if (!(getContext() instanceof Activity)) {
            intent.addFlags(268435456);
        }
        getContext().startActivity(intent);
    }

    public NormalMediaView(Context context, boolean z) {
        super(context);
        this.f60636a = getClass().getSimpleName();
        this.f60643g = true;
        this.f60646j = -1L;
        this.f60652p = 0;
        this.f60654r = false;
        this.f60655s = false;
        this.f60656t = false;
        this.f60657u = false;
        this.f60658v = false;
        this.f60659w = false;
        this.f60618F = false;
        this.f60624L = new HandlerC16226c();
        this.f60634V = new ArrayList();
        this.f60635W = new C16225b();
        this.f60662z = z;
        m72086a(context);
    }

    public NormalMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f60636a = getClass().getSimpleName();
        this.f60643g = true;
        this.f60646j = -1L;
        this.f60652p = 0;
        this.f60654r = false;
        this.f60655s = false;
        this.f60656t = false;
        this.f60657u = false;
        this.f60658v = false;
        this.f60659w = false;
        this.f60618F = false;
        this.f60624L = new HandlerC16226c();
        this.f60634V = new ArrayList();
        this.f60635W = new C16225b();
        m72086a(context);
    }

    public NormalMediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f60636a = getClass().getSimpleName();
        this.f60643g = true;
        this.f60646j = -1L;
        this.f60652p = 0;
        this.f60654r = false;
        this.f60655s = false;
        this.f60656t = false;
        this.f60657u = false;
        this.f60658v = false;
        this.f60659w = false;
        this.f60618F = false;
        this.f60624L = new HandlerC16226c();
        this.f60634V = new ArrayList();
        this.f60635W = new C16225b();
        m72086a(context);
    }
}

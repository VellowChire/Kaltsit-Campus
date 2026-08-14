package com.meishu.sdk.meishu_ad.reward;

import android.content.Context;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.safe.HandlerC16027c;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16228a;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e;
import com.meishu.sdk.meishu_ad.view.MeishuVideoTextureView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FullScreenMediaView extends FrameLayout implements InterfaceC16223n0 {

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ int f60753r = 0;

    /* JADX INFO: renamed from: a */
    public MeishuVideoTextureView f60754a;

    /* JADX INFO: renamed from: b */
    public C15950i f60755b;

    /* JADX INFO: renamed from: c */
    public CircleProcessBar f60756c;

    /* JADX INFO: renamed from: d */
    public MediaPlayer f60757d;

    /* JADX INFO: renamed from: e */
    public InterfaceC16223n0.b f60758e;

    /* JADX INFO: renamed from: f */
    public long f60759f;

    /* JADX INFO: renamed from: g */
    public InterfaceC16232e f60760g;

    /* JADX INFO: renamed from: h */
    public InterfaceC16228a f60761h;

    /* JADX INFO: renamed from: i */
    public boolean f60762i;

    /* JADX INFO: renamed from: j */
    public boolean f60763j;

    /* JADX INFO: renamed from: k */
    public boolean f60764k;

    /* JADX INFO: renamed from: l */
    public boolean f60765l;

    /* JADX INFO: renamed from: m */
    public boolean f60766m;

    /* JADX INFO: renamed from: n */
    public boolean f60767n;

    /* JADX INFO: renamed from: o */
    public Handler f60768o;

    /* JADX INFO: renamed from: p */
    public boolean f60769p;

    /* JADX INFO: renamed from: q */
    public List<InterfaceC16223n0.a> f60770q;

    /* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.FullScreenMediaView$a */
    public class HandlerC16249a extends HandlerC16027c {
        public HandlerC16249a(Looper looper) {
            super(looper);
        }

        @Override // com.meishu.sdk.core.safe.HandlerC16027c
        /* JADX INFO: renamed from: a */
        public void mo71779a(Message message) {
            super.mo71779a(message);
            int currentPosition = FullScreenMediaView.this.f60754a.getCurrentPosition();
            FullScreenMediaView.this.f60756c.m72108a(currentPosition);
            FullScreenMediaView fullScreenMediaView = FullScreenMediaView.this;
            long j = fullScreenMediaView.f60759f;
            if (j > 0 && currentPosition >= j && !fullScreenMediaView.f60762i) {
                fullScreenMediaView.f60762i = true;
                InterfaceC16223n0.b bVar = FullScreenMediaView.this.f60758e;
                if (bVar != null) {
                    bVar.onKeepTimeFinished();
                }
            }
            double duration = ((double) currentPosition) / ((double) FullScreenMediaView.this.f60754a.getDuration());
            if (duration >= 0.25d && duration < 0.5d) {
                FullScreenMediaView fullScreenMediaView2 = FullScreenMediaView.this;
                if (!fullScreenMediaView2.f60763j) {
                    InterfaceC16232e interfaceC16232e = fullScreenMediaView2.f60760g;
                    if (interfaceC16232e != null) {
                        interfaceC16232e.onVideoOneQuarter();
                    }
                    FullScreenMediaView.this.f60763j = true;
                }
            } else if (duration >= 0.5d && duration < 0.75d) {
                FullScreenMediaView fullScreenMediaView3 = FullScreenMediaView.this;
                if (!fullScreenMediaView3.f60764k) {
                    InterfaceC16232e interfaceC16232e2 = fullScreenMediaView3.f60760g;
                    if (interfaceC16232e2 != null) {
                        interfaceC16232e2.onVideoOneHalf();
                    }
                    FullScreenMediaView.this.f60764k = true;
                }
            } else if (duration >= 0.75d && duration < 1.0d) {
                FullScreenMediaView fullScreenMediaView4 = FullScreenMediaView.this;
                if (!fullScreenMediaView4.f60765l) {
                    InterfaceC16232e interfaceC16232e3 = fullScreenMediaView4.f60760g;
                    if (interfaceC16232e3 != null) {
                        interfaceC16232e3.onVideoThreeQuarter();
                    }
                    FullScreenMediaView.this.f60765l = true;
                }
            }
            FullScreenMediaView.this.f60768o.sendEmptyMessageDelayed(1, 100L);
        }
    }

    public FullScreenMediaView(Context context) {
        super(context);
        this.f60759f = -1L;
        this.f60766m = false;
        this.f60767n = false;
        this.f60768o = new HandlerC16249a(Looper.getMainLooper());
        this.f60770q = new ArrayList();
        m72115a(context);
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public View getVideoView() {
        return this;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void mute() {
        m72116b();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        LogUtil.m71801d("FullScreenMediaView", "onDetachedFromWindow: ");
        super.onDetachedFromWindow();
        Handler handler = this.f60768o;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void pause() {
        this.f60754a.m72184c();
        m72118d();
        InterfaceC16232e interfaceC16232e = this.f60760g;
        if (interfaceC16232e != null) {
            interfaceC16232e.onVideoPause();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void replay() {
        if (this.f60769p) {
            return;
        }
        start();
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void resume() {
        this.f60754a.m72186e();
        m72119e();
        InterfaceC16232e interfaceC16232e = this.f60760g;
        if (interfaceC16232e != null) {
            interfaceC16232e.onVideoResume();
        }
    }

    public void setAdListener(InterfaceC16228a interfaceC16228a) {
        this.f60761h = interfaceC16228a;
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void setNativeAdMediaListener(InterfaceC16232e interfaceC16232e) {
        this.f60760g = interfaceC16232e;
    }

    public void setOnInfoListener(MediaPlayer.OnInfoListener onInfoListener) {
        this.f60754a.setOnInfoListener(onInfoListener);
    }

    public void setOnVideoLoadedListener(InterfaceC16223n0.c cVar) {
    }

    public void setVideoCover(String str) {
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void setVideoPath(String str) {
        this.f60754a.setVideoPath(str);
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void start() {
        this.f60754a.m72186e();
        m72119e();
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    public void unmute() {
        m72117c();
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    /* JADX INFO: renamed from: a */
    public void mo72077a(InterfaceC16223n0.b bVar, long j) {
        this.f60758e = bVar;
        if (j > 0) {
            this.f60759f = j;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72116b() {
        MediaPlayer mediaPlayer = this.f60757d;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(0.0f, 0.0f);
            this.f60755b.m71670b(C15841R.id.ms_video_volume_mute).m71672d(0);
            this.f60755b.m71670b(C15841R.id.ms_video_volume).m71672d(8);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m72117c() {
        MediaPlayer mediaPlayer = this.f60757d;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(1.0f, 1.0f);
            this.f60755b.m71670b(C15841R.id.ms_video_volume_mute).m71672d(8);
            this.f60755b.m71670b(C15841R.id.ms_video_volume).m71672d(0);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m72118d() {
        this.f60755b.m71670b(C15841R.id.ms_controlbar_video_play_button).m71672d(0);
        this.f60755b.m71670b(C15841R.id.ms_center_play_button).m71672d(0);
        this.f60755b.m71670b(C15841R.id.ms_controlbar_video_pause_button).m71672d(8);
        if (this.f60768o.hasMessages(1)) {
            this.f60768o.removeMessages(1);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m72119e() {
        if (!this.f60766m && this.f60767n) {
            InterfaceC16232e interfaceC16232e = this.f60760g;
            if (interfaceC16232e != null) {
                interfaceC16232e.onVideoStart();
            }
            InterfaceC16228a interfaceC16228a = this.f60761h;
            if (interfaceC16228a != null) {
                interfaceC16228a.onADExposure();
            }
            this.f60766m = true;
        }
        this.f60769p = true;
        this.f60755b.m71670b(C15841R.id.ms_controlbar_video_play_button).m71672d(8);
        this.f60755b.m71670b(C15841R.id.ms_center_play_button).m71672d(8);
        this.f60755b.m71670b(C15841R.id.ms_controlbar_video_pause_button).m71672d(0);
        long j = this.f60759f;
        this.f60756c.setmTotalTime((j <= 0 || j >= ((long) this.f60754a.getDuration())) ? this.f60754a.getDuration() : (int) this.f60759f);
        if (this.f60768o.hasMessages(1)) {
            return;
        }
        this.f60768o.sendEmptyMessage(1);
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    /* JADX INFO: renamed from: a */
    public void mo72076a(InterfaceC16223n0.a aVar) {
        this.f60770q.add(aVar);
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0
    /* JADX INFO: renamed from: a */
    public boolean mo72078a() {
        return this.f60754a.f60991g;
    }

    /* JADX INFO: renamed from: a */
    public final void m72115a(Context context) {
        setTag("meishu_media_view");
        View viewInflate = LayoutInflater.from(context).inflate(C15841R.layout.ms_full_screen_video_player_layout, (ViewGroup) null);
        addView(viewInflate);
        MeishuVideoTextureView meishuVideoTextureView = (MeishuVideoTextureView) viewInflate.findViewById(C15841R.id.ms_video_view);
        this.f60754a = meishuVideoTextureView;
        meishuVideoTextureView.setUseTransform(false);
        C15950i c15950i = new C15950i(this);
        this.f60755b = c15950i;
        CircleProcessBar circleProcessBar = (CircleProcessBar) c15950i.m71670b(C15841R.id.ms_process_bar).f59810d;
        this.f60756c = circleProcessBar;
        circleProcessBar.setVisibility(8);
        C15950i c15950iM71670b = this.f60755b.m71670b(C15841R.id.ms_center_play_button);
        C16250a c16250a = new C16250a(this);
        View view = c15950iM71670b.f59810d;
        if (view != null) {
            view.setOnClickListener(c16250a);
        }
        C15950i c15950iM71670b2 = this.f60755b.m71670b(C15841R.id.ms_controlbar_video_play_button);
        C16251b c16251b = new C16251b(this);
        View view2 = c15950iM71670b2.f59810d;
        if (view2 != null) {
            view2.setOnClickListener(c16251b);
        }
        C15950i c15950iM71670b3 = this.f60755b.m71670b(C15841R.id.ms_controlbar_video_pause_button);
        C16252c c16252c = new C16252c(this);
        View view3 = c15950iM71670b3.f59810d;
        if (view3 != null) {
            view3.setOnClickListener(c16252c);
        }
        C15950i c15950iM71670b4 = this.f60755b.m71670b(C15841R.id.ms_video_volume_mute);
        C16253d c16253d = new C16253d(this);
        View view4 = c15950iM71670b4.f59810d;
        if (view4 != null) {
            view4.setOnClickListener(c16253d);
        }
        C15950i c15950iM71670b5 = this.f60755b.m71670b(C15841R.id.ms_video_volume);
        C16254e c16254e = new C16254e(this);
        View view5 = c15950iM71670b5.f59810d;
        if (view5 != null) {
            view5.setOnClickListener(c16254e);
        }
        this.f60754a.setOnErrorListener(new C16255f(this));
        this.f60754a.setOnPreparedListener(new C16256g(this));
        this.f60754a.setOnCompletionListener(new C16257h(this));
    }

    public FullScreenMediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f60759f = -1L;
        this.f60766m = false;
        this.f60767n = false;
        this.f60768o = new HandlerC16249a(Looper.getMainLooper());
        this.f60770q = new ArrayList();
        m72115a(context);
    }

    public FullScreenMediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f60759f = -1L;
        this.f60766m = false;
        this.f60767n = false;
        this.f60768o = new HandlerC16249a(Looper.getMainLooper());
        this.f60770q = new ArrayList();
        m72115a(context);
    }
}

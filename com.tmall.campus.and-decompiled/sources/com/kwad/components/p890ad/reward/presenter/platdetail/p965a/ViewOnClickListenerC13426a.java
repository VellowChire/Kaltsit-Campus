package com.kwad.components.p890ad.reward.presenter.platdetail.p965a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.os.Message;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.innerEc.live.base.InterfaceC13679f;
import com.kwad.components.core.p1033r.C13935a;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.video.C14012m;
import com.kwad.components.p890ad.reward.C13257b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.C13303k;
import com.kwad.components.p890ad.reward.C13337m;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13276d;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13284l;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.components.p890ad.reward.p950l.p951a.C13332a;
import com.kwad.components.p890ad.reward.p950l.p952b.C13334a;
import com.kwad.components.p890ad.reward.p954n.ViewOnClickListenerC13368p;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.LiveDetailReward;
import com.kwad.sdk.utils.HandlerC15610cc;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.platdetail.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13426a extends C13385b implements View.OnClickListener, HandlerC15610cc.a {

    /* JADX INFO: renamed from: zz */
    private static final String[] f57404zz = {"%ss后获得奖励1", "已获得奖励1/2", "已获得全部奖励"};

    /* JADX INFO: renamed from: ca */
    private HandlerC15610cc f57405ca;

    /* JADX INFO: renamed from: kv */
    private TextView f57407kv;

    /* JADX INFO: renamed from: kx */
    private boolean f57408kx;

    /* JADX INFO: renamed from: ky */
    private long f57409ky;
    private AdInfo mAdInfo;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: zv */
    private TextView f57415zv;

    /* JADX INFO: renamed from: zw */
    private ImageView f57416zw;

    /* JADX INFO: renamed from: zx */
    private View f57417zx;

    /* JADX INFO: renamed from: zy */
    private boolean f57418zy = false;

    /* JADX INFO: renamed from: zA */
    private boolean f57410zA = false;

    /* JADX INFO: renamed from: zB */
    private boolean f57411zB = false;

    /* JADX INFO: renamed from: zC */
    private long f57412zC = 0;

    /* JADX INFO: renamed from: zD */
    private boolean f57413zD = false;

    /* JADX INFO: renamed from: zE */
    private InterfaceC13679f f57414zE = new InterfaceC13679f() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.1
        @Override // com.kwad.components.core.innerEc.live.base.InterfaceC13679f
        /* JADX INFO: renamed from: b */
        public final void mo61743b(LiveDetailReward liveDetailReward) {
            ViewOnClickListenerC13426a.this.f57413zD = liveDetailReward.success;
            long j = (long) (liveDetailReward.hasRewardTime * 1000.0d);
            ViewOnClickListenerC13426a viewOnClickListenerC13426a = ViewOnClickListenerC13426a.this;
            viewOnClickListenerC13426a.f57412zC = j - viewOnClickListenerC13426a.f57409ky;
            ViewOnClickListenerC13426a.this.m61896R((int) liveDetailReward.countDownSecond);
        }
    };

    /* JADX INFO: renamed from: kf */
    private final C14012m f57406kf = new C14012m() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.2
        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14008i
        public final void onMediaPlayProgress(long j, long j2) {
            long jM61037h = C13290g.m61037h(ViewOnClickListenerC13426a.this.mAdInfo);
            ViewOnClickListenerC13426a.this.f57409ky = j2;
            ViewOnClickListenerC13426a.this.m61915a(jM61037h, j2);
        }

        @Override // com.kwad.components.core.video.C14012m, com.kwad.components.core.video.InterfaceC14007h
        public final void onLivePlayEnd() {
            super.onLivePlayEnd();
            if (ViewOnClickListenerC13426a.this.f57408kx) {
                return;
            }
            ViewOnClickListenerC13426a.this.f57405ca.sendEmptyMessageDelayed(1, 500L);
        }
    };
    private final InterfaceC13284l mRewardVerifyListener = new InterfaceC13284l() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.3
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13284l
        public final void onRewardVerify() {
            ViewOnClickListenerC13426a.m61904b(ViewOnClickListenerC13426a.this, true);
            ViewOnClickListenerC13426a.this.f57415zv.setText(ViewOnClickListenerC13426a.f57404zz[2]);
        }
    };

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m61904b(ViewOnClickListenerC13426a viewOnClickListenerC13426a, boolean z) {
        viewOnClickListenerC13426a.f57410zA = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57407kv = (TextView) findViewById(C14385R.id.ksad_video_count_down);
        this.f57416zw = (ImageView) findViewById(C14385R.id.ksad_detail_reward_icon);
        this.f57415zv = (TextView) findViewById(C14385R.id.ksad_reward_deep_task_count_down);
        this.f57417zx = findViewById(C14385R.id.ksad_detail_reward_deep_task_view);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f57405ca = new HandlerC15610cc(this);
        this.f57143uj.m61058a(this.f57414zE);
        m61907ds();
        if (this.f57143uj.f56633sz.m61287ls()) {
            m61896R((int) (C15132a.m68827ak(this.mAdInfo) / 1000.0f));
        }
    }

    /* JADX INFO: renamed from: ds */
    private void m61907ds() {
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.mApkDownloadHelper = this.f57143uj.mApkDownloadHelper;
        C15132a.m68778O(adInfoM69168eO);
        long jM61037h = C13290g.m61037h(this.mAdInfo) / 1000;
        if (C13290g.m61016T(this.mAdTemplate)) {
            this.f57417zx.setVisibility(0);
            this.f57417zx.setOnClickListener(this);
            this.f57415zv.setText(String.format(f57404zz[0], Long.valueOf(jM61037h)));
            this.f57407kv.setVisibility(8);
        } else {
            this.f57417zx.setVisibility(8);
            this.f57407kv.setText(String.valueOf(jM61037h));
            this.f57407kv.setVisibility(0);
            this.f57407kv.setAlpha(1.0f);
        }
        C13257b.m60914gw().m60916a(this.mRewardVerifyListener);
        this.f57143uj.f56633sz.m61281a(this.f57406kf);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        C13257b.m60914gw().m60917b(this.mRewardVerifyListener);
        this.f57143uj.f56633sz.m61283b(this.f57406kf);
        this.f57416zw.setVisibility(8);
        this.f57417zx.setVisibility(8);
        this.f57418zy = false;
        this.f57410zA = false;
        this.f57408kx = false;
        this.f57143uj.m61074b(this.f57414zE);
    }

    /* JADX INFO: renamed from: a */
    public final void m61915a(long j, long j2) {
        int iM68807aQ;
        if (C15132a.m68811aU(this.mAdInfo) && C13935a.m64598wm().m64605wn() == 0) {
            iM68807aQ = C15132a.m68809aS(this.mAdInfo);
        } else {
            iM68807aQ = C15132a.m68807aQ(this.mAdInfo);
        }
        C13290g c13290g = this.f57143uj;
        long j3 = iM68807aQ * (c13290g.f56622sR ? 1000 : 0);
        C13337m.m61252b(c13290g, j2, j, j3);
        if (!this.f57411zB) {
            this.f57411zB = C13303k.m61174a(this.f57143uj, j2, j, j3);
        }
        m61899a(j2, j, j3);
    }

    /* JADX INFO: renamed from: a */
    private void m61899a(long j, long j2, long j3) {
        C13332a c13332a;
        C13334a c13334a;
        if (!this.f57413zD) {
            if (j + this.f57412zC < (j2 - 800) - j3) {
                int iFloor = (int) Math.floor(((j2 - j) - r2) / 1000.0f);
                int i = iFloor > 0 ? iFloor : 1;
                m61896R(i);
                ViewOnClickListenerC13368p viewOnClickListenerC13368p = this.f57143uj.f56634ta;
                if (viewOnClickListenerC13368p != null) {
                    viewOnClickListenerC13368p.m61498at(i);
                    return;
                }
                return;
            }
        }
        this.f57143uj.f56625sU = true;
        if (C13290g.m61016T(this.mAdTemplate)) {
            if (C13290g.m61014R(this.mAdTemplate) && (c13334a = this.f57143uj.f56642ti) != null) {
                if (!c13334a.m61245lh()) {
                    this.f57143uj.f56642ti.m61244lg();
                }
            } else if (C13290g.m61015S(this.mAdTemplate) && (c13332a = this.f57143uj.f56643tj) != null && !c13332a.m61234lh()) {
                this.f57143uj.f56643tj.m61233lg();
            }
            if (this.f57410zA) {
                return;
            }
            this.f57415zv.setText(f57404zz[1]);
            m61913jI();
            return;
        }
        notifyRewardVerify();
        m61912jH();
        ViewOnClickListenerC13368p viewOnClickListenerC13368p2 = this.f57143uj.f56634ta;
        if (viewOnClickListenerC13368p2 != null) {
            viewOnClickListenerC13368p2.m61498at(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public void m61896R(int i) {
        AdTemplate adTemplate;
        LiveDetailReward liveDetailReward;
        this.f57143uj.f56644tk = i;
        if (C13290g.m61016T(this.mAdTemplate)) {
            if (!this.f57410zA) {
                this.f57415zv.setText(String.format(f57404zz[0], Integer.valueOf(i)));
            }
        } else {
            this.f57407kv.setText(String.valueOf(i));
        }
        C13290g c13290g = this.f57143uj;
        if (c13290g == null || (adTemplate = c13290g.mAdTemplate) == null || (liveDetailReward = adTemplate.mLiveDetailRewardFromAdLive) == null) {
            return;
        }
        liveDetailReward.countDownSecond = i;
    }

    /* JADX INFO: renamed from: jH */
    private void m61912jH() {
        if (this.f57418zy) {
            return;
        }
        this.f57418zy = true;
        this.f57416zw.setAlpha(0.0f);
        this.f57416zw.setVisibility(0);
        this.f57416zw.setOnClickListener(this);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ViewOnClickListenerC13426a.this.f57407kv.setVisibility(8);
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewOnClickListenerC13426a.this.f57407kv.setAlpha(1.0f - fFloatValue);
                ViewOnClickListenerC13426a.this.f57416zw.setAlpha(fFloatValue);
            }
        });
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view == this.f57416zw || view == this.f57417zx) {
            C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63210aN(2).m63198D(this.f57143uj.f56633sz.getPlayDuration()).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.presenter.platdetail.a.a.6
                @Override // com.kwad.components.core.p976e.p980d.C13606a.b
                public final void onAdClicked() {
                    ViewOnClickListenerC13426a.this.notifyAdClick();
                }
            }));
        }
    }

    private void notifyRewardVerify() {
        AdTemplate adTemplate;
        LiveDetailReward liveDetailReward;
        this.f57143uj.f56632sy.onRewardVerify();
        C13290g c13290g = this.f57143uj;
        if (c13290g == null || (adTemplate = c13290g.mAdTemplate) == null || (liveDetailReward = adTemplate.mLiveDetailRewardFromAdLive) == null) {
            return;
        }
        liveDetailReward.success = true;
    }

    /* JADX INFO: renamed from: jI */
    private void m61913jI() {
        InterfaceC13276d interfaceC13276d = this.f57143uj.mAdRewardStepListener;
        if (interfaceC13276d != null) {
            interfaceC13276d.mo60871gB();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdClick() {
        C13302b.m61171a(this.mAdTemplate, "native_id", "playTopBar-style1", new C14554b().m67245f(this.f57143uj.mRootContainer.getTouchCoords()).m67225ec(41), this.f57143uj.mReportExtData);
        this.f57143uj.f56632sy.mo60066dc();
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        if (message.what == 1) {
            if (this.f57143uj.m61096hh() || this.f57143uj.m61095hg()) {
                this.f57405ca.sendEmptyMessageDelayed(1, 500L);
                return;
            }
            this.f57409ky += 500;
            m61915a(C15132a.m68827ak(this.mAdInfo), this.f57409ky);
            this.f57405ca.sendEmptyMessageDelayed(1, 500L);
        }
    }
}

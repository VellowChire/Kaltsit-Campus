package com.byazt.p630rl;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ali.user.mobile.login.action.LoginResActions;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7110s;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p630rl.FullSwiperItemView;
import com.byazt.p661sr.BaseSwiper;
import com.byazt.p661sr.InterfaceC9999vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pny.C9503dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, LoginResActions.LoginFailCode.AUTO_LOGIN_FAIL})
public class FullSwiperView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public List<C9779vf> f43993a;

    /* JADX INFO: renamed from: dt */
    public float f43994dt;

    /* JADX INFO: renamed from: fo */
    public List<Long> f43995fo;

    /* JADX INFO: renamed from: g */
    public List<Integer> f43996g;

    /* JADX INFO: renamed from: h */
    public boolean f43997h;

    /* JADX INFO: renamed from: i */
    public float f43998i;

    /* JADX INFO: renamed from: ju */
    public boolean f43999ju;

    /* JADX INFO: renamed from: l */
    public int f44000l;

    /* JADX INFO: renamed from: lg */
    public AtomicBoolean f44001lg;

    /* JADX INFO: renamed from: mj */
    public boolean f44002mj;

    /* JADX INFO: renamed from: t */
    public TTBaseVideoActivity f44003t;

    /* JADX INFO: renamed from: vf */
    public BaseSwiper<ViewGroup> f44004vf;

    /* JADX INFO: renamed from: w */
    public String f44005w;

    /* JADX INFO: renamed from: y */
    public List<Integer> f44006y;

    /* JADX INFO: renamed from: z */
    public List<FullSwiperItemView> f44007z;

    public FullSwiperView(TTBaseVideoActivity tTBaseVideoActivity) {
        super(tTBaseVideoActivity);
        this.f44002mj = false;
        this.f43999ju = true;
        this.f43997h = true;
        this.f44001lg = new AtomicBoolean(false);
        this.f44003t = tTBaseVideoActivity;
        this.f44006y = new ArrayList();
        this.f43996g = new ArrayList();
        this.f43995fo = new ArrayList();
        this.f44004vf = new SwiperView(tTBaseVideoActivity);
        this.f44007z = new ArrayList();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.f44004vf, layoutParams);
    }

    /* JADX INFO: renamed from: vf */
    public FullSwiperView m47130vf(List<C9779vf> list) {
        this.f43993a = list;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public FullSwiperView m47128vf(float f) {
        this.f43994dt = f;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public FullSwiperView m47122a(float f) {
        this.f43998i = f;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public FullSwiperView m47129vf(String str) {
        this.f44005w = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m47131vf() {
        C7094mg c7094mgM28276kw;
        List<C9779vf> list = this.f43993a;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f44004vf.m48286vf(false).m48285vf("dot").m48264dt(false).m48279t(false).m48261a(false);
        this.f44004vf.setOnPageChangeListener(new InterfaceC9999vf() { // from class: com.byazt.rl.FullSwiperView.1
            @Override // com.byazt.p661sr.InterfaceC9999vf
            /* JADX INFO: renamed from: vf */
            public void mo29941vf(boolean z, int i) {
            }

            @Override // com.byazt.p661sr.InterfaceC9999vf
            /* JADX INFO: renamed from: vf */
            public void mo29942vf(boolean z, int i, float f, int i2) {
            }

            @Override // com.byazt.p661sr.InterfaceC9999vf
            /* JADX INFO: renamed from: vf */
            public void mo29943vf(boolean z, int i, int i2, boolean z2, boolean z3) {
                if (FullSwiperView.this.f43997h && i == 1) {
                    return;
                }
                FullSwiperView.this.f43997h = false;
                FullSwiperView.this.f44000l = i;
                FullSwiperItemView fullSwiperItemViewM47114t = FullSwiperView.this.m47114t(i);
                if (fullSwiperItemViewM47114t != null && FullSwiperView.this.f44000l != 0) {
                    fullSwiperItemViewM47114t.m47092a(false);
                }
                FullSwiperItemView fullSwiperItemViewM47114t2 = FullSwiperView.this.m47114t(i - 1);
                if (fullSwiperItemViewM47114t2 != null) {
                    fullSwiperItemViewM47114t2.m47098lg();
                    fullSwiperItemViewM47114t2.m47093cz();
                }
                FullSwiperView.this.m47107a(i + 1);
                if (!FullSwiperView.this.f44002mj && i > 0) {
                    FullSwiperView.this.f44002mj = true;
                    C9503dt.m45452a(FullSwiperView.this.f44005w);
                }
                int iIntValue = ((Integer) FullSwiperView.this.f44006y.get(i)).intValue();
                if (iIntValue > 0 && i != FullSwiperView.this.f44007z.size() - 1) {
                    FullSwiperView.this.f43995fo.add(i, Long.valueOf(System.currentTimeMillis()));
                    int i3 = iIntValue / 1000;
                    int iMin = Math.min(C7110s.m28766a(false), i3);
                    int iMax = Math.max(i3 - C7110s.m28766a(false), 0);
                    if (iMin > 0) {
                        FullSwiperView.this.f44001lg.set(false);
                        FullSwiperView.this.f44003t.m35936vf(-1, iMin, iMax);
                    } else {
                        if (C7110s.m28777h() != 1) {
                            if (FullSwiperView.this.f44001lg.get()) {
                                return;
                            }
                            FullSwiperView.this.m47132vf(iIntValue);
                            return;
                        }
                        FullSwiperView.this.m47132vf(iIntValue);
                    }
                }
            }
        });
        for (C9779vf c9779vf : this.f43993a) {
            C7088k c7088kM43705vf = c9779vf.m43705vf();
            if (c7088kM43705vf != null && (c7094mgM28276kw = c7088kM43705vf.m28276kw()) != null) {
                this.f44006y.add(Integer.valueOf((int) c7094mgM28276kw.m28581a()));
                this.f43996g.add(0);
                this.f43995fo.add(Long.valueOf(System.currentTimeMillis()));
                FullSwiperItemView fullSwiperItemView = new FullSwiperItemView(this.f44003t, c9779vf, this.f43994dt, this.f43998i);
                fullSwiperItemView.setOnSwiperItemInteractListener(new FullSwiperItemView.InterfaceC9775vf() { // from class: com.byazt.rl.FullSwiperView.2
                    @Override // com.byazt.p630rl.FullSwiperItemView.InterfaceC9775vf
                    /* JADX INFO: renamed from: vf */
                    public void mo47104vf() {
                        if (C7110s.m28777h() == 0) {
                            FullSwiperView.this.m47133w();
                            FullSwiperView.this.f44003t.m35928tc();
                        }
                        FullSwiperView.this.f44001lg.set(true);
                    }
                });
                this.f44004vf.m48284vf(fullSwiperItemView);
                this.f44007z.add(fullSwiperItemView);
            }
        }
        final FullSwiperItemView fullSwiperItemView2 = this.f44007z.get(0);
        fullSwiperItemView2.setOnSwiperItemRenderResultListener(new FullSwiperItemView.InterfaceC9773a() { // from class: com.byazt.rl.FullSwiperView.3
            @Override // com.byazt.p630rl.FullSwiperItemView.InterfaceC9773a
            /* JADX INFO: renamed from: vf */
            public void mo47103vf(View view, float f, float f2) {
                int iIntValue = ((Integer) FullSwiperView.this.f44006y.get(0)).intValue();
                if (iIntValue <= 0) {
                    FullSwiperView.this.f44004vf.m48289w();
                } else {
                    FullSwiperView.this.f43995fo.add(0, Long.valueOf(System.currentTimeMillis()));
                    FullSwiperView.this.f44004vf.m48289w();
                    if (FullSwiperView.this.f44007z.size() > 1) {
                        int i = iIntValue / 1000;
                        int iMin = Math.min(C7110s.m28766a(false), i);
                        int iMax = Math.max(i - C7110s.m28766a(false), 0);
                        if (iMin > 0) {
                            FullSwiperView.this.f44003t.m35936vf(-1, iMin, iMax);
                        } else {
                            FullSwiperView.this.m47132vf(iIntValue);
                        }
                    }
                }
                fullSwiperItemView2.m47092a(true);
                FullSwiperView.this.m47107a(1);
            }
        });
        fullSwiperItemView2.m47096ju();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m47107a(int i) {
        FullSwiperItemView fullSwiperItemViewM47114t = m47114t(i);
        if (fullSwiperItemViewM47114t != null) {
            fullSwiperItemViewM47114t.m47096ju();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m47123a() {
        FullSwiperItemView fullSwiperItemViewM47114t = m47114t(this.f44000l);
        if (fullSwiperItemViewM47114t != null) {
            fullSwiperItemViewM47114t.m47098lg();
        }
        List<Long> list = this.f43995fo;
        if (list != null && this.f44000l < list.size()) {
            this.f43996g.add(this.f44000l, Integer.valueOf(this.f44006y.get(this.f44000l).intValue() - ((int) (System.currentTimeMillis() - this.f43995fo.get(this.f44000l).longValue()))));
        }
        m47133w();
    }

    /* JADX INFO: renamed from: t */
    public void m47127t() {
        FullSwiperItemView fullSwiperItemViewM47114t = m47114t(this.f44000l);
        if (fullSwiperItemViewM47114t != null) {
            fullSwiperItemViewM47114t.m47099qa();
        }
        if (this.f44000l == this.f44007z.size() - 1) {
            return;
        }
        this.f44004vf.m48268h(this.f44000l);
        List<Integer> list = this.f43996g;
        if (list == null || this.f44000l >= list.size()) {
            return;
        }
        if (!this.f43999ju && (!this.f44001lg.get() || C7110s.m28777h() == 1)) {
            m47132vf(this.f43996g.get(this.f44000l).intValue());
        }
        this.f43999ju = false;
    }

    /* JADX INFO: renamed from: dt */
    public void m47124dt() {
        m47133w();
    }

    /* JADX INFO: renamed from: i */
    public void m47125i() {
        for (FullSwiperItemView fullSwiperItemView : this.f44007z) {
            if (fullSwiperItemView != null) {
                fullSwiperItemView.m47095jq();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public FullSwiperItemView m47114t(int i) {
        List<FullSwiperItemView> list = this.f44007z;
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return this.f44007z.get(i);
    }

    public int getCurrentPosition() {
        return this.f44000l;
    }

    /* JADX INFO: renamed from: vf */
    public void m47132vf(int i) {
        BaseSwiper<ViewGroup> baseSwiper;
        if (Math.min(C7110s.m28766a(false), i / 1000) <= 0 && (baseSwiper = this.f44004vf) != null) {
            baseSwiper.m48273lg(i);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m47133w() {
        BaseSwiper<ViewGroup> baseSwiper = this.f44004vf;
        if (baseSwiper != null) {
            baseSwiper.m48275mj();
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m47126mj() {
        BaseSwiper<ViewGroup> baseSwiper = this.f44004vf;
        if (baseSwiper != null) {
            baseSwiper.m48268h(this.f44000l + 1);
        }
    }
}

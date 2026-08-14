package com.byazt.p630rl;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.bvr.AbstractC7295vf;
import com.byazt.fal.AbstractC7748vf;
import com.byazt.ivl.C8460w;
import com.byazt.oqi.FullRewardExpressView;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p339dz.C7592w;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p393go.TTBaseVideoActivity;
import com.byazt.p435ih.C8322a;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.HandlerC8813gn;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p787ye.C10901vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11149yz;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, 2238})
public class FullSwiperItemView extends FrameLayout implements InterfaceC9804fj.vf, InterfaceC7845z {

    /* JADX INFO: renamed from: a */
    public FrameLayout f43964a;

    /* JADX INFO: renamed from: c */
    public int f43965c;

    /* JADX INFO: renamed from: cz */
    public final HandlerC8813gn f43966cz;

    /* JADX INFO: renamed from: dt */
    public FrameLayout f43967dt;

    /* JADX INFO: renamed from: fo */
    public C9779vf f43968fo;

    /* JADX INFO: renamed from: g */
    public float f43969g;

    /* JADX INFO: renamed from: h */
    public int f43970h;

    /* JADX INFO: renamed from: i */
    public FrameLayout f43971i;

    /* JADX INFO: renamed from: jq */
    public InterfaceC9775vf f43972jq;

    /* JADX INFO: renamed from: ju */
    public C10901vf f43973ju;

    /* JADX INFO: renamed from: l */
    public Context f43974l;

    /* JADX INFO: renamed from: lg */
    public boolean f43975lg;

    /* JADX INFO: renamed from: mj */
    public TTProgressBar f43976mj;

    /* JADX INFO: renamed from: ot */
    public InterfaceC9773a f43977ot;

    /* JADX INFO: renamed from: qa */
    public boolean f43978qa;

    /* JADX INFO: renamed from: t */
    public FrameLayout f43979t;

    /* JADX INFO: renamed from: tn */
    public boolean f43980tn;

    /* JADX INFO: renamed from: vf */
    public ViewGroup f43981vf;

    /* JADX INFO: renamed from: w */
    public FrameLayout f43982w;

    /* JADX INFO: renamed from: y */
    public float f43983y;

    /* JADX INFO: renamed from: z */
    public FullRewardExpressView f43984z;

    /* JADX INFO: renamed from: com.byazt.rl.FullSwiperItemView$a */
    public interface InterfaceC9773a {
        /* JADX INFO: renamed from: vf */
        void mo47103vf(View view, float f, float f2);
    }

    /* JADX INFO: renamed from: com.byazt.rl.FullSwiperItemView$vf */
    public interface InterfaceC9775vf {
        /* JADX INFO: renamed from: vf */
        void mo47104vf();
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public void mo30475a(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30476dt() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: dt */
    public void mo30477dt(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: fo */
    public void mo30478fo() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30480i() {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: i */
    public void mo30481i(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    public void setPauseFromExpressView(boolean z) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public void mo30484t(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30486vf(float f) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30487vf(float f, float f2, float f3, float f4, int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30488vf(int i) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30489vf(int i, String str) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30490vf(C7088k c7088k) {
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: y */
    public void mo30493y() {
    }

    public FullSwiperItemView(Context context, C9779vf c9779vf, float f, float f2) {
        super(context);
        this.f43966cz = new HandlerC8813gn(Looper.getMainLooper(), this);
        this.f43968fo = c9779vf;
        this.f43983y = f;
        this.f43969g = f2;
        this.f43974l = context;
        setBackgroundColor(0);
        m47100z();
        this.f43965c = C11136po.m54514l(c9779vf.m43705vf());
        this.f43980tn = c9779vf.m43705vf().m28388sz() == 1;
        m47097l();
        FullRewardExpressView fullRewardExpressView = new FullRewardExpressView(this.f43981vf.getContext(), this.f43968fo.m43705vf(), C11149yz.m54700vf(8, String.valueOf(this.f43965c), this.f43983y, this.f43969g, this.f43968fo.m43705vf()), this.f43968fo.m43696a(), this.f43980tn, null);
        this.f43984z = fullRewardExpressView;
        fullRewardExpressView.getAdShowTime().m39586vf(true);
    }

    /* JADX INFO: renamed from: z */
    public void m47100z() {
        View viewM38709l = C8460w.m38709l(this.f43974l);
        addView(viewM38709l);
        this.f43981vf = (ViewGroup) viewM38709l.findViewById(2114387892);
        this.f43964a = (FrameLayout) viewM38709l.findViewById(2114387778);
        this.f43979t = (FrameLayout) viewM38709l.findViewById(2114387812);
        this.f43967dt = (FrameLayout) viewM38709l.findViewById(2114387670);
        this.f43971i = (FrameLayout) viewM38709l.findViewById(2114387821);
        this.f43982w = (FrameLayout) viewM38709l.findViewById(2114387679);
        this.f43976mj = (TTProgressBar) viewM38709l.findViewById(2114387767);
    }

    /* JADX INFO: renamed from: l */
    public void m47097l() {
        C7088k c7088kM43705vf = this.f43968fo.m43705vf();
        if (c7088kM43705vf == null) {
            return;
        }
        float fM28183ej = c7088kM43705vf.m28183ej();
        int iM28362qw = c7088kM43705vf.m28362qw();
        float fM28334oy = c7088kM43705vf.m28334oy();
        float[] fArrM38192vf = C8322a.m38192vf(this.f43974l.getApplicationContext(), c7088kM43705vf.m28183ej(), c7088kM43705vf.m28362qw());
        float f = fArrM38192vf[0];
        float f2 = fArrM38192vf[1];
        if (fM28183ej == 100.0f) {
            this.f43983y = f;
            this.f43969g = f2;
            return;
        }
        int[] iArrM38193vf = C8322a.m38193vf(this.f43974l.getApplicationContext(), fM28183ej, fM28334oy, iM28362qw);
        int i = iArrM38193vf[0];
        int i2 = iArrM38193vf[1];
        int i3 = iArrM38193vf[2];
        int i4 = iArrM38193vf[3];
        this.f43983y = (int) ((f - i) - i3);
        this.f43969g = (int) ((f2 - i2) - i4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: ju */
    public void m47096ju() {
        if (this.f43968fo == null) {
            return;
        }
        this.f43976mj.setVisibility(0);
        this.f43984z.setExpressInteractionListener(new AbstractC7841vf() { // from class: com.byazt.rl.FullSwiperItemView.1
            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30496vf(View view, float f, float f2) {
                if (FullSwiperItemView.this.f43977ot != null) {
                    FullSwiperItemView.this.f43977ot.mo47103vf(view, f, f2);
                }
            }

            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30497vf(View view, int i) {
                super.mo30497vf(view, i);
            }
        });
        this.f43984z.setExpressVideoListenerProxy(this);
        this.f43984z.setInteractListener(this.f43972jq);
        this.f43984z.setOnVideoSizeChangeListener(new FullRewardExpressView.InterfaceC9350vf() { // from class: com.byazt.rl.FullSwiperItemView.2
            @Override // com.byazt.oqi.FullRewardExpressView.InterfaceC9350vf
            /* JADX INFO: renamed from: vf */
            public void mo43746vf(int i) {
                FullSwiperItemView.this.f43970h = i;
            }
        });
        if (this.f43984z.getParent() != null) {
            ((ViewGroup) this.f43984z.getParent()).removeView(this.f43984z);
        }
        this.f43971i.addView(this.f43984z);
        this.f43973ju = new C10901vf(this.f43981vf.getContext(), this.f43979t, this.f43968fo.m43705vf(), null);
        this.f43973ju.m34033vf(new C9774t(this.f43968fo.m43701i(), C7086jr.m28090t(this.f43968fo.m43705vf()), new C9774t.vf() { // from class: com.byazt.rl.FullSwiperItemView.3
            @Override // com.byazt.p630rl.FullSwiperItemView.C9774t.vf
            /* JADX INFO: renamed from: vf */
            public void mo47101vf() {
                if (FullSwiperItemView.this.f43974l instanceof TTBaseVideoActivity) {
                    ((TTBaseVideoActivity) FullSwiperItemView.this.f43974l).m35954xp();
                }
            }

            @Override // com.byazt.p630rl.FullSwiperItemView.C9774t.vf
            /* JADX INFO: renamed from: vf */
            public void mo47102vf(long j, long j2) {
                C7592w c7592wM35895if;
                if (FullSwiperItemView.this.f43984z == null || !(FullSwiperItemView.this.f43974l instanceof TTBaseVideoActivity) || (c7592wM35895if = ((TTBaseVideoActivity) FullSwiperItemView.this.f43974l).m35895if()) == null) {
                    return;
                }
                c7592wM35895if.m32617a(j);
                FullSwiperItemView.this.f43984z.mo34448vf(String.valueOf(c7592wM35895if.m32671yz()), (int) (c7592wM35895if.m32637mg() / 1000), 0, j == j2 || c7592wM35895if.m32640n());
            }
        }, this.f43966cz));
        this.f43973ju.mo33180a(this.f43980tn);
        this.f43984z.setVideoController(this.f43973ju);
        this.f43968fo.m43707vf(this.f43979t, this.f43967dt, this.f43984z);
        this.f43984z.m34439qa();
        this.f43984z.m34434cz();
    }

    /* JADX INFO: renamed from: a */
    public void m47092a(boolean z) {
        FullRewardExpressView fullRewardExpressView = this.f43984z;
        if (fullRewardExpressView == null) {
            return;
        }
        if (fullRewardExpressView.m34438ot()) {
            Context context = this.f43974l;
            if (context instanceof TTBaseVideoActivity) {
                ((TTBaseVideoActivity) context).m35896jq();
            }
        } else {
            this.f43984z.m44210vf((ViewGroup) this.f43964a, false);
        }
        this.f43975lg = true;
        this.f43968fo.m47136t(z);
        m47094h();
        this.f43976mj.setVisibility(8);
    }

    /* JADX INFO: renamed from: h */
    public void m47094h() {
        if (this.f43973ju != null && this.f43975lg) {
            this.f43968fo.m43700g();
            this.f43984z.m34436lg();
            this.f43978qa = true;
            if (C7088k.m28108t(this.f43968fo.m43705vf())) {
                this.f43966cz.sendEmptyMessageDelayed(102, 5000L);
            }
            this.f43968fo.mo43708vf(this.f43984z);
            if (this.f43984z.m34438ot()) {
                return;
            }
            this.f43973ju.mo34044vf(this.f43968fo.mo43699fo());
        }
    }

    /* JADX INFO: renamed from: lg */
    public void m47098lg() {
        C10901vf c10901vf = this.f43973ju;
        if (c10901vf == null) {
            return;
        }
        c10901vf.mo34045w();
    }

    /* JADX INFO: renamed from: qa */
    public void m47099qa() {
        C10901vf c10901vf = this.f43973ju;
        if (c10901vf != null) {
            c10901vf.mo34047y();
        }
    }

    /* JADX INFO: renamed from: cz */
    public void m47093cz() {
        HandlerC8813gn handlerC8813gn = this.f43966cz;
        if (handlerC8813gn != null) {
            handlerC8813gn.removeMessages(102);
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public void mo30491vf(boolean z) {
        if (this.f43980tn != z) {
            this.f43980tn = z;
            C10901vf c10901vf = this.f43973ju;
            if (c10901vf != null) {
                c10901vf.mo33180a(z);
            }
            Context context = this.f43974l;
            if (context instanceof TTBaseVideoActivity) {
                ((TTBaseVideoActivity) context).m35871b().m30464vf().m32536a();
            }
            InterfaceC9775vf interfaceC9775vf = this.f43972jq;
            if (interfaceC9775vf != null) {
                interfaceC9775vf.mo47104vf();
            }
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: w */
    public void mo30492w() {
        C10944h.m53426vf().m53445dt(this.f43968fo.m43705vf(), "stats_reward_full_click_express_close");
        Context context = this.f43974l;
        if (context instanceof TTBaseVideoActivity) {
            ((TTBaseVideoActivity) context).m35871b().m30464vf().m32547vf();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            C7088k c7088kM43705vf = this.f43968fo.m43705vf();
            if (c7088kM43705vf != null && c7088kM43705vf.m28276kw() != null) {
                jSONObject.put("refresh_num", this.f43968fo.m43705vf().m28276kw().m28583t());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C10944h.m53426vf().m53475vf(this.f43968fo.m43705vf(), "stats_reward_full_click_native_close", jSONObject);
        InterfaceC9775vf interfaceC9775vf = this.f43972jq;
        if (interfaceC9775vf != null) {
            interfaceC9775vf.mo47104vf();
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: mj */
    public void mo30482mj() {
        InterfaceC9775vf interfaceC9775vf = this.f43972jq;
        if (interfaceC9775vf != null) {
            interfaceC9775vf.mo47104vf();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            C7088k c7088kM43705vf = this.f43968fo.m43705vf();
            if (c7088kM43705vf != null && c7088kM43705vf.m28276kw() != null) {
                jSONObject.put("refresh_num", this.f43968fo.m43705vf().m28276kw().m28583t());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        C10944h.m53426vf().m53475vf(this.f43968fo.m43705vf(), "stats_reward_full_click_express_close", jSONObject);
        Context context = this.f43974l;
        if (context instanceof Activity) {
            ((Activity) context).finish();
        }
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: vf */
    public long mo30485vf() {
        return this.f43973ju.mo33219z();
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: a */
    public int mo30474a() {
        C10901vf c10901vf = this.f43973ju;
        if (c10901vf == null || !this.f43978qa) {
            return 2;
        }
        if (c10901vf.m34022oi()) {
            return 5;
        }
        if (this.f43973ju.mo34005cp()) {
            return 1;
        }
        if (this.f43973ju.m34026sh()) {
            return 2;
        }
        this.f43973ju.m53210e();
        return 3;
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: t */
    public int mo30483t() {
        C10901vf c10901vf = this.f43973ju;
        if (c10901vf == null) {
            return 0;
        }
        return (int) (c10901vf.mo33219z() / 1000);
    }

    @Override // com.byazt.p370fm.InterfaceC7845z
    /* JADX INFO: renamed from: g */
    public void mo30479g() {
        AbstractC7295vf abstractC7295vfM35871b;
        InterfaceC9775vf interfaceC9775vf = this.f43972jq;
        if (interfaceC9775vf != null) {
            interfaceC9775vf.mo47104vf();
        }
        Context context = this.f43974l;
        if (!(context instanceof TTBaseVideoActivity) || (abstractC7295vfM35871b = ((TTBaseVideoActivity) context).m35871b()) == null || abstractC7295vfM35871b.m30464vf() == null) {
            return;
        }
        abstractC7295vfM35871b.m30464vf().m32545t();
    }

    @Override // com.byazt.p634rp.InterfaceC9804fj.vf
    public void handleMsg(Message message) {
        if (message.what != 102) {
            return;
        }
        C9779vf c9779vf = this.f43968fo;
        if (c9779vf != null) {
            c9779vf.m43703mj();
        }
        Context context = this.f43974l;
        if (context instanceof TTBaseVideoActivity) {
            ((TTBaseVideoActivity) context).m35959z();
        }
        InterfaceC9775vf interfaceC9775vf = this.f43972jq;
        if (interfaceC9775vf != null) {
            interfaceC9775vf.mo47104vf();
        }
    }

    /* JADX INFO: renamed from: com.byazt.rl.FullSwiperItemView$t */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, 2237})
    public static class C9774t implements AbstractC7748vf.vf {

        /* JADX INFO: renamed from: a */
        public final vf f43988a;

        /* JADX INFO: renamed from: dt */
        public final int f43989dt;

        /* JADX INFO: renamed from: i */
        public final HandlerC8813gn f43990i;

        /* JADX INFO: renamed from: t */
        public boolean f43991t = false;

        /* JADX INFO: renamed from: vf */
        public final AbstractC7748vf.vf f43992vf;

        /* JADX INFO: renamed from: com.byazt.rl.FullSwiperItemView$t$vf */
        public interface vf {
            /* JADX INFO: renamed from: vf */
            void mo47101vf();

            /* JADX INFO: renamed from: vf */
            void mo47102vf(long j, long j2);
        }

        public C9774t(AbstractC7748vf.vf vfVar, int i, vf vfVar2, HandlerC8813gn handlerC8813gn) {
            this.f43992vf = vfVar;
            this.f43988a = vfVar2;
            this.f43989dt = i;
            this.f43990i = handlerC8813gn;
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo34051vf() {
            this.f43991t = false;
            AbstractC7748vf.vf vfVar = this.f43992vf;
            if (vfVar != null) {
                vfVar.mo34051vf();
            }
            vf vfVar2 = this.f43988a;
            if (vfVar2 != null) {
                vfVar2.mo47101vf();
            }
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo34052vf(int i, String str) {
            this.f43991t = false;
            AbstractC7748vf.vf vfVar = this.f43992vf;
            if (vfVar != null) {
                vfVar.mo34052vf(i, str);
            }
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: a */
        public void mo34049a() {
            AbstractC7748vf.vf vfVar = this.f43992vf;
            if (vfVar != null) {
                vfVar.mo34049a();
            }
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: vf */
        public void mo34053vf(long j, long j2) {
            this.f43990i.removeMessages(102);
            AbstractC7748vf.vf vfVar = this.f43992vf;
            if (vfVar != null) {
                vfVar.mo34053vf(j, j2);
            }
            vf vfVar2 = this.f43988a;
            if (vfVar2 != null) {
                vfVar2.mo47102vf(j, j2);
            }
        }

        @Override // com.byazt.fal.AbstractC7748vf.vf
        /* JADX INFO: renamed from: t */
        public void mo34050t() {
            AbstractC7748vf.vf vfVar = this.f43992vf;
            if (vfVar != null) {
                vfVar.mo34050t();
            }
        }
    }

    public void setOnSwiperItemInteractListener(InterfaceC9775vf interfaceC9775vf) {
        this.f43972jq = interfaceC9775vf;
    }

    public void setOnSwiperItemRenderResultListener(InterfaceC9773a interfaceC9773a) {
        this.f43977ot = interfaceC9773a;
    }

    /* JADX INFO: renamed from: jq */
    public void m47095jq() {
        FullRewardExpressView fullRewardExpressView = this.f43984z;
        if (fullRewardExpressView != null) {
            fullRewardExpressView.mo34384l();
        }
        C10901vf c10901vf = this.f43973ju;
        if (c10901vf != null) {
            c10901vf.mo34012g();
        }
    }
}

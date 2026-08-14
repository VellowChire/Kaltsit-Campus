package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1372n2.RunnableC18336r;
import com.smartdigimkt.p1372n2.RunnableC18337s;
import com.smartdigimkt.p1396r1.AnimationAnimationListenerC18695p2;
import com.smartdigimkt.p1396r1.C18671m2;
import com.smartdigimkt.p1396r1.C18702q2;
import com.smartdigimkt.p1396r1.C18709r2;
import com.smartdigimkt.p1396r1.C18716s2;
import com.smartdigimkt.p1396r1.RunnableC18679n2;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1439y1.C19221d;
import com.smartdigimkt.p1439y1.C19222e;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.AlbumScaleAnimPlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.EmptyAnimPlayer;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.GuideToClickAnimPlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.RedPacketAnimPlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.ViewPagerAnimPlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.WebLandpagePlayerView;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class FullScreenATView extends BaseScreenATView {
    public static final String TAG = "FullScreenATView";

    /* JADX INFO: renamed from: A0 */
    public CountDownCloseView f69223A0;

    /* JADX INFO: renamed from: B0 */
    public CloseHeaderView f69224B0;

    /* JADX INFO: renamed from: C0 */
    public PanelView f69225C0;

    /* JADX INFO: renamed from: D0 */
    public FullScreenHeaderPanelView f69226D0;

    /* JADX INFO: renamed from: E0 */
    public boolean f69227E0;

    /* JADX INFO: renamed from: F0 */
    public long f69228F0;

    /* JADX INFO: renamed from: G0 */
    public long f69229G0;

    /* JADX INFO: renamed from: H0 */
    public LinearLayout f69230H0;

    /* JADX INFO: renamed from: I0 */
    public TextView f69231I0;

    /* JADX INFO: renamed from: J0 */
    public ImageView f69232J0;

    public FullScreenATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: A */
    public final void mo77743A() {
        if (this.f69227E0) {
            return;
        }
        this.f69227E0 = true;
        FullScreenHeaderPanelView fullScreenHeaderPanelView = (FullScreenHeaderPanelView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_header_panel_view_id", "id"));
        this.f69226D0 = fullScreenHeaderPanelView;
        if (fullScreenHeaderPanelView == null || !AbstractC19080z.m77988a(this.f69039c)) {
            return;
        }
        this.f69226D0.initSetting(this.f69039c, this.f69038b, new C18716s2(this));
        this.f69118n0 = this.f69226D0;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: B */
    public final void mo77744B() {
        C18338t c18338t = this.f69122r0;
        if (c18338t != null) {
            c18338t.f67966c = this.f69095N == 108 ? -101 : -100;
            c18338t.f67975l = new C18709r2(this);
            c18338t.m77352a(getContext(), this);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: C */
    public final void mo77745C() {
        if (this.f69050n == null || !m77785K()) {
            return;
        }
        if (this.f69051o != null) {
            HashMap map = new HashMap();
            map.put("video_reset_player_view_type", Integer.valueOf(this.f69096O));
            this.f69051o.m76932a(map);
        }
        mo77722a(125);
        C19221d c19221d = this.f69050n;
        int i = this.f69096O;
        if (c19221d.f70819h != null) {
            Context context = c19221d.f70813b;
            BasePlayerView emptyAnimPlayer = i != 101 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? new EmptyAnimPlayer(context) : new AlbumScaleAnimPlayerView(context) : new ViewPagerAnimPlayerView(context) : new RedPacketAnimPlayerView(context) : new GuideToClickAnimPlayerView(context) : new EmptyAnimPlayer(context) : new WebLandpagePlayerView(context);
            emptyAnimPlayer.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) c19221d.f70819h.getParent();
            viewGroup.addView(emptyAnimPlayer, viewGroup.indexOfChild(c19221d.f70819h), c19221d.f70819h.getLayoutParams());
            viewGroup.removeView(c19221d.f70819h);
            c19221d.f70819h = emptyAnimPlayer;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: E */
    public final void mo77747E() {
        if (m77766s()) {
            return;
        }
        super.mo77747E();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: F */
    public void mo77748F() {
        super.mo77748F();
        C18338t c18338t = this.f69122r0;
        if (c18338t != null) {
            C19202e.m78157a().m78162a(new RunnableC18336r(c18338t));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: H */
    public final void mo77750H() {
        MuteImageView muteImageView;
        super.mo77750H();
        if (this.f69096O != 100 && (muteImageView = this.f69117m0) != null && muteImageView.getVisibility() != 8) {
            this.f69117m0.setVisibility(8);
        }
        m77784J();
    }

    /* JADX INFO: renamed from: J */
    public final void m77784J() {
        if (m77766s() || this.f69084C != 1 || this.f69038b.f66605r.f66882d1 <= 0) {
            return;
        }
        long jMin = Math.min(this.f69100S, this.f69099R);
        this.f69228F0 = Math.max(0L, jMin - this.f69038b.f66605r.f66882d1);
        this.f69229G0 = Math.min(jMin, this.f69038b.f66605r.f66882d1);
    }

    /* JADX INFO: renamed from: K */
    public final boolean m77785K() {
        return this.f69084C == 1 && this.f69096O != 100;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public boolean mo77756b(int i) {
        switch (i) {
            case 100:
            case 101:
            case 102:
            case 105:
            case 106:
                return AbstractC19080z.m77988a(this.f69039c);
            case 103:
            case 104:
            case 107:
            default:
                return false;
            case 108:
                return true;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public void mo77712d() {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_full_screen", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setBackgroundColor(-16777216);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public int getATViewType() {
        return 1;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public CloseImageView getCloseView() {
        if (m77785K()) {
            if (this.f69096O == 101) {
                CloseHeaderView closeHeaderView = this.f69224B0;
                if (closeHeaderView != null && closeHeaderView.getCloseImageView() != null) {
                    return this.f69224B0.getCloseImageView();
                }
            } else {
                CountDownCloseView countDownCloseView = this.f69223A0;
                if (countDownCloseView != null) {
                    return countDownCloseView;
                }
            }
        }
        return super.getCloseView();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public ViewGroup getFeedbackButton() {
        CloseHeaderView closeHeaderView = this.f69224B0;
        return (closeHeaderView == null || closeHeaderView.getVisibility() != 0 || this.f69224B0.getFeedbackButton() == null) ? super.getFeedbackButton() : this.f69224B0.getFeedbackButton();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public InterfaceC17953e getImproveClickCallback() {
        return new C18702q2(this);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public PanelView getPanelView() {
        PanelView panelView;
        PanelView panelView2;
        return (AbstractC19080z.m77995e(this.f69039c, this.f69038b) || (panelView2 = this.f69225C0) == null) ? (this.f69102U || this.f69096O == 1 || (panelView = this.f69225C0) == null) ? super.getPanelView() : panelView : panelView2;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public int getPanelViewTypeForShowEndCard() {
        C18330l c18330l;
        int i = this.f69095N;
        if (i == 108) {
            return i;
        }
        if (this.f69086E < this.f69087F) {
            return this.f69129y0 >= this.f69130z0 ? 101 : 105;
        }
        if (AbstractC19080z.m77995e(this.f69039c, this.f69038b) && (c18330l = this.f69120p0) != null) {
            ImageView imageView = c18330l.f67932e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            ViewGroup viewGroup = c18330l.f67928a;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
        }
        return this.f69129y0 < this.f69130z0 ? 102 : 106;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: l */
    public final void mo77759l() {
        super.mo77759l();
        C18338t c18338t = this.f69122r0;
        if (c18338t != null) {
            C19202e.m78157a().m78162a(new RunnableC18337s(c18338t));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: m */
    public void mo77760m() {
        super.mo77760m();
        this.f69223A0 = (CountDownCloseView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_btn_countdown_close_id", "id"));
        this.f69224B0 = (CloseHeaderView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_btn_close_header_view_id", "id"));
        this.f69225C0 = (PanelView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_view_for_anim_player_id", "id"));
        this.f69230H0 = (LinearLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_tv_reward_tips_ll_id", "id"));
        this.f69231I0 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_tv_reward_tips_id", "id"));
        this.f69232J0 = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_tv_reward_tips_icon_id", "id"));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: n */
    public final void mo77761n() {
        super.mo77761n();
        if (m77785K()) {
            if (this.f69096O != 101) {
                CountDownCloseView countDownCloseView = this.f69223A0;
                if (countDownCloseView != null) {
                    countDownCloseView.setVisibility(0);
                    return;
                }
                return;
            }
            CloseHeaderView closeHeaderView = this.f69224B0;
            if (closeHeaderView != null) {
                closeHeaderView.setVisibility(0);
                if (this.f69224B0.getCloseImageView() != null) {
                    this.f69224B0.getCloseImageView().setVisibility(0);
                }
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: o */
    public final void mo77762o() {
        super.mo77762o();
        if (!m77785K() || getFeedbackButton() == null || getFeedbackButton().getVisibility() == 0) {
            return;
        }
        getFeedbackButton().setVisibility(0);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: p */
    public void mo77763p() {
        if (AbstractC19080z.m77988a(this.f69039c)) {
            this.f69095N = 100;
        } else {
            this.f69095N = 108;
        }
        PanelView panelView = this.f69110f0;
        if (panelView != null) {
            panelView.setLayoutType(this.f69095N);
            if (this.f69095N == 108 && this.f69038b.f66605r.f66883e == 0) {
                this.f69110f0.getCTAButton().setVisibility(8);
            }
        }
        PanelView panelView2 = this.f69225C0;
        if (panelView2 != null) {
            panelView2.setLayoutType(this.f69095N);
            if (this.f69095N == 108 && this.f69038b.f66605r.f66883e == 0) {
                this.f69225C0.getCTAButton().setVisibility(8);
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: q */
    public final void mo77764q() {
        PanelView panelView = this.f69225C0;
        if (panelView != null) {
            panelView.setVisibility(4);
            PanelView panelView2 = this.f69225C0;
            AbstractC18074c abstractC18074c = this.f69039c;
            C18016a c18016a = this.f69038b;
            panelView2.init(abstractC18074c, c18016a, this.f69085D, AbstractC19080z.m77987a(c18016a), new C18671m2(this));
        }
        super.mo77764q();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: r */
    public void mo77765r() {
        super.mo77765r();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public void setCountDownDuration(long j) {
        if (!m77785K()) {
            super.setCountDownDuration(j);
            return;
        }
        CloseHeaderView closeHeaderView = this.f69224B0;
        if (closeHeaderView != null && closeHeaderView.getVisibility() == 0) {
            this.f69224B0.setDuration(j);
        }
        CountDownCloseView countDownCloseView = this.f69223A0;
        if (countDownCloseView == null || countDownCloseView.getVisibility() != 0) {
            return;
        }
        this.f69223A0.setDuration(j);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: t */
    public final void mo77767t() {
        super.mo77767t();
        TextView textView = this.f69231I0;
        if (textView != null) {
            textView.setText(getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_reward_tips_rewarded", "string")));
        }
        ImageView imageView = this.f69232J0;
        if (imageView != null) {
            imageView.setImageResource(AbstractC19247k.m78322a(getContext(), "reward_tips_icon_check", "drawable"));
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: u */
    public final void mo77768u() {
        int i = this.f69038b.f66605r.f66823J0;
        int i2 = this.f69084C;
        if (i2 != 1) {
            if (i2 != 3) {
                mo77757c(1);
                return;
            }
            if (this.f69102U) {
                mo77757c(1);
                return;
            }
            m77751I();
            if (i == 1 || i == 2) {
                mo77757c(1);
                return;
            }
            if (AbstractC19080z.m77995e(this.f69039c, this.f69038b)) {
                this.f69048l = true;
            }
            mo77747E();
            return;
        }
        if (this.f69048l) {
            mo77757c(1);
            return;
        }
        if (this.f69103V) {
            if (i == 1 || i == 3) {
                m77751I();
                mo77757c(1);
                return;
            } else {
                m77751I();
                if (AbstractC19080z.m77995e(this.f69039c, this.f69038b)) {
                    this.f69048l = true;
                }
                mo77747E();
                return;
            }
        }
        if (i == 1 || i == 2) {
            try {
                Toast.makeText(getContext().getApplicationContext(), getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_reward_exit_tips_msg", "string")), 0).show();
            } catch (Throwable unused) {
            }
            m77751I();
            mo77757c(1);
            return;
        }
        double dCeil = Math.ceil(this.f69100S / 1000.0d);
        C19221d c19221d = this.f69050n;
        if (c19221d != null) {
            double dCeil2 = Math.ceil((c19221d.f70819h != null ? r2.getVideoLength() : 0L) / 1000.0d);
            if (dCeil > dCeil2) {
                dCeil = dCeil2;
            }
        }
        String strValueOf = String.valueOf((int) dCeil);
        Context context = getContext();
        RunnableC18679n2 runnableC18679n2 = new RunnableC18679n2(this);
        int i3 = m77785K() ? 2 : 1;
        RewardExitConfirmDialogActivity.f69381c = strValueOf;
        RewardExitConfirmDialogActivity.f69380b = runnableC18679n2;
        RewardExitConfirmDialogActivity.f69382d = i3;
        Intent intent = new Intent(context, (Class<?>) RewardExitConfirmDialogActivity.class);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: w */
    public void mo77770w() {
        int iIndexOfChild;
        super.mo77770w();
        if (this.f69084C == 1 && this.f69103V) {
            RoundImageView roundImageView = new RoundImageView(getContext().getApplicationContext());
            roundImageView.setImageResource(AbstractC19247k.m78322a(getContext(), "myoffer_reward_icon", "drawable"));
            float f = 60;
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(AbstractC19247k.m78321a(getContext(), f), AbstractC19247k.m78321a(getContext(), f));
            if (mo77756b(this.f69095N)) {
                int i = this.f69095N;
                if (i == 102 || i == 106) {
                    PanelView panelView = getPanelView();
                    layoutParams.topMargin = AbstractC19247k.m78321a(getContext(), 22.0f);
                    if (panelView != null) {
                        layoutParams.addRule(0, panelView.getId());
                        layoutParams.rightMargin = AbstractC19247k.m78321a(getContext(), -(f / 2.0f));
                    } else {
                        layoutParams.rightMargin = AbstractC19247k.m78321a(getContext(), 374.0f);
                        layoutParams.addRule(11);
                    }
                } else {
                    layoutParams.leftMargin = AbstractC19247k.m78321a(getContext(), 12.0f);
                    layoutParams.topMargin = AbstractC19247k.m78321a(getContext(), 12.0f);
                }
            } else {
                layoutParams.leftMargin = AbstractC19247k.m78321a(getContext(), 12.0f);
                layoutParams.topMargin = AbstractC19247k.m78321a(getContext(), 12.0f);
            }
            roundImageView.setLayoutParams(layoutParams);
            try {
                iIndexOfChild = this.f69109e0.indexOfChild(this.f69110f0) + 1;
            } catch (Throwable unused) {
                iIndexOfChild = 2;
            }
            this.f69109e0.addView(roundImageView, iIndexOfChild);
        }
        LinearLayout linearLayout = this.f69230H0;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        if (AbstractC19080z.m77991b(this.f69039c)) {
            PanelView panelView2 = this.f69110f0;
            if (panelView2 != null) {
                panelView2.setVisibility(8);
            }
            PanelView panelView3 = this.f69225C0;
            if (panelView3 != null) {
                panelView3.setVisibility(8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a6  */
    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo77772y() {
        BaseEndCardView baseEndCardView;
        if (this.f69109e0 == null || (baseEndCardView = this.f69111g0) == null || baseEndCardView.getParent() != null) {
            return;
        }
        if (!AbstractC19080z.m77995e(this.f69039c, this.f69038b)) {
            this.f69111g0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            if (AbstractC19080z.m77991b(this.f69039c)) {
                this.f69109e0.addView(this.f69111g0, 0);
                return;
            }
            PanelView panelView = getPanelView();
            if (panelView != null) {
                panelView.setVisibility(0);
            }
            this.f69109e0.addView(this.f69111g0, 0);
            return;
        }
        this.f69111g0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (AbstractC19080z.m77991b(this.f69039c)) {
            this.f69109e0.addView(this.f69111g0, 0);
            return;
        }
        if (mo77756b(this.f69095N)) {
            PanelView panelView2 = getPanelView();
            if (panelView2 != null) {
                int i = this.f69095N;
                if (i == 101) {
                    this.f69109e0.setBackgroundColor(-1);
                    int i2 = (int) (this.f69087F * 0.5f);
                    int iM78321a = TextUtils.isEmpty(this.f69039c.f66773e) ? this.f69087F - i2 : (this.f69087F - i2) + AbstractC19247k.m78321a(getContext(), 50.0f);
                    this.f69111g0.setLayoutParams(new RelativeLayout.LayoutParams(-1, i2));
                    this.f69111g0.setNeedArc(true);
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) panelView2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = this.f69086E;
                        layoutParams.height = iM78321a;
                        panelView2.setLayoutParams(layoutParams);
                        panelView2.removeAllViews();
                        panelView2.setLayoutType(this.f69095N);
                    }
                } else if (i == 102) {
                    int iM78321a2 = AbstractC19247k.m78321a(getContext(), 344.0f);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
                    layoutParams2.addRule(0, panelView2.getId());
                    this.f69111g0.setLayoutParams(layoutParams2);
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) panelView2.getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = iM78321a2;
                        layoutParams3.height = -1;
                        panelView2.setLayoutParams(layoutParams3);
                        panelView2.removeAllViews();
                        panelView2.setLayoutType(this.f69095N);
                    }
                } else if (i == 105) {
                    int i3 = this.f69087F;
                    int i4 = (int) (i3 * 0.5f);
                    this.f69111g0.setLayoutParams(new RelativeLayout.LayoutParams(-1, i3 - i4));
                    RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) panelView2.getLayoutParams();
                    if (layoutParams4 != null) {
                        layoutParams4.width = this.f69086E;
                        layoutParams4.height = i4;
                        panelView2.setLayoutParams(layoutParams4);
                        panelView2.removeAllViews();
                        panelView2.setLayoutType(this.f69095N);
                    }
                } else if (i != 106) {
                    if (this.f69038b.f66605r.f66883e != 0) {
                        View shakeView = panelView2.getShakeView();
                        if (AbstractC19080z.m77987a(this.f69038b)) {
                            if (shakeView != null) {
                                shakeView.setVisibility(0);
                            }
                        } else if (shakeView != null) {
                            shakeView.setVisibility(8);
                        }
                    }
                }
            } else {
                this.f69111g0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            }
        }
        this.f69109e0.addView(this.f69111g0, 0);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: z */
    public final void mo77773z() {
        PanelView panelView;
        BasePlayerView basePlayerView;
        if (m77766s()) {
            return;
        }
        if (this.f69084C != 1 || this.f69096O == 100) {
            super.mo77773z();
            if (!AbstractC19080z.m77995e(this.f69039c, this.f69038b) || (panelView = this.f69225C0) == null) {
                return;
            }
            panelView.setVisibility(8);
            return;
        }
        C19221d c19221d = this.f69050n;
        if (c19221d == null || (basePlayerView = c19221d.f70819h) == null || basePlayerView.getParent() == null || !(c19221d.f70819h.getParent() instanceof ViewGroup)) {
            return;
        }
        BasePlayerView basePlayerView2 = this.f69050n.f70819h;
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -getMeasuredWidth(), 0.0f, 0.0f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.4f);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setFillAfter(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setDuration(300L);
        animationSet.setAnimationListener(new AnimationAnimationListenerC18695p2(this, basePlayerView2));
        basePlayerView2.startAnimation(animationSet);
        PanelView panelView2 = this.f69225C0;
        if (panelView2 == null || panelView2.getVisibility() != 0) {
            return;
        }
        this.f69225C0.startAnimation(animationSet);
    }

    public FullScreenATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, int i, int i2) {
        super(context, c18016a, abstractC18074c, str, i, i2);
        setId(AbstractC19247k.m78322a(getContext(), "myoffer_full_screen_view_id", "id"));
        this.f69228F0 = -1L;
        this.f69227E0 = false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final boolean mo77730a(String str, IOfferClickHandler iOfferClickHandler) {
        BasePlayerView basePlayerView;
        boolean z = false;
        if (m77766s()) {
            this.f69102U = true;
            C19221d c19221d = this.f69050n;
            if (c19221d != null && (basePlayerView = c19221d.f70819h) != null && (basePlayerView instanceof WebLandpagePlayerView) && ((WebLandpagePlayerView) basePlayerView).openInternalWebView(str, iOfferClickHandler)) {
                z = true;
            }
            if (z) {
                mo77722a(105);
                C18338t c18338t = this.f69122r0;
                if (c18338t != null) {
                    C19202e.m78157a().m78162a(new RunnableC18336r(c18338t));
                }
            }
        }
        return z;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public final void mo77755b(long j) {
        if (m77785K()) {
            CloseHeaderView closeHeaderView = this.f69224B0;
            if (closeHeaderView != null && closeHeaderView.getVisibility() == 0) {
                this.f69224B0.refresh(j);
            }
            CountDownCloseView countDownCloseView = this.f69223A0;
            if (countDownCloseView != null && countDownCloseView.getVisibility() == 0) {
                this.f69223A0.refresh(j);
            }
        } else {
            super.mo77755b(j);
        }
        long j2 = this.f69228F0;
        if (j2 < 0 || j < j2) {
            return;
        }
        LinearLayout linearLayout = this.f69230H0;
        if (linearLayout != null && linearLayout.getVisibility() != 0) {
            this.f69230H0.setVisibility(0);
        }
        TextView textView = this.f69231I0;
        if (textView == null || this.f69229G0 <= j - this.f69228F0) {
            return;
        }
        textView.setText(String.format(getContext().getString(AbstractC19247k.m78322a(getContext(), "myoffer_reward_tips", "string")), Integer.valueOf((((int) (this.f69229G0 - (j - this.f69228F0))) / 1000) + 1)));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: d */
    public final void mo77758d(int i) {
        if (m77785K()) {
            this.f69115k0.setVisibility(8);
            C19222e c19222e = this.f69121q0;
            if (c19222e != null) {
                c19222e.m78207a(8);
                return;
            }
            return;
        }
        super.mo77758d(i);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: a */
    public final void mo77752a(long j) {
        int i;
        if (this.f69084C == 1 && ((i = this.f69096O) == 1 || i == 101)) {
            return;
        }
        super.mo77752a(j);
    }
}

package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.content.Intent;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.anythink.core.basead.p106ui.web.WebProgressBarView;
import com.anythink.core.common.inner.mixad.p134e.C4725c;
import com.anythink.core.common.inner.p124b.C4690a;
import com.anythink.core.common.inner.p127e.AbstractC4704d;
import com.anythink.core.common.inner.p127e.C4705e;
import com.anythink.core.common.inner.p136ui.BaseEndCardView;
import com.anythink.core.common.inner.p136ui.component.C4785a;
import com.anythink.core.common.inner.p136ui.p142e.C4787a;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5202p;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseScreenATView extends BaseATView {
    public static final int FORMAT_INTERSTITIAL = 3;
    public static final int FORMAT_REWARD_VIDEO = 1;
    public static final String TAG = "BaseScreenATView";

    /* JADX INFO: renamed from: A */
    protected ViewGroup f14113A;

    /* JADX INFO: renamed from: B */
    protected MuteImageView f14114B;

    /* JADX INFO: renamed from: C */
    C4787a f14115C;

    /* JADX INFO: renamed from: D */
    protected C4785a f14116D;

    /* JADX INFO: renamed from: E */
    protected AbstractC4704d f14117E;

    /* JADX INFO: renamed from: F */
    protected boolean f14118F;

    /* JADX INFO: renamed from: G */
    protected int f14119G;

    /* JADX INFO: renamed from: H */
    protected int f14120H;

    /* JADX INFO: renamed from: I */
    protected int f14121I;

    /* JADX INFO: renamed from: J */
    protected int f14122J;

    /* JADX INFO: renamed from: K */
    private long f14123K;

    /* JADX INFO: renamed from: L */
    private long f14124L;

    /* JADX INFO: renamed from: M */
    private long f14125M;

    /* JADX INFO: renamed from: N */
    private CountDownView f14126N;

    /* JADX INFO: renamed from: O */
    private WebProgressBarView f14127O;

    /* JADX INFO: renamed from: a */
    protected int f14128a;

    /* JADX INFO: renamed from: b */
    protected int f14129b;

    /* JADX INFO: renamed from: c */
    protected int f14130c;

    /* JADX INFO: renamed from: d */
    protected int f14131d;
    public boolean hasClick;

    /* JADX INFO: renamed from: l */
    protected int f14132l;

    /* JADX INFO: renamed from: m */
    protected int f14133m;

    /* JADX INFO: renamed from: n */
    protected int f14134n;
    public int nativeTemplateRatio;

    /* JADX INFO: renamed from: o */
    protected boolean f14135o;

    /* JADX INFO: renamed from: p */
    protected int f14136p;

    /* JADX INFO: renamed from: q */
    protected long f14137q;

    /* JADX INFO: renamed from: r */
    protected int f14138r;
    public int ranDom;

    /* JADX INFO: renamed from: s */
    protected boolean f14139s;

    /* JADX INFO: renamed from: t */
    protected boolean f14140t;

    /* JADX INFO: renamed from: u */
    protected boolean f14141u;

    /* JADX INFO: renamed from: v */
    protected RelativeLayout f14142v;

    /* JADX INFO: renamed from: w */
    protected PanelView f14143w;

    /* JADX INFO: renamed from: x */
    protected BaseEndCardView f14144x;

    /* JADX INFO: renamed from: y */
    protected CloseImageView f14145y;

    /* JADX INFO: renamed from: z */
    protected CloseShadeView f14146z;

    /* JADX INFO: renamed from: B */
    private static void m11061B() {
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo11073a(int i);

    /* JADX INFO: renamed from: c */
    public void mo11077c() {
    }

    /* JADX INFO: renamed from: g */
    public abstract int mo11079g();

    /* JADX INFO: renamed from: h */
    public void mo11080h() {
    }

    public void handleFullScreenClick(ViewGroup viewGroup) {
    }

    /* JADX INFO: renamed from: i */
    public void mo11081i() {
    }

    /* JADX INFO: renamed from: j */
    public void mo11082j() {
    }

    /* JADX INFO: renamed from: k */
    public void mo11083k() {
    }

    /* JADX INFO: renamed from: l */
    public abstract void mo11084l();

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo11089q();

    /* JADX INFO: renamed from: r */
    public void mo11090r() {
    }

    public BaseScreenATView(Context context) {
        super(context);
        this.hasClick = false;
        this.nativeTemplateRatio = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BaseScreenATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, String str, int i, int i2) {
        super(context, c4682x, abstractC4681w, str);
        this.hasClick = false;
        this.nativeTemplateRatio = 1;
        this.f14128a = i;
        this.f14129b = i2;
        this.f14118F = false;
        this.ranDom = new Random().nextInt(100) + 1;
        this.f14123K = this.f14086f.f13661t.m10785o() > 0 ? this.f14086f.f13661t.m10785o() * 1000 : this.f14086f.f13661t.m10785o();
        long jM10789p = this.f14086f.f13661t.m10789p() > 0 ? this.f14086f.f13661t.m10789p() * 1000 : this.f14086f.f13661t.m10789p();
        this.f14124L = jM10789p;
        if (jM10789p > 0) {
            long j = this.f14123K;
            if (j >= 0) {
                this.f14125M = j + jM10789p;
            } else {
                this.f14125M = jM10789p;
            }
        }
        this.f14134n = this.f14086f.f13661t.m10801s() * 1000;
        this.f14138r = this.f14086f.f13661t.m10684a();
        this.f14141u = this.f14086f.f13661t.m10797r() == 0;
        C4682x c4682x2 = this.f14086f;
        int i3 = c4682x2.f13651j;
        if (i3 == 34 || i3 == 58 || i3 == 2 || i3 == 39) {
            this.f14138r = -1;
        }
        AbstractC4683y abstractC4683y = c4682x2.f13661t;
        if (abstractC4683y instanceof C4725c) {
            this.nativeTemplateRatio = ((C4725c) abstractC4683y).m11009ai();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0052  */
    /* JADX INFO: renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11069y() {
        this.f14123K = this.f14086f.f13661t.m10785o() > 0 ? this.f14086f.f13661t.m10785o() * 1000 : this.f14086f.f13661t.m10785o();
        long jM10789p = this.f14086f.f13661t.m10789p() > 0 ? this.f14086f.f13661t.m10789p() * 1000 : this.f14086f.f13661t.m10789p();
        this.f14124L = jM10789p;
        if (jM10789p > 0) {
            long j = this.f14123K;
            if (j >= 0) {
                this.f14125M = j + jM10789p;
            } else {
                this.f14125M = jM10789p;
            }
        }
        this.f14134n = this.f14086f.f13661t.m10801s() * 1000;
        this.f14138r = this.f14086f.f13661t.m10684a();
        this.f14141u = this.f14086f.f13661t.m10797r() == 0;
        C4682x c4682x = this.f14086f;
        int i = c4682x.f13651j;
        if (i == 34 || i == 58 || i == 2 || i == 39) {
            this.f14138r = -1;
        }
        AbstractC4683y abstractC4683y = c4682x.f13661t;
        if (abstractC4683y instanceof C4725c) {
            this.nativeTemplateRatio = ((C4725c) abstractC4683y).m11009ai();
        }
    }

    public void setListener(AbstractC4704d abstractC4704d) {
        this.f14117E = abstractC4704d;
    }

    public boolean isShowEndCard() {
        return this.f14139s;
    }

    public void setIsShowEndCard(boolean z) {
        this.f14139s = z;
    }

    public boolean hasReward() {
        return this.f14140t;
    }

    public void setHasReward(boolean z) {
        this.f14140t = z;
    }

    public boolean isVideoMute() {
        return this.f14141u;
    }

    public void setVideoMute(boolean z) {
        this.f14141u = z;
    }

    public long getShowBannerTime() {
        return this.f14123K;
    }

    public void setShowBannerTime(long j) {
        this.f14123K = j;
    }

    public long getHideBannerTime() {
        return this.f14125M;
    }

    public void setHideBannerTime(long j) {
        this.f14125M = j;
    }

    public void init() {
        mo11074b();
    }

    /* JADX INFO: renamed from: b */
    public void mo11074b() {
        this.f14142v = (RelativeLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_rl_root", "id"));
        this.f14145y = (CloseImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_btn_close_id", "id"));
        this.f14146z = (CloseShadeView) findViewById(C5202p.m14641a(getContext(), "myoffer_btn_close_shade_id", "id"));
        this.f14143w = (PanelView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_view_id", "id"));
        this.f14126N = (CountDownView) findViewById(C5202p.m14641a(getContext(), "myoffer_count_down_view_id", "id"));
        this.f14114B = (MuteImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_btn_mute_id", "id"));
        this.f14113A = (ViewGroup) findViewById(C5202p.m14641a(getContext(), "myoffer_feedback_ll_id", "id"));
        WebProgressBarView webProgressBarView = (WebProgressBarView) findViewById(C5202p.m14641a(getContext(), "myoffer_player_view_progress_bar_id", "id"));
        this.f14127O = webProgressBarView;
        this.f14116D = new C4785a(this.f14086f.f13661t, this.f14126N, webProgressBarView);
        C4787a c4787a = new C4787a(this.f14087g, this.f14086f);
        this.f14115C = c4787a;
        c4787a.m11221b(this);
        m11075b(4);
        mo11083k();
        CloseImageView closeImageView = this.f14145y;
        if (closeImageView != null) {
            closeImageView.setVisibility(8);
            this.f14145y.setOnClickListener(new ViewOnClickListenerC47392());
        }
        mo11081i();
        mo11082j();
        this.f14135o = mo11073a(this.f14136p);
    }

    /* JADX INFO: renamed from: z */
    private void m11070z() {
        C4787a c4787a = new C4787a(this.f14087g, this.f14086f);
        this.f14115C = c4787a;
        c4787a.m11221b(this);
    }

    /* JADX INFO: renamed from: A */
    private void m11060A() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.f14130c = i;
        int i2 = displayMetrics.heightPixels;
        this.f14131d = i2;
        this.f14119G = i;
        this.f14120H = i2;
    }

    /* JADX INFO: renamed from: f */
    public void mo11078f() {
        this.f14139s = true;
        this.f14136p = mo11079g();
        EndCardView endCardView = new EndCardView(getContext(), this.f14087g, this.f14086f);
        endCardView.setSize(this.f14130c, this.f14131d);
        endCardView.init(false, false, new C47381());
        this.f14144x = endCardView;
        mo11089q();
        endCardView.load();
        if (mo11073a(this.f14136p)) {
            m11087o();
        }
        mo11090r();
    }

    /* JADX INFO: renamed from: C */
    private void m11062C() {
        this.f14136p = mo11079g();
        EndCardView endCardView = new EndCardView(getContext(), this.f14087g, this.f14086f);
        endCardView.setSize(this.f14130c, this.f14131d);
        endCardView.init(false, false, new C47381());
        this.f14144x = endCardView;
        mo11089q();
        endCardView.load();
        if (mo11073a(this.f14136p)) {
            m11087o();
        }
        mo11090r();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseScreenATView$1 */
    public class C47381 implements BaseEndCardView.InterfaceC4734a {
        @Override // com.anythink.core.common.inner.p136ui.BaseEndCardView.InterfaceC4734a
        /* JADX INFO: renamed from: a */
        public final void mo11055a() {
        }

        @Override // com.anythink.core.common.inner.p136ui.BaseEndCardView.InterfaceC4734a
        /* JADX INFO: renamed from: b */
        public final void mo11056b() {
        }

        public C47381() {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11072a(C4690a c4690a) {
        AbstractC4704d abstractC4704d = this.f14117E;
        if (abstractC4704d != null) {
            abstractC4704d.mo10898a(c4690a);
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: e */
    public final void mo11050e() {
        AbstractC4704d abstractC4704d = this.f14117E;
        if (abstractC4704d != null) {
            abstractC4704d.mo10899a(new C4705e());
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11047a(C4705e c4705e) {
        AbstractC4704d abstractC4704d = this.f14117E;
        if (abstractC4704d != null) {
            abstractC4704d.mo10902b(c4705e);
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11048a(boolean z) {
        AbstractC4704d abstractC4704d = this.f14117E;
        if (abstractC4704d != null) {
            abstractC4704d.mo10900a(z);
        }
    }

    /* JADX INFO: renamed from: D */
    private void m11063D() {
        destroy();
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    public void destroy() {
        super.destroy();
        this.f14117E = null;
    }

    /* JADX INFO: renamed from: E */
    private void m11064E() {
        m11075b(4);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseScreenATView$2 */
    public class ViewOnClickListenerC47392 implements View.OnClickListener {
        public ViewOnClickListenerC47392() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            BaseScreenATView.this.mo11084l();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m11085m() {
        AbstractC4704d abstractC4704d = this.f14117E;
        if (abstractC4704d != null) {
            abstractC4704d.mo10904d();
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo11086n() {
        m11075b(0);
        MuteImageView muteImageView = this.f14114B;
        if (muteImageView == null || muteImageView.getVisibility() == 0) {
            return;
        }
        this.f14114B.setVisibility(0);
    }

    /* JADX INFO: renamed from: G */
    private void m11066G() {
        MuteImageView muteImageView = this.f14114B;
        if (muteImageView == null || muteImageView.getVisibility() == 0) {
            return;
        }
        this.f14114B.setVisibility(0);
    }

    /* JADX INFO: renamed from: b */
    public final void m11075b(int i) {
        C4785a c4785a = this.f14116D;
        if (c4785a != null) {
            c4785a.m11206a(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11071a(long j) {
        C4785a c4785a = this.f14116D;
        if (c4785a != null) {
            c4785a.m11208b(j);
        }
    }

    /* JADX INFO: renamed from: H */
    private void m11067H() {
        C4785a c4785a = this.f14116D;
        if (c4785a != null) {
            c4785a.m11205a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m11076b(long j) {
        C4785a c4785a = this.f14116D;
        if (c4785a != null) {
            c4785a.m11207a(j);
        }
    }

    /* JADX INFO: renamed from: s */
    public final CloseImageView m11091s() {
        return this.f14145y;
    }

    /* JADX INFO: renamed from: t */
    public final PanelView m11092t() {
        return this.f14143w;
    }

    /* JADX INFO: renamed from: I */
    private void m11068I() {
        if (1 == this.f14128a) {
            mo11088p();
            if (this.f14140t) {
                return;
            }
            this.f14140t = true;
            AbstractC4704d abstractC4704d = this.f14117E;
            if (abstractC4704d != null) {
                abstractC4704d.mo10903c();
            }
        }
    }

    /* JADX INFO: renamed from: u */
    public final boolean m11093u() {
        C4682x c4682x = this.f14086f;
        return c4682x != null && c4682x.f13651j == 59;
    }

    /* JADX INFO: renamed from: v */
    public final boolean m11094v() {
        C4682x c4682x = this.f14086f;
        return c4682x != null && c4682x.f13651j == 2;
    }

    /* JADX INFO: renamed from: w */
    public final boolean m11095w() {
        C4682x c4682x = this.f14086f;
        return c4682x != null && c4682x.f13651j == 39;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m11096x() {
        AbstractC4683y abstractC4683y;
        C4682x c4682x = this.f14086f;
        return (c4682x == null || (abstractC4683y = c4682x.f13661t) == null || abstractC4683y.m10793q() == 0) ? false : true;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: d */
    public void mo11049d() {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int i = displayMetrics.widthPixels;
        this.f14130c = i;
        int i2 = displayMetrics.heightPixels;
        this.f14131d = i2;
        this.f14119G = i;
        this.f14120H = i2;
        mo11080h();
    }

    /* JADX INFO: renamed from: F */
    private void m11065F() {
        CloseImageView closeImageView = this.f14145y;
        if (closeImageView != null) {
            closeImageView.setVisibility(8);
            this.f14145y.setOnClickListener(new ViewOnClickListenerC47392());
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m11087o() {
        PanelView panelView = this.f14143w;
        if (panelView != null) {
            if (panelView.getVisibility() != 0) {
                panelView.setVisibility(0);
            }
            if (panelView.getCTAButton() == null || panelView.getCTAButton().getVisibility() != 0) {
                return;
            }
            ScanningAnimButton scanningAnimButton = this.f14091k;
            if (scanningAnimButton == null || !scanningAnimButton.equals(panelView.getCTAButton())) {
                this.f14091k = (ScanningAnimButton) panelView.getCTAButton();
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo11088p() {
        CloseImageView closeImageView = this.f14145y;
        if (closeImageView == null || closeImageView.getVisibility() == 0) {
            return;
        }
        this.f14145y.setVisibility(0);
    }
}

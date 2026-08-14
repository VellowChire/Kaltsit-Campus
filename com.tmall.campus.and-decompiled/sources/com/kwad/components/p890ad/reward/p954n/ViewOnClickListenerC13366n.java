package com.kwad.components.p890ad.reward.p954n;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kwad.components.core.p1037t.C13970m;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.p890ad.p907e.C13101b;
import com.kwad.components.p890ad.reward.widget.KSCouponLabelTextView;
import com.kwad.components.p890ad.widget.KsPriceView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.n */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13366n extends AbstractC13356d implements View.OnClickListener {

    /* JADX INFO: renamed from: Ds */
    private TextView f57083Ds;

    /* JADX INFO: renamed from: Ej */
    private ViewGroup f57084Ej;

    /* JADX INFO: renamed from: Ep */
    private LinearLayout f57085Ep;

    /* JADX INFO: renamed from: Eq */
    private KsPriceView f57086Eq;

    /* JADX INFO: renamed from: Er */
    private TextView f57087Er;

    /* JADX INFO: renamed from: Es */
    private View f57088Es;

    /* JADX INFO: renamed from: Et */
    private KSCornerImageView f57089Et;

    /* JADX INFO: renamed from: Eu */
    private InterfaceC13354b f57090Eu;

    /* JADX INFO: renamed from: Ev */
    private a f57091Ev;

    /* JADX INFO: renamed from: eC */
    private KSCornerImageView f57092eC;
    private ViewGroup mRootContainer;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.n.n$a */
    public interface a {
        /* JADX INFO: renamed from: iQ */
        void mo61487iQ();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ View m61482a(ViewOnClickListenerC13366n viewOnClickListenerC13366n, Context context, CouponInfo couponInfo, ViewGroup viewGroup) {
        return m61481a(context, couponInfo, viewGroup);
    }

    public ViewOnClickListenerC13366n(ViewGroup viewGroup, InterfaceC13354b interfaceC13354b) {
        this.mRootContainer = viewGroup;
        this.f57090Eu = interfaceC13354b;
        initView();
    }

    /* JADX INFO: renamed from: a */
    public final void m61486a(a aVar) {
        this.f57091Ev = aVar;
    }

    private void initView() {
        this.f57084Ej = (ViewGroup) this.mRootContainer.findViewById(C14385R.id.ksad_reward_order_root);
        this.f57092eC = (KSCornerImageView) this.mRootContainer.findViewById(C14385R.id.ksad_reward_order_icon);
        this.f57083Ds = (TextView) this.mRootContainer.findViewById(C14385R.id.ksad_reward_order_title);
        this.f57085Ep = (LinearLayout) this.mRootContainer.findViewById(C14385R.id.ksad_reward_order_coupon_list);
        this.f57086Eq = (KsPriceView) this.mRootContainer.findViewById(C14385R.id.ksad_reward_order_price);
        this.f57087Er = (TextView) this.mRootContainer.findViewById(C14385R.id.ksad_reward_order_btn_buy);
        this.f57088Es = this.mRootContainer.findViewById(C14385R.id.ksad_reward_order_text_area);
        this.f57089Et = (KSCornerImageView) this.mRootContainer.findViewById(C14385R.id.ksad_reward_order_kwai_logo);
        this.f57087Er.setText(C13101b.m59527aI());
        this.f57087Er.setOnClickListener(this);
        this.f57092eC.setOnClickListener(this);
        this.f57088Es.setOnClickListener(this);
        Context context = this.mRootContainer.getContext();
        if (C15564as.m71004VM()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.mRootContainer.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_follow_card_width_horizontal);
            this.mRootContainer.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        super.mo60932a(c13370r);
        m61484a(C15132a.m68963dc(C15136e.m69168eO(c13370r.getAdTemplate())), c13370r.getAdTemplate());
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ib */
    public final ViewGroup mo60933ib() {
        return this.f57084Ej;
    }

    /* JADX INFO: renamed from: a */
    private void m61484a(final AdProductInfo adProductInfo, AdTemplate adTemplate) {
        KSImageLoader.loadImage(this.f57092eC, adProductInfo.getIcon(), adTemplate);
        this.f57083Ds.setText(adProductInfo.getName());
        if (adProductInfo.isCouponListEmpty()) {
            this.f57085Ep.setVisibility(8);
            this.f57091Ev.mo61487iQ();
        } else {
            this.f57085Ep.setVisibility(0);
            this.f57085Ep.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.n.n.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    for (CouponInfo couponInfo : adProductInfo.getCouponList()) {
                        ViewOnClickListenerC13366n viewOnClickListenerC13366n = ViewOnClickListenerC13366n.this;
                        View viewM61482a = ViewOnClickListenerC13366n.m61482a(viewOnClickListenerC13366n, viewOnClickListenerC13366n.f57085Ep.getContext(), couponInfo, ViewOnClickListenerC13366n.this.f57085Ep);
                        ViewGroup.LayoutParams layoutParams = viewM61482a.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-2, -1);
                        } else {
                            layoutParams.width = -2;
                            layoutParams.height = -1;
                        }
                        ViewOnClickListenerC13366n.this.f57085Ep.addView(viewM61482a, layoutParams);
                        C13970m.m64723a(new C14209e(), ViewOnClickListenerC13366n.this.f57085Ep);
                    }
                    if (ViewOnClickListenerC13366n.this.f57091Ev != null) {
                        if (ViewOnClickListenerC13366n.this.f57085Ep.getChildCount() > 0) {
                            ViewOnClickListenerC13366n.this.f57085Ep.getChildAt(0).post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.n.n.1.1
                                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                                public final void doTask() {
                                    ViewOnClickListenerC13366n.this.f57091Ev.mo61487iQ();
                                }
                            });
                        } else {
                            ViewOnClickListenerC13366n.this.f57091Ev.mo61487iQ();
                        }
                    }
                }
            });
        }
        this.f57086Eq.m62941h(adProductInfo.getPrice(), adProductInfo.getOriginPrice());
        String strM59528aJ = C13101b.m59528aJ();
        if (C15592br.isNullString(strM59528aJ)) {
            return;
        }
        KSImageLoader.loadImage(this.f57089Et, strM59528aJ, adTemplate);
    }

    /* JADX INFO: renamed from: a */
    private static View m61481a(Context context, CouponInfo couponInfo, ViewGroup viewGroup) {
        KSCouponLabelTextView kSCouponLabelTextView = (KSCouponLabelTextView) C15668m.m71590a(context, C14385R.layout.ksad_reward_order_card_coupon, viewGroup, false);
        kSCouponLabelTextView.setText(couponInfo.getDisplayName());
        return kSCouponLabelTextView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.f57090Eu == null) {
            return;
        }
        if (view.equals(this.f57087Er)) {
            this.f57090Eu.mo61391if();
        } else if (view.equals(this.f57092eC)) {
            this.f57090Eu.mo61392jE();
        } else if (view.equals(this.f57088Es)) {
            this.f57090Eu.mo61393jF();
        }
    }
}

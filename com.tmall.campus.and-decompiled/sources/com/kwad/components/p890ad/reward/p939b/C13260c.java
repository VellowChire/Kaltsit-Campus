package com.kwad.components.p890ad.reward.p939b;

import android.view.ViewGroup;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p939b.DialogFragmentC13259b;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13260c extends C13385b implements DialogFragmentC13259b.a {
    private AdTemplate mAdTemplate;

    /* JADX INFO: renamed from: qI */
    private boolean f56542qI = false;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m60945a(C13260c c13260c, boolean z) {
        c13260c.f56542qI = true;
        return true;
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.mAdTemplate = this.f57143uj.mAdTemplate;
    }

    /* JADX INFO: renamed from: m */
    private static boolean m60946m(AdInfo adInfo) {
        AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(adInfo);
        return (!C13256b.m60911j(adInfo) || adProductInfoM68963dc == null || adProductInfoM68963dc.isCouponListEmpty()) ? false : true;
    }

    @Override // com.kwad.components.p890ad.reward.p939b.DialogFragmentC13259b.a
    /* JADX INFO: renamed from: if */
    public final void mo60943if() {
        this.f57143uj.m61046a(1, getContext(), 29, 1);
    }

    public final void showDialog() {
        C14994c.m68247d("RewardCouponDialogPresenter", "onBind hasShown : " + this.f56542qI);
        if (this.f56542qI) {
            return;
        }
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        ViewGroup viewGroup = (ViewGroup) this.f57143uj.mRootContainer.findViewById(C14385R.id.ksad_reward_order_coupon_list);
        if (viewGroup == null) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        ViewGroup childAt = viewGroup;
        if (childCount > 0) {
            childAt = viewGroup.getChildAt(0);
        }
        final int[] iArrM66632L = C14445a.m66632L(childAt);
        if (!m60946m(adInfoM69168eO) || iArrM66632L == null) {
            return;
        }
        childAt.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.b.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14994c.m68247d("RewardCouponDialogPresenter", "targetView x: " + iArrM66632L[0] + ", y: " + iArrM66632L[1]);
                DialogFragmentC13259b.m60941a(C13260c.this.getActivity(), C13260c.this.mAdTemplate, C13260c.this, iArrM66632L);
                C13260c.m60945a(C13260c.this, true);
            }
        });
    }
}

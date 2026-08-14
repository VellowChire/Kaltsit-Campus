package com.byazt.p758wy;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p797yu.TTRatingBar2;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2245})
public class DynamicStarView extends DynamicBaseWidgetImp {

    /* JADX INFO: renamed from: vf */
    public int f48305vf;

    public DynamicStarView(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48305vf = 0;
        TTRatingBar2 tTRatingBar2 = new TTRatingBar2(context, null);
        this.f48222lg = tTRatingBar2;
        tTRatingBar2.setTag(Integer.valueOf(getClickArea()));
        addView(this.f48222lg, getWidgetLayoutParams());
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int iM54956vf = (int) ((C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27148i()) * 5.0f) + C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27176t() + C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27136dt())));
        if (this.f48223mj > iM54956vf && 4 == this.f48221l.m27190y()) {
            this.f48305vf = (this.f48223mj - iM54956vf) / 2;
        }
        this.f48223mj = iM54956vf;
        return new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: i */
    public void mo51686i() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
        layoutParams.topMargin = this.f48215fo;
        int i = this.f48216g + this.f48305vf;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        DynamicRootView dynamicRootView;
        super.mo51708y();
        double dM27152ju = this.f48221l.m27152ju();
        if (C8046dt.m36050vf() && (dM27152ju < 0.0d || dM27152ju > 5.0d || ((dynamicRootView = this.f48217h) != null && dynamicRootView.getRenderRequest() != null && this.f48217h.getRenderRequest().m52003l() != 4))) {
            this.f48222lg.setVisibility(8);
            return true;
        }
        double d = (dM27152ju < 0.0d || dM27152ju > 5.0d) ? 5.0d : dM27152ju;
        this.f48222lg.setVisibility(0);
        ((TTRatingBar2) this.f48222lg).m53707vf(d, this.f48221l.m27160mj(), (int) this.f48221l.m27148i(), ((int) C11201y.m54956vf(this.f48231z, this.f48221l.m27124a())) + ((int) C11201y.m54956vf(this.f48231z, this.f48221l.m27182vf())) + ((int) C11201y.m54956vf(this.f48231z, this.f48221l.m27148i())));
        return true;
    }
}

package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p454ja.InterfaceC8492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11197mj;
import com.byazt.p823zt.C11201y;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1343})
public class DynamicTimeOuterContainerWidgetImp extends DynamicBaseWidgetImp implements InterfaceC8492t {

    /* JADX INFO: renamed from: a */
    public boolean f48311a;

    /* JADX INFO: renamed from: c */
    public int f48312c;

    /* JADX INFO: renamed from: cp */
    public boolean f48313cp;

    /* JADX INFO: renamed from: ot */
    public int f48314ot;

    /* JADX INFO: renamed from: vf */
    public int f48315vf;

    public DynamicTimeOuterContainerWidgetImp(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48314ot = 0;
        setTag(Integer.valueOf(getClickArea()));
        m51731g();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().m52012td()) {
            return;
        }
        View view = this.f48222lg;
        if (view != null) {
            view.setVisibility(8);
        }
        setVisibility(8);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: i */
    public void mo51686i() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (this.f48311a) {
            layoutParams.leftMargin = this.f48216g;
        } else {
            layoutParams.leftMargin = this.f48216g + this.f48314ot;
        }
        if (this.f48313cp && this.f48221l != null) {
            layoutParams.leftMargin = ((this.f48216g + this.f48314ot) - ((int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27176t()))) - ((int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27136dt()));
        }
        if (C8046dt.m36050vf()) {
            layoutParams.topMargin = this.f48215fo - ((int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27124a()));
        } else {
            layoutParams.topMargin = this.f48215fo;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        if (C11197mj.m54936a(this.f48217h.getRenderRequest().m52016w())) {
            return true;
        }
        super.mo51708y();
        setPadding((int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27176t()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27124a()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27136dt()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27182vf()));
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f48313cp && this.f48221l != null) {
            setMeasuredDimension(this.f48312c + ((int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27176t())) + ((int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27136dt())), this.f48230y);
        } else if (this.f48311a) {
            setMeasuredDimension(this.f48223mj, this.f48230y);
        } else {
            setMeasuredDimension(this.f48315vf, this.f48230y);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m51731g() {
        List<C7047y> listM27490z = this.f48220ju.m27490z();
        if (listM27490z == null || listM27490z.size() <= 0) {
            return;
        }
        Iterator<C7047y> it = listM27490z.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C7047y next = it.next();
            if (TextUtils.equals("skip-with-time-skip-btn", next.m27459fo().getType())) {
                int iM54956vf = (int) C11201y.m54956vf(this.f48231z, next.m27489y() + (C8046dt.m36050vf() ? next.m27465ju() : 0));
                this.f48312c = iM54956vf;
                this.f48315vf = this.f48223mj - iM54956vf;
            }
        }
        this.f48314ot = this.f48223mj - this.f48315vf;
    }

    @Override // com.byazt.p454ja.InterfaceC8492t
    /* JADX INFO: renamed from: vf */
    public void mo38847vf(CharSequence charSequence, boolean z, int i, boolean z2) {
        if (z2 && this.f48313cp != z2) {
            this.f48313cp = z2;
            mo51686i();
            return;
        }
        if (z && this.f48311a != z) {
            this.f48311a = z;
            mo51686i();
        }
        this.f48311a = z;
    }
}

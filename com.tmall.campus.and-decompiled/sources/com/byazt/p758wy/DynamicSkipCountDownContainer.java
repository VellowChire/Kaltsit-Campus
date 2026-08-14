package com.byazt.p758wy;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p454ja.InterfaceC8492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2519})
public class DynamicSkipCountDownContainer extends DynamicBaseWidgetImp implements InterfaceC8492t {

    /* JADX INFO: renamed from: a */
    public int f48302a;

    /* JADX INFO: renamed from: c */
    public int f48303c;

    /* JADX INFO: renamed from: vf */
    public int f48304vf;

    public DynamicSkipCountDownContainer(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        setTag(Integer.valueOf(getClickArea()));
        dynamicRootView.setTimeOutListener(this);
        m51726g();
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        setBackground(getBackgroundDrawable());
        setPadding((int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27176t()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27124a()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27136dt()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27182vf()));
        return true;
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: i */
    public void mo51686i() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        int i = this.f48216g;
        layoutParams.leftMargin = i;
        layoutParams.topMargin = this.f48215fo;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f48303c == 0) {
            setMeasuredDimension(this.f48302a, this.f48230y);
        } else {
            setMeasuredDimension(this.f48304vf, this.f48230y);
        }
    }

    @Override // com.byazt.p454ja.InterfaceC8492t
    /* JADX INFO: renamed from: vf */
    public void mo38847vf(CharSequence charSequence, boolean z, int i, boolean z2) {
        this.f48303c = i;
    }

    /* JADX INFO: renamed from: g */
    private void m51726g() {
        List<C7047y> listM27490z = this.f48220ju.m27490z();
        if (listM27490z == null || listM27490z.size() <= 0) {
            return;
        }
        for (C7047y c7047y : listM27490z) {
            if (c7047y.m27459fo().m27116vf() == 21) {
                this.f48304vf = (int) (this.f48223mj - C11201y.m54956vf(this.f48231z, c7047y.m27489y()));
            }
            if (c7047y.m27459fo().m27116vf() == 20) {
                this.f48302a = (int) (this.f48223mj - C11201y.m54956vf(this.f48231z, c7047y.m27489y()));
            }
        }
    }
}

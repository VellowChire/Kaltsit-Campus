package com.byazt.p758wy;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p797yu.DislikeView;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2023})
public class DynamicDislike extends DynamicBaseWidgetImp {
    public DynamicDislike(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        if (C8046dt.m36050vf()) {
            this.f48222lg = new ImageView(context);
        } else {
            this.f48222lg = new DislikeView(context);
        }
        this.f48222lg.setTag(3);
        addView(this.f48222lg, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.f48222lg);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        int iM54956vf = (int) C11201y.m54956vf(this.f48231z, this.f48221l.m27131cz());
        View view = this.f48222lg;
        if (!(view instanceof DislikeView)) {
            return true;
        }
        ((DislikeView) view).setRadius((int) C11201y.m54956vf(this.f48231z, this.f48221l.m27156lg()));
        ((DislikeView) this.f48222lg).setStrokeWidth(iM54956vf);
        ((DislikeView) this.f48222lg).setStrokeColor(this.f48221l.m27172qa());
        ((DislikeView) this.f48222lg).setBgColor(this.f48221l.m27193yz());
        ((DislikeView) this.f48222lg).setDislikeColor(this.f48221l.m27160mj());
        ((DislikeView) this.f48222lg).setDislikeWidth((int) C11201y.m54956vf(this.f48231z, 1.0f));
        return true;
    }
}

package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 863})
public class DynamicDislikeFeedBack extends DynamicBaseWidgetImp {
    public DynamicDislikeFeedBack(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        if (C8046dt.m36050vf()) {
            ImageView imageView = new ImageView(context);
            this.f48222lg = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.f48223mj = this.f48230y;
        } else {
            this.f48222lg = new TextView(context);
        }
        this.f48222lg.setTag(3);
        addView(this.f48222lg, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.f48222lg);
        if (dynamicRootView.getRenderRequest() != null) {
            if (dynamicRootView.getRenderRequest().m51997fo() && dynamicRootView.getRenderRequest().m52012td()) {
                return;
            }
            this.f48222lg.setVisibility(8);
            setVisibility(8);
        }
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        ((TextView) this.f48222lg).setText("反馈");
        this.f48222lg.setTextAlignment(this.f48221l.m27190y());
        ((TextView) this.f48222lg).setTextColor(this.f48221l.m27160mj());
        ((TextView) this.f48222lg).setTextSize(this.f48221l.m27148i());
        this.f48222lg.setBackground(getBackgroundDrawable());
        if (!this.f48221l.m27130cp()) {
            ((TextView) this.f48222lg).setMaxLines(1);
            ((TextView) this.f48222lg).setGravity(17);
            ((TextView) this.f48222lg).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int iM27169p = this.f48221l.m27169p();
            if (iM27169p > 0) {
                ((TextView) this.f48222lg).setLines(iM27169p);
                ((TextView) this.f48222lg).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.f48222lg.setPadding((int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27176t()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27124a()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27136dt()), (int) C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27182vf()));
        ((TextView) this.f48222lg).setGravity(17);
        return true;
    }
}

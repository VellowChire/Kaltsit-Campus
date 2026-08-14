package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p808ze.AnimationButton;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2138})
public class DynamicButton extends DynamicBaseWidgetImp {
    public DynamicButton(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        AnimationButton animationButton = new AnimationButton(context);
        this.f48222lg = animationButton;
        animationButton.setTag(Integer.valueOf(getClickArea()));
        addView(this.f48222lg, getWidgetLayoutParams());
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        if (C8046dt.m36050vf() && "fillButton".equals(this.f48220ju.m27459fo().getType())) {
            ((TextView) this.f48222lg).setEllipsize(TextUtils.TruncateAt.END);
            ((TextView) this.f48222lg).setMaxLines(1);
            FrameLayout.LayoutParams widgetLayoutParams = super.getWidgetLayoutParams();
            widgetLayoutParams.width -= this.f48221l.m27150jq() * 2;
            widgetLayoutParams.height -= this.f48221l.m27150jq() * 2;
            widgetLayoutParams.topMargin += this.f48221l.m27150jq();
            int iM27150jq = widgetLayoutParams.leftMargin + this.f48221l.m27150jq();
            widgetLayoutParams.leftMargin = iM27150jq;
            widgetLayoutParams.setMarginStart(iM27150jq);
            widgetLayoutParams.setMarginEnd(widgetLayoutParams.rightMargin);
            return widgetLayoutParams;
        }
        return super.getWidgetLayoutParams();
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        if (TextUtils.equals("download-progress-button", this.f48220ju.m27459fo().getType()) && TextUtils.isEmpty(this.f48221l.m27141fo())) {
            this.f48222lg.setVisibility(4);
            return true;
        }
        this.f48222lg.setTextAlignment(this.f48221l.m27190y());
        ((TextView) this.f48222lg).setText(this.f48221l.m27141fo());
        ((TextView) this.f48222lg).setTextColor(this.f48221l.m27160mj());
        ((TextView) this.f48222lg).setTextSize(this.f48221l.m27148i());
        ((TextView) this.f48222lg).setGravity(17);
        ((TextView) this.f48222lg).setIncludeFontPadding(false);
        if ("fillButton".equals(this.f48220ju.m27459fo().getType())) {
            this.f48222lg.setPadding(0, 0, 0, 0);
        } else {
            this.f48222lg.setPadding(this.f48221l.m27176t(), this.f48221l.m27124a(), this.f48221l.m27136dt(), this.f48221l.m27182vf());
        }
        return true;
    }
}

package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p454ja.InterfaceC8492t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p777xt.C10839z;
import com.byazt.p823zt.C11197mj;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2437})
public class DynamicTimeOuter extends DynamicButton implements InterfaceC8492t {

    /* JADX INFO: renamed from: a */
    public boolean f48308a;

    /* JADX INFO: renamed from: c */
    public boolean f48309c;

    /* JADX INFO: renamed from: vf */
    public boolean f48310vf;

    public DynamicTimeOuter(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        dynamicRootView.setTimeOutListener(this);
        if ("timedown".equals(c7047y.m27459fo().getType())) {
            dynamicRootView.setTimedown(this.f48230y);
        }
    }

    @Override // com.byazt.p758wy.DynamicButton, com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        if (C11197mj.m54936a(this.f48217h.getRenderRequest().m52016w())) {
            setVisibility(8);
        }
        if ("timedown".equals(this.f48220ju.m27459fo().getType())) {
            ((TextView) this.f48222lg).setText(String.valueOf((int) Double.parseDouble(this.f48221l.m27141fo())));
            return true;
        }
        ((TextView) this.f48222lg).setText(((int) Double.parseDouble(this.f48221l.m27141fo())) + "s");
        return true;
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: i */
    public void mo51686i() {
        if (TextUtils.equals("skip-with-countdowns-video-countdown", this.f48220ju.m27459fo().getType()) || TextUtils.equals("skip-with-time-countdown", this.f48220ju.m27459fo().getType())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
            layoutParams.gravity = 8388627;
            if (C8046dt.m36050vf()) {
                layoutParams.leftMargin = this.f48216g;
            }
            layoutParams.setMarginStart(layoutParams.leftMargin);
            layoutParams.setMarginEnd(layoutParams.rightMargin);
            setLayoutParams(layoutParams);
            return;
        }
        super.mo51686i();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.f48222lg).getText())) {
            setMeasuredDimension(0, this.f48230y);
        }
    }

    @Override // com.byazt.p454ja.InterfaceC8492t
    /* JADX INFO: renamed from: vf */
    public void mo38847vf(CharSequence charSequence, boolean z, int i, boolean z2) {
        String string = "";
        if (z2 || this.f48309c) {
            ((TextView) this.f48222lg).setText("");
            setVisibility(8);
            return;
        }
        try {
            if (Integer.parseInt((String) charSequence) <= 0) {
                setVisibility(8);
                return;
            }
        } catch (Exception unused) {
        }
        setVisibility(0);
        if (!z && this.f48217h.getRenderRequest().m52011t() && C11197mj.m54936a(this.f48217h.getRenderRequest().m52016w())) {
            ((TextView) this.f48222lg).setText(i + "s");
            this.f48310vf = true;
            return;
        }
        if (C8046dt.m36050vf() && !"open_ad".equals(this.f48217h.getRenderRequest().m52016w()) && this.f48217h.getRenderRequest().m52011t()) {
            this.f48309c = true;
            setVisibility(8);
            return;
        }
        if ("timedown".equals(this.f48220ju.m27459fo().getType())) {
            ((TextView) this.f48222lg).setText(charSequence);
            return;
        }
        ((TextView) this.f48222lg).setText(((Object) charSequence) + "s");
        this.f48308a = true;
        if (this.f48310vf) {
            CharSequence text = ((TextView) this.f48222lg).getText();
            if (text != null) {
                string = text.toString();
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (C10839z.m52968a(string, this.f48221l.m27148i(), true)[0] + C11201y.m54956vf(C8046dt.getContext(), this.f48221l.m27176t() + this.f48221l.m27136dt())), this.f48230y);
            layoutParams.gravity = 8388629;
            this.f48222lg.setLayoutParams(layoutParams);
            this.f48310vf = false;
            requestLayout();
        }
    }
}

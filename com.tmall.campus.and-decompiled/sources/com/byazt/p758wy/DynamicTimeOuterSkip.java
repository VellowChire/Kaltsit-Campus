package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p454ja.InterfaceC8492t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2420})
public class DynamicTimeOuterSkip extends DynamicButton implements InterfaceC8492t {

    /* JADX INFO: renamed from: vf */
    public boolean f48318vf;

    public DynamicTimeOuterSkip(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() != null) {
            this.f48318vf = dynamicRootView.getRenderRequest().m52004lg();
        }
    }

    @Override // com.byazt.p758wy.DynamicButton, com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        if (!TextUtils.equals(this.f48220ju.m27459fo().getType(), "skip-with-time-skip-btn")) {
            return true;
        }
        ((TextView) this.f48222lg).setText("");
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (TextUtils.isEmpty(((TextView) this.f48222lg).getText())) {
            setMeasuredDimension(0, this.f48230y);
        }
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: i */
    public void mo51686i() {
        if (TextUtils.equals("skip-with-time-skip-btn", this.f48220ju.m27459fo().getType())) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
            layoutParams.gravity = 8388629;
            setLayoutParams(layoutParams);
            this.f48222lg.setTextAlignment(1);
            ((TextView) this.f48222lg).setGravity(17);
        } else {
            super.mo51686i();
        }
        if (!"skip-with-time-skip-btn".equals(this.f48220ju.m27459fo().getType())) {
            this.f48222lg.setTextAlignment(1);
            ((TextView) this.f48222lg).setGravity(17);
        }
        setVisibility(8);
    }

    /* JADX INFO: renamed from: vf */
    private String m51732vf(boolean z) {
        String str = "跳过";
        if (!"skip-with-time-skip-btn".equals(this.f48220ju.m27459fo().getType())) {
            return "跳过";
        }
        if (C8046dt.m36050vf() && this.f48318vf) {
            str = "X";
        }
        return z ? str : "| ".concat(str);
    }

    @Override // com.byazt.p454ja.InterfaceC8492t
    /* JADX INFO: renamed from: vf */
    public void mo38847vf(CharSequence charSequence, boolean z, int i, boolean z2) {
        int i2 = 0;
        if (z) {
            ((TextView) this.f48222lg).setText(m51732vf(z2));
        } else {
            if (z2) {
                ((TextView) this.f48222lg).setText(m51732vf(z2));
            }
            if (!z2) {
                i2 = 8;
            }
        }
        setVisibility(i2);
    }
}

package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.RequiresApi;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SplashBottomShakeTextHintView extends ShakeTextHintView {
    public SplashBottomShakeTextHintView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.ShakeTextHintView, com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    /* JADX INFO: renamed from: a */
    public final void mo77777a() {
        super.mo77777a();
        setOrientation(1);
        setGravity(1);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.ShakeTextHintView
    public int getLayoutId() {
        return AbstractC19247k.m78322a(getContext(), "myoffer_shake_text_hint_splash_bottom", DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.ShakeTextHintView, com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    public void setShakeSetting(AbstractC18075d abstractC18075d, int i) {
        super.setShakeSetting(abstractC18075d, i);
        if (this.f69403m != null) {
            if (TextUtils.isEmpty(this.f69146i)) {
                this.f69403m.setText(AbstractC19080z.m77983a(getContext(), i));
            } else {
                this.f69403m.setText(this.f69146i);
            }
        }
    }

    public SplashBottomShakeTextHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SplashBottomShakeTextHintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public SplashBottomShakeTextHintView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}

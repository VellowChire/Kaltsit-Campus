package com.anythink.core.common.inner.mixad.shake;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.core.common.p145l.InterfaceC4821a;

/* JADX INFO: loaded from: classes2.dex */
public class MixNativeAdNetworkShakeView extends FrameLayout implements InterfaceC4821a {
    public MixNativeAdNetworkShakeView(Context context) {
        super(context);
    }

    public MixNativeAdNetworkShakeView(Context context, View view, int i, int i2) {
        super(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
        layoutParams.gravity = 17;
        addView(view, layoutParams);
    }
}

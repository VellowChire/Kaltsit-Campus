package com.anythink.core.common.inner.mixad.shake;

import android.content.Context;
import android.widget.FrameLayout;
import com.anythink.core.api.ATShakeViewListener;
import com.anythink.core.common.inner.p136ui.ShakeThumbView;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p145l.InterfaceC4821a;

/* JADX INFO: loaded from: classes2.dex */
public class MixNativeAdShakeView extends FrameLayout implements InterfaceC4821a {

    /* JADX INFO: renamed from: a */
    private AbstractC4683y f14040a;

    /* JADX INFO: renamed from: b */
    private int f14041b;

    /* JADX INFO: renamed from: c */
    private ATShakeViewListener f14042c;

    public MixNativeAdShakeView(Context context) {
        super(context);
    }

    public MixNativeAdShakeView(Context context, AbstractC4683y abstractC4683y, int i) {
        super(context);
        this.f14040a = abstractC4683y;
        this.f14041b = i;
    }

    public void initView(int i, int i2, ATShakeViewListener aTShakeViewListener) {
        this.f14042c = aTShakeViewListener;
        ShakeThumbView shakeThumbView = new ShakeThumbView(getContext());
        if (i <= 0) {
            i = -2;
        }
        if (i2 <= 0) {
            i2 = -2;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
        layoutParams.gravity = 17;
        shakeThumbView.setLayoutParams(layoutParams);
        addView(shakeThumbView);
        shakeThumbView.setShakeSetting(this.f14040a, this.f14041b != 1 ? 3 : 1);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ATShakeViewListener aTShakeViewListener = this.f14042c;
        if (aTShakeViewListener != null) {
            aTShakeViewListener.onDismiss();
        }
    }
}

package p007cj.mobile.p013jt.core.nativead;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p007cj.mobile.p013jt.core.p014ui.widget.C2625w;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class JuTuiNativeAdView extends FrameLayout {
    private C2625w dispatchFrameLayout;
    public boolean mIsInWindow;

    public JuTuiNativeAdView(@NonNull Context context) {
        super(context);
    }

    private void initDispatchLayout() {
        C2625w c2625w = new C2625w(getContext());
        this.dispatchFrameLayout = c2625w;
        c2625w.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsInWindow = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mIsInWindow = false;
    }

    public void renderAdView(View view) {
        if (this.dispatchFrameLayout == null) {
            initDispatchLayout();
        }
        if (this.dispatchFrameLayout.getParent() != null) {
            this.dispatchFrameLayout.removeAllViews();
            ((ViewGroup) this.dispatchFrameLayout.getParent()).removeView(this.dispatchFrameLayout);
        }
        this.dispatchFrameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        addView(this.dispatchFrameLayout);
    }

    public JuTuiNativeAdView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public JuTuiNativeAdView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

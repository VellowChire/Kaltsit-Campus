package com.kwad.sdk.lib.p1161ad.desigin;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Keep;
import com.kwad.sdk.lib.p1161ad.desigin.KSAppBarLayout;
import com.kwad.sdk.lib.p1161ad.desigin.KSCoordinatorLayout;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class CustomScrollingViewBehavior extends KSAppBarLayout.C15396d {
    public CustomScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.kwad.sdk.lib.p1161ad.desigin.KSAppBarLayout.C15396d, com.kwad.sdk.lib.p1161ad.desigin.KSHeaderScrollingViewBehavior
    @Keep
    public int getScrollRange(View view) {
        if (view instanceof KSAppBarLayout) {
            Object behavior = ((KSCoordinatorLayout.LayoutParams) view.getLayoutParams()).getBehavior();
            if (behavior instanceof CustomAppBarCustomAttrListener) {
                return ((KSAppBarLayout) view).getTotalScrollRange() - ((CustomAppBarCustomAttrListener) behavior).getExtraFixedSize();
            }
            return ((KSAppBarLayout) view).getTotalScrollRange();
        }
        return super.getScrollRange(view);
    }
}

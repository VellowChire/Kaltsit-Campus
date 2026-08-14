package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class StarLevelView extends ImageView {
    public StarLevelView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setState(boolean z) {
        if (z) {
            setImageResource(AbstractC19247k.m78322a(getContext(), "myoffer_splash_star", "drawable"));
        } else {
            setImageResource(AbstractC19247k.m78322a(getContext(), "myoffer_splash_star_gray", "drawable"));
        }
    }

    public StarLevelView(Context context) {
        this(context, null);
    }

    public StarLevelView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

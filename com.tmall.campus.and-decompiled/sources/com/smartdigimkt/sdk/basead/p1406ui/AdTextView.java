package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class AdTextView extends TextView {
    public AdTextView(Context context) {
        super(context);
        m77711a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m77711a(Context context) {
        setBackgroundResource(AbstractC19247k.m78322a(context, "myoffer_bg_banner_ad_choice", "drawable"));
        setTextColor(-1);
        setText(context.getResources().getString(AbstractC19247k.m78322a(context, "basead_ad_text", "string")));
        setTextSize(8.0f);
        setGravity(17);
        setPadding((int) ((context.getResources().getDisplayMetrics().density * 3.0f) + 0.5f), 0, (int) ((context.getResources().getDisplayMetrics().density * 3.0f) + 0.5f), 0);
    }

    public AdTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m77711a(context);
    }

    public AdTextView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m77711a(context);
    }
}

package com.smartdigimkt.sdk.basead.p1406ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1415u1.C19010j;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.core.common.res.image.RecycleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseMainAnimPlayerView extends BaseAnimPlayerView {
    public BaseMainAnimPlayerView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public void mo77806a(Context context) {
        RecycleImageView recycleImageView = new RecycleImageView(context);
        this.f69505x = recycleImageView;
        recycleImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.f69505x, -1, -1);
        this.f69506y = new WrapRoundImageView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.f69506y.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(this.f69506y, layoutParams);
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69504w), getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels, new C19010j(this, this.f69506y));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, List<Bitmap> list, C18491c c18491c) {
        super.init(abstractC18074c, c18016a, z, list, c18491c);
        mo77806a(getContext().getApplicationContext());
    }

    public BaseMainAnimPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BaseMainAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

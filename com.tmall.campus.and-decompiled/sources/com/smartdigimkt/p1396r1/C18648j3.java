package com.smartdigimkt.p1396r1;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.r1.j3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18648j3 {

    /* JADX INFO: renamed from: a */
    public final ViewGroup f68612a;

    /* JADX INFO: renamed from: b */
    public final ImageView f68613b;

    /* JADX INFO: renamed from: c */
    public int f68614c;

    public C18648j3(ViewGroup viewGroup) {
        this.f68612a = viewGroup;
        ImageView imageView = new ImageView(viewGroup.getContext());
        this.f68613b = imageView;
        imageView.setId(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_loading_id", "id"));
        imageView.setImageResource(AbstractC19247k.m78322a(viewGroup.getContext(), "myoffer_loading", "drawable"));
        this.f68614c = (int) TypedValue.applyDimension(1, 50.0f, viewGroup.getResources().getDisplayMetrics());
    }

    /* JADX INFO: renamed from: a */
    public final void m77569a() {
        ImageView imageView = this.f68613b;
        if (imageView != null) {
            this.f68612a.removeView(imageView);
        }
        this.f68612a.post(new RunnableC18624g3(this));
        this.f68613b.post(new RunnableC18632h3(this));
    }
}

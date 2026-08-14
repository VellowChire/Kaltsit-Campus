package com.smartdigimkt.sdk.basead.p1406ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.sdk.basead.p1406ui.GuideToClickView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class GuideToClickAnimPlayerView extends BaseAnimPlayerView {

    /* JADX INFO: renamed from: B */
    public GuideToClickView f69527B;

    public GuideToClickAnimPlayerView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77805a() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: b */
    public final void mo77807b() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: c */
    public final void mo77808c() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: d */
    public final void mo77809d() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, List<Bitmap> list, C18491c c18491c) {
        Bitmap bitmap;
        super.init(abstractC18074c, c18016a, z, list, c18491c);
        Context applicationContext = getContext().getApplicationContext();
        m77810a(getResources().getDisplayMetrics().widthPixels, getResources().getDisplayMetrics().heightPixels);
        GuideToClickView guideToClickView = new GuideToClickView(applicationContext);
        this.f69527B = guideToClickView;
        addView(guideToClickView, -1, -1);
        List list2 = this.f69503v;
        if (list2 == null || list2.size() <= 0 || (bitmap = (Bitmap) this.f69503v.get(0)) == null || bitmap.isRecycled()) {
            return;
        }
        this.f69527B.setFingerImageResource(bitmap);
    }

    public GuideToClickAnimPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public GuideToClickAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}

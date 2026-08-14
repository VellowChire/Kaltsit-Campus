package com.smartdigimkt.sdk.basead.p1406ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.redpacket.RedPacketAnimatorView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class RedPacketAnimPlayerView extends BaseMainAnimPlayerView {

    /* JADX INFO: renamed from: B */
    public List f69528B;

    /* JADX INFO: renamed from: C */
    public RedPacketAnimatorView f69529C;

    public RedPacketAnimPlayerView(Context context) {
        this(context, null);
    }

    private ViewGroup.LayoutParams getLayoutParamsByOrientation() {
        if (!AbstractC19247k.m78340f(getContext())) {
            return new ViewGroup.LayoutParams(-1, -1);
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(getContext().getResources().getDisplayMetrics().heightPixels, -1);
        layoutParams.addRule(13);
        return layoutParams;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseMainAnimPlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77806a(Context context) {
        super.mo77806a(context);
        RedPacketAnimatorView redPacketAnimatorView = new RedPacketAnimatorView(context);
        this.f69529C = redPacketAnimatorView;
        redPacketAnimatorView.setLayoutParams(getLayoutParamsByOrientation());
        this.f69529C.setBitmapResources(this.f69528B);
        addView(this.f69529C);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: b */
    public final void mo77807b() {
        RedPacketAnimatorView redPacketAnimatorView = this.f69529C;
        if (redPacketAnimatorView != null) {
            redPacketAnimatorView.release();
            this.f69529C = null;
        }
        List<Bitmap> list = this.f69528B;
        if (list != null) {
            for (Bitmap bitmap : list) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: c */
    public final void mo77808c() {
        RedPacketAnimatorView redPacketAnimatorView = this.f69529C;
        if (redPacketAnimatorView != null) {
            redPacketAnimatorView.start();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: d */
    public final void mo77809d() {
        RedPacketAnimatorView redPacketAnimatorView = this.f69529C;
        if (redPacketAnimatorView != null) {
            redPacketAnimatorView.stop();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseMainAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView, com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, List<Bitmap> list, C18491c c18491c) {
        this.f69528B = list;
        super.init(abstractC18074c, c18016a, z, list, c18491c);
    }

    public RedPacketAnimPlayerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RedPacketAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BaseAnimPlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77805a() {
        RedPacketAnimatorView redPacketAnimatorView = this.f69529C;
        if (redPacketAnimatorView != null) {
            redPacketAnimatorView.pause();
        }
    }
}

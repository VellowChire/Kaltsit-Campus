package com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1336h2.C18012d;
import com.smartdigimkt.p1336h2.C18014f;
import com.smartdigimkt.p1336h2.RunnableC18013e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class BubbleDropAnimView extends BaseAmbienceView {

    /* JADX INFO: renamed from: b */
    public BubbleDropChildView f69800b;

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f69801c;

    /* JADX INFO: renamed from: d */
    public Bitmap f69802d;

    /* JADX INFO: renamed from: e */
    public int f69803e;

    /* JADX INFO: renamed from: f */
    public boolean f69804f;

    /* JADX INFO: renamed from: g */
    public boolean f69805g;

    public BubbleDropAnimView(Context context) {
        super(context);
        this.f69804f = false;
        this.f69805g = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m77840a() {
        BubbleDropChildView bubbleDropChildView = this.f69800b;
        if (bubbleDropChildView == null) {
            return;
        }
        if (this.f69801c == null && !this.f69804f) {
            bubbleDropChildView.setVisibility(0);
            this.f69800b.initRedPacketList(this.f69802d);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69800b, "translationY", -r2, this.f69803e);
            this.f69801c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setRepeatCount(0);
            this.f69801c.setDuration(4000L);
            this.f69801c.setInterpolator(new LinearInterpolator());
            this.f69801c.addListener(new C18014f(this));
        }
        ObjectAnimator objectAnimator = this.f69801c;
        if (objectAnimator != null && !objectAnimator.isStarted() && !this.f69804f) {
            this.f69800b.setTranslationY(-this.f69803e);
            this.f69801c.start();
        }
        this.f69805g = false;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience.BaseAmbienceView
    public void initSetting(C18016a c18016a, InterfaceC17953e interfaceC17953e) {
        this.f69799a = interfaceC17953e;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0043  */
    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience.BaseAmbienceView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initView() {
        Bitmap bitmapM77462b;
        RelativeLayout.LayoutParams layoutParams;
        BubbleDropChildView bubbleDropChildView = new BubbleDropChildView(getContext());
        this.f69800b = bubbleDropChildView;
        bubbleDropChildView.initSetting(new C18012d(this));
        C18444d c18444dM77410a = C18444d.m77410a();
        Map map = c18444dM77410a.f68191g;
        if (map == null || map.isEmpty()) {
            bitmapM77462b = null;
        } else {
            String str = (String) c18444dM77410a.f68191g.get(C4522b.d.f10988b);
            if (!TextUtils.isEmpty(str)) {
                bitmapM77462b = AbstractC19048a0.m77961a().m77462b(new C18480o(3, str), 0, 0);
            }
        }
        this.f69802d = bitmapM77462b;
        if (bitmapM77462b == null || bitmapM77462b.isRecycled()) {
            release();
            return;
        }
        if (AbstractC19247k.m78340f(getContext())) {
            layoutParams = new RelativeLayout.LayoutParams(getContext().getResources().getDisplayMetrics().heightPixels, -1);
            layoutParams.addRule(13);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        addView(this.f69800b, layoutParams);
        this.f69800b.post(new RunnableC18013e(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience.BaseAmbienceView
    public void onPause() {
        ObjectAnimator objectAnimator = this.f69801c;
        if (objectAnimator != null) {
            objectAnimator.pause();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience.BaseAmbienceView
    public void onResume() {
        ObjectAnimator objectAnimator = this.f69801c;
        if (objectAnimator != null) {
            if (objectAnimator.isPaused()) {
                this.f69801c.resume();
            } else {
                m77840a();
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience.BaseAmbienceView
    public void release() {
        if (this.f69805g) {
            return;
        }
        BubbleDropChildView bubbleDropChildView = this.f69800b;
        if (bubbleDropChildView != null) {
            bubbleDropChildView.release();
        }
        BubbleDropChildView bubbleDropChildView2 = this.f69800b;
        if (bubbleDropChildView2 != null) {
            bubbleDropChildView2.setTranslationY(-this.f69803e);
        }
        ObjectAnimator objectAnimator = this.f69801c;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.f69801c.cancel();
            this.f69801c = null;
        }
        this.f69805g = true;
    }

    public BubbleDropAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69804f = false;
        this.f69805g = false;
    }

    public BubbleDropAnimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69804f = false;
        this.f69805g = false;
    }
}

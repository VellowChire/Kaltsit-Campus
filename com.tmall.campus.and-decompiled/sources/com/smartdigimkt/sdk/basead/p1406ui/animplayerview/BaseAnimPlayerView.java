package com.smartdigimkt.sdk.basead.p1406ui.animplayerview;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1415u1.C19006f;
import com.smartdigimkt.p1415u1.HandlerC19003c;
import com.smartdigimkt.p1415u1.InterfaceC19011k;
import com.smartdigimkt.p1415u1.RunnableC19004d;
import com.smartdigimkt.p1415u1.ViewOnClickListenerC19002b;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.core.common.res.image.RecycleImageView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseAnimPlayerView extends BasePlayerView {

    /* JADX INFO: renamed from: A */
    public boolean f69500A;

    /* JADX INFO: renamed from: t */
    public long f69501t;

    /* JADX INFO: renamed from: u */
    public long f69502u;

    /* JADX INFO: renamed from: v */
    public List f69503v;

    /* JADX INFO: renamed from: w */
    public String f69504w;

    /* JADX INFO: renamed from: x */
    public RecycleImageView f69505x;

    /* JADX INFO: renamed from: y */
    public WrapRoundImageView f69506y;

    /* JADX INFO: renamed from: z */
    public boolean f69507z;

    public BaseAnimPlayerView(Context context) {
        super(context);
        this.f69501t = 0L;
        this.f69502u = 0L;
        this.f69504w = "";
        this.f69507z = false;
        this.f69500A = false;
        this.f69521n = new HandlerC19003c(this, Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77805a();

    /* JADX INFO: renamed from: a */
    public final void m77810a(int i, int i2) {
        RecycleImageView recycleImageView = new RecycleImageView(getContext());
        this.f69505x = recycleImageView;
        recycleImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        addView(this.f69505x, -1, -1);
        this.f69506y = new WrapRoundImageView(getContext());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.f69506y.setScaleType(ImageView.ScaleType.FIT_CENTER);
        addView(this.f69506y, layoutParams);
        C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69504w), i, i2, new C19006f(this, i, i2));
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo77807b();

    /* JADX INFO: renamed from: c */
    public abstract void mo77808c();

    /* JADX INFO: renamed from: d */
    public abstract void mo77809d();

    /* JADX INFO: renamed from: e */
    public void mo77812e() {
        if (TextUtils.isEmpty(this.f69504w)) {
            C17633f c17633f = new C17633f(C4691b.f13857l, C4691b.f13832T);
            this.f69500A = true;
            super.mo77811a(c17633f);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public long getCurrentPosition() {
        return this.f69509b;
    }

    public int getMinAnimDuration() {
        return 0;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public long getVideoLength() {
        return this.f69508a;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public boolean hasVideo() {
        return this.f69523p != null;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void init(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, List<Bitmap> list, C18491c c18491c) {
        super.init(abstractC18074c, c18016a, z, list, c18491c);
        this.f69503v = list;
        this.f69504w = abstractC18074c.f66774f;
        long jMax = Math.max(this.f69524q.f66605r.f66902k0, getMinAnimDuration());
        this.f69508a = jMax;
        this.f69510c = Math.round(jMax * 0.25f);
        this.f69511d = Math.round(this.f69508a * 0.5f);
        this.f69512e = Math.round(this.f69508a * 0.75f);
        InterfaceC19011k interfaceC19011k = this.f69522o;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77558a(this.f69508a);
        }
        setOnClickListener(new ViewOnClickListenerC19002b(this));
        mo77812e();
        List list2 = this.f69503v;
        (list2 == null ? "null" : Integer.valueOf(list2.size())).toString();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public boolean isMute() {
        return this.f69516i;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public boolean isPlaying() {
        return this.f69507z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        release(5);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void pause() {
        if (this.f69507z) {
            this.f69501t = (SystemClock.elapsedRealtime() - this.f69502u) + this.f69501t;
        }
        this.f69507z = false;
        this.f69517j = false;
        this.f69520m = null;
        mo77805a();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void release(int i) {
        this.f69517j = false;
        this.f69520m = null;
        this.f69522o = null;
        HandlerC19003c handlerC19003c = this.f69521n;
        if (handlerC19003c != null) {
            handlerC19003c.removeCallbacksAndMessages(null);
        }
        mo77807b();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void setListener(InterfaceC19011k interfaceC19011k) {
        this.f69522o = interfaceC19011k;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void setMute(boolean z) {
        this.f69516i = z;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void start() {
        if (this.f69500A) {
            return;
        }
        this.f69507z = !this.f69519l;
        this.f69502u = SystemClock.elapsedRealtime();
        if (this.f69520m == null) {
            this.f69517j = true;
            Thread thread = new Thread(new RunnableC19004d(this));
            this.f69520m = thread;
            thread.setName("sdm_type_anim_player_progress");
            this.f69520m.start();
        }
        if (this.f69507z) {
            mo77808c();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    public void stop() {
        this.f69507z = false;
        this.f69517j = false;
        this.f69520m = null;
        InterfaceC19011k interfaceC19011k = this.f69522o;
        if (interfaceC19011k != null) {
            interfaceC19011k.mo77562c();
        }
        mo77809d();
        this.f69522o = null;
    }

    public BaseAnimPlayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69501t = 0L;
        this.f69502u = 0L;
        this.f69504w = "";
        this.f69507z = false;
        this.f69500A = false;
        this.f69521n = new HandlerC19003c(this, Looper.getMainLooper());
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView
    /* JADX INFO: renamed from: a */
    public final void mo77811a(C17633f c17633f) {
        this.f69500A = true;
        super.mo77811a(c17633f);
    }

    public BaseAnimPlayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69501t = 0L;
        this.f69502u = 0L;
        this.f69504w = "";
        this.f69507z = false;
        this.f69500A = false;
        this.f69521n = new HandlerC19003c(this, Looper.getMainLooper());
    }
}

package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1341i1.AbstractC18053r;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1396r1.RunnableC18605e0;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18613f0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseMediaATView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f69072a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18075d f69073b;

    /* JADX INFO: renamed from: c */
    public final C18016a f69074c;

    /* JADX INFO: renamed from: d */
    public final AbstractC18053r f69075d;

    /* JADX INFO: renamed from: e */
    public final boolean f69076e;

    /* JADX INFO: renamed from: f */
    public int f69077f;

    /* JADX INFO: renamed from: g */
    public int f69078g;

    /* JADX INFO: renamed from: h */
    public final FrameLayout f69079h;

    /* JADX INFO: renamed from: i */
    public final CloseImageView f69080i;

    /* JADX INFO: renamed from: j */
    public int f69081j;

    public BaseMediaATView(Context context) {
        super(context);
        this.f69077f = 0;
        this.f69078g = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m77741a() {
        int i;
        if (this.f69078g != -2 || (i = this.f69077f) <= 0) {
            return;
        }
        int i2 = this.f69081j;
        if (i2 == 1 || i2 == 2) {
            this.f69078g = (int) (i * 0.5f);
        } else {
            this.f69078g = (int) (i * 0.75f);
        }
    }

    public void changeCloseViewSizeAfterClick() {
        CloseImageView closeImageView = this.f69080i;
        if (closeImageView == null || this.f69073b == null) {
            return;
        }
        AbstractC18332n.m77343a(closeImageView, true, this.f69074c, true);
    }

    public void destroy() {
    }

    public List<View> getClickViews() {
        return new ArrayList();
    }

    public List<View> getContainerClickViews() {
        return new ArrayList();
    }

    public int getMediaViewHeight() {
        return this.f69078g;
    }

    public int getMediaViewWidth() {
        return this.f69077f;
    }

    public View getMonitorClickView() {
        return null;
    }

    public void init(int i, int i2, int i3) {
        this.f69077f = i;
        this.f69078g = i2;
        this.f69081j = i3;
        m77741a();
        CloseImageView closeImageView = this.f69080i;
        if (closeImageView != null) {
            if (this.f69076e) {
                closeImageView.setVisibility(0);
            } else {
                closeImageView.setVisibility(8);
            }
            AbstractC18332n.m77343a(this.f69080i, false, this.f69074c, true);
            this.f69080i.setOnClickListener(new ViewOnClickListenerC18613f0(this));
        }
        if (this.f69077f == -1) {
            post(new RunnableC18605e0(this));
        }
    }

    public BaseMediaATView(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, AbstractC18053r abstractC18053r) {
        super(context);
        this.f69077f = 0;
        this.f69078g = 0;
        this.f69072a = abstractC18074c;
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        this.f69073b = abstractC18075d;
        this.f69076e = abstractC18075d.f66913o == 0;
        this.f69075d = abstractC18053r;
        this.f69074c = c18016a;
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "base_myoffer_media_ad_view", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69079h = (FrameLayout) findViewById(AbstractC19247k.m78322a(getContext(), "base_media_view_content", "id"));
        this.f69080i = (CloseImageView) findViewById(AbstractC19247k.m78322a(getContext(), "base_media_ad_close", "id"));
    }
}

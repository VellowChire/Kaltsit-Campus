package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.core.common.inner.p136ui.p142e.C4787a;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseMediaATView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    protected AbstractC4681w f14101a;

    /* JADX INFO: renamed from: b */
    protected AbstractC4683y f14102b;

    /* JADX INFO: renamed from: c */
    protected C4682x f14103c;

    /* JADX INFO: renamed from: d */
    protected InterfaceC4737a f14104d;

    /* JADX INFO: renamed from: e */
    protected boolean f14105e;

    /* JADX INFO: renamed from: f */
    protected FrameLayout f14106f;

    /* JADX INFO: renamed from: g */
    protected CloseImageView f14107g;

    /* JADX INFO: renamed from: h */
    protected int f14108h;

    /* JADX INFO: renamed from: i */
    protected C4787a f14109i;

    /* JADX INFO: renamed from: j */
    private int f14110j;

    /* JADX INFO: renamed from: k */
    private int f14111k;

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseMediaATView$a */
    public interface InterfaceC4737a {
        /* JADX INFO: renamed from: a */
        void mo10995a();
    }

    public void destroy() {
    }

    public BaseMediaATView(Context context) {
        super(context);
        this.f14110j = 0;
        this.f14111k = 0;
    }

    public BaseMediaATView(Context context, AbstractC4681w abstractC4681w, C4682x c4682x, boolean z, InterfaceC4737a interfaceC4737a) {
        super(context);
        this.f14110j = 0;
        this.f14111k = 0;
        this.f14101a = abstractC4681w;
        this.f14102b = c4682x.f13661t;
        this.f14105e = z;
        this.f14104d = interfaceC4737a;
        this.f14103c = c4682x;
        LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "base_myoffer_media_ad_view", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f14106f = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "base_media_view_content", "id"));
        this.f14107g = (CloseImageView) findViewById(C5202p.m14641a(getContext(), "base_media_ad_close", "id"));
    }

    public int getMediaViewWidth() {
        return this.f14110j;
    }

    public int getMediaViewHeight() {
        return this.f14111k;
    }

    public void init(int i, int i2, int i3) {
        this.f14110j = i;
        this.f14111k = i2;
        this.f14108h = i3;
        if (i2 <= 0) {
            if (i3 == 1 || i3 == 2) {
                this.f14111k = (int) (i * 0.5f);
            } else {
                this.f14111k = (int) (i * 0.75f);
            }
        }
        CloseImageView closeImageView = this.f14107g;
        if (closeImageView != null) {
            if (this.f14105e) {
                closeImageView.setVisibility(0);
            } else {
                closeImageView.setVisibility(8);
            }
            this.f14107g.setOnClickListener(new ViewOnClickListenerC47361());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11058a() {
        if (this.f14111k <= 0) {
            int i = this.f14108h;
            if (i == 1 || i == 2) {
                this.f14111k = (int) (this.f14110j * 0.5f);
            } else {
                this.f14111k = (int) (this.f14110j * 0.75f);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11059b() {
        CloseImageView closeImageView = this.f14107g;
        if (closeImageView == null) {
            return;
        }
        if (this.f14105e) {
            closeImageView.setVisibility(0);
        } else {
            closeImageView.setVisibility(8);
        }
        this.f14107g.setOnClickListener(new ViewOnClickListenerC47361());
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseMediaATView$1 */
    public class ViewOnClickListenerC47361 implements View.OnClickListener {
        public ViewOnClickListenerC47361() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            InterfaceC4737a interfaceC4737a = BaseMediaATView.this.f14104d;
            if (interfaceC4737a != null) {
                interfaceC4737a.mo10995a();
            }
        }
    }

    public List<View> getClickViews() {
        return new ArrayList();
    }
}

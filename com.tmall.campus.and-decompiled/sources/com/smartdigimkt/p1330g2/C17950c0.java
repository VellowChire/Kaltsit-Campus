package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.alibaba.wireless.security.SecExceptionCode;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.SwipeOverlayView;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.SwipeG2CV2View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g2.c0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17950c0 extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public SwipeG2CV2View f66457i;

    /* JADX INFO: renamed from: j */
    public SwipeOverlayView f66458j;

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76937a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, InterfaceC17953e interfaceC17953e) {
        super.mo76937a(context, abstractC18074c, c18016a, viewGroup, relativeLayout, view, i, interfaceC17953e);
    }

    /* JADX INFO: renamed from: b */
    public final void m76938b() {
        try {
            SwipeG2CV2View swipeG2CV2View = this.f66457i;
            if (swipeG2CV2View != null) {
                swipeG2CV2View.release();
            }
            SwipeG2CV2View swipeG2CV2View2 = this.f66457i;
            if (swipeG2CV2View2 != null && swipeG2CV2View2.getParent() != null) {
                ((ViewGroup) this.f66457i.getParent()).removeView(this.f66457i);
                this.f66457i = null;
            }
        } catch (Throwable unused) {
        }
        try {
            SwipeOverlayView swipeOverlayView = this.f66458j;
            if (swipeOverlayView != null) {
                swipeOverlayView.setOnSwipeClickListener(null);
                this.f66458j.setOnCommonClickListener(null);
            }
            SwipeOverlayView swipeOverlayView2 = this.f66458j;
            if (swipeOverlayView2 == null || swipeOverlayView2.getParent() == null) {
                return;
            }
            ((ViewGroup) this.f66458j.getParent()).removeView(this.f66458j);
            this.f66458j = null;
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m76939c() {
        View viewFindViewById;
        try {
            SwipeOverlayView swipeOverlayView = this.f66458j;
            if (swipeOverlayView == null) {
                return;
            }
            ViewGroup viewGroup = this.f66466d;
            if (viewGroup == null) {
                swipeOverlayView.setExcludeViews(null);
                return;
            }
            String[] strArr = {"myoffer_splash_skip_area", "myoffer_splash_skip", "myoffer_btn_close_id", "myoffer_btn_countdown_close_id", "myoffer_btn_close_header_view_id", "myoffer_btn_close_ch_id", "myoffer_inctask_close_view", "myoffer_include_invalid_button_full_screen", "myoffer_fl_invalid_btn", "myoffer_btn_mute_id", "myoffer_feedback_ll_id", "base_media_ad_close", "myoffer_panel_cta_layout", "myoffer_splash_ad_cta_layout", "myoffer_banner_close", "myoffer_feedback_iv_close", "myoffer_g2c_item_close_iv"};
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 17; i++) {
                int iM78322a = AbstractC19247k.m78322a(this.f66463a, strArr[i], "id");
                if (iM78322a != 0 && (viewFindViewById = viewGroup.findViewById(iM78322a)) != null) {
                    arrayList.add(viewFindViewById);
                }
            }
            if (arrayList.isEmpty()) {
                this.f66458j.setExcludeViews(null);
            } else {
                this.f66458j.setExcludeViews(arrayList);
                arrayList.size();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        try {
            switch (i) {
                case 108:
                    m76938b();
                    break;
                case 109:
                case 113:
                default:
                    return;
                case 110:
                    SwipeG2CV2View swipeG2CV2View = this.f66457i;
                    if (swipeG2CV2View != null) {
                        swipeG2CV2View.resumeAnim();
                    }
                    break;
                case 111:
                    SwipeG2CV2View swipeG2CV2View2 = this.f66457i;
                    if (swipeG2CV2View2 != null) {
                        swipeG2CV2View2.pauseAnim();
                    }
                    break;
                case 112:
                    m76938b();
                    break;
                case 114:
                    m76935a();
                    break;
                case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                    m76938b();
                    break;
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76935a() {
        AbstractC18075d abstractC18075d;
        try {
            C18016a c18016a = this.f66465c;
            if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || this.f66463a == null || this.f66466d == null) {
                return;
            }
            int i = abstractC18075d.f66854T1;
            int i2 = abstractC18075d.f66857U1;
            int i3 = abstractC18075d.f66883e;
            if (i != 1 && i != 2 && i != 3) {
                i = 1;
            }
            if (i2 <= 0) {
                i2 = 10;
            }
            if (this.f66458j == null) {
                SwipeOverlayView swipeOverlayView = new SwipeOverlayView(this.f66463a);
                this.f66458j = swipeOverlayView;
                swipeOverlayView.setSwipeType(i);
                this.f66458j.setSwipeThreshold(i2);
                m76939c();
                this.f66458j.setEndCardClickArea(i3);
                this.f66458j.setOnSwipeClickListener(new C17946a0(this));
                this.f66458j.setOnCommonClickListener(new C17948b0(this));
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.topMargin = AbstractC19247k.m78321a(this.f66463a, 25.0f);
                this.f66466d.addView(this.f66458j, layoutParams);
            }
            if (this.f66457i == null) {
                SwipeG2CV2View swipeG2CV2View = new SwipeG2CV2View(this.f66463a);
                this.f66457i = swipeG2CV2View;
                swipeG2CV2View.setSwipeType(i);
                this.f66457i.initView(this.f66467e, 0);
            }
            if (this.f66468f != null) {
                this.f66468f.addView(this.f66457i, new RelativeLayout.LayoutParams(-1, -1));
                return;
            }
            SwipeOverlayView swipeOverlayView2 = this.f66458j;
            if (swipeOverlayView2 != null) {
                swipeOverlayView2.addView(this.f66457i, new ViewGroup.LayoutParams(-1, -1));
            }
        } catch (Throwable unused) {
        }
    }
}

package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1330g2.AbstractC17949c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1341i1.AbstractC18053r;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1390q1.C18491c;
import com.smartdigimkt.p1396r1.C18656k3;
import com.smartdigimkt.p1396r1.C18680n3;
import com.smartdigimkt.p1396r1.InterfaceC18576a3;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1439y1.InterfaceC19220c;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.api.format.SDMNativeAdMediaViewListener;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class MediaATView extends BaseMediaATView implements InterfaceC18576a3 {
    public static final String TAG = "sdm_MediaATView";

    /* JADX INFO: renamed from: k */
    public TextView f69283k;

    /* JADX INFO: renamed from: l */
    public TextView f69284l;

    /* JADX INFO: renamed from: m */
    public ImageView f69285m;

    /* JADX INFO: renamed from: n */
    public ImageView f69286n;

    /* JADX INFO: renamed from: o */
    public RoundImageView f69287o;

    /* JADX INFO: renamed from: p */
    public TextView f69288p;

    /* JADX INFO: renamed from: q */
    public RelativeLayout f69289q;

    /* JADX INFO: renamed from: r */
    public SimplePlayerMediaView f69290r;

    public MediaATView(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, AbstractC18053r abstractC18053r) {
        super(context, abstractC18074c, c18016a, abstractC18053r);
    }

    private String getLayoutResName() {
        int i = this.f69081j;
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "myoffer_media_ad_view" : "myoffer_template_text_float" : "myoffer_template_top_text" : "myoffer_template_top_image" : "myoffer_template_left_text" : "myoffer_template_left_image";
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void destroyPlayerView(int i) {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.destroyPlayerView(i);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView
    public List<View> getClickViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f69284l);
        if (this.f69073b.f66883e == 1) {
            return arrayList;
        }
        arrayList.add(this.f69283k);
        arrayList.add(this.f69286n);
        arrayList.add(this.f69287o);
        arrayList.add(this.f69288p);
        AbstractC18075d abstractC18075d = this.f69073b;
        if (abstractC18075d != null && abstractC18075d.f66883e == 0) {
            arrayList.add(this.f69285m);
            arrayList.add(this.f69289q);
        }
        return arrayList;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView
    public List<View> getContainerClickViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f69285m);
        arrayList.add(this.f69289q);
        return arrayList;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView
    public View getMonitorClickView() {
        return this.f69284l;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public long getVideoCurrentPosition() {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            return simplePlayerMediaView.getVideoCurrentPosition();
        }
        return 0L;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseMediaATView
    public void init(int i, int i2, int i3) {
        FrameLayout frameLayout;
        TextView textView;
        AbstractC18074c abstractC18074c;
        AbstractC18075d abstractC18075d;
        View viewFindViewById;
        super.init(i, i2, i3);
        View viewInflate = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), getLayoutResName(), DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null, false);
        FrameLayout frameLayout2 = this.f69079h;
        if (frameLayout2 != null) {
            frameLayout2.removeAllViews();
            this.f69079h.addView(viewInflate, new ViewGroup.LayoutParams(-1, -1));
        }
        this.f69283k = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_ad_title", "id"));
        this.f69284l = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_media_ad_cta", "id"));
        this.f69285m = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_media_ad_bg_blur", "id"));
        this.f69286n = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_media_ad_main_image", "id"));
        this.f69287o = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_media_ad_icon", "id"));
        this.f69288p = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_ad_desc", "id"));
        this.f69289q = (RelativeLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_media_ad_container", "id"));
        String str = this.f69072a.f66769c;
        if (TextUtils.isEmpty(str)) {
            this.f69283k.setVisibility(8);
        } else {
            this.f69283k.setText(str);
        }
        String str2 = this.f69072a.f66776h;
        if (TextUtils.isEmpty(str2)) {
            this.f69284l.setText(AbstractC19247k.m78322a(getContext(), "myoffer_cta_learn_more", "string"));
        } else {
            this.f69284l.setText(str2);
        }
        String str3 = this.f69072a.f66771d;
        if (TextUtils.isEmpty(str3)) {
            this.f69288p.setVisibility(8);
        } else {
            this.f69288p.setText(str3);
        }
        if (TextUtils.isEmpty(this.f69072a.f66773e)) {
            this.f69287o.setVisibility(8);
        } else {
            this.f69287o.setRadiusInDip(6);
            this.f69287o.setNeedRadiu(true);
            ViewGroup.LayoutParams layoutParams = this.f69287o.getLayoutParams();
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69072a.f66773e), layoutParams.width, layoutParams.height, new C18656k3(this));
        }
        new C18330l(this.f69072a, this.f69074c).m77342a(this);
        if (!AbstractC19080z.m77988a(this.f69072a) && (viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_media_ad_main_image_container", "id"))) != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams2).bottomMargin = AbstractC19247k.m78321a(getContext(), 84.0f);
                viewFindViewById.setLayoutParams(layoutParams2);
            }
        }
        if (AbstractC19080z.m77995e(this.f69072a, this.f69074c)) {
            SimplePlayerMediaView simplePlayerMediaView = (SimplePlayerMediaView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_media_ad_simple_player_view_no_g2c", "id"));
            this.f69290r = simplePlayerMediaView;
            if (simplePlayerMediaView != null) {
                simplePlayerMediaView.setVisibility(0);
            }
        } else {
            this.f69286n.setScaleType(ImageView.ScaleType.FIT_CENTER);
            C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69072a.f66774f), i, i2, new C18680n3(this));
        }
        TextView textView2 = this.f69284l;
        if ((textView2 instanceof ScanningAnimButton) && (abstractC18074c = this.f69072a) != null && (abstractC18075d = abstractC18074c.f66791w) != null) {
            ((ScanningAnimButton) textView2).startAnimation(abstractC18075d.f66802C0);
        }
        if (TextUtils.isEmpty(this.f69072a.f66773e)) {
            int i4 = this.f69081j;
            if (i4 == 3 || i4 == 4 || i4 == 5) {
                ViewGroup viewGroup = (ViewGroup) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_title_desc", "id"));
                if (viewGroup != null) {
                    ViewGroup.LayoutParams layoutParams3 = viewGroup.getLayoutParams();
                    if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
                        ((RelativeLayout.LayoutParams) layoutParams3).leftMargin = getResources().getDimensionPixelSize(AbstractC19247k.m78322a(getContext(), "myoffer_template_margin_white", "dimen"));
                        viewGroup.setLayoutParams(layoutParams3);
                    }
                }
            } else if ((i4 == 1 || i4 == 2) && (textView = this.f69283k) != null) {
                ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
                if (layoutParams4 instanceof LinearLayout.LayoutParams) {
                    ((LinearLayout.LayoutParams) layoutParams4).leftMargin = 0;
                    this.f69283k.setLayoutParams(layoutParams4);
                }
            }
        }
        if (TextUtils.isEmpty(this.f69072a.f66769c) && this.f69081j == 6) {
            ViewGroup.LayoutParams layoutParams5 = this.f69288p.getLayoutParams();
            if (layoutParams5 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams5).topMargin = 0;
                this.f69288p.setLayoutParams(layoutParams5);
            }
        }
        if (TextUtils.isEmpty(this.f69072a.f66771d)) {
            int i5 = this.f69081j;
            if (i5 == 2 || i5 == 1) {
                ViewGroup.LayoutParams layoutParams6 = this.f69284l.getLayoutParams();
                if (layoutParams6 instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) layoutParams6;
                    layoutParams7.addRule(13);
                    layoutParams7.removeRule(12);
                }
            }
            if (this.f69081j != 5 || (frameLayout = (FrameLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_template_bg_desc", "id"))) == null) {
                return;
            }
            frameLayout.setVisibility(8);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void initPlayerView(AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC19220c interfaceC19220c, C18491c c18491c) {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.initPlayerView(abstractC18074c, c18016a, interfaceC19220c, c18491c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void pauseVideo() {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.pauseVideo();
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void resumeVideo() {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.resumeVideo();
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setATImproveClickViewController(AbstractC17949c abstractC17949c) {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setATImproveClickViewController(abstractC17949c);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setAutoPlay(String str) {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setAutoPlay(str);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setIsMuted(boolean z) {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setIsMuted(z);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setPlayerOnClickListener(View.OnClickListener onClickListener) {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setPlayerOnClickListener(onClickListener);
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18576a3
    public void setVideoListener(SDMNativeAdMediaViewListener sDMNativeAdMediaViewListener) {
        SimplePlayerMediaView simplePlayerMediaView = this.f69290r;
        if (simplePlayerMediaView != null) {
            simplePlayerMediaView.setVideoListener(sDMNativeAdMediaViewListener);
        }
    }
}

package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1385p3.C18478m;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18578a5;
import com.smartdigimkt.p1396r1.C18746w4;
import com.smartdigimkt.p1396r1.C18753x4;
import com.smartdigimkt.p1396r1.RunnableC18581b0;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18732u4;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18739v4;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18760y4;
import com.smartdigimkt.p1396r1.ViewOnTouchListenerC18589c0;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.RoundImageView;
import com.smartdigimkt.sdk.core.common.res.image.RecycleImageView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SdkBannerATView extends BaseBannerATView {

    /* JADX INFO: renamed from: M */
    public static final /* synthetic */ int f69391M = 0;

    /* JADX INFO: renamed from: H */
    public String f69392H;

    /* JADX INFO: renamed from: I */
    public int f69393I;

    /* JADX INFO: renamed from: J */
    public SimplePlayerBannerMediaView f69394J;

    /* JADX INFO: renamed from: K */
    public final ViewOnClickListenerC18732u4 f69395K;

    /* JADX INFO: renamed from: L */
    public final ViewOnClickListenerC18739v4 f69396L;

    public SdkBannerATView(Context context) {
        super(context);
        this.f69395K = new ViewOnClickListenerC18732u4(this);
        this.f69396L = new ViewOnClickListenerC18739v4(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m77800a(ViewGroup viewGroup, String str) {
        if (viewGroup != null) {
            if (AbstractC19080z.m77995e(this.f69039c, this.f69038b)) {
                SimplePlayerBannerMediaView simplePlayerBannerMediaView = new SimplePlayerBannerMediaView(getContext());
                this.f69394J = simplePlayerBannerMediaView;
                simplePlayerBannerMediaView.setmIsPureMode(this.f69393I == 1);
                viewGroup.addView(this.f69394J, 0, new RelativeLayout.LayoutParams(-1, -1));
                this.f69394J.setATImproveClickViewController(this.f69051o);
                this.f69394J.setIsMuted(true);
                this.f69394J.initPlayerView(this.f69039c, this.f69038b, new C18753x4(this), this.f69061y);
                this.f69394J.setPlayerOnClickListener(new ViewOnClickListenerC18760y4(this));
            } else {
                if (TextUtils.isEmpty(str)) {
                    str = this.f69039c.mo77072a(this.f69038b.f66605r);
                }
                if (TextUtils.isEmpty(str)) {
                    str = this.f69039c.f66773e;
                }
                if (TextUtils.isEmpty(str)) {
                    viewGroup.setVisibility(8);
                    return;
                }
                RecycleImageView recycleImageView = new RecycleImageView(getContext());
                recycleImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                RecycleImageView recycleImageView2 = new RecycleImageView(getContext());
                recycleImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                viewGroup.addView(recycleImageView2, 0, new RelativeLayout.LayoutParams(-1, -1));
                C18478m.m77456a(getContext()).m77460a(new C18480o(1, str), -1, -1, new C18578a5(this, str, recycleImageView, recycleImageView2));
                viewGroup.addView(recycleImageView, 1, new RelativeLayout.LayoutParams(-1, -1));
                this.f69046j.add(recycleImageView);
            }
            viewGroup.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0053  */
    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo77712d() {
        byte b;
        String str;
        int iM78321a;
        int iM78321a2;
        AbstractC18075d abstractC18075d = this.f69038b.f66605r;
        String str2 = abstractC18075d.f66910n;
        String strMo77072a = this.f69039c.mo77072a(abstractC18075d);
        int iHashCode = str2.hashCode();
        if (iHashCode != -559799608) {
            if (iHashCode != 1507809730) {
                if (iHashCode != 1507809854) {
                    b = (iHashCode == 1622564786 && str2.equals(AbstractC4683y.f13665d)) ? (byte) 2 : (byte) -1;
                } else if (str2.equals(AbstractC4683y.f13663b)) {
                    b = 0;
                }
            } else if (str2.equals(AbstractC4683y.f13662a)) {
                b = 3;
            }
        } else if (str2.equals(AbstractC4683y.f13664c)) {
            b = 1;
        }
        if (b == 0) {
            this.f69392H = AbstractC4683y.f13663b;
            str = (this.f69039c.m77082g() || !TextUtils.isEmpty(strMo77072a)) ? "myoffer_banner_ad_layout_320x90" : "myoffer_banner_ad_layout_no_main_res_320x90";
        } else if (b == 1) {
            this.f69392H = AbstractC4683y.f13664c;
            str = "myoffer_banner_ad_layout_300x250";
        } else if (b != 2) {
            this.f69392H = AbstractC4683y.f13662a;
            str = "myoffer_banner_ad_layout_320x50";
        } else {
            this.f69392H = AbstractC4683y.f13665d;
            str = "myoffer_banner_ad_layout_728x90";
        }
        AbstractC18074c abstractC18074c = this.f69039c;
        int i = (!(abstractC18074c instanceof AbstractC18079h) ? !(!(abstractC18074c instanceof C18190a) || TextUtils.equals(strMo77072a, abstractC18074c.f66774f)) : ((AbstractC18079h) abstractC18074c).f67002g0 == 1) ? 2 : 1;
        this.f69393I = i;
        if (1 == i) {
            LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_banner_ad_layout_pure_picture", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
            iM78321a = AbstractC19247k.m78321a(getContext(), 320.0f);
            iM78321a2 = AbstractC19247k.m78321a(getContext(), 50.0f);
            switch (str2) {
                case "300x250":
                    iM78321a = AbstractC19247k.m78321a(getContext(), 300.0f);
                    iM78321a2 = AbstractC19247k.m78321a(getContext(), 250.0f);
                    break;
                case "320x50":
                    iM78321a = AbstractC19247k.m78321a(getContext(), 320.0f);
                    iM78321a2 = AbstractC19247k.m78321a(getContext(), 50.0f);
                    break;
                case "320x90":
                    iM78321a = AbstractC19247k.m78321a(getContext(), 320.0f);
                    iM78321a2 = AbstractC19247k.m78321a(getContext(), 90.0f);
                    break;
                case "728x90":
                    iM78321a = AbstractC19247k.m78321a(getContext(), 720.0f);
                    iM78321a2 = AbstractC19247k.m78321a(getContext(), 90.0f);
                    break;
            }
            AbstractC18075d abstractC18075d2 = this.f69038b.f66605r;
            int i2 = abstractC18075d2.f66819I;
            if (i2 > 0) {
                iM78321a = i2;
            }
            int i3 = abstractC18075d2.f66822J;
            if (i3 > 0) {
                iM78321a2 = i3;
            }
            setLayoutParams(new ViewGroup.LayoutParams(Math.min(iM78321a, getResources().getDisplayMetrics().widthPixels), iM78321a2));
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_root", "id"));
            CloseImageView closeImageView = (CloseImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_close", "id"));
            this.f69065D = closeImageView;
            if (this.f69038b.f66605r.f66913o == 0) {
                closeImageView.setVisibility(0);
                if (TextUtils.equals(AbstractC4683y.f13665d, this.f69392H)) {
                    ViewGroup.LayoutParams layoutParams = this.f69065D.getLayoutParams();
                    layoutParams.width = AbstractC19247k.m78321a(getContext(), 23.0f);
                    layoutParams.height = AbstractC19247k.m78321a(getContext(), 23.0f);
                    this.f69065D.setLayoutParams(layoutParams);
                }
                m77720a(this.f69065D, false);
            } else {
                AbstractC18332n.m77344a((ImageView) closeImageView, true);
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -1;
            relativeLayout.setLayoutParams(layoutParams2);
            m77800a(this, strMo77072a);
        } else {
            LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), str, DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
            RoundImageView roundImageView = (RoundImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_icon", "id"));
            TextView textView = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_ad_title", "id"));
            TextView textView2 = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_desc", "id"));
            Button button = (Button) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_ad_install_btn", "id"));
            this.f69049m = button;
            CloseImageView closeImageView2 = (CloseImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_banner_close", "id"));
            this.f69065D = closeImageView2;
            if (this.f69038b.f66605r.f66913o == 0) {
                closeImageView2.setVisibility(0);
                m77720a(this.f69065D, false);
            } else {
                AbstractC18332n.m77344a((ImageView) closeImageView2, true);
            }
            if (roundImageView != null) {
                if (TextUtils.isEmpty(this.f69039c.f66773e)) {
                    roundImageView.setVisibility(0);
                    AbstractC18332n.m77344a((ImageView) roundImageView, false);
                } else {
                    ViewGroup.LayoutParams layoutParams3 = roundImageView.getLayoutParams();
                    roundImageView.setVisibility(0);
                    roundImageView.setRadiusInDip(6);
                    roundImageView.setNeedRadiu(true);
                    this.f69046j.add(roundImageView);
                    C18478m.m77456a(getContext()).m77460a(new C18480o(1, this.f69039c.f66773e), layoutParams3.width, layoutParams3.height, new C18746w4(this, roundImageView));
                }
            }
            if (TextUtils.isEmpty(this.f69039c.f66776h)) {
                button.setVisibility(8);
            } else {
                button.setText(this.f69039c.f66776h);
                button.setVisibility(0);
                this.f69046j.add(button);
                setTrackClickAreaView(button);
            }
            if (TextUtils.isEmpty(this.f69039c.f66769c)) {
                textView.setVisibility(8);
            } else {
                textView.setText(this.f69039c.f66769c);
                textView.setVisibility(0);
                this.f69046j.add(textView);
            }
            if (textView2 != null) {
                if (TextUtils.isEmpty(this.f69039c.f66771d)) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setText(this.f69039c.f66771d);
                    textView2.setVisibility(0);
                    this.f69046j.add(textView2);
                }
            }
            m77800a((ViewGroup) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_main_resouce_container", "id")), (String) null);
        }
        new C18330l(this.f69039c, this.f69038b).m77342a(this);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public void destroy() {
        super.destroy();
        SimplePlayerBannerMediaView simplePlayerBannerMediaView = this.f69394J;
        if (simplePlayerBannerMediaView != null) {
            simplePlayerBannerMediaView.destroyPlayerView(4);
        }
    }

    public SdkBannerATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, InterfaceC18164a interfaceC18164a) {
        super(context, c18016a, abstractC18074c, interfaceC18164a);
        ViewOnClickListenerC18732u4 viewOnClickListenerC18732u4 = new ViewOnClickListenerC18732u4(this);
        this.f69395K = viewOnClickListenerC18732u4;
        ViewOnClickListenerC18739v4 viewOnClickListenerC18739v4 = new ViewOnClickListenerC18739v4(this);
        this.f69396L = viewOnClickListenerC18739v4;
        int i = this.f69038b.f66605r.f66849S;
        m77724a(i < 0 ? 100 : i, new RunnableC18581b0(this));
        this.f69065D.setOnTouchListener(new ViewOnTouchListenerC18589c0(this));
        if (this.f69393I != 1) {
            if (this.f69038b.f66605r.f66883e == 1) {
                View view = this.f69049m;
                if (view != null) {
                    view.setOnClickListener(viewOnClickListenerC18739v4);
                }
            } else {
                int size = this.f69046j.size();
                for (int i2 = 0; i2 < size; i2++) {
                    View view2 = (View) this.f69046j.get(i2);
                    if (view2 != null) {
                        view2.setOnClickListener(this.f69396L);
                    }
                }
            }
            if (this.f69038b.f66605r.f66883e == 0) {
                setOnClickListener(this.f69395K);
                return;
            }
            return;
        }
        setOnClickListener(viewOnClickListenerC18732u4);
    }
}

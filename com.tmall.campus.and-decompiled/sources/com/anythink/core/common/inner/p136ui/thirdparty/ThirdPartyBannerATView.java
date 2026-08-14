package com.anythink.core.common.inner.p136ui.thirdparty;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.anythink.core.api.BaseAd;
import com.anythink.core.basead.p105b.C4471b;
import com.anythink.core.common.inner.mixad.p135f.C4726a;
import com.anythink.core.common.inner.mixad.p135f.C4727b;
import com.anythink.core.common.inner.p127e.InterfaceC4701a;
import com.anythink.core.common.inner.p136ui.BaseATView;
import com.anythink.core.common.inner.p136ui.BaseBannerATView;
import com.anythink.core.common.inner.p136ui.CloseImageView;
import com.anythink.core.common.inner.p136ui.ScanningAnimButton;
import com.anythink.core.common.inner.p136ui.p142e.C4787a;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4840d;
import com.anythink.core.common.p145l.p156g.C4848d;
import com.anythink.core.common.p201ui.component.RoundImageView;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ThirdPartyBannerATView extends BaseBannerATView implements InterfaceC4840d {

    /* JADX INFO: renamed from: A */
    private Context f14456A;

    /* JADX INFO: renamed from: d */
    private ViewGroup f14457d;

    /* JADX INFO: renamed from: l */
    private C4848d f14458l;

    /* JADX INFO: renamed from: m */
    private FrameLayout f14459m;

    /* JADX INFO: renamed from: n */
    private FrameLayout f14460n;

    /* JADX INFO: renamed from: o */
    private LinearLayout f14461o;

    /* JADX INFO: renamed from: p */
    private TextView f14462p;

    /* JADX INFO: renamed from: q */
    private TextView f14463q;

    /* JADX INFO: renamed from: r */
    private ScanningAnimButton f14464r;

    /* JADX INFO: renamed from: s */
    private RoundImageView f14465s;

    /* JADX INFO: renamed from: t */
    private View f14466t;

    /* JADX INFO: renamed from: u */
    private View f14467u;

    /* JADX INFO: renamed from: v */
    private List<Integer> f14468v;

    /* JADX INFO: renamed from: w */
    private boolean f14469w;

    /* JADX INFO: renamed from: x */
    private TextView f14470x;

    /* JADX INFO: renamed from: y */
    private String f14471y;

    /* JADX INFO: renamed from: z */
    private C4727b f14472z;

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo11027a() {
    }

    public ThirdPartyBannerATView(Context context) {
        super(context);
        this.f14469w = false;
        this.f14471y = "";
        this.f14456A = context;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bb  */
    /* JADX WARN: Type inference failed for: r16v0, types: [android.view.View, android.view.ViewGroup, com.anythink.core.common.inner.ui.BaseATView, com.anythink.core.common.inner.ui.BaseBannerATView, com.anythink.core.common.inner.ui.thirdparty.ThirdPartyBannerATView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ThirdPartyBannerATView(Context context, BaseAd baseAd, C4682x c4682x, AbstractC4681w<?> abstractC4681w, InterfaceC4701a interfaceC4701a) {
        float f;
        String str;
        boolean z;
        byte b;
        ?? r3;
        float f2;
        ?? r5;
        ViewGroup.LayoutParams layoutParams;
        int iM14640a;
        int iM14640a2;
        super(context, c4682x, abstractC4681w, interfaceC4701a);
        this.f14469w = false;
        this.f14471y = "";
        if (baseAd instanceof C4848d) {
            this.f14458l = (C4848d) baseAd;
        }
        C4848d c4848d = this.f14458l;
        if (c4848d == null || abstractC4681w == null || c4682x == null) {
            return;
        }
        this.f14456A = context;
        this.f14469w = c4848d.m11539r();
        this.f14468v = new ArrayList();
        if (!this.f14458l.isNativeExpress()) {
            for (int i : this.f14458l.mo11522i()) {
                this.f14468v.add(Integer.valueOf(i));
            }
        }
        this.f14471y = this.f14458l.mo11529p();
        float f3 = 50.0f;
        if (this.f14458l.isNativeExpress()) {
            this.f14457d = (ViewGroup) LayoutInflater.from(this.f14456A).inflate(C5202p.m14641a(getContext(), "myoffer_banner_ad_layout_template", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false);
            iM14640a = C5202p.m14640a(getContext(), 320.0f);
            iM14640a2 = C5202p.m14640a(getContext(), 50.0f);
            String str2 = this.f14471y;
            str2.hashCode();
            switch (str2) {
                case "300x250":
                    iM14640a = C5202p.m14640a(getContext(), 300.0f);
                    f = 250.0f;
                    iM14640a2 = C5202p.m14640a(getContext(), 250.0f);
                    break;
                case "320x50":
                    iM14640a = C5202p.m14640a(getContext(), 320.0f);
                    iM14640a2 = C5202p.m14640a(getContext(), 50.0f);
                    f = 250.0f;
                    break;
                case "320x90":
                    iM14640a = C5202p.m14640a(getContext(), 320.0f);
                    iM14640a2 = C5202p.m14640a(getContext(), 90.0f);
                    f = 250.0f;
                    break;
                case "728x90":
                    iM14640a = C5202p.m14640a(getContext(), 720.0f);
                    iM14640a2 = C5202p.m14640a(getContext(), 90.0f);
                    f = 250.0f;
                    break;
                default:
                    f = 250.0f;
                    break;
            }
            this.f14457d.setLayoutParams(new ViewGroup.LayoutParams(Math.min(iM14640a, getResources().getDisplayMetrics().widthPixels), iM14640a2));
            addView(this.f14457d);
            FrameLayout frameLayout = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_template_view", "id"));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 17;
            View adMediaView = this.f14458l.getAdMediaView(frameLayout);
            this.f14467u = adMediaView;
            if (adMediaView != null) {
                if (adMediaView.getParent() != null) {
                    ((ViewGroup) this.f14467u.getParent()).removeView(this.f14467u);
                }
                frameLayout.addView(this.f14467u, layoutParams2);
            }
            CloseImageView closeImageView = (CloseImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_close", "id"));
            this.f14093b = closeImageView;
            if (closeImageView != null) {
                if (this.f14469w) {
                    closeImageView.setVisibility(0);
                } else {
                    closeImageView.setVisibility(8);
                }
            }
            z = true;
            b = -1;
        } else {
            f = 250.0f;
            this.f14457d = new FrameLayout(this.f14456A);
            String str3 = this.f14471y;
            str3.hashCode();
            switch (str3) {
                case "300x250":
                    str = "myoffer_banner_native_ad_layout_300x250";
                    break;
                case "320x90":
                    C4848d c4848d2 = this.f14458l;
                    if (c4848d2.getAdMediaView(this) != null || !TextUtils.isEmpty(c4848d2.getMainImageUrl())) {
                        str = "myoffer_banner_native_ad_layout_320x90";
                        break;
                    } else {
                        str = "myoffer_banner_native_ad_layout_no_main_res_320x90";
                        break;
                    }
                    break;
                case "728x90":
                    str = "myoffer_banner_native_ad_layout_728x90";
                    break;
                default:
                    str = "myoffer_banner_native_ad_layout_320x50";
                    break;
            }
            this.f14457d.addView((ViewGroup) LayoutInflater.from(this.f14456A).inflate(C5202p.m14641a(getContext(), str, DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false));
            addView(this.f14457d);
            this.f14459m = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_main_resouce_container", "id"));
            this.f14460n = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_icon_container", "id"));
            this.f14461o = (LinearLayout) findViewById(C5202p.m14641a(getContext(), "ll_title_desc", "id"));
            this.f14465s = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_icon", "id"));
            this.f14462p = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_title", "id"));
            this.f14463q = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_desc", "id"));
            this.f14464r = (ScanningAnimButton) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_install_btn", "id"));
            this.f14470x = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_from", "id"));
            CloseImageView closeImageView2 = (CloseImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_close", "id"));
            this.f14093b = closeImageView2;
            m11231a(this.f14470x, this.f14458l.getAdFrom());
            if (closeImageView2 != null) {
                if (this.f14469w) {
                    closeImageView2.setVisibility(0);
                } else {
                    closeImageView2.setVisibility(8);
                }
            }
            View adIconView = this.f14458l.getAdIconView();
            this.f14466t = adIconView;
            if (adIconView != null) {
                if (adIconView.getParent() != null && (this.f14466t.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) this.f14466t.getParent()).removeView(this.f14466t);
                }
                this.f14460n.removeAllViews();
                this.f14460n.addView(this.f14466t, new FrameLayout.LayoutParams(-1, -1));
            } else if (!TextUtils.isEmpty(this.f14087g.m10507m()) && this.f14465s != null) {
                this.f14460n.setVisibility(0);
                ViewGroup.LayoutParams layoutParams3 = this.f14460n.getLayoutParams();
                this.f14465s.setRadiusInDip(6);
                this.f14465s.setNeedRadiu(true);
                C5089b.m13499a(getContext()).m13513a(new C5095e(1, this.f14087g.m10507m()), layoutParams3.width, layoutParams3.height, new C47901());
            } else {
                FrameLayout frameLayout2 = this.f14460n;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
            }
            m11231a(this.f14462p, this.f14087g.m10501k());
            String strM10516p = this.f14087g.m10516p();
            m11231a(this.f14464r, strM10516p);
            if (TextUtils.isEmpty(strM10516p)) {
                ScanningAnimButton scanningAnimButton = this.f14464r;
                if (scanningAnimButton != null) {
                    scanningAnimButton.setVisibility(8);
                }
            } else {
                ScanningAnimButton scanningAnimButton2 = this.f14464r;
                if (scanningAnimButton2 != null) {
                    scanningAnimButton2.setVisibility(0);
                }
            }
            m11231a(this.f14463q, this.f14087g.m10504l());
            if (this.f14459m != null) {
                b = -1;
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams4.gravity = 17;
                this.f14467u = this.f14458l.getAdMediaView(this.f14459m);
                String mainImageUrl = this.f14458l.getMainImageUrl();
                if (this.f14467u != null) {
                    this.f14459m.setVisibility(0);
                    if (this.f14467u.getParent() != null) {
                        ((ViewGroup) this.f14467u.getParent()).removeView(this.f14467u);
                    }
                    this.f14459m.addView(this.f14467u, layoutParams4);
                    z = true;
                } else if (!TextUtils.isEmpty(mainImageUrl)) {
                    this.f14459m.setVisibility(0);
                    RoundImageView roundImageView = new RoundImageView(getContext());
                    this.f14459m.addView(roundImageView, layoutParams4);
                    z = true;
                    C5089b.m13499a(getContext()).m13514a(new C5095e(1, mainImageUrl), new C47912(mainImageUrl, roundImageView));
                } else {
                    z = true;
                    this.f14459m.setVisibility(8);
                }
            } else {
                z = true;
                b = -1;
            }
            View adLogoView = this.f14458l.getAdLogoView();
            C4787a c4787a = new C4787a(this.f14087g, this.f14086f);
            this.f14094c = c4787a;
            c4787a.m11219a(adLogoView);
            this.f14094c.m11221b((View) this);
        }
        m11051b();
        C4848d c4848d3 = this.f14458l;
        if (this.f14457d != null) {
            Context context2 = getContext();
            String str4 = this.f14471y;
            str4.hashCode();
            switch (str4.hashCode()) {
                case -559799608:
                    r3 = str4.equals(AbstractC4683y.f13664c) ? 0 : b;
                    break;
                case 1507809730:
                    r3 = str4.equals(AbstractC4683y.f13662a) ? z : b;
                    break;
                case 1507809854:
                    r3 = str4.equals(AbstractC4683y.f13663b) ? 2 : b;
                    break;
                case 1622564786:
                    r3 = str4.equals(AbstractC4683y.f13665d) ? 3 : b;
                    break;
                default:
                    r3 = b;
                    break;
            }
            switch (r3) {
                case 0:
                    f2 = 300.0f;
                    break;
                case 1:
                case 2:
                default:
                    f2 = 320.0f;
                    break;
                case 3:
                    f2 = 728.0f;
                    break;
            }
            int iM14640a3 = C5202p.m14640a(context2, f2);
            String str5 = this.f14471y;
            str5.hashCode();
            switch (str5.hashCode()) {
                case -559799608:
                    r5 = str5.equals(AbstractC4683y.f13664c) ? 0 : b;
                    break;
                case 1507809730:
                    r5 = str5.equals(AbstractC4683y.f13662a) ? z : b;
                    break;
                case 1507809854:
                    r5 = str5.equals(AbstractC4683y.f13663b) ? 2 : b;
                    break;
                case 1622564786:
                    r5 = str5.equals(AbstractC4683y.f13665d) ? 3 : b;
                    break;
                default:
                    r5 = b;
                    break;
            }
            switch (r5) {
                case 0:
                    f3 = f;
                    break;
                case 2:
                case 3:
                    f3 = 90.0f;
                    break;
            }
            int iM14640a4 = C5202p.m14640a(context2, f3);
            int i2 = getResources().getDisplayMetrics().widthPixels;
            iM14640a3 = iM14640a3 > i2 ? i2 : iM14640a3;
            ViewGroup customAdContainer = c4848d3 != null ? c4848d3.getCustomAdContainer() : null;
            if (customAdContainer != null) {
                ViewGroup.LayoutParams layoutParams5 = customAdContainer.getLayoutParams();
                if (layoutParams5 == null) {
                    layoutParams5 = new ViewGroup.LayoutParams(iM14640a3, iM14640a4);
                } else {
                    layoutParams5.width = iM14640a3;
                    layoutParams5.height = iM14640a4;
                }
                customAdContainer.setLayoutParams(layoutParams5);
                removeAllViews();
                if (customAdContainer instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(iM14640a3, iM14640a4);
                    layoutParams6.gravity = 17;
                    layoutParams = layoutParams6;
                } else {
                    layoutParams = new ViewGroup.LayoutParams(iM14640a3, iM14640a4);
                }
                this.f14457d.setLayoutParams(layoutParams);
                C5180ak.m14359a((View) customAdContainer);
                customAdContainer.addView(this.f14457d);
                if (customAdContainer.getParent() != null) {
                    ((ViewGroup) customAdContainer.getParent()).removeView(customAdContainer);
                }
                addView(customAdContainer);
            }
            m11230a(this.f14457d);
        }
        if (this.f14458l.isNativeExpress()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f14460n != null) {
            arrayList.add(this.f14459m);
        }
        FrameLayout frameLayout3 = this.f14460n;
        if (frameLayout3 != null) {
            arrayList.add(frameLayout3);
        }
        this.f14472z = new C4727b.a().m11021a(arrayList).m11020a(this.f14462p).m11023b(this.f14463q).m11024c(this.f14464r).m11022a();
    }

    /* JADX INFO: renamed from: c */
    private void m11237c() {
        this.f14469w = this.f14458l.m11539r();
        this.f14468v = new ArrayList();
        if (!this.f14458l.isNativeExpress()) {
            for (int i : this.f14458l.mo11522i()) {
                this.f14468v.add(Integer.valueOf(i));
            }
        }
        this.f14471y = this.f14458l.mo11529p();
    }

    /* JADX INFO: renamed from: g */
    private void m11239g() {
        int iM14640a;
        int iM14640a2;
        this.f14457d = (ViewGroup) LayoutInflater.from(this.f14456A).inflate(C5202p.m14641a(getContext(), "myoffer_banner_ad_layout_template", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false);
        iM14640a = C5202p.m14640a(getContext(), 320.0f);
        iM14640a2 = C5202p.m14640a(getContext(), 50.0f);
        String str = this.f14471y;
        str.hashCode();
        switch (str) {
            case "300x250":
                iM14640a = C5202p.m14640a(getContext(), 300.0f);
                iM14640a2 = C5202p.m14640a(getContext(), 250.0f);
                break;
            case "320x50":
                iM14640a = C5202p.m14640a(getContext(), 320.0f);
                iM14640a2 = C5202p.m14640a(getContext(), 50.0f);
                break;
            case "320x90":
                iM14640a = C5202p.m14640a(getContext(), 320.0f);
                iM14640a2 = C5202p.m14640a(getContext(), 90.0f);
                break;
            case "728x90":
                iM14640a = C5202p.m14640a(getContext(), 720.0f);
                iM14640a2 = C5202p.m14640a(getContext(), 90.0f);
                break;
        }
        this.f14457d.setLayoutParams(new ViewGroup.LayoutParams(Math.min(iM14640a, getResources().getDisplayMetrics().widthPixels), iM14640a2));
        addView(this.f14457d);
    }

    /* JADX INFO: renamed from: h */
    private void m11240h() {
        String str;
        this.f14457d = new FrameLayout(this.f14456A);
        String str2 = this.f14471y;
        str2.hashCode();
        switch (str2) {
            case "300x250":
                str = "myoffer_banner_native_ad_layout_300x250";
                break;
            case "320x90":
                C4848d c4848d = this.f14458l;
                if (c4848d.getAdMediaView(this) != null || !TextUtils.isEmpty(c4848d.getMainImageUrl())) {
                    str = "myoffer_banner_native_ad_layout_320x90";
                    break;
                } else {
                    str = "myoffer_banner_native_ad_layout_no_main_res_320x90";
                    break;
                }
                break;
            case "728x90":
                str = "myoffer_banner_native_ad_layout_728x90";
                break;
            default:
                str = "myoffer_banner_native_ad_layout_320x50";
                break;
        }
        this.f14457d.addView((ViewGroup) LayoutInflater.from(this.f14456A).inflate(C5202p.m14641a(getContext(), str, DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false));
        addView(this.f14457d);
    }

    /* JADX INFO: renamed from: i */
    private void m11241i() {
        FrameLayout frameLayout = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_template_view", "id"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 17;
        View adMediaView = this.f14458l.getAdMediaView(frameLayout);
        this.f14467u = adMediaView;
        if (adMediaView != null) {
            if (adMediaView.getParent() != null) {
                ((ViewGroup) this.f14467u.getParent()).removeView(this.f14467u);
            }
            frameLayout.addView(this.f14467u, layoutParams);
        }
        CloseImageView closeImageView = (CloseImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_close", "id"));
        this.f14093b = closeImageView;
        if (closeImageView != null) {
            if (this.f14469w) {
                closeImageView.setVisibility(0);
            } else {
                closeImageView.setVisibility(8);
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m11242j() {
        this.f14459m = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_main_resouce_container", "id"));
        this.f14460n = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_icon_container", "id"));
        this.f14461o = (LinearLayout) findViewById(C5202p.m14641a(getContext(), "ll_title_desc", "id"));
        this.f14465s = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_icon", "id"));
        this.f14462p = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_title", "id"));
        this.f14463q = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_desc", "id"));
        this.f14464r = (ScanningAnimButton) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_install_btn", "id"));
        this.f14470x = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_from", "id"));
        CloseImageView closeImageView = (CloseImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_close", "id"));
        this.f14093b = closeImageView;
        m11231a(this.f14470x, this.f14458l.getAdFrom());
        if (closeImageView != null) {
            if (this.f14469w) {
                closeImageView.setVisibility(0);
            } else {
                closeImageView.setVisibility(8);
            }
        }
        View adIconView = this.f14458l.getAdIconView();
        this.f14466t = adIconView;
        if (adIconView != null) {
            if (adIconView.getParent() != null && (this.f14466t.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.f14466t.getParent()).removeView(this.f14466t);
            }
            this.f14460n.removeAllViews();
            this.f14460n.addView(this.f14466t, new FrameLayout.LayoutParams(-1, -1));
        } else if (!TextUtils.isEmpty(this.f14087g.m10507m()) && this.f14465s != null) {
            this.f14460n.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = this.f14460n.getLayoutParams();
            this.f14465s.setRadiusInDip(6);
            this.f14465s.setNeedRadiu(true);
            C5089b.m13499a(getContext()).m13513a(new C5095e(1, this.f14087g.m10507m()), layoutParams.width, layoutParams.height, new C47901());
        } else {
            FrameLayout frameLayout = this.f14460n;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        }
        m11231a(this.f14462p, this.f14087g.m10501k());
        String strM10516p = this.f14087g.m10516p();
        m11231a(this.f14464r, strM10516p);
        if (TextUtils.isEmpty(strM10516p)) {
            ScanningAnimButton scanningAnimButton = this.f14464r;
            if (scanningAnimButton != null) {
                scanningAnimButton.setVisibility(8);
            }
        } else {
            ScanningAnimButton scanningAnimButton2 = this.f14464r;
            if (scanningAnimButton2 != null) {
                scanningAnimButton2.setVisibility(0);
            }
        }
        m11231a(this.f14463q, this.f14087g.m10504l());
        if (this.f14459m != null) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 17;
            this.f14467u = this.f14458l.getAdMediaView(this.f14459m);
            String mainImageUrl = this.f14458l.getMainImageUrl();
            if (this.f14467u != null) {
                this.f14459m.setVisibility(0);
                if (this.f14467u.getParent() != null) {
                    ((ViewGroup) this.f14467u.getParent()).removeView(this.f14467u);
                }
                this.f14459m.addView(this.f14467u, layoutParams2);
            } else if (!TextUtils.isEmpty(mainImageUrl)) {
                this.f14459m.setVisibility(0);
                RoundImageView roundImageView = new RoundImageView(getContext());
                this.f14459m.addView(roundImageView, layoutParams2);
                C5089b.m13499a(getContext()).m13514a(new C5095e(1, mainImageUrl), new C47912(mainImageUrl, roundImageView));
            } else {
                this.f14459m.setVisibility(8);
            }
        }
        View adLogoView = this.f14458l.getAdLogoView();
        C4787a c4787a = new C4787a(this.f14087g, this.f14086f);
        this.f14094c = c4787a;
        c4787a.m11219a(adLogoView);
        this.f14094c.m11221b(this);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyBannerATView$1 */
    public class C47901 implements C5089b.a {
        @Override // com.anythink.core.common.res.C5089b.a
        public final void onFail(String str, String str2) {
        }

        public C47901() {
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(((BaseATView) ThirdPartyBannerATView.this).f14087g.m10507m(), str)) {
                ThirdPartyBannerATView.this.f14465s.setImageBitmap(bitmap);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.thirdparty.ThirdPartyBannerATView$2 */
    public class C47912 implements C5089b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f14474a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RoundImageView f14475b;

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onFail(String str, String str2) {
        }

        public C47912(String str, RoundImageView roundImageView) {
            this.f14474a = str;
            this.f14475b = roundImageView;
        }

        @Override // com.anythink.core.common.res.C5089b.a
        public final void onSuccess(String str, Bitmap bitmap) {
            if (TextUtils.equals(this.f14474a, str)) {
                this.f14475b.setImageBitmap(bitmap);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m11231a(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11230a(View view) {
        RoundImageView roundImageView;
        int i = this.f14086f.f13651j;
        FrameLayout.LayoutParams layoutParamsM11011a = C4726a.m11011a(i, m11227a(32.0f), m11227a(8.0f));
        C4471b c4471b = new C4471b();
        int[] iArrMo11522i = this.f14458l.mo11522i();
        if (iArrMo11522i == null) {
            m11236b((View) this);
        } else {
            for (int i2 : iArrMo11522i) {
                if (i2 == 1) {
                    View view2 = this.f14466t;
                    if (view2 != null) {
                        m11236b(view2);
                        c4471b.m7456b(this.f14466t);
                    } else if (!TextUtils.isEmpty(this.f14458l.getIconImageUrl()) && (roundImageView = this.f14465s) != null) {
                        m11236b(roundImageView);
                        c4471b.m7456b(this.f14465s);
                    }
                    m11236b(this.f14467u);
                    View view3 = this.f14467u;
                    if (view3 != null) {
                        c4471b.m7458c(view3);
                    }
                } else if (i2 == 2) {
                    m11236b(this.f14462p);
                    c4471b.m7454a(this.f14462p);
                } else if (i2 == 3) {
                    m11236b(this.f14463q);
                    c4471b.m7460d(this.f14463q);
                } else if (i2 == 4) {
                    m11236b(this.f14464r);
                    c4471b.m7462e(this.f14464r);
                } else if (i2 == 5) {
                    m11236b((View) this);
                }
            }
        }
        CloseImageView closeImageView = this.f14093b;
        if (closeImageView != null) {
            c4471b.m7470i(closeImageView);
        }
        if (this.f14094c != null && i == 34) {
            c4471b.m7464f(this.f14470x);
            this.f14094c.m11220a(this.f14458l, c4471b, false);
        }
        C4848d c4848d = this.f14458l;
        if (c4848d != null) {
            c4848d.registerListener(view, this.f14090j, layoutParamsM11011a, c4471b);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11236b(View view) {
        if (view != null) {
            this.f14090j.add(view);
        }
    }

    /* JADX INFO: renamed from: a */
    private int m11227a(float f) {
        return C5202p.m14640a(getContext(), f);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C4727b c4727b = this.f14472z;
        if (c4727b != null) {
            c4727b.m11019a(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11233a(float f, float f2, View view) {
        if (view == null) {
            return false;
        }
        float x = view.getX();
        float y = view.getY();
        return f >= x && f <= ((float) view.getWidth()) + x && f2 >= y && f2 <= ((float) view.getHeight()) + y;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private void m11232a(BaseAd baseAd) {
        char c;
        ViewGroup.LayoutParams layoutParams;
        if (this.f14457d == null) {
            return;
        }
        Context context = getContext();
        String str = this.f14471y;
        str.hashCode();
        byte b = 3;
        switch (str.hashCode()) {
            case -559799608:
                c = !str.equals(AbstractC4683y.f13664c) ? (byte) -1 : (byte) 0;
                break;
            case 1507809730:
                c = !str.equals(AbstractC4683y.f13662a) ? (byte) -1 : (byte) 1;
                break;
            case 1507809854:
                c = !str.equals(AbstractC4683y.f13663b) ? (byte) -1 : (byte) 2;
                break;
            case 1622564786:
                c = !str.equals(AbstractC4683y.f13665d) ? (byte) -1 : (byte) 3;
                break;
            default:
                c = -1;
                break;
        }
        float f = 320.0f;
        switch (c) {
            case 0:
                f = 300.0f;
                break;
            case 3:
                f = 728.0f;
                break;
        }
        int iM14640a = C5202p.m14640a(context, f);
        String str2 = this.f14471y;
        str2.hashCode();
        switch (str2.hashCode()) {
            case -559799608:
                b = !str2.equals(AbstractC4683y.f13664c) ? (byte) -1 : (byte) 0;
                break;
            case 1507809730:
                b = !str2.equals(AbstractC4683y.f13662a) ? (byte) -1 : (byte) 1;
                break;
            case 1507809854:
                b = !str2.equals(AbstractC4683y.f13663b) ? (byte) -1 : (byte) 2;
                break;
            case 1622564786:
                if (!str2.equals(AbstractC4683y.f13665d)) {
                    b = -1;
                }
                break;
            default:
                b = -1;
                break;
        }
        float f2 = 50.0f;
        switch (b) {
            case 0:
                f2 = 250.0f;
                break;
            case 2:
            case 3:
                f2 = 90.0f;
                break;
        }
        int iM14640a2 = C5202p.m14640a(context, f2);
        int i = getResources().getDisplayMetrics().widthPixels;
        if (iM14640a > i) {
            iM14640a = i;
        }
        ViewGroup customAdContainer = baseAd != null ? baseAd.getCustomAdContainer() : null;
        if (customAdContainer != null) {
            ViewGroup.LayoutParams layoutParams2 = customAdContainer.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup.LayoutParams(iM14640a, iM14640a2);
            } else {
                layoutParams2.width = iM14640a;
                layoutParams2.height = iM14640a2;
            }
            customAdContainer.setLayoutParams(layoutParams2);
            removeAllViews();
            if (customAdContainer instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iM14640a, iM14640a2);
                layoutParams3.gravity = 17;
                layoutParams = layoutParams3;
            } else {
                layoutParams = new ViewGroup.LayoutParams(iM14640a, iM14640a2);
            }
            this.f14457d.setLayoutParams(layoutParams);
            C5180ak.m14359a((View) customAdContainer);
            customAdContainer.addView(this.f14457d);
            if (customAdContainer.getParent() != null) {
                ((ViewGroup) customAdContainer.getParent()).removeView(customAdContainer);
            }
            addView(customAdContainer);
        }
        m11230a(this.f14457d);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    private int m11228a(Context context) {
        String str = this.f14471y;
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -559799608:
                if (str.equals(AbstractC4683y.f13664c)) {
                    b = 0;
                }
                break;
            case 1507809730:
                if (str.equals(AbstractC4683y.f13662a)) {
                    b = 1;
                }
                break;
            case 1507809854:
                if (str.equals(AbstractC4683y.f13663b)) {
                    b = 2;
                }
                break;
            case 1622564786:
                if (str.equals(AbstractC4683y.f13665d)) {
                    b = 3;
                }
                break;
        }
        float f = 320.0f;
        switch (b) {
            case 0:
                f = 300.0f;
                break;
            case 3:
                f = 728.0f;
                break;
        }
        return C5202p.m14640a(context, f);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: b */
    private int m11234b(Context context) {
        String str = this.f14471y;
        str.hashCode();
        byte b = -1;
        switch (str.hashCode()) {
            case -559799608:
                if (str.equals(AbstractC4683y.f13664c)) {
                    b = 0;
                }
                break;
            case 1507809730:
                if (str.equals(AbstractC4683y.f13662a)) {
                    b = 1;
                }
                break;
            case 1507809854:
                if (str.equals(AbstractC4683y.f13663b)) {
                    b = 2;
                }
                break;
            case 1622564786:
                if (str.equals(AbstractC4683y.f13665d)) {
                    b = 3;
                }
                break;
        }
        float f = 50.0f;
        switch (b) {
            case 0:
                f = 250.0f;
                break;
            case 2:
            case 3:
                f = 90.0f;
                break;
        }
        return C5202p.m14640a(context, f);
    }

    public int getClickedArea() {
        C4727b c4727b = this.f14472z;
        return c4727b != null ? c4727b.m11018a() : C4727b.f14018a;
    }

    @Override // com.anythink.core.common.p145l.p152e.p153a.InterfaceC4840d
    public void destroyNativeAd() {
        C4848d c4848d = this.f14458l;
        if (c4848d != null) {
            c4848d.clear(this.f14457d);
            this.f14458l.destroy();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m11243k() {
        ArrayList arrayList = new ArrayList();
        if (this.f14460n != null) {
            arrayList.add(this.f14459m);
        }
        FrameLayout frameLayout = this.f14460n;
        if (frameLayout != null) {
            arrayList.add(frameLayout);
        }
        this.f14472z = new C4727b.a().m11021a(arrayList).m11020a(this.f14462p).m11023b(this.f14463q).m11024c(this.f14464r).m11022a();
    }

    /* JADX INFO: renamed from: l */
    private boolean m11244l() {
        return this.f14458l.isNativeExpress();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0055  */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m11238f() {
        float f;
        String str;
        byte b;
        byte b2;
        byte b3;
        float f2;
        float f3;
        ViewGroup.LayoutParams layoutParams;
        int iM14640a;
        int iM14640a2;
        if (this.f14458l.isNativeExpress()) {
            this.f14457d = (ViewGroup) LayoutInflater.from(this.f14456A).inflate(C5202p.m14641a(getContext(), "myoffer_banner_ad_layout_template", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false);
            iM14640a = C5202p.m14640a(getContext(), 320.0f);
            iM14640a2 = C5202p.m14640a(getContext(), 50.0f);
            String str2 = this.f14471y;
            str2.hashCode();
            switch (str2) {
                case "300x250":
                    iM14640a = C5202p.m14640a(getContext(), 300.0f);
                    f = 250.0f;
                    iM14640a2 = C5202p.m14640a(getContext(), 250.0f);
                    break;
                case "320x50":
                    iM14640a = C5202p.m14640a(getContext(), 320.0f);
                    iM14640a2 = C5202p.m14640a(getContext(), 50.0f);
                    f = 250.0f;
                    break;
                case "320x90":
                    iM14640a = C5202p.m14640a(getContext(), 320.0f);
                    iM14640a2 = C5202p.m14640a(getContext(), 90.0f);
                    f = 250.0f;
                    break;
                case "728x90":
                    iM14640a = C5202p.m14640a(getContext(), 720.0f);
                    iM14640a2 = C5202p.m14640a(getContext(), 90.0f);
                    f = 250.0f;
                    break;
                default:
                    f = 250.0f;
                    break;
            }
            this.f14457d.setLayoutParams(new ViewGroup.LayoutParams(Math.min(iM14640a, getResources().getDisplayMetrics().widthPixels), iM14640a2));
            addView(this.f14457d);
            FrameLayout frameLayout = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_template_view", "id"));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams2.gravity = 17;
            View adMediaView = this.f14458l.getAdMediaView(frameLayout);
            this.f14467u = adMediaView;
            if (adMediaView != null) {
                if (adMediaView.getParent() != null) {
                    ((ViewGroup) this.f14467u.getParent()).removeView(this.f14467u);
                }
                frameLayout.addView(this.f14467u, layoutParams2);
            }
            CloseImageView closeImageView = (CloseImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_close", "id"));
            this.f14093b = closeImageView;
            if (closeImageView != null) {
                if (this.f14469w) {
                    closeImageView.setVisibility(0);
                } else {
                    closeImageView.setVisibility(8);
                }
            }
            b = -1;
            b2 = 1;
        } else {
            f = 250.0f;
            this.f14457d = new FrameLayout(this.f14456A);
            String str3 = this.f14471y;
            str3.hashCode();
            switch (str3) {
                case "300x250":
                    str = "myoffer_banner_native_ad_layout_300x250";
                    break;
                case "320x90":
                    C4848d c4848d = this.f14458l;
                    if (c4848d.getAdMediaView(this) != null || !TextUtils.isEmpty(c4848d.getMainImageUrl())) {
                        str = "myoffer_banner_native_ad_layout_320x90";
                        break;
                    } else {
                        str = "myoffer_banner_native_ad_layout_no_main_res_320x90";
                        break;
                    }
                    break;
                case "728x90":
                    str = "myoffer_banner_native_ad_layout_728x90";
                    break;
                default:
                    str = "myoffer_banner_native_ad_layout_320x50";
                    break;
            }
            this.f14457d.addView((ViewGroup) LayoutInflater.from(this.f14456A).inflate(C5202p.m14641a(getContext(), str, DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) this, false));
            addView(this.f14457d);
            this.f14459m = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_main_resouce_container", "id"));
            this.f14460n = (FrameLayout) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_icon_container", "id"));
            this.f14461o = (LinearLayout) findViewById(C5202p.m14641a(getContext(), "ll_title_desc", "id"));
            this.f14465s = (RoundImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_icon", "id"));
            this.f14462p = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_title", "id"));
            this.f14463q = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_desc", "id"));
            this.f14464r = (ScanningAnimButton) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_install_btn", "id"));
            this.f14470x = (TextView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_ad_from", "id"));
            CloseImageView closeImageView2 = (CloseImageView) findViewById(C5202p.m14641a(getContext(), "myoffer_banner_close", "id"));
            this.f14093b = closeImageView2;
            m11231a(this.f14470x, this.f14458l.getAdFrom());
            if (closeImageView2 != null) {
                if (this.f14469w) {
                    closeImageView2.setVisibility(0);
                } else {
                    closeImageView2.setVisibility(8);
                }
            }
            View adIconView = this.f14458l.getAdIconView();
            this.f14466t = adIconView;
            if (adIconView != null) {
                if (adIconView.getParent() != null && (this.f14466t.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) this.f14466t.getParent()).removeView(this.f14466t);
                }
                this.f14460n.removeAllViews();
                this.f14460n.addView(this.f14466t, new FrameLayout.LayoutParams(-1, -1));
            } else if (!TextUtils.isEmpty(this.f14087g.m10507m()) && this.f14465s != null) {
                this.f14460n.setVisibility(0);
                ViewGroup.LayoutParams layoutParams3 = this.f14460n.getLayoutParams();
                this.f14465s.setRadiusInDip(6);
                this.f14465s.setNeedRadiu(true);
                C5089b.m13499a(getContext()).m13513a(new C5095e(1, this.f14087g.m10507m()), layoutParams3.width, layoutParams3.height, new C47901());
            } else {
                FrameLayout frameLayout2 = this.f14460n;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(8);
                }
            }
            m11231a(this.f14462p, this.f14087g.m10501k());
            String strM10516p = this.f14087g.m10516p();
            m11231a(this.f14464r, strM10516p);
            if (TextUtils.isEmpty(strM10516p)) {
                ScanningAnimButton scanningAnimButton = this.f14464r;
                if (scanningAnimButton != null) {
                    scanningAnimButton.setVisibility(8);
                }
            } else {
                ScanningAnimButton scanningAnimButton2 = this.f14464r;
                if (scanningAnimButton2 != null) {
                    scanningAnimButton2.setVisibility(0);
                }
            }
            m11231a(this.f14463q, this.f14087g.m10504l());
            if (this.f14459m != null) {
                b = -1;
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
                layoutParams4.gravity = 17;
                this.f14467u = this.f14458l.getAdMediaView(this.f14459m);
                String mainImageUrl = this.f14458l.getMainImageUrl();
                if (this.f14467u != null) {
                    this.f14459m.setVisibility(0);
                    if (this.f14467u.getParent() != null) {
                        ((ViewGroup) this.f14467u.getParent()).removeView(this.f14467u);
                    }
                    this.f14459m.addView(this.f14467u, layoutParams4);
                } else {
                    if (!TextUtils.isEmpty(mainImageUrl)) {
                        this.f14459m.setVisibility(0);
                        RoundImageView roundImageView = new RoundImageView(getContext());
                        this.f14459m.addView(roundImageView, layoutParams4);
                        b2 = 1;
                        C5089b.m13499a(getContext()).m13514a(new C5095e(1, mainImageUrl), new C47912(mainImageUrl, roundImageView));
                    } else {
                        b2 = 1;
                        this.f14459m.setVisibility(8);
                    }
                    View adLogoView = this.f14458l.getAdLogoView();
                    C4787a c4787a = new C4787a(this.f14087g, this.f14086f);
                    this.f14094c = c4787a;
                    c4787a.m11219a(adLogoView);
                    this.f14094c.m11221b(this);
                }
            } else {
                b = -1;
            }
            b2 = 1;
            View adLogoView2 = this.f14458l.getAdLogoView();
            C4787a c4787a2 = new C4787a(this.f14087g, this.f14086f);
            this.f14094c = c4787a2;
            c4787a2.m11219a(adLogoView2);
            this.f14094c.m11221b(this);
        }
        m11051b();
        C4848d c4848d2 = this.f14458l;
        if (this.f14457d != null) {
            Context context = getContext();
            String str4 = this.f14471y;
            str4.hashCode();
            switch (str4.hashCode()) {
                case -559799608:
                    b3 = !str4.equals(AbstractC4683y.f13664c) ? b : (byte) 0;
                    break;
                case 1507809730:
                    b3 = !str4.equals(AbstractC4683y.f13662a) ? b : b2;
                    break;
                case 1507809854:
                    b3 = !str4.equals(AbstractC4683y.f13663b) ? b : (byte) 2;
                    break;
                case 1622564786:
                    b3 = !str4.equals(AbstractC4683y.f13665d) ? b : (byte) 3;
                    break;
                default:
                    b3 = b;
                    break;
            }
            switch (b3) {
                case 0:
                    f2 = 300.0f;
                    break;
                case 1:
                case 2:
                default:
                    f2 = 320.0f;
                    break;
                case 3:
                    f2 = 728.0f;
                    break;
            }
            int iM14640a3 = C5202p.m14640a(context, f2);
            String str5 = this.f14471y;
            str5.hashCode();
            switch (str5.hashCode()) {
                case -559799608:
                    if (str5.equals(AbstractC4683y.f13664c)) {
                        b = 0;
                    }
                    break;
                case 1507809730:
                    if (str5.equals(AbstractC4683y.f13662a)) {
                        b = b2;
                    }
                    break;
                case 1507809854:
                    if (str5.equals(AbstractC4683y.f13663b)) {
                        b = 2;
                    }
                    break;
                case 1622564786:
                    if (str5.equals(AbstractC4683y.f13665d)) {
                        b = 3;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    f3 = f;
                    break;
                case 1:
                default:
                    f3 = 50.0f;
                    break;
                case 2:
                case 3:
                    f3 = 90.0f;
                    break;
            }
            int iM14640a4 = C5202p.m14640a(context, f3);
            int i = getResources().getDisplayMetrics().widthPixels;
            if (iM14640a3 > i) {
                iM14640a3 = i;
            }
            ViewGroup customAdContainer = c4848d2 != null ? c4848d2.getCustomAdContainer() : null;
            if (customAdContainer != null) {
                ViewGroup.LayoutParams layoutParams5 = customAdContainer.getLayoutParams();
                if (layoutParams5 == null) {
                    layoutParams5 = new ViewGroup.LayoutParams(iM14640a3, iM14640a4);
                } else {
                    layoutParams5.width = iM14640a3;
                    layoutParams5.height = iM14640a4;
                }
                customAdContainer.setLayoutParams(layoutParams5);
                removeAllViews();
                if (customAdContainer instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(iM14640a3, iM14640a4);
                    layoutParams6.gravity = 17;
                    layoutParams = layoutParams6;
                } else {
                    layoutParams = new ViewGroup.LayoutParams(iM14640a3, iM14640a4);
                }
                this.f14457d.setLayoutParams(layoutParams);
                C5180ak.m14359a((View) customAdContainer);
                customAdContainer.addView(this.f14457d);
                if (customAdContainer.getParent() != null) {
                    ((ViewGroup) customAdContainer.getParent()).removeView(customAdContainer);
                }
                addView(customAdContainer);
            }
            m11230a(this.f14457d);
        }
    }
}

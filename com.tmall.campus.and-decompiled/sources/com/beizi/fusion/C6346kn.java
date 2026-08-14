package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.ScrollClickView;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;

/* JADX INFO: renamed from: com.beizi.fusion.kn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6346kn {

    /* JADX INFO: renamed from: k */
    private static AdSpacesBean.BuyerBean.ScrollClickBean f24884k;

    /* JADX INFO: renamed from: a */
    private Context f24885a;

    /* JADX INFO: renamed from: b */
    private int f24886b;

    /* JADX INFO: renamed from: c */
    private int f24887c;

    /* JADX INFO: renamed from: d */
    private d f24888d = null;

    /* JADX INFO: renamed from: e */
    private boolean f24889e = false;

    /* JADX INFO: renamed from: f */
    private int f24890f = 200;

    /* JADX INFO: renamed from: g */
    ScrollClickView f24891g;

    /* JADX INFO: renamed from: h */
    private Boolean f24892h;

    /* JADX INFO: renamed from: i */
    int f24893i;

    /* JADX INFO: renamed from: j */
    int f24894j;

    /* JADX INFO: renamed from: com.beizi.fusion.kn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C6346kn.this.m22610a();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.kn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f24896a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f24897b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ FrameLayout.LayoutParams f24898c;

        public b(int i, int i2, FrameLayout.LayoutParams layoutParams) {
            this.f24896a = i;
            this.f24897b = i2;
            this.f24898c = layoutParams;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            ScrollClickView scrollClickView = C6346kn.this.f24891g;
            if (scrollClickView == null) {
                return;
            }
            scrollClickView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            int measuredWidth = C6346kn.this.f24891g.getMeasuredWidth();
            C6346kn c6346kn = C6346kn.this;
            if (c6346kn.f24894j == 0) {
                c6346kn.f24894j = AbstractC6670vo.m25097a(c6346kn.f24885a, this.f24896a) / 2;
            }
            C6346kn c6346kn2 = C6346kn.this;
            if (c6346kn2.f24893i == 0) {
                c6346kn2.f24893i = AbstractC6670vo.m25097a(c6346kn2.f24885a, this.f24897b) / 2;
            }
            FrameLayout.LayoutParams layoutParams = this.f24898c;
            C6346kn c6346kn3 = C6346kn.this;
            layoutParams.topMargin = c6346kn3.f24894j;
            layoutParams.leftMargin = c6346kn3.f24893i - (measuredWidth / 2);
            c6346kn3.f24891g.setLayoutParams(layoutParams);
            AbstractC6396mh.m23008a("ScrollClickUtil", "topMargin = " + this.f24898c.topMargin + ",leftMargin = " + this.f24898c.leftMargin + ",scrollViewWidthInt = " + measuredWidth);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.kn$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ScrollClickView scrollClickView = C6346kn.this.f24891g;
                if (scrollClickView != null) {
                    scrollClickView.startAnim();
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.kn$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo22374a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);

        /* JADX INFO: renamed from: b */
        void mo22375b();
    }

    public C6346kn(Context context) {
        this.f24885a = context;
    }

    /* JADX INFO: renamed from: b */
    public void m22615b(int i) {
        this.f24887c = i;
        m22608c();
    }

    /* JADX INFO: renamed from: c */
    public void m22616c(int i) {
        this.f24886b = i;
    }

    /* JADX INFO: renamed from: c */
    private void m22608c() {
        if (((Boolean) m22607a(this.f24887c).second).booleanValue()) {
            AbstractC6137d9.m20680a(new a(), this.f24886b + (((Integer) r0.first).intValue() * 10));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22612a(AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean) {
        if (scrollClickBean == null) {
            return;
        }
        f24884k = scrollClickBean;
        m22616c(scrollClickBean.getRandomClickTime());
        m22615b(scrollClickBean.getRandomClickNum());
    }

    /* JADX INFO: renamed from: b */
    public void m22614b() {
        this.f24889e = false;
        ScrollClickView scrollClickView = this.f24891g;
        if (scrollClickView != null) {
            scrollClickView.stopAnim();
        }
        this.f24888d = null;
        this.f24885a = null;
        this.f24891g = null;
        this.f24890f = 200;
    }

    /* JADX INFO: renamed from: a */
    public void m22611a(d dVar) {
        this.f24888d = dVar;
    }

    /* JADX INFO: renamed from: a */
    public static Pair m22607a(int i) {
        int iRandom = (int) ((Math.random() * 100.0d) + 1.0d);
        if (iRandom <= i) {
            return new Pair(Integer.valueOf(iRandom), Boolean.TRUE);
        }
        return new Pair(Integer.valueOf(iRandom), Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a */
    public void m22610a() {
        StringBuilder sb = new StringBuilder();
        sb.append("enter callBackShakeHappened and mShakeStateListener != null ? ");
        sb.append(this.f24888d != null);
        sb.append(",!isCallBack = ");
        sb.append(!this.f24889e);
        AbstractC6396mh.m23008a("ScrollClickUtil", sb.toString());
        if (this.f24888d == null || this.f24889e) {
            return;
        }
        AbstractC6396mh.m23008a("ScrollClickUtil", "callback onShakeHappened()");
        this.f24888d.mo22374a("100", BasicPushStatus.SUCCESS_CODE, "105", "206", "100", BasicPushStatus.SUCCESS_CODE, "105", "206");
        this.f24889e = true;
        ScrollClickView scrollClickView = this.f24891g;
        if (scrollClickView != null) {
            scrollClickView.stopAnim();
        }
    }

    /* JADX INFO: renamed from: a */
    public View m22609a(int i, int i2, AdSpacesBean.BuyerBean.ScrollClickPositionBean scrollClickPositionBean) {
        String downloadDetails;
        int i3;
        int i4;
        AbstractC6396mh.m23008a("ScrollClickUtil", "enter getScrollClick");
        if (this.f24885a == null || scrollClickPositionBean == null) {
            return null;
        }
        ScrollClickView scrollClickView = new ScrollClickView(this.f24885a);
        this.f24891g = scrollClickView;
        try {
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = f24884k;
            if (scrollClickBean != null) {
                scrollClickView.setScrollDirection(scrollClickBean.getScrollDirection());
                this.f24891g.setTitleText(f24884k.getTitle());
                this.f24891g.setTitleFont(f24884k.getTitleFont());
                if (!this.f24892h.booleanValue()) {
                    downloadDetails = f24884k.getDetails();
                } else {
                    downloadDetails = f24884k.getDownloadDetails();
                    if (TextUtils.isEmpty(downloadDetails)) {
                        downloadDetails = "下载应用";
                    }
                }
                this.f24891g.setDetailText(downloadDetails);
                this.f24891g.setDetailsFont(f24884k.getDetailsFont());
                AdSpacesBean.BuyerBean.ScrollClickPositionBean position = f24884k.getPosition();
                String width = position.getWidth();
                String height = position.getHeight();
                if (width.endsWith("%")) {
                    i3 = (Integer.parseInt(width.substring(0, width.indexOf("%"))) * i) / 100;
                } else {
                    i3 = Integer.parseInt(width);
                }
                if (height.endsWith("%")) {
                    i4 = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i3) / 100;
                } else {
                    i4 = Integer.parseInt(height);
                }
                this.f24891g.setHandWidth(i3);
                this.f24891g.setScrollbarHeight(i4);
                this.f24891g.buildRealView();
            }
            String top2 = scrollClickPositionBean.getTop();
            String centerX = scrollClickPositionBean.getCenterX();
            if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
                centerX = "50%";
            }
            if (TextUtils.isEmpty(top2) || "0".equals(top2)) {
                top2 = "50%";
            }
            AbstractC6670vo.m25115i(this.f24885a);
            if (centerX.endsWith("%")) {
                this.f24893i = (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * i) / 100;
            } else {
                this.f24893i = Integer.parseInt(centerX);
            }
            if (top2.endsWith("%")) {
                this.f24894j = (Integer.parseInt(top2.substring(0, top2.indexOf("%"))) * i2) / 100;
            } else {
                this.f24894j = Integer.parseInt(top2);
            }
            this.f24893i = AbstractC6670vo.m25097a(this.f24885a, this.f24893i);
            this.f24894j = AbstractC6670vo.m25097a(this.f24885a, this.f24894j);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            AbstractC6396mh.m23008a("ScrollClickUtil", "topInt = " + this.f24894j + ",centerXInt = " + this.f24893i + ",adWidthDp = " + i + ",adHeightDp = " + i2);
            this.f24891g.getViewTreeObserver().addOnGlobalLayoutListener(new b(i2, i, layoutParams));
            this.f24891g.setLayoutParams(layoutParams);
            this.f24891g.postDelayed(new c(), 10L);
        } catch (NumberFormatException unused) {
        }
        return this.f24891g;
    }

    /* JADX INFO: renamed from: a */
    public void m22613a(Boolean bool) {
        this.f24892h = bool;
    }
}

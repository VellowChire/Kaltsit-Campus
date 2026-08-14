package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2300b0;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.common.utils.C2324j0;
import p007cj.mobile.p013jt.common.utils.C2325j1;
import p007cj.mobile.p013jt.common.video.C2390k;
import p007cj.mobile.p013jt.common.video.C2394m;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.AppInformation;
import p007cj.mobile.p013jt.core.modle.C2455a;
import p007cj.mobile.p013jt.core.modle.C2458b0;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2500s;
import p007cj.mobile.p013jt.core.p014ui.gif.RunnableC2567k;
import p007cj.mobile.p013jt.core.utils.C2644l;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.i */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2595i extends FrameLayout implements InterfaceC2571a {

    /* JADX INFO: renamed from: a */
    public final boolean f4074a;

    /* JADX INFO: renamed from: b */
    public final C2468g0 f4075b;

    /* JADX INFO: renamed from: c */
    public final C2644l f4076c;

    /* JADX INFO: renamed from: d */
    public FrameLayout f4077d;

    /* JADX INFO: renamed from: e */
    public C2390k f4078e;

    public AbstractC2595i(Context context, C2468g0 c2468g0, JuTuiAdSlot juTuiAdSlot, C2458b0 c2458b0) {
        super(context);
        this.f4074a = true;
        this.f4075b = c2468g0;
        C2644l c2644l = new C2644l(c2458b0);
        this.f4076c = c2644l;
        c2644l.m1817a(new C2592h(this));
        mo1784c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout, cj.mobile.jt.core.ui.widget.q0] */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.view.ViewGroup, cj.mobile.jt.core.ui.widget.i] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.View, android.view.ViewGroup, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v1, types: [android.view.View, android.widget.FrameLayout] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v39 */
    /* JADX WARN: Type inference failed for: r4v44 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r8v0, types: [cj.mobile.jt.core.utils.l, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: c */
    public void mo1784c() {
        ?? r4;
        FrameLayout.LayoutParams layoutParams;
        C2614q0 c2614q0;
        ?? r8 = this.f4076c;
        Context context = getContext();
        C2468g0 c2468g0 = this.f4075b;
        r8.getClass();
        int i = c2468g0.f3686c.f3761j;
        r8.f4219a = 1.0f;
        C2168a.m1335a("create template view " + i);
        if (i != 13) {
            r4 = 0;
            TextView textView = null;
            switch (i) {
                case 8:
                    ?? c2614q02 = new C2614q0(context);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    int iM1488e = (int) (C2313f1.m1488e(context) * 0.85f);
                    layoutParams2.width = iM1488e;
                    layoutParams2.height = iM1488e;
                    c2614q02.setLayoutParams(layoutParams2);
                    c2614q02.setBgColor("#ffffff");
                    c2614q02.setRadius(6.0f);
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(1);
                    c2614q02.addView(linearLayout);
                    String str = c2468g0.f3685b.f3644e;
                    if (!TextUtils.isEmpty(str)) {
                        textView = new TextView(linearLayout.getContext());
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
                        float f = 6;
                        layoutParams3.leftMargin = C2325j1.m1518a(linearLayout.getContext(), f / r8.f4219a);
                        layoutParams3.topMargin = C2325j1.m1518a(linearLayout.getContext(), f / r8.f4219a);
                        textView.setMaxLines(1);
                        textView.setText(str);
                        textView.setEllipsize(TextUtils.TruncateAt.END);
                        textView.setTextColor(Color.parseColor("#FF000000"));
                        textView.setTextSize(12.0f / r8.f4219a);
                        linearLayout.addView(textView, layoutParams3);
                    }
                    if (textView != null) {
                        textView.setTextColor(-16777216);
                        textView.setTextSize(18.0f / r8.f4219a);
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                        marginLayoutParams.topMargin = (int) (((16.0f / r8.f4219a) * context.getResources().getDisplayMetrics().density) + 0.5f);
                        marginLayoutParams.leftMargin = (int) (((10.0f / r8.f4219a) * context.getResources().getDisplayMetrics().density) + 0.5f);
                        textView.setLayoutParams(marginLayoutParams);
                    }
                    int iM1518a = ((int) (iM1488e / linearLayout.getContext().getResources().getDisplayMetrics().density)) - C2325j1.m1518a(linearLayout.getContext(), 6.0f);
                    int i2 = (iM1518a * 9) / 16;
                    C2455a c2455a = c2468g0.f3685b;
                    if (2 == c2455a.f3640a) {
                        C2390k c2390kM1812a = r8.m1812a(linearLayout, c2455a.f3651l, c2455a.f3650k, iM1518a, i2, 10);
                        C2394m config = c2390kM1812a.getConfig();
                        C2500s c2500s = c2468g0.f3686c;
                        config.f3436b = c2500s.f3771t;
                        config.f3438d = c2500s.f3770s;
                        c2390kM1812a.m1591a(config);
                        c2390kM1812a.m1590a((int) (16.0f / r8.f4219a), 0);
                    } else {
                        RunnableC2567k runnableC2567kM1813a = r8.m1813a(linearLayout, c2455a.f3647h, iM1518a, i2, 10);
                        if (runnableC2567kM1813a != null) {
                            runnableC2567kM1813a.setBackgroundColor(Color.parseColor("#88000000"));
                            ((ViewGroup.MarginLayoutParams) runnableC2567kM1813a.getLayoutParams()).topMargin = (int) (((16.0f / r8.f4219a) * context.getResources().getDisplayMetrics().density) + 0.5f);
                            runnableC2567kM1813a.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                        }
                    }
                    C2455a c2455a2 = c2468g0.f3685b;
                    if (c2455a2.f3649j == null) {
                        String str2 = c2455a2.f3645f;
                        if (!TextUtils.isEmpty(str2)) {
                            TextView textView2 = new TextView(linearLayout.getContext());
                            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
                            float f2 = 10;
                            layoutParams4.leftMargin = C2325j1.m1518a(linearLayout.getContext(), f2 / r8.f4219a);
                            layoutParams4.topMargin = C2325j1.m1518a(linearLayout.getContext(), f2 / r8.f4219a);
                            textView2.setText(str2);
                            textView2.setMaxLines(1);
                            textView2.setEllipsize(TextUtils.TruncateAt.END);
                            textView2.setTextColor(Color.parseColor("#FF888888"));
                            textView2.setTextSize(11.0f / r8.f4219a);
                            linearLayout.addView(textView2, layoutParams4);
                        }
                    } else {
                        LinearLayout linearLayout2 = new LinearLayout(c2614q02.getContext());
                        linearLayout2.setOrientation(1);
                        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
                        layoutParams5.gravity = 81;
                        layoutParams5.leftMargin = C2325j1.m1518a(linearLayout2.getContext(), 10.0f / r8.f4219a);
                        layoutParams5.rightMargin = C2325j1.m1518a(linearLayout2.getContext(), 10.0f / r8.f4219a);
                        layoutParams5.bottomMargin = C2325j1.m1518a(linearLayout2.getContext(), 60.0f / r8.f4219a);
                        String str3 = c2468g0.f3685b.f3648i;
                        if (!TextUtils.isEmpty(str3)) {
                            ImageView imageView = new ImageView(linearLayout2.getContext());
                            if (!TextUtils.isEmpty(str3)) {
                                C2324j0 c2324j0M1511a = C2324j0.m1511a();
                                c2324j0M1511a.getClass();
                                c2324j0M1511a.m1514a(str3, imageView, new C2300b0(imageView));
                            }
                            LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(C2325j1.m1518a(linearLayout2.getContext(), 44.0f / r8.f4219a), C2325j1.m1518a(linearLayout2.getContext(), 44.0f / r8.f4219a));
                            layoutParams6.gravity = 17;
                            linearLayout2.addView(imageView, layoutParams6);
                        }
                        String appPackageName = c2468g0.f3685b.f3645f;
                        AppInformation appInformation = c2468g0.f3689f;
                        if (appInformation != null && !TextUtils.isEmpty(appInformation.getAppPackageName())) {
                            appPackageName = c2468g0.f3689f.getAppPackageName();
                        }
                        if (!TextUtils.isEmpty(appPackageName)) {
                            TextView textView3 = new TextView(linearLayout2.getContext());
                            LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, -2);
                            layoutParams7.topMargin = C2325j1.m1518a(linearLayout2.getContext(), 3.0f / r8.f4219a);
                            textView3.setGravity(17);
                            textView3.setText(appPackageName);
                            textView3.setTextSize(13.0f / r8.f4219a);
                            textView3.setTextColor(Color.parseColor("#FF000000"));
                            linearLayout2.addView(textView3, layoutParams7);
                        }
                        c2614q02.addView(linearLayout2, layoutParams5);
                    }
                    String str4 = c2468g0.f3689f != null ? "立即下载" : "查看详情";
                    TextView textView4 = new TextView(c2614q02.getContext());
                    FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, C2325j1.m1518a(c2614q02.getContext(), 44.0f / r8.f4219a));
                    layoutParams8.gravity = 80;
                    layoutParams8.rightMargin = C2325j1.m1518a(c2614q02.getContext(), 10.0f / r8.f4219a);
                    layoutParams8.leftMargin = C2325j1.m1518a(c2614q02.getContext(), 10.0f / r8.f4219a);
                    layoutParams8.bottomMargin = C2325j1.m1518a(c2614q02.getContext(), 10.0f / r8.f4219a);
                    textView4.setText(str4);
                    textView4.setTextColor(Color.parseColor("#FF333333"));
                    textView4.setTextSize(16.0f / r8.f4219a);
                    textView4.setGravity(17);
                    textView4.setBackgroundResource(C1244R.drawable.jutui_cta_bg);
                    c2614q02.addView(textView4, layoutParams8);
                    r8.m1815a(c2614q02, c2468g0, 16);
                    r8.m1816a(c2614q02, c2468g0.f3685b.f3642c, C2325j1.m1518a(c2614q02.getContext(), 10.0f), C2325j1.m1518a(c2614q02.getContext(), 56.0f / r8.f4219a));
                    r4 = c2614q02;
                    break;
                case 9:
                    ?? frameLayout = new FrameLayout(context);
                    FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -1);
                    int iM1488e2 = C2313f1.m1488e(context);
                    C2500s c2500s2 = c2468g0.f3686c;
                    int i3 = c2500s2.f3759h;
                    int i4 = i3 == 0 ? 16 : i3;
                    int i5 = c2500s2.f3760i;
                    int i6 = (i4 * iM1488e2) / (i5 != 0 ? i5 : 9);
                    layoutParams9.width = iM1488e2;
                    layoutParams9.height = i6;
                    frameLayout.setBackgroundColor(0);
                    frameLayout.setLayoutParams(layoutParams9);
                    FrameLayout frameLayout2 = new FrameLayout(context);
                    FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams10.gravity = 17;
                    frameLayout2.setLayoutParams(layoutParams10);
                    float f3 = iM1488e2 / frameLayout.getContext().getResources().getDisplayMetrics().density;
                    float f4 = i6 / frameLayout.getContext().getResources().getDisplayMetrics().density;
                    C2455a c2455a3 = c2468g0.f3685b;
                    if (2 == c2455a3.f3640a) {
                        layoutParams = layoutParams10;
                        C2390k c2390kM1812a2 = r8.m1812a(frameLayout2, c2455a3.f3651l, c2455a3.f3650k, 0.0f, 0.0f, 0);
                        C2394m config2 = c2390kM1812a2.getConfig();
                        C2500s c2500s3 = c2468g0.f3686c;
                        config2.f3436b = c2500s3.f3771t;
                        config2.f3438d = c2500s3.f3770s;
                        c2390kM1812a2.m1591a(config2);
                        c2390kM1812a2.m1590a((int) (22.0f / r8.f4219a), 0);
                    } else {
                        layoutParams = layoutParams10;
                        r8.m1813a(frameLayout2, c2455a3.f3647h, f3, f4, 0).setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                    r8.m1815a(frameLayout2, c2468g0, 22);
                    r8.m1816a(frameLayout2, c2468g0.f3685b.f3642c, C2325j1.m1518a(frameLayout2.getContext(), 10.0f), C2325j1.m1518a(frameLayout2.getContext(), 10.0f));
                    frameLayout.addView(frameLayout2, layoutParams);
                    r4 = frameLayout;
                    break;
                case 10:
                    C2614q0 c2614q03 = new C2614q0(context);
                    FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams(-1, -1);
                    int iM1488e3 = (int) (C2313f1.m1488e(context) * 0.85f);
                    C2500s c2500s4 = c2468g0.f3686c;
                    int i7 = c2500s4.f3759h;
                    int i8 = i7 == 0 ? 16 : i7;
                    int i9 = c2500s4.f3760i;
                    int i10 = (i8 * iM1488e3) / (i9 != 0 ? i9 : 9);
                    layoutParams11.width = iM1488e3;
                    layoutParams11.height = i10;
                    c2614q03.setBgColor("#7f000000");
                    c2614q03.setRadius(5.0f);
                    c2614q03.setLayoutParams(layoutParams11);
                    float f5 = iM1488e3 / c2614q03.getContext().getResources().getDisplayMetrics().density;
                    float f6 = i10 / c2614q03.getContext().getResources().getDisplayMetrics().density;
                    C2455a c2455a4 = c2468g0.f3685b;
                    if (2 == c2455a4.f3640a) {
                        C2390k c2390kM1812a3 = r8.m1812a(c2614q03, c2455a4.f3651l, c2455a4.f3650k, 0.0f, 0.0f, 0);
                        C2394m config3 = c2390kM1812a3.getConfig();
                        C2500s c2500s5 = c2468g0.f3686c;
                        config3.f3436b = c2500s5.f3771t;
                        config3.f3438d = c2500s5.f3770s;
                        c2390kM1812a3.m1591a(config3);
                        c2390kM1812a3.m1590a((int) (22.0f / r8.f4219a), 0);
                        c2614q0 = c2614q03;
                    } else {
                        C2614q0 c2614q04 = c2614q03;
                        RunnableC2567k runnableC2567kM1813a2 = r8.m1813a(c2614q04, c2455a4.f3647h, f5, f6, 0);
                        c2614q0 = c2614q04;
                        if (runnableC2567kM1813a2 != null) {
                            runnableC2567kM1813a2.setRoundEnabled(true);
                            runnableC2567kM1813a2.setCornerRadiusDp(5.0f);
                            runnableC2567kM1813a2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                            c2614q0 = c2614q04;
                        }
                    }
                    r8.m1815a(c2614q0, c2468g0, 22);
                    r8.m1816a(c2614q0, c2468g0.f3685b.f3642c, C2325j1.m1518a(c2614q0.getContext(), 10.0f), C2325j1.m1518a(c2614q0.getContext(), 10.0f));
                    r4 = c2614q0;
                    break;
            }
        } else {
            ?? frameLayout3 = new FrameLayout(context);
            FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams(-1, -1);
            int iM1488e4 = C2313f1.m1488e(context);
            int iM1487d = C2313f1.m1487d(context);
            layoutParams12.width = iM1488e4;
            layoutParams12.height = iM1487d;
            frameLayout3.setBackgroundColor(-16777216);
            frameLayout3.setLayoutParams(layoutParams12);
            RunnableC2567k runnableC2567k = new RunnableC2567k(context);
            FrameLayout.LayoutParams layoutParams13 = new FrameLayout.LayoutParams(-1, -2);
            layoutParams13.gravity = 17;
            runnableC2567k.setLayoutParams(layoutParams13);
            runnableC2567k.setScaleType(ImageView.ScaleType.FIT_CENTER);
            runnableC2567k.setAdjustViewBounds(true);
            String str5 = c2468g0.f3685b.f3647h;
            if (!TextUtils.isEmpty(str5)) {
                C2324j0 c2324j0M1511a2 = C2324j0.m1511a();
                c2324j0M1511a2.getClass();
                c2324j0M1511a2.m1514a(str5, runnableC2567k, new C2300b0(runnableC2567k));
            }
            frameLayout3.addView(runnableC2567k, layoutParams13);
            r4 = frameLayout3;
        }
        if (r4 != 0) {
            addView(r4);
            this.f4077d = r4;
        }
    }

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public View getAdView() {
        return this.f4077d;
    }

    public abstract /* synthetic */ View getHotRegionView();

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public ViewGroup getRoot() {
        return this;
    }

    public abstract /* synthetic */ C2630y0 getShakeView();

    @Override // p007cj.mobile.p013jt.core.p014ui.widget.InterfaceC2571a
    public C2390k getVideoView() {
        return this.f4078e;
    }
}

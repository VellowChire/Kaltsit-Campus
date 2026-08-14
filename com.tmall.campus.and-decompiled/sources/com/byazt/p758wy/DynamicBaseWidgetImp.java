package com.byazt.p758wy;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.byazt.p265ar.C7040fo;
import com.byazt.p265ar.C7043mj;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p446is.InteractViewContainer;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8829td;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10784fo;
import com.byazt.p772xn.InterfaceC10787h;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p777xt.C10832g;
import com.byazt.p797yu.GifView;
import com.byazt.p823zt.C11192a;
import com.byazt.p823zt.C11194fo;
import com.byazt.p823zt.C11200w;
import com.byazt.p823zt.C11201y;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 954})
public class DynamicBaseWidgetImp extends DynamicBaseWidget {

    /* JADX INFO: renamed from: c */
    public static String f48234c = "";

    /* JADX INFO: renamed from: a */
    public Runnable f48235a;

    /* JADX INFO: renamed from: cp */
    public ImageView f48236cp;

    /* JADX INFO: renamed from: ot */
    public volatile boolean f48237ot;

    /* JADX INFO: renamed from: tn */
    public InteractViewContainer f48238tn;

    /* JADX INFO: renamed from: vf */
    public Runnable f48239vf;

    public DynamicBaseWidgetImp(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48237ot = true;
        setTag(Integer.valueOf(getClickArea()));
        String type = c7047y.m27459fo().getType();
        if ("logo-union".equals(type)) {
            dynamicRootView.setLogoUnionHeight(this.f48230y - ((int) C11201y.m54956vf(context, this.f48221l.m27124a() + this.f48221l.m27182vf())));
        } else if ("scoreCountWithIcon".equals(type)) {
            dynamicRootView.setScoreCountWithIcon(this.f48230y - ((int) C11201y.m54956vf(context, this.f48221l.m27124a() + this.f48221l.m27182vf())));
        }
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
    }

    @Override // com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject jSONObjectOptJSONObject;
        View view = this.f48222lg;
        final View view2 = view;
        if (view == null) {
            view2 = this;
        }
        setContentDescription(this.f48220ju.m27478vf(this.f48221l.m27178td()));
        String strM27144gq = this.f48221l.m27144gq();
        String strM52017ww = null;
        String strM51701vf = (TextUtils.isEmpty(strM27144gq) || (dynamicRootView = this.f48217h) == null || dynamicRootView.getRenderRequest() == null || this.f48217h.getRenderRequest().m52000i() == null || (jSONObjectOptJSONObject = this.f48217h.getRenderRequest().m52000i().optJSONObject("creative")) == null) ? null : m51701vf(jSONObjectOptJSONObject.opt(strM27144gq));
        if (TextUtils.isEmpty(strM51701vf)) {
            strM51701vf = this.f48221l.m27168ot();
        }
        if (this.f48221l.m27129c()) {
            C9914vf.m47892vf().m47895i().from(this.f48221l.f28595a).type(2).converter(new C10606t(this.f48231z, this.f48221l.m27179tn())).mo35634to(new C10605a(view2, this));
        } else if (!TextUtils.isEmpty(strM51701vf)) {
            if (!strM51701vf.startsWith("http:") && !strM51701vf.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.f48217h;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    strM52017ww = this.f48217h.getRenderRequest().m52017ww();
                }
                strM51701vf = C10832g.m52934a(strM51701vf, strM52017ww);
            }
            InterfaceC10787h interfaceC10787hType = C9914vf.m47892vf().m47895i().from(strM51701vf).type(2);
            m51705vf(interfaceC10787hType);
            if (!C8046dt.m36050vf()) {
                if ((view2 instanceof FrameLayout) && TextUtils.equals(this.f48220ju.m27459fo().getType(), "vessel")) {
                    if (C11194fo.m54930a(strM51701vf)) {
                        this.f48236cp = new GifView(this.f48231z);
                    } else {
                        this.f48236cp = new ImageView(this.f48231z);
                    }
                    ((FrameLayout) view2).addView(this.f48236cp, new FrameLayout.LayoutParams(-1, -1));
                    interfaceC10787hType.type(3).mo35635to(new InterfaceC10782e() { // from class: com.byazt.wy.DynamicBaseWidgetImp.1
                        @Override // com.byazt.p772xn.InterfaceC10782e
                        public void onFailed(int i, String str, Throwable th) {
                        }

                        @Override // com.byazt.p772xn.InterfaceC10782e
                        public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                            Object result = interfaceC10800qa.getResult();
                            if (result instanceof byte[]) {
                                DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                                C11200w.m54942a(DynamicBaseWidgetImp.this.f48236cp, (byte[]) result, dynamicBaseWidgetImp.f48223mj, dynamicBaseWidgetImp.f48230y);
                            }
                        }
                    }, 4);
                } else {
                    m51706vf(interfaceC10787hType, view2);
                }
            } else {
                interfaceC10787hType.mo35634to(new C10607vf(view2, this.f48217h, this.f48220ju));
            }
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view2.setBackground(backgroundDrawable);
        }
        if (this.f48221l.m27159mg() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.byazt.wy.DynamicBaseWidgetImp.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (DynamicBaseWidgetImp.this.f48221l.m27188xj() > 0) {
                            DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                            Drawable drawableM51697a = dynamicBaseWidgetImp.m51697a(dynamicBaseWidgetImp.f48217h.getBgMaterialCenterCalcColor().get(Integer.valueOf(DynamicBaseWidgetImp.this.f48221l.m27188xj())));
                            if (drawableM51697a == null) {
                                DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                                drawableM51697a = dynamicBaseWidgetImp2.m51689vf(true, dynamicBaseWidgetImp2.f48217h.getBgMaterialCenterCalcColor().get(Integer.valueOf(DynamicBaseWidgetImp.this.f48221l.m27188xj())));
                            }
                            if (drawableM51697a != null) {
                                view2.setBackground(drawableM51697a);
                                return;
                            }
                            View view3 = view2;
                            DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                            view3.setBackground(dynamicBaseWidgetImp3.m51689vf(true, dynamicBaseWidgetImp3.f48217h.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.f48221l.m27159mg() * 1000.0d));
        }
        View view3 = this.f48222lg;
        if (view3 != null) {
            view3.setPadding((int) C11201y.m54956vf(this.f48231z, this.f48221l.m27176t()), (int) C11201y.m54956vf(this.f48231z, this.f48221l.m27124a()), (int) C11201y.m54956vf(this.f48231z, this.f48221l.m27136dt()), (int) C11201y.m54956vf(this.f48231z, this.f48221l.m27182vf()));
        }
        if (this.f48225qa || this.f48221l.m27146h() > 0.0d) {
            setShouldInvisible(true);
            view2.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    /* JADX INFO: renamed from: com.byazt.wy.DynamicBaseWidgetImp$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 65, 1735})
    public static class C10606t implements InterfaceC10784fo {

        /* JADX INFO: renamed from: a */
        public final int f48252a;

        /* JADX INFO: renamed from: vf */
        public final WeakReference<Context> f48253vf;

        public C10606t(Context context, int i) {
            this.f48253vf = new WeakReference<>(context);
            this.f48252a = i;
        }

        @Override // com.byazt.p772xn.InterfaceC10784fo
        public Bitmap coverterTo(Bitmap bitmap) {
            Context context = this.f48253vf.get();
            if (context != null) {
                return C11192a.m54927vf(context, bitmap, this.f48252a);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.wy.DynamicBaseWidgetImp$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 65, 1734})
    public static class C10605a implements InterfaceC10782e<Bitmap> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<DynamicBaseWidget> f48250a;

        /* JADX INFO: renamed from: vf */
        public final WeakReference<View> f48251vf;

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onFailed(int i, String str, Throwable th) {
        }

        public C10605a(View view, DynamicBaseWidget dynamicBaseWidget) {
            this.f48251vf = new WeakReference<>(view);
            this.f48250a = new WeakReference<>(dynamicBaseWidget);
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
            Bitmap result;
            DynamicBaseWidget dynamicBaseWidget;
            View view = this.f48251vf.get();
            if (view == null || (result = interfaceC10800qa.getResult()) == null || interfaceC10800qa.getOriginResult() == null || (dynamicBaseWidget = this.f48250a.get()) == null) {
                return;
            }
            view.setBackground(dynamicBaseWidget.mo51692vf(result));
        }
    }

    /* JADX INFO: renamed from: com.byazt.wy.DynamicBaseWidgetImp$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 65, 2435})
    public static class C10607vf implements InterfaceC10782e<Bitmap> {

        /* JADX INFO: renamed from: a */
        public final WeakReference<DynamicRootView> f48254a;

        /* JADX INFO: renamed from: t */
        public final C7047y f48255t;

        /* JADX INFO: renamed from: vf */
        public final WeakReference<View> f48256vf;

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onFailed(int i, String str, Throwable th) {
        }

        public C10607vf(View view, DynamicRootView dynamicRootView, C7047y c7047y) {
            this.f48256vf = new WeakReference<>(view);
            this.f48254a = new WeakReference<>(dynamicRootView);
            this.f48255t = c7047y;
        }

        @Override // com.byazt.p772xn.InterfaceC10782e
        public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
            View view = this.f48256vf.get();
            if (!C8046dt.m36050vf()) {
                DynamicRootView dynamicRootView = this.f48254a.get();
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().m52016w()) && !"splash_ad".equals(dynamicRootView.getRenderRequest().m52016w())) {
                    view.setBackground(new BitmapDrawable(interfaceC10800qa.getResult()));
                    return;
                } else {
                    view.setBackground(new BitmapDrawable(interfaceC10800qa.getResult()));
                    return;
                }
            }
            if (view == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(interfaceC10800qa.getResult()));
            C7047y c7047y = this.f48255t;
            if (c7047y == null || c7047y.m27459fo() == null || 6 != this.f48255t.m27459fo().m27116vf() || view.getBackground() == null) {
                return;
            }
            view.getBackground().setAutoMirrored(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    private String m51701vf(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return m51701vf(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return m51701vf((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m51706vf(InterfaceC10787h interfaceC10787h, final View view) {
        interfaceC10787h.mo35634to(new InterfaceC10782e<Bitmap>() { // from class: com.byazt.wy.DynamicBaseWidgetImp.3
            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onFailed(int i, String str, Throwable th) {
            }

            @Override // com.byazt.p772xn.InterfaceC10782e
            public void onSuccess(InterfaceC10800qa<Bitmap> interfaceC10800qa) {
                DynamicRootView dynamicRootView = DynamicBaseWidgetImp.this.f48217h;
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().m52016w()) && !"splash_ad".equals(DynamicBaseWidgetImp.this.f48217h.getRenderRequest().m52016w())) {
                    view.setBackground(new BitmapDrawable(interfaceC10800qa.getResult()));
                } else {
                    if (C8046dt.m36050vf()) {
                        view.setBackground(new C10627vf(interfaceC10800qa.getResult(), ((DynamicRoot) DynamicBaseWidgetImp.this.f48217h.getChildAt(0)).f48280vf));
                        return;
                    }
                    view.setBackground(new BitmapDrawable(interfaceC10800qa.getResult()));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public Drawable m51697a(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String string = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i));
                } else if (jSONArray.getString(i).endsWith("deg")) {
                    string = jSONArray.getString(i);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = C7043mj.m27123vf(((String) arrayList.get(i2)).substring(0, 7));
            }
            GradientDrawable gradientDrawableMo51691vf = mo51691vf(m51690vf(string), iArr);
            gradientDrawableMo51691vf.setShape(0);
            gradientDrawableMo51691vf.setCornerRadius(C11201y.m54956vf(this.f48231z, this.f48221l.m27156lg()));
            return gradientDrawableMo51691vf;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m51705vf(InterfaceC10787h interfaceC10787h) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            interfaceC10787h.config(Bitmap.Config.ARGB_8888);
        }
    }

    private static String getBuildModel() {
        try {
            f48234c = C8829td.m41153vf();
        } catch (Throwable unused) {
            f48234c = Build.MODEL;
        }
        if (TextUtils.isEmpty(f48234c)) {
            f48234c = Build.MODEL;
        }
        return f48234c;
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View view = this.f48222lg;
        View view2 = view;
        if (view == null) {
            view2 = this;
        }
        double dM27259c = this.f48220ju.m27459fo().m27112i().m27259c();
        if (dM27259c < 90.0d && dM27259c > 0.0d) {
            C8811fo.m40998a().postDelayed(new Runnable() { // from class: com.byazt.wy.DynamicBaseWidgetImp.4
                @Override // java.lang.Runnable
                public void run() {
                    DynamicBaseWidgetImp.this.setVisibility(8);
                }
            }, (long) (dM27259c * 1000.0d));
        }
        m51702vf(this.f48220ju.m27459fo().m27112i().m27398tn(), view2);
        if (!TextUtils.isEmpty(this.f48221l.m27158m())) {
            m51698g();
        }
        super.onAttachedToWindow();
    }

    /* JADX INFO: renamed from: vf */
    private void m51702vf(double d, final View view) {
        if (d > 0.0d) {
            C8811fo.m40998a().postDelayed(new Runnable() { // from class: com.byazt.wy.DynamicBaseWidgetImp.5
                @Override // java.lang.Runnable
                public void run() {
                    if (DynamicBaseWidgetImp.this.f48220ju.m27459fo().m27112i().m27404ud() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    DynamicBaseWidgetImp.this.setVisibility(0);
                }
            }, (long) (d * 1000.0d));
        }
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.f48239vf);
            removeCallbacks(this.f48235a);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51703vf(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) instanceof InteractViewContainer) {
                viewGroup.removeViewAt(i);
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m51698g() {
        if (this.f48237ot) {
            int iM27192yq = this.f48221l.m27192yq();
            int iM27138em = this.f48221l.m27138em();
            Runnable runnable = new Runnable() { // from class: com.byazt.wy.DynamicBaseWidgetImp.6
                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = DynamicBaseWidgetImp.this.f48217h;
                    if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null) {
                        C10653ju renderRequest = DynamicBaseWidgetImp.this.f48217h.getRenderRequest();
                        C7040fo c7040fo = new C7040fo();
                        c7040fo.m27103vf(renderRequest.m51994cz());
                        c7040fo.m27092a(renderRequest.m52001jq());
                        c7040fo.m27100t(renderRequest.m52013tn());
                        c7040fo.m27104vf(renderRequest.m51992c());
                        c7040fo.m27093a(renderRequest.m52007ot());
                        c7040fo.m27101t(renderRequest.m51993cp());
                        c7040fo.m27095dt(renderRequest.m52008p());
                        c7040fo.m27097i(renderRequest.m51996e());
                        DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                        DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp.f48238tn = new InteractViewContainer(dynamicBaseWidgetImp2.f48231z, dynamicBaseWidgetImp2, dynamicBaseWidgetImp2.f48221l, c7040fo, renderRequest);
                    } else {
                        DynamicBaseWidgetImp dynamicBaseWidgetImp3 = DynamicBaseWidgetImp.this;
                        DynamicBaseWidgetImp dynamicBaseWidgetImp4 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp3.f48238tn = new InteractViewContainer(dynamicBaseWidgetImp4.f48231z, dynamicBaseWidgetImp4, dynamicBaseWidgetImp4.f48221l);
                    }
                    DynamicBaseWidgetImp dynamicBaseWidgetImp5 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp5.m51684a(dynamicBaseWidgetImp5.f48238tn);
                    if (DynamicBaseWidgetImp.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) DynamicBaseWidgetImp.this.getParent()).setClipChildren(false);
                    }
                    DynamicBaseWidgetImp.this.setClipChildren(false);
                    DynamicBaseWidgetImp.this.f48238tn.setTag(2);
                    DynamicBaseWidgetImp dynamicBaseWidgetImp6 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp6.m51703vf((ViewGroup) dynamicBaseWidgetImp6);
                    DynamicBaseWidgetImp dynamicBaseWidgetImp7 = DynamicBaseWidgetImp.this;
                    dynamicBaseWidgetImp7.addView(dynamicBaseWidgetImp7.f48238tn, new FrameLayout.LayoutParams(-1, -1));
                    DynamicBaseWidgetImp.this.f48238tn.m38486t();
                }
            };
            this.f48239vf = runnable;
            postDelayed(runnable, ((long) iM27192yq) * 1000);
            if (this.f48221l.m27149if() || iM27138em >= Integer.MAX_VALUE || iM27192yq >= iM27138em) {
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.byazt.wy.DynamicBaseWidgetImp.7
                @Override // java.lang.Runnable
                public void run() {
                    DynamicBaseWidgetImp dynamicBaseWidgetImp = DynamicBaseWidgetImp.this;
                    if (dynamicBaseWidgetImp.f48238tn != null) {
                        dynamicBaseWidgetImp.f48237ot = false;
                        DynamicBaseWidgetImp.this.f48238tn.m38484dt();
                        DynamicBaseWidgetImp.this.f48238tn.setVisibility(4);
                        DynamicBaseWidgetImp dynamicBaseWidgetImp2 = DynamicBaseWidgetImp.this;
                        dynamicBaseWidgetImp2.removeView(dynamicBaseWidgetImp2.f48238tn);
                    }
                }
            };
            this.f48235a = runnable2;
            postDelayed(runnable2, ((long) iM27138em) * 1000);
        }
    }
}

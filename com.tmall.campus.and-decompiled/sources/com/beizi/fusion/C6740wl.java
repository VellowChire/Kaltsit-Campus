package com.beizi.fusion;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.wl */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6740wl {

    /* JADX INFO: renamed from: a */
    private Context f27391a;

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.RegionalClickViewBean f27392b;

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.RegionalClickViewBean f27393c;

    /* JADX INFO: renamed from: d */
    private c f27394d = null;

    /* JADX INFO: renamed from: e */
    private AdSpacesBean.BuyerBean.PercentPositionBean f27395e;

    /* JADX INFO: renamed from: f */
    private String f27396f;

    /* JADX INFO: renamed from: g */
    private String f27397g;

    /* JADX INFO: renamed from: h */
    private double f27398h;

    /* JADX INFO: renamed from: i */
    private String f27399i;

    /* JADX INFO: renamed from: j */
    private int f27400j;

    /* JADX INFO: renamed from: com.beizi.fusion.wl$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f27401a;

        /* JADX INFO: renamed from: b */
        float f27402b;

        /* JADX INFO: renamed from: c */
        float f27403c;

        /* JADX INFO: renamed from: d */
        float f27404d;

        /* JADX INFO: renamed from: e */
        float f27405e;

        /* JADX INFO: renamed from: f */
        float f27406f;

        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f27401a = motionEvent.getX();
                this.f27402b = motionEvent.getY();
                this.f27403c = motionEvent.getRawX();
                this.f27404d = motionEvent.getRawY();
                this.f27405e = motionEvent.getX();
                this.f27406f = motionEvent.getY();
            } else if (action != 1) {
                if (action == 2) {
                    this.f27405e = motionEvent.getX();
                    this.f27406f = motionEvent.getY();
                }
            } else if (Math.abs(this.f27405e - this.f27401a) <= 15.0f && Math.abs(this.f27406f - this.f27402b) <= 15.0f && C6740wl.this.f27394d != null) {
                C6740wl.this.f27394d.mo19096a(String.valueOf(this.f27401a), String.valueOf(this.f27402b), String.valueOf(this.f27403c), String.valueOf(this.f27404d), String.valueOf(this.f27401a), String.valueOf(this.f27402b), String.valueOf(this.f27403c), String.valueOf(this.f27404d));
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.wl$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f27408a;

        /* JADX INFO: renamed from: b */
        float f27409b;

        /* JADX INFO: renamed from: c */
        float f27410c;

        /* JADX INFO: renamed from: d */
        float f27411d;

        /* JADX INFO: renamed from: e */
        float f27412e;

        /* JADX INFO: renamed from: f */
        float f27413f;

        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f27408a = motionEvent.getX();
                this.f27409b = motionEvent.getY();
                this.f27410c = motionEvent.getRawX();
                this.f27411d = motionEvent.getRawY();
                this.f27412e = motionEvent.getX();
                this.f27413f = motionEvent.getY();
            } else if (action != 1) {
                if (action == 2) {
                    this.f27412e = motionEvent.getX();
                    this.f27413f = motionEvent.getY();
                }
            } else if (Math.abs(this.f27412e - this.f27408a) <= 15.0f && Math.abs(this.f27413f - this.f27409b) <= 15.0f && C6740wl.this.f27394d != null) {
                C6740wl.this.f27394d.mo19096a(String.valueOf(this.f27408a), String.valueOf(this.f27409b), String.valueOf(this.f27410c), String.valueOf(this.f27411d), String.valueOf(this.f27408a), String.valueOf(this.f27409b), String.valueOf(this.f27410c), String.valueOf(this.f27411d));
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.wl$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo19096a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    public C6740wl(Context context, AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickViewBean, String str, boolean z) {
        this.f27396f = null;
        this.f27397g = null;
        this.f27398h = 0.0d;
        this.f27399i = null;
        this.f27400j = 0;
        try {
            this.f27391a = context;
            this.f27392b = regionalClickViewBean;
            AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean orderDataRegionalClickViewBeanM25482a = m25482a(regionalClickViewBean.getOrderData(), str);
            if (orderDataRegionalClickViewBeanM25482a != null && orderDataRegionalClickViewBeanM25482a.getRegionalClickView() != null) {
                this.f27393c = orderDataRegionalClickViewBeanM25482a.getRegionalClickView();
            }
            AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickViewBean2 = this.f27393c;
            if (regionalClickViewBean2 != null) {
                if (z) {
                    String downloadTitle = regionalClickViewBean2.getDownloadTitle();
                    this.f27399i = downloadTitle;
                    if (TextUtils.isEmpty(downloadTitle)) {
                        this.f27399i = "点击下载应用";
                    }
                } else {
                    this.f27399i = regionalClickViewBean2.getTitle();
                }
                this.f27395e = this.f27393c.getPosition();
                this.f27396f = this.f27393c.getTitleColor();
                this.f27397g = this.f27393c.getBackgroundColor();
                this.f27398h = this.f27393c.getBackgroundAlpha();
                this.f27400j = this.f27393c.getIsDisableClick();
            } else {
                AdSpacesBean.BuyerBean.RegionalClickViewBean regionalClickViewBean3 = this.f27392b;
                if (regionalClickViewBean3 != null) {
                    if (z) {
                        String downloadTitle2 = regionalClickViewBean3.getDownloadTitle();
                        this.f27399i = downloadTitle2;
                        if (TextUtils.isEmpty(downloadTitle2)) {
                            this.f27399i = "点击下载应用";
                        }
                    } else {
                        this.f27399i = regionalClickViewBean3.getTitle();
                    }
                    this.f27395e = this.f27392b.getPosition();
                    this.f27396f = this.f27392b.getTitleColor();
                    this.f27397g = this.f27392b.getBackgroundColor();
                    this.f27398h = this.f27392b.getBackgroundAlpha();
                    this.f27400j = this.f27392b.getIsDisableClick();
                }
            }
            if (TextUtils.isEmpty(this.f27399i)) {
                this.f27399i = "点击跳转网页或第三方应用";
            }
            if (TextUtils.isEmpty(this.f27397g)) {
                this.f27397g = "#3976FF";
            }
            if (TextUtils.isEmpty(this.f27396f)) {
                this.f27396f = "#FFFFFF";
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m25489b(ViewGroup viewGroup) {
        if (viewGroup != null) {
            try {
                if (this.f27391a == null) {
                    return;
                }
                TextView textView = new TextView(this.f27391a);
                textView.setVisibility(0);
                textView.setLines(1);
                textView.setGravity(17);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                if (this.f27400j == 0) {
                    textView.setOnTouchListener(new a());
                }
                if (!TextUtils.isEmpty(this.f27399i)) {
                    textView.setText(this.f27399i);
                }
                if (TextUtils.isEmpty(this.f27396f)) {
                    this.f27396f = "#FFFFFF";
                }
                if (!TextUtils.isEmpty(this.f27396f) && this.f27396f.startsWith("#")) {
                    textView.setTextColor(Color.parseColor(this.f27396f));
                }
                if (TextUtils.isEmpty(this.f27397g)) {
                    this.f27397g = "#80000000";
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                if (!TextUtils.isEmpty(this.f27397g) && this.f27397g.startsWith("#")) {
                    gradientDrawable.setColor(Color.parseColor(this.f27397g));
                }
                double d = this.f27398h;
                if (d > 0.0d) {
                    gradientDrawable.setAlpha((int) (d * 255.0d));
                }
                gradientDrawable.setCornerRadius(AbstractC6181eq.m21113a(this.f27391a, 7.0f));
                textView.setBackgroundDrawable(gradientDrawable);
                int[] iArrM25484a = m25484a(viewGroup);
                try {
                    textView.setTextSize(2, (float) (iArrM25484a[1] > 0 ? AbstractC6181eq.m21116b(this.f27391a, r7) / 3 : 14.0d));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    int i = iArrM25484a[0];
                    if (i > 0) {
                        layoutParams.width = i;
                    }
                    int i2 = iArrM25484a[1];
                    if (i2 > 0) {
                        layoutParams.height = i2;
                    }
                    layoutParams.leftMargin = iArrM25484a[2];
                    layoutParams.topMargin = iArrM25484a[3];
                    layoutParams.addRule(17);
                    viewGroup.addView(textView, layoutParams);
                    return;
                }
                if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    int i3 = iArrM25484a[0];
                    if (i3 > 0) {
                        layoutParams2.width = i3;
                    }
                    int i4 = iArrM25484a[1];
                    if (i4 > 0) {
                        layoutParams2.height = i4;
                    }
                    layoutParams2.leftMargin = iArrM25484a[2];
                    layoutParams2.topMargin = iArrM25484a[3];
                    viewGroup.addView(textView, layoutParams2);
                    return;
                }
                if (!(viewGroup instanceof LinearLayout)) {
                    ViewGroup.LayoutParams layoutParams3 = new ViewGroup.LayoutParams(-1, -2);
                    int i5 = iArrM25484a[0];
                    if (i5 > 0) {
                        layoutParams3.width = i5;
                    }
                    int i6 = iArrM25484a[1];
                    if (i6 > 0) {
                        layoutParams3.height = i6;
                    }
                    viewGroup.addView(textView, layoutParams3);
                    return;
                }
                LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                int i7 = iArrM25484a[0];
                if (i7 > 0) {
                    layoutParams4.width = i7;
                }
                int i8 = iArrM25484a[1];
                if (i8 > 0) {
                    layoutParams4.height = i8;
                }
                layoutParams4.leftMargin = iArrM25484a[2];
                layoutParams4.topMargin = iArrM25484a[3];
                viewGroup.addView(textView, layoutParams4);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25486a(LinearLayout linearLayout, TextView textView) {
        if (linearLayout == null || textView == null) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(this.f27399i)) {
                textView.setText(this.f27399i);
            }
            if (this.f27400j != 0) {
                return;
            }
            linearLayout.setOnTouchListener(new b());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private int[] m25484a(ViewGroup viewGroup) {
        int i;
        int i2;
        int i3;
        int i4;
        int[] iArr = new int[4];
        if (viewGroup != null) {
            try {
                AdSpacesBean.BuyerBean.PercentPositionBean percentPositionBean = this.f27395e;
                if (percentPositionBean != null) {
                    String centerX = percentPositionBean.getCenterX();
                    String centerY = this.f27395e.getCenterY();
                    String width = this.f27395e.getWidth();
                    String height = this.f27395e.getHeight();
                    if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
                        centerX = "0";
                    }
                    if (TextUtils.isEmpty(centerY) || "0".equals(centerY)) {
                        centerY = "0";
                    }
                    viewGroup.measure(0, 0);
                    int iM21116b = AbstractC6181eq.m21116b(this.f27391a, viewGroup.getMeasuredWidth());
                    int iM21116b2 = AbstractC6181eq.m21116b(this.f27391a, viewGroup.getMeasuredHeight());
                    if (iM21116b <= 0) {
                        iM21116b = AbstractC6743wo.m25559j(this.f27391a);
                    }
                    AbstractC6440nh.m23342a("RegionClickUtil", "position containerWidth:" + iM21116b + ";containerHeight:" + iM21116b2 + ";" + viewGroup.getLayoutParams().width + ";" + viewGroup.getLayoutParams().height);
                    if (TextUtils.isEmpty(width) || "0".equals(width)) {
                        width = String.valueOf(iM21116b);
                    }
                    if (TextUtils.isEmpty(height) || "0".equals(height)) {
                        height = "40";
                    }
                    if (centerX.endsWith("%")) {
                        i = (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * iM21116b) / 100;
                    } else {
                        i = !TextUtils.isEmpty(centerX) ? Integer.parseInt(centerX) : 0;
                    }
                    if (centerY.endsWith("%")) {
                        i2 = (iM21116b2 * Integer.parseInt(centerY.substring(0, centerY.indexOf("%")))) / 100;
                    } else {
                        i2 = !TextUtils.isEmpty(centerY) ? Integer.parseInt(centerY) : 0;
                    }
                    if (width.endsWith("%")) {
                        i3 = (iM21116b * Integer.parseInt(width.substring(0, width.indexOf("%")))) / 100;
                    } else {
                        i3 = !TextUtils.isEmpty(width) ? Integer.parseInt(width) : 0;
                    }
                    if (height.endsWith("%")) {
                        i4 = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i3) / 100;
                    } else {
                        i4 = !TextUtils.isEmpty(width) ? Integer.parseInt(height) : 40;
                    }
                    int iM21113a = AbstractC6181eq.m21113a(this.f27391a, i3);
                    int iM21113a2 = AbstractC6181eq.m21113a(this.f27391a, i4);
                    int iM21113a3 = AbstractC6181eq.m21113a(this.f27391a, i);
                    int iM21113a4 = AbstractC6181eq.m21113a(this.f27391a, i2);
                    iArr[0] = iM21113a;
                    iArr[1] = iM21113a2;
                    if (iM21113a3 > 0) {
                        iArr[2] = iM21113a3;
                    }
                    if (iM21113a4 > 0) {
                        iArr[3] = iM21113a4;
                    }
                    AbstractC6440nh.m23342a("RegionClickUtil", "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + centerY);
                    return iArr;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return iArr;
            }
        }
        int i5 = viewGroup.getLayoutParams().width;
        int iM21113a5 = AbstractC6181eq.m21113a(this.f27391a, 40.0f);
        iArr[0] = i5;
        iArr[1] = iM21113a5;
        iArr[2] = 0;
        iArr[3] = 0;
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public void m25488b() {
        this.f27392b = null;
        this.f27393c = null;
        this.f27395e = null;
        this.f27394d = null;
        this.f27391a = null;
    }

    /* JADX INFO: renamed from: a */
    public void m25487a(c cVar) {
        this.f27394d = cVar;
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean m25482a(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean orderDataRegionalClickViewBean = (AdSpacesBean.BuyerBean.OrderDataRegionalClickViewBean) it.next();
                List<String> orderList = orderDataRegionalClickViewBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataRegionalClickViewBean;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public String m25485a() {
        return this.f27397g;
    }
}

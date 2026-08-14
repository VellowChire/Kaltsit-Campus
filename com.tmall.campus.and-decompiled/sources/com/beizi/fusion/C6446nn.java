package com.beizi.fusion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.ScrollClickView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.nn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6446nn {

    /* JADX INFO: renamed from: a */
    private Context f25484a;

    /* JADX INFO: renamed from: b */
    private AdSpacesBean.BuyerBean.ScrollClickBean f25485b;

    /* JADX INFO: renamed from: c */
    private AdSpacesBean.BuyerBean.ScrollClickBean f25486c;

    /* JADX INFO: renamed from: d */
    private AdSpacesBean.BuyerBean.ScrollClickPositionBean f25487d;

    /* JADX INFO: renamed from: f */
    private View f25489f;

    /* JADX INFO: renamed from: g */
    private String f25490g;

    /* JADX INFO: renamed from: l */
    private int f25495l;

    /* JADX INFO: renamed from: m */
    private ValueAnimator f25496m;

    /* JADX INFO: renamed from: n */
    private int f25497n;

    /* JADX INFO: renamed from: o */
    private ImageView f25498o;

    /* JADX INFO: renamed from: p */
    private ImageView f25499p;

    /* JADX INFO: renamed from: q */
    private ImageView f25500q;

    /* JADX INFO: renamed from: u */
    private LinearLayout f25504u;

    /* JADX INFO: renamed from: v */
    private boolean f25505v;

    /* JADX INFO: renamed from: e */
    private d f25488e = null;

    /* JADX INFO: renamed from: h */
    private String f25491h = ScrollClickView.DIR_UP;

    /* JADX INFO: renamed from: i */
    private String f25492i = ScrollClickView.DIR_DOWN;

    /* JADX INFO: renamed from: j */
    private String f25493j = "left";

    /* JADX INFO: renamed from: k */
    private String f25494k = "right";

    /* JADX INFO: renamed from: r */
    private String f25501r = "#9CBBFF";

    /* JADX INFO: renamed from: s */
    private String f25502s = "#C1D4FF";

    /* JADX INFO: renamed from: t */
    private String f25503t = "#FFFFFF";

    /* JADX INFO: renamed from: com.beizi.fusion.nn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f25506a;

        /* JADX INFO: renamed from: b */
        float f25507b;

        /* JADX INFO: renamed from: c */
        float f25508c;

        /* JADX INFO: renamed from: d */
        float f25509d;

        /* JADX INFO: renamed from: e */
        float f25510e;

        /* JADX INFO: renamed from: f */
        float f25511f;

        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f25506a = motionEvent.getX();
                this.f25507b = motionEvent.getY();
                this.f25508c = motionEvent.getX();
                this.f25509d = motionEvent.getY();
                this.f25510e = motionEvent.getRawX();
                this.f25511f = motionEvent.getRawY();
            } else if (action == 1) {
                AbstractC6440nh.m23345d("BeiZisAd", "mCurPosX = " + this.f25508c + ",mCurPosY = " + this.f25509d + ",mPosX = " + this.f25506a + ",mPosY = " + this.f25507b);
                float f = this.f25509d - this.f25507b;
                if (f <= 0.0f || Math.abs(f) <= C6446nn.this.f25495l) {
                    float f2 = this.f25509d - this.f25507b;
                    if (f2 >= 0.0f || Math.abs(f2) <= C6446nn.this.f25495l) {
                        float f3 = this.f25508c - this.f25506a;
                        if (f3 >= 0.0f || Math.abs(f3) <= C6446nn.this.f25495l) {
                            float f4 = this.f25508c - this.f25506a;
                            if (f4 <= 0.0f || Math.abs(f4) <= C6446nn.this.f25495l) {
                                if (Math.abs(this.f25508c - this.f25506a) <= 15.0f && Math.abs(this.f25509d - this.f25507b) <= 15.0f && C6446nn.this.f25488e != null) {
                                    C6446nn.this.f25488e.mo19098a(this.f25506a + "", this.f25507b + "", this.f25510e + "", this.f25511f + "", this.f25506a + "", this.f25507b + "", this.f25510e + "", this.f25511f + "");
                                }
                            } else if ((C6446nn.this.f25494k.equalsIgnoreCase(C6446nn.this.f25490g) || C6446nn.this.f25505v) && C6446nn.this.f25488e != null) {
                                C6446nn.this.f25488e.mo19099b(this.f25506a + "", this.f25507b + "", this.f25510e + "", this.f25511f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                            }
                        } else if ((C6446nn.this.f25493j.equalsIgnoreCase(C6446nn.this.f25490g) || C6446nn.this.f25505v) && C6446nn.this.f25488e != null) {
                            C6446nn.this.f25488e.mo19099b(this.f25506a + "", this.f25507b + "", this.f25510e + "", this.f25511f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                        }
                    } else if ((C6446nn.this.f25491h.equalsIgnoreCase(C6446nn.this.f25490g) || C6446nn.this.f25505v) && C6446nn.this.f25488e != null) {
                        C6446nn.this.f25488e.mo19099b(this.f25506a + "", this.f25507b + "", this.f25510e + "", this.f25511f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                    }
                } else if ((C6446nn.this.f25492i.equalsIgnoreCase(C6446nn.this.f25490g) || C6446nn.this.f25505v) && C6446nn.this.f25488e != null) {
                    C6446nn.this.f25488e.mo19099b(this.f25506a + "", this.f25507b + "", this.f25510e + "", this.f25511f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                }
            } else if (action == 2) {
                this.f25508c = motionEvent.getX();
                this.f25509d = motionEvent.getY();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.nn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.nn$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c extends AnimatorListenerAdapter {
        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractC6440nh.m23344c("ScrollUtil", "addScrollViewViewAnimation onAnimationEnd");
            try {
                C6446nn.m23425p(C6446nn.this);
                if (C6446nn.this.f25491h.equals(C6446nn.this.f25490g) || C6446nn.this.f25493j.equals(C6446nn.this.f25490g)) {
                    if (C6446nn.this.f25497n == 1) {
                        C6446nn.this.f25498o.setColorFilter(Color.parseColor(C6446nn.this.f25502s));
                        C6446nn.this.f25499p.setColorFilter(Color.parseColor(C6446nn.this.f25503t));
                        C6446nn.this.f25500q.setColorFilter(Color.parseColor(C6446nn.this.f25501r));
                    } else if (C6446nn.this.f25497n == 2) {
                        C6446nn.this.f25498o.setColorFilter(Color.parseColor(C6446nn.this.f25503t));
                        C6446nn.this.f25499p.setColorFilter(Color.parseColor(C6446nn.this.f25501r));
                        C6446nn.this.f25500q.setColorFilter(Color.parseColor(C6446nn.this.f25502s));
                    } else if (C6446nn.this.f25497n == 3) {
                        C6446nn.this.f25498o.setColorFilter(Color.parseColor(C6446nn.this.f25501r));
                        C6446nn.this.f25499p.setColorFilter(Color.parseColor(C6446nn.this.f25502s));
                        C6446nn.this.f25500q.setColorFilter(Color.parseColor(C6446nn.this.f25503t));
                    }
                } else if (C6446nn.this.f25492i.equals(C6446nn.this.f25490g) || C6446nn.this.f25494k.equals(C6446nn.this.f25490g)) {
                    if (C6446nn.this.f25497n == 1) {
                        C6446nn.this.f25498o.setColorFilter(Color.parseColor(C6446nn.this.f25501r));
                        C6446nn.this.f25499p.setColorFilter(Color.parseColor(C6446nn.this.f25503t));
                        C6446nn.this.f25500q.setColorFilter(Color.parseColor(C6446nn.this.f25502s));
                    } else if (C6446nn.this.f25497n == 2) {
                        C6446nn.this.f25498o.setColorFilter(Color.parseColor(C6446nn.this.f25502s));
                        C6446nn.this.f25499p.setColorFilter(Color.parseColor(C6446nn.this.f25501r));
                        C6446nn.this.f25500q.setColorFilter(Color.parseColor(C6446nn.this.f25503t));
                    } else if (C6446nn.this.f25497n == 3) {
                        C6446nn.this.f25498o.setColorFilter(Color.parseColor(C6446nn.this.f25503t));
                        C6446nn.this.f25499p.setColorFilter(Color.parseColor(C6446nn.this.f25502s));
                        C6446nn.this.f25500q.setColorFilter(Color.parseColor(C6446nn.this.f25501r));
                    }
                }
                if (C6446nn.this.f25497n >= 3) {
                    C6446nn.this.f25497n = 0;
                }
                if (C6446nn.this.f25496m != null) {
                    C6446nn.this.f25496m.start();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.nn$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo19098a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);

        /* JADX INFO: renamed from: b */
        void mo19099b(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    public C6446nn(Context context, AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean, String str, String str2) {
        try {
            this.f25484a = context;
            this.f25485b = scrollClickBean;
            AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean orderDataScrollViewOrderBeanM23406a = m23406a(scrollClickBean.getOrderData(), str2);
            if (orderDataScrollViewOrderBeanM23406a != null && orderDataScrollViewOrderBeanM23406a.getScrollClick() != null) {
                this.f25486c = orderDataScrollViewOrderBeanM23406a.getScrollClick();
            }
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean2 = this.f25486c;
            if (scrollClickBean2 != null) {
                this.f25490g = scrollClickBean2.getScrollDirection();
                this.f25495l = this.f25486c.getScrollDistance();
                this.f25487d = this.f25486c.getPosition();
            } else {
                AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean3 = this.f25485b;
                if (scrollClickBean3 != null) {
                    this.f25490g = scrollClickBean3.getScrollDirection();
                    this.f25495l = this.f25485b.getScrollDistance();
                    this.f25487d = this.f25485b.getPosition();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ int m23425p(C6446nn c6446nn) {
        int i = c6446nn.f25497n;
        c6446nn.f25497n = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: c */
    private void m23411c() {
        View view = this.f25489f;
        if (view == null) {
            return;
        }
        view.setOnTouchListener(new a());
    }

    /* JADX INFO: renamed from: d */
    private void m23413d() {
        this.f25504u.setGravity(17);
        int i = this.f25504u.getLayoutParams().width;
        int i2 = this.f25504u.getLayoutParams().height;
        this.f25498o = new ImageView(this.f25484a);
        this.f25499p = new ImageView(this.f25484a);
        this.f25500q = new ImageView(this.f25484a);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (this.f25491h.equals(this.f25490g)) {
            this.f25504u.setOrientation(1);
            this.f25498o.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_up);
            this.f25499p.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_up);
            this.f25500q.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_up);
            this.f25498o.setColorFilter(Color.parseColor(this.f25501r));
            this.f25499p.setColorFilter(Color.parseColor(this.f25502s));
            this.f25500q.setColorFilter(Color.parseColor(this.f25503t));
            layoutParams.width = i;
            layoutParams.height = i2 / 3;
        } else if (this.f25492i.equals(this.f25490g)) {
            this.f25504u.setOrientation(1);
            this.f25498o.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_down);
            this.f25499p.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_down);
            this.f25500q.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_down);
            this.f25498o.setColorFilter(Color.parseColor(this.f25503t));
            this.f25499p.setColorFilter(Color.parseColor(this.f25502s));
            this.f25500q.setColorFilter(Color.parseColor(this.f25501r));
            layoutParams.width = i;
            layoutParams.height = i2 / 3;
        } else if (this.f25493j.equals(this.f25490g)) {
            this.f25504u.setOrientation(0);
            this.f25498o.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_left);
            this.f25499p.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_left);
            this.f25500q.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_left);
            this.f25498o.setColorFilter(Color.parseColor(this.f25501r));
            this.f25499p.setColorFilter(Color.parseColor(this.f25502s));
            this.f25500q.setColorFilter(Color.parseColor(this.f25503t));
            layoutParams.width = i / 3;
            layoutParams.height = i2;
        } else if (this.f25494k.equals(this.f25490g)) {
            this.f25504u.setOrientation(0);
            this.f25498o.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_right);
            this.f25499p.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_right);
            this.f25500q.setImageResource(C5985R.mipmap.beizi_interaction_icon_arrow_right);
            this.f25498o.setColorFilter(Color.parseColor(this.f25503t));
            this.f25499p.setColorFilter(Color.parseColor(this.f25502s));
            this.f25500q.setColorFilter(Color.parseColor(this.f25501r));
            layoutParams.width = i / 3;
            layoutParams.height = i2;
        }
        this.f25504u.addView(this.f25498o, layoutParams);
        this.f25504u.addView(this.f25499p, layoutParams);
        this.f25504u.addView(this.f25500q, layoutParams);
    }

    /* JADX INFO: renamed from: b */
    public void m23430b(ViewGroup viewGroup) {
        if (viewGroup != null) {
            try {
                if (this.f25484a == null) {
                    return;
                }
                this.f25504u = new LinearLayout(this.f25484a);
                int[] iArrM23408a = m23408a(viewGroup);
                if (viewGroup instanceof RelativeLayout) {
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                    int i = iArrM23408a[0];
                    if (i > 0) {
                        layoutParams.width = i;
                    }
                    int i2 = iArrM23408a[1];
                    if (i2 > 0) {
                        layoutParams.height = i2;
                    }
                    layoutParams.leftMargin = iArrM23408a[2];
                    layoutParams.topMargin = iArrM23408a[3];
                    layoutParams.addRule(17);
                    viewGroup.addView(this.f25504u, layoutParams);
                } else if (viewGroup instanceof FrameLayout) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    int i3 = iArrM23408a[0];
                    if (i3 > 0) {
                        layoutParams2.width = i3;
                    }
                    int i4 = iArrM23408a[1];
                    if (i4 > 0) {
                        layoutParams2.height = i4;
                    }
                    layoutParams2.leftMargin = iArrM23408a[2];
                    layoutParams2.topMargin = iArrM23408a[3];
                    viewGroup.addView(this.f25504u, layoutParams2);
                } else if (viewGroup instanceof LinearLayout) {
                    LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                    int i5 = iArrM23408a[0];
                    if (i5 > 0) {
                        layoutParams3.width = i5;
                    }
                    int i6 = iArrM23408a[1];
                    if (i6 > 0) {
                        layoutParams3.height = i6;
                    }
                    layoutParams3.leftMargin = iArrM23408a[2];
                    layoutParams3.topMargin = iArrM23408a[3];
                    viewGroup.addView(this.f25504u, layoutParams3);
                } else {
                    ViewGroup.LayoutParams layoutParams4 = new ViewGroup.LayoutParams(-1, -2);
                    int i7 = iArrM23408a[0];
                    if (i7 > 0) {
                        layoutParams4.width = i7;
                    }
                    int i8 = iArrM23408a[1];
                    if (i8 > 0) {
                        layoutParams4.height = i8;
                    }
                    viewGroup.addView(this.f25504u, layoutParams4);
                }
                m23413d();
                m23407a();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23428a(boolean z) {
        this.f25505v = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x016c A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:4:0x0010, B:7:0x0016, B:10:0x0036, B:16:0x0041, B:18:0x0047, B:21:0x004e, B:23:0x0069, B:24:0x006f, B:27:0x00ab, B:30:0x00b2, B:32:0x00b8, B:35:0x00bf, B:37:0x00c5, B:42:0x00e1, B:44:0x00e7, B:49:0x0103, B:51:0x010b, B:56:0x0127, B:58:0x012d, B:63:0x0149, B:65:0x016c, B:67:0x0171, B:68:0x0174, B:60:0x013e, B:62:0x0144, B:52:0x011b, B:54:0x0121, B:45:0x00f7, B:47:0x00fd, B:38:0x00d5, B:40:0x00db, B:70:0x01b8), top: B:74:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0171 A[Catch: Exception -> 0x003d, TryCatch #0 {Exception -> 0x003d, blocks: (B:4:0x0010, B:7:0x0016, B:10:0x0036, B:16:0x0041, B:18:0x0047, B:21:0x004e, B:23:0x0069, B:24:0x006f, B:27:0x00ab, B:30:0x00b2, B:32:0x00b8, B:35:0x00bf, B:37:0x00c5, B:42:0x00e1, B:44:0x00e7, B:49:0x0103, B:51:0x010b, B:56:0x0127, B:58:0x012d, B:63:0x0149, B:65:0x016c, B:67:0x0171, B:68:0x0174, B:60:0x013e, B:62:0x0144, B:52:0x011b, B:54:0x0121, B:45:0x00f7, B:47:0x00fd, B:38:0x00d5, B:40:0x00db, B:70:0x01b8), top: B:74:0x0010 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int[] m23408a(ViewGroup viewGroup) {
        int i;
        int i2;
        int i3;
        int i4;
        int iM21113a;
        int iM21113a2;
        int[] iArr = new int[4];
        if (viewGroup != null) {
            try {
                AdSpacesBean.BuyerBean.ScrollClickPositionBean scrollClickPositionBean = this.f25487d;
                if (scrollClickPositionBean != null) {
                    String centerX = scrollClickPositionBean.getCenterX();
                    String top2 = this.f25487d.getTop();
                    String width = this.f25487d.getWidth();
                    String height = this.f25487d.getHeight();
                    if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
                        centerX = "10";
                    }
                    if (TextUtils.isEmpty(top2) || "0".equals(top2)) {
                        top2 = "10";
                    }
                    viewGroup.measure(0, 0);
                    int iM21116b = AbstractC6181eq.m21116b(this.f25484a, viewGroup.getMeasuredWidth());
                    int iM21116b2 = AbstractC6181eq.m21116b(this.f25484a, viewGroup.getMeasuredHeight());
                    if (iM21116b <= 0) {
                        iM21116b = AbstractC6743wo.m25559j(this.f25484a);
                    }
                    AbstractC6440nh.m23342a("ScrollUtil", "position containerWidth:" + iM21116b + ";containerHeight:" + iM21116b2 + ";" + viewGroup.getLayoutParams().width + ";" + viewGroup.getLayoutParams().height);
                    if (TextUtils.isEmpty(width) || "0".equals(width)) {
                        width = "20";
                    }
                    if (TextUtils.isEmpty(height) || "0".equals(height)) {
                        height = "20";
                    }
                    if (centerX.endsWith("%")) {
                        i = (Integer.parseInt(centerX.substring(0, centerX.indexOf("%"))) * iM21116b) / 100;
                    } else {
                        i = !TextUtils.isEmpty(centerX) ? Integer.parseInt(centerX) : 0;
                    }
                    if (top2.endsWith("%")) {
                        i2 = (iM21116b2 * Integer.parseInt(top2.substring(0, top2.indexOf("%")))) / 100;
                    } else {
                        i2 = !TextUtils.isEmpty(top2) ? Integer.parseInt(top2) : 0;
                    }
                    int i5 = 20;
                    if (width.endsWith("%")) {
                        i3 = (iM21116b * Integer.parseInt(width.substring(0, width.indexOf("%")))) / 100;
                    } else {
                        i3 = !TextUtils.isEmpty(width) ? Integer.parseInt(width) : 20;
                    }
                    if (height.endsWith("%")) {
                        i4 = (Integer.parseInt(height.substring(0, height.indexOf("%"))) * i3) / 100;
                    } else {
                        if (!TextUtils.isEmpty(width)) {
                            i4 = Integer.parseInt(height);
                        }
                        int iM21113a3 = AbstractC6181eq.m21113a(this.f25484a, i3);
                        int iM21113a4 = AbstractC6181eq.m21113a(this.f25484a, i5);
                        iM21113a = AbstractC6181eq.m21113a(this.f25484a, i);
                        iM21113a2 = AbstractC6181eq.m21113a(this.f25484a, i2);
                        iArr[0] = iM21113a3;
                        iArr[1] = iM21113a4;
                        if (iM21113a > 0) {
                            iArr[2] = iM21113a;
                        }
                        if (iM21113a2 > 0) {
                            iArr[3] = iM21113a2;
                        }
                        AbstractC6440nh.m23342a("ScrollUtil", "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + top2);
                        return iArr;
                    }
                    i5 = i4;
                    int iM21113a32 = AbstractC6181eq.m21113a(this.f25484a, i3);
                    int iM21113a42 = AbstractC6181eq.m21113a(this.f25484a, i5);
                    iM21113a = AbstractC6181eq.m21113a(this.f25484a, i);
                    iM21113a2 = AbstractC6181eq.m21113a(this.f25484a, i2);
                    iArr[0] = iM21113a32;
                    iArr[1] = iM21113a42;
                    if (iM21113a > 0) {
                    }
                    if (iM21113a2 > 0) {
                    }
                    AbstractC6440nh.m23342a("ScrollUtil", "position widthInt:" + iArr[0] + ";heightInt:" + iArr[1] + ";centerX:" + iArr[2] + ";centerY:" + iArr[3] + ";" + centerX + ";" + top2);
                    return iArr;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return iArr;
            }
        }
        int iM21113a5 = AbstractC6181eq.m21113a(this.f25484a, 20.0f);
        int iM21113a6 = AbstractC6181eq.m21113a(this.f25484a, 10.0f);
        iArr[0] = iM21113a5;
        iArr[1] = iM21113a5;
        iArr[2] = iM21113a6;
        iArr[3] = iM21113a6;
        return iArr;
    }

    /* JADX INFO: renamed from: b */
    public void m23429b() {
        try {
            this.f25489f = null;
            this.f25488e = null;
            this.f25486c = null;
            this.f25485b = null;
            ValueAnimator valueAnimator = this.f25496m;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                this.f25496m.removeAllListeners();
            }
            this.f25496m = null;
            this.f25498o = null;
            this.f25499p = null;
            this.f25500q = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23427a(View view, d dVar) {
        this.f25489f = view;
        this.f25488e = dVar;
        m23411c();
    }

    /* JADX INFO: renamed from: a */
    private void m23407a() {
        try {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(10, 0);
            this.f25496m = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(500L);
            this.f25496m.addUpdateListener(new b());
            this.f25496m.addListener(new c());
            ValueAnimator valueAnimator = this.f25496m;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean m23406a(List list, String str) {
        if (list != null && str != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean orderDataScrollViewOrderBean = (AdSpacesBean.BuyerBean.OrderDataScrollViewOrderBean) it.next();
                List<String> orderList = orderDataScrollViewOrderBean.getOrderList();
                if (orderList != null && orderList.contains(str)) {
                    return orderDataScrollViewOrderBean;
                }
            }
        }
        return null;
    }
}

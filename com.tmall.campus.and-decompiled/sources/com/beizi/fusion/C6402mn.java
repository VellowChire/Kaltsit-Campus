package com.beizi.fusion;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.ScrollArcView;
import com.beizi.fusion.widget.ScrollClickView;

/* JADX INFO: renamed from: com.beizi.fusion.mn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6402mn {

    /* JADX INFO: renamed from: A */
    private int f25259A;

    /* JADX INFO: renamed from: B */
    private int f25260B;

    /* JADX INFO: renamed from: C */
    private int f25261C;

    /* JADX INFO: renamed from: D */
    private int f25262D;

    /* JADX INFO: renamed from: E */
    private int f25263E;

    /* JADX INFO: renamed from: F */
    private int f25264F;

    /* JADX INFO: renamed from: G */
    private int f25265G;

    /* JADX INFO: renamed from: H */
    private int f25266H;

    /* JADX INFO: renamed from: I */
    private int f25267I;

    /* JADX INFO: renamed from: J */
    private int f25268J;

    /* JADX INFO: renamed from: a */
    private Context f25269a;

    /* JADX INFO: renamed from: b */
    private FrameLayout f25270b;

    /* JADX INFO: renamed from: c */
    private ImageView f25271c;

    /* JADX INFO: renamed from: d */
    private FrameLayout f25272d;

    /* JADX INFO: renamed from: e */
    private ScrollArcView f25273e;

    /* JADX INFO: renamed from: f */
    private TextView f25274f;

    /* JADX INFO: renamed from: g */
    private TextView f25275g;

    /* JADX INFO: renamed from: h */
    private AnimatorSet f25276h;

    /* JADX INFO: renamed from: i */
    private AnimatorSet f25277i;

    /* JADX INFO: renamed from: j */
    private AnimatorSet f25278j;

    /* JADX INFO: renamed from: k */
    private AnimatorSet f25279k;

    /* JADX INFO: renamed from: l */
    private AnimatorSet f25280l;

    /* JADX INFO: renamed from: m */
    private AnimatorSet f25281m;

    /* JADX INFO: renamed from: n */
    private f f25282n;

    /* JADX INFO: renamed from: o */
    private AdSpacesBean.BuyerBean.ScrollClickBean f25283o;

    /* JADX INFO: renamed from: p */
    private int f25284p;

    /* JADX INFO: renamed from: q */
    private String f25285q;

    /* JADX INFO: renamed from: r */
    private boolean f25286r;

    /* JADX INFO: renamed from: s */
    private boolean f25287s;

    /* JADX INFO: renamed from: t */
    private int f25288t;

    /* JADX INFO: renamed from: u */
    private int f25289u;

    /* JADX INFO: renamed from: v */
    private View f25290v;

    /* JADX INFO: renamed from: w */
    private View f25291w;

    /* JADX INFO: renamed from: x */
    private boolean f25292x;

    /* JADX INFO: renamed from: y */
    private boolean f25293y;

    /* JADX INFO: renamed from: z */
    private int f25294z;

    /* JADX INFO: renamed from: com.beizi.fusion.mn$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6402mn.this.f25292x) {
                return;
            }
            int[] iArr = {((int) (((double) C6402mn.this.f25288t) * 0.1d)) / 2, (int) (((double) C6402mn.this.f25289u) * 0.8d)};
            int[] iArrM24190b = AbstractC6555rl.m24190b(((int) (((double) C6402mn.this.f25288t) * 0.9d)) / 2, AbstractC6670vo.m25097a(C6402mn.this.f25269a, 65.0f) / 2);
            C6402mn.this.m23086a(String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]));
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mn$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: com.beizi.fusion.mn$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Animator.AnimatorListener {
            public a() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                try {
                    if (C6402mn.this.f25280l != null) {
                        C6402mn.this.f25280l.start();
                    }
                } catch (Exception unused) {
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if ("all".equalsIgnoreCase(C6402mn.this.f25285q)) {
                    C6402mn.this.m23107g();
                    return;
                }
                C6402mn.this.m23110h();
                C6402mn.this.m23104f();
                C6402mn.this.m23101e();
                C6402mn.this.m23113i();
                C6402mn.this.f25280l = new AnimatorSet();
                if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(C6402mn.this.f25285q) || ScrollClickView.DIR_UP.equalsIgnoreCase(C6402mn.this.f25285q)) {
                    C6402mn.this.f25280l.playTogether(C6402mn.this.f25276h, C6402mn.this.f25278j, C6402mn.this.f25277i, C6402mn.this.f25279k);
                } else {
                    C6402mn.this.f25280l.playTogether(C6402mn.this.f25276h, C6402mn.this.f25279k);
                }
                C6402mn.this.f25280l.addListener(new a());
                C6402mn.this.f25280l.start();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mn$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f25298a;

        /* JADX INFO: renamed from: b */
        float f25299b;

        /* JADX INFO: renamed from: c */
        float f25300c;

        /* JADX INFO: renamed from: d */
        float f25301d;

        /* JADX INFO: renamed from: e */
        float f25302e;

        /* JADX INFO: renamed from: f */
        float f25303f;

        public c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x00d3  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f25298a = motionEvent.getX();
                this.f25299b = motionEvent.getY();
                this.f25300c = motionEvent.getX();
                this.f25301d = motionEvent.getY();
                this.f25302e = motionEvent.getRawX();
                this.f25303f = motionEvent.getRawY();
            } else if (action != 1) {
                if (action == 2) {
                    this.f25300c = motionEvent.getX();
                    this.f25301d = motionEvent.getY();
                }
            } else if (C6402mn.this.f25294z != 1) {
                float f = this.f25301d - this.f25299b;
                if (f <= 0.0f || Math.abs(f) <= C6402mn.this.f25284p) {
                    float f2 = this.f25301d - this.f25299b;
                    if (f2 >= 0.0f || Math.abs(f2) <= C6402mn.this.f25284p) {
                        float f3 = this.f25300c - this.f25298a;
                        if (f3 >= 0.0f || Math.abs(f3) <= C6402mn.this.f25284p) {
                            float f4 = this.f25300c - this.f25298a;
                            if (f4 > 0.0f && Math.abs(f4) > C6402mn.this.f25284p && ("right".equalsIgnoreCase(C6402mn.this.f25285q) || C6402mn.this.f25286r)) {
                                C6402mn.this.m23086a(this.f25298a + "", this.f25299b + "", this.f25302e + "", this.f25303f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                            }
                        } else if ("left".equalsIgnoreCase(C6402mn.this.f25285q) || C6402mn.this.f25286r) {
                            C6402mn.this.m23086a(this.f25298a + "", this.f25299b + "", this.f25302e + "", this.f25303f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                        }
                    } else if (ScrollClickView.DIR_UP.equalsIgnoreCase(C6402mn.this.f25285q) || C6402mn.this.f25286r) {
                        C6402mn.this.m23086a(this.f25298a + "", this.f25299b + "", this.f25302e + "", this.f25303f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                    }
                } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(C6402mn.this.f25285q) || C6402mn.this.f25286r) {
                    C6402mn.this.m23086a(this.f25298a + "", this.f25299b + "", this.f25302e + "", this.f25303f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                }
            } else if (C6402mn.this.m23087a(this.f25302e, this.f25303f)) {
                if (C6402mn.this.f25293y) {
                    C6402mn.this.m23086a(this.f25298a + "", this.f25299b + "", this.f25302e + "", this.f25303f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mn$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements ValueAnimator.AnimatorUpdateListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ float f25305a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ float f25306b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ float f25307c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ float f25308d;

        public d(float f, float f2, float f3, float f4) {
            this.f25305a = f;
            this.f25306b = f2;
            this.f25307c = f3;
            this.f25308d = f4;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            try {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                float f = this.f25305a;
                float f2 = f + ((this.f25306b - f) * animatedFraction);
                float f3 = this.f25307c;
                float f4 = f3 + ((this.f25308d - f3) * animatedFraction);
                float fMax = Math.max(C6402mn.this.f25265G, Math.min(f2, C6402mn.this.f25266H));
                float fMax2 = Math.max(C6402mn.this.f25267I, Math.min(f4, C6402mn.this.f25268J));
                if (C6402mn.this.f25271c != null) {
                    C6402mn.this.f25271c.setX(fMax - C6402mn.this.f25263E);
                    C6402mn.this.f25271c.setY(fMax2 - C6402mn.this.f25264F);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mn$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements Runnable {

        /* JADX INFO: renamed from: com.beizi.fusion.mn$e$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Animator.AnimatorListener {
            public a() {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                try {
                    if (C6402mn.this.f25281m != null) {
                        C6402mn.this.f25281m.start();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }

        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C6402mn.this.f25270b != null && C6402mn.this.f25271c != null) {
                    C6402mn c6402mn = C6402mn.this;
                    c6402mn.f25259A = c6402mn.f25270b.getWidth();
                    C6402mn c6402mn2 = C6402mn.this;
                    c6402mn2.f25260B = c6402mn2.f25270b.getHeight();
                    C6402mn c6402mn3 = C6402mn.this;
                    c6402mn3.f25261C = c6402mn3.f25271c.getWidth();
                    C6402mn c6402mn4 = C6402mn.this;
                    c6402mn4.f25262D = c6402mn4.f25271c.getHeight();
                    C6402mn c6402mn5 = C6402mn.this;
                    c6402mn5.f25263E = c6402mn5.f25261C / 2;
                    C6402mn c6402mn6 = C6402mn.this;
                    c6402mn6.f25264F = c6402mn6.f25262D / 2;
                    C6402mn c6402mn7 = C6402mn.this;
                    c6402mn7.f25265G = c6402mn7.f25263E;
                    C6402mn c6402mn8 = C6402mn.this;
                    c6402mn8.f25266H = c6402mn8.f25259A - C6402mn.this.f25263E;
                    C6402mn c6402mn9 = C6402mn.this;
                    c6402mn9.f25267I = c6402mn9.f25264F;
                    C6402mn c6402mn10 = C6402mn.this;
                    c6402mn10.f25268J = c6402mn10.f25260B - C6402mn.this.f25264F;
                    C6402mn.this.f25281m = new AnimatorSet();
                    C6402mn.this.f25281m.playSequentially(C6402mn.this.m23081a(r3.f25265G + ((C6402mn.this.f25266H - C6402mn.this.f25265G) / 2), C6402mn.this.f25267I, C6402mn.this.f25265G + ((C6402mn.this.f25266H - C6402mn.this.f25265G) / 2), C6402mn.this.f25268J), C6402mn.this.m23081a(r3.f25265G, C6402mn.this.f25267I + ((C6402mn.this.f25268J - C6402mn.this.f25267I) / 2), C6402mn.this.f25266H, C6402mn.this.f25267I + ((C6402mn.this.f25268J - C6402mn.this.f25267I) / 2)), C6402mn.this.m23081a(r3.f25265G, C6402mn.this.f25267I, C6402mn.this.f25266H, C6402mn.this.f25268J), C6402mn.this.m23081a(r2.f25266H, C6402mn.this.f25267I, C6402mn.this.f25265G, C6402mn.this.f25268J));
                    C6402mn.this.f25281m.setDuration(1000L);
                    C6402mn.this.f25281m.setInterpolator(new AccelerateDecelerateInterpolator());
                    C6402mn.this.f25281m.addListener(new a());
                    C6402mn.this.f25281m.start();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.mn$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface f {
        /* JADX INFO: renamed from: a */
        void mo22384a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    public C6402mn(Context context) {
        this.f25269a = context;
    }

    /* JADX INFO: renamed from: k */
    public void m23137k() {
        try {
            this.f25273e.post(new b());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: d */
    private void m23098d() {
        int iM25097a;
        String downloadDetails;
        try {
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f25283o;
            if (scrollClickBean != null) {
                String title = scrollClickBean.getTitle();
                if (this.f25274f != null) {
                    if (!TextUtils.isEmpty(title)) {
                        this.f25274f.setText(title);
                    }
                    int titleFont = this.f25283o.getTitleFont();
                    if (titleFont > 0) {
                        this.f25274f.setTextSize(2, titleFont);
                    }
                }
                if (!this.f25287s) {
                    downloadDetails = this.f25283o.getDetails();
                } else {
                    downloadDetails = this.f25283o.getDownloadDetails();
                    if (TextUtils.isEmpty(downloadDetails)) {
                        downloadDetails = "下载应用";
                    }
                }
                int detailsFont = this.f25283o.getDetailsFont();
                if (this.f25275g != null) {
                    if (!TextUtils.isEmpty(downloadDetails)) {
                        this.f25275g.setText(downloadDetails);
                    }
                    if (detailsFont > 0) {
                        this.f25275g.setTextSize(2, detailsFont);
                    }
                }
            }
            String height = this.f25283o.getPosition().getHeight();
            if (TextUtils.isEmpty(height) || "0".equals(height)) {
                height = "180";
            }
            if (height.endsWith("%")) {
                iM25097a = (this.f25289u * Integer.parseInt(height.substring(0, height.indexOf("%")))) / 100;
            } else {
                iM25097a = AbstractC6670vo.m25097a(this.f25269a, Integer.parseInt(height));
            }
            int iM25097a2 = AbstractC6670vo.m25097a(this.f25269a, 110.0f);
            if (this.f25273e != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, iM25097a + 100);
                layoutParams.topMargin = iM25097a2;
                this.f25273e.setLayoutParams(layoutParams);
            }
            int iM25097a3 = AbstractC6670vo.m25097a(this.f25269a, 200.0f);
            if (this.f25270b != null) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(iM25097a3, iM25097a3);
                layoutParams2.topMargin = iM25097a2 - (iM25097a3 / 2);
                layoutParams2.gravity = 1;
                this.f25270b.setLayoutParams(layoutParams2);
            }
            if (this.f25271c != null) {
                int iM25097a4 = AbstractC6670vo.m25097a(this.f25269a, 45.0f);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iM25097a4, iM25097a4);
                if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f25285q)) {
                    layoutParams3.gravity = 17;
                } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f25285q)) {
                    layoutParams3.gravity = 49;
                } else if ("left".equalsIgnoreCase(this.f25285q) || "right".equalsIgnoreCase(this.f25285q) || "all".equalsIgnoreCase(this.f25285q)) {
                    layoutParams3.gravity = 17;
                }
                this.f25271c.setLayoutParams(layoutParams3);
            }
            if (this.f25272d != null) {
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, iM25097a + 100);
                layoutParams4.topMargin = iM25097a2 - 50;
                this.f25272d.setLayoutParams(layoutParams4);
            }
            if (this.f25291w != null) {
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.topMargin = (this.f25289u - iM25097a) - iM25097a2;
                this.f25291w.setLayoutParams(layoutParams5);
            }
            m23084a();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m23101e() {
        try {
            ScrollArcView scrollArcView = this.f25273e;
            if (scrollArcView == null) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(scrollArcView, "alpha", 0.3f, 0.45f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25273e, "alpha", 0.45f, 0.3f);
            objectAnimatorOfFloat.setDuration(700L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            this.f25279k = animatorSet;
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m23104f() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        try {
            if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f25285q)) {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25273e, "scaleX", 1.0f, 1.1f, 1.0f);
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25273e, "scaleY", 1.0f, 1.1f, 1.0f);
            } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f25285q)) {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25273e, "scaleX", 1.1f, 1.0f, 1.1f);
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25273e, "scaleY", 1.1f, 1.0f, 1.1f);
            } else {
                if (!"left".equalsIgnoreCase(this.f25285q)) {
                    "right".equalsIgnoreCase(this.f25285q);
                }
                objectAnimatorOfFloat = null;
                objectAnimatorOfFloat2 = null;
            }
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            }
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            }
            if (objectAnimatorOfFloat2 == null || objectAnimatorOfFloat == null) {
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            this.f25277i = animatorSet;
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            this.f25277i.setDuration(1000L);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m23107g() {
        try {
            this.f25270b.post(new e());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m23110h() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        try {
            int iM25097a = AbstractC6670vo.m25097a(this.f25269a, 80.0f);
            if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f25285q)) {
                float f2 = -iM25097a;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25271c, "translationY", 0.0f, f2);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25271c, "translationY", f2, 0.0f);
            } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f25285q)) {
                float f3 = iM25097a;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25271c, "translationY", 0.0f, f3);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25271c, "translationY", f3, 0.0f);
            } else if ("left".equalsIgnoreCase(this.f25285q)) {
                int i = -iM25097a;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25271c, "translationX", iM25097a / 2, i / 2);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25271c, "translationX", i / 2, iM25097a / 2);
            } else if ("right".equalsIgnoreCase(this.f25285q)) {
                int i2 = -iM25097a;
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25271c, "translationX", i2 / 2, iM25097a / 2);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25271c, "translationX", iM25097a / 2, i2 / 2);
            } else {
                objectAnimatorOfFloat = null;
                objectAnimatorOfFloat2 = null;
            }
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(700L);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            }
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            }
            if (objectAnimatorOfFloat == null || objectAnimatorOfFloat2 == null) {
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            this.f25276h = animatorSet;
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m23113i() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        try {
            if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f25285q)) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25273e, "translationY", 0.0f, -80.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25273e, "translationY", -80.0f, 0.0f);
            } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f25285q)) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25273e, "translationY", -80.0f, 0.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25273e, "translationY", 0.0f, -80.0f);
            } else {
                if (!"left".equalsIgnoreCase(this.f25285q)) {
                    "right".equalsIgnoreCase(this.f25285q);
                }
                objectAnimatorOfFloat = null;
                objectAnimatorOfFloat2 = null;
            }
            if (objectAnimatorOfFloat != null) {
                objectAnimatorOfFloat.setDuration(700L);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            }
            if (objectAnimatorOfFloat2 != null) {
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            }
            if (objectAnimatorOfFloat == null || objectAnimatorOfFloat2 == null) {
                return;
            }
            AnimatorSet animatorSet = new AnimatorSet();
            this.f25278j = animatorSet;
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    private void m23115j() {
        try {
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f25283o;
            if (scrollClickBean == null) {
                return;
            }
            int randomClickNum = scrollClickBean.getRandomClickNum();
            int randomClickTime = this.f25283o.getRandomClickTime();
            if (((Boolean) m23083a(randomClickNum).second).booleanValue()) {
                AbstractC6137d9.m20680a(new a(), randomClickTime + (((Integer) r0.first).intValue() * 10));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m23136c() {
        try {
            m23093b();
            this.f25269a = null;
            this.f25291w = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m23093b() {
        AnimatorSet animatorSet = this.f25277i;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f25277i = null;
        AnimatorSet animatorSet2 = this.f25279k;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f25279k = null;
        AnimatorSet animatorSet3 = this.f25278j;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        this.f25278j = null;
        AnimatorSet animatorSet4 = this.f25276h;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        this.f25276h = null;
        AnimatorSet animatorSet5 = this.f25280l;
        if (animatorSet5 != null) {
            animatorSet5.cancel();
        }
        AnimatorSet animatorSet6 = this.f25281m;
        if (animatorSet6 != null) {
            animatorSet6.cancel();
        }
        this.f25281m = null;
        this.f25280l = null;
    }

    /* JADX INFO: renamed from: a */
    public View m23133a(View view) {
        try {
            this.f25290v = view;
            View viewInflate = LayoutInflater.from(this.f25269a).inflate(C5985R.layout.beizi_scroll_slide_view, (ViewGroup) null);
            this.f25291w = viewInflate;
            this.f25270b = (FrameLayout) viewInflate.findViewById(C5985R.id.slide_hand_container);
            this.f25271c = (ImageView) this.f25291w.findViewById(C5985R.id.slide_hand);
            this.f25273e = (ScrollArcView) this.f25291w.findViewById(C5985R.id.slide_arc);
            this.f25272d = (FrameLayout) this.f25291w.findViewById(C5985R.id.slide_text_container);
            this.f25274f = (TextView) this.f25291w.findViewById(C5985R.id.slide_title);
            this.f25275g = (TextView) this.f25291w.findViewById(C5985R.id.slide_detail);
            m23098d();
            return this.f25291w;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23134a(f fVar) {
        this.f25282n = fVar;
    }

    /* JADX INFO: renamed from: a */
    public void m23135a(AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean, boolean z, boolean z2, int i, int i2) {
        this.f25283o = scrollClickBean;
        this.f25286r = z;
        this.f25287s = z2;
        this.f25288t = i;
        this.f25289u = i2;
        if (i <= 0) {
            this.f25288t = AbstractC6670vo.m25116j(this.f25269a);
        }
        if (this.f25289u <= 0) {
            this.f25289u = AbstractC6670vo.m25113g(this.f25269a);
        }
        if (this.f25283o != null) {
            this.f25284p = AbstractC6670vo.m25097a(this.f25269a, r1.getScrollDistance());
            this.f25285q = this.f25283o.getScrollDirection();
            this.f25293y = this.f25283o.getSupportClick() == 1;
            this.f25294z = this.f25283o.getRegionalSlide();
        }
        if (this.f25283o.getAnimation() == 0 && this.f25286r) {
            this.f25285q = "all";
        }
        m23115j();
    }

    /* JADX INFO: renamed from: a */
    public static Pair m23083a(int i) {
        int iRandom = (int) ((Math.random() * 100.0d) + 1.0d);
        if (iRandom <= i) {
            return new Pair(Integer.valueOf(iRandom), Boolean.TRUE);
        }
        return new Pair(Integer.valueOf(iRandom), Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a */
    private void m23084a() {
        try {
            View view = this.f25290v;
            if (view == null) {
                return;
            }
            view.setOnTouchListener(new c());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m23087a(float f2, float f3) {
        try {
            if (this.f25273e == null) {
                return false;
            }
            Rect rect = new Rect();
            this.f25273e.getGlobalVisibleRect(rect);
            return rect.contains((int) f2, (int) f3);
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public ValueAnimator m23081a(float f2, float f3, float f4, float f5) {
        try {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new d(f2, f4, f3, f5));
            return valueAnimatorOfFloat;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m23086a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        try {
            f fVar = this.f25282n;
            if (fVar == null) {
                return;
            }
            this.f25292x = true;
            fVar.mo22384a(str, str2, str3, str4, str5, str6, str7, str8);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

package com.beizi.fusion;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.widget.ScrollArcView;
import com.beizi.fusion.widget.ScrollClickView;

/* JADX INFO: renamed from: com.beizi.fusion.ln */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6374ln {

    /* JADX INFO: renamed from: a */
    private Context f25045a;

    /* JADX INFO: renamed from: b */
    private FrameLayout f25046b;

    /* JADX INFO: renamed from: c */
    private ScrollArcView f25047c;

    /* JADX INFO: renamed from: d */
    private TextView f25048d;

    /* JADX INFO: renamed from: e */
    private TextView f25049e;

    /* JADX INFO: renamed from: f */
    private AnimatorSet f25050f;

    /* JADX INFO: renamed from: g */
    private AnimatorSet f25051g;

    /* JADX INFO: renamed from: h */
    private AnimatorSet f25052h;

    /* JADX INFO: renamed from: i */
    private AnimatorSet f25053i;

    /* JADX INFO: renamed from: j */
    private AnimatorSet f25054j;

    /* JADX INFO: renamed from: k */
    private d f25055k;

    /* JADX INFO: renamed from: l */
    private AdSpacesBean.BuyerBean.ScrollClickBean f25056l;

    /* JADX INFO: renamed from: m */
    private int f25057m;

    /* JADX INFO: renamed from: n */
    private String f25058n;

    /* JADX INFO: renamed from: o */
    private boolean f25059o;

    /* JADX INFO: renamed from: p */
    private boolean f25060p;

    /* JADX INFO: renamed from: q */
    private int f25061q;

    /* JADX INFO: renamed from: r */
    private int f25062r;

    /* JADX INFO: renamed from: s */
    private View f25063s;

    /* JADX INFO: renamed from: t */
    private View f25064t;

    /* JADX INFO: renamed from: u */
    private boolean f25065u;

    /* JADX INFO: renamed from: v */
    private boolean f25066v;

    /* JADX INFO: renamed from: w */
    private int f25067w;

    /* JADX INFO: renamed from: com.beizi.fusion.ln$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6374ln.this.f25065u) {
                return;
            }
            int[] iArr = {((int) (((double) C6374ln.this.f25061q) * 0.1d)) / 2, (int) (((double) C6374ln.this.f25062r) * 0.8d)};
            int[] iArrM24190b = AbstractC6555rl.m24190b(((int) (((double) C6374ln.this.f25061q) * 0.9d)) / 2, AbstractC6670vo.m25097a(C6374ln.this.f25045a, 65.0f) / 2);
            C6374ln.this.m22839a(String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]), String.valueOf(iArrM24190b[0]), String.valueOf(iArrM24190b[1]), String.valueOf(iArrM24190b[0] + iArr[0]), String.valueOf(iArrM24190b[1] + iArr[1]));
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ln$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Runnable {

        /* JADX INFO: renamed from: com.beizi.fusion.ln$b$a */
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
                    if (C6374ln.this.f25053i != null) {
                        C6374ln.this.f25053i.start();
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
                C6374ln.this.m22851f();
                C6374ln.this.m22849e();
                C6374ln.this.m22852g();
                C6374ln.this.f25053i = new AnimatorSet();
                if ("all".equals(C6374ln.this.f25058n)) {
                    C6374ln.this.f25053i.playTogether(C6374ln.this.f25050f, C6374ln.this.f25052h);
                } else {
                    C6374ln.this.f25053i.playTogether(C6374ln.this.f25051g, C6374ln.this.f25050f, C6374ln.this.f25052h);
                }
                C6374ln.this.f25053i.addListener(new a());
                C6374ln.this.f25053i.start();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ln$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        float f25071a;

        /* JADX INFO: renamed from: b */
        float f25072b;

        /* JADX INFO: renamed from: c */
        float f25073c;

        /* JADX INFO: renamed from: d */
        float f25074d;

        /* JADX INFO: renamed from: e */
        float f25075e;

        /* JADX INFO: renamed from: f */
        float f25076f;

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
                this.f25071a = motionEvent.getX();
                this.f25072b = motionEvent.getY();
                this.f25073c = motionEvent.getX();
                this.f25074d = motionEvent.getY();
                this.f25075e = motionEvent.getRawX();
                this.f25076f = motionEvent.getRawY();
            } else if (action != 1) {
                if (action == 2) {
                    this.f25073c = motionEvent.getX();
                    this.f25074d = motionEvent.getY();
                }
            } else if (C6374ln.this.f25067w != 1) {
                float f = this.f25074d - this.f25072b;
                if (f <= 0.0f || Math.abs(f) <= C6374ln.this.f25057m) {
                    float f2 = this.f25074d - this.f25072b;
                    if (f2 >= 0.0f || Math.abs(f2) <= C6374ln.this.f25057m) {
                        float f3 = this.f25073c - this.f25071a;
                        if (f3 >= 0.0f || Math.abs(f3) <= C6374ln.this.f25057m) {
                            float f4 = this.f25073c - this.f25071a;
                            if (f4 > 0.0f && Math.abs(f4) > C6374ln.this.f25057m && ("right".equalsIgnoreCase(C6374ln.this.f25058n) || C6374ln.this.f25059o)) {
                                C6374ln.this.m22839a(this.f25071a + "", this.f25072b + "", this.f25075e + "", this.f25076f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                            }
                        } else if ("left".equalsIgnoreCase(C6374ln.this.f25058n) || C6374ln.this.f25059o) {
                            C6374ln.this.m22839a(this.f25071a + "", this.f25072b + "", this.f25075e + "", this.f25076f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                        }
                    } else if (ScrollClickView.DIR_UP.equalsIgnoreCase(C6374ln.this.f25058n) || C6374ln.this.f25059o) {
                        C6374ln.this.m22839a(this.f25071a + "", this.f25072b + "", this.f25075e + "", this.f25076f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                    }
                } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(C6374ln.this.f25058n) || C6374ln.this.f25059o) {
                    C6374ln.this.m22839a(this.f25071a + "", this.f25072b + "", this.f25075e + "", this.f25076f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                }
            } else if (C6374ln.this.m22840a(this.f25075e, this.f25076f)) {
                if (C6374ln.this.f25066v) {
                    C6374ln.this.m22839a(this.f25071a + "", this.f25072b + "", this.f25075e + "", this.f25076f + "", motionEvent.getX() + "", motionEvent.getY() + "", motionEvent.getRawX() + "", motionEvent.getRawY() + "");
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ln$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo22377a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8);
    }

    public C6374ln(Context context) {
        this.f25045a = context;
    }

    /* JADX INFO: renamed from: b */
    private void m22844b() {
        AnimatorSet animatorSet = this.f25050f;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.f25050f = null;
        AnimatorSet animatorSet2 = this.f25052h;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.f25052h = null;
        AnimatorSet animatorSet3 = this.f25051g;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        this.f25051g = null;
        AnimatorSet animatorSet4 = this.f25053i;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
        AnimatorSet animatorSet5 = this.f25054j;
        if (animatorSet5 != null) {
            animatorSet5.cancel();
        }
        this.f25054j = null;
        this.f25053i = null;
    }

    /* JADX INFO: renamed from: d */
    private void m22847d() {
        String downloadDetails;
        try {
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f25056l;
            if (scrollClickBean != null) {
                String title = scrollClickBean.getTitle();
                if (this.f25048d != null) {
                    if (!TextUtils.isEmpty(title)) {
                        if ("left".equals(this.f25058n) || "right".equals(this.f25058n)) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            for (int i = 0; i < title.length(); i++) {
                                if (i > 0) {
                                    spannableStringBuilder.append((CharSequence) "\n");
                                }
                                spannableStringBuilder.append(title.charAt(i));
                            }
                            this.f25048d.setText(spannableStringBuilder);
                            this.f25048d.setSingleLine(false);
                            this.f25048d.setMaxLines(title.length());
                        } else {
                            this.f25048d.setText(title);
                        }
                    }
                    int titleFont = this.f25056l.getTitleFont();
                    if (titleFont > 0) {
                        this.f25048d.setTextSize(2, titleFont);
                    }
                }
                if (this.f25060p) {
                    downloadDetails = this.f25056l.getDownloadDetails();
                    if (TextUtils.isEmpty(downloadDetails)) {
                        downloadDetails = "下载应用";
                    }
                } else {
                    downloadDetails = this.f25056l.getDetails();
                }
                int detailsFont = this.f25056l.getDetailsFont();
                if (this.f25049e != null) {
                    if (!TextUtils.isEmpty(downloadDetails)) {
                        if ("left".equals(this.f25058n) || "right".equals(this.f25058n)) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                            for (int i2 = 0; i2 < downloadDetails.length(); i2++) {
                                if (i2 > 0) {
                                    spannableStringBuilder2.append((CharSequence) "\n");
                                }
                                spannableStringBuilder2.append(downloadDetails.charAt(i2));
                            }
                            this.f25049e.setText(spannableStringBuilder2);
                            this.f25049e.setSingleLine(false);
                            this.f25049e.setMaxLines(downloadDetails.length());
                        } else {
                            this.f25049e.setText(downloadDetails);
                        }
                    }
                    if (detailsFont > 0) {
                        this.f25049e.setTextSize(2, detailsFont);
                    }
                }
            }
            AdSpacesBean.BuyerBean.ScrollClickPositionBean position = this.f25056l.getPosition();
            String width = position.getWidth();
            String str = "180";
            if (TextUtils.isEmpty(width) || "0".equals(width)) {
                width = "180";
            }
            int i3 = width.endsWith("%") ? (this.f25061q * Integer.parseInt(width.substring(0, width.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f25045a, Integer.parseInt(width));
            String height = position.getHeight();
            if (!TextUtils.isEmpty(width) && !"0".equals(width)) {
                str = height;
            }
            int i4 = str.endsWith("%") ? (this.f25062r * Integer.parseInt(str.substring(0, str.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f25045a, Integer.parseInt(str));
            String top2 = position.getTop();
            String centerX = position.getCenterX();
            if (TextUtils.isEmpty(centerX) || "0".equals(centerX)) {
                centerX = "50%";
            }
            if (TextUtils.isEmpty(top2) || "0".equals(top2)) {
                top2 = "50%";
            }
            int i5 = centerX.endsWith("%") ? (this.f25061q * Integer.parseInt(centerX.substring(0, centerX.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f25045a, Integer.parseInt(centerX));
            int i6 = top2.endsWith("%") ? (this.f25062r * Integer.parseInt(top2.substring(0, top2.indexOf("%")))) / 100 : AbstractC6670vo.m25097a(this.f25045a, Integer.parseInt(top2));
            if (ScrollClickView.DIR_DOWN.equals(this.f25058n)) {
                if (this.f25047c != null) {
                    this.f25047c.setLayoutParams(new FrameLayout.LayoutParams(-1, i4 + 100));
                    this.f25047c.setArcDirection(3);
                }
                if (this.f25046b != null) {
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, i4 + 100);
                    layoutParams.topMargin = 50;
                    this.f25046b.setLayoutParams(layoutParams);
                }
                if (this.f25064t != null) {
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams2.topMargin = -100;
                    layoutParams2.height = i4 + 300;
                    layoutParams2.width = -1;
                    this.f25064t.setLayoutParams(layoutParams2);
                }
            } else if ("left".equals(this.f25058n)) {
                int i7 = i3 * 2;
                if (this.f25047c != null) {
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(i7 + 10, -1);
                    layoutParams3.leftMargin = 150;
                    this.f25047c.setLayoutParams(layoutParams3);
                    this.f25047c.setArcHeight(i7);
                    this.f25047c.setArcDirection(2);
                }
                if (this.f25046b != null) {
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((i7 + 10) / 2, -1);
                    layoutParams4.leftMargin = 150;
                    this.f25046b.setLayoutParams(layoutParams4);
                }
                if (this.f25064t != null) {
                    FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams5.leftMargin = (this.f25061q - ((i7 + 10) / 2)) - 150;
                    layoutParams5.height = -1;
                    layoutParams5.width = i7 + 150;
                    this.f25064t.setLayoutParams(layoutParams5);
                }
            } else if ("right".equals(this.f25058n)) {
                int i8 = i3 * 2;
                if (this.f25047c != null) {
                    this.f25047c.setLayoutParams(new FrameLayout.LayoutParams(i8 + 10, -1));
                    this.f25047c.setArcHeight(i8);
                    this.f25047c.setArcDirection(1);
                }
                if (this.f25046b != null) {
                    FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(i8, -1);
                    layoutParams6.leftMargin = i8 / 4;
                    this.f25046b.setLayoutParams(layoutParams6);
                }
                if (this.f25064t != null) {
                    FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams7.leftMargin = (-(i8 + 10)) / 2;
                    layoutParams7.height = -1;
                    layoutParams7.width = i8 + 150;
                    this.f25064t.setLayoutParams(layoutParams7);
                }
            } else if ("all".equals(this.f25058n)) {
                if (this.f25047c != null) {
                    FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(i3, i4);
                    layoutParams8.gravity = 17;
                    this.f25047c.setLayoutParams(layoutParams8);
                    this.f25047c.setArcDirection(4);
                }
                if (this.f25064t != null) {
                    FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-1, -2);
                    layoutParams9.height = i4 + 200;
                    int i9 = i3 + 200;
                    layoutParams9.width = i9;
                    layoutParams9.leftMargin = i5 - (i9 / 2);
                    layoutParams9.topMargin = i6 - 100;
                    this.f25064t.setLayoutParams(layoutParams9);
                }
            }
            m22837a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m22849e() {
        try {
            ScrollArcView scrollArcView = this.f25047c;
            if (scrollArcView == null) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(scrollArcView, "alpha", 0.3f, 0.45f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25047c, "alpha", 0.45f, 0.3f);
            objectAnimatorOfFloat.setDuration(700L);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            AnimatorSet animatorSet = new AnimatorSet();
            this.f25052h = animatorSet;
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m22851f() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        try {
            if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f25058n)) {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25047c, "scaleX", 1.0f, 1.1f, 1.0f);
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25047c, "scaleY", 1.0f, 1.1f, 1.0f);
            } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f25058n) || "left".equalsIgnoreCase(this.f25058n)) {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25047c, "scaleX", 1.1f, 1.0f, 1.1f);
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25047c, "scaleY", 1.1f, 1.0f, 1.1f);
            } else if ("right".equalsIgnoreCase(this.f25058n) || "all".equalsIgnoreCase(this.f25058n)) {
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25047c, "scaleX", 1.0f, 1.1f, 1.0f);
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25047c, "scaleY", 1.0f, 1.1f, 1.0f);
            } else {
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
            this.f25050f = animatorSet;
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat);
            this.f25050f.setDuration(1000L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m22852g() {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        try {
            if (ScrollClickView.DIR_UP.equalsIgnoreCase(this.f25058n)) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25047c, "translationY", 0.0f, 80.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25047c, "translationY", 80.0f, 0.0f);
            } else if (ScrollClickView.DIR_DOWN.equalsIgnoreCase(this.f25058n)) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25047c, "translationY", 80.0f, 0.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25047c, "translationY", 0.0f, 80.0f);
            } else if ("left".equalsIgnoreCase(this.f25058n)) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25047c, "translationX", -80.0f, 0.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25047c, "translationX", 0.0f, -80.0f);
            } else if ("right".equalsIgnoreCase(this.f25058n)) {
                objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f25047c, "translationX", 0.0f, 80.0f);
                objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f25047c, "translationX", 80.0f, 0.0f);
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
            this.f25051g = animatorSet;
            animatorSet.playSequentially(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    private void m22855h() {
        try {
            AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean = this.f25056l;
            if (scrollClickBean == null) {
                return;
            }
            int randomClickNum = scrollClickBean.getRandomClickNum();
            int randomClickTime = this.f25056l.getRandomClickTime();
            if (((Boolean) m22836a(randomClickNum).second).booleanValue()) {
                AbstractC6137d9.m20680a(new a(), randomClickTime + (((Integer) r0.first).intValue() * 10));
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public void m22867c() {
        try {
            m22844b();
            this.f25045a = null;
            this.f25064t = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public void m22868i() {
        try {
            this.f25047c.post(new b());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public View m22864a(View view) {
        try {
            this.f25063s = view;
            if (ScrollClickView.DIR_DOWN.equals(this.f25058n)) {
                this.f25064t = LayoutInflater.from(this.f25045a).inflate(C5985R.layout.beizi_scroll_slide_view_down, (ViewGroup) null);
            } else if ("left".equals(this.f25058n)) {
                this.f25064t = LayoutInflater.from(this.f25045a).inflate(C5985R.layout.beizi_scroll_slide_view_left, (ViewGroup) null);
            } else if ("right".equals(this.f25058n)) {
                this.f25064t = LayoutInflater.from(this.f25045a).inflate(C5985R.layout.beizi_scroll_slide_view_right, (ViewGroup) null);
            } else if ("all".equals(this.f25058n)) {
                this.f25064t = LayoutInflater.from(this.f25045a).inflate(C5985R.layout.beizi_scroll_slide_view_all, (ViewGroup) null);
            }
            this.f25047c = (ScrollArcView) this.f25064t.findViewById(C5985R.id.slide_arc);
            this.f25046b = (FrameLayout) this.f25064t.findViewById(C5985R.id.slide_text_container);
            this.f25048d = (TextView) this.f25064t.findViewById(C5985R.id.slide_title);
            this.f25049e = (TextView) this.f25064t.findViewById(C5985R.id.slide_detail);
            m22847d();
            return this.f25064t;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22865a(d dVar) {
        this.f25055k = dVar;
    }

    /* JADX INFO: renamed from: a */
    public void m22866a(AdSpacesBean.BuyerBean.ScrollClickBean scrollClickBean, boolean z, boolean z2, int i, int i2) {
        this.f25056l = scrollClickBean;
        this.f25059o = z;
        this.f25060p = z2;
        this.f25061q = i;
        this.f25062r = i2;
        if (i <= 0) {
            this.f25061q = AbstractC6670vo.m25116j(this.f25045a);
        }
        if (this.f25062r <= 0) {
            this.f25062r = AbstractC6670vo.m25113g(this.f25045a);
        }
        if (this.f25056l != null) {
            this.f25057m = AbstractC6670vo.m25097a(this.f25045a, r1.getScrollDistance());
            this.f25058n = this.f25056l.getScrollDirection();
            this.f25066v = this.f25056l.getSupportClick() == 1;
            this.f25067w = this.f25056l.getRegionalSlide();
        }
        if ("all".equals(this.f25058n)) {
            this.f25059o = true;
        }
        m22855h();
    }

    /* JADX INFO: renamed from: a */
    public static Pair m22836a(int i) {
        int iRandom = (int) ((Math.random() * 100.0d) + 1.0d);
        if (iRandom <= i) {
            return new Pair(Integer.valueOf(iRandom), Boolean.TRUE);
        }
        return new Pair(Integer.valueOf(iRandom), Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a */
    private void m22837a() {
        try {
            View view = this.f25063s;
            if (view == null) {
                return;
            }
            view.setOnTouchListener(new c());
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m22840a(float f, float f2) {
        try {
            if (this.f25047c == null) {
                return false;
            }
            Rect rect = new Rect();
            this.f25047c.getGlobalVisibleRect(rect);
            return rect.contains((int) f, (int) f2);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m22839a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        try {
            d dVar = this.f25055k;
            if (dVar == null) {
                return;
            }
            this.f25065u = true;
            dVar.mo22377a(str, str2, str3, str4, str5, str6, str7, str8);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

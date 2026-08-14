package com.beizi.fusion.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.motion.widget.Key;
import com.beizi.fusion.AbstractC6396mh;
import com.beizi.fusion.AbstractC6670vo;
import com.beizi.fusion.AbstractC6798yn;
import com.beizi.fusion.C5985R;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class TwistView extends RelativeLayout {
    public static final long DELAY_TIME_TWIST = 100;

    /* JADX INFO: renamed from: A */
    private int f27322A;

    /* JADX INFO: renamed from: B */
    private int f27323B;

    /* JADX INFO: renamed from: C */
    private InterfaceC6735i f27324C;

    /* JADX INFO: renamed from: D */
    private int f27325D;

    /* JADX INFO: renamed from: E */
    private boolean f27326E;

    /* JADX INFO: renamed from: F */
    private int f27327F;

    /* JADX INFO: renamed from: G */
    private int f27328G;

    /* JADX INFO: renamed from: H */
    private int f27329H;

    /* JADX INFO: renamed from: I */
    private boolean f27330I;

    /* JADX INFO: renamed from: J */
    private Handler f27331J;

    /* JADX INFO: renamed from: a */
    private View f27332a;

    /* JADX INFO: renamed from: b */
    private View f27333b;

    /* JADX INFO: renamed from: c */
    private View f27334c;

    /* JADX INFO: renamed from: d */
    private View f27335d;

    /* JADX INFO: renamed from: e */
    private BackArrowView f27336e;

    /* JADX INFO: renamed from: f */
    private BackArrowView f27337f;

    /* JADX INFO: renamed from: g */
    private BackArrowView f27338g;

    /* JADX INFO: renamed from: h */
    private ShakeView f27339h;

    /* JADX INFO: renamed from: i */
    private TextView f27340i;

    /* JADX INFO: renamed from: j */
    private TextView f27341j;

    /* JADX INFO: renamed from: k */
    private int f27342k;

    /* JADX INFO: renamed from: l */
    private ObjectAnimator f27343l;

    /* JADX INFO: renamed from: m */
    private final int f27344m;

    /* JADX INFO: renamed from: n */
    private final int f27345n;

    /* JADX INFO: renamed from: o */
    private final long f27346o;

    /* JADX INFO: renamed from: p */
    private final long f27347p;

    /* JADX INFO: renamed from: q */
    private final long f27348q;

    /* JADX INFO: renamed from: r */
    private String f27349r;

    /* JADX INFO: renamed from: s */
    private String f27350s;

    /* JADX INFO: renamed from: t */
    private String f27351t;

    /* JADX INFO: renamed from: u */
    private long f27352u;

    /* JADX INFO: renamed from: v */
    private Timer f27353v;

    /* JADX INFO: renamed from: w */
    private TimerTask f27354w;

    /* JADX INFO: renamed from: x */
    private Timer f27355x;

    /* JADX INFO: renamed from: y */
    private TimerTask f27356y;

    /* JADX INFO: renamed from: z */
    private int f27357z;

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class HandlerC6727a extends Handler {
        public HandlerC6727a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            try {
                int i = message.what;
                if (i == 2000) {
                    TwistView twistView = TwistView.this;
                    twistView.updateStatus(twistView.f27325D);
                } else if (i == 1000) {
                    TwistView.this.m25470f();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6728b extends TimerTask {
        public C6728b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (TwistView.this.f27330I || TwistView.this.f27331J == null) {
                    return;
                }
                Message messageObtainMessage = TwistView.this.f27331J.obtainMessage();
                messageObtainMessage.what = 2000;
                TwistView.this.f27331J.sendMessage(messageObtainMessage);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6729c implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f27360a;

        public C6729c(int i) {
            this.f27360a = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                if (this.f27360a + 1 < TwistView.this.getCountAnimation() || TwistView.this.f27324C == null) {
                    return;
                }
                TwistView.this.f27330I = true;
                TwistView.this.f27324C.mo23072a();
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

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6730d implements ValueAnimator.AnimatorUpdateListener {
        public C6730d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((Float) valueAnimator.getAnimatedValue()).getClass();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6731e implements ValueAnimator.AnimatorUpdateListener {
        public C6731e() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ((Float) valueAnimator.getAnimatedValue()).getClass();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6732f extends TimerTask {
        public C6732f() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (TwistView.this.f27331J != null) {
                    TwistView.this.f27331J.sendEmptyMessage(1000);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6733g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f27365a;

        public C6733g(int i) {
            this.f27365a = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            if (TwistView.this.m25463c()) {
                return;
            }
            TwistView.this.getCountAnimation();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class C6734h extends AnimatorListenerAdapter {
        public C6734h() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.widget.TwistView$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface InterfaceC6735i {
        /* JADX INFO: renamed from: a */
        void mo23072a();
    }

    public TwistView(Context context) {
        super(context);
        this.f27344m = 1000;
        this.f27345n = 2000;
        this.f27346o = 500L;
        this.f27347p = 0L;
        this.f27348q = 0L;
        this.f27349r = "#FFFFFFFF";
        this.f27350s = "#99FFFFFF";
        this.f27351t = "#33FFFFFF";
        this.f27352u = 1000L;
        this.f27357z = 0;
        this.f27322A = 0;
        this.f27323B = 0;
        this.f27325D = 0;
        this.f27326E = true;
        this.f27327F = 3;
        this.f27328G = 1;
        this.f27329H = 95;
        this.f27330I = false;
        this.f27331J = new HandlerC6727a(Looper.getMainLooper());
        m25455a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getCountAnimation() {
        return (int) (this.f27352u / 100);
    }

    public void cancelArrowTimerTask() {
        try {
            Timer timer = this.f27355x;
            if (timer != null) {
                timer.cancel();
                this.f27355x = null;
            }
            TimerTask timerTask = this.f27356y;
            if (timerTask != null) {
                timerTask.cancel();
                this.f27356y = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void cancelTwistTimerTask() {
        try {
            Timer timer = this.f27353v;
            if (timer != null) {
                timer.cancel();
                this.f27353v = null;
            }
            TimerTask timerTask = this.f27354w;
            if (timerTask != null) {
                timerTask.cancel();
                this.f27354w = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void destroyView() {
        try {
            ShakeView shakeView = this.f27339h;
            if (shakeView != null) {
                shakeView.stopShake();
            }
            cancelTwistTimerTask();
            cancelArrowTimerTask();
            removeHandlerMsg();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @RequiresApi(api = 21)
    public void hideTargetView(View view, long j, int i) {
        try {
            int right = view.getRight();
            int top2 = (view.getTop() + view.getBottom()) / 2;
            float fMax = Math.max(view.getWidth(), view.getHeight());
            float countAnimation = fMax / getCountAnimation();
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, right, top2, fMax - (i * countAnimation), fMax - (countAnimation * (i + 1)));
            animatorCreateCircularReveal.setDuration(j);
            view.clearAnimation();
            animatorCreateCircularReveal.addListener(new C6734h());
            animatorCreateCircularReveal.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeHandlerMsg() {
        try {
            Handler handler = this.f27331J;
            if (handler != null) {
                handler.removeCallbacks(null);
                this.f27331J = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setDescribeText(String str) {
        try {
            TextView textView = this.f27341j;
            if (textView != null) {
                textView.setText(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setDurationAnimation(long j) {
        this.f27352u = j;
    }

    public void setJumpClickListener(View.OnClickListener onClickListener) {
        View view = this.f27335d;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public void setJumpOnTouchListener(View.OnTouchListener onTouchListener) {
        View view = this.f27335d;
        if (view != null) {
            view.setOnTouchListener(onTouchListener);
        }
    }

    public void setMainTitleText(String str) {
        try {
            TextView textView = this.f27340i;
            if (textView != null) {
                textView.setText(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setRotationEndCallback(InterfaceC6735i interfaceC6735i) {
        this.f27324C = interfaceC6735i;
    }

    public void setTwistTotalLayoutBg(String str) {
        View view = this.f27335d;
        if (view != null) {
            try {
                AbstractC6798yn.m26179a(view, str, 0, "", 100);
            } catch (Exception e) {
                AbstractC6396mh.m23010c("TwistView", " e : " + e);
            }
        }
    }

    public void setTwistTotalLayoutWidthAndHeight(int i, int i2) {
        try {
            View view = this.f27335d;
            if (view != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
                layoutParams.width = i;
                layoutParams.height = i2 - AbstractC6670vo.m25097a(getContext(), this.f27329H);
                this.f27335d.setPadding(AbstractC6670vo.m25097a(getContext(), 0.0f), AbstractC6670vo.m25097a(getContext(), this.f27327F), AbstractC6670vo.m25097a(getContext(), 0.0f), AbstractC6670vo.m25097a(getContext(), this.f27327F));
                this.f27335d.setLayoutParams(layoutParams);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @RequiresApi(api = 21)
    public void showTargetView(View view, long j, int i) {
        try {
            float fMax = Math.max(view.getWidth(), view.getHeight()) / getCountAnimation();
            Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view, view.getRight(), (view.getTop() + view.getBottom()) / 2, (i * fMax) + 0.0f, fMax * (i + 1));
            animatorCreateCircularReveal.setDuration(j);
            view.clearAnimation();
            animatorCreateCircularReveal.addListener(new C6733g(i));
            animatorCreateCircularReveal.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void startTwistTimerTask() {
        try {
            if (this.f27353v == null) {
                this.f27353v = new Timer();
            }
            if (this.f27354w == null) {
                this.f27354w = new C6728b();
            }
            this.f27353v.scheduleAtFixedRate(this.f27354w, 0L, 100L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateRollStatus(int i) {
        this.f27325D = i;
    }

    @RequiresApi(api = 21)
    public void updateStatus(int i) {
        if (i == 0) {
            return;
        }
        try {
            int countAnimation = getCountAnimation();
            if (this.f27323B != i) {
                if (this.f27326E) {
                    this.f27322A = 0;
                } else {
                    this.f27322A = countAnimation - this.f27322A;
                }
                this.f27323B = i;
            }
            if (this.f27322A < 0) {
                this.f27322A = 0;
            }
            if (this.f27322A >= countAnimation) {
                if (this.f27326E) {
                    this.f27322A = 0;
                } else {
                    this.f27322A = countAnimation;
                }
            }
            int i2 = this.f27322A;
            if (i2 < 0 || i2 > countAnimation) {
                return;
            }
            m25458a(this.f27333b, this.f27332a, 100L, i, i2);
            this.f27322A++;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m25460b() {
        try {
            this.f27332a = findViewById(C5985R.id.beizi_twist_go_imageview);
            this.f27335d = findViewById(C5985R.id.beizi_twist_shake_total_layout);
            this.f27333b = findViewById(C5985R.id.beizi_twist_total_layout);
            this.f27334c = findViewById(C5985R.id.beizi_twist_right_total_layout);
            this.f27340i = (TextView) findViewById(C5985R.id.beizi_twist_title_text);
            this.f27341j = (TextView) findViewById(C5985R.id.beizi_twist_describe_text);
            this.f27336e = (BackArrowView) findViewById(C5985R.id.beizi_twist_right_first_image);
            this.f27337f = (BackArrowView) findViewById(C5985R.id.beizi_twist_right_second_image);
            this.f27338g = (BackArrowView) findViewById(C5985R.id.beizi_twist_right_third_image);
            ShakeView shakeView = (ShakeView) findViewById(C5985R.id.beizi_twist_top_view);
            this.f27339h = shakeView;
            shakeView.updateTwistRollAnim();
            setTwistTotalLayoutBg("#d9333333");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public boolean m25463c() {
        return this.f27323B == 1;
    }

    /* JADX INFO: renamed from: d */
    private void m25466d() {
        try {
            if (this.f27355x == null) {
                this.f27355x = new Timer();
            }
            if (this.f27356y == null) {
                this.f27356y = new C6732f();
            }
            this.f27355x.schedule(this.f27356y, 0L, 500L);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m25468e() {
        try {
            ShakeView shakeView = this.f27339h;
            if (shakeView != null) {
                shakeView.startShake();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m25470f() {
        try {
            int i = this.f27342k;
            if (i == 0) {
                BackArrowView backArrowView = this.f27336e;
                if (backArrowView != null) {
                    backArrowView.setViewColor(Color.parseColor(this.f27349r));
                }
                BackArrowView backArrowView2 = this.f27337f;
                if (backArrowView2 != null) {
                    backArrowView2.setViewColor(Color.parseColor(this.f27350s));
                }
                BackArrowView backArrowView3 = this.f27338g;
                if (backArrowView3 != null) {
                    backArrowView3.setViewColor(Color.parseColor(this.f27351t));
                }
            } else if (i == 1) {
                BackArrowView backArrowView4 = this.f27336e;
                if (backArrowView4 != null) {
                    backArrowView4.setViewColor(Color.parseColor(this.f27351t));
                }
                BackArrowView backArrowView5 = this.f27337f;
                if (backArrowView5 != null) {
                    backArrowView5.setViewColor(Color.parseColor(this.f27349r));
                }
                BackArrowView backArrowView6 = this.f27338g;
                if (backArrowView6 != null) {
                    backArrowView6.setViewColor(Color.parseColor(this.f27350s));
                }
            } else if (i == 2) {
                BackArrowView backArrowView7 = this.f27336e;
                if (backArrowView7 != null) {
                    backArrowView7.setViewColor(Color.parseColor(this.f27350s));
                }
                BackArrowView backArrowView8 = this.f27337f;
                if (backArrowView8 != null) {
                    backArrowView8.setViewColor(Color.parseColor(this.f27351t));
                }
                BackArrowView backArrowView9 = this.f27338g;
                if (backArrowView9 != null) {
                    backArrowView9.setViewColor(Color.parseColor(this.f27349r));
                }
            }
            int i2 = this.f27342k;
            if (i2 == 2) {
                this.f27342k = 0;
            } else {
                this.f27342k = i2 + 1;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25455a() {
        try {
            View.inflate(getContext(), C5985R.layout.beizi_twist_view, this);
            m25460b();
            m25468e();
            m25466d();
            startTwistTimerTask();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25458a(View view, View view2, long j, int i, int i2) {
        if (view != null) {
            try {
                if (view.getVisibility() == 0 && view.getParent() != null && view.hasWindowFocus()) {
                    if (i == 1) {
                        hideTargetView(view, j, i2);
                        m25456a(view2, view.getRight(), j, true, i2);
                    } else {
                        if (i != 2 || this.f27326E) {
                            return;
                        }
                        showTargetView(view, j, i2);
                        m25456a(view2, view.getRight(), j, false, i2);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m25461b(View view, float f, long j, boolean z, int i) {
        try {
            if (z) {
                float width = f - view.getWidth();
                float countAnimation = width / getCountAnimation();
                float f2 = i * countAnimation;
                float f3 = f2 + 0.0f;
                float f4 = countAnimation + f2;
                if (f3 > 0.0f || f4 > 0.0f) {
                    this.f27326E = false;
                }
                if ((f3 >= width || f4 >= width) && i >= getCountAnimation()) {
                    return;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f3, f4);
                this.f27343l = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(j);
                this.f27343l.start();
                this.f27343l.addListener(new C6729c(i));
                return;
            }
            float width2 = f - view.getWidth();
            float countAnimation2 = width2 / getCountAnimation();
            float f5 = width2 - (i * countAnimation2);
            float f6 = width2 - ((i + 1) * countAnimation2);
            if (f5 >= 0.0f && f6 >= 0.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", f5, f6);
                this.f27343l = objectAnimatorOfFloat2;
                objectAnimatorOfFloat2.setDuration(j);
                this.f27343l.start();
                return;
            }
            this.f27326E = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25456a(View view, float f, long j, boolean z, int i) {
        try {
            m25461b(view, f, j, z, i);
            m25457a(view, j, z, i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25457a(View view, long j, boolean z, int i) {
        try {
            if (z) {
                float countAnimation = 360.0f / getCountAnimation();
                float f = (i * countAnimation) + 0.0f;
                float f2 = countAnimation * (i + 1);
                if (f <= 360.0f && f2 <= 360.0f) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, Key.ROTATION, f, f2);
                    objectAnimatorOfFloat.setDuration(j);
                    objectAnimatorOfFloat.addUpdateListener(new C6730d());
                    objectAnimatorOfFloat.start();
                    return;
                }
                return;
            }
            float countAnimation2 = (-360.0f) / getCountAnimation();
            float f3 = (i * countAnimation2) + 0.0f;
            float f4 = countAnimation2 * (i + 1);
            if (f3 >= -360.0f && f4 >= -360.0f) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, Key.ROTATION, f3, f4);
                objectAnimatorOfFloat2.setDuration(j);
                objectAnimatorOfFloat2.addUpdateListener(new C6731e());
                objectAnimatorOfFloat2.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public TwistView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f27344m = 1000;
        this.f27345n = 2000;
        this.f27346o = 500L;
        this.f27347p = 0L;
        this.f27348q = 0L;
        this.f27349r = "#FFFFFFFF";
        this.f27350s = "#99FFFFFF";
        this.f27351t = "#33FFFFFF";
        this.f27352u = 1000L;
        this.f27357z = 0;
        this.f27322A = 0;
        this.f27323B = 0;
        this.f27325D = 0;
        this.f27326E = true;
        this.f27327F = 3;
        this.f27328G = 1;
        this.f27329H = 95;
        this.f27330I = false;
        this.f27331J = new HandlerC6727a(Looper.getMainLooper());
        m25455a();
    }

    public TwistView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27344m = 1000;
        this.f27345n = 2000;
        this.f27346o = 500L;
        this.f27347p = 0L;
        this.f27348q = 0L;
        this.f27349r = "#FFFFFFFF";
        this.f27350s = "#99FFFFFF";
        this.f27351t = "#33FFFFFF";
        this.f27352u = 1000L;
        this.f27357z = 0;
        this.f27322A = 0;
        this.f27323B = 0;
        this.f27325D = 0;
        this.f27326E = true;
        this.f27327F = 3;
        this.f27328G = 1;
        this.f27329H = 95;
        this.f27330I = false;
        this.f27331J = new HandlerC6727a(Looper.getMainLooper());
        m25455a();
    }
}

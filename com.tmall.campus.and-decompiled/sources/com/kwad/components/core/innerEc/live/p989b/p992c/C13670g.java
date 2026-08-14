package com.kwad.components.core.innerEc.live.p989b.p992c;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13661a;
import com.kwad.components.core.innerEc.live.p999i.C13716c;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.p1151g.AbstractC15342b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15550ae;
import com.kwad.sdk.widget.KSLinearLayout;
import java.util.Arrays;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.c.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13670g extends C13661a {

    /* JADX INFO: renamed from: Vs */
    private EditText f59001Vs;

    /* JADX INFO: renamed from: Vt */
    private View f59002Vt;

    /* JADX INFO: renamed from: Wi */
    private boolean f59003Wi;

    /* JADX INFO: renamed from: Wp */
    private ViewGroup.MarginLayoutParams f59010Wp;

    /* JADX INFO: renamed from: Wq */
    private KSLinearLayout f59011Wq;

    /* JADX INFO: renamed from: Wr */
    private ViewGroup f59012Wr;

    /* JADX INFO: renamed from: Ws */
    private String f59013Ws;

    /* JADX INFO: renamed from: Wt */
    private TextView f59014Wt;

    /* JADX INFO: renamed from: Wu */
    private View f59015Wu;

    /* JADX INFO: renamed from: Wv */
    private ViewGroup.MarginLayoutParams f59016Wv;

    /* JADX INFO: renamed from: Ww */
    private int f59017Ww;

    /* JADX INFO: renamed from: Wx */
    private int f59018Wx;

    /* JADX INFO: renamed from: qE */
    private ViewTreeObserver.OnGlobalLayoutListener f59020qE;

    /* JADX INFO: renamed from: jk */
    private final Handler f59019jk = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: Wj */
    private boolean f59004Wj = false;

    /* JADX INFO: renamed from: Wk */
    private int f59005Wk = 0;

    /* JADX INFO: renamed from: Wl */
    private boolean f59006Wl = false;

    /* JADX INFO: renamed from: Wm */
    private boolean f59007Wm = false;

    /* JADX INFO: renamed from: Wn */
    private int f59008Wn = 0;

    /* JADX INFO: renamed from: Wo */
    private ValueAnimator f59009Wo = null;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63614a(C13670g c13670g, int i, int i2) {
        return m63631k(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63615a(C13670g c13670g, boolean z) {
        c13670g.f59007Wm = true;
        return true;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        KSLinearLayout kSLinearLayout = (KSLinearLayout) findViewById(C14385R.id.ksad_comment_edit_layout);
        this.f59011Wq = kSLinearLayout;
        this.f59010Wp = (ViewGroup.MarginLayoutParams) kSLinearLayout.getLayoutParams();
        ViewGroup viewGroup = (ViewGroup) findViewById(C14385R.id.comment_edit_root);
        this.f59012Wr = viewGroup;
        viewGroup.setVisibility(8);
        this.f59001Vs = (EditText) findViewById(C14385R.id.ksad_comment_edit);
        View viewFindViewById = findViewById(C14385R.id.ksad_comment_send);
        this.f59002Vt = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f59014Wt = (TextView) findViewById(C14385R.id.ksad_comment_edit_count);
        View viewFindViewById2 = findViewById(C14385R.id.ksad_live_ad_container);
        this.f59015Wu = viewFindViewById2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        this.f59016Wv = marginLayoutParams;
        this.f59017Ww = marginLayoutParams.bottomMargin;
        this.f59011Wq.setRadius(C14445a.m66635a(r0.getContext(), 24.0f), C14445a.m66635a(this.f59011Wq.getContext(), 24.0f), 0.0f, 0.0f);
        this.f59018Wx = C14445a.m66663l(getActivity());
    }

    @Override // com.kwad.components.core.innerEc.live.p989b.p990a.C13661a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        this.f58883Ub.f58899UN = new AbstractC15342b<Object, Object>() { // from class: com.kwad.components.core.innerEc.live.b.c.g.1
            @Override // com.kwad.sdk.p1151g.AbstractC15342b
            public final Object apply(Object obj) {
                C13670g.m63615a(C13670g.this, true);
                C13670g.this.f59012Wr.setVisibility(0);
                C13670g.this.f59001Vs.requestFocus();
                C13670g.this.f59011Wq.setVisibility(0);
                C13670g.this.m63646so();
                return null;
            }
        };
        m63641sj();
        m63642sk();
        m63643sl();
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        m63645sn();
        m63640sc();
    }

    /* JADX INFO: renamed from: sj */
    private void m63641sj() {
        int iM63760sK = C13716c.m63760sK();
        if (iM63760sK >= 0) {
            m63618aY(iM63760sK);
        } else {
            m63618aY(C13716c.m63759c(ServiceProvider.getContext(), false));
        }
    }

    /* JADX INFO: renamed from: sk */
    private void m63642sk() {
        if (this.f59020qE == null) {
            this.f59020qE = m63647y(findViewById(C14385R.id.ksad_live_frag_root));
        }
        getRootView().getViewTreeObserver().addOnGlobalLayoutListener(this.f59020qE);
    }

    /* JADX INFO: renamed from: sl */
    private void m63643sl() {
        this.f59001Vs.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.kwad.components.core.innerEc.live.b.c.g.2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (keyEvent == null) {
                    return false;
                }
                return i == 6 || keyEvent.getKeyCode() == 66;
            }
        });
        this.f59001Vs.addTextChangedListener(new TextWatcher() { // from class: com.kwad.components.core.innerEc.live.b.c.g.3
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                C13670g.this.f59013Ws = charSequence.toString().trim().replace("\n", "").replace("\r", "");
                C13670g.this.f59002Vt.setVisibility(TextUtils.isEmpty(C13670g.this.f59013Ws) ? 8 : 0);
                C13670g.this.f59001Vs.setHeight((C13670g.this.f59001Vs.getLineHeight() * C13670g.this.f59001Vs.getLineCount()) + C14445a.m66635a(C13670g.this.getContext(), 16.0f));
                if (C13670g.this.f59013Ws.length() > 34) {
                    C13670g.this.f59001Vs.setText(C13670g.this.f59013Ws.subSequence(0, 34));
                    C13670g.this.f59001Vs.setSelection(C13670g.this.f59013Ws.length());
                    C15550ae.m70826W(ServiceProvider.getContext(), "字数超出最大限制");
                }
                C13670g.this.f59014Wt.setVisibility(C13670g.this.f59013Ws.length() > 22 ? 0 : 8);
                C13670g.this.f59014Wt.setText(String.valueOf(34 - C13670g.this.f59013Ws.length()));
                C13670g.this.f59014Wt.setTextColor(Color.parseColor(C13670g.this.f59013Ws.length() == 34 ? "#FE3666" : "#C6C6C6"));
            }
        });
    }

    /* JADX INFO: renamed from: y */
    private ViewTreeObserver.OnGlobalLayoutListener m63647y(final View view) {
        return new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.core.innerEc.live.b.c.g.4

            /* JADX INFO: renamed from: Wz */
            private int f59027Wz = 0;

            /* JADX INFO: renamed from: WA */
            private boolean f59024WA = false;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Context context = ServiceProvider.getContext();
                if (C13670g.this.getActivity() != null) {
                    C13670g.this.getActivity().getWindow();
                }
                int iM63756az = C13716c.m63756az(context);
                Rect rect = new Rect();
                view.getWindowVisibleDisplayFrame(rect);
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int height = view.getHeight();
                C14994c.m68256w("LiveInputPresenter", "rect:" + rect + ",location:" + Arrays.toString(iArr) + ", viewHeight: " + height);
                int iHeight = rect.height();
                if (iHeight <= height) {
                    height = iHeight;
                }
                C14994c.m68256w("LiveInputPresenter", "visibleHeight:" + height + ",curNavigationVisible:false,curNavigationHeight:0,location[1]:" + iArr[1]);
                int i = height - this.f59027Wz;
                int iM63757b = C13716c.m63757b(ServiceProvider.getContext(), false);
                int i2 = this.f59027Wz;
                if (i2 == 0 || i2 == height) {
                    if (!C13670g.this.f59003Wi && this.f59027Wz == height && !C13670g.this.f59004Wj) {
                        C13670g.this.f59019jk.removeCallbacksAndMessages(null);
                        C13670g.this.f59019jk.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.innerEc.live.b.c.g.4.1
                            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                            public final void doTask() {
                                C13670g.this.m63644sm();
                            }
                        }, 600L);
                    }
                    this.f59027Wz = height;
                    this.f59024WA = false;
                    return;
                }
                if (!C13670g.m63614a(C13670g.this, Math.abs(i) + rect.top + this.f59027Wz, iM63757b) && !C13670g.m63614a(C13670g.this, Math.abs(i) + rect.top + height, iM63757b) && ((C13670g.this.f59005Wk <= 0 || !C13670g.m63614a(C13670g.this, Math.abs(i), C13670g.this.f59005Wk)) && ((C13716c.m63760sK() <= 0 || !C13670g.m63614a(C13670g.this, Math.abs(i), C13716c.m63760sK())) && (C13670g.this.f59003Wi || Math.abs(i) <= C13716c.m63755ay(C13670g.this.getContext()))))) {
                    if (!C13670g.this.f59003Wi) {
                        Math.abs(i);
                        C13716c.m63755ay(C13670g.this.getContext());
                    }
                    if ((!this.f59024WA || !C13670g.m63614a(C13670g.this, Math.abs(i), iM63756az)) && C13670g.this.f59003Wi) {
                        int iM66648by = C14445a.m66648by(ServiceProvider.getContext());
                        if (iM66648by <= 0) {
                            iM66648by = iM63757b - (rect.top + height);
                        }
                        C13670g.this.f59005Wk = iM66648by;
                        C13670g c13670g = C13670g.this;
                        c13670g.m63617aX(c13670g.f59005Wk);
                        C13716c.m63758bc(C13670g.this.f59005Wk);
                    }
                } else if (i >= 0) {
                    C13670g.this.m63617aX(0);
                } else {
                    if (this.f59024WA) {
                        i -= iM63756az;
                    }
                    C13670g.this.f59005Wk = -i;
                    C13670g c13670g2 = C13670g.this;
                    c13670g2.m63616aW(c13670g2.f59005Wk);
                    C13716c.m63758bc(C13670g.this.f59005Wk);
                }
                this.f59027Wz = height;
                this.f59024WA = false;
            }
        };
    }

    /* JADX INFO: renamed from: k */
    private static boolean m63631k(int i, int i2) {
        return Math.abs(i - i2) <= 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sm */
    public void m63644sm() {
        this.f59004Wj = true;
        if (this.f59006Wl && !this.f59003Wi && C14445a.m66648by(ServiceProvider.getContext()) == 0) {
            this.f59005Wk = 0;
            m63616aW(0);
            C13716c.m63758bc(this.f59005Wk);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aW */
    public void m63616aW(int i) {
        m63618aY(i);
        this.f59003Wi = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: aX */
    public void m63617aX(int i) {
        if (this.f59003Wi) {
            if (i == 0) {
                m63640sc();
            }
            m63618aY(i);
        }
    }

    /* JADX INFO: renamed from: aY */
    private void m63618aY(int i) {
        if (this.f59007Wm) {
            final boolean z = ((float) i) < 200.0f;
            if (this.f59008Wn != i) {
                ValueAnimator valueAnimator = this.f59009Wo;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                this.f59008Wn = i;
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f59010Wp.bottomMargin, i);
                this.f59009Wo = valueAnimatorOfInt;
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.core.innerEc.live.b.c.g.5
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        C13670g.this.f59010Wp.bottomMargin = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                        C13670g.this.f59011Wq.setLayoutParams(C13670g.this.f59010Wp);
                        if (z) {
                            C13670g.this.f59016Wv.bottomMargin = (C13670g.this.f59017Ww - ((Integer) valueAnimator2.getAnimatedValue()).intValue()) + 66;
                        } else {
                            C13670g.this.f59016Wv.bottomMargin = (C13670g.this.f59017Ww + ((Integer) valueAnimator2.getAnimatedValue()).intValue()) - 66;
                        }
                        C13670g.this.f59015Wu.setLayoutParams(C13670g.this.f59016Wv);
                    }
                });
                this.f59009Wo.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.core.innerEc.live.b.c.g.6
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (z) {
                            C13670g.this.f59012Wr.setVisibility(8);
                            C13670g.this.f59016Wv.bottomMargin = C13670g.this.f59017Ww;
                            C13670g.this.f59015Wu.setLayoutParams(C13670g.this.f59016Wv);
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator, boolean z2) {
                        super.onAnimationStart(animator, z2);
                    }
                });
                this.f59009Wo.setDuration(z ? 30L : 200L);
                this.f59009Wo.setInterpolator(new DecelerateInterpolator());
                this.f59009Wo.start();
            }
        }
    }

    /* JADX INFO: renamed from: sc */
    private void m63640sc() {
        this.f59012Wr.setVisibility(8);
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f59012Wr.getWindowToken(), 2);
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: sn */
    private void m63645sn() {
        if (this.f59020qE != null) {
            getRootView().getViewTreeObserver().removeOnGlobalLayoutListener(this.f59020qE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: so */
    public void m63646so() {
        try {
            ((InputMethodManager) getContext().getSystemService("input_method")).showSoftInput(this.f59001Vs, 1);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }
}

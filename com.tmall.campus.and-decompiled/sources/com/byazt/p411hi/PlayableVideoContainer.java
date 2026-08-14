package com.byazt.p411hi;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.byazt.p505ln.C8819lg;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 788, 1977})
public class PlayableVideoContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public float f35122a;

    /* JADX INFO: renamed from: dt */
    public FrameLayout f35123dt;

    /* JADX INFO: renamed from: i */
    public View f35124i;

    /* JADX INFO: renamed from: mj */
    public long f35125mj;

    /* JADX INFO: renamed from: t */
    public float f35126t;

    /* JADX INFO: renamed from: vf */
    public final Paint f35127vf;

    /* JADX INFO: renamed from: w */
    public View f35128w;

    /* JADX INFO: renamed from: y */
    public View.OnClickListener f35129y;

    public PlayableVideoContainer(Context context) {
        super(context);
        this.f35127vf = new Paint();
        this.f35125mj = 0L;
        m36538a();
    }

    /* JADX INFO: renamed from: a */
    private void m36538a() {
        int iM54256t = C11112ab.m54256t(getContext(), 2.0f);
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setPadding(iM54256t, iM54256t, iM54256t, iM54256t);
        addView(frameLayout, -1, -1);
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.f35123dt = frameLayout2;
        frameLayout.addView(frameLayout2);
        this.f35124i = m36541t();
        frameLayout.addView(this.f35124i, new ViewGroup.MarginLayoutParams(-1, -1));
        this.f35128w = m36539dt();
        frameLayout.addView(this.f35128w, new ViewGroup.MarginLayoutParams(-1, -1));
        setOutlineProvider(new ViewOutlineProvider() { // from class: com.byazt.hi.PlayableVideoContainer.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view, Outline outline) {
                if (outline == null) {
                    return;
                }
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), C11112ab.m54256t(C9390c.getContext(), 12.0f));
            }
        });
        setClipToOutline(true);
    }

    /* JADX INFO: renamed from: vf */
    public void m36544vf() {
        post(new Runnable() { // from class: com.byazt.hi.PlayableVideoContainer.2
            @Override // java.lang.Runnable
            public void run() {
                ViewGroup.LayoutParams layoutParams = PlayableVideoContainer.this.getLayoutParams();
                layoutParams.width = C11112ab.m54256t(PlayableVideoContainer.this.getContext(), 94.0f);
                layoutParams.height = C11112ab.m54256t(PlayableVideoContainer.this.getContext(), 167.0f);
                PlayableVideoContainer.this.setLayoutParams(layoutParams);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private View m36541t() {
        int iM54256t = C11112ab.m54256t(getContext(), 8.0f);
        int iM54256t2 = C11112ab.m54256t(getContext(), 7.0f);
        int iM54256t3 = C11112ab.m54256t(getContext(), 5.0f);
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setBackgroundColor(Color.parseColor("#77000000"));
        TextView textView = new TextView(getContext());
        textView.setId(2114387593);
        textView.setText("可以\n拖动");
        textView.setTextColor(-1);
        textView.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        ImageView imageView = new ImageView(getContext());
        C8819lg.m41042vf(getContext(), "tt_arrow_up", imageView, 320);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM54256t2, iM54256t3);
        layoutParams2.setMargins(iM54256t, iM54256t, iM54256t, iM54256t);
        layoutParams2.addRule(14);
        layoutParams2.addRule(2, textView.getId());
        relativeLayout.addView(imageView, layoutParams2);
        ImageView imageView2 = new ImageView(getContext());
        C8819lg.m41042vf(getContext(), "tt_arrow_down", imageView2, 320);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(iM54256t2, iM54256t3);
        layoutParams3.setMargins(iM54256t, iM54256t, iM54256t, iM54256t);
        layoutParams3.addRule(14);
        layoutParams3.addRule(3, textView.getId());
        relativeLayout.addView(imageView2, layoutParams3);
        ImageView imageView3 = new ImageView(getContext());
        C8819lg.m41042vf(getContext(), "tt_arrow_left", imageView3, 320);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iM54256t3, iM54256t2);
        layoutParams4.setMargins(iM54256t, iM54256t, iM54256t, iM54256t);
        layoutParams4.addRule(15);
        layoutParams4.addRule(0, textView.getId());
        relativeLayout.addView(imageView3, layoutParams4);
        ImageView imageView4 = new ImageView(getContext());
        C8819lg.m41042vf(getContext(), "tt_arrow_right", imageView4, 320);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(iM54256t3, iM54256t2);
        layoutParams5.setMargins(iM54256t, iM54256t, iM54256t, iM54256t);
        layoutParams5.addRule(15);
        layoutParams5.addRule(1, textView.getId());
        relativeLayout.addView(imageView4, layoutParams5);
        relativeLayout.setVisibility(8);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: dt */
    private View m36539dt() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setBackgroundColor(Color.parseColor("#77000000"));
        TextView textView = new TextView(getContext());
        textView.setId(2114387593);
        textView.setText("视频异常\n无法播放");
        textView.setTextColor(-1);
        textView.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        relativeLayout.addView(textView, layoutParams);
        relativeLayout.setVisibility(8);
        return relativeLayout;
    }

    public FrameLayout getVideoContainer() {
        return this.f35123dt;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f35122a = motionEvent.getX();
            this.f35126t = motionEvent.getY();
            this.f35125mj = SystemClock.elapsedRealtime();
        } else {
            if (action == 1) {
                float fAbs = Math.abs(motionEvent.getX() - this.f35122a);
                float fAbs2 = Math.abs(motionEvent.getY() - this.f35126t);
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f35125mj;
                if (fAbs < 10.0f && fAbs2 < 10.0f && jElapsedRealtime < 200) {
                    m36540i();
                    return true;
                }
            } else if (action == 2) {
                float x = motionEvent.getX() - this.f35122a;
                float y = motionEvent.getY() - this.f35126t;
                if (x != 0.0f && y != 0.0f) {
                    int left = (int) (getLeft() + x);
                    int top2 = (int) (getTop() + y);
                    m36545vf(left, top2, getWidth() + left, getHeight() + top2);
                }
            } else if (action == 3) {
            }
            m36542w();
            setPressed(false);
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    private void m36540i() {
        View.OnClickListener onClickListener = this.f35129y;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    /* JADX INFO: renamed from: w */
    private void m36542w() {
        int height;
        final int height2;
        final int width;
        int width2;
        int iM54234dt = C11112ab.m54234dt(getContext());
        int iM54244i = C11112ab.m54244i(getContext());
        final int left = getLeft();
        final int top2 = getTop();
        int left2 = getLeft();
        int right = iM54234dt - getRight();
        int top3 = getTop();
        int bottom = iM54244i - getBottom();
        int iM54256t = C11112ab.m54256t(getContext(), 20.0f);
        int iMin = Math.min(Math.min(left2, right), Math.min(top3, bottom));
        if (left2 == iMin) {
            getWidth();
            int top4 = getTop();
            int bottom2 = getBottom();
            if (top4 < 0) {
                bottom2 = iM54256t + getHeight();
                top4 = iM54256t;
            }
            height2 = bottom2 > iM54244i ? (iM54244i - iM54256t) - getHeight() : top4;
            width = iM54256t;
        } else if (right == iMin) {
            width2 = (iM54234dt - iM54256t) - getWidth();
            int top5 = getTop();
            int bottom3 = getBottom();
            if (top5 < 0) {
                bottom3 = iM54256t + getHeight();
                top5 = iM54256t;
            }
            if (bottom3 > iM54244i) {
                height = (iM54244i - iM54256t) - getHeight();
                width = width2;
                height2 = height;
            } else {
                width = width2;
                height2 = top5;
            }
        } else if (top3 == iMin) {
            int left3 = getLeft();
            int right2 = getRight();
            getHeight();
            if (left3 < 0) {
                right2 = iM54256t + getWidth();
                left3 = iM54256t;
            }
            width = right2 > iM54234dt ? (iM54234dt - iM54256t) - getWidth() : left3;
            height2 = iM54256t;
        } else {
            int left4 = getLeft();
            int right3 = getRight();
            height = (iM54244i - iM54256t) - getHeight();
            if (left4 < 0) {
                right3 = iM54256t + getWidth();
                left4 = iM54256t;
            }
            if (right3 > iM54234dt) {
                width2 = (iM54234dt - iM54256t) - getWidth();
                width = width2;
                height2 = height;
            } else {
                height2 = height;
                width = left4;
            }
        }
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.hi.PlayableVideoContainer.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float animatedFraction = valueAnimator.getAnimatedFraction();
                int i = (int) (left + ((width - r0) * animatedFraction));
                int i2 = (int) (top2 + ((height2 - r1) * animatedFraction));
                PlayableVideoContainer.this.m36545vf(i, i2, PlayableVideoContainer.this.getWidth() + i, PlayableVideoContainer.this.getHeight() + i2);
            }
        });
        duration.start();
    }

    /* JADX INFO: renamed from: vf */
    public void m36546vf(boolean z) {
        if (z) {
            C11112ab.m54270vf(this.f35128w, 0);
            C11112ab.m54270vf(this.f35124i, 8);
        } else {
            C11112ab.m54270vf(this.f35128w, 8);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m36543a(boolean z) {
        if (z) {
            C11112ab.m54270vf(this.f35124i, 0);
            C11112ab.m54270vf(this.f35128w, 8);
        } else {
            C11112ab.m54270vf(this.f35124i, 8);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m36545vf(int i, int i2, int i3, int i4) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        layoutParams.leftMargin = i;
        layoutParams.topMargin = i2;
        layoutParams.gravity = 0;
        layout(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean zDrawChild = super.drawChild(canvas, view, j);
        this.f35127vf.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, getMeasuredHeight(), new int[]{Color.parseColor("#FFDD42"), Color.parseColor("#FFB744")}, (float[]) null, Shader.TileMode.CLAMP));
        this.f35127vf.setColor(SupportMenu.CATEGORY_MASK);
        this.f35127vf.setStyle(Paint.Style.STROKE);
        this.f35127vf.setAntiAlias(true);
        this.f35127vf.setStrokeWidth(C11112ab.m54256t(getContext(), 4.0f));
        canvas.drawRoundRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), C11112ab.m54256t(getContext(), 12.0f), C11112ab.m54256t(getContext(), 12.0f), this.f35127vf);
        return zDrawChild;
    }

    public void setCustomClickListener(View.OnClickListener onClickListener) {
        this.f35129y = onClickListener;
    }
}

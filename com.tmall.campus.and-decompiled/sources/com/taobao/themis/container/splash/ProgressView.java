package com.taobao.themis.container.splash;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.taobao.themis.container.R$id;
import com.taobao.themis.container.R$layout;
import com.taobao.themis.container.R$styleable;
import com.taobao.themis.utils.TMSScreenUtils;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class ProgressView extends LinearLayout {
    public boolean autoPlay;
    public View currentDot;
    public final ArrayList<View> dots;
    public int index;
    public int mDotMargin;
    public int mDotSize;
    public TimerHandler mHandler;

    public ProgressView(Context context) {
        this(context, null, 0);
    }

    public ProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ProgressView(Context context, AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes;
        super(context, attributeSet, i);
        this.dots = new ArrayList<>();
        this.index = 0;
        this.mHandler = new TimerHandler();
        this.autoPlay = true;
        this.mDotMargin = TMSScreenUtils.dip2px(context, 8.0f);
        this.mDotSize = TMSScreenUtils.dip2px(context, 8.0f);
        if (attributeSet != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ProgressView, i, 0)) != null) {
            this.mDotSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ProgressView_tms_dot_size, this.mDotSize);
            this.mDotMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ProgressView_tms_dot_margin, this.mDotMargin);
            typedArrayObtainStyledAttributes.recycle();
        }
        init(context);
    }

    public final void init(Context context) {
        View.inflate(context, R$layout.tms_view_progress_dot, this);
        View viewFindViewById = findViewById(R$id.progress_dot1);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams();
        int i = this.mDotSize;
        marginLayoutParams.height = i;
        marginLayoutParams.width = i;
        marginLayoutParams.setMargins(0, 0, this.mDotMargin, 0);
        viewFindViewById.setAlpha(0.5f);
        viewFindViewById.setLayoutParams(marginLayoutParams);
        this.dots.add(viewFindViewById);
        View viewFindViewById2 = findViewById(R$id.progress_dot2);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        int i2 = this.mDotSize;
        marginLayoutParams2.height = i2;
        marginLayoutParams2.width = i2;
        marginLayoutParams2.setMargins(0, 0, this.mDotMargin, 0);
        viewFindViewById2.setAlpha(0.5f);
        viewFindViewById2.setLayoutParams(marginLayoutParams2);
        this.dots.add(viewFindViewById2);
        View viewFindViewById3 = findViewById(R$id.progress_dot3);
        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) viewFindViewById3.getLayoutParams();
        int i3 = this.mDotSize;
        marginLayoutParams3.height = i3;
        marginLayoutParams3.width = i3;
        viewFindViewById3.setAlpha(0.5f);
        viewFindViewById3.setLayoutParams(marginLayoutParams3);
        viewFindViewById3.setAlpha(0.5f);
        this.dots.add(viewFindViewById3);
    }

    public final void addIndex() {
        int i;
        int i2 = this.index;
        if (i2 >= 2) {
            i = 0;
        } else {
            i = i2 + 1;
            this.index = i;
        }
        this.index = i;
    }

    public void setDotMargin(float f) {
        this.mDotMargin = TMSScreenUtils.dip2px(getContext(), f);
        for (int i = 0; i < this.dots.size(); i++) {
            View view = this.dots.get(i);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i2 = this.mDotSize;
            marginLayoutParams.height = i2;
            marginLayoutParams.width = i2;
            if (i != this.dots.size() - 1) {
                marginLayoutParams.setMargins(0, 0, this.mDotMargin, 0);
            }
            view.setAlpha(0.5f);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    public void setDotSize(float f) {
        this.mDotSize = TMSScreenUtils.dip2px(getContext(), f);
        for (int i = 0; i < this.dots.size(); i++) {
            View view = this.dots.get(i);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i2 = this.mDotSize;
            marginLayoutParams.height = i2;
            marginLayoutParams.width = i2;
            if (i != this.dots.size() - 1) {
                marginLayoutParams.setMargins(0, 0, this.mDotMargin, 0);
            }
            view.setAlpha(0.5f);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i) {
        if (this.autoPlay) {
            if (i == 0 && view.getVisibility() == 0) {
                postTimer();
            } else {
                TimerHandler timerHandler = this.mHandler;
                if (timerHandler != null) {
                    timerHandler.removeMessages(10086);
                }
            }
        }
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TimerHandler timerHandler = this.mHandler;
        if (timerHandler != null) {
            timerHandler.removeMessages(10086);
            this.mHandler.removeCallbacksAndMessages(null);
        }
    }

    public final void postTimer() {
        TimerHandler timerHandler = this.mHandler;
        if (timerHandler != null) {
            timerHandler.sendEmptyMessageDelayed(10086, 400L);
        }
    }

    public void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public class TimerHandler extends Handler {
        public TimerHandler() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            AnimatorSet animatorSet = new AnimatorSet();
            if (ProgressView.this.currentDot != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(ProgressView.this.currentDot, "alpha", 0.2f, 0.5f);
                objectAnimatorOfFloat.setDuration(400L);
                animatorSet.play(objectAnimatorOfFloat);
            }
            ProgressView.this.addIndex();
            View view = (View) ProgressView.this.dots.get(ProgressView.this.index);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "alpha", 0.5f, 0.2f);
            objectAnimatorOfFloat2.setDuration(400L);
            animatorSet.play(objectAnimatorOfFloat2);
            animatorSet.start();
            ProgressView.this.currentDot = view;
            ProgressView.this.postTimer();
        }
    }

    public void setDotsBackground(@DrawableRes int i) {
        ArrayList<View> arrayList = this.dots;
        if (arrayList != null) {
            Iterator<View> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setBackgroundResource(i);
            }
        }
    }
}

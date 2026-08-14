package com.taobao.android.dinamicx.widget.video;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;

/* JADX INFO: loaded from: classes6.dex */
public class DXVideoProgressSeekBar extends AppCompatSeekBar {
    private boolean isTouching;
    private int mProgressHeight;
    private int mProgressRealWidth;
    private GradientDrawable mThumbDrawable;
    private int mThumbHeight;
    private Rect mThumbRect;
    private int mThumbWidth;
    private int middleProgressHeight;
    private int middleThumbSize;
    private int normalProgressHeight;
    private int normalThumbSize;
    private ThumbState thumbState;
    private long touchMaxY;
    private int touchProgressHeight;
    private int touchThumbSize;
    private boolean touchingStateChanged;

    public enum ThumbState {
        NORMAL,
        MIDDLE,
        TOUCH
    }

    public DXVideoProgressSeekBar(Context context) {
        this(context, null);
    }

    public DXVideoProgressSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DXVideoProgressSeekBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mThumbRect = new Rect();
        initThumb();
    }

    public void setTouchMaxY(long j) {
        this.touchMaxY = j;
    }

    private void initThumb() {
        this.normalThumbSize = DXScreenTool.dip2px(getContext(), 3.0f);
        this.middleThumbSize = DXScreenTool.dip2px(getContext(), 6.0f);
        this.touchThumbSize = DXScreenTool.dip2px(getContext(), 10.0f);
        this.normalProgressHeight = DXScreenTool.dip2px(getContext(), 2.0f);
        this.middleProgressHeight = DXScreenTool.dip2px(getContext(), 4.0f);
        this.touchProgressHeight = DXScreenTool.dip2px(getContext(), 8.0f);
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.mThumbDrawable = gradientDrawable;
        gradientDrawable.setColor(-1);
        this.mThumbDrawable.setShape(1);
        setThumbState(ThumbState.NORMAL);
    }

    private void setThumbStyle(int i, int i2) {
        this.mThumbDrawable.setSize(i, i);
        this.mThumbDrawable.setCornerRadius(i / 2.0f);
        this.mThumbWidth = i;
        this.mThumbHeight = i;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i2;
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = this.thumbState == ThumbState.NORMAL ? 0 : DXScreenTool.dip2px(getContext(), 1.0f);
            }
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: com.taobao.android.dinamicx.widget.video.DXVideoProgressSeekBar$1 */
    public static /* synthetic */ class C200011 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$android$dinamicx$widget$video$DXVideoProgressSeekBar$ThumbState */
        static final /* synthetic */ int[] f71247xe2e2d762;

        static {
            int[] iArr = new int[ThumbState.values().length];
            f71247xe2e2d762 = iArr;
            try {
                iArr[ThumbState.MIDDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71247xe2e2d762[ThumbState.TOUCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public void setThumbState(ThumbState thumbState) {
        this.thumbState = thumbState;
        int i = C200011.f71247xe2e2d762[thumbState.ordinal()];
        if (i == 1 || i == 2) {
            setThumbStyle(this.middleThumbSize, this.middleProgressHeight);
        } else {
            setThumbStyle(this.normalThumbSize, this.normalProgressHeight);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        this.mProgressRealWidth = (getWidth() - getPaddingLeft()) - getPaddingRight();
        this.mProgressHeight = getHeight();
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public synchronized void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mThumbDrawable != null) {
            setThumbPosition(this.mThumbRect);
            this.mThumbDrawable.setBounds(this.mThumbRect);
            this.mThumbDrawable.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            float y = motionEvent.getY();
            long bottom = getBottom();
            long height = this.touchMaxY;
            if (height <= 0) {
                height = getHeight() * 3;
            }
            if (y >= bottom - height) {
                this.isTouching = true;
            }
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 1) {
            if (this.isTouching) {
                this.touchingStateChanged = true;
                this.isTouching = false;
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (action == 2) {
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 3) {
        }
        if (!this.isTouching && !this.touchingStateChanged) {
            return true;
        }
        this.touchingStateChanged = false;
        return super.onTouchEvent(motionEvent);
    }

    public boolean isTouching() {
        return this.isTouching;
    }

    public void setThumbPosition(Rect rect) {
        int i;
        int paddingLeft;
        float progress = (float) (((double) ((getProgress() * this.mProgressRealWidth) / getMax())) + 0.5d);
        if (progress < this.mThumbWidth / 2.0f) {
            int paddingLeft2 = getPaddingLeft();
            paddingLeft = (int) ((paddingLeft2 - (r2 / 2)) + progress);
            i = this.mThumbWidth + paddingLeft;
        } else if ((r1 / 2) + progress > this.mProgressRealWidth + getPaddingLeft()) {
            paddingLeft = this.mProgressRealWidth + getPaddingLeft();
            i = paddingLeft + this.mThumbWidth;
        } else {
            int i2 = (int) progress;
            int i3 = this.mThumbWidth;
            i = i2 + (i3 / 2);
            paddingLeft = i2 - (i3 / 2);
        }
        int i4 = this.mProgressHeight / 2;
        int i5 = this.mThumbHeight;
        int i6 = i4 - (i5 / 2);
        rect.set(paddingLeft, i6, i, i5 + i6);
    }
}

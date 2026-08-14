package com.taobao.update.dialog;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.tao.update.common.R$id;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Button extends CustomView {
    public int background;
    public int backgroundColor;
    public boolean clickAfterRipple;
    public int minHeight;
    public int minWidth;
    public View.OnClickListener onClickListener;
    public float radius;
    public Integer rippleColor;
    public int rippleSize;
    public float rippleSpeed;
    public TextView textButton;

    /* JADX INFO: renamed from: x */
    public float f71334x;

    /* JADX INFO: renamed from: y */
    public float f71335y;

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public abstract void setAttributes(AttributeSet attributeSet);

    public Button(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.rippleSpeed = 12.0f;
        this.rippleSize = 3;
        this.clickAfterRipple = true;
        this.backgroundColor = Color.parseColor("#1E88E5");
        this.f71334x = -1.0f;
        this.f71335y = -1.0f;
        this.radius = -1.0f;
        setDefaultProperties();
        this.clickAfterRipple = attributeSet.getAttributeBooleanValue(DinamicConstant.RES_AUTO_NAMESPACE, "animate", true);
        setAttributes(attributeSet);
        this.beforeBackground = this.backgroundColor;
        if (this.rippleColor == null) {
            this.rippleColor = Integer.valueOf(makePressColor());
        }
    }

    public void setDefaultProperties() {
        setMinimumHeight(Utils.dpToPx(this.minHeight, getResources()));
        setMinimumWidth(Utils.dpToPx(this.minWidth, getResources()));
        setBackgroundResource(this.background);
        setBackgroundColor(this.backgroundColor);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        View.OnClickListener onClickListener;
        invalidate();
        if (isEnabled()) {
            this.isLastTouch = true;
            if (motionEvent.getAction() == 0) {
                this.radius = getHeight() / this.rippleSize;
                this.f71334x = motionEvent.getX();
                this.f71335y = motionEvent.getY();
            } else if (motionEvent.getAction() == 2) {
                this.radius = getHeight() / this.rippleSize;
                this.f71334x = motionEvent.getX();
                this.f71335y = motionEvent.getY();
                if (motionEvent.getX() > getWidth() || motionEvent.getX() < 0.0f || motionEvent.getY() > getHeight() || motionEvent.getY() < 0.0f) {
                    this.isLastTouch = false;
                    this.f71334x = -1.0f;
                    this.f71335y = -1.0f;
                }
            } else if (motionEvent.getAction() == 1) {
                if (motionEvent.getX() <= getWidth() && motionEvent.getX() >= 0.0f && motionEvent.getY() <= getHeight() && motionEvent.getY() >= 0.0f) {
                    this.radius += 1.0f;
                    if (!this.clickAfterRipple && (onClickListener = this.onClickListener) != null) {
                        onClickListener.onClick(this);
                    }
                } else {
                    this.isLastTouch = false;
                    this.f71334x = -1.0f;
                    this.f71335y = -1.0f;
                }
            } else if (motionEvent.getAction() == 3) {
                this.isLastTouch = false;
                this.f71334x = -1.0f;
                this.f71335y = -1.0f;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            return;
        }
        this.f71334x = -1.0f;
        this.f71335y = -1.0f;
    }

    public int makePressColor() {
        int i = this.backgroundColor;
        int i2 = (i >> 16) & 255;
        int i3 = (i >> 8) & 255;
        int i4 = i & 255;
        int i5 = i2 - 30;
        if (i5 < 0) {
            i5 = 0;
        }
        int i6 = i3 - 30;
        if (i6 < 0) {
            i6 = 0;
        }
        int i7 = i4 - 30;
        return Color.rgb(i5, i6, i7 >= 0 ? i7 : 0);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
        if (isEnabled()) {
            this.beforeBackground = this.backgroundColor;
        }
        try {
            ((GradientDrawable) ((LayerDrawable) getBackground()).findDrawableByLayerId(R$id.shape_bacground)).setColor(this.backgroundColor);
            this.rippleColor = Integer.valueOf(makePressColor());
        } catch (Exception unused) {
        }
    }

    public void setRippleSpeed(float f) {
        this.rippleSpeed = f;
    }

    public float getRippleSpeed() {
        return this.rippleSpeed;
    }

    public void setText(String str) {
        this.textButton.setText(str);
    }

    public void setTextColor(int i) {
        this.textButton.setTextColor(i);
    }

    public TextView getTextView() {
        return this.textButton;
    }

    public String getText() {
        return this.textButton.getText().toString();
    }
}

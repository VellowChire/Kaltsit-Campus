package com.taobao.update.dialog;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.update.common.R$drawable;

/* JADX INFO: loaded from: classes7.dex */
public class ButtonFlat extends Button {
    public TextView textButton;

    public ButtonFlat(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.taobao.update.dialog.Button
    public void setDefaultProperties() {
        this.minHeight = 36;
        this.minWidth = 88;
        this.rippleSize = 3;
        setMinimumHeight(Utils.dpToPx(36, getResources()));
        setMinimumWidth(Utils.dpToPx(this.minWidth, getResources()));
        setBackgroundResource(R$drawable.background_transparent);
    }

    @Override // com.taobao.update.dialog.Button
    public void setAttributes(AttributeSet attributeSet) {
        String attributeValue;
        int attributeResourceValue = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "text", -1);
        if (attributeResourceValue != -1) {
            attributeValue = getResources().getString(attributeResourceValue);
        } else {
            attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "text");
        }
        if (attributeValue != null) {
            TextView textView = new TextView(getContext());
            this.textButton = textView;
            textView.setText(attributeValue.toUpperCase());
            this.textButton.setTextColor(this.backgroundColor);
            this.textButton.setTypeface(null, 1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            this.textButton.setLayoutParams(layoutParams);
            addView(this.textButton);
        }
        int attributeResourceValue2 = attributeSet.getAttributeResourceValue("http://schemas.android.com/apk/res/android", AtomString.ATOM_EXT_background, -1);
        if (attributeResourceValue2 != -1) {
            setBackgroundColor(getResources().getColor(attributeResourceValue2));
            return;
        }
        int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", AtomString.ATOM_EXT_background, -1);
        this.background = attributeIntValue;
        if (attributeIntValue != -1) {
            setBackgroundColor(attributeIntValue);
        }
    }

    @Override // com.taobao.update.dialog.CustomView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f71334x != -1.0f) {
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            paint.setColor(makePressColor());
            canvas.drawCircle(this.f71334x, this.f71335y, this.radius, paint);
            if (this.radius > getHeight() / this.rippleSize) {
                this.radius += this.rippleSpeed;
            }
            if (this.radius >= getWidth()) {
                this.f71334x = -1.0f;
                this.f71335y = -1.0f;
                this.radius = getHeight() / this.rippleSize;
                View.OnClickListener onClickListener = this.onClickListener;
                if (onClickListener != null && this.clickAfterRipple) {
                    onClickListener.onClick(this);
                }
            }
            invalidate();
        }
    }

    @Override // com.taobao.update.dialog.Button
    public int makePressColor() {
        return Color.parseColor("#88DDDDDD");
    }

    @Override // com.taobao.update.dialog.Button
    public void setText(String str) {
        this.textButton.setText(str.toUpperCase());
    }

    @Override // com.taobao.update.dialog.Button, android.view.View
    public void setBackgroundColor(int i) {
        this.backgroundColor = i;
        if (isEnabled()) {
            this.beforeBackground = this.backgroundColor;
        }
        this.textButton.setTextColor(i);
    }

    @Override // com.taobao.update.dialog.Button
    public TextView getTextView() {
        return this.textButton;
    }

    @Override // com.taobao.update.dialog.Button
    public String getText() {
        return this.textButton.getText().toString();
    }
}

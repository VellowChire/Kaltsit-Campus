package com.alibaba.android.split.p033ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.example.split_api.R$drawable;
import com.example.split_api.R$id;
import com.example.split_api.R$layout;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultProgress extends FrameLayout {
    public DefaultProgressDrawable mProgressDrawable;
    public ImageView mProgressView;

    public DefaultProgress(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        DefaultProgressDrawable defaultProgressDrawable = new DefaultProgressDrawable(-1, 16.0f);
        this.mProgressDrawable = defaultProgressDrawable;
        defaultProgressDrawable.setCallback(this);
        View.inflate(context, R$layout.feature_install_progress, this);
        this.mProgressView = (ImageView) findViewById(R$id.at_circularProgress);
        this.mProgressDrawable.setRingColor(-6710887);
        this.mProgressDrawable.setRingWidth(context.getResources().getDisplayMetrics().density * 2.0f);
        int i2 = (int) (context.getResources().getDisplayMetrics().density * 32.0f);
        this.mProgressView.getLayoutParams().width = i2;
        this.mProgressView.getLayoutParams().height = i2;
        this.mProgressView.setImageDrawable(this.mProgressDrawable);
        setBackgroundDrawable(context.getResources().getDrawable(R$drawable.waitview));
        setAlpha(1.0f);
    }

    public DefaultProgress(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultProgress(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mProgressDrawable.setBounds(0, 0, i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        DefaultProgressDrawable defaultProgressDrawable = this.mProgressDrawable;
        if (defaultProgressDrawable != null) {
            defaultProgressDrawable.start();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        DefaultProgressDrawable defaultProgressDrawable = this.mProgressDrawable;
        if (defaultProgressDrawable != null) {
            defaultProgressDrawable.stop();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        DefaultProgressDrawable defaultProgressDrawable = this.mProgressDrawable;
        if (defaultProgressDrawable != null) {
            if (i != 8 && i != 4) {
                defaultProgressDrawable.start();
            } else {
                defaultProgressDrawable.stop();
            }
        }
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return drawable == this.mProgressDrawable || super.verifyDrawable(drawable);
    }
}

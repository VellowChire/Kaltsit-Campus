package com.taobao.login4android.qrcode.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.ali.user.mobile.p025ui.C2956R;

/* JADX INFO: loaded from: classes6.dex */
public class QrCodeView extends RelativeLayout {
    private View mMaskBg;
    private ImageView mOpIcon;
    private TextView mOpText;
    private ImageView mSuccessIcon;
    private View refreshLL;

    public QrCodeView(Context context) {
        super(context);
    }

    public QrCodeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public QrCodeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mOpIcon = (ImageView) findViewById(C2956R.id.passport_ott_op_icon);
        this.mOpText = (TextView) findViewById(C2956R.id.passport_ott_op_text);
        this.mMaskBg = findViewById(C2956R.id.passport_ott_mask);
        this.refreshLL = findViewById(C2956R.id.aliuser_qr_refresh);
        this.mSuccessIcon = (ImageView) findViewById(C2956R.id.aliuser_success_icon);
    }

    public void setIcon(@DrawableRes int i) {
        ImageView imageView = this.mOpIcon;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    public void setIconColorFilter(@ColorRes int i) {
        ImageView imageView = this.mOpIcon;
        if (imageView != null) {
            imageView.setColorFilter(getResources().getColor(i));
        }
    }

    public void setText(@StringRes int i) {
        TextView textView = this.mOpText;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public void setQrCodeBitmap(Bitmap bitmap) {
        setBackground(new BitmapDrawable(bitmap));
    }

    public void setQrCodeBitmapDrawable(BitmapDrawable bitmapDrawable) {
        if (bitmapDrawable != null) {
            setBackgroundDrawable(bitmapDrawable);
        }
    }

    public void startAnimation() {
        ImageView imageView = this.mOpIcon;
        if (imageView != null) {
            imageView.startAnimation(AnimationUtils.loadAnimation(getContext(), C2956R.anim.passport_ott_rotate_inverse));
        }
    }

    public void showPrompt(boolean z) {
        ImageView imageView = this.mOpIcon;
        if (imageView != null) {
            if (z) {
                imageView.setVisibility(0);
            } else {
                imageView.clearAnimation();
                this.mOpIcon.setVisibility(8);
            }
        }
        TextView textView = this.mOpText;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 8);
        }
        View view = this.mMaskBg;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
        View view2 = this.refreshLL;
        if (view2 != null) {
            view2.setVisibility(z ? 0 : 8);
        }
        ImageView imageView2 = this.mSuccessIcon;
        if (imageView2 == null || z) {
            return;
        }
        imageView2.setVisibility(8);
    }

    public void setTextVisible(int i) {
        TextView textView = this.mOpText;
        if (textView != null) {
            textView.setVisibility(i);
        }
    }

    public void setSuccessVisible(int i) {
        ImageView imageView = this.mSuccessIcon;
        if (imageView != null) {
            imageView.setVisibility(i);
        }
    }
}

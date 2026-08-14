package com.kwad.components.core.p984h;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.imageloader.ImageLoaderProxy;
import com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.core.h.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13626b extends KSFrameLayout {

    /* JADX INFO: renamed from: cx */
    private ImageView f58794cx;

    public C13626b(@NonNull Context context) {
        super(context);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void init(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super.init(context, attributeSet);
        this.f58794cx = m63397qX();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.f58794cx, layoutParams);
    }

    /* JADX INFO: renamed from: qX */
    private ImageView m63397qX() {
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        return imageView;
    }

    /* JADX INFO: renamed from: a */
    public final void m63398a(String str, ImageLoadingListener imageLoadingListener) {
        ImageView imageView = this.f58794cx;
        if (imageView != null) {
            ImageLoaderProxy.INSTANCE.load(imageView, str, imageLoadingListener);
        }
    }

    public final void setImageScaleType(ImageView.ScaleType scaleType) {
        ImageView imageView = this.f58794cx;
        if (imageView == null || scaleType == null) {
            return;
        }
        imageView.setScaleType(scaleType);
    }

    public final void setImageGravity(int i) {
        FrameLayout.LayoutParams layoutParams;
        ImageView imageView = this.f58794cx;
        if (imageView == null || (layoutParams = (FrameLayout.LayoutParams) imageView.getLayoutParams()) == null) {
            return;
        }
        layoutParams.gravity = i;
        this.f58794cx.setLayoutParams(layoutParams);
    }
}

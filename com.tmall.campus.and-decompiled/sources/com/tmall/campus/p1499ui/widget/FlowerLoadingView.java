package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: FlowerLoadingView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/FlowerLoadingView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "flLoading", "Landroid/widget/FrameLayout;", "ivCommonLoading", "Landroid/widget/ImageView;", "ivLoading", "mRootView", "Landroid/view/View;", "initView", "", "setLoadingStyle", "isCommon", "", "setLoadingViewBackground", "resId", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class FlowerLoadingView extends ConstraintLayout {
    public FrameLayout flLoading;
    public ImageView ivCommonLoading;
    public ImageView ivLoading;

    @Nullable
    public View mRootView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowerLoadingView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlowerLoadingView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowerLoadingView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        initView(context);
    }

    private final void initView(Context context) {
        this.mRootView = LayoutInflater.from(context).inflate(R$layout.view_flower_loading, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R$id.iv_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.ivLoading = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.fl_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.flLoading = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.iv_common_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivCommonLoading = (ImageView) viewFindViewById3;
    }

    public static /* synthetic */ void setLoadingStyle$default(FlowerLoadingView flowerLoadingView, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        flowerLoadingView.setLoadingStyle(z);
    }

    public final void setLoadingStyle(boolean isCommon) {
        ImageView imageView;
        ImageView imageView2;
        if (isCommon) {
            FrameLayout frameLayout = this.flLoading;
            if (frameLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("flLoading");
                frameLayout = null;
            }
            ViewExtensionsKt.gone(frameLayout);
            ImageView imageView3 = this.ivCommonLoading;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCommonLoading");
                imageView3 = null;
            }
            ViewExtensionsKt.visible(imageView3);
            ImageView imageView4 = this.ivCommonLoading;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCommonLoading");
                imageView2 = null;
            } else {
                imageView2 = imageView4;
            }
            ImageViewExtensionsKt.load(imageView2, R$drawable.ic_common_loading, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            return;
        }
        FrameLayout frameLayout2 = this.flLoading;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flLoading");
            frameLayout2 = null;
        }
        ViewExtensionsKt.visible(frameLayout2);
        ImageView imageView5 = this.ivCommonLoading;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCommonLoading");
            imageView5 = null;
        }
        ViewExtensionsKt.gone(imageView5);
        ImageView imageView6 = this.ivLoading;
        if (imageView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
            imageView = null;
        } else {
            imageView = imageView6;
        }
        ImageViewExtensionsKt.load(imageView, R$drawable.ic_flower_loading, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
    }

    public final void setLoadingViewBackground(int resId) {
        try {
            View view = this.mRootView;
            if (view == null) {
                return;
            }
            view.setBackground(new ColorDrawable(Resource.INSTANCE.getColor(resId)));
        } catch (Exception unused) {
        }
    }
}

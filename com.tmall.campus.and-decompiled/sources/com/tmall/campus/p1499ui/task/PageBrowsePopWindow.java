package com.tmall.campus.p1499ui.task;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageBrowsePopWindow.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB1\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\rJ \u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0014\u0010\u001c\u001a\u00020\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016J\u0016\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\f2\u0006\u0010 \u001a\u00020!R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/ui/task/PageBrowsePopWindow;", "Landroid/widget/PopupWindow;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "parent", "Landroid/view/ViewGroup;", "isRootPage", "", "(Landroid/content/Context;Landroid/view/ViewGroup;Z)V", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;ILandroid/view/ViewGroup;Z)V", "cardView", "Landroidx/cardview/widget/CardView;", "coverView", "Landroid/view/View;", "isComplete", "ivFlower", "Landroid/widget/ImageView;", "onClickListener", "Lkotlin/Function0;", "", "tvTime", "Landroid/widget/TextView;", "tvTip", "init", "setOnClickListener", "listener", "updateProgress", "residualTime", "progress", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PageBrowsePopWindow extends PopupWindow {
    public CardView cardView;
    public View coverView;
    public boolean isComplete;
    public boolean isRootPage;
    public ImageView ivFlower;

    @Nullable
    public Function0<Unit> onClickListener;
    public TextView tvTime;
    public TextView tvTip;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageBrowsePopWindow(@NotNull Context context, @NotNull ViewGroup parent, boolean z) {
        this(context, null, 0, parent, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageBrowsePopWindow(@NotNull Context context, @Nullable AttributeSet attributeSet, int i, @NotNull ViewGroup parent, boolean z) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        init(context, parent, z);
    }

    public final void setOnClickListener(@NotNull Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onClickListener = listener;
    }

    public final void updateProgress(int residualTime, final float progress) {
        TextView textView = this.tvTime;
        View view = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
            textView = null;
        }
        textView.setText(Resource.getString(R$string.popup_browse_time, String.valueOf(residualTime)));
        if (residualTime != 0) {
            this.isComplete = false;
            TextView textView2 = this.tvTip;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                textView2 = null;
            }
            textView2.setText(Resource.getString(R$string.popup_browse_tip));
            TextView textView3 = this.tvTime;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTime");
                textView3 = null;
            }
            ViewExtensionsKt.visible(textView3);
            ImageView imageView = this.ivFlower;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivFlower");
                imageView = null;
            }
            imageView.setImageResource(R$drawable.popup_browse_flower);
        } else {
            this.isComplete = true;
            TextView textView4 = this.tvTip;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTip");
                textView4 = null;
            }
            textView4.setText(Resource.getString(R$string.popup_browse_finished));
            if (this.isRootPage) {
                TextView textView5 = this.tvTime;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTime");
                    textView5 = null;
                }
                ViewExtensionsKt.gone(textView5);
            } else {
                TextView textView6 = this.tvTime;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTime");
                    textView6 = null;
                }
                ViewExtensionsKt.visible(textView6);
                TextView textView7 = this.tvTime;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvTime");
                    textView7 = null;
                }
                textView7.setText(Resource.getString(R$string.popup_click_return));
            }
        }
        View view2 = this.coverView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverView");
        } else {
            view = view2;
        }
        view.post(new Runnable() { // from class: com.tmall.campus.ui.task.PageBrowsePopWindow$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PageBrowsePopWindow.updateProgress$lambda$0(this.f$0, progress);
            }
        });
    }

    public static final void updateProgress$lambda$0(PageBrowsePopWindow this$0, float f) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        View view = this$0.coverView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverView");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        CardView cardView = this$0.cardView;
        if (cardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("cardView");
            cardView = null;
        }
        int width = cardView.getWidth();
        if (layoutParams2 != null) {
            layoutParams2.width = (int) (width * (1 - f));
            View view3 = this$0.coverView;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverView");
            } else {
                view2 = view3;
            }
            view2.setLayoutParams(layoutParams2);
        }
    }

    public final void init(Context context, ViewGroup parent, boolean isRootPage) {
        this.isRootPage = isRootPage;
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.popup_page_browse_countdown, parent, false);
        View viewFindViewById = viewInflate.findViewById(R$id.tv_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTip = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvTime = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_flower);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivFlower = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.view_cover);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.coverView = viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.card_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.cardView = (CardView) viewFindViewById5;
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.ui.task.PageBrowsePopWindow$init$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                if (this.this$0.isComplete) {
                    Function0 function0 = this.this$0.onClickListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    this.this$0.dismiss();
                }
            }
        });
        setContentView(viewInflate);
    }
}

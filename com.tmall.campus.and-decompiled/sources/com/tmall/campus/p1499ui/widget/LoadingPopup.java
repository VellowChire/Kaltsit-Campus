package com.tmall.campus.p1499ui.widget;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LoadingPopup.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\b\u001a\u00020\tJ\u0006\u0010\n\u001a\u00020\tJ\u0016\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/LoadingPopup;", "", "()V", "loadingLayout", "Landroid/widget/FrameLayout;", "weakActivity", "Ljava/lang/ref/WeakReference;", "Landroid/app/Activity;", AtomString.ATOM_EXT_clear, "", "hideLoading", "showLoading", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "isCommon", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class LoadingPopup {

    @Nullable
    public FrameLayout loadingLayout;

    @Nullable
    public WeakReference<Activity> weakActivity;

    public final void showLoading(@NotNull Context context, boolean isCommon) {
        Intrinsics.checkNotNullParameter(context, "context");
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            return;
        }
        WeakReference<Activity> weakReference = new WeakReference<>(activity);
        this.weakActivity = weakReference;
        Activity activity2 = weakReference.get();
        if (activity2 != null) {
            if (this.loadingLayout == null) {
                FrameLayout frameLayout = new FrameLayout(activity2);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setBackgroundColor(0);
                FlowerLoadingView flowerLoadingView = new FlowerLoadingView(activity2);
                flowerLoadingView.setLoadingViewBackground(0);
                flowerLoadingView.setLoadingStyle(isCommon);
                frameLayout.addView(flowerLoadingView);
                ((ViewGroup) activity2.findViewById(R.id.content)).addView(frameLayout);
                this.loadingLayout = frameLayout;
                ViewExtensionsKt.setOnThrottleClickListener(frameLayout, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.LoadingPopup$showLoading$1$2
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                });
            }
            FrameLayout frameLayout2 = this.loadingLayout;
            if (frameLayout2 != null) {
                ViewExtensionsKt.visible(frameLayout2);
            }
        }
    }

    public final void hideLoading() {
        FrameLayout frameLayout = this.loadingLayout;
        if (frameLayout != null) {
            ViewExtensionsKt.gone(frameLayout);
        }
    }

    public final void clear() {
        this.loadingLayout = null;
    }
}

package com.taobao.android.abilitykit.ability.pop.presenter;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AKPopWindowPresenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AKPopWindowPresenter<PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> extends AKBasePopPresenter<PARAMS, CONTEXT> {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "AKPopMgr";
    private PopupWindow mPopupWindow;

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter
    public boolean doShow(@NotNull final PARAMS params, @NotNull final View container, @Nullable final View view, @Nullable final View view2, @NotNull IAKPopPresenter.IAkPopDismissListener listener) {
        final Context context;
        View decorView;
        Window window;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        WeakReference<Context> mContextRef = getMContextRef();
        if (mContextRef == null || (context = mContextRef.get()) == null) {
            return false;
        }
        PopupWindow popupWindow = new PopupWindow(context);
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(true);
        popupWindow.setBackgroundDrawable(null);
        if (params.popConfig.getAutoKeyboard()) {
            popupWindow.setSoftInputMode(16);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        popupWindow.setWidth(-1);
        popupWindow.setHeight(-1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(container, layoutParams);
        Unit unit = Unit.INSTANCE;
        popupWindow.setContentView(frameLayout);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.taobao.android.abilitykit.ability.pop.presenter.AKPopWindowPresenter$doShow$$inlined$apply$lambda$1
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.this$0.onDismissed();
            }
        });
        try {
            if (view2 != null) {
                popupWindow.showAsDropDown(view2);
            } else {
                if (!(context instanceof Activity)) {
                    context = null;
                }
                Activity activity = (Activity) context;
                if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                    decorView = view;
                }
                popupWindow.showAtLocation(decorView, 0, 0, 0);
            }
            this.mPopupWindow = popupWindow;
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter
    public void doDismiss() {
        PopupWindow popupWindow = this.mPopupWindow;
        if (popupWindow != null) {
            Intrinsics.checkNotNull(popupWindow);
            if (popupWindow.isShowing()) {
                PopupWindow popupWindow2 = this.mPopupWindow;
                Intrinsics.checkNotNull(popupWindow2);
                popupWindow2.dismiss();
                return;
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.abilitykit.ability.pop.presenter.AKPopWindowPresenter.doDismiss.1
                @Override // java.lang.Runnable
                public final void run() {
                    PopupWindow popupWindow3 = AKPopWindowPresenter.this.mPopupWindow;
                    if (popupWindow3 != null) {
                        popupWindow3.dismiss();
                    }
                }
            });
        }
    }

    /* JADX INFO: compiled from: AKPopWindowPresenter.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}

package com.tmall.campus.utils;

import android.app.Dialog;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DialogSoftKeyBoardHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/utils/DialogSoftKeyBoardHelper;", "Lcom/tmall/campus/utils/BaseSoftKeyBoardHelper;", IAKPopRender.RenderType.FRAGMENT, "Landroidx/fragment/app/DialogFragment;", "(Landroidx/fragment/app/DialogFragment;)V", "listener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "rootView", "Landroid/view/View;", "rootViewVisibleHeight", "", "hideKeyboard", "", "token", "Landroid/os/IBinder;", "observeLifecycle", "activity", "Landroidx/fragment/app/Fragment;", "showKeyboard", "editText", "Landroid/widget/EditText;", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DialogSoftKeyBoardHelper extends BaseSoftKeyBoardHelper {

    @NotNull
    public final DialogFragment fragment;

    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener listener;

    @Nullable
    public View rootView;
    public int rootViewVisibleHeight;

    public DialogSoftKeyBoardHelper(@NotNull DialogFragment fragment) {
        ViewTreeObserver viewTreeObserver;
        Window window;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
        Dialog dialog = fragment.getDialog();
        this.rootView = (dialog == null || (window = dialog.getWindow()) == null) ? null : window.getDecorView();
        this.listener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.utils.DialogSoftKeyBoardHelper$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                DialogSoftKeyBoardHelper._init_$lambda$0(this.f$0);
            }
        };
        View view = this.rootView;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.listener);
        }
        observeLifecycle(fragment);
    }

    public static final void _init_$lambda$0(DialogSoftKeyBoardHelper this$0) {
        SoftKeyBoardHelper.OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener;
        SoftKeyBoardHelper.OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener2;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Rect rect = new Rect();
        View view = this$0.rootView;
        if (view != null) {
            view.getWindowVisibleDisplayFrame(rect);
        }
        int iHeight = rect.height();
        int i = this$0.rootViewVisibleHeight;
        if (i == 0) {
            this$0.rootViewVisibleHeight = iHeight;
            return;
        }
        if (i == iHeight) {
            return;
        }
        if (i - iHeight > 200) {
            KVPreferences.INSTANCE.put("KeyboardHeight", Integer.valueOf(i - iHeight));
            this$0.setKeyBoardShow(true);
            if (this$0.getOnSoftKeyBoardChangeListener() != null && (onSoftKeyBoardChangeListener2 = this$0.getOnSoftKeyBoardChangeListener()) != null) {
                onSoftKeyBoardChangeListener2.keyBoardShow(this$0.rootViewVisibleHeight - iHeight);
            }
            this$0.rootViewVisibleHeight = iHeight;
            return;
        }
        if (iHeight - i > 200) {
            this$0.setKeyBoardShow(false);
            if (this$0.getOnSoftKeyBoardChangeListener() != null && (onSoftKeyBoardChangeListener = this$0.getOnSoftKeyBoardChangeListener()) != null) {
                onSoftKeyBoardChangeListener.keyBoardHide(iHeight - this$0.rootViewVisibleHeight);
            }
            this$0.rootViewVisibleHeight = iHeight;
        }
    }

    public final void observeLifecycle(Fragment activity) {
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        activity.getLifecycle().addObserver(new LifecycleObserver() { // from class: com.tmall.campus.utils.DialogSoftKeyBoardHelper.observeLifecycle.1
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                View view;
                ViewTreeObserver viewTreeObserver;
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = DialogSoftKeyBoardHelper.this.listener;
                if (onGlobalLayoutListener == null || (view = DialogSoftKeyBoardHelper.this.rootView) == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                    return;
                }
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        });
    }

    @Override // com.tmall.campus.utils.BaseSoftKeyBoardHelper
    public void hideKeyboard(@Nullable IBinder token) {
        if (token != null) {
            FragmentActivity activity = this.fragment.getActivity();
            Object systemService = activity != null ? activity.getSystemService("input_method") : null;
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(token, 2);
            }
        }
    }

    @Override // com.tmall.campus.utils.BaseSoftKeyBoardHelper
    public void showKeyboard(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        FragmentActivity activity = this.fragment.getActivity();
        Object systemService = activity != null ? activity.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 1);
        }
    }
}

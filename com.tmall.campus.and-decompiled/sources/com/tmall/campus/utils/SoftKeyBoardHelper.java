package com.tmall.campus.utils;

import android.app.Activity;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SoftKeyBoardHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\u0010\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "Lcom/tmall/campus/utils/BaseSoftKeyBoardHelper;", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "listener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "rootView", "Landroid/view/View;", "rootViewVisibleHeight", "", "hideKeyboard", "", "token", "Landroid/os/IBinder;", "observeLifecycle", "showKeyboard", "editText", "Landroid/widget/EditText;", "OnSoftKeyBoardChangeListener", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SoftKeyBoardHelper extends BaseSoftKeyBoardHelper {

    @NotNull
    public final Activity activity;

    @Nullable
    public ViewTreeObserver.OnGlobalLayoutListener listener;

    @Nullable
    public View rootView;
    public int rootViewVisibleHeight;

    /* JADX INFO: compiled from: SoftKeyBoardHelper.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "", "keyBoardHide", "", "height", "", "keyBoardShow", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnSoftKeyBoardChangeListener {
        void keyBoardHide(int height);

        void keyBoardShow(int height);
    }

    public SoftKeyBoardHelper(@NotNull Activity activity) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.rootView = activity.getWindow().getDecorView();
        this.listener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tmall.campus.utils.SoftKeyBoardHelper$$ExternalSyntheticLambda0
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SoftKeyBoardHelper._init_$lambda$0(this.f$0);
            }
        };
        View view = this.rootView;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(this.listener);
        }
        observeLifecycle(activity);
    }

    public static final void _init_$lambda$0(SoftKeyBoardHelper this$0) {
        OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener;
        OnSoftKeyBoardChangeListener onSoftKeyBoardChangeListener2;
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void observeLifecycle(Activity activity) {
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        ((LifecycleOwner) activity).getLifecycle().addObserver(new LifecycleObserver() { // from class: com.tmall.campus.utils.SoftKeyBoardHelper.observeLifecycle.1
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                View view;
                ViewTreeObserver viewTreeObserver;
                ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = SoftKeyBoardHelper.this.listener;
                if (onGlobalLayoutListener == null || (view = SoftKeyBoardHelper.this.rootView) == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                    return;
                }
                viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
            }
        });
    }

    @Override // com.tmall.campus.utils.BaseSoftKeyBoardHelper
    public void hideKeyboard(@Nullable IBinder token) {
        if (token != null) {
            Object systemService = this.activity.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(token, 2);
        }
    }

    @Override // com.tmall.campus.utils.BaseSoftKeyBoardHelper
    public void showKeyboard(@NotNull EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Object systemService = this.activity.getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).showSoftInput(editText, 1);
    }
}

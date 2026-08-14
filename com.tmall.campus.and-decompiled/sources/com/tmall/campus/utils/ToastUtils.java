package com.tmall.campus.utils;

import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.taobao.login4android.constants.LoginConstants;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ToastUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u001a\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/utils/ToastUtils;", "", "()V", "handler", "Landroid/os/Handler;", "hideRunnable", "Ljava/lang/Runnable;", "lastMessage", "", "sToast", "Landroid/widget/Toast;", "show", "", "message", "gravity", "", LoginConstants.SHOW_TOAST, "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ToastUtils {

    @NotNull
    public static final ToastUtils INSTANCE = new ToastUtils();

    @NotNull
    public static final Handler handler = new Handler(Looper.getMainLooper());

    @Nullable
    public static Runnable hideRunnable;

    @Nullable
    public static String lastMessage;

    @Nullable
    public static Toast sToast;

    public static /* synthetic */ void showToast$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 17;
        }
        showToast(str, i);
    }

    @JvmStatic
    public static final void showToast(@NotNull final String message, final int gravity) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            handler.post(new Runnable() { // from class: com.tmall.campus.utils.ToastUtils$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    ToastUtils.showToast$lambda$0(message, gravity);
                }
            });
        } else {
            INSTANCE.show(message, gravity);
        }
    }

    public static final void showToast$lambda$0(String message, int i) {
        Intrinsics.checkNotNullParameter(message, "$message");
        INSTANCE.show(message, i);
    }

    public final void show(String message, int gravity) {
        if (Intrinsics.areEqual(lastMessage, message)) {
            return;
        }
        Toast toast = sToast;
        if (toast != null) {
            toast.cancel();
        }
        Toast toastMakeText = Toast.makeText(AppInfo.getAppContext(), message, 0);
        sToast = toastMakeText;
        if (toastMakeText != null) {
            toastMakeText.setGravity(gravity, 0, 180);
        }
        Toast toast2 = sToast;
        if (toast2 != null) {
            toast2.show();
        }
        lastMessage = message;
        Runnable runnable = new Runnable() { // from class: com.tmall.campus.utils.ToastUtils$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ToastUtils.lastMessage = null;
            }
        };
        handler.postDelayed(runnable, 2000L);
        hideRunnable = runnable;
    }
}

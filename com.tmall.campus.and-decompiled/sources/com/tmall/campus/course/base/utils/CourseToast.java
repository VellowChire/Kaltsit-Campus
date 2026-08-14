package com.tmall.campus.course.base.utils;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.taobao.login4android.constants.LoginConstants;
import com.tmall.campus.course.R$id;
import com.tmall.campus.course.R$layout;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CourseToast.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/course/base/utils/CourseToast;", "", "", "message", "", LoginConstants.SHOW_TOAST, "(Ljava/lang/String;)V", "", "duration", "show", "(Ljava/lang/String;I)V", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "Landroid/widget/Toast;", "currentToast", "Landroid/widget/Toast;", "lastMessage", "Ljava/lang/String;", "<init>", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CourseToast {

    @Nullable
    public static Toast currentToast;

    @Nullable
    public static String lastMessage;

    @NotNull
    public static final CourseToast INSTANCE = new CourseToast();

    @NotNull
    public static final Handler handler = new Handler(Looper.getMainLooper());

    @JvmStatic
    public static final void showToast(@NotNull final String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.tmall.campus.course.base.utils.CourseToast$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CourseToast.showToast$lambda$1(message);
            }
        });
    }

    public static final void showToast$lambda$1(String message) {
        Intrinsics.checkNotNullParameter(message, "$message");
        INSTANCE.show(message, 0);
    }

    public final void show(String message, int duration) {
        if (Intrinsics.areEqual(lastMessage, message)) {
            return;
        }
        Toast toast = currentToast;
        if (toast != null) {
            toast.cancel();
        }
        Toast toast2 = new Toast(AppInfo.getAppContext());
        View viewInflate = LayoutInflater.from(AppInfo.getAppContext()).inflate(R$layout.common_course_toast, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R$id.tv_toast_message)).setText(message);
        toast2.setView(viewInflate);
        toast2.setGravity(17, 0, 0);
        toast2.setDuration(duration);
        currentToast = toast2;
        toast2.show();
        lastMessage = message;
        handler.postDelayed(new Runnable() { // from class: com.tmall.campus.course.base.utils.CourseToast$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CourseToast.lastMessage = null;
            }
        }, duration == 1 ? 3500L : 2000L);
    }
}

package com.tmall.campus.p1499ui.notification;

import android.app.Activity;
import android.app.Dialog;
import com.tmall.campus.utils.ActivityStack;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppNotification.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/ui/notification/AppNotification;", "", "()V", "show", "Landroid/app/Dialog;", "iconResId", "", "title", "", "content", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class AppNotification {

    @NotNull
    public static final AppNotification INSTANCE = new AppNotification();

    @Nullable
    public final Dialog show(int iconResId, @NotNull String title, @NotNull String content) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Activity top2 = ActivityStack.INSTANCE.getTop();
        if (top2 == null) {
            return null;
        }
        NotificationDialog notificationDialog = new NotificationDialog(top2, iconResId, title, content);
        notificationDialog.show();
        return notificationDialog;
    }
}

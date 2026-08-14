package com.tmall.campus.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DeepLinkUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/utils/DeepLinkUtils;", "", "()V", "openDeepLink", "", "url", "activity", "Landroid/app/Activity;", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class DeepLinkUtils {

    @NotNull
    public static final DeepLinkUtils INSTANCE = new DeepLinkUtils();

    @Nullable
    public final String openDeepLink(@NotNull String url, @Nullable Activity activity) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
            intent.addFlags(268435456);
            if (activity != null) {
                activity.startActivity(intent);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return e.getMessage();
        }
    }
}

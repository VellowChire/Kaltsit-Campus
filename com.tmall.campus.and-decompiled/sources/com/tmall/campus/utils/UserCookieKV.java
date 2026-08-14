package com.tmall.campus.utils;

import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UserCookieKV.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/utils/UserCookieKV;", "", "", "cookie", "userId", "", "putCookie", "(Ljava/lang/String;Ljava/lang/String;)V", "getCookie", "(Ljava/lang/String;)Ljava/lang/String;", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UserCookieKV {

    @NotNull
    public static final UserCookieKV INSTANCE = new UserCookieKV();

    public final void putCookie(@NotNull String cookie, @NotNull String userId) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        Intrinsics.checkNotNullParameter(userId, "userId");
        KVPreferences.INSTANCE.put("im_cookie:" + userId, cookie);
    }

    @NotNull
    public final String getCookie(@NotNull String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        return (String) KVPreferences.INSTANCE.get("im_cookie:" + userId, "");
    }
}

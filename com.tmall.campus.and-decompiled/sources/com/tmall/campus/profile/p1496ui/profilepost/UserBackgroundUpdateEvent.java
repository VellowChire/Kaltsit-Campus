package com.tmall.campus.profile.p1496ui.profilepost;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: UserBackgroundUpdateEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/profilepost/UserBackgroundUpdateEvent;", "", "backgroundUrl", "", "(Ljava/lang/String;)V", "getBackgroundUrl", "()Ljava/lang/String;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UserBackgroundUpdateEvent {

    @NotNull
    public final String backgroundUrl;

    public UserBackgroundUpdateEvent(@NotNull String backgroundUrl) {
        Intrinsics.checkNotNullParameter(backgroundUrl, "backgroundUrl");
        this.backgroundUrl = backgroundUrl;
    }

    @NotNull
    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }
}

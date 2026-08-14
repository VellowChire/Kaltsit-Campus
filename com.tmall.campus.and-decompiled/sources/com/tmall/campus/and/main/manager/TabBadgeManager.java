package com.tmall.campus.and.main.manager;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TabBadgeManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000b¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/and/main/manager/TabBadgeManager;", "", "", "messageCount", "", "setFlowerBadge", "(I)V", "getFlowerBadge", "()Ljava/lang/Integer;", "getCommunityBadge", "flowerCount", "Ljava/lang/Integer;", "communityCount", "<init>", "()V", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class TabBadgeManager {

    @NotNull
    public static final TabBadgeManager INSTANCE = new TabBadgeManager();

    @Nullable
    public static volatile Integer communityCount;

    @Nullable
    public static volatile Integer flowerCount;

    public final void setFlowerBadge(int messageCount) {
        flowerCount = Integer.valueOf(messageCount);
    }

    @Nullable
    public final Integer getFlowerBadge() {
        return flowerCount;
    }

    @Nullable
    public final Integer getCommunityBadge() {
        return communityCount;
    }
}

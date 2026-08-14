package com.tmall.campus.community.community.adapter;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityTaskHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/community/community/adapter/CommunityTaskHelper;", "", "()V", "browseTaskId", "", "getBrowseTaskId", "()Ljava/lang/String;", "setBrowseTaskId", "(Ljava/lang/String;)V", "browseTaskTime", "", "getBrowseTaskTime", "()Ljava/lang/Integer;", "setBrowseTaskTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "targetIndex", "getTargetIndex", "()I", "setTargetIndex", "(I)V", "clearTask", "", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommunityTaskHelper {

    @Nullable
    public static String browseTaskId;

    @Nullable
    public static Integer browseTaskTime;

    @NotNull
    public static final CommunityTaskHelper INSTANCE = new CommunityTaskHelper();
    public static int targetIndex = -1;

    public final int getTargetIndex() {
        return targetIndex;
    }

    public final void setTargetIndex(int i) {
        targetIndex = i;
    }

    @Nullable
    public final String getBrowseTaskId() {
        return browseTaskId;
    }

    public final void setBrowseTaskId(@Nullable String str) {
        browseTaskId = str;
    }

    @Nullable
    public final Integer getBrowseTaskTime() {
        return browseTaskTime;
    }

    public final void setBrowseTaskTime(@Nullable Integer num) {
        browseTaskTime = num;
    }

    public final void clearTask() {
        browseTaskId = null;
        browseTaskTime = null;
    }
}

package com.tmall.campus.community.community.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityTabSelectEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\n¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/community/community/bean/CommunityTabSelectEvent;", "", "targetIndex", "", "targetTabName", "", "browseTaskId", "browseTime", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getBrowseTaskId", "()Ljava/lang/String;", "getBrowseTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTargetIndex", "getTargetTabName", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CommunityTabSelectEvent {

    @Nullable
    public final String browseTaskId;

    @Nullable
    public final Integer browseTime;

    @Nullable
    public final Integer targetIndex;

    @Nullable
    public final String targetTabName;

    public CommunityTabSelectEvent(@Nullable Integer num, @Nullable String str, @Nullable String str2, @Nullable Integer num2) {
        this.targetIndex = num;
        this.targetTabName = str;
        this.browseTaskId = str2;
        this.browseTime = num2;
    }

    @Nullable
    public final String getBrowseTaskId() {
        return this.browseTaskId;
    }

    @Nullable
    public final Integer getBrowseTime() {
        return this.browseTime;
    }

    @Nullable
    public final Integer getTargetIndex() {
        return this.targetIndex;
    }

    @Nullable
    public final String getTargetTabName() {
        return this.targetTabName;
    }
}

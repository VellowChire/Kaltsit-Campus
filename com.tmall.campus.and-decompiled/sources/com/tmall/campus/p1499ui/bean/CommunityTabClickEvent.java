package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityTabClickEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/CommunityTabClickEvent;", "", "activityImageUrl", "", "activityJumpUrl", "(Ljava/lang/String;Ljava/lang/String;)V", "getActivityImageUrl", "()Ljava/lang/String;", "getActivityJumpUrl", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CommunityTabClickEvent {

    @Nullable
    private final String activityImageUrl;

    @Nullable
    private final String activityJumpUrl;

    public static /* synthetic */ CommunityTabClickEvent copy$default(CommunityTabClickEvent communityTabClickEvent, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = communityTabClickEvent.activityImageUrl;
        }
        if ((i & 2) != 0) {
            str2 = communityTabClickEvent.activityJumpUrl;
        }
        return communityTabClickEvent.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivityImageUrl() {
        return this.activityImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActivityJumpUrl() {
        return this.activityJumpUrl;
    }

    @NotNull
    public final CommunityTabClickEvent copy(@Nullable String activityImageUrl, @Nullable String activityJumpUrl) {
        return new CommunityTabClickEvent(activityImageUrl, activityJumpUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunityTabClickEvent)) {
            return false;
        }
        CommunityTabClickEvent communityTabClickEvent = (CommunityTabClickEvent) other;
        return Intrinsics.areEqual(this.activityImageUrl, communityTabClickEvent.activityImageUrl) && Intrinsics.areEqual(this.activityJumpUrl, communityTabClickEvent.activityJumpUrl);
    }

    public int hashCode() {
        String str = this.activityImageUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.activityJumpUrl;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommunityTabClickEvent(activityImageUrl=" + this.activityImageUrl + ", activityJumpUrl=" + this.activityJumpUrl + DinamicTokenizer.TokenRPR;
    }

    public CommunityTabClickEvent(@Nullable String str, @Nullable String str2) {
        this.activityImageUrl = str;
        this.activityJumpUrl = str2;
    }

    @Nullable
    public final String getActivityImageUrl() {
        return this.activityImageUrl;
    }

    @Nullable
    public final String getActivityJumpUrl() {
        return this.activityJumpUrl;
    }
}

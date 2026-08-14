package com.tmall.common.community.mention;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MentionUserListResult.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J%\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/common/community/mention/MentionUserListResult;", "", "users", "", "Lcom/tmall/common/community/mention/MentionUserInfo;", "total", "", "(Ljava/util/List;I)V", "getTotal", "()I", "getUsers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "", "common_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class MentionUserListResult {
    private final int total;

    @Nullable
    private final List<MentionUserInfo> users;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MentionUserListResult copy$default(MentionUserListResult mentionUserListResult, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = mentionUserListResult.users;
        }
        if ((i2 & 2) != 0) {
            i = mentionUserListResult.total;
        }
        return mentionUserListResult.copy(list, i);
    }

    @Nullable
    public final List<MentionUserInfo> component1() {
        return this.users;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTotal() {
        return this.total;
    }

    @NotNull
    public final MentionUserListResult copy(@Nullable List<MentionUserInfo> users, int total) {
        return new MentionUserListResult(users, total);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MentionUserListResult)) {
            return false;
        }
        MentionUserListResult mentionUserListResult = (MentionUserListResult) other;
        return Intrinsics.areEqual(this.users, mentionUserListResult.users) && this.total == mentionUserListResult.total;
    }

    public int hashCode() {
        List<MentionUserInfo> list = this.users;
        return ((list == null ? 0 : list.hashCode()) * 31) + Integer.hashCode(this.total);
    }

    @NotNull
    public String toString() {
        return "MentionUserListResult(users=" + this.users + ", total=" + this.total + DinamicTokenizer.TokenRPR;
    }

    public MentionUserListResult(@Nullable List<MentionUserInfo> list, int i) {
        this.users = list;
        this.total = i;
    }

    public /* synthetic */ MentionUserListResult(List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? 0 : i);
    }

    @Nullable
    public final List<MentionUserInfo> getUsers() {
        return this.users;
    }

    public final int getTotal() {
        return this.total;
    }
}

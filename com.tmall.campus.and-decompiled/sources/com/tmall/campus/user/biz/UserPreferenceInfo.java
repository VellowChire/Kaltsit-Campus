package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserPreferenceInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserPreferenceInfo;", "", "itemRecommend", "", "(Z)V", "getItemRecommend", "()Z", "setItemRecommend", "component1", "copy", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class UserPreferenceInfo {
    private boolean itemRecommend;

    public static /* synthetic */ UserPreferenceInfo copy$default(UserPreferenceInfo userPreferenceInfo, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = userPreferenceInfo.itemRecommend;
        }
        return userPreferenceInfo.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getItemRecommend() {
        return this.itemRecommend;
    }

    @NotNull
    public final UserPreferenceInfo copy(boolean itemRecommend) {
        return new UserPreferenceInfo(itemRecommend);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserPreferenceInfo) && this.itemRecommend == ((UserPreferenceInfo) other).itemRecommend;
    }

    public int hashCode() {
        return Boolean.hashCode(this.itemRecommend);
    }

    @NotNull
    public String toString() {
        return "UserPreferenceInfo(itemRecommend=" + this.itemRecommend + DinamicTokenizer.TokenRPR;
    }

    public UserPreferenceInfo(boolean z) {
        this.itemRecommend = z;
    }

    public final boolean getItemRecommend() {
        return this.itemRecommend;
    }

    public final void setItemRecommend(boolean z) {
        this.itemRecommend = z;
    }
}

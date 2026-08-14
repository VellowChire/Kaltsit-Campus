package com.tmall.campus.user.biz;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PreferenceInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/user/biz/PreferenceInfo;", "", "profileId", "", "preference", "", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "getPreference", "()Ljava/lang/Boolean;", "setPreference", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getProfileId", "()Ljava/lang/String;", "setProfileId", "(Ljava/lang/String;)V", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/user/biz/PreferenceInfo;", "equals", "other", "hashCode", "", AtomString.ATOM_toString, "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PreferenceInfo {

    @Nullable
    private Boolean preference;

    @Nullable
    private String profileId;

    public static /* synthetic */ PreferenceInfo copy$default(PreferenceInfo preferenceInfo, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preferenceInfo.profileId;
        }
        if ((i & 2) != 0) {
            bool = preferenceInfo.preference;
        }
        return preferenceInfo.copy(str, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProfileId() {
        return this.profileId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getPreference() {
        return this.preference;
    }

    @NotNull
    public final PreferenceInfo copy(@Nullable String profileId, @Nullable Boolean preference) {
        return new PreferenceInfo(profileId, preference);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceInfo)) {
            return false;
        }
        PreferenceInfo preferenceInfo = (PreferenceInfo) other;
        return Intrinsics.areEqual(this.profileId, preferenceInfo.profileId) && Intrinsics.areEqual(this.preference, preferenceInfo.preference);
    }

    public int hashCode() {
        String str = this.profileId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.preference;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PreferenceInfo(profileId=" + this.profileId + ", preference=" + this.preference + DinamicTokenizer.TokenRPR;
    }

    public PreferenceInfo(@Nullable String str, @Nullable Boolean bool) {
        this.profileId = str;
        this.preference = bool;
    }

    @Nullable
    public final String getProfileId() {
        return this.profileId;
    }

    public final void setProfileId(@Nullable String str) {
        this.profileId = str;
    }

    @Nullable
    public final Boolean getPreference() {
        return this.preference;
    }

    public final void setPreference(@Nullable Boolean bool) {
        this.preference = bool;
    }
}

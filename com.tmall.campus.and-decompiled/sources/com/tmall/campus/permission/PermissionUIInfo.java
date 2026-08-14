package com.tmall.campus.permission;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PermissionUIInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/permission/PermissionUIInfo;", "", "iconResId", "", "tipTitle", "", "tipContent", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getIconResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTipContent", "()Ljava/lang/String;", "getTipTitle", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/permission/PermissionUIInfo;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_permission_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PermissionUIInfo {

    @Nullable
    private final Integer iconResId;

    @Nullable
    private final String tipContent;

    @Nullable
    private final String tipTitle;

    public static /* synthetic */ PermissionUIInfo copy$default(PermissionUIInfo permissionUIInfo, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = permissionUIInfo.iconResId;
        }
        if ((i & 2) != 0) {
            str = permissionUIInfo.tipTitle;
        }
        if ((i & 4) != 0) {
            str2 = permissionUIInfo.tipContent;
        }
        return permissionUIInfo.copy(num, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getIconResId() {
        return this.iconResId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTipTitle() {
        return this.tipTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTipContent() {
        return this.tipContent;
    }

    @NotNull
    public final PermissionUIInfo copy(@Nullable Integer iconResId, @Nullable String tipTitle, @Nullable String tipContent) {
        return new PermissionUIInfo(iconResId, tipTitle, tipContent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PermissionUIInfo)) {
            return false;
        }
        PermissionUIInfo permissionUIInfo = (PermissionUIInfo) other;
        return Intrinsics.areEqual(this.iconResId, permissionUIInfo.iconResId) && Intrinsics.areEqual(this.tipTitle, permissionUIInfo.tipTitle) && Intrinsics.areEqual(this.tipContent, permissionUIInfo.tipContent);
    }

    public int hashCode() {
        Integer num = this.iconResId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tipTitle;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.tipContent;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PermissionUIInfo(iconResId=" + this.iconResId + ", tipTitle=" + this.tipTitle + ", tipContent=" + this.tipContent + DinamicTokenizer.TokenRPR;
    }

    public PermissionUIInfo(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
        this.iconResId = num;
        this.tipTitle = str;
        this.tipContent = str2;
    }

    @Nullable
    public final Integer getIconResId() {
        return this.iconResId;
    }

    @Nullable
    public final String getTipTitle() {
        return this.tipTitle;
    }

    @Nullable
    public final String getTipContent() {
        return this.tipContent;
    }
}

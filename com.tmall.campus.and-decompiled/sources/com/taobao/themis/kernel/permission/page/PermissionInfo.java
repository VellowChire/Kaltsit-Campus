package com.taobao.themis.kernel.permission.page;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UrlPermissionChecker.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class PermissionInfo {
    public final boolean allowAccess;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PermissionInfo) && this.allowAccess == ((PermissionInfo) obj).allowAccess;
    }

    public int hashCode() {
        boolean z = this.allowAccess;
        if (z) {
            return 1;
        }
        return z ? 1 : 0;
    }

    @NotNull
    public String toString() {
        return "PermissionInfo(allowAccess=" + this.allowAccess + DinamicTokenizer.TokenRPR;
    }

    public PermissionInfo(boolean z) {
        this.allowAccess = z;
    }

    public final boolean getAllowAccess() {
        return this.allowAccess;
    }
}

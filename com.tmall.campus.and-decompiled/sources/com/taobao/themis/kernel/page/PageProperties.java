package com.taobao.themis.kernel.page;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageProperties.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class PageProperties {

    @Nullable
    public final String fromURL;

    /* JADX INFO: renamed from: id */
    @Nullable
    public final String f71330id;
    public final boolean isPreRender;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PageProperties)) {
            return false;
        }
        PageProperties pageProperties = (PageProperties) obj;
        return Intrinsics.areEqual(this.f71330id, pageProperties.f71330id) && Intrinsics.areEqual(this.fromURL, pageProperties.fromURL) && this.isPreRender == pageProperties.isPreRender;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        String str = this.f71330id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.fromURL;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        boolean z = this.isPreRender;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode2 + r1;
    }

    @NotNull
    public String toString() {
        return "PageProperties(id=" + ((Object) this.f71330id) + ", fromURL=" + ((Object) this.fromURL) + ", isPreRender=" + this.isPreRender + DinamicTokenizer.TokenRPR;
    }

    public PageProperties(@Nullable String str, @Nullable String str2, boolean z) {
        this.f71330id = str;
        this.fromURL = str2;
        this.isPreRender = z;
    }

    @Nullable
    public final String getFromURL() {
        return this.fromURL;
    }

    @Nullable
    public final String getId() {
        return this.f71330id;
    }

    public final boolean isPreRender() {
        return this.isPreRender;
    }
}

package com.tmall.campus.p1499ui.expression.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ExpressionBean.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ>\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\n\"\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\n¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/ui/expression/bean/ExpressionManifest;", "Ljava/io/Serializable;", "code", "", "md5", "url", "updateAndUnZipSuc", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "getCode", "()Ljava/lang/String;", "getMd5", "setMd5", "(Ljava/lang/String;)V", "getUpdateAndUnZipSuc", "()Ljava/lang/Boolean;", "setUpdateAndUnZipSuc", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getUrl", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/tmall/campus/ui/expression/bean/ExpressionManifest;", "equals", "other", "", "hashCode", "", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ExpressionManifest implements Serializable {

    @Nullable
    private final String code;

    @Nullable
    private String md5;

    @Nullable
    private Boolean updateAndUnZipSuc;

    @Nullable
    private final String url;

    public static /* synthetic */ ExpressionManifest copy$default(ExpressionManifest expressionManifest, String str, String str2, String str3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = expressionManifest.code;
        }
        if ((i & 2) != 0) {
            str2 = expressionManifest.md5;
        }
        if ((i & 4) != 0) {
            str3 = expressionManifest.url;
        }
        if ((i & 8) != 0) {
            bool = expressionManifest.updateAndUnZipSuc;
        }
        return expressionManifest.copy(str, str2, str3, bool);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getUpdateAndUnZipSuc() {
        return this.updateAndUnZipSuc;
    }

    @NotNull
    public final ExpressionManifest copy(@Nullable String code, @Nullable String md5, @Nullable String url, @Nullable Boolean updateAndUnZipSuc) {
        return new ExpressionManifest(code, md5, url, updateAndUnZipSuc);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpressionManifest)) {
            return false;
        }
        ExpressionManifest expressionManifest = (ExpressionManifest) other;
        return Intrinsics.areEqual(this.code, expressionManifest.code) && Intrinsics.areEqual(this.md5, expressionManifest.md5) && Intrinsics.areEqual(this.url, expressionManifest.url) && Intrinsics.areEqual(this.updateAndUnZipSuc, expressionManifest.updateAndUnZipSuc);
    }

    public int hashCode() {
        String str = this.code;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.md5;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.url;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.updateAndUnZipSuc;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExpressionManifest(code=" + this.code + ", md5=" + this.md5 + ", url=" + this.url + ", updateAndUnZipSuc=" + this.updateAndUnZipSuc + DinamicTokenizer.TokenRPR;
    }

    public ExpressionManifest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Boolean bool) {
        this.code = str;
        this.md5 = str2;
        this.url = str3;
        this.updateAndUnZipSuc = bool;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final String getMd5() {
        return this.md5;
    }

    public final void setMd5(@Nullable String str) {
        this.md5 = str;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final Boolean getUpdateAndUnZipSuc() {
        return this.updateAndUnZipSuc;
    }

    public final void setUpdateAndUnZipSuc(@Nullable Boolean bool) {
        this.updateAndUnZipSuc = bool;
    }
}

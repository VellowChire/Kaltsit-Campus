package com.tmall.campus.p1499ui.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.enums.ShareChannalEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ShareResourceCode.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J0\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/ui/bean/ShareResourceCode;", "", "imageResId", "", "title", "", "type", "Lcom/tmall/campus/ui/enums/ShareChannalEnum;", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/tmall/campus/ui/enums/ShareChannalEnum;)V", "getImageResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTitle", "()Ljava/lang/String;", "getType", "()Lcom/tmall/campus/ui/enums/ShareChannalEnum;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/tmall/campus/ui/enums/ShareChannalEnum;)Lcom/tmall/campus/ui/bean/ShareResourceCode;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ShareResourceCode {

    @Nullable
    private final Integer imageResId;

    @Nullable
    private final String title;

    @NotNull
    private final ShareChannalEnum type;

    public static /* synthetic */ ShareResourceCode copy$default(ShareResourceCode shareResourceCode, Integer num, String str, ShareChannalEnum shareChannalEnum, int i, Object obj) {
        if ((i & 1) != 0) {
            num = shareResourceCode.imageResId;
        }
        if ((i & 2) != 0) {
            str = shareResourceCode.title;
        }
        if ((i & 4) != 0) {
            shareChannalEnum = shareResourceCode.type;
        }
        return shareResourceCode.copy(num, str, shareChannalEnum);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getImageResId() {
        return this.imageResId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ShareChannalEnum getType() {
        return this.type;
    }

    @NotNull
    public final ShareResourceCode copy(@Nullable Integer imageResId, @Nullable String title, @NotNull ShareChannalEnum type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new ShareResourceCode(imageResId, title, type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShareResourceCode)) {
            return false;
        }
        ShareResourceCode shareResourceCode = (ShareResourceCode) other;
        return Intrinsics.areEqual(this.imageResId, shareResourceCode.imageResId) && Intrinsics.areEqual(this.title, shareResourceCode.title) && this.type == shareResourceCode.type;
    }

    public int hashCode() {
        Integer num = this.imageResId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.title;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShareResourceCode(imageResId=" + this.imageResId + ", title=" + this.title + ", type=" + this.type + DinamicTokenizer.TokenRPR;
    }

    public ShareResourceCode(@Nullable Integer num, @Nullable String str, @NotNull ShareChannalEnum type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.imageResId = num;
        this.title = str;
        this.type = type;
    }

    @Nullable
    public final Integer getImageResId() {
        return this.imageResId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final ShareChannalEnum getType() {
        return this.type;
    }
}

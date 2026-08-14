package com.tmall.campus.profile.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostTagResourceData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/profile/bean/PostTagResourceData;", "", "imageRes", "", "tag", "", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getImageRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTag", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/tmall/campus/profile/bean/PostTagResourceData;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PostTagResourceData {

    @Nullable
    private final Integer imageRes;

    @Nullable
    private final String tag;

    public static /* synthetic */ PostTagResourceData copy$default(PostTagResourceData postTagResourceData, Integer num, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            num = postTagResourceData.imageRes;
        }
        if ((i & 2) != 0) {
            str = postTagResourceData.tag;
        }
        return postTagResourceData.copy(num, str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getImageRes() {
        return this.imageRes;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTag() {
        return this.tag;
    }

    @NotNull
    public final PostTagResourceData copy(@Nullable Integer imageRes, @Nullable String tag) {
        return new PostTagResourceData(imageRes, tag);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostTagResourceData)) {
            return false;
        }
        PostTagResourceData postTagResourceData = (PostTagResourceData) other;
        return Intrinsics.areEqual(this.imageRes, postTagResourceData.imageRes) && Intrinsics.areEqual(this.tag, postTagResourceData.tag);
    }

    public int hashCode() {
        Integer num = this.imageRes;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.tag;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostTagResourceData(imageRes=" + this.imageRes + ", tag=" + this.tag + DinamicTokenizer.TokenRPR;
    }

    public PostTagResourceData(@Nullable Integer num, @Nullable String str) {
        this.imageRes = num;
        this.tag = str;
    }

    @Nullable
    public final Integer getImageRes() {
        return this.imageRes;
    }

    @Nullable
    public final String getTag() {
        return this.tag;
    }
}

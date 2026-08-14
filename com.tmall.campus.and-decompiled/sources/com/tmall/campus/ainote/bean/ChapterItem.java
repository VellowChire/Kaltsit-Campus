package com.tmall.campus.ainote.bean;

import androidx.annotation.Keep;
import com.alibaba.fastjson.annotation.JSONField;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AutoChaptersResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\bHÖ\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0013\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/ChapterItem;", "", "id", "", "start", "", "end", "headline", "", "summary", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getEnd", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getHeadline", "()Ljava/lang/String;", "getId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getStart", "getSummary", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/ainote/bean/ChapterItem;", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class ChapterItem {

    @Nullable
    private final Long end;

    @Nullable
    private final String headline;

    @Nullable
    private final Integer id;

    @Nullable
    private final Long start;

    @Nullable
    private final String summary;

    public static /* synthetic */ ChapterItem copy$default(ChapterItem chapterItem, Integer num, Long l, Long l2, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = chapterItem.id;
        }
        if ((i & 2) != 0) {
            l = chapterItem.start;
        }
        Long l3 = l;
        if ((i & 4) != 0) {
            l2 = chapterItem.end;
        }
        Long l4 = l2;
        if ((i & 8) != 0) {
            str = chapterItem.headline;
        }
        String str3 = str;
        if ((i & 16) != 0) {
            str2 = chapterItem.summary;
        }
        return chapterItem.copy(num, l3, l4, str3, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getStart() {
        return this.start;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getEnd() {
        return this.end;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeadline() {
        return this.headline;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSummary() {
        return this.summary;
    }

    @NotNull
    public final ChapterItem copy(@JSONField(name = "Id") @Nullable Integer id, @JSONField(name = "Start") @Nullable Long start, @JSONField(name = "End") @Nullable Long end, @JSONField(name = "Headline") @Nullable String headline, @JSONField(name = "Summary") @Nullable String summary) {
        return new ChapterItem(id, start, end, headline, summary);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChapterItem)) {
            return false;
        }
        ChapterItem chapterItem = (ChapterItem) other;
        return Intrinsics.areEqual(this.id, chapterItem.id) && Intrinsics.areEqual(this.start, chapterItem.start) && Intrinsics.areEqual(this.end, chapterItem.end) && Intrinsics.areEqual(this.headline, chapterItem.headline) && Intrinsics.areEqual(this.summary, chapterItem.summary);
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.start;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.end;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.headline;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.summary;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ChapterItem(id=" + this.id + ", start=" + this.start + ", end=" + this.end + ", headline=" + this.headline + ", summary=" + this.summary + DinamicTokenizer.TokenRPR;
    }

    public ChapterItem(@JSONField(name = "Id") @Nullable Integer num, @JSONField(name = "Start") @Nullable Long l, @JSONField(name = "End") @Nullable Long l2, @JSONField(name = "Headline") @Nullable String str, @JSONField(name = "Summary") @Nullable String str2) {
        this.id = num;
        this.start = l;
        this.end = l2;
        this.headline = str;
        this.summary = str2;
    }

    @Nullable
    public final Integer getId() {
        return this.id;
    }

    @Nullable
    public final Long getStart() {
        return this.start;
    }

    @Nullable
    public final Long getEnd() {
        return this.end;
    }

    @Nullable
    public final String getHeadline() {
        return this.headline;
    }

    @Nullable
    public final String getSummary() {
        return this.summary;
    }
}

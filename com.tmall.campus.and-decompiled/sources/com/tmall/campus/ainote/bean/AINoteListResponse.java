package com.tmall.campus.ainote.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AINoteListResponse.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0003J5\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/AINoteListResponse;", "", "total", "", "stats", "Lcom/tmall/campus/ainote/bean/AINoteListResponse$MyNoteInfo;", "list", "", "Lcom/tmall/campus/ainote/bean/AINoteItem;", "(Ljava/lang/String;Lcom/tmall/campus/ainote/bean/AINoteListResponse$MyNoteInfo;Ljava/util/List;)V", "getList", "()Ljava/util/List;", "getStats", "()Lcom/tmall/campus/ainote/bean/AINoteListResponse$MyNoteInfo;", "getTotal", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "MyNoteInfo", "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class AINoteListResponse {

    @Nullable
    private final List<AINoteItem> list;

    @Nullable
    private final MyNoteInfo stats;

    @Nullable
    private final String total;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AINoteListResponse copy$default(AINoteListResponse aINoteListResponse, String str, MyNoteInfo myNoteInfo, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aINoteListResponse.total;
        }
        if ((i & 2) != 0) {
            myNoteInfo = aINoteListResponse.stats;
        }
        if ((i & 4) != 0) {
            list = aINoteListResponse.list;
        }
        return aINoteListResponse.copy(str, myNoteInfo, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTotal() {
        return this.total;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MyNoteInfo getStats() {
        return this.stats;
    }

    @Nullable
    public final List<AINoteItem> component3() {
        return this.list;
    }

    @NotNull
    public final AINoteListResponse copy(@Nullable String total, @Nullable MyNoteInfo stats, @Nullable List<AINoteItem> list) {
        return new AINoteListResponse(total, stats, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AINoteListResponse)) {
            return false;
        }
        AINoteListResponse aINoteListResponse = (AINoteListResponse) other;
        return Intrinsics.areEqual(this.total, aINoteListResponse.total) && Intrinsics.areEqual(this.stats, aINoteListResponse.stats) && Intrinsics.areEqual(this.list, aINoteListResponse.list);
    }

    public int hashCode() {
        String str = this.total;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MyNoteInfo myNoteInfo = this.stats;
        int iHashCode2 = (iHashCode + (myNoteInfo == null ? 0 : myNoteInfo.hashCode())) * 31;
        List<AINoteItem> list = this.list;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AINoteListResponse(total=" + this.total + ", stats=" + this.stats + ", list=" + this.list + DinamicTokenizer.TokenRPR;
    }

    public AINoteListResponse(@Nullable String str, @Nullable MyNoteInfo myNoteInfo, @Nullable List<AINoteItem> list) {
        this.total = str;
        this.stats = myNoteInfo;
        this.list = list;
    }

    @Nullable
    public final String getTotal() {
        return this.total;
    }

    @Nullable
    public final MyNoteInfo getStats() {
        return this.stats;
    }

    @Nullable
    public final List<AINoteItem> getList() {
        return this.list;
    }

    /* JADX INFO: compiled from: AINoteListResponse.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/ainote/bean/AINoteListResponse$MyNoteInfo;", "", "myNoteCount", "", "totalDurationMs", "", "(Ljava/lang/String;Ljava/lang/Long;)V", "getMyNoteCount", "()Ljava/lang/String;", "getTotalDurationMs", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/tmall/campus/ainote/bean/AINoteListResponse$MyNoteInfo;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_ainote_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class MyNoteInfo {

        @Nullable
        private final String myNoteCount;

        @Nullable
        private final Long totalDurationMs;

        public static /* synthetic */ MyNoteInfo copy$default(MyNoteInfo myNoteInfo, String str, Long l, int i, Object obj) {
            if ((i & 1) != 0) {
                str = myNoteInfo.myNoteCount;
            }
            if ((i & 2) != 0) {
                l = myNoteInfo.totalDurationMs;
            }
            return myNoteInfo.copy(str, l);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMyNoteCount() {
            return this.myNoteCount;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Long getTotalDurationMs() {
            return this.totalDurationMs;
        }

        @NotNull
        public final MyNoteInfo copy(@Nullable String myNoteCount, @Nullable Long totalDurationMs) {
            return new MyNoteInfo(myNoteCount, totalDurationMs);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MyNoteInfo)) {
                return false;
            }
            MyNoteInfo myNoteInfo = (MyNoteInfo) other;
            return Intrinsics.areEqual(this.myNoteCount, myNoteInfo.myNoteCount) && Intrinsics.areEqual(this.totalDurationMs, myNoteInfo.totalDurationMs);
        }

        public int hashCode() {
            String str = this.myNoteCount;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Long l = this.totalDurationMs;
            return iHashCode + (l != null ? l.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MyNoteInfo(myNoteCount=" + this.myNoteCount + ", totalDurationMs=" + this.totalDurationMs + DinamicTokenizer.TokenRPR;
        }

        public MyNoteInfo(@Nullable String str, @Nullable Long l) {
            this.myNoteCount = str;
            this.totalDurationMs = l;
        }

        @Nullable
        public final String getMyNoteCount() {
            return this.myNoteCount;
        }

        @Nullable
        public final Long getTotalDurationMs() {
            return this.totalDurationMs;
        }
    }
}

package com.tmall.campus.utils.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CalendarInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jb\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\u0006\u0010$\u001a\u00020 J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/utils/bean/CalendarInfo;", "", "bizId", "", "startTime", "", "dailyEndTime", "calendarEndTime", "title", "description", "url", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBizId", "()Ljava/lang/String;", "getCalendarEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getDailyEndTime", "getDescription", "getStartTime", "getTitle", "getUrl", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/utils/bean/CalendarInfo;", "equals", "", "other", "hashCode", "", "isValid", AtomString.ATOM_toString, "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CalendarInfo {

    @Nullable
    private final String bizId;

    @Nullable
    private final Long calendarEndTime;

    @Nullable
    private final Long dailyEndTime;

    @Nullable
    private final String description;

    @Nullable
    private final Long startTime;

    @Nullable
    private final String title;

    @Nullable
    private final String url;

    public static /* synthetic */ CalendarInfo copy$default(CalendarInfo calendarInfo, String str, Long l, Long l2, Long l3, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = calendarInfo.bizId;
        }
        if ((i & 2) != 0) {
            l = calendarInfo.startTime;
        }
        Long l4 = l;
        if ((i & 4) != 0) {
            l2 = calendarInfo.dailyEndTime;
        }
        Long l5 = l2;
        if ((i & 8) != 0) {
            l3 = calendarInfo.calendarEndTime;
        }
        Long l6 = l3;
        if ((i & 16) != 0) {
            str2 = calendarInfo.title;
        }
        String str5 = str2;
        if ((i & 32) != 0) {
            str3 = calendarInfo.description;
        }
        String str6 = str3;
        if ((i & 64) != 0) {
            str4 = calendarInfo.url;
        }
        return calendarInfo.copy(str, l4, l5, l6, str5, str6, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBizId() {
        return this.bizId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getStartTime() {
        return this.startTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getDailyEndTime() {
        return this.dailyEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getCalendarEndTime() {
        return this.calendarEndTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final CalendarInfo copy(@Nullable String bizId, @Nullable Long startTime, @Nullable Long dailyEndTime, @Nullable Long calendarEndTime, @Nullable String title, @Nullable String description, @Nullable String url) {
        return new CalendarInfo(bizId, startTime, dailyEndTime, calendarEndTime, title, description, url);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarInfo)) {
            return false;
        }
        CalendarInfo calendarInfo = (CalendarInfo) other;
        return Intrinsics.areEqual(this.bizId, calendarInfo.bizId) && Intrinsics.areEqual(this.startTime, calendarInfo.startTime) && Intrinsics.areEqual(this.dailyEndTime, calendarInfo.dailyEndTime) && Intrinsics.areEqual(this.calendarEndTime, calendarInfo.calendarEndTime) && Intrinsics.areEqual(this.title, calendarInfo.title) && Intrinsics.areEqual(this.description, calendarInfo.description) && Intrinsics.areEqual(this.url, calendarInfo.url);
    }

    public int hashCode() {
        String str = this.bizId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.startTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.dailyEndTime;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.calendarEndTime;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CalendarInfo(bizId=" + this.bizId + ", startTime=" + this.startTime + ", dailyEndTime=" + this.dailyEndTime + ", calendarEndTime=" + this.calendarEndTime + ", title=" + this.title + ", description=" + this.description + ", url=" + this.url + DinamicTokenizer.TokenRPR;
    }

    public CalendarInfo(@Nullable String str, @Nullable Long l, @Nullable Long l2, @Nullable Long l3, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        this.bizId = str;
        this.startTime = l;
        this.dailyEndTime = l2;
        this.calendarEndTime = l3;
        this.title = str2;
        this.description = str3;
        this.url = str4;
    }

    @Nullable
    public final String getBizId() {
        return this.bizId;
    }

    @Nullable
    public final Long getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final Long getDailyEndTime() {
        return this.dailyEndTime;
    }

    @Nullable
    public final Long getCalendarEndTime() {
        return this.calendarEndTime;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final boolean isValid() {
        String str;
        String str2;
        String str3;
        String str4 = this.bizId;
        return (str4 == null || StringsKt__StringsJVMKt.isBlank(str4) || this.startTime == null || this.dailyEndTime == null || this.calendarEndTime == null || (str = this.title) == null || StringsKt__StringsJVMKt.isBlank(str) || (str2 = this.description) == null || StringsKt__StringsJVMKt.isBlank(str2) || (str3 = this.url) == null || StringsKt__StringsJVMKt.isBlank(str3)) ? false : true;
    }
}

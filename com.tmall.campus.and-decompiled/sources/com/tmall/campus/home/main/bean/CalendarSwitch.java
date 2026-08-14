package com.tmall.campus.home.main.bean;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CalendarSwitch.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000b¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/home/main/bean/CalendarSwitch;", "", "bizId", "", "eventId", "", "calendarEndTime", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)V", "getBizId", "()Ljava/lang/String;", "getCalendarEndTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getEventId", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;)Lcom/tmall/campus/home/main/bean/CalendarSwitch;", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class CalendarSwitch {

    @Nullable
    private final String bizId;

    @Nullable
    private final Long calendarEndTime;

    @Nullable
    private final Long eventId;

    public static /* synthetic */ CalendarSwitch copy$default(CalendarSwitch calendarSwitch, String str, Long l, Long l2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = calendarSwitch.bizId;
        }
        if ((i & 2) != 0) {
            l = calendarSwitch.eventId;
        }
        if ((i & 4) != 0) {
            l2 = calendarSwitch.calendarEndTime;
        }
        return calendarSwitch.copy(str, l, l2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBizId() {
        return this.bizId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getEventId() {
        return this.eventId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getCalendarEndTime() {
        return this.calendarEndTime;
    }

    @NotNull
    public final CalendarSwitch copy(@Nullable String bizId, @Nullable Long eventId, @Nullable Long calendarEndTime) {
        return new CalendarSwitch(bizId, eventId, calendarEndTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarSwitch)) {
            return false;
        }
        CalendarSwitch calendarSwitch = (CalendarSwitch) other;
        return Intrinsics.areEqual(this.bizId, calendarSwitch.bizId) && Intrinsics.areEqual(this.eventId, calendarSwitch.eventId) && Intrinsics.areEqual(this.calendarEndTime, calendarSwitch.calendarEndTime);
    }

    public int hashCode() {
        String str = this.bizId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.eventId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.calendarEndTime;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CalendarSwitch(bizId=" + this.bizId + ", eventId=" + this.eventId + ", calendarEndTime=" + this.calendarEndTime + DinamicTokenizer.TokenRPR;
    }

    public CalendarSwitch(@Nullable String str, @Nullable Long l, @Nullable Long l2) {
        this.bizId = str;
        this.eventId = l;
        this.calendarEndTime = l2;
    }

    @Nullable
    public final String getBizId() {
        return this.bizId;
    }

    @Nullable
    public final Long getEventId() {
        return this.eventId;
    }

    @Nullable
    public final Long getCalendarEndTime() {
        return this.calendarEndTime;
    }
}

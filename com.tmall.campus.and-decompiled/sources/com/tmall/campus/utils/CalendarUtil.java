package com.tmall.campus.utils;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.CalendarContract;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.bean.CalendarInfo;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p1590io.CloseableKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CalendarUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/utils/CalendarUtil;", "", "Lcom/tmall/campus/utils/bean/CalendarInfo;", "calendarInfo", "Landroid/net/Uri;", "addCalendar", "(Lcom/tmall/campus/utils/bean/CalendarInfo;)Landroid/net/Uri;", "", "eventId", "", "setReminder", "(J)Z", "", "deleteEvents", "(Ljava/lang/Long;)V", "isEventExists", "(Ljava/lang/Long;)Z", "endDate", "", "getCalendarRRule", "(J)Ljava/lang/String;", "Landroid/content/Context;", "context$delegate", "Lkotlin/Lazy;", "getContext", "()Landroid/content/Context;", AtomString.ATOM_EXT_context, "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CalendarUtil {

    @NotNull
    public static final CalendarUtil INSTANCE = new CalendarUtil();

    /* JADX INFO: renamed from: context$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy context = LazyKt__LazyJVMKt.lazy(new Function0<Context>() { // from class: com.tmall.campus.utils.CalendarUtil$context$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Context invoke() {
            return AppInfo.getAppContext();
        }
    });

    public final Context getContext() {
        return (Context) context.getValue();
    }

    @Nullable
    public final Uri addCalendar(@NotNull CalendarInfo calendarInfo) {
        Intrinsics.checkNotNullParameter(calendarInfo, "calendarInfo");
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("dtstart", calendarInfo.getStartTime());
            contentValues.put("dtend", calendarInfo.getDailyEndTime());
            contentValues.put("title", calendarInfo.getTitle());
            contentValues.put("description", calendarInfo.getDescription() + calendarInfo.getUrl());
            contentValues.put("accessLevel", (Integer) 0);
            CalendarUtil calendarUtil = INSTANCE;
            Long calendarEndTime = calendarInfo.getCalendarEndTime();
            Intrinsics.checkNotNull(calendarEndTime);
            contentValues.put("rrule", calendarUtil.getCalendarRRule(calendarEndTime.longValue()));
            contentValues.put("calendar_id", (Integer) 1);
            contentValues.put("eventTimezone", TimeZone.getDefault().getID());
            contentValues.put("hasAlarm", (Integer) 1);
            return getContext().getContentResolver().insert(CalendarContract.Events.CONTENT_URI, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final boolean setReminder(long eventId) {
        if (eventId > 0) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put(UTDataCollectorNodeColumn.EVENT_ID, Long.valueOf(eventId));
                contentValues.put("minutes", (Integer) 5);
                contentValues.put("method", (Integer) 1);
                return getContext().getContentResolver().insert(CalendarContract.Reminders.CONTENT_URI, contentValues) != null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public final void deleteEvents(@Nullable Long eventId) {
        if (eventId == null) {
            return;
        }
        Uri uriWithAppendedId = ContentUris.withAppendedId(CalendarContract.Events.CONTENT_URI, eventId.longValue());
        Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
        getContext().getContentResolver().delete(uriWithAppendedId, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isEventExists(@Nullable Long eventId) {
        boolean z = false;
        if (eventId == null) {
            return false;
        }
        Cursor cursorQuery = getContext().getContentResolver().query(CalendarContract.Events.CONTENT_URI, new String[]{"_id"}, "_id = ?", new String[]{eventId.toString()}, null);
        try {
            Cursor cursor = cursorQuery;
            if (cursor != null) {
                if (!cursor.moveToFirst()) {
                    if (cursor.getCount() > 0) {
                        z = true;
                    }
                }
            }
            CloseableKt.closeFinally(cursorQuery, null);
            return z;
        } finally {
        }
    }

    public final String getCalendarRRule(long endDate) {
        return "FREQ=DAILY;UNTIL=" + TimeUtils.INSTANCE.formatTimestamp(endDate, "yyyyMMdd'T'HHmmss");
    }
}

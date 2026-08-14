package com.tmall.campus.community.post;

import com.byazt.p549nr.BaseConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TimeExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, m86443d2 = {"toHours", "", "", "toMinutes", "campus_ui_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TimeExtensionsKt {
    @NotNull
    public static final String toMinutes(long j) {
        return String.valueOf(j / ((long) 60000));
    }

    @NotNull
    public static final String toHours(long j) {
        return String.valueOf(j / ((long) BaseConstants.Time.HOUR));
    }
}

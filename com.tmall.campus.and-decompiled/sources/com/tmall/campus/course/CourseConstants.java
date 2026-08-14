package com.tmall.campus.course;

import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CourseConstants.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/course/CourseConstants;", "", "", "getSTART_DATE", "()Ljava/lang/String;", "START_DATE", "<init>", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CourseConstants {

    @NotNull
    public static final CourseConstants INSTANCE = new CourseConstants();

    @NotNull
    public final String getSTART_DATE() {
        return Calendar.getInstance().get(1) + ".9.1";
    }
}

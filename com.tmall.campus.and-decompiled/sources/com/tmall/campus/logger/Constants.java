package com.tmall.campus.logger;

import com.tmall.campus.utils.UUIDGenerator;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/logger/Constants;", "", "", "TRACE_ID", "Ljava/lang/String;", "getTRACE_ID", "()Ljava/lang/String;", "<init>", "()V", "campus_logger_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class Constants {

    @NotNull
    public static final Constants INSTANCE = new Constants();

    @NotNull
    public static final String TRACE_ID = UUIDGenerator.INSTANCE.newOne();

    @NotNull
    public final String getTRACE_ID() {
        return TRACE_ID;
    }
}

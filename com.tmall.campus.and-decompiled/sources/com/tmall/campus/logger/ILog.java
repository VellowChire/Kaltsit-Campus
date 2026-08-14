package com.tmall.campus.logger;

import com.ali.user.mobile.rpc.ApiConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ILog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\b`\u0018\u00002\u00020\u0001JA\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\f\"\u00020\u0005H&¢\u0006\u0002\u0010\rJA\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\f\"\u00020\u0005H&¢\u0006\u0002\u0010\rJA\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\f\"\u00020\u0005H&¢\u0006\u0002\u0010\rJA\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\f\"\u00020\u0005H&¢\u0006\u0002\u0010\rJA\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\f\"\u00020\u0005H&¢\u0006\u0002\u0010\r¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/logger/ILog;", "", "debug", "", "module", "", "point", "eventId", "", "isSuccess", "", "args", "", "(Ljava/lang/String;Ljava/lang/String;IZ[Ljava/lang/String;)V", "error", ApiConstants.ApiField.INFO, "verbose", "warn", "campus_logger_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface ILog {
    void debug(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args);

    void error(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args);

    void info(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args);

    void verbose(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args);

    void warn(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args);
}

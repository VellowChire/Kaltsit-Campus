package com.tmall.campus.logger;

import com.ali.user.mobile.rpc.ApiConstants;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.network.impl.ResponseProtocolType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TLog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0002¢\u0006\u0002\u0010\u0007JA\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0016¢\u0006\u0002\u0010\u0010JA\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0016¢\u0006\u0002\u0010\u0010JA\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0016¢\u0006\u0002\u0010\u0010JA\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0016¢\u0006\u0002\u0010\u0010JA\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0006\"\u00020\u0004H\u0016¢\u0006\u0002\u0010\u0010¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/logger/TLog;", "Lcom/tmall/campus/logger/ILog;", "()V", "args2Str", "", "args", "", "([Ljava/lang/String;)Ljava/lang/String;", "debug", "", "module", "point", "eventId", "", "isSuccess", "", "(Ljava/lang/String;Ljava/lang/String;IZ[Ljava/lang/String;)V", "error", ApiConstants.ApiField.INFO, "verbose", "warn", "campus_logger_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TLog implements ILog {

    @NotNull
    public static final TLog INSTANCE = new TLog();

    @Override // com.tmall.campus.logger.ILog
    public void debug(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        com.taobao.tao.log.TLog.logd(module, point, "point: " + point + ", eventId: " + eventId + ", isSuccess: " + isSuccess + ", " + args2Str((String[]) Arrays.copyOf(args, args.length)));
    }

    @Override // com.tmall.campus.logger.ILog
    public void error(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        com.taobao.tao.log.TLog.loge(module, point, "point: " + point + ", eventId: " + eventId + ", isSuccess: " + isSuccess + ", " + args2Str((String[]) Arrays.copyOf(args, args.length)));
    }

    @Override // com.tmall.campus.logger.ILog
    public void warn(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        com.taobao.tao.log.TLog.logw(module, point, "point: " + point + ", eventId: " + eventId + ", isSuccess: " + isSuccess + ", " + args2Str((String[]) Arrays.copyOf(args, args.length)));
    }

    @Override // com.tmall.campus.logger.ILog
    public void verbose(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        com.taobao.tao.log.TLog.logv(module, point, "point: " + point + ", eventId: " + eventId + ", isSuccess: " + isSuccess + ", " + args2Str((String[]) Arrays.copyOf(args, args.length)));
    }

    @Override // com.tmall.campus.logger.ILog
    public void info(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        com.taobao.tao.log.TLog.logi(module, point, "point: " + point + ", eventId: " + eventId + ", isSuccess: " + isSuccess + ", " + args2Str((String[]) Arrays.copyOf(args, args.length)));
    }

    public final String args2Str(String... args) {
        int length = args.length;
        int i = 0;
        String string = "";
        while (i < length) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(i == 0 ? "" : ", ");
            sb.append("arg");
            sb.append(i);
            sb.append(ResponseProtocolType.COMMENT);
            sb.append(args[i]);
            string = sb.toString();
            i++;
        }
        return string;
    }
}

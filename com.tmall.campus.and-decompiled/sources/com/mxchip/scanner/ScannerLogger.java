package com.mxchip.scanner;

import android.util.Log;
import com.ali.user.mobile.rpc.ApiConstants;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScannerLogger.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\n\u0010\u0006J\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR]\u0010\u0014\u001aI\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, m86443d2 = {"Lcom/mxchip/scanner/ScannerLogger;", "", "", "message", "", "info$lib_scanner_release", "(Ljava/lang/String;)V", ApiConstants.ApiField.INFO, "warn$lib_scanner_release", "warn", "error$lib_scanner_release", "error", "", RemoteMessageConst.Notification.PRIORITY, "printLog", "(ILjava/lang/String;)V", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "tag", "_logHandler", "Lkotlin/jvm/functions/Function3;", "<init>", "()V", "lib-scanner_release"}, m86444k = 1, m86445mv = {1, 8, 0})
public final class ScannerLogger {

    @NotNull
    public static final ScannerLogger INSTANCE = new ScannerLogger();

    @Nullable
    public static Function3<? super Integer, ? super String, ? super String, Unit> _logHandler;

    public final void info$lib_scanner_release(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        printLog(4, message);
    }

    public final void warn$lib_scanner_release(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        printLog(5, message);
    }

    public final void error$lib_scanner_release(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        printLog(6, message);
    }

    public final void printLog(int priority, String message) {
        Function3<? super Integer, ? super String, ? super String, Unit> function3 = _logHandler;
        if (function3 != null) {
            Intrinsics.checkNotNull(function3);
            function3.invoke(Integer.valueOf(priority), "MxScan", message);
            return;
        }
        if (message.length() > 2048) {
            int length = 2049;
            int i = 0;
            while (length > 2048) {
                i++;
                String strSubstring = message.substring(0, 2048);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                Log.println(priority, "MxScan[" + i + "]", strSubstring);
                message = message.substring(2048);
                Intrinsics.checkNotNullExpressionValue(message, "this as java.lang.String).substring(startIndex)");
                length = message.length();
            }
            Log.println(priority, "MxScan[" + (i + 1) + "]", message);
            return;
        }
        Log.println(priority, "MxScan", message);
    }
}

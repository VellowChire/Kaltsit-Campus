package com.tmall.campus.utils;

import com.byazt.p252ab.mj$$ExternalSyntheticBackportWithForwarding0;
import com.luck.picture.lib.config.FileSizeUnit;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FileSizeUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/utils/FileSizeUtils;", "", "", "bytes", "", "decimalPlaces", "", "formatFileSize", "(JI)Ljava/lang/String;", "", "value", "formatDecimal", "(DI)Ljava/lang/String;", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFileSizeUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSizeUtils.kt\ncom/tmall/campus/utils/FileSizeUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,164:1\n1549#2:165\n1620#2,3:166\n*S KotlinDebug\n*F\n+ 1 FileSizeUtils.kt\ncom/tmall/campus/utils/FileSizeUtils\n*L\n96#1:165\n96#1:166,3\n*E\n"})
public final class FileSizeUtils {

    @NotNull
    public static final FileSizeUtils INSTANCE = new FileSizeUtils();

    public static /* synthetic */ String formatFileSize$default(FileSizeUtils fileSizeUtils, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return fileSizeUtils.formatFileSize(j, i);
    }

    @NotNull
    public final String formatFileSize(long bytes, int decimalPlaces) {
        if (bytes <= 0) {
            return "0B";
        }
        if (bytes >= FileSizeUnit.f59738GB) {
            return formatDecimal(bytes / FileSizeUnit.f59738GB, decimalPlaces) + "GB";
        }
        if (bytes >= 1048576) {
            return formatDecimal(bytes / 1048576, decimalPlaces) + "MB";
        }
        if (bytes >= 1024) {
            return formatDecimal(bytes / 1024, decimalPlaces) + "KB";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(bytes);
        sb.append('B');
        return sb.toString();
    }

    public final String formatDecimal(double value, int decimalPlaces) {
        if (decimalPlaces <= 0) {
            return String.valueOf((int) value);
        }
        String plainString = mj$$ExternalSyntheticBackportWithForwarding0.m26502m(new BigDecimal(value).setScale(decimalPlaces, RoundingMode.HALF_UP)).toPlainString();
        Intrinsics.checkNotNull(plainString);
        return plainString;
    }
}

package com.tmall.campus.utils;

import android.util.Log;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpmManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/utils/SpmManager;", "", "", "spmCnt", "", "updateSpmCnt", "(Ljava/lang/String;)V", "getSpmUrl", "()Ljava/lang/String;", "getSpmPre", "getSpmCnt", "pageName", "generateSpmCnt", "(Ljava/lang/String;)Ljava/lang/String;", "spmUrl", "Ljava/lang/String;", "spmPre", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SpmManager {

    @NotNull
    public static final SpmManager INSTANCE = new SpmManager();

    @Nullable
    public static String spmCnt;

    @Nullable
    public static String spmPre;

    @Nullable
    public static String spmUrl;

    public final void updateSpmCnt(@NotNull String spmCnt2) {
        Intrinsics.checkNotNullParameter(spmCnt2, "spmCnt");
        String str = spmCnt;
        if (str == null || str.length() == 0) {
            spmCnt = spmCnt2;
            return;
        }
        spmPre = spmUrl;
        spmUrl = spmCnt;
        spmCnt = spmCnt2;
        Log.d("SpmManager", "spm pre: " + spmPre + ", url: " + spmUrl + ", cnt: " + spmCnt);
    }

    @Nullable
    public final String getSpmUrl() {
        return spmUrl;
    }

    @Nullable
    public final String getSpmPre() {
        return spmPre;
    }

    @Nullable
    public final String getSpmCnt() {
        return spmCnt;
    }

    @NotNull
    public final String generateSpmCnt(@NotNull String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        StringBuilder sb = new StringBuilder();
        sb.append("a21srm.");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = pageName.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        sb.append(lowerCase);
        sb.append(".0.0");
        return sb.toString();
    }
}

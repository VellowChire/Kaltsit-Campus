package com.taobao.android.abilitykit.utils;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: KtUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class KtUtilsKt {
    public static final void logD(@NotNull Function0<Unit> logExpr) {
        Intrinsics.checkNotNullParameter(logExpr, "logExpr");
    }

    public static final boolean checkDependency(@NotNull Function0<Unit> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        try {
            func.invoke();
            return true;
        } catch (ClassNotFoundException | NoClassDefFoundError | NoSuchMethodError | NoSuchMethodException unused) {
            return false;
        }
    }
}

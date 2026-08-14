package com.tmall.campus.cashier;

import com.ali.user.mobile.rpc.ApiConstants;
import com.tmall.campus.logger.Logger;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CashierTracker.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\"\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0004\"\u00020\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/cashier/CashierTracker;", "", "", "point", "", "args", "", "warn", "(Ljava/lang/String;[Ljava/lang/String;)V", ApiConstants.ApiField.INFO, "<init>", "()V", "campus_cashier_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CashierTracker {

    @NotNull
    public static final CashierTracker INSTANCE = new CashierTracker();

    public final void warn(@NotNull String point, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.INSTANCE.warn("cashier", point, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void info(@NotNull String point, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        Logger.info("cashier", point, (String[]) Arrays.copyOf(args, args.length));
    }
}

package com.tmall.campus.push.protocol;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PaySuccessDeduplicator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/push/protocol/PaySuccessDeduplicator;", "", "()V", "processedOrderIds", "", "", "checkAndAdd", "", "orderId", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PaySuccessDeduplicator {

    @NotNull
    public static final PaySuccessDeduplicator INSTANCE = new PaySuccessDeduplicator();

    @NotNull
    public static final Set<String> processedOrderIds;

    static {
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new LinkedHashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        processedOrderIds = setSynchronizedSet;
    }

    public final boolean checkAndAdd(@NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        if (orderId.length() == 0) {
            return false;
        }
        return processedOrderIds.add(orderId);
    }
}

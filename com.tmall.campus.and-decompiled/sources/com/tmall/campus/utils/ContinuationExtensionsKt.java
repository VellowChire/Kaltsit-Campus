package com.tmall.campus.utils;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ContinuationExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a5\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m86443d2 = {"safeResume", "", "T", "Lkotlin/coroutines/Continuation;", "value", "onExceptionCalled", "Lkotlin/Function0;", "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "campus_utils_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ContinuationExtensionsKt {
    public static /* synthetic */ void safeResume$default(Continuation continuation, Object obj, Function0 function0, int i, Object obj2) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        safeResume(continuation, obj, function0);
    }

    public static final <T> void safeResume(@NotNull Continuation<? super T> continuation, T t, @Nullable Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(continuation, "<this>");
        if (continuation instanceof CancellableContinuation) {
            if (((CancellableContinuation) continuation).isActive()) {
                continuation.resumeWith(Result.m87511constructorimpl(t));
                return;
            } else {
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
        }
        if (AppInfo.INSTANCE.isDebug()) {
            throw new UnsupportedOperationException("please use SuspendCancellableCoroutine outside");
        }
    }
}

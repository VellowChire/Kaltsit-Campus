package com.alibaba.ability.callback;

import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.ExecutingResult;
import com.alibaba.ability.result.FinishResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AbilityCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m86443d2 = {"Lcom/alibaba/ability/callback/AbilityCallback;", "Ljava/lang/Object;", "listener", "Lcom/alibaba/ability/callback/IOnCallbackListener;", "(Lcom/alibaba/ability/callback/IOnCallbackListener;)V", "callback", "", "result", "Lcom/alibaba/ability/result/ExecuteResult;", "errorCallback", "Lcom/alibaba/ability/result/ErrorResult;", "finishCallback", "Lcom/alibaba/ability/result/FinishResult;", "ongoingCallback", "Lcom/alibaba/ability/result/ExecutingResult;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public class AbilityCallback {
    public final IOnCallbackListener listener;

    public AbilityCallback(@NotNull IOnCallbackListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public final void callback(@NotNull ExecuteResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.listener.onCallback(result);
    }

    public final void errorCallback(@NotNull ErrorResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.listener.onCallback(result);
    }

    public final void finishCallback(@NotNull FinishResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.listener.onCallback(result);
    }

    public final void ongoingCallback(@NotNull ExecutingResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.listener.onCallback(result);
    }
}

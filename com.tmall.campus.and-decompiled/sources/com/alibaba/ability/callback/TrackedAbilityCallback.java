package com.alibaba.ability.callback;

import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.result.InternalResult;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TrackedAbilityCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m86443d2 = {"Lcom/alibaba/ability/callback/TrackedAbilityCallback;", "Lcom/alibaba/ability/callback/AbilityCallback;", "listener", "Lcom/alibaba/ability/callback/IOnCallbackListener;", "(Lcom/alibaba/ability/callback/IOnCallbackListener;)V", "finalize", "", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class TrackedAbilityCallback extends AbilityCallback {
    public final IOnCallbackListener listener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackedAbilityCallback(@NotNull IOnCallbackListener listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }

    public void finalize() throws Throwable {
        MegaUtils.runOnMain(new Runnable() { // from class: com.alibaba.ability.callback.TrackedAbilityCallback.finalize.2
            @Override // java.lang.Runnable
            public final void run() {
                IOnCallbackListener iOnCallbackListener = TrackedAbilityCallback.this.listener;
                if (iOnCallbackListener != null) {
                    iOnCallbackListener.onCallback(new InternalResult(99, null, null, 6, null));
                }
            }
        }, -1L);
        super.finalize();
    }
}

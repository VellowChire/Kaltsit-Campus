package com.tmall.campus.user;

import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: DialogFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
final class DialogFactory$confirmDeactivate$2$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Continuation<Boolean> $continuation;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DialogFactory$confirmDeactivate$2$1(Continuation<? super Boolean> continuation) {
        super(1);
        this.$continuation = continuation;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        this.$continuation.resumeWith(Result.m87511constructorimpl(Boolean.valueOf(z)));
    }
}

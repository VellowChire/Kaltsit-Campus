package com.tmall.campus.assistant.base.view;

import android.os.Handler;
import com.tmall.campus.assistant.base.view.InnerNotification;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: InnerNotification.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m86443d2 = {"<anonymous>", "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class InnerNotification$show$1$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ long $duration;
    final /* synthetic */ InnerNotification.NotificationView $notificationView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerNotification$show$1$2(long j, InnerNotification.NotificationView notificationView) {
        super(0);
        this.$duration = j;
        this.$notificationView = notificationView;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Handler handler = InnerNotification.mainHandler;
        final InnerNotification.NotificationView notificationView = this.$notificationView;
        handler.postDelayed(new Runnable() { // from class: com.tmall.campus.assistant.base.view.InnerNotification$show$1$2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                InnerNotification$show$1$2.invoke$lambda$0(notificationView);
            }
        }, this.$duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(InnerNotification.NotificationView notificationView) {
        Intrinsics.checkNotNullParameter(notificationView, "$notificationView");
        InnerNotification.INSTANCE.dismissNotification$biz_assistant_release(notificationView);
    }
}

package com.tmall.campus.receiveshare;

import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.tmall.campus.route.JumpPathUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ReceiveShareActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
final class ReceiveShareActivity$showPermissionGuideDialog$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ ReceiveShareActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReceiveShareActivity$showPermissionGuideDialog$1(ReceiveShareActivity receiveShareActivity) {
        super(1);
        this.this$0 = receiveShareActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        if (z) {
            JumpPathUtils.openSettings(this.this$0);
            this.this$0.jumpForPermission = true;
        } else {
            this.this$0.finish();
        }
    }
}

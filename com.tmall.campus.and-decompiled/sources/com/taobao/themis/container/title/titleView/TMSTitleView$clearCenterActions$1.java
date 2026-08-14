package com.taobao.themis.container.title.titleView;

import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.themis.kernel.container.p1474ui.titlebar.Action;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSTitleView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m86443d2 = {"<anonymous>", "", AdvanceSetting.NETWORK_TYPE, "Lcom/taobao/themis/kernel/container/ui/titlebar/Action;", "invoke", "(Lcom/taobao/themis/kernel/container/ui/titlebar/Action;)Ljava/lang/Boolean;"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
final class TMSTitleView$clearCenterActions$1 extends Lambda implements Function1<Action, Boolean> {
    public static final TMSTitleView$clearCenterActions$1 INSTANCE = new TMSTitleView$clearCenterActions$1();

    public TMSTitleView$clearCenterActions$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Boolean invoke(@NotNull Action it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it.getLocation() == 2);
    }
}

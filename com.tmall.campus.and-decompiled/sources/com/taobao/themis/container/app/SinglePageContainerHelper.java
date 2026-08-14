package com.taobao.themis.container.app;

import androidx.fragment.app.FragmentActivity;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.page.ITMSPageManager;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SinglePageContainerHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0014J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¨\u0006\u000f"}, m86443d2 = {"Lcom/taobao/themis/container/app/SinglePageContainerHelper;", "Lcom/taobao/themis/container/app/TMSAppContainerHelper;", "activity", "Landroidx/fragment/app/FragmentActivity;", "(Landroid/support/v4/app/FragmentActivity;)V", "createPageManager", "Lcom/taobao/themis/kernel/page/ITMSPageManager;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "launch", "", "solutionType", "Lcom/taobao/themis/kernel/solution/TMSSolutionType;", "renderListener", "Lcom/taobao/themis/kernel/TMSInstance$IRenderListener;", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class SinglePageContainerHelper extends TMSAppContainerHelper {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SinglePageContainerHelper(@NotNull FragmentActivity activity) {
        super(activity, null, 2, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // com.taobao.themis.container.app.TMSAppContainerHelper, com.taobao.themis.container.TMSContainerHelper, com.taobao.themis.container.IContainerHelper
    public void launch(@Nullable TMSSolutionType solutionType, @Nullable TMSInstance.IRenderListener renderListener) {
        super.launch(solutionType, renderListener);
    }

    @Override // com.taobao.themis.container.TMSContainerHelper
    @NotNull
    public ITMSPageManager createPageManager(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        return new TMSSinglePageManager(getMActivity(), instance);
    }
}

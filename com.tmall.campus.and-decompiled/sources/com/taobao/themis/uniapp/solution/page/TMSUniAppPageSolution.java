package com.taobao.themis.uniapp.solution.page;

import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.render_factory.ITMSRenderFactory;
import com.taobao.themis.uniapp.solution.TMSBaseUniAppSolution;
import com.taobao.themis.uniapp.solution.tab.TMSUniAppRenderFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSUniAppPageSolution.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/page/TMSUniAppPageSolution;", "Lcom/taobao/themis/uniapp/solution/TMSBaseUniAppSolution;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "createRenderFactory", "Lcom/taobao/themis/kernel/render_factory/ITMSRenderFactory;", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSUniAppPageSolution extends TMSBaseUniAppSolution {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSUniAppPageSolution(@NotNull TMSInstance instance) {
        super(instance);
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // com.taobao.themis.kernel.solution.TMSBaseSolution
    @NotNull
    public ITMSRenderFactory createRenderFactory() {
        return new TMSUniAppRenderFactory(this.mInstance);
    }
}

package com.taobao.themis.uniapp.solution.tab;

import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.IWeexAdapter;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.render_factory.TMSBaseRenderFactory;
import com.taobao.themis.kernel.runtime.TMSRenderListener;
import com.taobao.themis.kernel.runtime.TMSRenderProtocol;
import com.taobao.themis.kernel.utils.TMSAssertUtils;
import com.taobao.themis.web.runtime.TMSWebRender;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSUniAppRenderFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/tab/TMSUniAppRenderFactory;", "Lcom/taobao/themis/kernel/render_factory/TMSBaseRenderFactory;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "createRender", "Lcom/taobao/themis/kernel/runtime/TMSRenderProtocol;", UTDataCollectorNodeColumn.PAGE, "Lcom/taobao/themis/kernel/page/ITMSPage;", "renderListener", "Lcom/taobao/themis/kernel/runtime/TMSRenderListener;", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSUniAppRenderFactory extends TMSBaseRenderFactory {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSUniAppRenderFactory(@NotNull TMSInstance instance) {
        super(instance);
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // com.taobao.themis.kernel.render_factory.ITMSRenderFactory
    @NotNull
    public TMSRenderProtocol createRender(@NotNull ITMSPage page, @NotNull TMSRenderListener renderListener) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(renderListener, "renderListener");
        if (page.getPageUrl().length() == 0 || page.getPageParams().getPageModel().isSwiperModel()) {
            return new TabEmptyRender(page, renderListener);
        }
        String renderer = page.getPageParams().getPageModel().getRenderer();
        if (Intrinsics.areEqual(renderer, "web")) {
            return new TMSWebRender(page, renderListener);
        }
        if (Intrinsics.areEqual(renderer, "weex")) {
            IWeexAdapter iWeexAdapter = (IWeexAdapter) TMSAdapterManager.get(IWeexAdapter.class);
            TMSRenderProtocol weexRender = iWeexAdapter == null ? null : iWeexAdapter.getWeexRender(page, renderListener);
            TMSAssertUtils tMSAssertUtils = TMSAssertUtils.INSTANCE;
            return weexRender == null ? new TMSWebRender(page, renderListener) : weexRender;
        }
        return new TMSWebRender(page, renderListener);
    }
}

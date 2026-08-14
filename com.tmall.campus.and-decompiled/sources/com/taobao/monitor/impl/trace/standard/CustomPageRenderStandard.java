package com.taobao.monitor.impl.trace.standard;

import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.RenderDispatcher;
import com.taobao.monitor.procedure.IPage;

/* JADX INFO: loaded from: classes6.dex */
public class CustomPageRenderStandard implements IPage.PageRenderStandard {
    public final Page page;
    public RenderDispatcher renderDispatcher;

    public CustomPageRenderStandard(Page page) {
        this.page = page;
        IDispatcher<?> dispatcher = APMContext.getDispatcher("PAGE_RENDER_DISPATCHER");
        if (dispatcher instanceof RenderDispatcher) {
            this.renderDispatcher = (RenderDispatcher) dispatcher;
        }
    }
}

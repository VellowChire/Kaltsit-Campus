package com.taobao.themis.uniapp.solution.tab;

import android.view.View;
import com.alibaba.fastjson.JSON;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.runtime.TMSBaseRender;
import com.taobao.themis.kernel.runtime.TMSRenderListener;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TabEmptyRender.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/tab/TabEmptyRender;", "Lcom/taobao/themis/kernel/runtime/TMSBaseRender;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "", "event", "Lcom/alibaba/fastjson/JSON;", "params", "", "fireEventOld", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSON;)V", "script", "name", "execJSToRender", "(Ljava/lang/String;Ljava/lang/String;)V", "getRenderType", "()Ljava/lang/String;", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "Lcom/taobao/themis/kernel/runtime/TMSRenderListener;", "renderListener", "<init>", "(Lcom/taobao/themis/kernel/page/ITMSPage;Lcom/taobao/themis/kernel/runtime/TMSRenderListener;)V", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TabEmptyRender extends TMSBaseRender {
    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void execJSToRender(@NotNull String script, @Nullable String name) {
        Intrinsics.checkNotNullParameter(script, "script");
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void fireEventOld(@NotNull String event, @Nullable JSON params) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    @Nullable
    public View getView() {
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TabEmptyRender(@NotNull ITMSPage page, @NotNull TMSRenderListener renderListener) {
        super(page, renderListener);
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(renderListener, "renderListener");
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    @NotNull
    public String getRenderType() {
        return "TabEmpty";
    }
}

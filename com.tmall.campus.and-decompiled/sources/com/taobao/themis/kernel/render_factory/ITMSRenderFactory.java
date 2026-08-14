package com.taobao.themis.kernel.render_factory;

import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.runtime.TMSRenderListener;
import com.taobao.themis.kernel.runtime.TMSRenderProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ITMSRenderFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITMSRenderFactory {
    @NotNull
    TMSRenderProtocol createRender(@NotNull ITMSPage iTMSPage, @NotNull TMSRenderListener tMSRenderListener);

    void onDestroy();
}

package com.taobao.themis.kernel.adapter;

import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.runtime.TMSRenderListener;
import com.taobao.themis.kernel.runtime.TMSRenderProtocol;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: IWeexAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IWeexAdapter extends TMSAdapter {
    @NotNull
    String getHttpAcceptHeader();

    @NotNull
    TMSRenderProtocol getWeexRender(@NotNull ITMSPage iTMSPage, @NotNull TMSRenderListener tMSRenderListener);
}

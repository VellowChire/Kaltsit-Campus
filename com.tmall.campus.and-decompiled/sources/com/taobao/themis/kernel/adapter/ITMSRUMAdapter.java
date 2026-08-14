package com.taobao.themis.kernel.adapter;

import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.extension.page.rum.IRUMPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ITMSRUMadapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ITMSRUMAdapter extends TMSAdapter {
    @NotNull
    IRUMPageExtension getRumPageExtension(@NotNull ITMSPage iTMSPage);
}

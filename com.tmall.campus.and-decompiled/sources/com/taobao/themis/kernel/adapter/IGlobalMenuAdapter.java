package com.taobao.themis.kernel.adapter;

import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.container.p1474ui.titlebar.IGlobalMenuPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IGlobalMenuAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IGlobalMenuAdapter extends TMSAdapter {
    @Nullable
    /* JADX INFO: renamed from: createMenuItem-vVa9PYU, reason: not valid java name */
    IGlobalMenuPageExtension.TMSMenuItem m87167createMenuItemvVa9PYU(@NotNull ITMSPage iTMSPage, @NotNull String str);

    @Nullable
    IGlobalMenuPageExtension getGlobalMenu(@NotNull ITMSPage iTMSPage);
}

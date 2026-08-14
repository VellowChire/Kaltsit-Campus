package com.taobao.themis.container.app.page;

import android.content.Context;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITabBar;
import com.taobao.themis.kernel.container.p1474ui.titlebar.ITitleBar;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IContainerViewFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\f"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/IContainerViewFactory;", "Lcom/taobao/themis/kernel/basic/TMSAdapter;", "createPageContainer", "Lcom/taobao/themis/kernel/container/ui/IPageContainer;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", UTDataCollectorNodeColumn.PAGE, "Lcom/taobao/themis/kernel/page/ITMSPage;", "createTabBar", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITabBar;", "createTitleBar", "Lcom/taobao/themis/kernel/container/ui/titlebar/ITitleBar;", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public interface IContainerViewFactory extends TMSAdapter {
    @Nullable
    IPageContainer createPageContainer(@NotNull Context context, @NotNull ITMSPage page);

    @Nullable
    ITabBar createTabBar(@NotNull Context context, @NotNull ITMSPage page);

    @Nullable
    ITitleBar createTitleBar(@NotNull Context context, @NotNull ITMSPage page);
}

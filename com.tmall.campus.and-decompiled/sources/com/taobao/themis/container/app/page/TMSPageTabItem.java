package com.taobao.themis.container.app.page;

import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.kernel.metaInfo.manifest.TabBarItem;
import com.taobao.themis.kernel.page.ITMSPage;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSPageTabItem.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/taobao/themis/container/app/page/TMSPageTabItem;", "", "", "pageId", "Ljava/lang/String;", "getPageId", "()Ljava/lang/String;", "setPageId", "(Ljava/lang/String;)V", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "Lcom/taobao/themis/kernel/page/ITMSPage;", "getPage", "()Lcom/taobao/themis/kernel/page/ITMSPage;", "setPage", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Lcom/taobao/themis/kernel/metaInfo/manifest/TabBarItem;", "model", "Lcom/taobao/themis/kernel/metaInfo/manifest/TabBarItem;", "getModel", "()Lcom/taobao/themis/kernel/metaInfo/manifest/TabBarItem;", "setModel", "(Lcom/taobao/themis/kernel/metaInfo/manifest/TabBarItem;)V", "<init>", "()V", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class TMSPageTabItem {

    @Nullable
    public TabBarItem model;

    @Nullable
    public ITMSPage page;

    @Nullable
    public String pageId;

    @Nullable
    public final String getPageId() {
        return this.pageId;
    }

    @Nullable
    public final ITMSPage getPage() {
        return this.page;
    }

    public final void setPage(@Nullable ITMSPage iTMSPage) {
        this.page = iTMSPage;
    }

    @Nullable
    public final TabBarItem getModel() {
        return this.model;
    }
}

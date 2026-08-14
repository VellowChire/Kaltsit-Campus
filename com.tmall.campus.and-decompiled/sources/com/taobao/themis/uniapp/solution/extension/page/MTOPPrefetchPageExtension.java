package com.taobao.themis.uniapp.solution.extension.page;

import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.uniapp.solution.extension.instance.IMTOPPrefetchExtension;
import com.taobao.themis.uniapp.solution.extension.page.IMTOPPrefetchPageExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MtopPrefetchPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/extension/page/MTOPPrefetchPageExtension;", "Lcom/taobao/themis/uniapp/solution/extension/page/IMTOPPrefetchPageExtension;", "Lcom/taobao/themis/kernel/page/ITMSPage;", UTDataCollectorNodeColumn.PAGE, "", "onRegister", "(Lcom/taobao/themis/kernel/page/ITMSPage;)V", "Lcom/taobao/themis/kernel/page/ITMSPage;", "getPage", "()Lcom/taobao/themis/kernel/page/ITMSPage;", "<init>", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class MTOPPrefetchPageExtension implements IMTOPPrefetchPageExtension {

    @NotNull
    public final ITMSPage page;

    public MTOPPrefetchPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IMTOPPrefetchPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IMTOPPrefetchPageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage page) {
        IMTOPPrefetchExtension iMTOPPrefetchExtension;
        Intrinsics.checkNotNullParameter(page, "page");
        IMTOPPrefetchPageExtension.DefaultImpls.onRegister(this, page);
        String id = page.getPageParams().getPageModel().getId();
        if (id == null) {
            return;
        }
        TMSUniAppUtils tMSUniAppUtils = TMSUniAppUtils.INSTANCE;
        String url = page.getInstance().getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "page.getInstance().url");
        TMSUniAppUtils.UniAppBaseInfo uniAppUrl = tMSUniAppUtils.parseUniAppUrl(url);
        if (uniAppUrl == null || Intrinsics.areEqual(uniAppUrl.getPageId(), id) || (iMTOPPrefetchExtension = (IMTOPPrefetchExtension) page.getInstance().getExtension(IMTOPPrefetchExtension.class)) == null) {
            return;
        }
        iMTOPPrefetchExtension.prefetch(page);
    }
}

package com.taobao.themis.kernel.extension.instance;

import android.widget.Toast;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PreRenderPoolExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class PreRenderPoolExtension implements IPreRenderPoolExtension {

    @NotNull
    public final TMSInstance instance;

    @NotNull
    public final CopyOnWriteArrayList<ITMSPage> mSubPagePreRenderStartPool;

    @NotNull
    public final CopyOnWriteArrayList<ITMSPage> mSubPagePreRenderSuccessPool;

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onRegister(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    public PreRenderPoolExtension(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.instance = instance;
        this.mSubPagePreRenderStartPool = new CopyOnWriteArrayList<>();
        this.mSubPagePreRenderSuccessPool = new CopyOnWriteArrayList<>();
    }

    @Override // com.taobao.themis.kernel.extension.instance.IPreRenderPoolExtension
    public boolean startSubPagePreRender(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (!canIPreRenderSubPage()) {
            return false;
        }
        this.mSubPagePreRenderStartPool.add(page);
        return true;
    }

    @Override // com.taobao.themis.kernel.extension.instance.IPreRenderPoolExtension
    public void subPagePreRenderSuccess(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.mSubPagePreRenderStartPool.remove(page);
        this.mSubPagePreRenderSuccessPool.add(page);
    }

    @Override // com.taobao.themis.kernel.extension.instance.IPreRenderPoolExtension
    @Nullable
    public ITMSPage getAndRemovePreRenderSubPage(@NotNull String pageUrl) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        for (ITMSPage iTMSPage : this.mSubPagePreRenderStartPool) {
            if (TMSUrlUtils.compareUrl(pageUrl, iTMSPage.getPageUrl())) {
                this.mSubPagePreRenderStartPool.remove(iTMSPage);
                iTMSPage.destroy();
            }
        }
        for (ITMSPage iTMSPage2 : this.mSubPagePreRenderSuccessPool) {
            if (TMSUrlUtils.compareUrl(pageUrl, iTMSPage2.getPageUrl())) {
                this.mSubPagePreRenderSuccessPool.remove(iTMSPage2);
                if (CommonExtKt.isDebugMode()) {
                    Toast.makeText(this.instance.getActivity(), "子页命中预渲染", 0).show();
                }
                return iTMSPage2;
            }
        }
        return null;
    }

    @Override // com.taobao.themis.kernel.extension.instance.IPreRenderPoolExtension
    public boolean canIPreRenderSubPage() {
        return this.mSubPagePreRenderStartPool.size() == 0 && this.mSubPagePreRenderSuccessPool.size() == 0;
    }

    public void clearPreRenderSubPage() {
        Iterator<ITMSPage> it = this.mSubPagePreRenderStartPool.iterator();
        while (it.hasNext()) {
            it.next().destroy();
        }
        this.mSubPagePreRenderStartPool.clear();
        Iterator<ITMSPage> it2 = this.mSubPagePreRenderSuccessPool.iterator();
        while (it2.hasNext()) {
            it2.next().destroy();
        }
        this.mSubPagePreRenderSuccessPool.clear();
    }

    @Override // com.taobao.themis.kernel.extension.instance.IExtension
    public void onUnRegister() {
        clearPreRenderSubPage();
    }
}

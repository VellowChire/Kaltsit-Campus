package com.taobao.themis.uniapp.launch;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.ContainerModel;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.extension.page.IMainDocumentExtension;
import com.taobao.themis.kernel.extension.page.tab.ITabPageExtension;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.launcher.step.TMSBasePageStep;
import com.taobao.themis.kernel.metaInfo.manifest.TabBar;
import com.taobao.themis.kernel.metaInfo.manifest.TabBarItem;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.uniapp.solution.extension.page.MainDocumentExtension;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSUniPageStep.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m86443d2 = {"Lcom/taobao/themis/uniapp/launch/TMSUniPageStep;", "Lcom/taobao/themis/kernel/launcher/step/TMSBasePageStep;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "launcher", "Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;", "(Lcom/taobao/themis/kernel/TMSInstance;Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;)V", "generateHomePage", "Lcom/taobao/themis/kernel/page/ITMSPage;", "getName", "", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSUniPageStep extends TMSBasePageStep {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSUniPageStep(@NotNull TMSInstance instance, @NotNull TMSBaseLauncher launcher) {
        super(instance, launcher);
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    @NotNull
    public String getName() {
        return "TMSUniPageStep";
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBasePageStep
    @Nullable
    public ITMSPage generateHomePage() {
        String pageId;
        ITMSPage iTMSPageCreatePageById;
        IMainDocumentExtension iMainDocumentExtension;
        TabBar tabBar;
        List<TabBarItem> items;
        TabBar tabBar2;
        IMainDocumentExtension iMainDocumentExtension2;
        TMSUniAppUtils tMSUniAppUtils = TMSUniAppUtils.INSTANCE;
        String url = this.mInstance.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "mInstance.url");
        TMSUniAppUtils.UniAppBaseInfo uniAppUrl = tMSUniAppUtils.parseUniAppUrl(url);
        if (uniAppUrl == null || (pageId = uniAppUrl.getPageId()) == null) {
            return null;
        }
        String encodedQuery = TMSUrlUtils.parseUrl(this.mInstance.getUrl()).getEncodedQuery();
        TMSInstance mInstance = this.mInstance;
        Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
        PageModel pageModelFromPages = TMSInstanceExtKt.getPageModelFromPages(mInstance, pageId);
        if (pageModelFromPages == null) {
            return null;
        }
        String strCompleteQueries$default = TMSUniAppUtils.completeQueries$default(pageModelFromPages.getUrl(), encodedQuery, null, null, 12, null);
        TMSInstance mInstance2 = this.mInstance;
        Intrinsics.checkNotNullExpressionValue(mInstance2, "mInstance");
        TabBarItem tabItemFromTabBar = TMSInstanceExtKt.getTabItemFromTabBar(mInstance2, pageId);
        MainDocumentExtension mainDocumentExtension = (MainDocumentExtension) getLauncher().getData(MainDocumentExtension.class);
        if (tabItemFromTabBar != null) {
            ITMSPageFactory pageFactory = this.mInstance.getPageFactory();
            Intrinsics.checkNotNullExpressionValue(pageFactory, "mInstance.pageFactory");
            JSONObject jSONObject = new JSONObject();
            Boolean bool = Boolean.TRUE;
            jSONObject.put("isHomePage", bool);
            jSONObject.put("isVirtualTabPage", bool);
            Unit unit = Unit.INSTANCE;
            iTMSPageCreatePageById = ITMSPageFactory.DefaultImpls.createPageByUrl$default(pageFactory, "", null, jSONObject, null, 8, null);
            ITabPageExtension iTabPageExtension = (ITabPageExtension) iTMSPageCreatePageById.getExtension(ITabPageExtension.class);
            if (iTabPageExtension == null) {
                return null;
            }
            if (mainDocumentExtension != null) {
                if (!TMSConfigUtils.enableFixUniAppDocumentNotHit() && (iMainDocumentExtension2 = (IMainDocumentExtension) iTMSPageCreatePageById.getExtension(IMainDocumentExtension.class)) != null) {
                    iTMSPageCreatePageById.unregisterExtension(iMainDocumentExtension2);
                }
                iTMSPageCreatePageById.registerExtension(mainDocumentExtension);
            }
            ContainerModel containerModel = iTMSPageCreatePageById.getInstance().getContainerModel();
            if (containerModel != null && (tabBar2 = containerModel.getTabBar()) != null) {
                iTabPageExtension.init(tabBar2);
            }
            ContainerModel containerModel2 = iTMSPageCreatePageById.getInstance().getContainerModel();
            int i = 0;
            if (containerModel2 != null && (tabBar = containerModel2.getTabBar()) != null && (items = tabBar.getItems()) != null) {
                Iterator<TabBarItem> it = items.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                        break;
                    }
                    if (Intrinsics.areEqual(it.next().getPageId(), pageId)) {
                        break;
                    }
                    i++;
                }
            }
            ITabPageExtension.DefaultImpls.switchTo$default(iTabPageExtension, i, null, 2, null);
        } else {
            ITMSPageFactory pageFactory2 = this.mInstance.getPageFactory();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("isHomePage", Boolean.TRUE);
            Unit unit2 = Unit.INSTANCE;
            iTMSPageCreatePageById = pageFactory2.createPageById(pageId, null, strCompleteQueries$default, jSONObject2);
            if (iTMSPageCreatePageById == null) {
                return null;
            }
        }
        if (mainDocumentExtension != null) {
            if (!TMSConfigUtils.enableFixUniAppDocumentNotHit() && (iMainDocumentExtension = (IMainDocumentExtension) iTMSPageCreatePageById.getExtension(IMainDocumentExtension.class)) != null) {
                iTMSPageCreatePageById.unregisterExtension(iMainDocumentExtension);
            }
            iTMSPageCreatePageById.registerExtension(mainDocumentExtension);
        }
        this.mInstance.getPageManager().pushPage(iTMSPageCreatePageById);
        return iTMSPageCreatePageById;
    }
}

package com.taobao.themis.uniapp.solution;

import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.container.app.page.TabPageExtension;
import com.taobao.themis.container.app.page.swiper.SwiperPageExtension;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.Window;
import com.taobao.themis.kernel.extension.page.DefaultFirstPageExtension;
import com.taobao.themis.kernel.extension.page.InputPageExtension;
import com.taobao.themis.kernel.extension.page.OrientationPageExtension;
import com.taobao.themis.kernel.extension.page.swiper.ISwiperPageExtension;
import com.taobao.themis.kernel.extension.page.tab.ITabPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.TMSBasePageFactory;
import com.taobao.themis.kernel.page.lifecycle.OrientationLifeCycleListener;
import com.taobao.themis.kernel.page.lifecycle.TitleBarLifeCycleListener;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.uniapp.solution.extension.page.MTOPPrefetchPageExtension;
import com.taobao.themis.uniapp.solution.extension.page.MainDocumentExtension;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSUniAppPageFactory.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J.\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0014J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0014J\u0010\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0014¨\u0006\u0013"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/TMSUniAppPageFactory;", "Lcom/taobao/themis/kernel/page/TMSBasePageFactory;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "createPageByUrl", "Lcom/taobao/themis/kernel/page/ITMSPage;", "url", "", AtomString.ATOM_EXT_window, "Lcom/taobao/themis/kernel/container/Window;", "extraPrams", "Lcom/alibaba/fastjson/JSONObject;", "renderer", "initLifeCycleListener", "", UTDataCollectorNodeColumn.PAGE, "initRenderStateListener", "registerExtension", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSUniAppPageFactory extends TMSBasePageFactory {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSUniAppPageFactory(@NotNull TMSInstance instance) {
        super(instance);
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // com.taobao.themis.kernel.page.TMSBasePageFactory, com.taobao.themis.kernel.page.ITMSPageFactory
    @NotNull
    public ITMSPage createPageByUrl(@NotNull String url, @Nullable Window window, @Nullable JSONObject extraPrams, @Nullable String renderer) {
        TMSUniAppPageFactory tMSUniAppPageFactory;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(url, "url");
        Window targetPageWindow = TMSInstanceExtKt.getTargetPageWindow(getInstance(), null, window);
        PageModel pageModel = new PageModel(null, url, null, renderer, false, targetPageWindow, null, false, null, null, null, null, false, 8149, null);
        TMSInstance tMSBasePageFactory = getInstance();
        PageModel pageModelCopy = pageModel.copy((8157 & 1) != 0 ? pageModel.f71323id : null, (8157 & 2) != 0 ? pageModel.url : url, (8157 & 4) != 0 ? pageModel.version : null, (8157 & 8) != 0 ? pageModel.renderer : null, (8157 & 16) != 0 ? pageModel.external : false, (8157 & 32) != 0 ? pageModel.window : targetPageWindow, (8157 & 64) != 0 ? pageModel.queryPass : null, (8157 & 128) != 0 ? pageModel.autofocus : false, (8157 & 256) != 0 ? pageModel.pageType : null, (8157 & 512) != 0 ? pageModel.children : null, (8157 & 1024) != 0 ? pageModel.groupConfig : null, (8157 & 2048) != 0 ? pageModel.fallbackStrategy : null, (8157 & 4096) != 0 ? pageModel.enableFallback : false);
        if (extraPrams == null) {
            jSONObject = new JSONObject();
            tMSUniAppPageFactory = this;
        } else {
            tMSUniAppPageFactory = this;
            jSONObject = extraPrams;
        }
        return tMSUniAppPageFactory.createPage(tMSBasePageFactory, pageModelCopy, jSONObject);
    }

    @Override // com.taobao.themis.kernel.page.TMSBasePageFactory
    public void registerExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.registerExtension(new MainDocumentExtension());
        if (page.getPageParams().isVirtualTabPage()) {
            page.registerExtension(new TabPageExtension(page));
            page.registerExtension(new OrientationPageExtension(page));
        } else if (page.getPageParams().getPageModel().isSwiperModel()) {
            page.registerExtension(new DefaultFirstPageExtension(page));
            page.registerExtension(new SwiperPageExtension(page));
        } else {
            super.registerExtension(page);
            page.registerExtension(new MTOPPrefetchPageExtension(page));
        }
    }

    @Override // com.taobao.themis.kernel.page.TMSBasePageFactory
    public void initLifeCycleListener(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        if (page.getPageParams().isHeaderPage()) {
            return;
        }
        if (page.getExtension(ITabPageExtension.class) != null) {
            page.addLifeCycleListener(new OrientationLifeCycleListener());
        } else if (page.getExtension(ISwiperPageExtension.class) != null) {
            page.addLifeCycleListener(new OrientationLifeCycleListener());
            page.addLifeCycleListener(new TitleBarLifeCycleListener());
        } else {
            super.initLifeCycleListener(page);
        }
    }

    @Override // com.taobao.themis.kernel.page.TMSBasePageFactory
    public void initRenderStateListener(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        super.initRenderStateListener(page);
        if (page.getPageParams().getPageModel().getAutofocus()) {
            page.addRenderListener(new ITMSPage.RenderListener() { // from class: com.taobao.themis.uniapp.solution.TMSUniAppPageFactory.initRenderStateListener.1
                @Override // com.taobao.themis.kernel.page.ITMSPage.RenderListener
                public void onRenderReady(@NotNull ITMSPage page2) {
                    Intrinsics.checkNotNullParameter(page2, "page");
                }

                @Override // com.taobao.themis.kernel.page.ITMSPage.RenderListener
                public void onRenderSuccess(@NotNull ITMSPage page2) {
                    Intrinsics.checkNotNullParameter(page2, "page");
                    InputPageExtension inputPageExtension = (InputPageExtension) page2.getExtension(InputPageExtension.class);
                    if (inputPageExtension == null) {
                        return;
                    }
                    inputPageExtension.requestFocus();
                }
            });
            page.addLifeCycleListener(new ITMSPage.LifeCycleListener() { // from class: com.taobao.themis.uniapp.solution.TMSUniAppPageFactory.initRenderStateListener.2
                @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
                public void onResume(@NotNull ITMSPage iTMSPage) {
                    ITMSPage.LifeCycleListener.DefaultImpls.onResume(this, iTMSPage);
                }

                @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
                public void onStart(@NotNull ITMSPage iTMSPage) {
                    ITMSPage.LifeCycleListener.DefaultImpls.onStart(this, iTMSPage);
                }

                @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
                public void onStop(@NotNull ITMSPage iTMSPage) {
                    ITMSPage.LifeCycleListener.DefaultImpls.onStop(this, iTMSPage);
                }

                @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
                public void onViewAppear(@NotNull ITMSPage iTMSPage) {
                    ITMSPage.LifeCycleListener.DefaultImpls.onViewAppear(this, iTMSPage);
                }

                @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
                public void onViewDisappear(@NotNull ITMSPage iTMSPage) {
                    ITMSPage.LifeCycleListener.DefaultImpls.onViewDisappear(this, iTMSPage);
                }

                @Override // com.taobao.themis.kernel.page.ITMSPage.LifeCycleListener
                public void onPause(@NotNull ITMSPage page2) {
                    Intrinsics.checkNotNullParameter(page2, "page");
                    InputPageExtension inputPageExtension = (InputPageExtension) page2.getExtension(InputPageExtension.class);
                    if (inputPageExtension == null) {
                        return;
                    }
                    inputPageExtension.clearFocus();
                }
            });
        }
    }
}

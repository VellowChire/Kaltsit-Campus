package com.taobao.themis.kernel.page;

import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.ability.TMSAbilityManager;
import com.taobao.themis.kernel.ability.TMSJSAPIHandler;
import com.taobao.themis.kernel.ability.TMSMegaEventManager;
import com.taobao.themis.kernel.adapter.IPageLifecycleAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.entity.TMSPageParams;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.extension.page.ITMSErrorMessagePageExtension;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLoggerKt;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.TMSPage;
import com.taobao.themis.kernel.runtime.TMSRenderListener;
import com.taobao.themis.kernel.runtime.TMSRenderOptions;
import com.taobao.themis.kernel.runtime.TMSRenderProtocol;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.JSONExt;
import com.taobao.themis.kernel.utils.TMSAssertUtils;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSPage.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSPage implements ITMSPage {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    public static final AtomicInteger sId = new AtomicInteger(0);

    @Nullable
    public final JSONObject extraParams;

    @NotNull
    public final CopyOnWriteArraySet<IPageExtension> mExtensions;

    @NotNull
    public final TMSInstance mInstance;
    public TMSJSAPIHandler mJSAPIHandler;

    @NotNull
    public final CopyOnWriteArraySet<ITMSPage.LifeCycleListener> mLifeCycleListeners;

    @Nullable
    public PageContext mPageContext;

    @NotNull
    public final String mPageId;

    @NotNull
    public final TMSPageParams mPageParams;

    @NotNull
    public final PageStatus mPageStatus;
    public TMSRenderProtocol mRender;

    @NotNull
    public final CopyOnWriteArrayList<ITMSPage.RenderListener> mRenderListeners;

    @NotNull
    public final RenderStatus mRenderStatus;

    @NotNull
    public final String mUrl;

    @NotNull
    public final PageModel pageModel;

    @NotNull
    public final TMSPage$renderListener$1 renderListener;

    /* JADX INFO: compiled from: TMSPage.kt */
    public enum RenderStatusEnum {
        INIT,
        RENDER_READY,
        RENDER_SUCCESS,
        RENDER_ERROR
    }

    /* JADX WARN: Type inference failed for: r6v5, types: [com.taobao.themis.kernel.page.TMSPage$renderListener$1] */
    public TMSPage(@NotNull TMSInstance mInstance, @NotNull PageModel pageModel, @Nullable JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(mInstance, "mInstance");
        Intrinsics.checkNotNullParameter(pageModel, "pageModel");
        this.mInstance = mInstance;
        this.pageModel = pageModel;
        this.extraParams = jSONObject;
        String id = pageModel.getId();
        this.mPageId = id == null ? Intrinsics.stringPlus("page_", Integer.valueOf(sId.incrementAndGet())) : id;
        String url = pageModel.getUrl();
        url = url == null ? "" : url;
        this.mUrl = url;
        this.mPageParams = new TMSPageParams(pageModel, jSONObject == null ? new JSONObject() : jSONObject);
        this.mRenderListeners = new CopyOnWriteArrayList<>();
        this.mLifeCycleListeners = new CopyOnWriteArraySet<>();
        this.mRenderStatus = new RenderStatus();
        this.mPageStatus = new PageStatus();
        this.mExtensions = new CopyOnWriteArraySet<>();
        String logTraceId = TMSRemoteLoggerKt.getLogTraceId(mInstance);
        String logTraceId2 = TMSRemoteLoggerKt.getLogTraceId(this);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("url", url);
        jSONObject2.put("pageModel", JSON.parse(JSON.toJSONString(pageModel)));
        jSONObject2.put("extraParams", jSONObject);
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Page", "ON_PAGE_INIT", logTraceId, logTraceId2, jSONObject2);
        IPageLifecycleAdapter iPageLifecycleAdapter = (IPageLifecycleAdapter) TMSAdapterManager.get(IPageLifecycleAdapter.class);
        if (iPageLifecycleAdapter != null) {
            iPageLifecycleAdapter.onCreate(this);
        }
        this.renderListener = new TMSRenderListener() { // from class: com.taobao.themis.kernel.page.TMSPage$renderListener$1
            @Override // com.taobao.themis.kernel.runtime.TMSRenderListener
            public void onRenderReady() {
                this.this$0.mRenderStatus.set(TMSPage.RenderStatusEnum.RENDER_READY);
                Iterator it = this.this$0.mRenderListeners.iterator();
                while (it.hasNext()) {
                    ((ITMSPage.RenderListener) it.next()).onRenderReady(this.this$0);
                }
                this.this$0.mInstance.getLaunchMonitorData().addPoint("firstPageRenderFinish");
                ProcedureManagerProxy.PROXY.getLauncherProcedure().stage("TMS_finishLoad", SystemClock.uptimeMillis());
                String logTraceId3 = TMSRemoteLoggerKt.getLogTraceId(this.this$0.mInstance);
                String logTraceId4 = TMSRemoteLoggerKt.getLogTraceId(this.this$0);
                JSONObject jSONObject3 = new JSONObject();
                TMSPage tMSPage = this.this$0;
                jSONObject3.put("pageIndex", Integer.valueOf(tMSPage.mInstance.getPageManager().getPageIndex(tMSPage)));
                Unit unit2 = Unit.INSTANCE;
                TMSRemoteLogger.m78617i("Themis/Page", "ON_PAGE_RENDER_READY", logTraceId3, logTraceId4, jSONObject3);
            }

            @Override // com.taobao.themis.kernel.runtime.TMSRenderListener
            public void onRenderSuccess() {
                ProcedureManagerProxy.PROXY.getLauncherProcedure().stage("TMS_firstFrame", SystemClock.uptimeMillis());
                String logTraceId3 = TMSRemoteLoggerKt.getLogTraceId(this.this$0.mInstance);
                String logTraceId4 = TMSRemoteLoggerKt.getLogTraceId(this.this$0);
                JSONObject jSONObject3 = new JSONObject();
                CopyOnWriteArraySet copyOnWriteArraySet = this.this$0.mExtensions;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArraySet, 10));
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IPageExtension) it.next()).getClass().getSimpleName());
                }
                jSONObject3.put("extensions", arrayList);
                Unit unit2 = Unit.INSTANCE;
                TMSRemoteLogger.m78617i("Themis/Page", "ON_PAGE_RENDER_SUCCESS", logTraceId3, logTraceId4, jSONObject3);
                this.this$0.mRenderStatus.set(TMSPage.RenderStatusEnum.RENDER_SUCCESS);
                Iterator it2 = this.this$0.mRenderListeners.iterator();
                while (it2.hasNext()) {
                    ((ITMSPage.RenderListener) it2.next()).onRenderSuccess(this.this$0);
                }
            }

            @Override // com.taobao.themis.kernel.runtime.TMSRenderListener
            public void onRenderError(@Nullable String str, @Nullable String str2) {
                IPageContainer mPageContainer;
                ITMSErrorMessagePageExtension iTMSErrorMessagePageExtension;
                IPageContainer mPageContainer2;
                this.this$0.mRenderStatus.set(TMSPage.RenderStatusEnum.RENDER_ERROR);
                if (PageExtKt.isHomePage(this.this$0)) {
                    if (TMSConfigUtils.enableShowErrorWidget() && (iTMSErrorMessagePageExtension = (ITMSErrorMessagePageExtension) this.this$0.getExtension(ITMSErrorMessagePageExtension.class)) != null && iTMSErrorMessagePageExtension.isHitSnapshot()) {
                        PageContext pageContext = this.this$0.getPageContext();
                        Unit unit2 = null;
                        if (pageContext != null && (mPageContainer2 = pageContext.getMPageContainer()) != null) {
                            mPageContainer2.showErrorWidget(new TMSError(str, str2, ""));
                            unit2 = Unit.INSTANCE;
                        }
                        if (unit2 == null) {
                            this.this$0.mInstance.showErrorView(new TMSError(str, str2, ""));
                        }
                    } else if (!TMSConfigUtils.enableShowError()) {
                        this.this$0.mInstance.showErrorView(new TMSError(str, str2, ""));
                    } else if (this.this$0.getInstance().getContainerType() == TMSContainerType.EMBEDDED && this.this$0.getInstance().getSolutionType() != TMSSolutionType.UNIAPP && !TMSConfigUtils.enableSupportEmbedPageErrorV2()) {
                        this.this$0.mInstance.showErrorView(new TMSError(str, str2, ""));
                    } else {
                        TMSError tMSError = new TMSError(str, str2, "");
                        PageContext pageContext2 = this.this$0.getPageContext();
                        if (pageContext2 != null && (mPageContainer = pageContext2.getMPageContainer()) != null) {
                            mPageContainer.showErrorView(tMSError);
                        }
                        this.this$0.mInstance.renderError(tMSError);
                    }
                }
                String logTraceId3 = TMSRemoteLoggerKt.getLogTraceId(this.this$0.mInstance);
                String logTraceId4 = TMSRemoteLoggerKt.getLogTraceId(this.this$0);
                String str3 = str == null ? "" : str;
                String str4 = str2 == null ? "" : str2;
                JSONObject jSONObject3 = new JSONObject();
                CopyOnWriteArraySet copyOnWriteArraySet = this.this$0.mExtensions;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArraySet, 10));
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    arrayList.add(((IPageExtension) it.next()).getClass().getSimpleName());
                }
                jSONObject3.put("extensions", arrayList);
                Unit unit3 = Unit.INSTANCE;
                TMSRemoteLogger.criticalError("Themis/Page", "ON_PAGE_RENDER_ERROR", logTraceId3, logTraceId4, str3, str4, jSONObject3);
            }
        };
    }

    public final TMSRenderProtocol createRender() {
        return this.mInstance.getRenderFactory().createRender(this, this.renderListener);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    @NotNull
    public TMSInstance getInstance() {
        return this.mInstance;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    @NotNull
    public TMSPageParams getPageParams() {
        return this.mPageParams;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    @NotNull
    public String getPageUrl() {
        return this.mUrl;
    }

    public void init() {
        this.mRender = createRender();
        this.mJSAPIHandler = new TMSJSAPIHandler(this);
    }

    @Override // com.taobao.themis.kernel.Node
    @NotNull
    public String getToken() {
        return this.mPageId;
    }

    public void onNodeExit() {
        TMSAbilityManager.getInstance().onNodeExit(this);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void bindContext(@NotNull PageContext pageContext) {
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        TMSLogger.m78602d("TMSBasePage", "bindContext");
        this.mPageContext = pageContext;
        IPageContainer pageContainer = pageContext.getMPageContainer();
        if (pageContainer != null) {
            pageContainer.attachPage(this);
        }
        Iterator<IPageExtension> it = this.mExtensions.iterator();
        while (it.hasNext()) {
            it.next().onBindContext();
        }
        if (TMSConfigUtils.enableInjectBuiltinVariable() && PageExtKt.getPageProperties(this).isPreRender()) {
            TMSRenderProtocol tMSRenderProtocol = this.mRender;
            TMSRenderProtocol tMSRenderProtocol2 = null;
            if (tMSRenderProtocol == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRender");
                tMSRenderProtocol = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(tMSRenderProtocol.getRenderType(), TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX);
            TMSRenderProtocol tMSRenderProtocol3 = this.mRender;
            if (tMSRenderProtocol3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRender");
            } else {
                tMSRenderProtocol2 = tMSRenderProtocol3;
            }
            PageExtKt.updatePageContextVariable(this, zAreEqual, tMSRenderProtocol2);
        }
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    @Nullable
    public PageContext getPageContext() {
        return this.mPageContext;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    @Nullable
    public View getView() {
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        return tMSRenderProtocol.getView();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void render() {
        TMSLogger.m78606i("TMSBasePage", "trigger render");
        if (TMSConfigUtils.INSTANCE.enableFixAsyncWeexRenderStatusError() && Intrinsics.areEqual(getRenderType(), TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX) && Intrinsics.areEqual(this.mInstance.getStartParams().getExtraData().getString("tms_weex_async_create"), "true")) {
            TMSLogger.m78606i("TMSBasePage", "do not handle reentry");
        } else if (TMSConfigUtils.enableFixRenderStatusError()) {
            if (this.mRenderStatus.get().compareTo(RenderStatusEnum.RENDER_READY) > 0) {
                TMSLogger.m78603e("TMSBasePage", "render in error status");
                return;
            }
        } else if (this.mRenderStatus.get().compareTo(RenderStatusEnum.INIT) > 0) {
            TMSLogger.m78603e("TMSBasePage", "render in error status");
            return;
        }
        TMSAssertUtils tMSAssertUtils = TMSAssertUtils.INSTANCE;
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.render();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void reload(@Nullable TMSRenderOptions tMSRenderOptions) {
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.reload(tMSRenderOptions);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    @NotNull
    public String getRenderType() {
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        return tMSRenderProtocol.getRenderType();
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void addRenderListener(@NotNull ITMSPage.RenderListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mRenderStatus.get() == RenderStatusEnum.RENDER_SUCCESS) {
            listener.onRenderSuccess(this);
        } else {
            this.mRenderListeners.add(listener);
        }
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void addLifeCycleListener(@NotNull ITMSPage.LifeCycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mLifeCycleListeners.add(listener);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void removeLifeCycleListener(@NotNull ITMSPage.LifeCycleListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mLifeCycleListeners.remove(listener);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    @Deprecated(message = "use sendEventToRender")
    public void sendEventToRenderOld(@NotNull String event, @Nullable JSON json) {
        Intrinsics.checkNotNullParameter(event, "event");
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.fireEventOld(event, json);
        TMSMegaEventManager.fireEvent(event, json);
        TMSRemoteLogger.m78617i("Themis/JSBridge/NativeEvent", "ON_NEVENT_FIRE", TMSRemoteLoggerKt.getLogTraceId(this), TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this)), JSONExt.buildJSONObject(new Pair("name", event), new Pair("params", json)));
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void onStart() {
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.onStart();
        this.mPageStatus.set(ITMSPage.PageStatusEnum.ON_START);
        IPageLifecycleAdapter iPageLifecycleAdapter = (IPageLifecycleAdapter) TMSAdapterManager.get(IPageLifecycleAdapter.class);
        if (iPageLifecycleAdapter != null) {
            iPageLifecycleAdapter.onStart(this);
        }
        Iterator<ITMSPage.LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onStart(this);
        }
        String logTraceId = TMSRemoteLoggerKt.getLogTraceId(this);
        String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", (Object) "onStart");
        CopyOnWriteArraySet<ITMSPage.LifeCycleListener> copyOnWriteArraySet = this.mLifeCycleListeners;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArraySet, 10));
        Iterator<T> it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ITMSPage.LifeCycleListener) it2.next()).getClass().getName());
        }
        jSONObject.put("listeners", (Object) arrayList);
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", logTraceId, strGenerateSubTraceId, jSONObject);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void onResume() {
        this.mPageStatus.set(ITMSPage.PageStatusEnum.ON_RESUME);
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.onResume();
        IPageLifecycleAdapter iPageLifecycleAdapter = (IPageLifecycleAdapter) TMSAdapterManager.get(IPageLifecycleAdapter.class);
        if (iPageLifecycleAdapter != null) {
            iPageLifecycleAdapter.onResume(this);
        }
        Iterator<ITMSPage.LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onResume(this);
        }
        String logTraceId = TMSRemoteLoggerKt.getLogTraceId(this);
        String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", (Object) "onResume");
        CopyOnWriteArraySet<ITMSPage.LifeCycleListener> copyOnWriteArraySet = this.mLifeCycleListeners;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArraySet, 10));
        Iterator<T> it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ITMSPage.LifeCycleListener) it2.next()).getClass().getName());
        }
        jSONObject.put("listeners", (Object) arrayList);
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", logTraceId, strGenerateSubTraceId, jSONObject);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void onPause() {
        this.mPageStatus.set(ITMSPage.PageStatusEnum.ON_PAUSE);
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.onPause();
        IPageLifecycleAdapter iPageLifecycleAdapter = (IPageLifecycleAdapter) TMSAdapterManager.get(IPageLifecycleAdapter.class);
        if (iPageLifecycleAdapter != null) {
            iPageLifecycleAdapter.onPause(this);
        }
        Iterator<ITMSPage.LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onPause(this);
        }
        String logTraceId = TMSRemoteLoggerKt.getLogTraceId(this);
        String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", (Object) MessageID.onPause);
        CopyOnWriteArraySet<ITMSPage.LifeCycleListener> copyOnWriteArraySet = this.mLifeCycleListeners;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArraySet, 10));
        Iterator<T> it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ITMSPage.LifeCycleListener) it2.next()).getClass().getName());
        }
        jSONObject.put("listeners", (Object) arrayList);
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", logTraceId, strGenerateSubTraceId, jSONObject);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void onStop() {
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.onStop();
        this.mPageStatus.set(ITMSPage.PageStatusEnum.ON_STOP);
        IPageLifecycleAdapter iPageLifecycleAdapter = (IPageLifecycleAdapter) TMSAdapterManager.get(IPageLifecycleAdapter.class);
        if (iPageLifecycleAdapter != null) {
            iPageLifecycleAdapter.onStop(this);
        }
        Iterator<ITMSPage.LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onStop(this);
        }
        String logTraceId = TMSRemoteLoggerKt.getLogTraceId(this);
        String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", (Object) MessageID.onStop);
        CopyOnWriteArraySet<ITMSPage.LifeCycleListener> copyOnWriteArraySet = this.mLifeCycleListeners;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArraySet, 10));
        Iterator<T> it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ITMSPage.LifeCycleListener) it2.next()).getClass().getName());
        }
        jSONObject.put("listeners", (Object) arrayList);
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", logTraceId, strGenerateSubTraceId, jSONObject);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.onActivityResult(i, i2, intent);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void destroy() {
        TMSLogger.m78606i("TMSBasePage", "pageId: " + this.mPageId + " destroy");
        TMSJSAPIHandler tMSJSAPIHandler = this.mJSAPIHandler;
        TMSRenderProtocol tMSRenderProtocol = null;
        if (tMSJSAPIHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mJSAPIHandler");
            tMSJSAPIHandler = null;
        }
        tMSJSAPIHandler.terminal();
        onNodeExit();
        this.mPageStatus.set(ITMSPage.PageStatusEnum.DESTROYED);
        IPageLifecycleAdapter iPageLifecycleAdapter = (IPageLifecycleAdapter) TMSAdapterManager.get(IPageLifecycleAdapter.class);
        if (iPageLifecycleAdapter != null) {
            iPageLifecycleAdapter.onDestroy(this);
        }
        this.mLifeCycleListeners.clear();
        for (IPageExtension item : this.mExtensions) {
            Intrinsics.checkNotNullExpressionValue(item, "item");
            unregisterExtension(item);
        }
        PageContext pageContext = this.mPageContext;
        if (pageContext != null) {
            pageContext.getTitleBar();
        }
        TMSRenderProtocol tMSRenderProtocol2 = this.mRender;
        if (tMSRenderProtocol2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
        } else {
            tMSRenderProtocol = tMSRenderProtocol2;
        }
        tMSRenderProtocol.destroy();
        TMSRemoteLogger.m78617i("Themis/Page", "ON_PAGE_DESTROY", TMSRemoteLoggerKt.getLogTraceId(this.mInstance), TMSRemoteLoggerKt.getLogTraceId(this), new JSONObject());
    }

    /* JADX INFO: compiled from: TMSPage.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void registerExtension(@NotNull IPageExtension extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        extension.onRegister(this);
        this.mExtensions.add(extension);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void unregisterExtension(@NotNull IPageExtension extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        extension.onUnRegister();
        this.mExtensions.remove(extension);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    @Nullable
    public <T> T getExtension(@NotNull Class<T> clz) {
        Intrinsics.checkNotNullParameter(clz, "clz");
        T t = null;
        for (T t2 : this.mExtensions) {
            if (clz.isInstance((IPageExtension) t2)) {
                t = t2;
            }
        }
        return t;
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void onViewAppear() {
        this.mPageStatus.set(ITMSPage.PageStatusEnum.ON_VIEW_APPEAR);
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.onViewAppear();
        Iterator<ITMSPage.LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onViewAppear(this);
        }
        String logTraceId = TMSRemoteLoggerKt.getLogTraceId(this);
        String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", (Object) "onViewAppear");
        CopyOnWriteArraySet<ITMSPage.LifeCycleListener> copyOnWriteArraySet = this.mLifeCycleListeners;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArraySet, 10));
        Iterator<T> it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ITMSPage.LifeCycleListener) it2.next()).getClass().getName());
        }
        jSONObject.put("listeners", (Object) arrayList);
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", logTraceId, strGenerateSubTraceId, jSONObject);
    }

    @Override // com.taobao.themis.kernel.page.ITMSPage
    public void onViewDisappear() {
        this.mPageStatus.set(ITMSPage.PageStatusEnum.ON_VIEW_DISAPPEAR);
        TMSRenderProtocol tMSRenderProtocol = this.mRender;
        if (tMSRenderProtocol == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRender");
            tMSRenderProtocol = null;
        }
        tMSRenderProtocol.onViewDisappear();
        Iterator<ITMSPage.LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onViewDisappear(this);
        }
        String logTraceId = TMSRemoteLoggerKt.getLogTraceId(this);
        String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", (Object) "onViewDisappear");
        CopyOnWriteArraySet<ITMSPage.LifeCycleListener> copyOnWriteArraySet = this.mLifeCycleListeners;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArraySet, 10));
        Iterator<T> it2 = copyOnWriteArraySet.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ITMSPage.LifeCycleListener) it2.next()).getClass().getName());
        }
        jSONObject.put("listeners", (Object) arrayList);
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", logTraceId, strGenerateSubTraceId, jSONObject);
    }

    /* JADX INFO: compiled from: TMSPage.kt */
    public static final class RenderStatus {

        @NotNull
        public RenderStatusEnum mStatus = RenderStatusEnum.INIT;
        public final ReentrantReadWriteLock.ReadLock readLock;

        @NotNull
        public final ReentrantReadWriteLock rwLock;
        public final ReentrantReadWriteLock.WriteLock writeLock;

        public RenderStatus() {
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.rwLock = reentrantReadWriteLock;
            this.readLock = reentrantReadWriteLock.readLock();
            this.writeLock = reentrantReadWriteLock.writeLock();
        }

        @NotNull
        public final RenderStatusEnum get() {
            this.readLock.lock();
            try {
                return this.mStatus;
            } finally {
                this.readLock.unlock();
            }
        }

        public final void set(@NotNull RenderStatusEnum status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.writeLock.lock();
            try {
                this.mStatus = status;
            } finally {
                this.writeLock.unlock();
            }
        }
    }

    /* JADX INFO: compiled from: TMSPage.kt */
    public static final class PageStatus {

        @NotNull
        public ITMSPage.PageStatusEnum mStatus = ITMSPage.PageStatusEnum.INIT;
        public final ReentrantReadWriteLock.ReadLock readLock;

        @NotNull
        public final ReentrantReadWriteLock rwLock;
        public final ReentrantReadWriteLock.WriteLock writeLock;

        public PageStatus() {
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.rwLock = reentrantReadWriteLock;
            this.readLock = reentrantReadWriteLock.readLock();
            this.writeLock = reentrantReadWriteLock.writeLock();
        }

        public final void set(@NotNull ITMSPage.PageStatusEnum status) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.writeLock.lock();
            try {
                this.mStatus = status;
            } finally {
                this.writeLock.unlock();
            }
        }
    }
}

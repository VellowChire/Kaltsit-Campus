package com.taobao.themis.web.runtime;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.taobao.windvane.export.network.PrefetchInfo;
import android.taobao.windvane.export.script.FSPAlgorithmScript;
import android.taobao.windvane.export.webview.AbstractWebViewPageModel;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.jsbridge.APMUtils;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.anythink.core.common.res.C5094d;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.themis.external.embed.WebStartParams;
import com.taobao.themis.kernel.TMSBackPressedType;
import com.taobao.themis.kernel.TMSContainerType;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.entity.InstanceStartParams;
import com.taobao.themis.kernel.extension.controller.ICustomDataExtension;
import com.taobao.themis.kernel.extension.instance.IAFCCodeLaunchExtension;
import com.taobao.themis.kernel.extension.page.DefaultScreenShotPageExtension;
import com.taobao.themis.kernel.extension.page.IMainDocumentExtension;
import com.taobao.themis.kernel.extension.page.IPageClosePageExtension;
import com.taobao.themis.kernel.extension.page.ITMSFirstPageExtension;
import com.taobao.themis.kernel.extension.page.rum.IRUMPageExtension;
import com.taobao.themis.kernel.extension.page.rum.TMSRumTarget;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLoggerKt;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.monitor.IPerformanceMonitor;
import com.taobao.themis.kernel.monitor.IRumPerformanceMonitor;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.preload.UniAppDocumentLoadInfo;
import com.taobao.themis.kernel.runtime.TMSBaseRender;
import com.taobao.themis.kernel.runtime.TMSRenderListener;
import com.taobao.themis.kernel.runtime.TMSRenderOptions;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.ExperimentGroupDetail;
import com.taobao.themis.kernel.utils.JSONExt;
import com.taobao.themis.kernel.utils.TMSABTestUtils;
import com.taobao.themis.kernel.utils.TMSCommonInjectJS;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import com.taobao.themis.web.cache.CachePageExtension;
import com.taobao.themis.web.external.WebGestureListener;
import com.taobao.themis.web.navigation.ALabelHookJS;
import java.util.Iterator;
import kotlin.Pair;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public class TMSWebRender extends TMSBaseRender {
    public boolean mPauseWebViewOnStop;
    public String mRenderUrl;
    public WVUCWebView mWebView;

    public TMSWebRender(@NonNull final ITMSPage iTMSPage, @NonNull TMSRenderListener tMSRenderListener) {
        int i;
        TMSInstance tMSInstance;
        super(iTMSPage, tMSRenderListener);
        this.mPauseWebViewOnStop = false;
        Activity activity = this.mInstance.getActivity();
        if (activity == null) {
            return;
        }
        iTMSPage.registerExtension(new WebPageExtension(iTMSPage));
        iTMSPage.registerExtension(new CachePageExtension());
        iTMSPage.registerExtension(new DefaultScreenShotPageExtension(iTMSPage));
        IWebAdapter iWebAdapter = (IWebAdapter) TMSAdapterManager.get(IWebAdapter.class);
        if (iWebAdapter != null) {
            iWebAdapter.registerPlugins();
        }
        this.mRenderUrl = iTMSPage.getPageUrl();
        IPageClosePageExtension iPageClosePageExtension = (IPageClosePageExtension) iTMSPage.getExtension(IPageClosePageExtension.class);
        if (iPageClosePageExtension != null) {
            iPageClosePageExtension.addPageCloseInterceptor(new IPageClosePageExtension.PageCloseInterceptor() { // from class: com.taobao.themis.web.runtime.TMSWebRender.1
                @Override // com.taobao.themis.kernel.extension.page.IPageClosePageExtension.PageCloseInterceptor
                public int getPriority() {
                    return 9;
                }

                @Override // com.taobao.themis.kernel.extension.page.IPageClosePageExtension.PageCloseInterceptor
                public boolean onClose(@NotNull ITMSPage iTMSPage2, @NonNull TMSBackPressedType tMSBackPressedType) {
                    WVUCWebView wVUCWebView = TMSWebRender.this.mWebView;
                    boolean z = false;
                    if (wVUCWebView == null) {
                        return false;
                    }
                    String url = wVUCWebView.getUrl();
                    if (!TextUtils.isEmpty(url)) {
                        try {
                            Uri url2 = TMSUrlUtils.parseUrl(url);
                            if (url2 != null) {
                                if ("true".equals(url2.getQueryParameter("disallowback"))) {
                                    return false;
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                    boolean zBack = wVUCWebView.back();
                    String url3 = wVUCWebView.getUrl();
                    if (zBack && !TextUtils.equals(url3, C5094d.f16966a)) {
                        z = true;
                    }
                    TMSLogger.m78603e("Themis/WebRenderer", "interceptBack ret=" + z + ", currentUrl=" + url3);
                    return z;
                }
            });
        }
        String str = this.mRenderUrl;
        if (!TMSConfigUtils.enableSpecifyWebViewCore() || TextUtils.isEmpty(str)) {
            i = 3;
        } else {
            if (str.contains("webview_strategy=system")) {
                TMSLogger.m78606i("Themis/WebRenderer", "use system core, reason: query param");
                i = 2;
            } else {
                i = 3;
            }
            if (i == 3 && TMSConfigUtils.useSystemWebView(str)) {
                IPerformanceMonitor performanceMonitor = this.mInstance.getPerformanceMonitor();
                ExperimentGroupDetail experimentGroupDetail = TMSABTestUtils.getExperimentGroupDetail(activity, "systemWebViewABV2");
                if (experimentGroupDetail.getIsExperimentGroup()) {
                    int i2 = (WVCore.getInstance().isUCSupport() || !SystemWebViewUtils.systemWebViewNewer(activity)) ? i : 2;
                    TMSLogger.m78606i("Themis/WebRenderer", "use system core, reason: config, isU4=" + (i2 == 3));
                    i = i2;
                } else {
                    TMSLogger.m78606i("Themis/WebRenderer", "don't use system core, reason: not enabled");
                }
                performanceMonitor.onProperty("systemWebViewABV2", experimentGroupDetail.getGroupName());
            }
        }
        WVUCWebView.Builder realUrl = new WVUCWebView.Builder().setCoreType(i).setContext(activity).setEnablePreCreate(true).setEnablePrerender(true).setEnableAsyncJSAPIChannel(TMSConfigUtils.enableAsyncJSAPI()).setRealUrl(this.mRenderUrl);
        if (this.mInstance.getContainerType() == TMSContainerType.EMBEDDED || TMSConfigUtils.enableFixScrollConflict()) {
            realUrl.setTouchEventHandler(new WVUCWebView.TouchEventHandler() { // from class: com.taobao.themis.web.runtime.TMSWebRender.2
                /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
                /* JADX WARN: Removed duplicated region for block: B:25:0x0076  */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
                @Override // android.taobao.windvane.extra.uc.WVUCWebView.TouchEventHandler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Boolean coreOverScrollBy(int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, boolean z) {
                    if (iTMSPage.getExtension(IWebPageExtension.class) != null) {
                        ((IWebPageExtension) iTMSPage.getExtension(IWebPageExtension.class)).getGestureEventListener();
                        WebGestureListener gestureListener = ((IWebPageExtension) iTMSPage.getExtension(IWebPageExtension.class)).getGestureListener();
                        if (gestureListener != null) {
                            gestureListener.overScrollBy(i3, i4, i5, i6, i7, i8, i9, i10, z);
                            return null;
                        }
                    }
                    if (TMSWebRender.this.mWebView != null && TMSWebRender.this.mWebView.getParent() != null) {
                        if (!TMSConfigUtils.enableFixDefaultWebGesture()) {
                            TMSWebRender.this.mWebView.getParent().requestDisallowInterceptTouchEvent(false);
                        } else if (i4 != 0) {
                            if (i6 != 0 || i4 > 0) {
                                if (i4 > 0) {
                                    if (i6 >= i8) {
                                    }
                                }
                                if (i3 != 0) {
                                }
                            }
                            TMSWebRender.this.mWebView.getParent().requestDisallowInterceptTouchEvent(false);
                            if (i3 != 0) {
                            }
                        } else if (i3 != 0) {
                            if (i5 != 0 || i3 > 0) {
                                if (i3 > 0) {
                                    if (i5 >= i7) {
                                    }
                                }
                            }
                            TMSWebRender.this.mWebView.getParent().requestDisallowInterceptTouchEvent(false);
                        }
                    }
                    return super.coreOverScrollBy(i3, i4, i5, i6, i7, i8, i9, i10, z);
                }

                @Override // android.taobao.windvane.extra.uc.WVUCWebView.TouchEventHandler
                public Boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
                    if (iTMSPage.getExtension(IWebPageExtension.class) != null) {
                        ((IWebPageExtension) iTMSPage.getExtension(IWebPageExtension.class)).getGestureEventListener();
                        WebGestureListener gestureListener = ((IWebPageExtension) iTMSPage.getExtension(IWebPageExtension.class)).getGestureListener();
                        if (gestureListener != null) {
                            gestureListener.dispatchTouchEvent(motionEvent);
                            return null;
                        }
                    }
                    if (motionEvent.getAction() == 0 && TMSWebRender.this.mWebView != null && TMSWebRender.this.mWebView.getParent() != null) {
                        TMSWebRender.this.mWebView.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    return super.coreDispatchTouchEvent(motionEvent);
                }
            });
        }
        reportRumData(realUrl);
        if (TMSConfigUtils.enableSetParentIdToWebView()) {
            realUrl.setPid(TMSRemoteLoggerKt.getLogTraceId(iTMSPage));
        }
        WVUCWebView wVUCWebViewBuild = realUrl.build();
        this.mWebView = wVUCWebViewBuild;
        wVUCWebViewBuild.getWebViewContext().setThemis(true);
        if (iTMSPage.getExtension(IWebPageExtension.class) != null) {
            ((IWebPageExtension) iTMSPage.getExtension(IWebPageExtension.class)).attachWebView(this.mWebView);
        }
        this.mWebView.putExternalContext("themis_page", iTMSPage);
        ICustomDataExtension iCustomDataExtension = (ICustomDataExtension) iTMSPage.getInstance().getExtension(ICustomDataExtension.class);
        if (iCustomDataExtension != null) {
            this.mWebView.putExternalContext("themis_data_extension", iCustomDataExtension);
        }
        String str2 = this.mWebView.getUserAgentString() + TextNode.PADDING_TEXT + TMSInstanceExtKt.getThemisUserAgent(this.mInstance);
        this.mWebView.setUserAgentString(iWebAdapter != null ? iWebAdapter.getUserAgent(str2) : str2);
        if (TMSConfigUtils.enableEmbedWebTransparent() && (tMSInstance = this.mInstance) != null && TMSInstanceExtKt.embedBgTransparent(tMSInstance)) {
            this.mWebView.setBackgroundColor(0);
        } else {
            Integer pageBgColor = PageExtKt.getPageBgColor(this.mPage);
            if (pageBgColor != null) {
                this.mWebView.setBackgroundColor(pageBgColor.intValue());
            }
        }
        IRUMPageExtension iRUMPageExtension = (IRUMPageExtension) iTMSPage.getExtension(IRUMPageExtension.class);
        if (this.mWebView.getCurrentViewCoreType() == 3) {
            TMSLogger.m78603e("Themis/WebRenderer", "use u4 core");
            if (iRUMPageExtension != null) {
                iRUMPageExtension.addProperty("kernelType", "UC", TMSRumTarget.CONTAINER);
            }
        } else {
            TMSLogger.m78603e("Themis/WebRenderer", "use system core");
            if (iRUMPageExtension != null) {
                iRUMPageExtension.addProperty("kernelType", "System", TMSRumTarget.CONTAINER);
            }
        }
        this.mPauseWebViewOnStop = TMSCommonUtils.isPadOrFold(activity);
        TMSLogger.m78603e("Themis/WebRenderer", "pauseWebViewOnStop=" + this.mPauseWebViewOnStop);
        this.mInstance.getPerformanceMonitor().onProperty("wvWriteChunkAsyncAB", TMSABTestUtils.getWriteChunkAsyncAB(this.mInstance.getActivity()).getGroupName());
    }

    public final void reportRumData(WVUCWebView.Builder builder) {
        final IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(this.mPage.getInstance());
        builder.setWebViewPageModel(new AbstractWebViewPageModel() { // from class: com.taobao.themis.web.runtime.TMSWebRender.3
            @Override // android.taobao.windvane.export.webview.AbstractWebViewPageModel, android.taobao.windvane.export.webview.IWebViewPageModel
            public void onStage(String str, long j) {
                super.onStage(str, j);
                IRumPerformanceMonitor iRumPerformanceMonitor = iRumPerformanceMonitorRumPerformanceMonitor;
                if (iRumPerformanceMonitor != null) {
                    iRumPerformanceMonitor.addPoint(str, j);
                }
            }

            @Override // android.taobao.windvane.export.webview.AbstractWebViewPageModel, android.taobao.windvane.export.webview.IWebViewPageModel
            public void onProperty(String str, Object obj) {
                super.onProperty(str, obj);
                IRumPerformanceMonitor iRumPerformanceMonitor = iRumPerformanceMonitorRumPerformanceMonitor;
                if (iRumPerformanceMonitor != null) {
                    iRumPerformanceMonitor.addPoint(str, obj.toString());
                }
            }
        });
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void render() {
        Activity activity;
        Intent intent;
        if (TMSConfigUtils.enableRecheckH5Url() && this.mInstance.getExtension(IAFCCodeLaunchExtension.class) != null && (activity = this.mInstance.getActivity()) != null && (intent = activity.getIntent()) != null) {
            String dataString = intent.getDataString();
            if (!TextUtils.isEmpty(dataString) && !TextUtils.equals(dataString, this.mRenderUrl)) {
                TMSLogger.m78603e("极简链路", "use latest url " + dataString);
                ProcedureManagerProxy.PROXY.getLauncherProcedure().addProperty("tms_afc_redirect", Boolean.TRUE);
                ProcedureManagerProxy.PROXY.getLauncherProcedure().addProperty("tms_afc_redirect_time", Long.valueOf(TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(System.currentTimeMillis())));
                this.mInstance.setUrl(dataString);
                this.mRenderUrl = dataString;
            }
        }
        TMSRenderOptions tMSRenderOptions = new TMSRenderOptions();
        tMSRenderOptions.url = this.mRenderUrl;
        render(tMSRenderOptions, this.mRenderListener);
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void reload(TMSRenderOptions tMSRenderOptions) {
        TMSInstance tMSInstance;
        if (tMSRenderOptions == null) {
            tMSRenderOptions = new TMSRenderOptions();
            tMSRenderOptions.url = this.mRenderUrl;
        }
        if (TMSConfigUtils.enableFixBgColor() && (!TMSConfigUtils.enableEmbedWebTransparent() || (tMSInstance = this.mInstance) == null || !TMSInstanceExtKt.embedBgTransparent(tMSInstance))) {
            try {
                String urlParamByKey = TMSUrlUtils.getUrlParamByKey(tMSRenderOptions.url, InstanceStartParams.KEY_PAGE_BG_COLOR, true);
                if (!TextUtils.isEmpty(urlParamByKey)) {
                    this.mWebView.setBackgroundColor(Color.parseColor(urlParamByKey));
                }
            } catch (Throwable th) {
                TMSLogger.m78605e("Themis/WebRenderer", th);
            }
        }
        render(tMSRenderOptions, this.mRenderListener);
    }

    public void render(TMSRenderOptions tMSRenderOptions, final TMSRenderListener tMSRenderListener) {
        if (tMSRenderOptions == null) {
            TMSLogger.m78603e("Themis/WebRenderer", "renderOptions is null");
            return;
        }
        if (TextUtils.isEmpty(tMSRenderOptions.url)) {
            TMSLogger.m78603e("Themis/WebRenderer", "fail to render because of empty url");
            return;
        }
        if (this.mWebView == null) {
            TMSLogger.m78603e("Themis/WebRenderer", "fail to render because of null webView.");
            return;
        }
        final TMSInstance tMSInstance = this.mInstance;
        if (tMSInstance == null) {
            TMSLogger.m78603e("Themis/WebRenderer", "fail to render because of null TMSInstance.");
            return;
        }
        try {
            WebStartParams webStartEmbedParams = TMSWebUtils.getWebStartEmbedParams(tMSInstance);
            if (webStartEmbedParams != null && webStartEmbedParams.getInitData() != null && TMSConfigUtils.enableAddInitData()) {
                this.mWebView.addJavascriptInterface(new WebViewInitDataInterface(webStartEmbedParams.getInitData()), "__inject_data__");
            }
        } catch (Exception unused) {
        }
        final Activity activity = tMSInstance.getActivity();
        if (activity == null) {
            TMSLogger.m78603e("Themis/WebRenderer", "failed to loadUrl because of null activity.");
            return;
        }
        injectJSBeforeLoadUrl(activity);
        if (this.mWebView.getWebViewContext().isClientPrerender()) {
            TMSLogger.m78603e("Themis/WebRenderer", "fail to render because of prerender success.");
            this.mWebView.getWebViewContext().setRealUrl(tMSRenderOptions.url);
            return;
        }
        final IMainDocumentExtension iMainDocumentExtension = (IMainDocumentExtension) this.mPage.getExtension(IMainDocumentExtension.class);
        final String str = tMSRenderOptions.url;
        if (iMainDocumentExtension != null && iMainDocumentExtension.hasRequested()) {
            TMSRemoteLogger.m78617i("Themis/Page", "ON_BIND_MAINDOCUMENT_EXTENSION", TMSRemoteLoggerKt.getLogTraceId(this.mInstance), TMSRemoteLoggerKt.getLogTraceId(this.mPage), new JSONObject());
            iMainDocumentExtension.getDocumentLoadInfoAsync(new IMainDocumentExtension.MainDocumentListener() { // from class: com.taobao.themis.web.runtime.TMSWebRender.4
                @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension.MainDocumentListener
                public void onDocumentLoadInfo(@NonNull final UniAppDocumentLoadInfo uniAppDocumentLoadInfo) {
                    CommonExtKt.runInMainThread(new Runnable() { // from class: com.taobao.themis.web.runtime.TMSWebRender.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (TMSWebRender.this.mWebView != null && !TMSWebRender.this.mWebView.isDestroied()) {
                                TMSRemoteLogger.m78617i("Themis/Page", "ON_FINISH_MAINDOCUMENT_EXTENSION", TMSRemoteLoggerKt.getLogTraceId(TMSWebRender.this.mInstance), TMSRemoteLoggerKt.getLogTraceId(TMSWebRender.this.mPage), new JSONObject());
                                Integer streamLoadId = uniAppDocumentLoadInfo.getStreamLoadId();
                                if (streamLoadId != null) {
                                    TMSWebRender.this.mWebView.setPrefetchInfo(new PrefetchInfo(str, streamLoadId.intValue()));
                                }
                                C209754 c209754 = C209754.this;
                                TMSWebRender.this.doRender(activity, tMSInstance, str, tMSRenderListener);
                                return;
                            }
                            iMainDocumentExtension.invalid();
                        }
                    });
                }
            });
        } else {
            doRender(activity, tMSInstance, str, tMSRenderListener);
        }
    }

    public final void doRender(Activity activity, TMSInstance tMSInstance, String str, TMSRenderListener tMSRenderListener) {
        this.mWebView.setWebViewClient(new TMSWebViewClient(activity, tMSRenderListener, this.mPage, this.mWebView.getPrefetchInfo()));
        IWebAdapter iWebAdapter = (IWebAdapter) TMSAdapterManager.get(IWebAdapter.class);
        if (iWebAdapter != null) {
            this.mWebView.setWebChromeClient(iWebAdapter.getWebChromeClient(this.mPage));
        }
        TMSLogger.m78603e("Themis/WebRenderer", "loadUrl " + str);
        if (tMSRenderListener != null) {
            tMSRenderListener.onRenderReady();
        }
        if (TMSConfigUtils.enableSkipAPMReport()) {
            ITMSFirstPageExtension iTMSFirstPageExtension = (ITMSFirstPageExtension) this.mPage.getExtension(ITMSFirstPageExtension.class);
            boolean zIsFirstPage = iTMSFirstPageExtension != null ? iTMSFirstPageExtension.isFirstPage() : false;
            if (TMSSolutionType.UNIAPP == tMSInstance.getSolutionType() && !zIsFirstPage && !this.mPage.getPageParams().isPushPage()) {
                APMUtils.setEnableReportApm(this.mWebView, false);
            }
        }
        String strGenerateBusinessId = PageExtKt.generateBusinessId(this.mPage);
        String megaNamespace = PageExtKt.getMegaNamespace(this.mPage);
        this.mWebView.getWebViewContext().setCustomMegaBizId(strGenerateBusinessId);
        this.mWebView.getWebViewContext().setCustomMegaNamespace(megaNamespace);
        if (this.mInstance.getSolutionType() == TMSSolutionType.MINIGAME && !TextUtils.isEmpty(megaNamespace) && !TextUtils.isEmpty(strGenerateBusinessId)) {
            this.mWebView.setAbilityHubAdapter(new AbilityHubAdapter(new AbilityEnv(strGenerateBusinessId, megaNamespace).withContext(this.mInstance.getActivity())));
        }
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(tMSInstance);
        if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
            iRumPerformanceMonitorRumPerformanceMonitor.addPoint("engineInitEnd");
        }
        this.mWebView.loadUrl(str);
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    @NonNull
    public View getView() {
        return this.mWebView;
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void fireEventOld(String str, JSON json) {
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView != null) {
            wVUCWebView.fireEvent(str, json == null ? "{}" : json.toJSONString());
        }
        WVUCWebView wVUCWebView2 = this.mWebView;
        if (wVUCWebView2 == null) {
            return;
        }
        if (json == null) {
            json = new JSONObject();
        }
        wVUCWebView2.evaluateJavascript(TMSCommonInjectJS.generateFireEventJsOld(str, json));
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void execJSToRender(String str, String str2) {
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView == null || wVUCWebView.isDestroied()) {
            return;
        }
        this.mWebView.evaluateJavascript(str, null);
    }

    @Override // com.taobao.themis.kernel.runtime.TMSRenderProtocol
    @NonNull
    public String getRenderType() {
        return "WEB";
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView != null) {
            wVUCWebView.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onResume() {
        super.onResume();
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView != null) {
            wVUCWebView.onResume();
        }
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", TMSRemoteLoggerKt.getLogTraceId(this.mPage), TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this.mPage)), JSONExt.buildJSONObject(new Pair("name", "WebView.onResume")));
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onPause() {
        super.onPause();
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView == null || this.mPauseWebViewOnStop) {
            return;
        }
        wVUCWebView.onPause();
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", TMSRemoteLoggerKt.getLogTraceId(this.mPage), TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this.mPage)), JSONExt.buildJSONObject(new Pair("name", "WebView.onPause")));
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onStop() {
        super.onStop();
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView == null || !this.mPauseWebViewOnStop) {
            return;
        }
        wVUCWebView.onPause();
        TMSRemoteLogger.m78617i("Themis/Page", "LIFECYCLE", TMSRemoteLoggerKt.getLogTraceId(this.mPage), TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this.mPage)), JSONExt.buildJSONObject(new Pair("name", "WebView.onPause")));
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onViewAppear() {
        super.onViewAppear();
        onResume();
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void onViewDisappear() {
        super.onViewDisappear();
        onPause();
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void destroy() {
        super.destroy();
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView != null) {
            try {
                ViewParent parent = wVUCWebView.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(this.mWebView);
                }
                this.mWebView.destroy();
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.mWebView = null;
        }
    }

    @Override // com.taobao.themis.kernel.runtime.TMSBaseRender, com.taobao.themis.kernel.runtime.TMSRenderProtocol
    public void updateEnv(String str, Object obj) {
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView != null) {
            wVUCWebView.evaluateJavascript("document.documentElement.style.setProperty('" + str + "', '" + obj + "');", null);
        }
    }

    public final void injectJSBeforeLoadUrl(Activity activity) {
        String fSPAlgorithmScript = FSPAlgorithmScript.getFSPAlgorithmScript();
        if (!TextUtils.isEmpty(fSPAlgorithmScript)) {
            injectOrEvaluateJS(fSPAlgorithmScript);
        }
        injectOrEvaluateJS(TMSCommonInjectJS.getTitleBarPosInjectJS(this.mPage));
        if (TMSConfigUtils.enableInjectBuiltinVariable()) {
            injectOrEvaluateJS(PageExtKt.getInjectEarlyScript(this.mPage, false));
        }
        IWebPageExtension iWebPageExtension = (IWebPageExtension) this.mPage.getExtension(IWebPageExtension.class);
        if (iWebPageExtension != null) {
            Iterator<String> it = iWebPageExtension.consumeInjectJS().iterator();
            while (it.hasNext()) {
                injectOrEvaluateJS(it.next());
            }
        }
        ExperimentGroupDetail hookALabelAB = ALabelHookJS.getHookALabelAB(activity);
        if (hookALabelAB.getIsExperimentGroup()) {
            injectOrEvaluateJS(ALabelHookJS.getALabelHookJS());
        }
        TMSLogger.m78603e("Themis/WebRenderer", "hookALabelAB group: " + hookALabelAB.getGroupName());
    }

    public void injectOrEvaluateJS(String str) {
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView != null) {
            try {
                if (wVUCWebView.getWebViewContext().isClientPrerender()) {
                    this.mWebView.evaluateJavascript(str, null);
                } else {
                    this.mWebView.injectJsEarly(str);
                }
            } catch (Exception unused) {
                TMSLogger.m78603e("Themis/WebRenderer", "injectOrEvaluateJS error");
            }
        }
    }
}

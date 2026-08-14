package com.taobao.themis.uniapp.solution;

import android.net.Uri;
import android.util.Base64;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.actions.SearchIntents;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSError;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.extension.page.IMainDocumentExtension;
import com.taobao.themis.kernel.launcher.ITMSLaunchListener;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.launcher.step.ConcurrentStepGroup;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifestManager;
import com.taobao.themis.kernel.metaInfo.manifest.request.ManifestRequestClient;
import com.taobao.themis.kernel.metaInfo.manifest.storage.AppManifestDao;
import com.taobao.themis.kernel.monitor.IRumPerformanceMonitor;
import com.taobao.themis.kernel.preload.UniAppDocumentLoadInfo;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.uniapp.solution.TMSResourceStepGroup;
import com.taobao.themis.uniapp.solution.extension.page.MainDocumentExtension;
import com.taobao.themis.uniapp.solution.prefetch.ManifestPrefetchClient;
import com.taobao.themis.uniapp.solution.prefetch.UniAppPrefetchPool;
import com.taobao.themis.utils.TMSCommonUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSResourceStepGroup.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0012H\u0014J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u000eH\u0016J\u001c\u0010\u0016\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/TMSResourceStepGroup;", "Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "launcher", "Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;", "mListener", "Lcom/taobao/themis/kernel/launcher/ITMSLaunchListener;", "(Lcom/taobao/themis/kernel/TMSInstance;Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;Lcom/taobao/themis/kernel/launcher/ITMSLaunchListener;)V", ApiConstants.ApiField.BASE_INFO, "Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", "mainDocumentStep", "Lcom/taobao/themis/uniapp/solution/TMSResourceStepGroup$MainDocumentConcurrentStep;", "manifestStep", "Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup$ConcurrentStep;", "getName", "", "onAfterExecute", "", "onBeforeExecute", "onStepFinish", "step", "requestWhenManifestNotValid", "manifestPrefetchClient", "Lcom/taobao/themis/uniapp/solution/prefetch/ManifestPrefetchClient;", "mainDocumentPrefetchClient", "Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;", "MainDocumentConcurrentStep", "ManifestASyncConcurrentStep", "ManifestSyncConcurrentStep", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSResourceStepGroup extends ConcurrentStepGroup {

    @Nullable
    public TMSUniAppUtils.UniAppBaseInfo baseInfo;

    @NotNull
    public final ITMSLaunchListener mListener;

    @Nullable
    public MainDocumentConcurrentStep mainDocumentStep;

    @Nullable
    public ConcurrentStepGroup.ConcurrentStep manifestStep;

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    public void onAfterExecute() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSResourceStepGroup(@NotNull TMSInstance instance, @NotNull TMSBaseLauncher launcher, @NotNull ITMSLaunchListener mListener) {
        super(instance, launcher);
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.mListener = mListener;
    }

    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    @NotNull
    public String getName() {
        return "TMSResourceStepGroup";
    }

    @Override // com.taobao.themis.kernel.launcher.step.ConcurrentStepGroup
    public void onStepFinish(@NotNull ConcurrentStepGroup.ConcurrentStep step) {
        TMSMetaInfoWrapper metaInfo;
        String renderer;
        MainDocumentConcurrentStep mainDocumentConcurrentStep;
        Intrinsics.checkNotNullParameter(step, "step");
        if (!(step instanceof ManifestSyncConcurrentStep) || (metaInfo = this.mInstance.getMetaInfo()) == null) {
            return;
        }
        TMSUniAppUtils tMSUniAppUtils = TMSUniAppUtils.INSTANCE;
        AppManifest.Page firstLoadPage = tMSUniAppUtils.getFirstLoadPage(this.baseInfo, metaInfo);
        if (firstLoadPage != null && (renderer = firstLoadPage.getRenderer()) != null && (mainDocumentConcurrentStep = this.mainDocumentStep) != null) {
            mainDocumentConcurrentStep.setRenderer(renderer);
        }
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo = this.baseInfo;
        Intrinsics.checkNotNull(uniAppBaseInfo);
        if (uniAppBaseInfo.getIsExternal()) {
            if (firstLoadPage != null) {
                TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo2 = this.baseInfo;
                Intrinsics.checkNotNull(uniAppBaseInfo2);
                Uri uri = Uri.parse(uniAppBaseInfo2.getOriginUrl());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(baseInfo!!.originUrl)");
                Uri uri2 = Uri.parse(firstLoadPage.getUrl());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(pageInfo.url)");
                if (tMSUniAppUtils.equal(uri, uri2)) {
                    return;
                }
            }
            if (TMSConfigUtils.enableDowngradeUniAppWhenMainfestHasError()) {
                onError(TMSError.Manifest.URL_NOT_MATCH);
                return;
            }
            MainDocumentConcurrentStep mainDocumentConcurrentStep2 = this.mainDocumentStep;
            if (mainDocumentConcurrentStep2 == null) {
                return;
            }
            MainDocumentConcurrentStep.invalid$default(mainDocumentConcurrentStep2, null, null, 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0228  */
    @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onBeforeExecute() {
        AppManifest appManifest;
        MainDocumentExtension mainDocumentExtension;
        ManifestPrefetchClient manifestPrefetchClient;
        Unit unit;
        boolean z;
        MainDocumentExtension mainDocumentExtension2;
        Unit unit2;
        getInstance().getLaunchMonitorData().addPoint("manifestStepStart");
        TMSUniAppUtils tMSUniAppUtils = TMSUniAppUtils.INSTANCE;
        String url = this.mInstance.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "mInstance.url");
        this.baseInfo = tMSUniAppUtils.parseUniAppUrl(url);
        String str = this.mModuleName;
        String str2 = this.mParentTraceId;
        String str3 = this.mLogTraceId;
        JSONObject jSONObject = new JSONObject();
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo = this.baseInfo;
        jSONObject.put("originUrl", uniAppBaseInfo == null ? null : uniAppBaseInfo.getOriginUrl());
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo2 = this.baseInfo;
        jSONObject.put("baseUrl", uniAppBaseInfo2 == null ? null : uniAppBaseInfo2.getBaseUrl());
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo3 = this.baseInfo;
        jSONObject.put("uniAppId", uniAppBaseInfo3 == null ? null : uniAppBaseInfo3.getUniAppId());
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo4 = this.baseInfo;
        jSONObject.put("pageId", uniAppBaseInfo4 == null ? null : uniAppBaseInfo4.getPageId());
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo5 = this.baseInfo;
        jSONObject.put("manifestUrl", uniAppBaseInfo5 == null ? null : uniAppBaseInfo5.getManifestUrl());
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo6 = this.baseInfo;
        jSONObject.put(SearchIntents.EXTRA_QUERY, uniAppBaseInfo6 == null ? null : uniAppBaseInfo6.getQuery());
        Unit unit3 = Unit.INSTANCE;
        TMSRemoteLogger.m78617i(str, "ON_INIT", str2, str3, jSONObject);
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo7 = this.baseInfo;
        Intrinsics.checkNotNull(uniAppBaseInfo7);
        String str4 = uniAppBaseInfo7.getRapidMode() ? "rapid" : "default";
        getInstance().getLaunchMonitorData().addExtra("uniappMode", str4);
        getInstance().getPerformanceMonitor().onProperty("uniappMode", str4);
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo8 = this.baseInfo;
        if (uniAppBaseInfo8 != null) {
            Intrinsics.checkNotNull(uniAppBaseInfo8);
            if (uniAppBaseInfo8.getUniAppId() != null) {
                getInstance().getPerformanceMonitor().onStage("manifestLoadStart");
                getInstance().getPerformanceMonitor().onStage("manifestCacheReadStart");
                UniAppPrefetchPool uniAppPrefetchPool = UniAppPrefetchPool.INSTANCE;
                TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo9 = this.baseInfo;
                Intrinsics.checkNotNull(uniAppBaseInfo9);
                String originUrl = uniAppBaseInfo9.getOriginUrl();
                Intrinsics.checkNotNull(originUrl);
                ManifestPrefetchClient manifestPrefetchClientConsumeManifestPrefetch = uniAppPrefetchPool.consumeManifestPrefetch(originUrl);
                AppManifestDao appManifestDaoLoadLocalManifest = AppManifestManager.INSTANCE.loadLocalManifest(this.baseInfo);
                if (manifestPrefetchClientConsumeManifestPrefetch != null && appManifestDaoLoadLocalManifest != null) {
                    String mLogTraceId = this.mLogTraceId;
                    Intrinsics.checkNotNullExpressionValue(mLogTraceId, "mLogTraceId");
                    TMSRemoteLogger.m78617i("Themis/AppInfo", "HIT_MANIFEST_PREFETCH", mLogTraceId, TMSRemoteLogger.generateSubTraceId(mLogTraceId), new JSONObject());
                }
                TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo10 = this.baseInfo;
                Intrinsics.checkNotNull(uniAppBaseInfo10);
                String originUrl2 = uniAppBaseInfo10.getOriginUrl();
                Intrinsics.checkNotNull(originUrl2);
                MainDocumentExtension mainDocumentExtensionConsumeMainDocumentPrefetchV2 = uniAppPrefetchPool.consumeMainDocumentPrefetchV2(originUrl2);
                getInstance().getPerformanceMonitor().onStage("manifestCacheReadEnd");
                getInstance().getLaunchMonitorData().addPoint("manifestCacheReadEnd");
                if (appManifestDaoLoadLocalManifest == null || (appManifest = appManifestDaoLoadLocalManifest.getAppManifest()) == null) {
                    mainDocumentExtension2 = mainDocumentExtensionConsumeMainDocumentPrefetchV2;
                    manifestPrefetchClient = manifestPrefetchClientConsumeManifestPrefetch;
                    z = false;
                    unit2 = null;
                } else {
                    TMSMetaInfoWrapper tMSMetaInfoWrapper = new TMSMetaInfoWrapper(appManifest, this.baseInfo);
                    AppManifest.Page firstLoadPage = tMSUniAppUtils.getFirstLoadPage(this.baseInfo, tMSMetaInfoWrapper);
                    if (firstLoadPage == null) {
                        mainDocumentExtension = mainDocumentExtensionConsumeMainDocumentPrefetchV2;
                        manifestPrefetchClient = manifestPrefetchClientConsumeManifestPrefetch;
                        unit = null;
                        z = false;
                    } else {
                        TMSLogger.m78606i(getName(), "get valid local manifest cache");
                        TMSInstance mInstance = this.mInstance;
                        Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
                        TMSResourceStepGroupKt.onGetAppManifest$default(this, true, mInstance, tMSMetaInfoWrapper, false, 8, null);
                        AppManifest manifest = tMSMetaInfoWrapper.getManifest();
                        if ((manifest == null || !manifest.getPreset()) && !TMSConfigUtils.INSTANCE.disableAsyncManifestRequest()) {
                            TMSLogger.m78606i(getName(), "check manifest update async");
                            TMSInstance mInstance2 = this.mInstance;
                            Intrinsics.checkNotNullExpressionValue(mInstance2, "mInstance");
                            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo11 = this.baseInfo;
                            Intrinsics.checkNotNull(uniAppBaseInfo11);
                            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo12 = this.baseInfo;
                            Intrinsics.checkNotNull(uniAppBaseInfo12);
                            String manifestUrl = uniAppBaseInfo12.getManifestUrl();
                            Intrinsics.checkNotNull(manifestUrl);
                            TMSBaseLauncher launcher = getLauncher();
                            Intrinsics.checkNotNullExpressionValue(launcher, "launcher");
                            ManifestASyncConcurrentStep manifestASyncConcurrentStep = new ManifestASyncConcurrentStep(mInstance2, uniAppBaseInfo11, manifestUrl, launcher, this);
                            this.manifestStep = manifestASyncConcurrentStep;
                            Intrinsics.checkNotNull(manifestASyncConcurrentStep);
                            manifestASyncConcurrentStep.execute();
                        } else {
                            TMSLogger.m78606i(getName(), "skip update manifest async");
                        }
                        if (mainDocumentExtensionConsumeMainDocumentPrefetchV2 == null) {
                            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo13 = this.baseInfo;
                            UniAppDocumentLoadInfo uniAppDocumentLoadInfoConsumeMainDocumentPrefetch = uniAppPrefetchPool.consumeMainDocumentPrefetch(uniAppBaseInfo13 == null ? null : uniAppBaseInfo13.getOriginUrl());
                            if (uniAppDocumentLoadInfoConsumeMainDocumentPrefetch != null) {
                                TMSLogger.m78602d(getName(), "get valid prefetchInfo");
                                TMSBaseLauncher launcher2 = getLauncher();
                                MainDocumentExtension mainDocumentExtension3 = new MainDocumentExtension();
                                mainDocumentExtension3.setDocumentLoadInfo(uniAppDocumentLoadInfoConsumeMainDocumentPrefetch);
                                launcher2.setData(MainDocumentExtension.class, mainDocumentExtension3);
                                String str5 = this.mModuleName;
                                String str6 = this.mParentTraceId;
                                String str7 = this.mLogTraceId;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("prefetchId", uniAppDocumentLoadInfoConsumeMainDocumentPrefetch.getStreamLoadId());
                                TMSRemoteLogger.m78617i(str5, "ON_GET_MAIN_DOCUMENT_PREFETCH", str6, str7, jSONObject2);
                                mainDocumentExtension = mainDocumentExtensionConsumeMainDocumentPrefetchV2;
                                manifestPrefetchClient = manifestPrefetchClientConsumeManifestPrefetch;
                            }
                            unit = Unit.INSTANCE;
                            z = true;
                        } else {
                            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo14 = this.baseInfo;
                            Intrinsics.checkNotNull(uniAppBaseInfo14);
                            if (uniAppBaseInfo14.getIsExternal()) {
                                TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo15 = this.baseInfo;
                                Intrinsics.checkNotNull(uniAppBaseInfo15);
                                Uri uri = Uri.parse(uniAppBaseInfo15.getOriginUrl());
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(baseInfo!!.originUrl)");
                                Uri uri2 = Uri.parse(firstLoadPage.getUrl());
                                Intrinsics.checkNotNullExpressionValue(uri2, "parse(it.url)");
                                if (!tMSUniAppUtils.equal(uri, uri2) && TMSConfigUtils.enableDowngradeUniAppWhenMainfestHasError()) {
                                    onError(TMSError.Manifest.URL_NOT_MATCH);
                                }
                            }
                            String url2 = firstLoadPage.getUrl();
                            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo16 = this.baseInfo;
                            String strCompleteQueries$default = TMSUniAppUtils.completeQueries$default(url2, uniAppBaseInfo16 == null ? null : uniAppBaseInfo16.getQuery(), null, null, 12, null);
                            if (strCompleteQueries$default == null) {
                                strCompleteQueries$default = "";
                            }
                            String str8 = strCompleteQueries$default;
                            String version = firstLoadPage.getVersion();
                            String renderer = firstLoadPage.getRenderer();
                            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo17 = this.baseInfo;
                            Intrinsics.checkNotNull(uniAppBaseInfo17);
                            TMSInstance mInstance3 = this.mInstance;
                            AppManifest manifest2 = tMSMetaInfoWrapper.getManifest();
                            boolean preset = manifest2 == null ? false : manifest2.getPreset();
                            TMSBaseLauncher launcher3 = getLauncher();
                            Intrinsics.checkNotNullExpressionValue(mInstance3, "mInstance");
                            Intrinsics.checkNotNullExpressionValue(launcher3, "launcher");
                            mainDocumentExtension = mainDocumentExtensionConsumeMainDocumentPrefetchV2;
                            manifestPrefetchClient = manifestPrefetchClientConsumeManifestPrefetch;
                            new MainDocumentConcurrentStep(mInstance3, uniAppBaseInfo17, str8, version, renderer, true, preset, false, launcher3, this, mainDocumentExtensionConsumeMainDocumentPrefetchV2, 128, null).execute();
                            unit = Unit.INSTANCE;
                            z = true;
                        }
                    }
                    if (unit == null) {
                        TMSLogger.m78603e(getName(), "cannot get first page info for main document request");
                        mainDocumentExtension2 = mainDocumentExtension;
                        requestWhenManifestNotValid(null, mainDocumentExtension2);
                    } else {
                        mainDocumentExtension2 = mainDocumentExtension;
                    }
                    unit2 = Unit.INSTANCE;
                }
                if (unit2 == null) {
                    TMSLogger.m78602d(getName(), "has no valid local manifest cache");
                    requestWhenManifestNotValid(manifestPrefetchClient, mainDocumentExtension2);
                }
                getInstance().getPerformanceMonitor().onProperty("isManifestExpired", Boolean.valueOf(z));
                return;
            }
        }
        onError(TMSError.Manifest.URL_EMPTY);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void requestWhenManifestNotValid(ManifestPrefetchClient manifestPrefetchClient, MainDocumentExtension mainDocumentPrefetchClient) {
        boolean z;
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo;
        if (TMSConfigUtils.INSTANCE.enableUniAppRapidMode()) {
            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo2 = this.baseInfo;
            Intrinsics.checkNotNull(uniAppBaseInfo2);
            z = uniAppBaseInfo2.getRapidMode();
        }
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo3 = this.baseInfo;
        Intrinsics.checkNotNull(uniAppBaseInfo3);
        TMSInstance mInstance = this.mInstance;
        String url = mInstance.getUrl();
        TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo4 = this.baseInfo;
        Intrinsics.checkNotNull(uniAppBaseInfo4);
        String renderer = uniAppBaseInfo4.getRenderer();
        TMSBaseLauncher launcher = getLauncher();
        Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
        Intrinsics.checkNotNullExpressionValue(url, "url");
        Intrinsics.checkNotNullExpressionValue(launcher, "launcher");
        MainDocumentConcurrentStep mainDocumentConcurrentStep = new MainDocumentConcurrentStep(mInstance, uniAppBaseInfo3, url, null, renderer, false, false, z, launcher, this, mainDocumentPrefetchClient, 72, null);
        this.mainDocumentStep = mainDocumentConcurrentStep;
        if (!z) {
            TMSInstance mInstance2 = this.mInstance;
            Intrinsics.checkNotNullExpressionValue(mInstance2, "mInstance");
            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo5 = this.baseInfo;
            Intrinsics.checkNotNull(uniAppBaseInfo5);
            TMSBaseLauncher launcher2 = getLauncher();
            Intrinsics.checkNotNullExpressionValue(launcher2, "launcher");
            ConcurrentStepGroup.ConcurrentStep manifestSyncConcurrentStep = new ManifestSyncConcurrentStep(mInstance2, uniAppBaseInfo5, launcher2, this, manifestPrefetchClient);
            this.manifestStep = manifestSyncConcurrentStep;
            Intrinsics.checkNotNull(manifestSyncConcurrentStep);
            addConcurrentStep(manifestSyncConcurrentStep);
            TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo6 = this.baseInfo;
            if (uniAppBaseInfo6 != null && uniAppBaseInfo6.getIsMockManifest() && ((uniAppBaseInfo = this.baseInfo) == null || !uniAppBaseInfo.getForceCache())) {
                return;
            }
            ConcurrentStepGroup.ConcurrentStep concurrentStep = this.mainDocumentStep;
            Intrinsics.checkNotNull(concurrentStep);
            addConcurrentStep(concurrentStep);
            return;
        }
        Intrinsics.checkNotNull(mainDocumentConcurrentStep);
        addConcurrentStep(mainDocumentConcurrentStep);
    }

    /* JADX INFO: compiled from: TMSResourceStepGroup.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u0007H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/TMSResourceStepGroup$ManifestASyncConcurrentStep;", "Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup$ConcurrentStep;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", ApiConstants.ApiField.BASE_INFO, "Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", "manifestUrl", "", "launcher", "Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;", "group", "Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup;", "(Lcom/taobao/themis/kernel/TMSInstance;Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;Ljava/lang/String;Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup;)V", "getName", "onAfterExecute", "", "onBeforeExecute", "onExecuting", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class ManifestASyncConcurrentStep extends ConcurrentStepGroup.ConcurrentStep {

        @NotNull
        public final TMSUniAppUtils.UniAppBaseInfo baseInfo;

        @NotNull
        public final String manifestUrl;

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onAfterExecute() {
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onBeforeExecute() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ManifestASyncConcurrentStep(@NotNull TMSInstance instance, @NotNull TMSUniAppUtils.UniAppBaseInfo baseInfo, @NotNull String manifestUrl, @NotNull TMSBaseLauncher launcher, @NotNull ConcurrentStepGroup group) {
            super(instance, launcher, group);
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
            Intrinsics.checkNotNullParameter(manifestUrl, "manifestUrl");
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intrinsics.checkNotNullParameter(group, "group");
            this.baseInfo = baseInfo;
            this.manifestUrl = manifestUrl;
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        @NotNull
        public String getName() {
            return "ManifestASyncConcurrentStep";
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onExecuting() {
            AppManifestManager.INSTANCE.requestManifestASync(this.manifestUrl, null, !TMSUniAppUtils.INSTANCE.canSaveManifest(this.baseInfo) ? AppManifestManager.RequestMode.NOCACHE : AppManifestManager.RequestMode.UPDATE, new AppManifestManager.RequestCallback() { // from class: com.taobao.themis.uniapp.solution.TMSResourceStepGroup$ManifestASyncConcurrentStep$onExecuting$1
                @Override // com.taobao.themis.kernel.metaInfo.manifest.AppManifestManager.RequestCallback
                public void onCallback(@NotNull ManifestRequestClient.Result result) {
                    String str;
                    Object obj;
                    List listSplit$default;
                    String appId;
                    Intrinsics.checkNotNullParameter(result, "result");
                    TMSMetaInfoWrapper metaInfo = this.this$0.mInstance.getMetaInfo();
                    Intrinsics.checkNotNull(metaInfo);
                    String appVersion = metaInfo.getAppVersion();
                    if (!result.getSuccess() || result.getSuccessData() == null) {
                        return;
                    }
                    AppManifest successData = result.getSuccessData();
                    Intrinsics.checkNotNull(successData);
                    AppManifest.AppInfo appInfo = successData.getAppInfo();
                    String version = appInfo == null ? null : appInfo.getVersion();
                    Map<String, String> headers = result.getHeaders();
                    String str2 = headers == null ? null : headers.get("x-deprecated-versions");
                    Map<String, String> headers2 = result.getHeaders();
                    String str3 = headers2 == null ? null : headers2.get("x-revalidate-version");
                    String mLogTraceId = this.this$0.mLogTraceId;
                    Intrinsics.checkNotNullExpressionValue(mLogTraceId, "mLogTraceId");
                    String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(mLogTraceId);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("manifest", JSON.parseObject(JSON.toJSONString(result.getSuccessData())));
                    jSONObject.put("x-deprecated-versions", str2 == null ? "" : str2);
                    jSONObject.put("currentVersion", appVersion);
                    jSONObject.put("x-revalidate-version", str3);
                    Unit unit = Unit.INSTANCE;
                    TMSRemoteLogger.m78617i("Themis/AppInfo", "ON_GET_ASYNC_MANIFEST", mLogTraceId, strGenerateSubTraceId, jSONObject);
                    TMSConfigUtils tMSConfigUtils = TMSConfigUtils.INSTANCE;
                    if (tMSConfigUtils.enableUniAppForceReload() && str3 != null && TMSCommonUtils.compareVersion(str3, appVersion) > 0) {
                        TMSResourceStepGroup.ManifestASyncConcurrentStep manifestASyncConcurrentStep = this.this$0;
                        String str4 = manifestASyncConcurrentStep.mModuleName;
                        String str5 = manifestASyncConcurrentStep.mParentTraceId;
                        String str6 = manifestASyncConcurrentStep.mLogTraceId;
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        Map<String, String> headers3 = result.getHeaders();
                        jSONObject3.put("x-revalidate-version", headers3 == null ? null : headers3.get("x-revalidate-version"));
                        jSONObject3.put("currentVersion", appVersion);
                        jSONObject2.put("reloadParams", jSONObject3);
                        TMSRemoteLogger.m78616e(str4, "RELOAD", str5, str6, jSONObject2);
                        TMSInstance mInstance = this.this$0.mInstance;
                        Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
                        TMSInstanceExtKt.autoReload(mInstance);
                        return;
                    }
                    if (str2 == null) {
                        str = "RELOAD";
                        obj = "reloadParams";
                        listSplit$default = null;
                    } else {
                        str = "RELOAD";
                        obj = "reloadParams";
                        listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{SymbolExpUtil.SYMBOL_COMMA}, false, 0, 6, (Object) null);
                    }
                    if (tMSConfigUtils.enableUniAppForceReload() && listSplit$default != null && CollectionsKt___CollectionsKt.contains(listSplit$default, appVersion)) {
                        if (CollectionsKt___CollectionsKt.contains(listSplit$default, version)) {
                            TMSResourceStepGroup.ManifestASyncConcurrentStep manifestASyncConcurrentStep2 = this.this$0;
                            String str7 = manifestASyncConcurrentStep2.mModuleName;
                            String str8 = manifestASyncConcurrentStep2.mParentTraceId;
                            String str9 = manifestASyncConcurrentStep2.mLogTraceId;
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put(MediationConstant.KEY_ERROR_MSG, "latest version is in x-deprecated-versions");
                            TMSRemoteLogger.m78616e(str7, "ON_ERROR", str8, str9, jSONObject4);
                            AppManifest successData2 = result.getSuccessData();
                            Intrinsics.checkNotNull(successData2);
                            AppManifest.AppInfo appInfo2 = successData2.getAppInfo();
                            if (appInfo2 != null && (appId = appInfo2.getAppId()) != null) {
                                AppManifestManager.INSTANCE.removeManifest(appId);
                            }
                            final TMSResourceStepGroup.ManifestASyncConcurrentStep manifestASyncConcurrentStep3 = this.this$0;
                            CommonExtKt.runInMainThread(new Function0<Unit>() { // from class: com.taobao.themis.uniapp.solution.TMSResourceStepGroup$ManifestASyncConcurrentStep$onExecuting$1$onCallback$5
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    manifestASyncConcurrentStep3.mInstance.showErrorView(TMSError.TMS_ERR_DEPRECATED_DOWNGRADE);
                                }
                            });
                            return;
                        }
                        TMSResourceStepGroup.ManifestASyncConcurrentStep manifestASyncConcurrentStep4 = this.this$0;
                        String str10 = manifestASyncConcurrentStep4.mModuleName;
                        String str11 = manifestASyncConcurrentStep4.mParentTraceId;
                        String str12 = manifestASyncConcurrentStep4.mLogTraceId;
                        JSONObject jSONObject5 = new JSONObject();
                        JSONObject jSONObject6 = new JSONObject();
                        Map<String, String> headers4 = result.getHeaders();
                        jSONObject6.put("x-deprecated-versions", headers4 == null ? null : headers4.get("x-deprecated-versions"));
                        jSONObject6.put("currentVersion", appVersion);
                        jSONObject5.put(obj, jSONObject6);
                        TMSRemoteLogger.m78616e(str10, str, str11, str12, jSONObject5);
                        TMSInstance mInstance2 = this.this$0.mInstance;
                        Intrinsics.checkNotNullExpressionValue(mInstance2, "mInstance");
                        TMSInstanceExtKt.autoReload(mInstance2);
                    }
                }
            });
        }
    }

    /* JADX INFO: compiled from: TMSResourceStepGroup.kt */
    @Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0010H\u0014J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/TMSResourceStepGroup$ManifestSyncConcurrentStep;", "Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup$ConcurrentStep;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", ApiConstants.ApiField.BASE_INFO, "Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", "launcher", "Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;", "group", "Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup;", "prefetchClient", "Lcom/taobao/themis/uniapp/solution/prefetch/ManifestPrefetchClient;", "(Lcom/taobao/themis/kernel/TMSInstance;Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup;Lcom/taobao/themis/uniapp/solution/prefetch/ManifestPrefetchClient;)V", "getName", "", "onAfterExecute", "", "onBeforeExecute", "onExecuting", "onGetResult", "result", "Lcom/taobao/themis/kernel/metaInfo/manifest/request/ManifestRequestClient$Result;", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public static final class ManifestSyncConcurrentStep extends ConcurrentStepGroup.ConcurrentStep {

        @NotNull
        public final TMSUniAppUtils.UniAppBaseInfo baseInfo;

        @Nullable
        public final ManifestPrefetchClient prefetchClient;

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onAfterExecute() {
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onBeforeExecute() {
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ManifestSyncConcurrentStep(@NotNull TMSInstance instance, @NotNull TMSUniAppUtils.UniAppBaseInfo baseInfo, @NotNull TMSBaseLauncher launcher, @NotNull ConcurrentStepGroup group, @Nullable ManifestPrefetchClient manifestPrefetchClient) {
            super(instance, launcher, group);
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intrinsics.checkNotNullParameter(group, "group");
            this.baseInfo = baseInfo;
            this.prefetchClient = manifestPrefetchClient;
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        @NotNull
        public String getName() {
            return "ManifestSyncConcurrentStep";
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onExecuting() {
            this.mInstance.getPerformanceMonitor().onStage("manifestFetchStart");
            if (this.prefetchClient != null) {
                TMSRemoteLogger.m78617i(this.mModuleName, "WAIT_MANIFEST_PREFETCH", this.mParentTraceId, this.mLogTraceId, new JSONObject());
                this.prefetchClient.getPrefetchAsync(new AppManifestManager.RequestCallback() { // from class: com.taobao.themis.uniapp.solution.TMSResourceStepGroup$ManifestSyncConcurrentStep$onExecuting$1
                    @Override // com.taobao.themis.kernel.metaInfo.manifest.AppManifestManager.RequestCallback
                    public void onCallback(@NotNull ManifestRequestClient.Result result) {
                        Intrinsics.checkNotNullParameter(result, "result");
                        TMSResourceStepGroup.ManifestSyncConcurrentStep manifestSyncConcurrentStep = this.this$0;
                        TMSRemoteLogger.m78617i(manifestSyncConcurrentStep.mModuleName, "FINISH_MANIFEST_PREFETCH", manifestSyncConcurrentStep.mParentTraceId, manifestSyncConcurrentStep.mLogTraceId, new JSONObject());
                        this.this$0.onGetResult(result);
                    }
                });
                return;
            }
            AppManifestManager.RequestMode requestMode = !TMSUniAppUtils.INSTANCE.canSaveManifest(this.baseInfo) ? AppManifestManager.RequestMode.NOCACHE : AppManifestManager.RequestMode.LAUNCH;
            AppManifestManager appManifestManager = AppManifestManager.INSTANCE;
            String manifestUrl = this.baseInfo.getManifestUrl();
            Intrinsics.checkNotNull(manifestUrl);
            onGetResult(appManifestManager.requestManifestSync(manifestUrl, null, requestMode));
        }

        public final void onGetResult(ManifestRequestClient.Result result) {
            TMSInstance mInstance = this.mInstance;
            Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(mInstance);
            if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
                Map<String, String> extraParam = result.getExtraParam();
                String strValueOf = extraParam == null ? null : extraParam.get("manifestParseStart");
                if (strValueOf == null) {
                    strValueOf = String.valueOf(System.currentTimeMillis());
                }
                iRumPerformanceMonitorRumPerformanceMonitor.addPoint("manifestParseStart", strValueOf);
            }
            TMSInstance mInstance2 = this.mInstance;
            Intrinsics.checkNotNullExpressionValue(mInstance2, "mInstance");
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor2 = CommonExtKt.rumPerformanceMonitor(mInstance2);
            if (iRumPerformanceMonitorRumPerformanceMonitor2 != null) {
                Map<String, String> extraParam2 = result.getExtraParam();
                String strValueOf2 = extraParam2 == null ? null : extraParam2.get("manifestParseEnd");
                if (strValueOf2 == null) {
                    strValueOf2 = String.valueOf(System.currentTimeMillis());
                }
                iRumPerformanceMonitorRumPerformanceMonitor2.addPoint("manifestParseEnd", strValueOf2);
            }
            this.mInstance.getPerformanceMonitor().onStage("manifestFetchEnd");
            if (!result.getSuccess() || result.getSuccessData() == null) {
                onError(new TMSError(Intrinsics.stringPlus("TMS_ERR_MT_", result.getErrorCode()), result.getErrorMsg(), ""));
                return;
            }
            AppManifest successData = result.getSuccessData();
            Intrinsics.checkNotNull(successData);
            AppManifest.AppInfo appInfo = successData.getAppInfo();
            if (!Intrinsics.areEqual(appInfo != null ? appInfo.getAppId() : null, this.baseInfo.getUniAppId())) {
                onError(TMSError.Manifest.APP_ID_DIS_MATCH);
                return;
            }
            AppManifest successData2 = result.getSuccessData();
            Intrinsics.checkNotNull(successData2);
            TMSMetaInfoWrapper tMSMetaInfoWrapper = new TMSMetaInfoWrapper(successData2, this.baseInfo);
            if (TMSConfigUtils.INSTANCE.enableFixCheckManifest()) {
                TMSInstance mInstance3 = this.mInstance;
                Intrinsics.checkNotNullExpressionValue(mInstance3, "mInstance");
                TMSResourceStepGroupKt.onGetAppManifest$default(this, false, mInstance3, tMSMetaInfoWrapper, false, 8, null);
                TMSResourceStepGroupKt.tryCheckUniAppRequestValid(this, this.baseInfo);
            } else {
                TMSResourceStepGroupKt.tryCheckUniAppRequestValid(this, this.baseInfo);
                TMSInstance mInstance4 = this.mInstance;
                Intrinsics.checkNotNullExpressionValue(mInstance4, "mInstance");
                TMSResourceStepGroupKt.onGetAppManifest$default(this, false, mInstance4, tMSMetaInfoWrapper, false, 8, null);
            }
            onSuccess();
        }
    }

    /* JADX INFO: compiled from: TMSResourceStepGroup.kt */
    @Metadata(m86442d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bo\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010&\u001a\u00020%\u0012\b\b\u0002\u0010(\u001a\u00020%\u0012\b\b\u0002\u0010)\u001a\u00020%\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b8\u00109J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u000f\u0010\u0007J\u000f\u0010\u0010\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u0010\u0010\u0007J3\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001d\u001a\u00020\u001c2\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010 \u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010$\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u0014\u0010)\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u0016\u0010+\u001a\u0004\u0018\u00010*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R$\u0010-\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010,\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u0006:"}, m86443d2 = {"Lcom/taobao/themis/uniapp/solution/TMSResourceStepGroup$MainDocumentConcurrentStep;", "Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup$ConcurrentStep;", "", "getName", "()Ljava/lang/String;", "", "onBeforeExecute", "()V", "renderer", "setRenderer", "(Ljava/lang/String;)V", "documentUrl", "documentVersion", "invalid", "(Ljava/lang/String;Ljava/lang/String;)V", "onExecuting", "onAfterExecute", "", "code", "", "", ProtocolConst.VAL_POSITION_HEADER, "onRequestHeaderResponse", "(ILjava/util/Map;)V", "Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;", "loadInfo", "onRequestFinishResponse", "(Lcom/taobao/themis/kernel/preload/UniAppDocumentLoadInfo;)V", "Lcom/taobao/themis/kernel/metaInfo/manifest/request/ManifestRequestClient$Result;", "parseManifestFromHeader", "(Ljava/util/Map;)Lcom/taobao/themis/kernel/metaInfo/manifest/request/ManifestRequestClient$Result;", "Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", ApiConstants.ApiField.BASE_INFO, "Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", "mainDocumentUrl", "Ljava/lang/String;", "mainDocumentVersion", "", "hasLocalManifest", "Z", "isPreset", "withManifest", "Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;", "prefetchClient", "Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;", "requestClient", "getRequestClient", "()Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;", "setRequestClient", "(Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;)V", "Lcom/taobao/themis/kernel/TMSInstance;", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/launcher/TMSBaseLauncher;", "launcher", "Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup;", "group", "<init>", "(Lcom/taobao/themis/kernel/TMSInstance;Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLcom/taobao/themis/kernel/launcher/TMSBaseLauncher;Lcom/taobao/themis/kernel/launcher/step/ConcurrentStepGroup;Lcom/taobao/themis/uniapp/solution/extension/page/MainDocumentExtension;)V", "themis_uniapp_release"}, m86444k = 1, m86445mv = {1, 6, 0})
    public static final class MainDocumentConcurrentStep extends ConcurrentStepGroup.ConcurrentStep {

        @NotNull
        public final TMSUniAppUtils.UniAppBaseInfo baseInfo;
        public final boolean hasLocalManifest;
        public final boolean isPreset;

        @NotNull
        public final String mainDocumentUrl;

        @Nullable
        public final String mainDocumentVersion;

        @Nullable
        public final MainDocumentExtension prefetchClient;

        @Nullable
        public final String renderer;

        @Nullable
        public MainDocumentExtension requestClient;
        public final boolean withManifest;

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onAfterExecute() {
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onBeforeExecute() {
        }

        public /* synthetic */ MainDocumentConcurrentStep(TMSInstance tMSInstance, TMSUniAppUtils.UniAppBaseInfo uniAppBaseInfo, String str, String str2, String str3, boolean z, boolean z2, boolean z3, TMSBaseLauncher tMSBaseLauncher, ConcurrentStepGroup concurrentStepGroup, MainDocumentExtension mainDocumentExtension, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(tMSInstance, uniAppBaseInfo, str, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : str3, z, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? false : z3, tMSBaseLauncher, concurrentStepGroup, (i & 1024) != 0 ? null : mainDocumentExtension);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MainDocumentConcurrentStep(@NotNull TMSInstance instance, @NotNull TMSUniAppUtils.UniAppBaseInfo baseInfo, @NotNull String mainDocumentUrl, @Nullable String str, @Nullable String str2, boolean z, boolean z2, boolean z3, @NotNull TMSBaseLauncher launcher, @NotNull ConcurrentStepGroup group, @Nullable MainDocumentExtension mainDocumentExtension) {
            super(instance, launcher, group);
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
            Intrinsics.checkNotNullParameter(mainDocumentUrl, "mainDocumentUrl");
            Intrinsics.checkNotNullParameter(launcher, "launcher");
            Intrinsics.checkNotNullParameter(group, "group");
            this.baseInfo = baseInfo;
            this.mainDocumentUrl = mainDocumentUrl;
            this.mainDocumentVersion = str;
            this.renderer = str2;
            this.hasLocalManifest = z;
            this.isPreset = z2;
            this.withManifest = z3;
            this.prefetchClient = mainDocumentExtension;
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        @NotNull
        public String getName() {
            return "MainDocumentConcurrentStep";
        }

        public final void setRenderer(@NotNull String renderer) {
            Intrinsics.checkNotNullParameter(renderer, "renderer");
            MainDocumentExtension mainDocumentExtension = this.requestClient;
            if (mainDocumentExtension == null) {
                return;
            }
            mainDocumentExtension.setRenderer(renderer);
        }

        public static /* synthetic */ void invalid$default(MainDocumentConcurrentStep mainDocumentConcurrentStep, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                str2 = null;
            }
            mainDocumentConcurrentStep.invalid(str, str2);
        }

        public final void invalid(@Nullable String documentUrl, @Nullable String documentVersion) {
            String str = this.mModuleName;
            String str2 = this.mParentTraceId;
            String str3 = this.mLogTraceId;
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("documentUrl", documentUrl);
            jSONObject2.put("documentVersion", documentVersion);
            Unit unit = Unit.INSTANCE;
            jSONObject.put("reloadParams", jSONObject2);
            TMSRemoteLogger.m78617i(str, "INVALID_PREFETCH", str2, str3, jSONObject);
            MainDocumentExtension mainDocumentExtension = this.requestClient;
            if (mainDocumentExtension != null) {
                mainDocumentExtension.invalid();
            }
            getLauncher().setData(MainDocumentExtension.class, null);
            onSuccess();
        }

        @Override // com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep
        public void onExecuting() {
            String str = this.mModuleName;
            String str2 = this.mParentTraceId;
            String str3 = this.mLogTraceId;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mainDocumentUrl", this.mainDocumentUrl);
            jSONObject.put("mainDocumentVersion", this.mainDocumentVersion);
            Unit unit = Unit.INSTANCE;
            TMSRemoteLogger.m78617i(str, "REQUEST", str2, str3, jSONObject);
            this.mInstance.getLaunchMonitorData().addPoint("mainDocumentRequestStart");
            TMSInstance mInstance = this.mInstance;
            Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(mInstance);
            if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
                iRumPerformanceMonitorRumPerformanceMonitor.addPoint("mainDocumentRequestStart");
            }
            TMSLogger.m78602d(getName(), "request with documentUrl[" + this.mainDocumentUrl + "] and documentVersion[" + ((Object) this.mainDocumentVersion) + ']');
            if (this.prefetchClient != null) {
                TMSRemoteLogger.m78617i(this.mModuleName, "HIT_MAIN_DOCUMENT_PREFETCH", this.mParentTraceId, this.mLogTraceId, new JSONObject());
                MainDocumentExtension mainDocumentExtension = this.prefetchClient;
                this.requestClient = mainDocumentExtension;
                mainDocumentExtension.getHeaderResponseAsync(new IMainDocumentExtension.MainDocumentHeaderListener() { // from class: com.taobao.themis.uniapp.solution.TMSResourceStepGroup$MainDocumentConcurrentStep$onExecuting$2
                    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension.MainDocumentHeaderListener
                    public void onHeaderResponse(int code, @Nullable Map<String, List<String>> header) {
                        this.this$0.onRequestHeaderResponse(code, header);
                    }
                });
                this.prefetchClient.getDocumentLoadInfoAsync(new IMainDocumentExtension.MainDocumentListener() { // from class: com.taobao.themis.uniapp.solution.TMSResourceStepGroup$MainDocumentConcurrentStep$onExecuting$3
                    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension.MainDocumentListener
                    public void onDocumentLoadInfo(@NotNull UniAppDocumentLoadInfo loadInfo) {
                        Intrinsics.checkNotNullParameter(loadInfo, "loadInfo");
                        this.this$0.onRequestFinishResponse(loadInfo);
                    }
                });
            } else {
                MainDocumentExtension mainDocumentExtension2 = new MainDocumentExtension();
                this.requestClient = mainDocumentExtension2;
                Intrinsics.checkNotNull(mainDocumentExtension2);
                mainDocumentExtension2.request(this.mainDocumentUrl, this.mainDocumentVersion, this.renderer, Boolean.valueOf(this.isPreset), new IMainDocumentExtension.RequestCallback() { // from class: com.taobao.themis.uniapp.solution.TMSResourceStepGroup$MainDocumentConcurrentStep$onExecuting$4
                    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension.RequestCallback
                    public void onNetWorkResponse(int code, @Nullable Map<String, List<String>> header) {
                        this.this$0.onRequestHeaderResponse(code, header);
                    }

                    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension.RequestCallback
                    public void onError(int code, @Nullable String msg) {
                        TMSResourceStepGroup.MainDocumentConcurrentStep mainDocumentConcurrentStep = this.this$0;
                        String str4 = mainDocumentConcurrentStep.mModuleName;
                        String str5 = mainDocumentConcurrentStep.mParentTraceId;
                        String str6 = mainDocumentConcurrentStep.mLogTraceId;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("errorCode", Integer.valueOf(code));
                        jSONObject2.put(MediationConstant.KEY_ERROR_MSG, msg);
                        Unit unit2 = Unit.INSTANCE;
                        TMSRemoteLogger.m78617i(str4, "ON_ERROR", str5, str6, jSONObject2);
                        this.this$0.getLauncher().setData(MainDocumentExtension.class, null);
                    }

                    @Override // com.taobao.themis.kernel.extension.page.IMainDocumentExtension.RequestCallback
                    public void onFinish(@NotNull UniAppDocumentLoadInfo loadInfo) {
                        Intrinsics.checkNotNullParameter(loadInfo, "loadInfo");
                        this.this$0.onRequestFinishResponse(loadInfo);
                    }
                }, Boolean.valueOf(this.withManifest));
            }
            getLauncher().setData(MainDocumentExtension.class, this.requestClient);
            if (this.withManifest) {
                return;
            }
            onSuccess();
        }

        public final void onRequestHeaderResponse(int code, Map<String, List<String>> header) {
            List<String> list;
            String str;
            List<String> list2;
            String str2;
            boolean z;
            AppManifest successData;
            this.mInstance.getLaunchMonitorData().addPoint("mainDocumentHeaderGet");
            if (this.withManifest) {
                ManifestRequestClient.Result manifestFromHeader = parseManifestFromHeader(header);
                if (!manifestFromHeader.getSuccess() || manifestFromHeader.getSuccessData() == null) {
                    String str3 = this.mModuleName;
                    String str4 = this.mParentTraceId;
                    String str5 = this.mLogTraceId;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("errorCode", manifestFromHeader.getErrorCode());
                    jSONObject.put(MediationConstant.KEY_ERROR_MSG, manifestFromHeader.getErrorMsg());
                    Unit unit = Unit.INSTANCE;
                    TMSRemoteLogger.m78616e(str3, "GET_MANIFEST_FORM_HEADER_FAIL", str4, str5, jSONObject);
                    this.mInstance.getLaunchMonitorData().addExtra("uniappRapidError", manifestFromHeader.getErrorCode());
                    TMSRemoteLogger.m78617i(this.mModuleName, "START_REQUEST_MANIFEST", this.mParentTraceId, this.mLogTraceId, new JSONObject());
                    AppManifestManager appManifestManager = AppManifestManager.INSTANCE;
                    String manifestUrl = this.baseInfo.getManifestUrl();
                    Intrinsics.checkNotNull(manifestUrl);
                    ManifestRequestClient.Result resultRequestManifestSync = appManifestManager.requestManifestSync(manifestUrl, null, AppManifestManager.RequestMode.LAUNCH);
                    TMSRemoteLogger.m78617i(this.mModuleName, "FINISH_REQUEST_MANIFEST", this.mParentTraceId, this.mLogTraceId, new JSONObject());
                    if (!resultRequestManifestSync.getSuccess() || resultRequestManifestSync.getSuccessData() == null) {
                        onError(new TMSError(Intrinsics.stringPlus("TMS_ERR_MT_", resultRequestManifestSync.getErrorCode()), resultRequestManifestSync.getErrorMsg(), ""));
                        z = false;
                        successData = null;
                    } else {
                        successData = resultRequestManifestSync.getSuccessData();
                        z = false;
                    }
                } else {
                    successData = manifestFromHeader.getSuccessData();
                    z = true;
                }
                if (successData != null) {
                    if (TMSUniAppUtils.INSTANCE.canSaveManifest(this.baseInfo)) {
                        AppManifestManager appManifestManager2 = AppManifestManager.INSTANCE;
                        if (appManifestManager2.checkManifestValid(successData)) {
                            AppManifestDao appManifestDao = new AppManifestDao();
                            AppManifest.AppInfo appInfo = successData.getAppInfo();
                            Intrinsics.checkNotNull(appInfo);
                            appManifestDao.setAppId(appInfo.getAppId());
                            AppManifest.AppInfo appInfo2 = successData.getAppInfo();
                            Intrinsics.checkNotNull(appInfo2);
                            appManifestDao.setVersion(appInfo2.getVersion());
                            appManifestDao.setAppManifest(successData);
                            appManifestDao.setLastRequestTimeStamp(System.currentTimeMillis());
                            appManifestDao.setLastUsedTimeStamp(System.currentTimeMillis());
                            appManifestManager2.saveManifest(appManifestDao);
                        }
                    }
                    TMSInstance mInstance = this.mInstance;
                    Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
                    TMSResourceStepGroupKt.onGetAppManifest(this, false, mInstance, new TMSMetaInfoWrapper(successData, this.baseInfo), z);
                    onSuccess();
                }
            }
            if (!this.hasLocalManifest) {
                if (header != null && (list2 = header.get("x-manifest-version")) != null && (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                    getLauncher().putStringValue("mainDocumentManifestVersion", str2);
                }
                if (header != null && (list = header.get("x-page-version")) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                    getLauncher().putStringValue("mainDocumentPageVersion", str);
                }
                if (code >= 400) {
                    getLauncher().putStringValue("mainDocumentErrorCode", String.valueOf(code));
                }
                TMSResourceStepGroupKt.tryCheckUniAppRequestValid(this, this.baseInfo);
            }
            String str6 = this.mModuleName;
            String str7 = this.mParentTraceId;
            String str8 = this.mLogTraceId;
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x-manifest-version", header == null ? null : header.get("x-manifest-version"));
            jSONObject3.put("x-uniapp-pageurl", header == null ? null : header.get("x-uniapp-pageurl"));
            jSONObject3.put("x-page-version", header == null ? null : header.get("x-page-version"));
            if (this.withManifest) {
                jSONObject3.put("uniapp-manifest", header != null ? header.get("uniapp-manifest") : null);
            }
            Unit unit2 = Unit.INSTANCE;
            jSONObject2.put("responseHeaders", jSONObject3);
            TMSRemoteLogger.m78617i(str6, "ON_HEADER_RESPONSE", str7, str8, jSONObject2);
        }

        public final void onRequestFinishResponse(UniAppDocumentLoadInfo loadInfo) {
            this.mInstance.getLaunchMonitorData().addPoint("mainDocumentRequestFinish");
            TMSInstance mInstance = this.mInstance;
            Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(mInstance);
            if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
                iRumPerformanceMonitorRumPerformanceMonitor.addPoint("mainDocumentRequestFinish");
            }
            TMSRemoteLogger.m78617i(this.mModuleName, "ON_FINISH", this.mParentTraceId, this.mLogTraceId, new JSONObject());
        }

        public final ManifestRequestClient.Result parseManifestFromHeader(Map<String, List<String>> header) {
            List<String> list;
            String str = null;
            if (header != null && (list = header.get("uniapp-manifest")) != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
            }
            if (str == null) {
                return new ManifestRequestClient.Result("TMS_ERR_MT_RAPID_NODATA", "no manifest in response header");
            }
            try {
                byte[] bArrDecode = Base64.decode(str, 0);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(base64String, Base64.DEFAULT)");
                try {
                    AppManifest manifest = (AppManifest) JSON.parseObject(new String(bArrDecode, Charsets.UTF_8), AppManifest.class);
                    Intrinsics.checkNotNullExpressionValue(manifest, "manifest");
                    return new ManifestRequestClient.Result(manifest, new HashMap(), new HashMap());
                } catch (Throwable th) {
                    TMSLogger.m78605e(getName(), th);
                    return new ManifestRequestClient.Result("TMS_ERR_MT_RAPID_UNPARSE", "decode manifest fail");
                }
            } catch (Throwable th2) {
                TMSLogger.m78605e(getName(), th2);
                return new ManifestRequestClient.Result("TMS_ERR_MT_RAPID_UNDECODE", "decode base64 fail");
            }
        }
    }
}

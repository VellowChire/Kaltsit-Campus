package com.taobao.themis.uniapp.solution;

import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.extension.instance.IExtension;
import com.taobao.themis.kernel.launcher.step.TMSBaseLaunchStep;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.monitor.IRumPerformanceMonitor;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.uniapp.solution.extension.instance.MTOPPrefetchExtension;
import com.taobao.themis.uniapp.solution.prefetch.UniAppPrefetchPool;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSResourceStepGroup.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001a,\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0004\u001a\u0012\u0010\n\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f¨\u0006\r"}, m86443d2 = {"onGetAppManifest", "", "Lcom/taobao/themis/kernel/launcher/step/TMSBaseLaunchStep;", "isLocal", "", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "manifestWrapper", "Lcom/taobao/themis/kernel/metaInfo/TMSMetaInfoWrapper;", "fromHeader", "tryCheckUniAppRequestValid", ApiConstants.ApiField.BASE_INFO, "Lcom/taobao/themis/kernel/utils/TMSUniAppUtils$UniAppBaseInfo;", "themis_uniapp_release"}, m86444k = 2, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSResourceStepGroupKt {
    public static final void tryCheckUniAppRequestValid(@NotNull TMSBaseLaunchStep tMSBaseLaunchStep, @NotNull TMSUniAppUtils.UniAppBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(tMSBaseLaunchStep, "<this>");
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        if (tMSBaseLaunchStep.mInstance.getMetaInfo() == null) {
            return;
        }
        String stringValue = tMSBaseLaunchStep.getLauncher().getStringValue("mainDocumentPageVersion");
        boolean z = true;
        boolean z2 = false;
        String strStringPlus = "";
        if (stringValue != null && TMSConfigUtils.INSTANCE.enableCheckPageVersion()) {
            TMSUniAppUtils tMSUniAppUtils = TMSUniAppUtils.INSTANCE;
            TMSMetaInfoWrapper metaInfo = tMSBaseLaunchStep.mInstance.getMetaInfo();
            Intrinsics.checkNotNull(metaInfo);
            Intrinsics.checkNotNullExpressionValue(metaInfo, "mInstance.metaInfo!!");
            AppManifest.Page firstLoadPage = tMSUniAppUtils.getFirstLoadPage(baseInfo, metaInfo);
            if ((firstLoadPage != null ? firstLoadPage.getVersion() : null) != null && !Intrinsics.areEqual(stringValue, firstLoadPage.getVersion())) {
                TMSLogger.m78603e(tMSBaseLaunchStep.getName(), "x-page-version incompatible. reload the main document request");
                strStringPlus = "x-page-version incompatible";
                z2 = true;
            }
        } else {
            String stringValue2 = tMSBaseLaunchStep.getLauncher().getStringValue("mainDocumentManifestVersion");
            if (stringValue2 != null) {
                String name = tMSBaseLaunchStep.getName();
                StringBuilder sb = new StringBuilder();
                sb.append("checking manifest version. mainDocumentManifestVersion[");
                sb.append(stringValue2);
                sb.append("] manifestVersion[");
                TMSMetaInfoWrapper metaInfo2 = tMSBaseLaunchStep.mInstance.getMetaInfo();
                sb.append(metaInfo2 != null ? metaInfo2.getAppVersion() : null);
                sb.append(']');
                TMSLogger.m78602d(name, sb.toString());
                if (tMSBaseLaunchStep.mInstance.getMetaInfo() != null) {
                    TMSMetaInfoWrapper metaInfo3 = tMSBaseLaunchStep.mInstance.getMetaInfo();
                    Intrinsics.checkNotNull(metaInfo3);
                    if (!Intrinsics.areEqual(metaInfo3.getAppVersion(), stringValue2)) {
                        TMSLogger.m78603e(tMSBaseLaunchStep.getName(), "manifest version incompatible. reload the main document request");
                        strStringPlus = "manifest version incompatible";
                        z2 = true;
                    }
                }
                obj = Unit.INSTANCE;
            }
            if (obj == null) {
                TMSLogger.m78603e(tMSBaseLaunchStep.getName(), "mainDocumentManifestVersion is null");
            }
        }
        String stringValue3 = tMSBaseLaunchStep.getLauncher().getStringValue("mainDocumentErrorCode");
        if (stringValue3 == null) {
            z = z2;
        } else {
            TMSLogger.m78602d(tMSBaseLaunchStep.getName(), Intrinsics.stringPlus("mainDocument load error.ErrorCode: ", stringValue3));
            strStringPlus = Intrinsics.stringPlus("mainDocument load error.ErrorCode: ", stringValue3);
        }
        if (z && TMSConfigUtils.INSTANCE.enableUniAppForceReload()) {
            String str = tMSBaseLaunchStep.mModuleName;
            String str2 = tMSBaseLaunchStep.mParentTraceId;
            String str3 = tMSBaseLaunchStep.mLogTraceId;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reloadMsg", strStringPlus);
            Unit unit = Unit.INSTANCE;
            TMSRemoteLogger.m78616e(str, "RELOAD", str2, str3, jSONObject);
            tMSBaseLaunchStep.mInstance.getLaunchMonitorData().addExtra("tms_reload", strStringPlus);
            TMSInstance mInstance = tMSBaseLaunchStep.mInstance;
            Intrinsics.checkNotNullExpressionValue(mInstance, "mInstance");
            TMSInstanceExtKt.autoReload(mInstance);
        }
    }

    public static /* synthetic */ void onGetAppManifest$default(TMSBaseLaunchStep tMSBaseLaunchStep, boolean z, TMSInstance tMSInstance, TMSMetaInfoWrapper tMSMetaInfoWrapper, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        onGetAppManifest(tMSBaseLaunchStep, z, tMSInstance, tMSMetaInfoWrapper, z2);
    }

    public static final void onGetAppManifest(@NotNull TMSBaseLaunchStep tMSBaseLaunchStep, boolean z, @NotNull TMSInstance instance, @NotNull TMSMetaInfoWrapper manifestWrapper, boolean z2) {
        Object obj;
        Intrinsics.checkNotNullParameter(tMSBaseLaunchStep, "<this>");
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(manifestWrapper, "manifestWrapper");
        tMSBaseLaunchStep.mInstance.setMetaInfo(manifestWrapper);
        AppManifest manifest = manifestWrapper.getManifest();
        instance.getPerformanceMonitor().onStage("manifestLoadEnd");
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(instance);
        if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
            iRumPerformanceMonitorRumPerformanceMonitor.addPoint("manifestLoadEnd");
        }
        instance.getLaunchMonitorData().addExtra("isManifestLocal", String.valueOf(z));
        instance.getLaunchMonitorData().addPoint("manifestStepFinish");
        TMSUniAppUtils tMSUniAppUtils = TMSUniAppUtils.INSTANCE;
        String url = instance.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "instance.url");
        TMSUniAppUtils.UniAppBaseInfo uniAppUrl = tMSUniAppUtils.parseUniAppUrl(url);
        if (manifest != null && uniAppUrl != null && uniAppUrl.getPageId() != null && uniAppUrl.getOriginUrl() != null) {
            IExtension iExtensionConsumeDataPrefetch = UniAppPrefetchPool.INSTANCE.consumeDataPrefetch(uniAppUrl.getOriginUrl());
            if (iExtensionConsumeDataPrefetch != null) {
                String mLogTraceId = tMSBaseLaunchStep.mLogTraceId;
                Intrinsics.checkNotNullExpressionValue(mLogTraceId, "mLogTraceId");
                TMSRemoteLogger.m78617i("Themis/Performance/Prefetch", "HIT_DATA_PREFETCH", mLogTraceId, TMSRemoteLogger.generateSubTraceId(mLogTraceId), new JSONObject());
                instance.registerExtension(iExtensionConsumeDataPrefetch);
            } else {
                MTOPPrefetchExtension mTOPPrefetchExtension = new MTOPPrefetchExtension();
                instance.registerExtension(mTOPPrefetchExtension);
                String pageId = uniAppUrl.getPageId();
                Intrinsics.checkNotNull(pageId);
                String originUrl = uniAppUrl.getOriginUrl();
                Intrinsics.checkNotNull(originUrl);
                mTOPPrefetchExtension.prefetch(pageId, originUrl);
            }
        }
        String mLogTraceId2 = tMSBaseLaunchStep.mLogTraceId;
        Intrinsics.checkNotNullExpressionValue(mLogTraceId2, "mLogTraceId");
        String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(mLogTraceId2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("manifest", JSON.parseObject(JSON.toJSONString(manifestWrapper.getManifest())));
        jSONObject.put("isLocal", Boolean.valueOf(z));
        jSONObject.put("fromHeader", Boolean.valueOf(z2));
        Unit unit = Unit.INSTANCE;
        TMSRemoteLogger.m78617i("Themis/AppInfo", "ON_GET_MANIFEST", mLogTraceId2, strGenerateSubTraceId, jSONObject);
        AppManifest manifest2 = manifestWrapper.getManifest();
        if (manifest2 != null && manifest2.getPreset()) {
            obj = "preset";
        } else if (z) {
            obj = "disk";
        } else {
            obj = "network";
        }
        instance.getPerformanceMonitor().onProperty("manifestSource", obj);
    }
}

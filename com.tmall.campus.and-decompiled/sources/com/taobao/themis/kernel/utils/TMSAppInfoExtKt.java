package com.taobao.themis.kernel.utils;

import android.text.TextUtils;
import com.alibaba.ariver.resource.api.models.TemplateConfigModel;
import com.alibaba.fastjson.JSONObject;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.utils.TMSCommonUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: compiled from: TMSAppInfoExt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0011\u0010\u0007\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0003\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\n\u0010\u0003\u001a\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\u0003¨\u0006\f"}, m86443d2 = {"Lcom/taobao/themis/kernel/TMSInstance;", "", "getAppFrameType", "(Lcom/taobao/themis/kernel/TMSInstance;)Ljava/lang/String;", "getBizType", "getAppSubType", "getOpenMode", "getAppVersion", "getTemplateId", "getAppName", "getAppLogo", "getDeveloper", "themis_kernel_release"}, m86444k = 2, m86445mv = {1, 6, 0})
public final class TMSAppInfoExtKt {
    @Nullable
    public static final String getAppFrameType(@NotNull TMSInstance tMSInstance) {
        JSONObject appInfoExtendInfo;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
        String string = null;
        if (metaInfo != null && (appInfoExtendInfo = metaInfo.getAppInfoExtendInfo()) != null) {
            string = appInfoExtendInfo.getString("frameTempType");
        }
        return TextUtils.isEmpty(string) ? tMSInstance.getStartParams().getAppFrameType() : string;
    }

    @Nullable
    public static final String getBizType(@NotNull TMSInstance tMSInstance) {
        JSONObject appInfoExtendInfo;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
        String string = null;
        if (metaInfo != null && (appInfoExtendInfo = metaInfo.getAppInfoExtendInfo()) != null) {
            string = appInfoExtendInfo.getString("bizType");
        }
        return TextUtils.isEmpty(string) ? tMSInstance.getStartParams().getBizType() : string;
    }

    @Nullable
    public static final String getAppSubType(@NotNull TMSInstance tMSInstance) {
        JSONObject appInfoExtendInfo;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        String string = null;
        String appSubType = TMSCommonUtils.isApkDebug(tMSInstance.getActivity()) ? tMSInstance.getStartParams().getAppSubType() : null;
        if (TextUtils.isEmpty(appSubType)) {
            TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
            if (metaInfo != null && (appInfoExtendInfo = metaInfo.getAppInfoExtendInfo()) != null) {
                string = appInfoExtendInfo.getString("subBizType");
            }
            appSubType = string;
        }
        return TextUtils.isEmpty(appSubType) ? tMSInstance.getStartParams().getAppSubType() : appSubType;
    }

    @Nullable
    public static final String getOpenMode(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        return tMSInstance.getStartParams().getOpenModel();
    }

    @NotNull
    public static final String getAppVersion(@NotNull TMSInstance tMSInstance) {
        String appVersion;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
        return (metaInfo == null || (appVersion = metaInfo.getAppVersion()) == null) ? BiddingConst.ADN_ID.OTHER : appVersion;
    }

    @Nullable
    public static final String getTemplateId(@NotNull TMSInstance tMSInstance) {
        TemplateConfigModel templateConfig;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
        if (metaInfo == null || (templateConfig = metaInfo.getTemplateConfig()) == null) {
            return null;
        }
        return templateConfig.getTemplateId();
    }

    @Nullable
    public static final String getAppName(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
        if (metaInfo == null) {
            return null;
        }
        return metaInfo.getAppName();
    }

    @Nullable
    public static final String getAppLogo(@NotNull TMSInstance tMSInstance) {
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
        if (metaInfo == null) {
            return null;
        }
        return metaInfo.getAppLogo();
    }

    @Nullable
    public static final String getDeveloper(@NotNull TMSInstance tMSInstance) {
        JSONObject appInfoExtendInfo;
        Intrinsics.checkNotNullParameter(tMSInstance, "<this>");
        TMSMetaInfoWrapper metaInfo = tMSInstance.getMetaInfo();
        if (metaInfo == null || (appInfoExtendInfo = metaInfo.getAppInfoExtendInfo()) == null) {
            return null;
        }
        return appInfoExtendInfo.getString("developer");
    }
}

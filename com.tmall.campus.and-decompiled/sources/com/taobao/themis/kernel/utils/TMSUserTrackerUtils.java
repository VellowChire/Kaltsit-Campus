package com.taobao.themis.kernel.utils;

import android.app.Activity;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.IUserTrackerAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.utils.TMSUrlUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSUserTrackerUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J6\u0010\b\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00040\tj\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000f"}, m86443d2 = {"Lcom/taobao/themis/kernel/utils/TMSUserTrackerUtils;", "", "()V", "getPageName", "", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/TMSInstance;", "getSPMCNT", "getUTPageProperties", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "getUTParams", "Lcom/alibaba/fastjson/JSONObject;", "updateDefaultPageUTParam", "", "themis_kernel_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
public final class TMSUserTrackerUtils {

    @NotNull
    public static final TMSUserTrackerUtils INSTANCE = new TMSUserTrackerUtils();

    @JvmStatic
    @NotNull
    public static final HashMap<String, String> getUTPageProperties(@Nullable TMSInstance instance) {
        String str = instance == null ? null : instance.mTraceId;
        String url = instance == null ? null : instance.getUrl();
        String appId = instance != null ? instance.getAppId() : null;
        HashMap<String, String> map = new HashMap<>();
        map.put("miniapp_id", appId);
        map.put("miniapp_trace_id", str);
        map.put("miniapp_ori_url", url);
        map.put("miniapp_type", "miniapp");
        map.put("pageName", getPageName(instance));
        map.put("name", getPageName(instance));
        map.put("spm-cnt", INSTANCE.getSPMCNT(instance));
        return map;
    }

    @JvmStatic
    @NotNull
    public static final JSONObject getUTParams(@Nullable TMSInstance instance) {
        String str = instance == null ? null : instance.mTraceId;
        String url = instance == null ? null : instance.getUrl();
        String appId = instance != null ? instance.getAppId() : null;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("miniapp_id", appId);
        jSONObject.put("miniapp_ori_url", url);
        jSONObject.put("miniapp_trace_id", str);
        jSONObject.put("miniapp_type", "miniapp");
        return jSONObject;
    }

    @JvmStatic
    @NotNull
    public static final String getPageName(@Nullable TMSInstance instance) {
        if (instance == null) {
            return "";
        }
        if (instance.getSolutionType() != TMSSolutionType.MINIGAME) {
            return "TMS";
        }
        return "hdkf_" + ((Object) instance.getAppId()) + ".home";
    }

    @NotNull
    public final String getSPMCNT(@Nullable TMSInstance instance) {
        String urlParamByKey;
        if (instance == null) {
            return "";
        }
        String urlParamByKey2 = "MiniApp_" + ((Object) instance.getAppId()) + ".pages_index_index.0.0";
        if (TMSConfigUtils.enableAutoSPM() && (urlParamByKey = TMSUrlUtils.getUrlParamByKey(instance.getUrl(), UTConstans.Args.UT_SPM)) != null && urlParamByKey.length() != 0) {
            urlParamByKey2 = TMSUrlUtils.getUrlParamByKey(instance.getUrl(), UTConstans.Args.UT_SPM);
            Intrinsics.checkNotNullExpressionValue(urlParamByKey2, "getUrlParamByKey(instance.url, \"spm\")");
        } else if (instance.getSolutionType() == TMSSolutionType.MINIGAME) {
            urlParamByKey2 = "hdkf_" + ((Object) instance.getAppId()) + ".home.0.0";
        }
        TMSLogger.m78603e("TMSUserTrackerUtils", Intrinsics.stringPlus("spm:", urlParamByKey2));
        return urlParamByKey2;
    }

    @JvmStatic
    public static final void updateDefaultPageUTParam(@NotNull TMSInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Activity activity = instance.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "instance.activity");
        IUserTrackerAdapter iUserTrackerAdapter = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
        if (iUserTrackerAdapter != null) {
            iUserTrackerAdapter.updatePageProperties(activity, getUTPageProperties(instance));
        }
        IUserTrackerAdapter iUserTrackerAdapter2 = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
        if (iUserTrackerAdapter2 != null) {
            iUserTrackerAdapter2.updatePageUtParam(activity, getUTParams(instance));
        }
        IUserTrackerAdapter iUserTrackerAdapter3 = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
        if (iUserTrackerAdapter3 != null) {
            iUserTrackerAdapter3.updatePageName(activity, getPageName(instance));
        }
        IUserTrackerAdapter iUserTrackerAdapter4 = (IUserTrackerAdapter) TMSAdapterManager.get(IUserTrackerAdapter.class);
        if (iUserTrackerAdapter4 == null) {
            return;
        }
        iUserTrackerAdapter4.updatePageUrl(activity, instance.getUrl());
    }
}

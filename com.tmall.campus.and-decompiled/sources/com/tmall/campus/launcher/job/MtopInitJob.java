package com.tmall.campus.launcher.job;

import android.content.Context;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.mtop.SsrAdapter;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.launcher.mtop.BizFilterManager;
import com.tmall.campus.launcher.mtop.FixInnerMtopInitTask;
import com.tmall.campus.launcher.mtop.SessionInvalidProcessor;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.campus.webview.mtop.SiteRequestInterceptor;
import com.tmall.ighw.wireless.task.annotations.Task;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopAccountSiteUtils;
import mtopsdk.mtop.intf.MtopSetting;

/* JADX INFO: compiled from: MtopInitJob.kt */
/* JADX INFO: loaded from: classes7.dex */
@Task(keyJob = true, name = "mtop", priority = 2, procNamePattern = "[a-zA-Z.]+")
@Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/launcher/job/MtopInitJob;", "Ljava/lang/Runnable;", "()V", "fixOnlineFilter", "", MUSConfig.INSTANCE, "Lmtopsdk/mtop/intf/Mtop;", "initMtopSettings", "instanceId", "", "injectMtopCampusHeader", "campusInstance", "run", "switchEnv", "Companion", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MtopInitJob implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Context appContext = AppInfo.getAppContext();
        String ttid = AppInfo.getTTID();
        initMtopSettings(Mtop.InterfaceC25476Id.INNER);
        initMtopSettings("taobao");
        MtopSetting.registerWVRequestInterceptor(new SiteRequestInterceptor());
        Mtop mtopInstance = Mtop.instance(Mtop.InterfaceC25476Id.INNER, appContext, ttid);
        Intrinsics.checkNotNull(mtopInstance);
        switchEnv(mtopInstance);
        MtopAccountSiteUtils.bindInstanceId(Mtop.InterfaceC25476Id.INNER, "tmall-campus");
        FixInnerMtopInitTask.doFix(mtopInstance, SessionInvalidProcessor.INSTANCE);
        mtopInstance.registerTtid(AppInfo.getTTID());
        Map<String, String> mtopGlobalHeaders = mtopInstance.getMtopConfig().mtopGlobalHeaders;
        Intrinsics.checkNotNullExpressionValue(mtopGlobalHeaders, "mtopGlobalHeaders");
        mtopGlobalHeaders.put("x-platform", "android");
        if (AppInfo.INSTANCE.isInnerAshEnable()) {
            Map<String, String> mtopGlobalHeaders2 = mtopInstance.getMtopConfig().mtopGlobalHeaders;
            Intrinsics.checkNotNullExpressionValue(mtopGlobalHeaders2, "mtopGlobalHeaders");
            mtopGlobalHeaders2.put("x-air-grey", "true");
            Logger.d$default(Logger.INSTANCE, "MtopInitJob", "x-air-grey: true", null, 4, null);
        }
        injectMtopCampusHeader(mtopInstance);
        Mtop mtopInstance2 = Mtop.instance("taobao", appContext, ttid, 0);
        Intrinsics.checkNotNullExpressionValue(mtopInstance2, "instance(...)");
        MtopAccountSiteUtils.bindInstanceId("taobao", "taobao");
        FixInnerMtopInitTask.doFix(mtopInstance2, null);
        switchEnv(mtopInstance2);
        fixOnlineFilter(mtopInstance);
        fixOnlineFilter(mtopInstance2);
        SsrAdapter.init(appContext);
        Logger.d$default(Logger.INSTANCE, "MtopInitJob", "mtop init task finish!", null, 4, null);
    }

    public final void injectMtopCampusHeader(Mtop campusInstance) {
        CampusInfo campusInfo = SchoolUtils.INSTANCE.parseCampusInfo((String) KVPreferences.INSTANCE.get("campus", ""));
        if (campusInfo != null) {
            Map<String, String> mtopGlobalHeaders = campusInstance.getMtopConfig().mtopGlobalHeaders;
            Intrinsics.checkNotNullExpressionValue(mtopGlobalHeaders, "mtopGlobalHeaders");
            mtopGlobalHeaders.put("x-campus-id", campusInfo.getId());
        }
    }

    public final void switchEnv(Mtop instance) {
        int env = AppInfo.INSTANCE.getEnv();
        EnvModeEnum envModeEnum = EnvModeEnum.PREPARE;
        if (env == envModeEnum.getEnvMode()) {
            instance.switchEnvMode(envModeEnum);
            return;
        }
        EnvModeEnum envModeEnum2 = EnvModeEnum.TEST;
        if (env == envModeEnum2.getEnvMode()) {
            instance.switchEnvMode(envModeEnum2);
        } else {
            Logger.d$default(Logger.INSTANCE, "MtopInitJob", "online env, no need switch.", null, 4, null);
        }
    }

    public final void initMtopSettings(String instanceId) {
        MtopSetting.setAppVersion(instanceId, AppInfo.INSTANCE.getAppVersionName());
        MtopSetting.setAppKeyIndex(instanceId, 0, 1);
    }

    public final void fixOnlineFilter(Mtop instance) {
        while (!(instance.getMtopConfig().filterManager instanceof BizFilterManager)) {
            instance.getMtopConfig().filterManager = new BizFilterManager(SessionInvalidProcessor.INSTANCE);
            Logger.w$default(Logger.INSTANCE, "MtopInitJob", "fix online mtop instance filter!", null, 4, null);
        }
    }
}

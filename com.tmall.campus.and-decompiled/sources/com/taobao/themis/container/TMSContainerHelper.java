package com.taobao.themis.container;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ViewGroup;
import com.alibaba.fastjson.JSONObject;
import com.huawei.hms.actions.SearchIntents;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.monitor.procedure.ProcedureManagerProxy;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.container.p1474ui.splash.ISplashView;
import com.taobao.themis.kernel.entity.InstanceStartParams;
import com.taobao.themis.kernel.manager.TMSInstanceManager;
import com.taobao.themis.kernel.monitor.IPerformanceMonitor;
import com.taobao.themis.kernel.monitor.IRumPerformanceMonitor;
import com.taobao.themis.kernel.page.ITMSPageManager;
import com.taobao.themis.kernel.solution.TMSBaseSolution;
import com.taobao.themis.kernel.solution.TMSSolutionFactory;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSABTestUtils;
import com.taobao.themis.kernel.utils.TMSAssertUtils;
import com.taobao.themis.kernel.utils.TMSFragmentSwitchUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.utils.TMSCommonUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import com.unionpay.tsmservice.mini.data.Constant;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSContainerHelper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86442d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010)\u001a\u00020(\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-¢\u0006\u0004\bK\u0010LJ!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0014\u001a\u00020\r2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0006H%¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010!\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b&\u0010'R\u001a\u0010)\u001a\u00020(8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0016\u0010.\u001a\u0004\u0018\u00010-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0011\"\u0004\b3\u00104R\u0018\u00106\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R$\u00108\u001a\u0004\u0018\u00010%8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010>\u001a\u0004\u0018\u00010\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010E\u001a\u00020D8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010J¨\u0006M"}, m86443d2 = {"Lcom/taobao/themis/container/TMSContainerHelper;", "Lcom/taobao/themis/container/IContainerHelper;", "", "url", "Lcom/alibaba/fastjson/JSONObject;", "extraData", "Lcom/taobao/themis/kernel/TMSInstance;", "init", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)Lcom/taobao/themis/kernel/TMSInstance;", "Lcom/taobao/themis/kernel/solution/TMSSolutionType;", "solutionType", "Lcom/taobao/themis/kernel/TMSInstance$IRenderListener;", "renderListener", "", "launch", "(Lcom/taobao/themis/kernel/solution/TMSSolutionType;Lcom/taobao/themis/kernel/TMSInstance$IRenderListener;)V", "getTMSInstance", "()Lcom/taobao/themis/kernel/TMSInstance;", "", "monitorData", "updateMonitorPoint", "(Ljava/util/Map;)V", MessageID.onDestroy, "()V", MUSConfig.INSTANCE, "Lcom/taobao/themis/kernel/page/ITMSPageManager;", "createPageManager", "(Lcom/taobao/themis/kernel/TMSInstance;)Lcom/taobao/themis/kernel/page/ITMSPageManager;", "", "requestCode", Constant.KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", ProtocolConst.KEY_RELOAD, "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)V", "Lcom/taobao/themis/kernel/entity/InstanceStartParams;", "setupParams", "(Ljava/lang/String;Lcom/alibaba/fastjson/JSONObject;)Lcom/taobao/themis/kernel/entity/InstanceStartParams;", "Landroid/app/Activity;", "mActivity", "Landroid/app/Activity;", "getMActivity", "()Landroid/app/Activity;", "Landroid/view/ViewGroup;", "mSplashViewContainer", "Landroid/view/ViewGroup;", "mInstance", "Lcom/taobao/themis/kernel/TMSInstance;", "getMInstance", "setMInstance", "(Lcom/taobao/themis/kernel/TMSInstance;)V", "Lcom/taobao/themis/kernel/TMSInstance$ILaunchListener;", "mLaunchListener", "Lcom/taobao/themis/kernel/TMSInstance$ILaunchListener;", "mStartParams", "Lcom/taobao/themis/kernel/entity/InstanceStartParams;", "getMStartParams", "()Lcom/taobao/themis/kernel/entity/InstanceStartParams;", "setMStartParams", "(Lcom/taobao/themis/kernel/entity/InstanceStartParams;)V", "mSolutionType", "Lcom/taobao/themis/kernel/solution/TMSSolutionType;", "getMSolutionType", "()Lcom/taobao/themis/kernel/solution/TMSSolutionType;", "setMSolutionType", "(Lcom/taobao/themis/kernel/solution/TMSSolutionType;)V", "", "disableActivityFinish", "Z", "getDisableActivityFinish", "()Z", "setDisableActivityFinish", "(Z)V", "<init>", "(Landroid/app/Activity;Landroid/view/ViewGroup;)V", "themis_container_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public abstract class TMSContainerHelper implements IContainerHelper {
    public boolean disableActivityFinish;

    @NotNull
    public final Activity mActivity;

    @Nullable
    public TMSInstance mInstance;

    @Nullable
    public TMSInstance.ILaunchListener mLaunchListener;

    @Nullable
    public TMSSolutionType mSolutionType;

    @Nullable
    public final ViewGroup mSplashViewContainer;

    @Nullable
    public InstanceStartParams mStartParams;

    @NotNull
    public abstract ITMSPageManager createPageManager(@NotNull TMSInstance instance);

    public TMSContainerHelper(@NotNull Activity mActivity, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        this.mActivity = mActivity;
        this.mSplashViewContainer = viewGroup;
    }

    @NotNull
    public final Activity getMActivity() {
        return this.mActivity;
    }

    @Nullable
    public final TMSInstance getMInstance() {
        return this.mInstance;
    }

    public final void setMStartParams(@Nullable InstanceStartParams instanceStartParams) {
        this.mStartParams = instanceStartParams;
    }

    public final boolean getDisableActivityFinish() {
        return this.disableActivityFinish;
    }

    public final InstanceStartParams setupParams(String url, JSONObject extraData) {
        String queryParameter;
        Uri url2 = TMSUrlUtils.parseUrl(url);
        Bundle bundle = new Bundle();
        Set<String> queryParameterNames = url2.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
        for (String str : queryParameterNames) {
            if (!Intrinsics.areEqual(str, SearchIntents.EXTRA_QUERY) && (queryParameter = url2.getQueryParameter(str)) != null) {
                bundle.putString(str, queryParameter);
            }
        }
        Bundle bundle2 = new Bundle();
        String queryParameter2 = url2.getQueryParameter(SearchIntents.EXTRA_QUERY);
        if (queryParameter2 != null) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) queryParameter2, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 2) {
                    bundle2.putString((String) listSplit$default.get(0), (String) listSplit$default.get(1));
                }
            }
        }
        if (extraData != null) {
            return new InstanceStartParams(url, bundle, bundle2, extraData);
        }
        return new InstanceStartParams(url, bundle, bundle2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TMSInstance init(@NotNull String url, @Nullable JSONObject extraData) {
        TMSInstance tMSInstanceCreateInstance;
        Intrinsics.checkNotNullParameter(url, "url");
        long jCurrentTimeMillis = System.currentTimeMillis();
        InstanceStartParams instanceStartParams = setupParams(url, extraData);
        setMStartParams(instanceStartParams);
        if (TMSABTestUtils.getEnableTMSLaunchNG(this.mActivity).getIsExperimentGroup()) {
            if ((extraData == null ? null : extraData.get("tms_instance_id")) != null) {
                TMSAssertUtils tMSAssertUtils = TMSAssertUtils.INSTANCE;
                tMSInstanceCreateInstance = TMSInstanceManager.findInstanceById(extraData.getString("tms_instance_id"));
                Intrinsics.checkNotNull(tMSInstanceCreateInstance);
                tMSInstanceCreateInstance.getLaunchMonitorData().addExtra("isLauncherNG", "true");
            }
        } else {
            tMSInstanceCreateInstance = TMSInstanceManager.createInstance(this.mActivity, instanceStartParams, getContainerType());
        }
        this.mInstance = tMSInstanceCreateInstance;
        if (TMSInstanceExtKt.enableLaunchNG(tMSInstanceCreateInstance)) {
            tMSInstanceCreateInstance.setPageManager(createPageManager(tMSInstanceCreateInstance));
            if (tMSInstanceCreateInstance.getActivityOrNull() == null) {
                tMSInstanceCreateInstance.bindActivity(this.mActivity);
            }
        }
        tMSInstanceCreateInstance.setData(TMSContainerHelper.class, this);
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(tMSInstanceCreateInstance);
        if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
            iRumPerformanceMonitorRumPerformanceMonitor.addPoint("instanceInitStart", jCurrentTimeMillis);
        }
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor2 = CommonExtKt.rumPerformanceMonitor(tMSInstanceCreateInstance);
        if (iRumPerformanceMonitorRumPerformanceMonitor2 != null) {
            iRumPerformanceMonitorRumPerformanceMonitor2.addPoint("instanceInitEnd");
        }
        return tMSInstanceCreateInstance;
    }

    @Override // com.taobao.themis.container.IContainerHelper
    public void launch(@Nullable TMSSolutionType solutionType, @Nullable TMSInstance.IRenderListener renderListener) {
        TMSInstance tMSInstance = this.mInstance;
        if (tMSInstance == null) {
            return;
        }
        this.mSolutionType = solutionType;
        if (TMSInstanceExtKt.enableLaunchNG(tMSInstance)) {
            tMSInstance.registerRenderListener(renderListener);
            if (this.mSplashViewContainer != null) {
                tMSInstance.getSolution().createSplashView(this.mSplashViewContainer);
            }
            ISplashView splashView = tMSInstance.getSolution().getSplashView();
            if (splashView != null) {
                splashView.showLaunch();
            }
        } else {
            tMSInstance.setPageManager(createPageManager(tMSInstance));
            tMSInstance.registerRenderListener(renderListener);
            TMSBaseSolution tMSBaseSolutionCreateSolution = TMSSolutionFactory.createSolution(tMSInstance, solutionType);
            if (tMSBaseSolutionCreateSolution == null) {
                return;
            }
            ViewGroup viewGroup = this.mSplashViewContainer;
            if (viewGroup != null) {
                tMSBaseSolutionCreateSolution.createSplashView(viewGroup);
            }
            tMSInstance.setSolution(tMSBaseSolutionCreateSolution);
            ISplashView splashView2 = tMSBaseSolutionCreateSolution.getSplashView();
            if (splashView2 != null) {
                splashView2.showLaunch();
            }
            TMSInstance.ILaunchListener launchListener = tMSBaseSolutionCreateSolution.getLaunchListener();
            this.mLaunchListener = launchListener;
            if (launchListener != null) {
                launchListener.beforeLaunch();
            }
            tMSInstance.startLaunch(this.mLaunchListener);
        }
        IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(tMSInstance);
        if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
            iRumPerformanceMonitorRumPerformanceMonitor.addPoint("pageCreateEnd");
        }
        IPerformanceMonitor performanceMonitor = tMSInstance.getPerformanceMonitor();
        Activity activity = tMSInstance.getActivity();
        Intrinsics.checkNotNullExpressionValue(activity, "instance.activity");
        Uri url = TMSUrlUtils.parseUrl(tMSInstance.getUrl());
        Intrinsics.checkNotNullExpressionValue(url, "parseUrl(instance.url)");
        performanceMonitor.onProperty("getUseHomeFragmentAB", TMSFragmentSwitchUtils.getEnterFragmentAB(activity, url).getGroupName());
    }

    @Nullable
    public final TMSInstance getTMSInstance() {
        return this.mInstance;
    }

    public final void updateMonitorPoint(@NotNull Map<String, String> monitorData) {
        Intrinsics.checkNotNullParameter(monitorData, "monitorData");
        TMSInstance tMSInstance = this.mInstance;
        if (tMSInstance == null) {
            return;
        }
        if (monitorData.containsKey("containerStart")) {
            tMSInstance.getLaunchMonitorData().addPoint("containerStart", String.valueOf(monitorData.get("containerStart")));
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor = CommonExtKt.rumPerformanceMonitor(tMSInstance);
            if (iRumPerformanceMonitorRumPerformanceMonitor != null) {
                iRumPerformanceMonitorRumPerformanceMonitor.addPoint("containerStart", String.valueOf(monitorData.get("containerStart")));
            }
            ProcedureManagerProxy.PROXY.getLauncherProcedure().stage("TMS_appStart", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(String.valueOf(monitorData.get("containerStart"))));
        }
        if (monitorData.containsKey("recycledActivity")) {
            tMSInstance.getLaunchMonitorData().addExtra("recycledActivity", String.valueOf(monitorData.get("recycledActivity")));
        }
        if (monitorData.containsKey("containerOnCreate")) {
            tMSInstance.getLaunchMonitorData().addPoint("containerOnCreate", String.valueOf(monitorData.get("containerOnCreate")));
            IRumPerformanceMonitor iRumPerformanceMonitorRumPerformanceMonitor2 = CommonExtKt.rumPerformanceMonitor(tMSInstance);
            if (iRumPerformanceMonitorRumPerformanceMonitor2 != null) {
                iRumPerformanceMonitorRumPerformanceMonitor2.addPoint("containerOnCreate", String.valueOf(monitorData.get("containerOnCreate")));
            }
            ProcedureManagerProxy.PROXY.getLauncherProcedure().stage("containerOnCreate", TMSCommonUtils.convertSystemCurrentTimeToSystemUpTime(String.valueOf(monitorData.get("containerOnCreate"))));
        }
    }

    public void onDestroy() {
        TMSInstance tMSInstance = this.mInstance;
        if (tMSInstance == null) {
            return;
        }
        tMSInstance.destroy();
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        TMSInstance tMSInstance = this.mInstance;
        if (tMSInstance == null) {
            return;
        }
        tMSInstance.onActivityResult(requestCode, resultCode, data);
    }

    public void reload(@NotNull String url, @Nullable JSONObject extraData) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.disableActivityFinish = true;
        TMSInstance tMSInstance = this.mInstance;
        if (tMSInstance != null) {
            tMSInstance.destroy();
        }
        this.disableActivityFinish = false;
        init(url, extraData);
        launch(this.mSolutionType, null);
    }
}

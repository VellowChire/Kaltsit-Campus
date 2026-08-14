package com.taobao.themis.kernel;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.ability.TMSAbilityManager;
import com.taobao.themis.kernel.ability.TMSMegaEventManager;
import com.taobao.themis.kernel.adapter.IInstanceLifecycleAdapter;
import com.taobao.themis.kernel.adapter.IUserTrackerAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.ContainerModel;
import com.taobao.themis.kernel.container.context.PageContext;
import com.taobao.themis.kernel.container.p1474ui.IPageContainer;
import com.taobao.themis.kernel.entity.InstanceStartParams;
import com.taobao.themis.kernel.extension.instance.IAppLifeCycleExtension;
import com.taobao.themis.kernel.extension.instance.IExtension;
import com.taobao.themis.kernel.extension.page.IPageClosePageExtension;
import com.taobao.themis.kernel.extension.page.IVirtualPageExtension;
import com.taobao.themis.kernel.launcher.ITMSLaunchListener;
import com.taobao.themis.kernel.launcher.TMSBaseLauncher;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLoggerKt;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.manager.TMSInstanceManager;
import com.taobao.themis.kernel.metaInfo.TMSMetaInfoWrapper;
import com.taobao.themis.kernel.monitor.IPerformanceMonitor;
import com.taobao.themis.kernel.monitor.InstancePerformanceMonitor;
import com.taobao.themis.kernel.monitor.LaunchMonitorData;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.page.ITMSPageFactory;
import com.taobao.themis.kernel.page.ITMSPageManager;
import com.taobao.themis.kernel.page.PageExtKt;
import com.taobao.themis.kernel.render_factory.ITMSRenderFactory;
import com.taobao.themis.kernel.runtime.TMSRenderOptions;
import com.taobao.themis.kernel.solution.ITMSSolution;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.JSONExt;
import com.taobao.themis.kernel.utils.TMSAppInfoExtKt;
import com.taobao.themis.kernel.utils.TMSAssertUtils;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSInstanceExtKt;
import com.taobao.themis.utils.TMSCommonUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;

/* JADX INFO: loaded from: classes7.dex */
public class TMSInstance extends DataStore implements Node {
    public static final AtomicInteger sId = new AtomicInteger(0);
    public Activity mActivity;
    public String mAppId;
    public final Application mApplication;
    public final List<BindActivityListener> mBindActivityListeners;
    public TMSContainerType mContainerType;
    public final List<IExtension> mExtensions;

    @Nullable
    public TMSMetaInfoWrapper mFrameworkInfo;
    public final String mInstanceId;
    public volatile boolean mIsDestroy;
    public final LaunchMonitorData mLaunchMonitorData;
    public final List<LifeCycleListener> mLifeCycleListeners;

    @Nullable
    public TMSMetaInfoWrapper mMetaInfo;
    public ITMSPageManager mPageManager;
    public final IPerformanceMonitor mPerformanceMonitor;
    public final List<String> mRegisteredEvents = new ArrayList();
    public ITMSSolution mSolution;
    public final InstanceStartParams mStartParams;
    public final String mTraceId;
    public String mUrl;
    public final String uniAppId;

    public interface BindActivityListener {
        void onBindActivity(Activity activity);
    }

    public interface ILaunchListener {
        void beforeLaunch();

        void onLaunchSuccess();

        void onRenderSuccess();
    }

    public interface IRenderListener {
    }

    public interface LifeCycleListener {
        void onPause();

        void onResume();

        void onStart();

        void onStop();
    }

    public void registerRenderListener(IRenderListener iRenderListener) {
    }

    public void renderError(TMSError tMSError) {
    }

    public static /* synthetic */ IRenderListener access$000(TMSInstance tMSInstance) {
        tMSInstance.getClass();
        return null;
    }

    public TMSInstance(@NonNull Activity activity, @NonNull InstanceStartParams instanceStartParams, TMSContainerType tMSContainerType) {
        LaunchMonitorData launchMonitorData = new LaunchMonitorData();
        this.mLaunchMonitorData = launchMonitorData;
        this.mPerformanceMonitor = new InstancePerformanceMonitor();
        this.mExtensions = new CopyOnWriteArrayList();
        this.mContainerType = TMSContainerType.GENERIC;
        this.mLifeCycleListeners = new CopyOnWriteArrayList();
        this.mBindActivityListeners = new CopyOnWriteArrayList();
        this.mIsDestroy = false;
        this.mStartParams = instanceStartParams;
        this.mInstanceId = "instance_" + sId.incrementAndGet();
        this.mAppId = instanceStartParams.getAppId();
        this.uniAppId = instanceStartParams.getUniAppId();
        this.mUrl = instanceStartParams.getStartUrl();
        this.mActivity = activity;
        this.mApplication = activity.getApplication();
        this.mTraceId = makeTraceId();
        this.mContainerType = tMSContainerType;
        launchMonitorData.addPoint("instanceCreate");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", (Object) this.mUrl);
        jSONObject.put("extraPrams", (Object) instanceStartParams.getExtraData());
        IInstanceLifecycleAdapter iInstanceLifecycleAdapter = (IInstanceLifecycleAdapter) TMSAdapterManager.get(IInstanceLifecycleAdapter.class);
        if (iInstanceLifecycleAdapter != null) {
            iInstanceLifecycleAdapter.onCreate(this);
        }
        TMSRemoteLogger.m78617i("Themis/Instance", "ON_INIT", "", TMSRemoteLoggerKt.getLogTraceId(this), jSONObject);
    }

    public TMSInstance() {
        LaunchMonitorData launchMonitorData = new LaunchMonitorData();
        this.mLaunchMonitorData = launchMonitorData;
        this.mPerformanceMonitor = new InstancePerformanceMonitor();
        this.mExtensions = new CopyOnWriteArrayList();
        this.mContainerType = TMSContainerType.GENERIC;
        this.mLifeCycleListeners = new CopyOnWriteArrayList();
        this.mBindActivityListeners = new CopyOnWriteArrayList();
        this.mIsDestroy = false;
        this.mActivity = null;
        this.mApplication = null;
        this.mStartParams = new InstanceStartParams("", new Bundle(), new Bundle());
        this.mInstanceId = "instance_" + sId.incrementAndGet();
        this.uniAppId = "";
        this.mTraceId = makeTraceId();
        this.mContainerType = TMSContainerType.EMBEDDED;
        launchMonitorData.addPoint("instanceCreate");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", (Object) "https://framework");
        TMSRemoteLogger.m78617i("Themis/Instance", "ON_INIT", "", TMSRemoteLoggerKt.getLogTraceId(this), jSONObject);
    }

    public final String makeTraceId() {
        String utdid = ((IUserTrackerAdapter) TMSAdapterManager.getNotNull(IUserTrackerAdapter.class)).getUtdid(this.mActivity);
        if (TextUtils.isEmpty(utdid)) {
            utdid = String.valueOf(Math.random() * 100000.0d);
        }
        return TMSCommonUtils.stringToMD5(utdid + this.mAppId + System.currentTimeMillis());
    }

    public void setPageManager(@NonNull ITMSPageManager iTMSPageManager) {
        this.mPageManager = iTMSPageManager;
        if (getData(ITMSPage.class) != null) {
            this.mPageManager.pushPage((ITMSPage) getData(ITMSPage.class));
        }
    }

    @NonNull
    public ITMSPageManager getPageManager() {
        return this.mPageManager;
    }

    @Deprecated
    public void startLaunch(final ILaunchListener iLaunchListener) {
        TMSBaseLauncher launcher = this.mSolution.getLauncher();
        final String strGenerateSubTraceId = TMSRemoteLogger.generateSubTraceId(TMSRemoteLoggerKt.getLogTraceId(this));
        TMSRemoteLogger.m78617i("Themis/Launch", "ON_INIT", TMSRemoteLoggerKt.getLogTraceId(this), strGenerateSubTraceId, JSONExt.buildJSONObject(new Pair("url", this.mUrl), new Pair("instanceId", this.mInstanceId), new Pair(AtomString.ATOM_class, launcher.getClass().getSimpleName())));
        TMSRemoteLogger.m78617i("Themis/Launch", "ON_START", TMSRemoteLoggerKt.getLogTraceId(this), strGenerateSubTraceId, new JSONObject());
        launcher.start(new ITMSLaunchListener() { // from class: com.taobao.themis.kernel.TMSInstance.1
            @Override // com.taobao.themis.kernel.launcher.ITMSLaunchListener
            public void onLaunchSuccess() {
                ILaunchListener iLaunchListener2 = iLaunchListener;
                if (iLaunchListener2 != null) {
                    iLaunchListener2.onLaunchSuccess();
                }
                TMSInstance.access$000(TMSInstance.this);
                new JSONObject();
                String logTraceId = TMSRemoteLoggerKt.getLogTraceId(TMSInstance.this);
                String str = strGenerateSubTraceId;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = new Pair("solution", TMSInstance.this.getSolutionType().name());
                pairArr[1] = new Pair("appName", TMSAppInfoExtKt.getAppName(TMSInstance.this));
                pairArr[2] = new Pair("appId", TMSInstanceExtKt.isTinyApp(TMSInstance.this) ? TMSInstance.this.mAppId : TMSInstance.this.uniAppId);
                TMSRemoteLogger.m78617i("Themis/Launch", "ON_FINISH", logTraceId, str, JSONExt.buildJSONObject(pairArr));
            }

            @Override // com.taobao.themis.kernel.launcher.ITMSLaunchListener
            public void onRenderReady() {
                TMSInstance.access$000(TMSInstance.this);
            }

            @Override // com.taobao.themis.kernel.launcher.ITMSLaunchListener
            public void onRenderSuccess() {
                ILaunchListener iLaunchListener2 = iLaunchListener;
                if (iLaunchListener2 != null) {
                    iLaunchListener2.onRenderSuccess();
                }
                TMSInstance.access$000(TMSInstance.this);
            }

            @Override // com.taobao.themis.kernel.launcher.ITMSLaunchListener
            public void onLaunchError(TMSError tMSError) {
                boolean z;
                TMSInstance.this.mLaunchMonitorData.setErrorCode(tMSError.errorCode);
                TMSInstance.this.mLaunchMonitorData.setErrorMessage(tMSError.errorMsg);
                TMSInstance.this.mLaunchMonitorData.commit(TMSInstance.this);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errorCode", (Object) tMSError.errorCode);
                jSONObject.put(MediationConstant.KEY_ERROR_MSG, (Object) tMSError.errorMsg);
                TMSRemoteLogger.criticalError("Themis/Launch", "ON_ERROR", TMSRemoteLoggerKt.getLogTraceId(TMSInstance.this), strGenerateSubTraceId, tMSError.errorCode, tMSError.errorMsg, null);
                if (TMSConfigUtils.enableDowngradeUniAppWhenMainfestHasError() && TMSContainerType.GENERIC.equals(TMSInstance.this.getContainerType()) && TMSInstance.this.mSolution.getSolutionType() == TMSSolutionType.UNIAPP && (tMSError.errorCode.startsWith("TMS_ERR_MT_") || tMSError.errorCode.equals(TMSError.TMS_ERR_CAN_NOT_CREATE_PAGE.errorCode))) {
                    TMSInstanceExtKt.downgradeUniApp(TMSInstance.this);
                    z = false;
                } else {
                    z = true;
                }
                if (TMSInstance.this.mSolution != null && TMSInstance.this.mSolution.getSplashView() != null && z) {
                    TMSInstance.this.mSolution.getSplashView().onLaunchError(tMSError, null);
                }
                TMSInstance.access$000(TMSInstance.this);
            }
        });
    }

    public void showErrorView(TMSError tMSError) {
        ITMSPage topPage;
        PageContext pageContext;
        IPageContainer pageContainer;
        ITMSSolution iTMSSolution = this.mSolution;
        if (iTMSSolution != null && iTMSSolution.getSplashView() != null) {
            this.mSolution.getSplashView().onLaunchError(tMSError, null);
        }
        ITMSSolution iTMSSolution2 = this.mSolution;
        if (iTMSSolution2 != null && iTMSSolution2.getSolutionType() == TMSSolutionType.WEB_SINGLE_PAGE && (topPage = this.mPageManager.getTopPage()) != null && (pageContext = topPage.getPageContext()) != null && (pageContainer = pageContext.getPageContainer()) != null) {
            pageContainer.showErrorView(tMSError);
        }
        try {
            this.mLaunchMonitorData.setErrorCode(tMSError.errorCode);
            this.mLaunchMonitorData.setErrorMessage(tMSError.errorMsg);
            this.mLaunchMonitorData.commit(this);
        } catch (Throwable th) {
            TMSLogger.m78605e("TMSInstance", th);
        }
    }

    public void reload(TMSRenderOptions tMSRenderOptions) {
        ITMSSolution iTMSSolution = this.mSolution;
        if (iTMSSolution != null) {
            iTMSSolution.reload(tMSRenderOptions);
        }
    }

    public void reload() {
        ITMSSolution iTMSSolution = this.mSolution;
        if (iTMSSolution != null) {
            iTMSSolution.reload(null);
        }
    }

    public void hideErrorView() {
        ITMSSolution iTMSSolution = this.mSolution;
        if (iTMSSolution == null || iTMSSolution.getSplashView() == null) {
            return;
        }
        this.mSolution.getSplashView().exit();
    }

    public void setSolution(@NonNull ITMSSolution iTMSSolution) {
        this.mSolution = iTMSSolution;
        List<IExtension> instanceExtension = iTMSSolution.getInstanceExtension();
        if (instanceExtension != null) {
            Iterator<IExtension> it = instanceExtension.iterator();
            while (it.hasNext()) {
                registerExtension(it.next());
            }
        }
    }

    @NonNull
    public ITMSRenderFactory getRenderFactory() {
        return this.mSolution.getRenderFactory();
    }

    @NonNull
    public ITMSPageFactory getPageFactory() {
        return this.mSolution.getPageFactory();
    }

    public String getInstanceId() {
        return this.mInstanceId;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public String getUniAppId() {
        return this.uniAppId;
    }

    public TMSSolutionType getSolutionType() {
        ITMSSolution iTMSSolution = this.mSolution;
        if (iTMSSolution != null) {
            return iTMSSolution.getSolutionType();
        }
        return TMSSolutionType.getType(this);
    }

    public ITMSSolution getSolution() {
        return this.mSolution;
    }

    public void setMetaInfo(TMSMetaInfoWrapper tMSMetaInfoWrapper) {
        this.mMetaInfo = tMSMetaInfoWrapper;
        if (tMSMetaInfoWrapper != null && TMSInstanceExtKt.isTinyApp(this)) {
            this.mAppId = tMSMetaInfoWrapper.getAppId();
        }
    }

    @NonNull
    public LaunchMonitorData getLaunchMonitorData() {
        return this.mLaunchMonitorData;
    }

    @NonNull
    public IPerformanceMonitor getPerformanceMonitor() {
        return this.mPerformanceMonitor;
    }

    @Nullable
    public TMSMetaInfoWrapper getMetaInfo() {
        return this.mMetaInfo;
    }

    @Nullable
    public TMSMetaInfoWrapper getFrameworkInfo() {
        return this.mFrameworkInfo;
    }

    @Nullable
    public ContainerModel getContainerModel() {
        return this.mSolution.getContainerModel();
    }

    @NonNull
    public Activity getActivity() {
        TMSAssertUtils.assertJava(this.mActivity != null, "activity is null");
        return this.mActivity;
    }

    @Nullable
    public Activity getActivityOrNull() {
        return this.mActivity;
    }

    public void getActivityAsync(BindActivityListener bindActivityListener) {
        if (this.mActivity != null) {
            bindActivityListener.onBindActivity(getActivity());
        } else {
            this.mBindActivityListeners.add(bindActivityListener);
        }
    }

    public void bindActivity(Activity activity) {
        TMSAssertUtils.assertJava(this.mActivity == null, "activity has been set");
        this.mActivity = activity;
        Iterator<BindActivityListener> it = this.mBindActivityListeners.iterator();
        while (it.hasNext()) {
            it.next().onBindActivity(getActivity());
        }
    }

    public Application getApplication() {
        TMSAssertUtils.assertJava(this.mApplication != null, "application is null");
        return this.mApplication;
    }

    @Override // com.taobao.themis.kernel.Node
    public String getToken() {
        return this.mInstanceId;
    }

    public TMSContainerType getContainerType() {
        return this.mContainerType;
    }

    public void onNodeExit() {
        TMSAbilityManager.getInstance().onNodeExit(this);
    }

    public boolean backPressed(@NonNull TMSBackPressedType tMSBackPressedType) {
        ITMSPageManager iTMSPageManager = this.mPageManager;
        if (iTMSPageManager == null) {
            return false;
        }
        ITMSPage topPage = iTMSPageManager.getTopPage();
        if (topPage == null) {
            TMSLogger.m78603e("TMSInstance", "can't find current top active page");
            return false;
        }
        if (TMSConfigUtils.enableUseGetRealPage()) {
            topPage = IVirtualPageExtension.Companion.getRealPage(this.mPageManager.getTopPage());
        }
        if (topPage == null) {
            TMSLogger.m78603e("TMSInstance", "can't find current top active page");
            return false;
        }
        IPageClosePageExtension iPageClosePageExtension = (IPageClosePageExtension) topPage.getExtension(IPageClosePageExtension.class);
        if (iPageClosePageExtension != null && iPageClosePageExtension.onBackPressed(tMSBackPressedType)) {
            return true;
        }
        if (PageExtKt.isHomePage(topPage) && TMSConfigUtils.checkCloseWindowAccessList(this.mAppId) && this.mRegisteredEvents.contains("closeWindow") && this.mPageManager.getAlivePageCount() == 1) {
            TMSLogger.m78606i("TMSInstance", "can't backPressed due to closeWindow event");
            topPage.sendEventToRenderOld("closeWindow", new JSONObject());
            return true;
        }
        return this.mPageManager.popPage(true);
    }

    @NonNull
    public InstanceStartParams getStartParams() {
        return this.mStartParams;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (getPageManager().getTopPage() != null) {
            getPageManager().getTopPage().onActivityResult(i, i2, intent);
        }
    }

    public void start() {
        IInstanceLifecycleAdapter iInstanceLifecycleAdapter = (IInstanceLifecycleAdapter) TMSAdapterManager.get(IInstanceLifecycleAdapter.class);
        if (iInstanceLifecycleAdapter != null) {
            iInstanceLifecycleAdapter.onStart(this);
        }
        Iterator<LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
        IAppLifeCycleExtension iAppLifeCycleExtension = (IAppLifeCycleExtension) getExtension(IAppLifeCycleExtension.class);
        if (iAppLifeCycleExtension != null) {
            iAppLifeCycleExtension.onStart();
        }
    }

    public void pause() {
        IInstanceLifecycleAdapter iInstanceLifecycleAdapter = (IInstanceLifecycleAdapter) TMSAdapterManager.get(IInstanceLifecycleAdapter.class);
        if (iInstanceLifecycleAdapter != null) {
            iInstanceLifecycleAdapter.onPause(this);
        }
        Iterator<LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
        IAppLifeCycleExtension iAppLifeCycleExtension = (IAppLifeCycleExtension) getExtension(IAppLifeCycleExtension.class);
        if (iAppLifeCycleExtension != null) {
            iAppLifeCycleExtension.onPause();
        }
    }

    public void resume() {
        IInstanceLifecycleAdapter iInstanceLifecycleAdapter = (IInstanceLifecycleAdapter) TMSAdapterManager.get(IInstanceLifecycleAdapter.class);
        if (iInstanceLifecycleAdapter != null) {
            iInstanceLifecycleAdapter.onResume(this);
        }
        Iterator<LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
        IAppLifeCycleExtension iAppLifeCycleExtension = (IAppLifeCycleExtension) getExtension(IAppLifeCycleExtension.class);
        if (iAppLifeCycleExtension != null) {
            iAppLifeCycleExtension.onResume();
        }
    }

    public void stop() {
        IInstanceLifecycleAdapter iInstanceLifecycleAdapter = (IInstanceLifecycleAdapter) TMSAdapterManager.get(IInstanceLifecycleAdapter.class);
        if (iInstanceLifecycleAdapter != null) {
            iInstanceLifecycleAdapter.onStop(this);
        }
        Iterator<LifeCycleListener> it = this.mLifeCycleListeners.iterator();
        while (it.hasNext()) {
            it.next().onStop();
        }
        IAppLifeCycleExtension iAppLifeCycleExtension = (IAppLifeCycleExtension) getExtension(IAppLifeCycleExtension.class);
        if (iAppLifeCycleExtension != null) {
            iAppLifeCycleExtension.onStop();
        }
    }

    public void registerExtension(@NonNull IExtension iExtension) {
        this.mExtensions.add(iExtension);
        iExtension.onRegister(this);
    }

    public void addLifecycleListener(LifeCycleListener lifeCycleListener) {
        this.mLifeCycleListeners.add(lifeCycleListener);
    }

    @Nullable
    public <T> T getExtension(Class<T> cls) {
        Iterator<IExtension> it = this.mExtensions.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (cls.isInstance(t)) {
                return t;
            }
        }
        return null;
    }

    public void destroy() {
        if (this.mIsDestroy) {
            return;
        }
        this.mIsDestroy = true;
        onNodeExit();
        TMSLogger.m78606i("TMSInstance", "instance triggers destroy");
        IInstanceLifecycleAdapter iInstanceLifecycleAdapter = (IInstanceLifecycleAdapter) TMSAdapterManager.get(IInstanceLifecycleAdapter.class);
        if (iInstanceLifecycleAdapter != null) {
            iInstanceLifecycleAdapter.onDestroy(this);
        }
        TMSMegaEventManager.destroy();
        ITMSPageManager iTMSPageManager = this.mPageManager;
        if (iTMSPageManager != null) {
            iTMSPageManager.destroy();
        }
        ITMSSolution iTMSSolution = this.mSolution;
        if (iTMSSolution != null) {
            iTMSSolution.destroy();
        }
        Iterator<IExtension> it = this.mExtensions.iterator();
        while (it.hasNext()) {
            it.next().onUnRegister();
        }
        this.mExtensions.clear();
        this.mRegisteredEvents.clear();
        this.mLaunchMonitorData.commit(this);
        TMSInstanceManager.removeInstance(this);
        clear();
    }

    public boolean isDestroy() {
        return this.mIsDestroy;
    }
}

package com.taobao.android.weex.instance;

import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexInstanceInit;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex.bridge.WeexPlatformInstanceBridge;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.config.WeexUIKitConfig;
import com.taobao.android.weex.ext.WeexInstanceMusExt;
import com.taobao.android.weex.ext.WeexInstanceUIKitExt;
import com.taobao.android.weex.ext.WeexUIKitExtendImpl;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.MUSEngine;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.p1469ui.IMUSRenderManager;
import com.taobao.android.weex_framework.p1469ui.IMUSView;
import com.taobao.android.weex_framework.p1469ui.INode;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexMUSInstance extends WeexInstanceImpl implements WeexInstanceMusExt {
    private static boolean soLoaded = false;
    private ArrayList<Runnable> mBatchTasks;
    private long mRenderStartTime;
    private boolean mRendered;
    private final WeexUIKitConfig mUIKitConfig;
    private final WeexUIKitExtendImpl mUIKitExtend;

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void updateContainerSizeOnLayoutChange(int i, int i2) {
    }

    public static WeexMUSInstance create(WeexInstanceInit weexInstanceInit) {
        WeexMUSInstance weexMUSInstance = new WeexMUSInstance(weexInstanceInit);
        WeexInstanceImpl.postInstanceCreate(weexMUSInstance, weexInstanceInit.adapterInstance);
        return weexMUSInstance;
    }

    private WeexMUSInstance(WeexInstanceInit weexInstanceInit) {
        WeexUIKitConfig weexUIKitConfig;
        super(weexInstanceInit);
        this.mRendered = false;
        WeexTracing.begin("updateLayoutParams");
        MUSEngine.updateLayoutParams(weexInstanceInit.context);
        MUSEngine.updateDelayedNativeRegister();
        WeexTracing.end("updateLayoutParams");
        WeexInstanceConfig weexInstanceConfig = weexInstanceInit.config;
        if (weexInstanceConfig == null || weexInstanceConfig.getUIKitConfig() == null) {
            weexUIKitConfig = new WeexUIKitConfig();
        } else {
            weexUIKitConfig = weexInstanceInit.config.getUIKitConfig();
        }
        this.mUIKitConfig = weexUIKitConfig;
        this.mUIKitExtend = new WeexUIKitExtendImpl(this);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void bindMUSAdapterInstance(MUSDKAdapterInstance mUSDKAdapterInstance) {
        super.bindMUSAdapterInstance(mUSDKAdapterInstance);
        this.mUIKitExtend.createView();
    }

    @WorkerThread
    public void enterMacroScope() {
        if (this.mBatchTasks == null) {
            this.mBatchTasks = new ArrayList<>();
        }
    }

    @WorkerThread
    public void exitMacroScope() {
        final ArrayList<Runnable> arrayList = this.mBatchTasks;
        if (arrayList != null) {
            this.mBatchTasks = null;
            RunnableEx runnableEx = new RunnableEx() { // from class: com.taobao.android.weex.instance.WeexMUSInstance.1
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() {
                    if (WeexMUSInstance.this.isDestroyed()) {
                        return;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    if (Looper.myLooper() != Looper.getMainLooper() || WeexMUSInstance.this.getRootView() == null) {
                        return;
                    }
                    WeexMUSInstance.this.getRootView().requestLayout();
                }
            };
            if (this.mRendered) {
                MUSThreadUtil.runInMainThread(runnableEx);
            } else {
                runnableEx.run();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public <T> T getExtend(Class<T> cls) {
        if (cls == WeexInstanceUIKitExt.class) {
            return (T) this.mUIKitExtend;
        }
        return cls == WeexInstanceMusExt.class ? this : (T) super.getExtend(cls);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void onDestroyStart() {
        super.onDestroyStart();
        KeyEvent.Callback view = this.mUIKitExtend.getView();
        if (view instanceof IMUSView) {
            ((IMUSView) view).release(true);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void onDestroy() {
        super.onDestroy();
        this.mUIKitExtend.onDestroy(this.mInitDoneSuccess, this.mRenderDoneSuccess);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void render(@Nullable WeexValue weexValue) {
        if (this.mRenderStartTime == 0) {
            this.mRenderStartTime = System.currentTimeMillis();
        }
        updateInstanceScreenSize(getContext(), true);
        super.render(weexValue);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceMusExt
    public void sendInstanceMessage(@NonNull String str, @NonNull String str2, @Nullable JSONObject jSONObject) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.sendInstanceMessage(this.mNativePtr, str, str2, WeexValueImpl.ofJSON(jSONObject));
    }

    public void monitorCommitTime(int i, String str, long j) {
        this.mUIKitExtend.monitorCommitTime(i, str, j);
    }

    public void monitorUpdateDim(String str, String str2) {
        this.mUIKitExtend.monitorUpdateDim(str, str2);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void renderSucceed(boolean z) {
        if (!z) {
            this.mUIKitExtend.getMonitor().commitTime(1, MUSMonitor.KEY_MAIN_TIME_ALL, System.currentTimeMillis() - this.mRenderStartTime);
        }
        super.renderSucceed(z);
        MUSAppMonitor.reportAvailableSuccess(this.mUIKitExtend.getMonitorInfo());
        IMUSRenderManager renderManager = this.mUIKitExtend.getRenderManager();
        if (renderManager != null) {
            renderManager.onRenderSuccess(getAdapterMUSInstance());
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void initFailed(boolean z, int i, String str) {
        super.initFailed(z, i, str);
        MUSAppMonitor.reportAvailableFailed(this.mUIKitExtend.getMonitorInfo(), "1001", str);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void renderFailed(boolean z, int i, String str) {
        super.renderFailed(z, i, str);
        MUSAppMonitor.reportAvailableFailed(this.mUIKitExtend.getMonitorInfo(), z ? "1003" : "1002", str);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void scriptException(int i, String str) {
        super.scriptException(i, str);
        MUSAppMonitor.reportJSError(this.mUIKitExtend.getMonitorInfo(), String.valueOf(i), str);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void engineException(int i, String str) {
        super.engineException(i, str);
        MUSAppMonitor.reportFatalError(this.mUIKitExtend.getMonitorInfo(), String.valueOf(i), str);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public View getRootView() {
        View view = this.mUIKitExtend.getView();
        addOnLayoutChangeListener(view);
        return view;
    }

    public void onRenderSuccessJSThread(boolean z) {
        if (z) {
            return;
        }
        this.mRendered = true;
        IMUSRenderManager renderManager = this.mUIKitExtend.getRenderManager();
        if (renderManager != null) {
            renderManager.preAllocate(getContext());
        }
    }

    public void setRenderManager(IMUSRenderManager iMUSRenderManager) {
        this.mUIKitExtend.setRenderManager(iMUSRenderManager);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void onActivityResume() {
        super.onActivityResume();
        if (!this.mRendered || this.mUIKitExtend.getRenderManager() == null) {
            return;
        }
        this.mUIKitExtend.getRenderManager().activityResume();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void onActivityPause() {
        super.onActivityPause();
        if (!this.mRendered || this.mUIKitExtend.getRenderManager() == null) {
            return;
        }
        this.mUIKitExtend.getRenderManager().activityPause();
    }

    public void setRootNode(INode iNode) {
        IMUSRenderManager renderManager = this.mUIKitExtend.getRenderManager();
        if (renderManager != null) {
            renderManager.setRootNode(iNode);
            renderManager.setIncrementalMountEnabled(this.mUIKitConfig.isIncremental());
            renderManager.setPreciseExposeEnabled(this.mUIKitConfig.isPreciseExpose());
        }
    }

    public boolean isIncremental() {
        return this.mUIKitConfig.isIncremental();
    }

    public boolean isPreciseExpose() {
        return this.mUIKitConfig.isPreciseExpose();
    }

    public void enqueueTask(Runnable runnable) {
        ArrayList<Runnable> arrayList = this.mBatchTasks;
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        if (this.mRendered) {
            MUSThreadUtil.runInMainThread(runnable);
            return;
        }
        Handler jSThreadHandler = getJSThreadHandler();
        if (jSThreadHandler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            jSThreadHandler.post(runnable);
        }
    }

    public void enqueueTaskToJS(Runnable runnable) {
        ArrayList<Runnable> arrayList = this.mBatchTasks;
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        Handler jSThreadHandler = getJSThreadHandler();
        if (jSThreadHandler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            jSThreadHandler.post(runnable);
        }
    }

    public IMUSRenderManager getRenderManager() {
        return this.mUIKitExtend.getRenderManager();
    }

    public void dirtyNodeAndReLayout(int i, boolean z) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.musDirtyNodeAndReLayout(this.mNativePtr, i, z);
    }
}

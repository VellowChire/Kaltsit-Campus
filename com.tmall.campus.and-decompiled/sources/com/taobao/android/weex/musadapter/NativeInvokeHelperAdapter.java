package com.taobao.android.weex.musadapter;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.bridge.MUSInvokable;
import com.taobao.android.weex_framework.bridge.MUSThreadStrategy;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.p1469ui.INode;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class NativeInvokeHelperAdapter {
    private final MUSDKAdapterInstance instance;

    public static void preloadClass() {
    }

    public NativeInvokeHelperAdapter(MUSDKAdapterInstance mUSDKAdapterInstance) {
        this.instance = mUSDKAdapterInstance;
    }

    @WorkerThread
    public void invokeUINodeMethod(@NonNull final INode iNode, MUSValue mUSValue, final MUSValue[] mUSValueArr) {
        final MUSInvokable invoker = iNode.getInvoker(mUSValue);
        if (invoker == null) {
            MUSLog.m78524e("Can't found UINode method: " + mUSValue);
            return;
        }
        this.instance.postTaskToMain(new RunnableEx() { // from class: com.taobao.android.weex.musadapter.NativeInvokeHelperAdapter.1
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                invoker.invoke(iNode.getInstance(), null, iNode, mUSValueArr);
            }
        });
    }

    @WorkerThread
    public <T extends MUSModule> Object invokeModuleMethod(@NonNull final T t, @NonNull final MUSInvokable<T> mUSInvokable, final MUSValue[] mUSValueArr) throws Exception {
        final Object executeContext = this.instance.getExecuteContext();
        if (mUSInvokable.getStrategy() == MUSThreadStrategy.JS) {
            if (MUSThreadUtil.isMainThread()) {
                throw new IllegalStateException("invokeModuleMethod from none-js thread");
            }
            try {
                return mUSInvokable.invokeAdapter(this.instance, executeContext, t, mUSValueArr);
            } catch (Exception e) {
                MUSLog.m78527e(String.format("[CallMUSModule] call %s#%s() err", t.getModuleName(), mUSInvokable), e);
                return null;
            }
        }
        this.instance.postTaskToMain(new RunnableEx() { // from class: com.taobao.android.weex.musadapter.NativeInvokeHelperAdapter.2
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    mUSInvokable.invokeAdapter(NativeInvokeHelperAdapter.this.instance, executeContext, t, mUSValueArr);
                    WeexUtils.reportLongTask(jCurrentTimeMillis, t, mUSInvokable, NativeInvokeHelperAdapter.this.instance.getWeexInstance());
                } catch (Exception e2) {
                    MUSLog.m78527e(String.format("[CallMUSModule] call %s#%s() err", t.getModuleName(), mUSInvokable), e2);
                }
            }
        });
        return null;
    }
}

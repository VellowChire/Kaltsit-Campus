package com.taobao.android.weex_framework.bridge;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.p1469ui.INode;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
public final class NativeInvokeHelper {
    private final MUSDKInstance instance;

    public NativeInvokeHelper(MUSDKInstance mUSDKInstance) {
        this.instance = mUSDKInstance;
    }

    @WorkerThread
    public void invokeUINodeMethod(@NonNull final INode iNode, MUSValue mUSValue, final MUSValue[] mUSValueArr) {
        final MUSInvokable invoker = iNode.getInvoker(mUSValue);
        if (invoker == null) {
            MUSLog.m78524e("Can't found UINode method: " + mUSValue);
            return;
        }
        this.instance.getExecuteContext();
        this.instance.postTaskToMain(new RunnableEx() { // from class: com.taobao.android.weex_framework.bridge.NativeInvokeHelper.1
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                invoker.invoke(iNode.getInstance(), null, iNode, mUSValueArr);
            }
        });
    }
}

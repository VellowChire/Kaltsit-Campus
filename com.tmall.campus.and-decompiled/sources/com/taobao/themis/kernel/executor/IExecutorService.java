package com.taobao.themis.kernel.executor;

import com.taobao.themis.kernel.basic.DefaultAdapterImpl;
import com.taobao.themis.kernel.basic.TMSAdapter;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
@DefaultAdapterImpl("com.taobao.themis.inside.adapter.TMSExecutorImpl")
public interface IExecutorService extends TMSAdapter {
    Executor getExecutor(ExecutorType executorType);
}

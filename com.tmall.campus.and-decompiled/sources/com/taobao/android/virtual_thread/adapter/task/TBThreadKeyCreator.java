package com.taobao.android.virtual_thread.adapter.task;

import com.taobao.android.tbexecutor.utils.ExecutorUtils;
import com.taobao.android.virtual_thread.stub.utils.ThreadNameUtils;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
class TBThreadKeyCreator implements ExecutorUtils.ThreadKeyCreator {
    @Override // com.taobao.android.tbexecutor.utils.ExecutorUtils.ThreadKeyCreator
    public String threadKeyByFactory(ThreadFactory threadFactory) {
        return ThreadNameUtils.threadKeyByFactory(threadFactory);
    }

    @Override // com.taobao.android.tbexecutor.utils.ExecutorUtils.ThreadKeyCreator
    public String threadDefaultKey() {
        return ThreadNameUtils.threadKeyByFactory(Executors.defaultThreadFactory());
    }
}

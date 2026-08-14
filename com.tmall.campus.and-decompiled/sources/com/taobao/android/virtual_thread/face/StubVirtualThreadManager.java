package com.taobao.android.virtual_thread.face;

import com.taobao.android.virtual_thread.VirtualThread;

/* JADX INFO: loaded from: classes6.dex */
public class StubVirtualThreadManager {
    public static void initVirtualThread(ThreadPoolFactory threadPoolFactory) {
        VExecutors.setThreadPoolFactory(threadPoolFactory);
        VExecutors.setCurrentThreadGetter(new CurrentThreadGetter() { // from class: com.taobao.android.virtual_thread.face.StubVirtualThreadManager$$ExternalSyntheticLambda0
            @Override // com.taobao.android.virtual_thread.face.CurrentThreadGetter
            public final Thread currentThread() {
                return VirtualThread.currentThread();
            }
        });
        VExecutors.setThreadLocalFactory(new StubThreadLocalFactory());
    }
}

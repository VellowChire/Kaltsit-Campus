package com.taobao.phenix.compat.stat;

import com.taobao.phenix.compat.ThreadPoolExecutorFactory;
import com.taobao.phenix.lifecycle.IPhenixLifeCycle;
import com.taobao.phenix.lifecycle.PhenixLifeCycleManager;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TBImageLifeCycleMonitor implements IPhenixLifeCycle {

    public static class Holder {
        public static final TBImageLifeCycleMonitor INSTANCE = new TBImageLifeCycleMonitor();
    }

    public static TBImageLifeCycleMonitor instance() {
        return Holder.INSTANCE;
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onRequest(final String str, final String str2, final Map<String, Object> map) {
        ThreadPoolExecutorFactory.report(new Runnable() { // from class: com.taobao.phenix.compat.stat.TBImageLifeCycleMonitor.1
            @Override // java.lang.Runnable
            public void run() {
                PhenixLifeCycleManager.instance().onRequest(str, str2, map);
            }
        });
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onError(final String str, final String str2, final Map<String, Object> map) {
        ThreadPoolExecutorFactory.report(new Runnable() { // from class: com.taobao.phenix.compat.stat.TBImageLifeCycleMonitor.2
            @Override // java.lang.Runnable
            public void run() {
                PhenixLifeCycleManager.instance().onError(str, str2, map);
            }
        });
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onFinished(final String str, final String str2, final Map<String, Object> map) {
        ThreadPoolExecutorFactory.report(new Runnable() { // from class: com.taobao.phenix.compat.stat.TBImageLifeCycleMonitor.4
            @Override // java.lang.Runnable
            public void run() {
                PhenixLifeCycleManager.instance().onFinished(str, str2, map);
            }
        });
    }

    @Override // com.taobao.phenix.lifecycle.IPhenixLifeCycle
    public void onEvent(final String str, final String str2, final Map<String, Object> map) {
        ThreadPoolExecutorFactory.report(new Runnable() { // from class: com.taobao.phenix.compat.stat.TBImageLifeCycleMonitor.5
            @Override // java.lang.Runnable
            public void run() {
                PhenixLifeCycleManager.instance().onEvent(str, str2, map);
            }
        });
    }
}

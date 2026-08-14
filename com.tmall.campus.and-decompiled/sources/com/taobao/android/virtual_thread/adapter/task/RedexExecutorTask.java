package com.taobao.android.virtual_thread.adapter.task;

import com.taobao.android.tbexecutor.tbhandler.HandlerThreadFactory;
import com.taobao.android.tbexecutor.utils.ExecutorUtils;
import com.taobao.android.virtual_thread.adapter.handler.HandlerThreadFactory32;
import com.taobao.android.virtual_thread.adapter.strategy.GrayScaleExperimentVirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import com.taobao.android.virtual_thread.stub.config.StubConfig;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class RedexExecutorTask implements Task {
    private static final String TAG = "TBExecutorTask";
    private final VirtualThreadStrategy strategy;
    private final Switcher switcher;

    public RedexExecutorTask(Switcher switcher, HashMap map) {
        this.switcher = switcher;
        this.strategy = createStrategy(switcher, map == null ? new HashMap() : map);
    }

    @Override // com.taobao.android.virtual_thread.adapter.task.Task
    public void execute() {
        if (this.switcher.value("mergeTbExecutor", this.strategy.virtualThreadDefaultValue())) {
            HandlerThreadFactory.HandlerFactory handlerFactory = HandlerThreadFactory.factory;
            if (handlerFactory instanceof TBHandlerThreadFactory) {
                ((TBHandlerThreadFactory) handlerFactory).setSwitcher(this.switcher);
                return;
            }
            TBHandlerThreadFactory tBHandlerThreadFactory = new TBHandlerThreadFactory(this.switcher, this.strategy);
            ExecutorUtils.creator = new TBThreadKeyCreator();
            ExecutorUtils.threadFaker = new TBThreadFaker();
            Logger.m78511i(TAG, "succ");
            if (this.switcher.value("supportRedexVt32", this.strategy.virtualThreadDefaultValue())) {
                HandlerThreadFactory32.setFactory(tBHandlerThreadFactory);
                StubConfig.setSupportRedexVt32(true);
            }
            HandlerThreadFactory.factory = tBHandlerThreadFactory;
        }
    }

    private static VirtualThreadStrategy createStrategy(Switcher switcher, HashMap map) {
        if (map == null) {
            map = new HashMap();
        }
        Switcher switcher2 = new Switcher(map);
        if (switcher2.value("isDebuggable", false)) {
            return new GrayScaleExperimentVirtualThreadStrategy(switcher);
        }
        String strValue = switcher2.value("appVersion", "1.0.0");
        Logger.m78509e(TAG, strValue);
        if (strValue.split("\\.").length > 3) {
            return new GrayScaleExperimentVirtualThreadStrategy(switcher);
        }
        return new VirtualThreadStrategy(switcher);
    }
}

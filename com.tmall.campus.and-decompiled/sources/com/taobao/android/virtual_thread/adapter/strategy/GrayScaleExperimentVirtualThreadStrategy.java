package com.taobao.android.virtual_thread.adapter.strategy;

import com.taobao.android.virtual_thread.adapter.common.Constants;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;

/* JADX INFO: loaded from: classes6.dex */
public class GrayScaleExperimentVirtualThreadStrategy extends VirtualThreadStrategy {
    public GrayScaleExperimentVirtualThreadStrategy(Switcher switcher) {
        super(switcher);
    }

    @Override // com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy
    public boolean virtualThreadDefaultValue() {
        return this.switcher.value("defaultValue", true);
    }

    @Override // com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy
    public String workVirtualThreadConfig() {
        return this.switcher.value(Constants.WORK_VIRTUAL_THREAD_POOL, ".*");
    }
}

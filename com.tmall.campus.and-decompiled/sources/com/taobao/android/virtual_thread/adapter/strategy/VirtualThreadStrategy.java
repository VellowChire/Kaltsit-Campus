package com.taobao.android.virtual_thread.adapter.strategy;

import com.taobao.android.virtual_thread.adapter.common.Constants;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;

/* JADX INFO: loaded from: classes6.dex */
public class VirtualThreadStrategy {
    protected final Switcher switcher;

    public VirtualThreadStrategy(Switcher switcher) {
        this.switcher = switcher;
    }

    public boolean virtualThreadDefaultValue() {
        return this.switcher.value("defaultValue", false);
    }

    public String workVirtualThreadConfig() {
        return this.switcher.value(Constants.WORK_VIRTUAL_THREAD_POOL, "");
    }
}

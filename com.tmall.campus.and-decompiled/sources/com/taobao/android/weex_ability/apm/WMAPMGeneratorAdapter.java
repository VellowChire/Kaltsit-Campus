package com.taobao.android.weex_ability.apm;

import com.taobao.android.weex_framework.performance.IApmGenerator;
import com.taobao.android.weex_framework.performance.IWMApmMonitorAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class WMAPMGeneratorAdapter implements IApmGenerator {
    @Override // com.taobao.android.weex_framework.performance.IApmGenerator
    public IWMApmMonitorAdapter generateApmInstance(String str) {
        return new WeexAPMAdapter();
    }
}

package com.taobao.android.dinamicx;

import com.taobao.android.job.core.knife.io.IOKnife;

/* JADX INFO: loaded from: classes6.dex */
public class DXPerformanceImpl implements IDXPerformanceInterface {
    @Override // com.taobao.android.dinamicx.IDXPerformanceInterface
    public void bindCPU() {
        IOKnife.bindCPU();
    }
}

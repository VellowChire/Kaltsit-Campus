package com.taobao.application.common;

import com.taobao.application.common.impl.ApmImpl;

/* JADX INFO: loaded from: classes6.dex */
public class ApmHelper {
    public static void inject() {
        ApmManager.setApmDelegate(ApmImpl.instance());
    }
}

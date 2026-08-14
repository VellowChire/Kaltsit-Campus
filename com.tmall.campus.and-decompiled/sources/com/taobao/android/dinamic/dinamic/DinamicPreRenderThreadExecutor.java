package com.taobao.android.dinamic.dinamic;

import com.taobao.android.dinamicx.template.download.DXPriorityExecutor;
import com.taobao.android.dinamicx.template.download.DXThreadFactory;
import com.taobao.android.dinamicx.template.download.DXThreadFactoryConstant;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicPreRenderThreadExecutor {
    private static DXPriorityExecutor dinamicPreRenderExecutor = new DXPriorityExecutor(1, true, new DXThreadFactory(DXThreadFactoryConstant.DX_V2_PRERENDER, true));

    public static void executor(Runnable runnable) {
        dinamicPreRenderExecutor.execute(runnable);
    }
}

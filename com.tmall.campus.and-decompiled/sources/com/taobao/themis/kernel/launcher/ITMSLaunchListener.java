package com.taobao.themis.kernel.launcher;

import com.taobao.themis.kernel.TMSError;

/* JADX INFO: loaded from: classes7.dex */
public interface ITMSLaunchListener {
    void onLaunchError(TMSError tMSError);

    void onLaunchSuccess();

    void onRenderReady();

    void onRenderSuccess();
}

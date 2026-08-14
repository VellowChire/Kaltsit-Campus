package com.taobao.themis.kernel.runtime;

/* JADX INFO: loaded from: classes7.dex */
public interface TMSRenderListener {
    void onRenderError(String str, String str2);

    void onRenderReady();

    void onRenderSuccess();
}

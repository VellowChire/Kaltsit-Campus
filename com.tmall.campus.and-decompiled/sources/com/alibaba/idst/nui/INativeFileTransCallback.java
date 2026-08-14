package com.alibaba.idst.nui;

import com.alibaba.idst.nui.Constants;

/* JADX INFO: loaded from: classes2.dex */
public interface INativeFileTransCallback {
    void onFileTransEventCallback(Constants.NuiEvent event, final int resultCode, final int finish, AsrResult asrResult, String taskId);

    default void onFileTransLogTrackCallback(Constants.LogLevel level, String log) {
    }
}

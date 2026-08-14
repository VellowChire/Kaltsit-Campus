package com.alibaba.idst.nui;

import com.alibaba.idst.nui.Constants;

/* JADX INFO: loaded from: classes2.dex */
public interface INativeNuiCallback {
    default void onNuiAssistEventCallback(Constants.NuiEvent event, String info, int info_len, byte[] data) {
    }

    void onNuiAudioRMSChanged(float val);

    void onNuiAudioStateChanged(Constants.AudioState state);

    void onNuiEventCallback(Constants.NuiEvent event, final int resultCode, final int arg2, KwsResult kwsResult, AsrResult asrResult);

    default void onNuiLogTrackCallback(Constants.LogLevel level, String log) {
    }

    int onNuiNeedAudioData(byte[] buffer, int len);

    void onNuiVprEventCallback(Constants.NuiVprEvent event);
}

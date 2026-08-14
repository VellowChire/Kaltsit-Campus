package com.bytedance.android.live.base.api.outer;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public interface IStandalonePreviewView {
    View getView();

    void release();

    void setLiveStatusListener(ILiveStatusListener iLiveStatusListener);

    void setMute(boolean z);

    void show();

    void stream();
}

package com.taobao.android.sopatch.core;

import com.taobao.android.sopatch.model.SoPatchConfigure;

/* JADX INFO: loaded from: classes6.dex */
public interface SoPatchLogic {
    void loadLocalPatch(SoPatchConfigure soPatchConfigure);

    void loadRemotePatch(SoPatchConfigure soPatchConfigure);
}

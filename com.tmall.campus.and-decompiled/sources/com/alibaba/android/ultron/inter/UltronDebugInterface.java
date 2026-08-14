package com.alibaba.android.ultron.inter;

import android.content.Context;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface UltronDebugInterface extends Serializable {
    void destroy();

    String getBizName();

    Context getContext();

    void init(Context context);

    boolean isConnectedStudio();

    void onCreate();

    void onPause();

    void onResume();

    void registerStatusCallback(String str, IStatusListener iStatusListener);

    void registerStatusListener(IStatusListener iStatusListener);

    void sendStatusCallback(String str, Map<String, Object> map);

    void sendStatusEvent(String str, Map<String, Object> map);
}

package com.taobao.android.remoteso.tbadapter;

import android.app.Application;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.WorkerThread;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public final class TaobaoRSoIdleInitializer {
    public static final String TAG_TAOBAO_REMOTE_SO = "TaobaoRemoteSo";

    @WorkerThread
    public static void init(Application application, HashMap<String, Object> map) {
        Log.e("RemoteSo", "TaobaoRSoIdleInitializer.init(), success");
    }
}

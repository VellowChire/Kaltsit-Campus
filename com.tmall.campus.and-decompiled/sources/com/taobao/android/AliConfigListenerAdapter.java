package com.taobao.android;

import android.util.Log;
import com.taobao.orange.OConfigListener;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliConfigListenerAdapter implements OConfigListener {
    private static final String TAG = "AliConfigListenerAdapterImpl";
    private final AliConfigListener mAliConfigListener;

    public AliConfigListenerAdapter(AliConfigListener aliConfigListener) {
        this.mAliConfigListener = aliConfigListener;
    }

    @Override // com.taobao.orange.OConfigListener
    public void onConfigUpdate(String str, Map<String, String> map) {
        Log.d(TAG, "onConfigUpdate(" + str + ", " + map + ")");
        this.mAliConfigListener.onConfigUpdate(str, map);
    }
}

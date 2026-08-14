package com.taobao.android.remoteso.tbadapter.external;

import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public final class RSoABTest {
    public static boolean isFeatureOpened(@NonNull @RSoABFeature String str) {
        Log.e("RemoteSo", "RSoABTest, feature = [" + str + "] always be false");
        return false;
    }
}

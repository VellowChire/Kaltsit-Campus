package com.taobao.zcache.network;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.zcache.Error;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public interface DownloadFinishedCallback {
    void onDownloadFinished(int i, long j, Map<String, String> map, Error error, @Nullable byte[] bArr);
}

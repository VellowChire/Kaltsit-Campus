package com.alibaba.wireless.security.open.middletier.p036fc.p037ui;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public interface IBXWebview {

    public interface IBXDownloadService {
        long startDownload(String str, String str2);
    }

    void bxDestroy();

    void bxLoadUrl(String str);

    void bxSetUp(Context context, IUrlVerifyCallback iUrlVerifyCallback, IBXDownloadService iBXDownloadService);
}

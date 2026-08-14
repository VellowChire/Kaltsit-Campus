package com.taobao.android.sopatch.download;

import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public interface FileDownloader {

    public interface Callback {
        void onFail();

        void onSuccess();
    }

    void download(String str, File file, Callback callback);
}

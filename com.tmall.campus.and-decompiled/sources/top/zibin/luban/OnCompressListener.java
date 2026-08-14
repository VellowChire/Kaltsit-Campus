package top.zibin.luban;

import java.io.File;

/* JADX INFO: loaded from: classes9.dex */
public interface OnCompressListener {
    void onError(Throwable th);

    void onStart();

    void onSuccess(File file);
}

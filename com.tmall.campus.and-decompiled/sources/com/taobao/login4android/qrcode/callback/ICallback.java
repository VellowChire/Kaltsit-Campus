package com.taobao.login4android.qrcode.callback;

import androidx.annotation.NonNull;
import com.taobao.login4android.qrcode.result.Result;

/* JADX INFO: loaded from: classes6.dex */
public interface ICallback<T extends Result> {
    void onFailure(@NonNull T t);

    void onScaned(T t);

    void onSuccess(@NonNull T t);
}

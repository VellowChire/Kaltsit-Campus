package com.taobao.themis.fallback;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ServerErrorCallBack.kt */
/* JADX INFO: loaded from: classes6.dex */
public interface ServerErrorCallBack {
    void onError(@NotNull ServerError serverError);

    void onSuccess();
}

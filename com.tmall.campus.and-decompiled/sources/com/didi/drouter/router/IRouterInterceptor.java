package com.didi.drouter.router;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public interface IRouterInterceptor {

    public interface IInterceptor {
        void onContinue();

        void onInterrupt();
    }

    void handle(@NonNull Request request);
}

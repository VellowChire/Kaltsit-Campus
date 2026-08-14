package com.taobao.android.weex;

import android.content.Context;
import androidx.annotation.AnyThread;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface WeexInstanceCreateCallback {

    public interface Result {
        @MainThread
        WeexInstance accept(Context context);

        @MainThread
        void destroy();

        @AnyThread
        void dispatchEvent(WeexEventTarget weexEventTarget, String str, @Nullable WeexValue weexValue);

        @AnyThread
        void execute(byte[] bArr, String str);

        @AnyThread
        void initWithData(@Nullable byte[] bArr, String str);

        @AnyThread
        void initWithURL(String str);

        @AnyThread
        void render(@Nullable WeexValue weexValue);

        @AnyThread
        void setBeginFrameContainerSize(int i, int i2);

        void setInstanceData(@NonNull WeexValue weexValue);

        @AnyThread
        void setTag(String str, Object obj);

        @AnyThread
        void unsafeDispatchEvent(WeexEventTarget weexEventTarget, String str, @Nullable WeexValue weexValue);

        @AnyThread
        void unsafeSetTag(String str, Object obj);

        @AnyThread
        void updateInstanceEnv(String str, WeexValue weexValue);
    }

    @MainThread
    void onInstanceCreatedInMain(Result result);
}

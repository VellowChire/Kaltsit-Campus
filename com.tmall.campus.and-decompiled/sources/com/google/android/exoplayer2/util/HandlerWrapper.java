package com.google.android.exoplayer2.util;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface HandlerWrapper {

    public interface Message {
        void sendToTarget();
    }

    boolean hasMessages(int i);

    Message obtainMessage(int i);

    Message obtainMessage(int i, int i2, int i3);

    Message obtainMessage(int i, int i2, int i3, @Nullable Object obj);

    Message obtainMessage(int i, @Nullable Object obj);

    boolean post(Runnable runnable);

    void removeCallbacksAndMessages(@Nullable Object obj);

    void removeMessages(int i);

    boolean sendEmptyMessage(int i);

    boolean sendEmptyMessageAtTime(int i, long j);

    boolean sendMessageAtFrontOfQueue(Message message);
}

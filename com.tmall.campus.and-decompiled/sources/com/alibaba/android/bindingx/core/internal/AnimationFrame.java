package com.alibaba.android.bindingx.core.internal;

import android.annotation.TargetApi;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AnimationFrame {

    public interface Callback {
        void doFrame();
    }

    public abstract void clear();

    public abstract void requestAnimationFrame(@NonNull Callback callback);

    public abstract void terminate();

    public static AnimationFrame newInstance() {
        return new ChoreographerAnimationFrameImpl();
    }

    @TargetApi(16)
    public static class ChoreographerAnimationFrameImpl extends AnimationFrame implements Choreographer.FrameCallback {
        public Callback callback;
        public Choreographer choreographer;
        public boolean isRunning;

        @TargetApi(16)
        public ChoreographerAnimationFrameImpl() {
            if (Looper.myLooper() != Looper.getMainLooper()) {
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.alibaba.android.bindingx.core.internal.AnimationFrame.ChoreographerAnimationFrameImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ChoreographerAnimationFrameImpl.this.choreographer = Choreographer.getInstance();
                        countDownLatch.countDown();
                    }
                });
                try {
                    if (countDownLatch.await(500L, TimeUnit.MILLISECONDS)) {
                        return;
                    }
                    this.choreographer = Choreographer.getInstance();
                    return;
                } catch (InterruptedException unused) {
                    return;
                }
            }
            this.choreographer = Choreographer.getInstance();
        }

        @Override // com.alibaba.android.bindingx.core.internal.AnimationFrame
        public void clear() {
            Choreographer choreographer = this.choreographer;
            if (choreographer != null) {
                choreographer.removeFrameCallback(this);
            }
            this.isRunning = false;
        }

        @Override // com.alibaba.android.bindingx.core.internal.AnimationFrame
        public void terminate() {
            clear();
            this.choreographer = null;
        }

        @Override // com.alibaba.android.bindingx.core.internal.AnimationFrame
        public void requestAnimationFrame(@NonNull Callback callback) {
            this.callback = callback;
            this.isRunning = true;
            Choreographer choreographer = this.choreographer;
            if (choreographer != null) {
                choreographer.postFrameCallback(this);
            }
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            Callback callback = this.callback;
            if (callback != null) {
                callback.doFrame();
            }
            Choreographer choreographer = this.choreographer;
            if (choreographer == null || !this.isRunning) {
                return;
            }
            choreographer.postFrameCallback(this);
        }
    }
}

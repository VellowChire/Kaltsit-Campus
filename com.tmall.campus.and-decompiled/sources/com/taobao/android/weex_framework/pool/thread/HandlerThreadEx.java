package com.taobao.android.weex_framework.pool.thread;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Process;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
public class HandlerThreadEx extends HandlerThread implements IMUSAsyncThread {
    private final Handler handler;
    private int threadId;

    public static void preloadClass() {
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSHandler
    public void release() {
    }

    public HandlerThreadEx(String str) {
        super(str);
        start();
        this.handler = new Handler(getLooper());
    }

    @Override // android.os.HandlerThread, com.taobao.android.weex_framework.pool.thread.IMUSAsyncThread
    public int getThreadId() {
        return this.threadId;
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSAsyncThread
    public void setThreadId(int i) {
        this.threadId = i;
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSHandler
    public void post(Runnable runnable) {
        this.handler.post(runnable);
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSHandler
    public void removeCallbacksAndMessages(Object obj) {
        this.handler.removeCallbacksAndMessages(obj);
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSHandler
    public void postAtTime(Runnable runnable, Object obj, long j) {
        this.handler.postAtTime(runnable, obj, j);
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSHandler
    public void postDelayed(Runnable runnable, long j) {
        this.handler.postDelayed(runnable, j);
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSHandler
    public void removeCallbacks(Runnable runnable) {
        this.handler.removeCallbacks(runnable);
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSHandler
    public void post(Runnable runnable, MUSDKInstance mUSDKInstance) {
        Message messageObtain = Message.obtain(this.handler, runnable);
        messageObtain.obj = mUSDKInstance.getToken();
        this.handler.sendMessageDelayed(messageObtain, 0L);
    }

    @Override // android.os.HandlerThread
    public void onLooperPrepared() {
        try {
            Process.setThreadPriority(-4);
        } catch (Throwable unused) {
        }
    }

    @Override // com.taobao.android.weex_framework.pool.thread.IMUSAsyncThread
    public void destroyThread() {
        quitSafely();
    }

    /* JADX INFO: renamed from: com.taobao.android.weex_framework.pool.thread.HandlerThreadEx$1 */
    public class C204831 extends RunnableEx {
        public C204831() {
        }

        @Override // com.taobao.android.weex_framework.util.RunnableEx
        public void safeRun() {
            HandlerThreadEx.this.quit();
        }
    }
}

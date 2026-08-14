package com.taobao.android.virtual_thread.adapter.task;

import android.os.HandlerThread;
import android.os.Looper;
import androidx.annotation.Keep;
import com.taobao.android.tbexecutor.tbhandler.HandlerThreadFactory;
import com.taobao.android.virtual_thread.adapter.strategy.VirtualThreadStrategy;
import com.taobao.android.virtual_thread.adapter.utils.Switcher;
import com.taobao.android.virtual_thread.logger.Logger;
import com.taobao.android.virtual_thread.stub.config.StubConfig;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class TBHandlerThreadFactory implements HandlerThreadFactory.HandlerFactory {
    private final SharedHandlerThread[] mHighSharedHandlerThreads;
    private final SharedHandlerThread[] mSharedHandlerThreads;
    private final VirtualThreadStrategy mStrategy;
    private Switcher mSwitcher;
    private volatile int mSharedCount = 0;
    private volatile int highSharedCount = 0;
    private final Set<Looper> looperSet = new CopyOnWriteArraySet();

    public TBHandlerThreadFactory(Switcher switcher, VirtualThreadStrategy virtualThreadStrategy) {
        this.mSharedHandlerThreads = new SharedHandlerThread[switcher.value("TOTAL_GLOBAL_HANDLER_COUNT", 15)];
        this.mHighSharedHandlerThreads = new SharedHandlerThread[switcher.value("TOTAL_GLOBAL_HANDLER_COUNT", 5)];
        this.mSwitcher = switcher;
        this.mStrategy = virtualThreadStrategy;
    }

    public void setSwitcher(Switcher switcher) {
        this.mSwitcher = switcher;
    }

    @Override // com.taobao.android.tbexecutor.tbhandler.HandlerThreadFactory.HandlerFactory
    public HandlerThread handlerThread(String str) {
        if (this.mSwitcher.value("use_global_handler", this.mStrategy.virtualThreadDefaultValue()) && !StubConfig.isExcludeThread(str)) {
            int i = this.mSharedCount + 1;
            this.mSharedCount = i;
            int length = i % this.mSharedHandlerThreads.length;
            this.mSharedCount = length;
            SharedHandlerThread[] sharedHandlerThreadArr = this.mSharedHandlerThreads;
            if (sharedHandlerThreadArr[length] == null) {
                synchronized (sharedHandlerThreadArr) {
                    try {
                        SharedHandlerThread[] sharedHandlerThreadArr2 = this.mSharedHandlerThreads;
                        if (sharedHandlerThreadArr2[length] == null) {
                            sharedHandlerThreadArr2[length] = new SharedHandlerThread("global-handler" + length);
                            this.looperSet.add(this.mSharedHandlerThreads[length].getLooper());
                        }
                    } finally {
                    }
                }
            }
            Logger.m78509e("SharedHandler", str, "in shared handler");
            return this.mSharedHandlerThreads[length];
        }
        return new HandlerThread(str);
    }

    @Override // com.taobao.android.tbexecutor.tbhandler.HandlerThreadFactory.HandlerFactory
    public HandlerThread highHandlerThread(String str) {
        if (this.mSwitcher.value("use_global_handler", this.mStrategy.virtualThreadDefaultValue()) && !StubConfig.isExcludeThread(str)) {
            int i = this.highSharedCount + 1;
            this.highSharedCount = i;
            int length = i % this.mHighSharedHandlerThreads.length;
            this.highSharedCount = length;
            SharedHandlerThread[] sharedHandlerThreadArr = this.mHighSharedHandlerThreads;
            if (sharedHandlerThreadArr[length] == null) {
                synchronized (sharedHandlerThreadArr) {
                    try {
                        SharedHandlerThread[] sharedHandlerThreadArr2 = this.mHighSharedHandlerThreads;
                        if (sharedHandlerThreadArr2[length] == null) {
                            sharedHandlerThreadArr2[length] = new SharedHandlerThread("global-high-handler" + length);
                            this.looperSet.add(this.mHighSharedHandlerThreads[length].getLooper());
                        }
                    } finally {
                    }
                }
            }
            Logger.m78509e("SharedHandler", str, "in high shared handler");
            return this.mHighSharedHandlerThreads[length];
        }
        return new HandlerThread(str);
    }

    public void quit(Looper looper) {
        if (isGlobalLooper(looper)) {
            return;
        }
        looper.quit();
    }

    public void quitSafely(Looper looper) {
        if (isGlobalLooper(looper)) {
            return;
        }
        looper.quitSafely();
    }

    private boolean isGlobalLooper(Looper looper) {
        return this.looperSet.contains(looper);
    }
}

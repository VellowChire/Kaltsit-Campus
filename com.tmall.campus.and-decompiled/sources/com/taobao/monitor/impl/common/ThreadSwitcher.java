package com.taobao.monitor.impl.common;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class ThreadSwitcher {
    public final List<ThreadConversion> mConversionList = new ArrayList();
    public Handler mHandler;

    @SuppressLint({"StaticFieldLeak"})
    public static final ThreadSwitcher INSTANCE = new ThreadSwitcher();
    public static final Queue<Bundle> BUNDLE_POOL = new LinkedList();

    public interface ThreadConversion {
        void onThreadChanged(int i, Message message);

        int[] whats();
    }

    public static ThreadSwitcher instance() {
        return INSTANCE;
    }

    public void setLooper(Looper looper) {
        this.mHandler = new ThreadMsgProcessorHandler(looper, this.mConversionList);
    }

    public void setConversion(ThreadConversion threadConversion) {
        if (threadConversion == null) {
            return;
        }
        this.mConversionList.add(threadConversion);
    }

    public void sendMessage(Message message) {
        this.mHandler.sendMessage(message);
    }

    public Bundle obtainBundle() {
        Bundle bundlePoll;
        Queue<Bundle> queue = BUNDLE_POOL;
        synchronized (queue) {
            try {
                bundlePoll = queue.poll();
                if (bundlePoll == null) {
                    bundlePoll = new Bundle();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bundlePoll;
    }

    public void recycleBundle(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.clear();
        Queue<Bundle> queue = BUNDLE_POOL;
        synchronized (queue) {
            try {
                if (queue.size() < 100) {
                    queue.add(bundle);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class ThreadMsgProcessorHandler extends Handler {
        public final List<ThreadConversion> threadConversionList;

        public ThreadMsgProcessorHandler(Looper looper, List<ThreadConversion> list) {
            super(looper);
            this.threadConversionList = list;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            List<ThreadConversion> list = this.threadConversionList;
            if (list == null || message == null) {
                return;
            }
            for (ThreadConversion threadConversion : list) {
                for (int i : threadConversion.whats()) {
                    if (i == message.what) {
                        threadConversion.onThreadChanged(i, message);
                    }
                }
            }
        }
    }
}

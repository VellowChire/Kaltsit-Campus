package com.taobao.android.dinamicx.timer;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DXTimerManager {
    private static final int MSG = 1;
    private long finalTickInterval;
    private List<DXTimerListenerWrapper> listenerWrappers;
    private boolean cancelled = true;
    private DXHandlerTimer handler = new DXHandlerTimer(this);

    public final void cancel() {
        this.cancelled = true;
        this.handler.removeMessages(1);
    }

    public DXTimerManager(long j) {
        this.finalTickInterval = j;
    }

    public final void onTick() {
        List<DXTimerListenerWrapper> list = this.listenerWrappers;
        if (list == null || list.size() == 0) {
            cancel();
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (DXTimerListenerWrapper dXTimerListenerWrapper : this.listenerWrappers) {
            int i = (int) ((jElapsedRealtime - dXTimerListenerWrapper.startTime) / dXTimerListenerWrapper.interval);
            if (i >= dXTimerListenerWrapper.repeatCount + 1) {
                dXTimerListenerWrapper.timerListener.onTimerCallback();
                dXTimerListenerWrapper.repeatCount = i;
            }
        }
    }

    public void registerListener(DXTimerListener dXTimerListener, long j) {
        if (dXTimerListener == null || j <= 0) {
            return;
        }
        if (this.listenerWrappers == null) {
            this.listenerWrappers = new CopyOnWriteArrayList();
        }
        Iterator<DXTimerListenerWrapper> it = this.listenerWrappers.iterator();
        while (it.hasNext()) {
            if (it.next().timerListener == dXTimerListener) {
                return;
            }
        }
        DXTimerListenerWrapper dXTimerListenerWrapper = new DXTimerListenerWrapper();
        dXTimerListenerWrapper.timerListener = dXTimerListener;
        long j2 = this.finalTickInterval;
        if (j <= j2) {
            j = j2;
        }
        dXTimerListenerWrapper.interval = j;
        dXTimerListenerWrapper.startTime = SystemClock.elapsedRealtime();
        this.listenerWrappers.add(dXTimerListenerWrapper);
        start();
    }

    public void unregisterListener(DXTimerListener dXTimerListener) {
        if (dXTimerListener == null) {
            return;
        }
        List<DXTimerListenerWrapper> list = this.listenerWrappers;
        if (list == null) {
            cancel();
            return;
        }
        Iterator<DXTimerListenerWrapper> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DXTimerListenerWrapper next = it.next();
            if (next.timerListener == dXTimerListener) {
                this.listenerWrappers.remove(next);
                break;
            }
        }
        if (this.listenerWrappers.size() == 0) {
            cancel();
        }
    }

    public final void start() {
        if (this.cancelled) {
            this.cancelled = false;
            this.handler.setStartTimer(SystemClock.elapsedRealtime());
            DXHandlerTimer dXHandlerTimer = this.handler;
            dXHandlerTimer.sendMessage(dXHandlerTimer.obtainMessage(1));
        }
    }

    public final void onDestroy() {
        List<DXTimerListenerWrapper> list = this.listenerWrappers;
        if (list != null) {
            list.clear();
        }
        cancel();
    }

    public static class DXHandlerTimer extends Handler {
        private WeakReference<DXTimerManager> managerWeakReference;
        private long startTimer;

        public void setStartTimer(long j) {
            this.startTimer = j;
        }

        public DXHandlerTimer(DXTimerManager dXTimerManager) {
            super(Looper.getMainLooper());
            this.managerWeakReference = new WeakReference<>(dXTimerManager);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            DXTimerManager dXTimerManager = this.managerWeakReference.get();
            if (dXTimerManager == null || dXTimerManager.cancelled) {
                return;
            }
            dXTimerManager.onTick();
            sendMessageDelayed(obtainMessage(1), dXTimerManager.finalTickInterval - ((SystemClock.elapsedRealtime() - this.startTimer) % dXTimerManager.finalTickInterval));
        }
    }
}

package com.taobao.android.dinamic.log;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicLogThread extends HandlerThread {
    private static HandlerThread handlerThread = null;
    private static boolean isInited = false;
    public static OrderedHandler threadHandler;

    private DinamicLogThread(String str) {
        super(str);
    }

    public static synchronized void init(String str) {
        Looper looper;
        if (!isInited) {
            DinamicLogThread dinamicLogThread = new DinamicLogThread(str);
            handlerThread = dinamicLogThread;
            try {
                dinamicLogThread.start();
            } catch (Throwable unused) {
            }
            try {
                looper = handlerThread.getLooper();
            } catch (Throwable unused2) {
                looper = null;
            }
            threadHandler = new OrderedHandler(looper);
            isInited = true;
        }
    }

    public static boolean checkInit() {
        return isInited;
    }

    public static class OrderedHandler extends Handler {
        public OrderedHandler(Looper looper) {
            super(looper);
        }

        public void postTask(Runnable runnable) {
            if (runnable == null) {
                return;
            }
            try {
                Message messageObtain = Message.obtain();
                messageObtain.what = 1;
                messageObtain.obj = runnable;
                sendMessage(messageObtain);
            } catch (Throwable unused) {
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                Object obj = message.obj;
                if (obj != null && (obj instanceof Runnable)) {
                    ((Runnable) obj).run();
                }
            } catch (Throwable unused) {
            }
            super.handleMessage(message);
        }
    }
}

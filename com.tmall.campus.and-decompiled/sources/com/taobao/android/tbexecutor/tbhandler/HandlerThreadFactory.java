package com.taobao.android.tbexecutor.tbhandler;

import android.os.HandlerThread;

/* JADX INFO: loaded from: classes6.dex */
public class HandlerThreadFactory {
    public static volatile HandlerFactory factory;

    public interface HandlerFactory {
        HandlerThread handlerThread(String str);

        HandlerThread highHandlerThread(String str);
    }

    public static HandlerThread handlerThread(String str) {
        if (factory != null) {
            return factory.handlerThread(str);
        }
        return new HandlerThread(str);
    }

    public static HandlerThread highHandlerThread(String str) {
        if (factory != null) {
            return factory.highHandlerThread(str);
        }
        return new HandlerThread(str);
    }
}

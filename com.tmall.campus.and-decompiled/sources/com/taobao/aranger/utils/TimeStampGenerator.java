package com.taobao.aranger.utils;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class TimeStampGenerator {
    public static final AtomicLong sTimeStamp = new AtomicLong();

    public static String getTimeStamp() {
        return System.currentTimeMillis() + "." + sTimeStamp.incrementAndGet();
    }
}

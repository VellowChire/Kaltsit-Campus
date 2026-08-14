package com.taobao.android.tbexecutor.utils;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public class ExecutorUtils {
    private static final String EMPTY = "";
    public static volatile ThreadKeyCreator creator;
    public static volatile ThreadFaker threadFaker;

    public interface ThreadFaker {
        int isFake(String str);
    }

    public interface ThreadKeyCreator {
        String threadDefaultKey();

        String threadKeyByFactory(ThreadFactory threadFactory);
    }

    public static String threadKeyByFactory(ThreadFactory threadFactory) {
        if (creator != null) {
            return creator.threadKeyByFactory(threadFactory);
        }
        return "";
    }

    public static String threadDefaultKey() {
        if (creator != null) {
            return creator.threadDefaultKey();
        }
        return "";
    }

    public static int isFake(String str) {
        if (threadFaker != null) {
            return threadFaker.isFake(str);
        }
        return 1;
    }
}

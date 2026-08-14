package com.alibaba.motu.watch.stack;

import android.os.Looper;
import com.alibaba.motu.watch.stack.ThreadMsg$$;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadMsg extends Error {
    private static final long serialVersionUID = 1;
    private final Map<Thread, StackTraceElement[]> _stackTraces;

    private ThreadMsg(ThreadMsg$$._Thread _thread, Map<Thread, StackTraceElement[]> map) {
        super("Application Not Responding", _thread);
        this._stackTraces = map;
    }

    public Map<Thread, StackTraceElement[]> getStackTraces() {
        return this._stackTraces;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public static ThreadMsg New(String str, boolean z) {
        final Thread thread = Looper.getMainLooper().getThread();
        TreeMap treeMap = new TreeMap(new Comparator<Thread>() { // from class: com.alibaba.motu.watch.stack.ThreadMsg.1
            @Override // java.util.Comparator
            public int compare(Thread thread2, Thread thread3) {
                if (thread2 == thread3) {
                    return 0;
                }
                Thread thread4 = thread;
                if (thread2 == thread4) {
                    return 1;
                }
                if (thread3 == thread4) {
                    return -1;
                }
                return thread3.getName().compareTo(thread2.getName());
            }
        });
        for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
            if (entry.getKey() == thread || (entry.getKey().getName().startsWith(str) && (z || entry.getValue().length > 0))) {
                treeMap.put(entry.getKey(), entry.getValue());
            }
        }
        ThreadMsg$$._Thread _thread = null;
        for (Map.Entry entry2 : treeMap.entrySet()) {
            _thread = new ThreadMsg$$._Thread(_thread);
        }
        return new ThreadMsg(_thread, treeMap);
    }

    public static ThreadMsg NewMainOnly() {
        Thread thread = Looper.getMainLooper().getThread();
        StackTraceElement[] stackTrace = thread.getStackTrace();
        HashMap map = new HashMap(1);
        map.put(thread, stackTrace);
        return new ThreadMsg(new ThreadMsg$$._Thread(null), map);
    }

    public static Map<Thread, StackTraceElement[]> getCurrentThread() {
        Thread threadCurrentThread = Thread.currentThread();
        if (threadCurrentThread == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        StackTraceElement[] stackTrace = threadCurrentThread.getStackTrace();
        if (stackTrace == null) {
            return null;
        }
        map.put(threadCurrentThread, stackTrace);
        return map;
    }

    public static Map<Thread, StackTraceElement[]> getMainThread() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread == null) {
            return null;
        }
        HashMap map = new HashMap(1);
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace == null) {
            return null;
        }
        map.put(thread, stackTrace);
        return map;
    }
}

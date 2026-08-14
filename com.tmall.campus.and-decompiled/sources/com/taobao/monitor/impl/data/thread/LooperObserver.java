package com.taobao.monitor.impl.data.thread;

import android.annotation.TargetApi;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.GlobalStats;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
@TargetApi(29)
public class LooperObserver implements Looper.Observer {
    public static boolean PRINT_EVERY_MSG_NODE;
    public static boolean REMOVE_LOOPER_OBSERVER_CLUSTER;
    public static LooperObserver sLooperObserver;
    public MsgRecordNode currMsgNode;
    public final Thread mainThread;
    public MsgRecordNode recordHead;
    public int recordSize;
    public MsgRecordNode recordTail;
    public final Object wrappedObserver;

    static {
        try {
            REMOVE_LOOPER_OBSERVER_CLUSTER = new File("/data/local/tmp/.apm/.removeLooperObserverCluster").exists();
            PRINT_EVERY_MSG_NODE = new File("/data/local/tmp/.apm/.printEveryMsgNode").exists();
        } catch (Exception e) {
            e.printStackTrace();
            REMOVE_LOOPER_OBSERVER_CLUSTER = false;
            PRINT_EVERY_MSG_NODE = false;
        }
    }

    @Keep
    public static void init() {
        Field field;
        try {
            Field[] fieldArr = (Field[]) Class.class.getDeclaredMethod("getDeclaredFields", new Class[0]).invoke(Looper.class, new Object[0]);
            int length = fieldArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    field = null;
                    break;
                }
                field = fieldArr[i];
                if ("sObserver".equals(field.getName())) {
                    break;
                } else {
                    i++;
                }
            }
            field.setAccessible(true);
            LooperObserver looperObserver = (LooperObserver) Class.forName(LooperObserver.class.getName()).getConstructor(Object.class).newInstance(field.get(null));
            field.set(null, looperObserver);
            sLooperObserver = looperObserver;
        } catch (Exception e) {
            DataLoggerUtils.log("LooperObserver", e);
        }
    }

    @Keep
    public Object messageDispatchStarting() {
        if (DynamicConstants.needLooperObserver && Thread.currentThread() == this.mainThread) {
            MsgRecordNode msgRecordNodeObtain = MsgRecordNode.obtain();
            this.currMsgNode = msgRecordNodeObtain;
            msgRecordNodeObtain.startNanoTime = System.nanoTime();
            this.currMsgNode.startThreadTime = SystemClock.currentThreadTimeMillis();
            this.currMsgNode.background = GlobalStats.isBackground;
        }
        return wrappedMessageDispatchStarting();
    }

    public final Object wrappedMessageDispatchStarting() {
        int i;
        Object obj = this.wrappedObserver;
        if (obj == null) {
            return null;
        }
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        for (Method method : (Method[]) Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]).invoke(Class.forName("android.os.Looper$Observer"), new Object[0])) {
            if ("messageDispatchStarting".equals(method.getName())) {
                method.setAccessible(true);
                return method.invoke(obj, new Object[0]);
            }
            return null;
        }
        return null;
    }

    @Keep
    public void messageDispatched(Object obj, Message message) {
        if (DynamicConstants.needLooperObserver && Thread.currentThread() == this.mainThread) {
            fillEndInfo(this.currMsgNode, message, null);
            record(this.currMsgNode);
            this.currMsgNode = null;
        }
        wrappedMessageDispatched(obj, message);
    }

    public final void wrappedMessageDispatched(Object obj, Message message) {
        Object obj2 = this.wrappedObserver;
        if (obj2 == null) {
            return;
        }
        try {
            for (Method method : (Method[]) Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]).invoke(Class.forName("android.os.Looper$Observer"), new Object[0])) {
                if ("messageDispatched".equals(method.getName())) {
                    method.setAccessible(true);
                    method.invoke(obj2, obj, message);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Keep
    public void dispatchingThrewException(Object obj, Message message, Exception exc) {
        if (DynamicConstants.needLooperObserver && Thread.currentThread() == this.mainThread) {
            fillEndInfo(this.currMsgNode, message, exc);
            record(this.currMsgNode);
            this.currMsgNode = null;
        }
        wrappedDispatchingThrewException(obj, message, exc);
    }

    public final void wrappedDispatchingThrewException(Object obj, Message message, Exception exc) {
        Object obj2 = this.wrappedObserver;
        if (obj2 == null) {
            return;
        }
        try {
            for (Method method : (Method[]) Class.class.getDeclaredMethod("getDeclaredMethods", new Class[0]).invoke(Class.forName("android.os.Looper$Observer"), new Object[0])) {
                if ("dispatchingThrewException".equals(method.getName())) {
                    method.setAccessible(true);
                    method.invoke(obj2, obj, message, exc);
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void fillEndInfo(MsgRecordNode msgRecordNode, Message message, Exception exc) {
        if (msgRecordNode == null) {
            return;
        }
        long jNanoTime = System.nanoTime();
        msgRecordNode.endNanoTime = jNanoTime;
        msgRecordNode.wallDuration = jNanoTime - msgRecordNode.startNanoTime;
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        msgRecordNode.endThreadTime = jCurrentThreadTimeMillis;
        msgRecordNode.cpuDuration = jCurrentThreadTimeMillis - msgRecordNode.startThreadTime;
        if (msgRecordNode.wallDuration >= 100000000 || REMOVE_LOOPER_OBSERVER_CLUSTER) {
            msgRecordNode.type = 2;
        }
        if (message.isAsynchronous()) {
            msgRecordNode.type = 6;
            msgRecordNode.asynchronous = message.isAsynchronous();
        }
        if (msgRecordNode.type != 1) {
            msgRecordNode.what = message.what;
            msgRecordNode.when = message.getWhen();
            msgRecordNode.target = message.getTarget() == null ? null : message.getTarget().getClass().getName();
            Runnable callback = message.getCallback();
            msgRecordNode.callback = callback != null ? callback.getClass().getName() : null;
        }
        msgRecordNode.exception = exc;
        msgRecordNode.count++;
    }

    public final void record(MsgRecordNode msgRecordNode) {
        if (msgRecordNode == null) {
            return;
        }
        int i = msgRecordNode.type;
        if (i == 2) {
            addRecordNode2Head(msgRecordNode);
            return;
        }
        MsgRecordNode msgRecordNode2 = this.recordHead;
        if (msgRecordNode2 != null && msgRecordNode2.type == 1 && i == 1) {
            long j = msgRecordNode2.wallDuration;
            if (j <= 100000000 && msgRecordNode2.background == msgRecordNode.background) {
                msgRecordNode2.endNanoTime = msgRecordNode.endNanoTime;
                msgRecordNode2.endThreadTime = msgRecordNode.endThreadTime;
                msgRecordNode2.what = -1;
                msgRecordNode2.when = -1L;
                msgRecordNode2.target = null;
                msgRecordNode2.callback = null;
                msgRecordNode2.exception = null;
                msgRecordNode2.wallDuration = j + msgRecordNode.wallDuration;
                msgRecordNode2.cpuDuration += msgRecordNode.cpuDuration;
                msgRecordNode2.count++;
                msgRecordNode.recycle();
                return;
            }
        }
        addRecordNode2Head(msgRecordNode);
    }

    public final void addRecordNode2Head(@NonNull MsgRecordNode msgRecordNode) {
        if (PRINT_EVERY_MSG_NODE) {
            Log.e("LooperObserver", msgRecordNode.toString());
        }
        MsgRecordNode msgRecordNode2 = this.recordHead;
        msgRecordNode.next = msgRecordNode2;
        if (msgRecordNode2 != null) {
            msgRecordNode2.pre = msgRecordNode;
        }
        this.recordHead = msgRecordNode;
        if (this.recordTail == null) {
            this.recordTail = msgRecordNode;
        }
        int i = this.recordSize;
        int i2 = i + 1;
        this.recordSize = i2;
        if (i2 > 200) {
            MsgRecordNode msgRecordNode3 = this.recordTail;
            MsgRecordNode msgRecordNode4 = msgRecordNode3.pre;
            this.recordTail = msgRecordNode4;
            msgRecordNode3.pre = null;
            msgRecordNode4.next = null;
            this.recordSize = i;
            msgRecordNode3.recycle();
        }
    }

    public static class MsgRecordNode {
        public static MsgRecordNode sPool;
        public static int sPoolSize;
        public static final Object sPoolSync = new Object();
        public String callback;
        public Exception exception;
        public MsgRecordNode next;
        public MsgRecordNode pre;
        public String target;
        public long startNanoTime = -1;
        public long endNanoTime = -1;
        public long wallDuration = 0;
        public long startThreadTime = -1;
        public long endThreadTime = -1;
        public long cpuDuration = 0;
        public int type = 1;
        public int what = -1;
        public long when = -1;
        public int count = 0;
        public boolean background = false;
        public boolean asynchronous = false;

        public static MsgRecordNode obtain() {
            synchronized (sPoolSync) {
                try {
                    MsgRecordNode msgRecordNode = sPool;
                    if (msgRecordNode != null) {
                        sPool = msgRecordNode.next;
                        msgRecordNode.next = null;
                        msgRecordNode.pre = null;
                        sPoolSize--;
                        return msgRecordNode;
                    }
                    return new MsgRecordNode();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public void recycle() {
            this.startNanoTime = 0L;
            this.endNanoTime = 0L;
            this.wallDuration = 0L;
            this.startThreadTime = 0L;
            this.endThreadTime = 0L;
            this.cpuDuration = 0L;
            this.type = 1;
            this.what = 0;
            this.when = 0L;
            this.target = null;
            this.callback = null;
            this.exception = null;
            this.count = 0;
            this.background = false;
            this.asynchronous = false;
            synchronized (sPoolSync) {
                try {
                    int i = sPoolSize;
                    if (i < 100) {
                        this.next = sPool;
                        sPool = this;
                        sPoolSize = i + 1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public String toString() {
            return "MsgRecordNode{startNanoTime=" + (this.startNanoTime / C11367C.MICROS_PER_SECOND) + ", endNanoTime=" + (this.endNanoTime / C11367C.MICROS_PER_SECOND) + ", wallDuration=" + (this.wallDuration / C11367C.MICROS_PER_SECOND) + ", startThreadTime=" + this.startThreadTime + ", endThreadTime=" + this.endThreadTime + ", cpuDuration=" + this.cpuDuration + ", type=" + this.type + ", what=" + this.what + ", when=" + this.when + ", target='" + this.target + DinamicTokenizer.TokenSQ + ", callback='" + this.callback + DinamicTokenizer.TokenSQ + ", exception=" + this.exception + ", count=" + this.count + ", background=" + this.background + ", asynchronous=" + this.asynchronous + DinamicTokenizer.TokenRBR;
        }
    }
}

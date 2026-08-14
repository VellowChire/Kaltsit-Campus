package com.taobao.rxm.request;

import com.taobao.rxm.produce.ProducerListener;
import java.lang.reflect.ParameterizedType;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public abstract class RequestContext {
    public static final AtomicInteger sAtomicId = new AtomicInteger(1);
    public Set<RequestCancelListener> mCancelListeners;
    public volatile boolean mCancelled;
    public volatile boolean mCancelledInMultiplex;
    public final boolean mEnableGenericTypeCheck;
    public final int mId;
    public MultiplexCancelListener mMultiplexCancelListener;
    public volatile int mMultiplexPipeline;
    public ProducerListener mProducerListener;
    public int mSchedulePriority;

    public abstract String getMultiplexKey();

    public abstract void syncFrom(RequestContext requestContext);

    public RequestContext(boolean z) {
        this.mSchedulePriority = 2;
        AtomicInteger atomicInteger = sAtomicId;
        synchronized (atomicInteger) {
            try {
                if (atomicInteger.get() < 0) {
                    atomicInteger.set(1);
                }
                this.mId = atomicInteger.getAndIncrement();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.mEnableGenericTypeCheck = z;
    }

    public RequestContext() {
        this(true);
    }

    public int getId() {
        return this.mId;
    }

    public int getSchedulePriority() {
        return this.mSchedulePriority;
    }

    public void setSchedulePriority(int i) {
        this.mSchedulePriority = i;
    }

    public void cancel() {
        this.mCancelledInMultiplex = true;
        MultiplexCancelListener multiplexCancelListener = this.mMultiplexCancelListener;
        if (multiplexCancelListener != null) {
            multiplexCancelListener.onCancelRequest(this);
        }
        if (isMultiplexPipeline()) {
            return;
        }
        cancelInMultiplex(true);
    }

    public boolean isCancelled() {
        return this.mCancelled;
    }

    public void cancelInMultiplex(boolean z) {
        this.mCancelled = z;
        if (z) {
            callCancelListeners();
        }
    }

    public final void callCancelListeners() {
        HashSet hashSet;
        int size;
        synchronized (this) {
            try {
                Set<RequestCancelListener> set = this.mCancelListeners;
                if (set == null || (size = set.size()) <= 0) {
                    hashSet = null;
                } else {
                    hashSet = new HashSet(size);
                    hashSet.addAll(this.mCancelListeners);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((RequestCancelListener) it.next()).onCancel(this);
            }
            hashSet.clear();
        }
    }

    public boolean isCancelledInMultiplex() {
        return this.mCancelledInMultiplex;
    }

    public boolean isMultiplexPipeline() {
        return this.mMultiplexPipeline == this.mId;
    }

    public int getMultiplexPipeline() {
        return this.mMultiplexPipeline;
    }

    public synchronized void reset() {
        this.mMultiplexPipeline = 0;
        Set<RequestCancelListener> set = this.mCancelListeners;
        if (set != null) {
            set.clear();
        }
    }

    public void setMultiplexPipeline(int i) {
        this.mMultiplexPipeline = i;
    }

    public void setMultiplexCancelListener(MultiplexCancelListener multiplexCancelListener) {
        this.mMultiplexCancelListener = multiplexCancelListener;
    }

    public boolean registerCancelListener(RequestCancelListener requestCancelListener) {
        boolean zAdd;
        if (this.mEnableGenericTypeCheck) {
            Class cls = (Class) ((ParameterizedType) requestCancelListener.getClass().getGenericInterfaces()[0]).getActualTypeArguments()[0];
            if (!cls.isInstance(this)) {
                throw new RuntimeException("this[" + getClass() + "] CANNOT be assigned to generic[" + cls + "] of RequestCancelListener");
            }
        }
        synchronized (this) {
            try {
                if (this.mCancelListeners == null) {
                    this.mCancelListeners = new HashSet();
                }
                zAdd = this.mCancelListeners.add(requestCancelListener);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zAdd;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean unregisterCancelListener(RequestCancelListener requestCancelListener) {
        boolean z;
        Set<RequestCancelListener> set = this.mCancelListeners;
        if (set != null) {
            z = set.remove(requestCancelListener);
        }
        return z;
    }

    public ProducerListener getProducerListener() {
        return this.mProducerListener;
    }

    public void setProducerListener(ProducerListener producerListener) {
        this.mProducerListener = producerListener;
    }
}

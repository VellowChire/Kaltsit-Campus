package org.android.spdy;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;

/* JADX INFO: loaded from: classes8.dex */
public class SpdyBytePool {
    private static final int POOL_SIZE = 16;
    private static volatile SpdyBytePool gInstance;
    private static final Object lock = new Object();
    private ArrayList<Deque<SpdyByteArray>> bucks;

    private SpdyBytePool() {
        this.bucks = null;
        this.bucks = new ArrayList<>(16);
        for (int i = 0; i < 16; i++) {
            this.bucks.add(null);
        }
    }

    public static SpdyBytePool getInstance() {
        if (gInstance == null) {
            synchronized (lock) {
                try {
                    if (gInstance == null) {
                        gInstance = new SpdyBytePool();
                    }
                } finally {
                }
            }
        }
        return gInstance;
    }

    public SpdyByteArray getSpdyByteArray(int i) {
        int i2 = (i + 4095) & (-4096);
        int i3 = i2 > 0 ? i2 >> 12 : 0;
        SpdyByteArray spdyByteArrayPop = null;
        if (i3 < 16) {
            synchronized (lock) {
                try {
                    Deque<SpdyByteArray> deque = this.bucks.get(i3);
                    if (deque != null && deque.size() > 0) {
                        spdyByteArrayPop = deque.pop();
                    }
                } finally {
                }
            }
        }
        return spdyByteArrayPop == null ? new SpdyByteArray(i2) : spdyByteArrayPop;
    }

    public void recycle(SpdyByteArray spdyByteArray) {
        int i = spdyByteArray.length;
        int i2 = i > 0 ? i >> 12 : 0;
        if (i2 < 16) {
            synchronized (lock) {
                try {
                    Deque<SpdyByteArray> arrayDeque = this.bucks.get(i2);
                    if (arrayDeque == null) {
                        arrayDeque = new ArrayDeque<>(16);
                        this.bucks.set(i2, arrayDeque);
                    }
                    arrayDeque.push(spdyByteArray);
                } finally {
                }
            }
        }
    }
}

package com.alipay.mobile.binarize;

import android.content.Context;
import com.alipay.p046ma.MaLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class BinarizeHandler {
    public static final String TAG = "BinarizeHandler";
    private AdaptiveHybridBinarizer adaptiveHybridBinarizer;
    private List<BinarizeResult> binarizeResultList;
    private HybridStdBinarizer hybridStdBinarizer;
    private BinarizeResult intermediateResult;
    private LocalAdaptiveBinarizer localAdaptiveBinarizer;
    private int method;
    private BinarizeResult recoResult;
    private boolean useNextMethod;
    private static final int[] BINARIZED_METHODS = {0, 1, 2, 3, 4};
    private static boolean preHeated = true;
    private static Lock lock = new ReentrantLock();
    public static boolean INIT_EXCEPTION_REACHES_LIMIT = false;

    public BinarizeHandler(Context context) {
        try {
            lock.lock();
            init(context);
        } finally {
            lock.unlock();
        }
    }

    public void destroy() {
        try {
            lock.lock();
            release();
        } finally {
            lock.unlock();
        }
    }

    public static void preHeatBinarizer(Context context) {
        if (preHeated) {
            return;
        }
        try {
            try {
                lock.lock();
                new BinarizeHandler(context, false).release();
                preHeated = true;
            } catch (Exception e) {
                MaLogger.m2324d(TAG, "preHeatBinarizer exception " + e);
            }
        } finally {
            lock.unlock();
        }
    }

    private BinarizeHandler(Context context, boolean z) {
        init(context);
    }

    private void init(Context context) {
        MaLogger.m2324d(TAG, "BinarizeHandler init");
        this.method = 0;
        this.useNextMethod = false;
        this.binarizeResultList = new ArrayList();
        this.adaptiveHybridBinarizer = new AdaptiveHybridBinarizer(context);
        this.hybridStdBinarizer = new HybridStdBinarizer(context);
        this.localAdaptiveBinarizer = new LocalAdaptiveBinarizer(context);
    }

    private void release() {
        MaLogger.m2324d(TAG, "BinarizeHandler release");
        AdaptiveHybridBinarizer adaptiveHybridBinarizer = this.adaptiveHybridBinarizer;
        if (adaptiveHybridBinarizer != null) {
            adaptiveHybridBinarizer.destroy();
        }
        HybridStdBinarizer hybridStdBinarizer = this.hybridStdBinarizer;
        if (hybridStdBinarizer != null) {
            hybridStdBinarizer.destroy();
        }
        LocalAdaptiveBinarizer localAdaptiveBinarizer = this.localAdaptiveBinarizer;
        if (localAdaptiveBinarizer != null) {
            localAdaptiveBinarizer.destroy();
        }
        this.adaptiveHybridBinarizer = null;
        this.hybridStdBinarizer = null;
        this.localAdaptiveBinarizer = null;
    }

    public boolean isBinarizePoolEmpty() {
        boolean zIsEmpty;
        synchronized (this.binarizeResultList) {
            zIsEmpty = this.binarizeResultList.isEmpty();
        }
        return zIsEmpty;
    }

    public BinarizeResult popFirstBinarizeResult() {
        synchronized (this.binarizeResultList) {
            try {
                if (this.binarizeResultList.isEmpty()) {
                    return null;
                }
                this.useNextMethod = true;
                BinarizeResult binarizeResultRemove = this.binarizeResultList.remove(0);
                if (this.recoResult == null) {
                    this.recoResult = new BinarizeResult();
                }
                copyBinarizeResult(binarizeResultRemove, this.recoResult);
                return this.recoResult;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void doBinarize(byte[] bArr, int i, int i2) {
        BinarizeResult binarizedData;
        if (this.useNextMethod) {
            this.method = (this.method + 1) % BINARIZED_METHODS.length;
            this.useNextMethod = false;
        }
        int[] iArr = BINARIZED_METHODS;
        int i3 = iArr[this.method];
        if (i3 == 0) {
            this.adaptiveHybridBinarizer.initialize(i, i2);
            this.adaptiveHybridBinarizer.setPreferWhite(true);
            this.adaptiveHybridBinarizer.setDeNoiseByAvg(false);
            binarizedData = this.adaptiveHybridBinarizer.getBinarizedData(bArr);
        } else if (i3 == 1) {
            this.hybridStdBinarizer.initialize(i, i2);
            binarizedData = this.hybridStdBinarizer.getBinarizedData(bArr);
        } else if (i3 == 2) {
            this.localAdaptiveBinarizer.initialize(i, i2);
            binarizedData = this.localAdaptiveBinarizer.getBinarizedData(bArr);
        } else if (i3 == 3) {
            this.adaptiveHybridBinarizer.initialize(i, i2);
            this.adaptiveHybridBinarizer.setPreferWhite(true);
            this.adaptiveHybridBinarizer.setDeNoiseByAvg(true);
            binarizedData = this.adaptiveHybridBinarizer.getBinarizedData(bArr);
        } else if (i3 != 4) {
            binarizedData = null;
        } else {
            this.adaptiveHybridBinarizer.initialize(i, i2);
            this.adaptiveHybridBinarizer.setPreferWhite(false);
            this.adaptiveHybridBinarizer.setDeNoiseByAvg(false);
            binarizedData = this.adaptiveHybridBinarizer.getBinarizedData(bArr);
        }
        if (binarizedData != null) {
            binarizedData.methodId = iArr[this.method];
            synchronized (this.binarizeResultList) {
                try {
                    if (this.intermediateResult == null) {
                        this.intermediateResult = new BinarizeResult();
                    }
                    copyBinarizeResult(binarizedData, this.intermediateResult);
                    this.binarizeResultList.clear();
                    this.binarizeResultList.add(this.intermediateResult);
                } finally {
                }
            }
        }
    }

    private void copyBinarizeResult(BinarizeResult binarizeResult, BinarizeResult binarizeResult2) {
        if (binarizeResult == null || binarizeResult2 == null) {
            return;
        }
        binarizeResult2.width = binarizeResult.width;
        binarizeResult2.height = binarizeResult.height;
        binarizeResult2.methodId = binarizeResult.methodId;
        byte[] bArr = binarizeResult2.bitMatrixData;
        if (bArr == null || bArr.length != binarizeResult.bitMatrixData.length) {
            binarizeResult2.bitMatrixData = new byte[binarizeResult.bitMatrixData.length];
        }
        byte[] bArr2 = binarizeResult.bitMatrixData;
        System.arraycopy(bArr2, 0, binarizeResult2.bitMatrixData, 0, bArr2.length);
    }
}

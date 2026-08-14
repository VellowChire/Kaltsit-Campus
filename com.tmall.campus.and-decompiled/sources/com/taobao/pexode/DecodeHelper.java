package com.taobao.pexode;

import android.graphics.BitmapFactory;
import com.taobao.pexode.common.DegradeEventListener;
import com.taobao.tcommon.core.BytesPool;
import com.taobao.tcommon.log.FLog;

/* JADX INFO: loaded from: classes6.dex */
public class DecodeHelper implements DegradeEventListener {
    public BytesPool bytesPool;
    public boolean forcedDegrade2NoAshmem;
    public boolean forcedDegrade2NoInBitmap;
    public int historyOfDegrade2NoAshmem;
    public int historyOfDegrade2NoInBitmap;
    public int historyOfDegrade2System;

    public final int calculateNewBinary(int i, boolean z) {
        return ((i << 1) + (z ? 1 : 0)) & 1023;
    }

    public static class Singleton {
        public static final DecodeHelper INSTANCE = new DecodeHelper();
    }

    public static DecodeHelper instance() {
        return Singleton.INSTANCE;
    }

    @Override // com.taobao.pexode.common.DegradeEventListener
    public synchronized void onDegraded2System(boolean z) {
        if (!Pexode.isForcedDegrade2System()) {
            int iCalculateNewBinary = calculateNewBinary(this.historyOfDegrade2System, z);
            this.historyOfDegrade2System = iCalculateNewBinary;
            if (countBinaryBit(iCalculateNewBinary) >= 8) {
                Pexode.forceDegrade2System(true);
                Pexode.getForcedDegradationListener();
            }
        }
    }

    @Override // com.taobao.pexode.common.DegradeEventListener
    public synchronized void onDegraded2NoAshmem(boolean z) {
        if (!this.forcedDegrade2NoAshmem) {
            int iCalculateNewBinary = calculateNewBinary(this.historyOfDegrade2NoAshmem, z);
            this.historyOfDegrade2NoAshmem = iCalculateNewBinary;
            if (countBinaryBit(iCalculateNewBinary) >= 8) {
                this.forcedDegrade2NoAshmem = true;
                FLog.m78601w("Pexode", "auto degrading to no ashmem, history=%d", Integer.valueOf(this.historyOfDegrade2NoAshmem));
                Pexode.getForcedDegradationListener();
            }
        }
    }

    @Override // com.taobao.pexode.common.DegradeEventListener
    public synchronized void onDegraded2NoInBitmap(boolean z) {
        if (!this.forcedDegrade2NoInBitmap) {
            int iCalculateNewBinary = calculateNewBinary(this.historyOfDegrade2NoInBitmap, z);
            this.historyOfDegrade2NoInBitmap = iCalculateNewBinary;
            if (countBinaryBit(iCalculateNewBinary) >= 8) {
                this.forcedDegrade2NoInBitmap = true;
                FLog.m78601w("Pexode", "auto degrading to no inBitmap, history=%d", Integer.valueOf(this.historyOfDegrade2NoInBitmap));
                Pexode.getForcedDegradationListener();
            }
        }
    }

    public final int countBinaryBit(int i) {
        int i2 = (i - ((i >> 1) & (-613566757))) - ((i >> 2) & 1227133513);
        return ((-954437177) & (i2 + (i2 >> 3))) % 63;
    }

    public byte[] offerBytes(int i) {
        BytesPool bytesPool = this.bytesPool;
        byte[] bArrOffer = bytesPool != null ? bytesPool.offer(i) : null;
        return bArrOffer == null ? new byte[i] : bArrOffer;
    }

    public void releaseBytes(byte[] bArr) {
        BytesPool bytesPool = this.bytesPool;
        if (bytesPool != null) {
            bytesPool.release(bArr);
        }
    }

    public static boolean resultOK(PexodeResult pexodeResult, PexodeOptions pexodeOptions) {
        return (pexodeOptions.justDecodeBounds && pexodeOptions.isSizeAvailable()) || !(pexodeResult == null || pexodeResult.bitmap == null);
    }

    public static boolean resultEnd(PexodeResult pexodeResult, PexodeOptions pexodeOptions) {
        return pexodeOptions.cancelled || resultOK(pexodeResult, pexodeOptions);
    }

    public static void setUponSysOptions(PexodeOptions pexodeOptions, BitmapFactory.Options options) {
        pexodeOptions.setUponSysOptions(options);
    }

    public static boolean cancelledInOptions(PexodeOptions pexodeOptions) {
        return pexodeOptions.cancelled;
    }

    public static int getLastSampleSizeInOptions(PexodeOptions pexodeOptions) {
        return pexodeOptions.lastSampleSize;
    }

    public static void setLastSampleSizeInOptions(PexodeOptions pexodeOptions, int i) {
        pexodeOptions.lastSampleSize = i;
    }
}

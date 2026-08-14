package com.taobao.phenix.common;

import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.loader.StreamResultHandler;
import com.taobao.tcommon.core.BytesPool;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes6.dex */
public class StreamUtil {
    public static EncodedData readBytes(InputStream inputStream, BytesPool bytesPool, int[] iArr) throws Exception {
        StreamResultHandler streamResultHandler = new StreamResultHandler(null, iArr[0], 0);
        try {
            readBytes(inputStream, bytesPool, streamResultHandler);
            iArr[0] = streamResultHandler.getReadLength();
            return streamResultHandler.getEncodeData();
        } catch (Throwable th) {
            iArr[0] = streamResultHandler.getReadLength();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.ByteArrayOutputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void readBytes(InputStream inputStream, BytesPool bytesPool, StreamResultHandler streamResultHandler) throws Exception {
        byte[] bArrOffer;
        ?? byteArrayOutputStream;
        int i;
        if (bytesPool != null) {
            bArrOffer = bytesPool.offer(8192);
        } else {
            bArrOffer = new byte[8192];
        }
        int i2 = streamResultHandler.contentLength;
        byte[] bArrOffer2 = null;
        if (i2 > 0) {
            try {
                if (bytesPool != null) {
                    bArrOffer2 = bytesPool.offer(i2);
                    byteArrayOutputStream = 0;
                } else {
                    byteArrayOutputStream = new ByteArrayOutputStream(streamResultHandler.contentLength);
                }
            } catch (OutOfMemoryError unused) {
                UnitedLog.m78573e("Stream", "allocate byte array OOM with content length=%d", Integer.valueOf(streamResultHandler.contentLength));
                byteArrayOutputStream = bArrOffer2;
            }
        } else {
            byteArrayOutputStream = bArrOffer2;
        }
        if (bArrOffer2 == null && byteArrayOutputStream == 0) {
            byteArrayOutputStream = new ByteArrayOutputStream(32768);
        }
        try {
            do {
                boolean z = true;
                try {
                    i = inputStream.read(bArrOffer);
                    if (i == -1 || !streamResultHandler.inLimit(i)) {
                        streamResultHandler.setupData(byteArrayOutputStream != 0 ? byteArrayOutputStream.toByteArray() : bArrOffer2);
                        if (i != -1) {
                            try {
                                UnitedLog.m78579w("Stream", "read bytes incorrect, exceed content-length=%d", Integer.valueOf(streamResultHandler.contentLength));
                            } catch (Throwable th) {
                                th = th;
                                z = false;
                                if (bytesPool != null) {
                                    bytesPool.release(bArrOffer);
                                    if (z) {
                                        bytesPool.release(bArrOffer2);
                                    }
                                }
                                try {
                                    inputStream.close();
                                } catch (Throwable unused2) {
                                }
                                throw th;
                            }
                        }
                        z = false;
                        if (bytesPool != null) {
                            bytesPool.release(bArrOffer);
                            if (z) {
                                bytesPool.release(bArrOffer2);
                            }
                        }
                        inputStream.close();
                        return;
                    }
                    if (byteArrayOutputStream != 0) {
                        byteArrayOutputStream.write(bArrOffer, 0, i);
                    } else {
                        System.arraycopy(bArrOffer, 0, bArrOffer2, streamResultHandler.getReadLength(), i);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (streamResultHandler.onProgressUpdate(i));
            inputStream.close();
            return;
        } catch (Throwable unused3) {
            return;
        }
        if (bytesPool != null) {
        }
    }
}

package com.taobao.phenix.loader;

import com.taobao.phenix.common.UnitedLog;
import com.taobao.phenix.entity.EncodedData;
import com.taobao.phenix.request.ImageRequest;
import com.taobao.rxm.consume.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public class StreamResultHandler {
    public final int contentLength;
    public byte[] data;
    public boolean mCancelled;
    public final Consumer<?, ImageRequest> mConsumer;
    public final int mProgressStep;
    public int mProgressStepCount;
    public int readLength;

    public StreamResultHandler(Consumer<?, ImageRequest> consumer, int i, int i2) {
        this.mConsumer = consumer;
        this.contentLength = i;
        this.mProgressStep = i2;
    }

    public boolean inLimit(int i) {
        int i2 = this.contentLength;
        return i2 <= 0 || this.readLength + i <= i2;
    }

    public synchronized boolean onProgressUpdate(int i) {
        int i2;
        try {
            int i3 = this.readLength + i;
            this.readLength = i3;
            Consumer<?, ImageRequest> consumer = this.mConsumer;
            if (consumer == null) {
                return true;
            }
            int i4 = this.contentLength;
            if (i4 > 0 && (i2 = this.mProgressStep) > 0) {
                float f = i3 / i4;
                int i5 = (int) ((100.0f * f) / i2);
                if (i5 > this.mProgressStepCount || i3 == i4) {
                    this.mProgressStepCount = i5;
                    consumer.onProgressUpdate(f);
                }
            }
            if (!this.mConsumer.getContext().isCancelled()) {
                return true;
            }
            UnitedLog.m78575i("Stream", this.mConsumer.getContext(), "Request is cancelled while reading stream", new Object[0]);
            this.mConsumer.onCancellation();
            this.mCancelled = true;
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean isDataIncomplete() {
        int i;
        return this.data == null || ((i = this.contentLength) > 0 && this.readLength != i);
    }

    public boolean isCancellationCalled() {
        return this.mCancelled;
    }

    public int getReadLength() {
        return this.readLength;
    }

    public void setupData(byte[] bArr) {
        this.data = bArr;
    }

    public EncodedData getEncodeData() {
        return new EncodedData(!isDataIncomplete(), this.data, 0, this.readLength);
    }
}

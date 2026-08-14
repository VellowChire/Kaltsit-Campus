package com.alibaba.streamjson;

import com.alibaba.fastjson2.BaseJSONStreamReaderUTF8;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class JSONStreamByteReaderUTF8 extends BaseJSONStreamReaderUTF8 {
    public final ByteBuffer BYTE_EOI;
    public final BlockingQueue<ByteBuffer> queue;

    public JSONStreamByteReaderUTF8(JSONReader.Context context) {
        super(context, false);
        this.BYTE_EOI = ByteBuffer.allocate(0);
        this.queue = new LinkedBlockingQueue(4096);
        this.presetSize = context.getBufferSize();
    }

    public boolean append(ByteBuffer byteBuffer) {
        return this.queue.offer(byteBuffer);
    }

    @Override // com.alibaba.fastjson2.BaseJSONStreamReaderUTF8
    public void readStreamBytes() {
        int bufferSize;
        if (this.readDone) {
            return;
        }
        try {
            ByteBuffer byteBufferTake = this.queue.take();
            if (byteBufferTake == this.BYTE_EOI) {
                this.readDone = true;
                int i = this.readOffset;
                this.length = i;
                this.end = i;
                return;
            }
            int iCapacity = byteBufferTake.capacity() - (this.streamBytes.length - this.readOffset);
            if (iCapacity > 0) {
                if (iCapacity > this.context.getBufferSize()) {
                    bufferSize = this.streamBytes.length + iCapacity;
                } else {
                    bufferSize = this.context.getBufferSize() + this.streamBytes.length;
                }
                this.streamBytes = Arrays.copyOf(this.streamBytes, bufferSize);
            }
            byteBufferTake.get(this.streamBytes, this.readOffset, byteBufferTake.capacity());
            this.readOffset += byteBufferTake.capacity();
        } catch (Exception e) {
            throw new JSONException("read error", e);
        }
    }
}

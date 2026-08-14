package anet.channel.bytes;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Random;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class ByteArrayPool {
    public final TreeSet<ByteArray> byteArrayPool = new TreeSet<>();
    public final ByteArray std = ByteArray.create(0);
    public final Random random = new Random();
    public long total = 0;

    public static class SingleInstance {
        public static ByteArrayPool instance = new ByteArrayPool();
    }

    public static ByteArrayPool getInstance() {
        return SingleInstance.instance;
    }

    public synchronized void refund(ByteArray byteArray) {
        ByteArray byteArrayPollLast;
        if (byteArray != null) {
            try {
                int i = byteArray.bufferLength;
                if (i < 524288) {
                    this.total += (long) i;
                    this.byteArrayPool.add(byteArray);
                    while (this.total > 524288) {
                        if (this.random.nextBoolean()) {
                            byteArrayPollLast = this.byteArrayPool.pollFirst();
                        } else {
                            byteArrayPollLast = this.byteArrayPool.pollLast();
                        }
                        this.total -= (long) byteArrayPollLast.bufferLength;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized ByteArray retrieve(int i) {
        if (i >= 524288) {
            return ByteArray.create(i);
        }
        ByteArray byteArray = this.std;
        byteArray.bufferLength = i;
        ByteArray byteArrayCeiling = this.byteArrayPool.ceiling(byteArray);
        if (byteArrayCeiling == null) {
            byteArrayCeiling = ByteArray.create(i);
        } else {
            Arrays.fill(byteArrayCeiling.buffer, (byte) 0);
            byteArrayCeiling.dataLength = 0;
            this.byteArrayPool.remove(byteArrayCeiling);
            this.total -= (long) byteArrayCeiling.bufferLength;
        }
        return byteArrayCeiling;
    }

    public ByteArray retrieveAndCopy(byte[] bArr, int i) {
        ByteArray byteArrayRetrieve = retrieve(i);
        System.arraycopy(bArr, 0, byteArrayRetrieve.buffer, 0, i);
        byteArrayRetrieve.dataLength = i;
        return byteArrayRetrieve;
    }

    public ByteArray retrieveAndCopy(ByteBuffer byteBuffer, int i) {
        ByteArray byteArrayRetrieve = retrieve(i);
        byteBuffer.get(byteArrayRetrieve.buffer, 0, i);
        byteArrayRetrieve.dataLength = i;
        return byteArrayRetrieve;
    }
}

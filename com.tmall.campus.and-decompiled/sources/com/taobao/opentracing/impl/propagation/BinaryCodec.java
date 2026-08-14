package com.taobao.opentracing.impl.propagation;

import android.text.TextUtils;
import com.taobao.opentracing.api.propagation.Binary;
import com.taobao.opentracing.impl.OTSpanContext;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class BinaryCodec implements Codec<Binary> {
    public static final Charset DEFAULT_CHARSET = Charset.forName("UTF-8");

    @Override // com.taobao.opentracing.impl.propagation.Codec
    public void inject(OTSpanContext oTSpanContext, Binary binary) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(64);
        writeString(byteArrayOutputStream, oTSpanContext.toTraceId());
        writeString(byteArrayOutputStream, oTSpanContext.toSpanId());
        writeInt(byteArrayOutputStream, oTSpanContext.baggageCount());
        for (Map.Entry<String, String> entry : oTSpanContext.baggageItems()) {
            writeKvPair(byteArrayOutputStream, entry.getKey(), entry.getValue());
        }
        int size = byteArrayOutputStream.size();
        ByteBuffer byteBufferInjectionBuffer = binary.injectionBuffer(size);
        if (byteBufferInjectionBuffer.order() != ByteOrder.BIG_ENDIAN) {
            throw new IllegalStateException("Carrier byte order must be big endian.");
        }
        byteBufferInjectionBuffer.put(byteArrayOutputStream.toByteArray(), 0, size);
    }

    @Override // com.taobao.opentracing.impl.propagation.Codec
    public OTSpanContext extract(Binary binary) {
        HashMap map;
        ByteBuffer byteBufferExtractionBuffer = binary.extractionBuffer();
        byteBufferExtractionBuffer.rewind();
        if (byteBufferExtractionBuffer.order() != ByteOrder.BIG_ENDIAN) {
            throw new IllegalStateException("Carrier byte order must be big endian.");
        }
        int i = byteBufferExtractionBuffer.getInt();
        byte[] bArr = new byte[i];
        byteBufferExtractionBuffer.get(bArr, 0, i);
        Charset charset = DEFAULT_CHARSET;
        String str = new String(bArr, 0, i, charset);
        int i2 = byteBufferExtractionBuffer.getInt();
        byte[] bArr2 = new byte[i2];
        byteBufferExtractionBuffer.get(bArr2, 0, i2);
        String str2 = new String(bArr2, 0, i2, charset);
        int i3 = byteBufferExtractionBuffer.getInt();
        if (i3 > 0) {
            map = new HashMap(i3);
            byte[] bArrCheckBuf = new byte[32];
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = byteBufferExtractionBuffer.getInt();
                byte[] bArrCheckBuf2 = checkBuf(i5, bArrCheckBuf);
                byteBufferExtractionBuffer.get(bArrCheckBuf2, 0, i5);
                Charset charset2 = DEFAULT_CHARSET;
                String str3 = new String(bArrCheckBuf2, 0, i5, charset2);
                int i6 = byteBufferExtractionBuffer.getInt();
                bArrCheckBuf = checkBuf(i6, bArrCheckBuf2);
                byteBufferExtractionBuffer.get(bArrCheckBuf, 0, i6);
                map.put(str3, new String(bArrCheckBuf, 0, i6, charset2));
            }
        } else {
            map = null;
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return null;
        }
        return new OTSpanContext(str, str2, map);
    }

    public final byte[] checkBuf(int i, byte[] bArr) {
        return i <= bArr.length ? bArr : new byte[i];
    }

    public final void writeInt(ByteArrayOutputStream byteArrayOutputStream, int i) {
        byteArrayOutputStream.write((byte) (i >> 24));
        byteArrayOutputStream.write((byte) (i >> 16));
        byteArrayOutputStream.write((byte) (i >> 8));
        byteArrayOutputStream.write((byte) i);
    }

    public final void writeKvPair(ByteArrayOutputStream byteArrayOutputStream, String str, String str2) {
        Charset charset = DEFAULT_CHARSET;
        byte[] bytes = str.getBytes(charset);
        int length = bytes.length;
        writeInt(byteArrayOutputStream, length);
        byteArrayOutputStream.write(bytes, 0, length);
        byte[] bytes2 = str2.getBytes(charset);
        int length2 = str2.length();
        writeInt(byteArrayOutputStream, length2);
        byteArrayOutputStream.write(bytes2, 0, length2);
    }

    public final void writeString(ByteArrayOutputStream byteArrayOutputStream, String str) {
        byte[] bytes = str.getBytes(DEFAULT_CHARSET);
        int length = bytes.length;
        writeInt(byteArrayOutputStream, length);
        byteArrayOutputStream.write(bytes, 0, length);
    }
}

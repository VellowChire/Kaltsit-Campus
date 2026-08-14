package org.android.spdy;

import android.util.LruCache;
import java.nio.ByteBuffer;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
class HTTPHeaderPool {
    private static final HTTPHeaderPool instance = new HTTPHeaderPool();
    private final LruCache<ByteBuffer, String> lruCache = new LruCache<>(128);

    public static HTTPHeaderPool getInstance() {
        return instance;
    }

    private HTTPHeaderPool() {
    }

    public String GetValueString(ByteBuffer byteBuffer) {
        String str = this.lruCache.get(byteBuffer);
        if (str != null) {
            return str;
        }
        try {
            str = new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit() - byteBuffer.position(), SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.lruCache.put(byteBuffer, str);
        return str;
    }
}

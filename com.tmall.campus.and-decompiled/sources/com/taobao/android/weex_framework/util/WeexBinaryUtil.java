package com.taobao.android.weex_framework.util;

import androidx.annotation.RestrictTo;
import com.taobao.zcache.ResourceRequest;
import com.taobao.zcache.ResourceResponse;
import com.taobao.zcache.ZCache;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexBinaryUtil {
    private static final String TAG = "WeexBinaryUtil";

    public static String getZCacheVariantName() {
        return "weex21,weex20";
    }

    public static String getHttpAcceptHeader() {
        return "application/vnd.weex.v21,application/vnd.weex.v20";
    }

    public static boolean isAcceptedContentType(String str) {
        return "application/vnd.weex.v21".equals(str) || "application/vnd.weex.v20".equals(str);
    }

    public static String getResourceVersionForUrl(String str) {
        byte[] data;
        try {
            HashMap map = new HashMap();
            map.put("Accept", getHttpAcceptHeader());
            ResourceResponse resource = ZCache.getResource(new ResourceRequest(str, map));
            if (resource == null || (data = resource.getData()) == null) {
                return "";
            }
            return getMeta(data).get(AtomString.ATOM_stack);
        } catch (Throwable th) {
            if (MUSLog.isOpen()) {
                MUSLog.m78525e(TAG, "get getResourceForUrl:" + th.getMessage());
            }
        }
        return "";
    }

    public static HashMap<String, String> getMeta(byte[] bArr) {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
            int i = byteBufferWrap.getInt(16);
            if (i > 0) {
                byteBufferWrap.position(i + 29);
                HashMap<String, String> map = new HashMap<>(3);
                short s = byteBufferWrap.getShort();
                while (true) {
                    short s2 = (short) (s - 1);
                    if (s <= 0) {
                        return map;
                    }
                    short s3 = byteBufferWrap.getShort();
                    String str = new String(bArr, byteBufferWrap.position(), (int) s3);
                    byteBufferWrap.position(byteBufferWrap.position() + s3);
                    short s4 = byteBufferWrap.getShort();
                    String str2 = new String(bArr, byteBufferWrap.position(), (int) s4);
                    byteBufferWrap.position(byteBufferWrap.position() + s4);
                    map.put(str, str2);
                    s = s2;
                }
            }
        } catch (IndexOutOfBoundsException unused) {
        }
        return new HashMap<>();
    }
}

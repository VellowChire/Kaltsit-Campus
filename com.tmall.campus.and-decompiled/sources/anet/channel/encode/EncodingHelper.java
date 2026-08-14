package anet.channel.encode;

import android.util.Pair;
import anet.channel.util.ALog;
import com.android.taobao.zstd.Zstd;
import com.android.taobao.zstd.ZstdInputStream;
import com.android.taobao.zstd.ZstdLoader;
import com.android.taobao.zstd.ZstdOutputStream;
import com.android.taobao.zstd.ZstdStreamDeflater;
import com.android.taobao.zstd.ZstdStreamInflater;
import com.android.taobao.zstd.dict.ZstdDecompressDict;
import com.meizu.cloud.pushsdk.notification.model.BrightRemindSetting;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class EncodingHelper {
    public static volatile boolean isZstdValid;

    static {
        try {
            int i = Zstd.$r8$clinit;
            isZstdValid = true;
        } catch (Throwable unused) {
            isZstdValid = false;
        }
    }

    public static boolean isZstdValid() {
        try {
            if (isZstdValid) {
                return ZstdLoader.isReady();
            }
            return false;
        } catch (Exception e) {
            ALog.m356e("awcn.EncodingHelper", "[zstd-d] ZstdLoader isReady fail, e=" + e.toString(), null, new Object[0]);
            return false;
        }
    }

    public static InputStream getInputStream(String str, InputStream inputStream) throws IOException {
        if (str.equalsIgnoreCase("gzip")) {
            return new GZIPInputStream(inputStream);
        }
        return (str.equalsIgnoreCase("zstd") && isZstdValid()) ? new ZstdInputStream(inputStream) : inputStream;
    }

    public static Pair<ZstdInputStream, Pair<ZstdDecompressDict, ZstdStreamInflater>> getZstdDictInputStream(byte[] bArr, InputStream inputStream, String str) {
        if (!isZstdValid() || bArr == null || bArr.length == 0 || inputStream == null) {
            return null;
        }
        ZstdStreamInflater zstdStreamInflater = new ZstdStreamInflater();
        ZstdDecompressDict zstdDecompressDict = new ZstdDecompressDict(bArr, 0, bArr.length);
        zstdStreamInflater.setDict(zstdDecompressDict);
        return Pair.create(new ZstdInputStream(inputStream, zstdStreamInflater), Pair.create(zstdDecompressDict, zstdStreamInflater));
    }

    public static byte[] decompress(String str, byte[] bArr) throws Exception {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        if (str.equalsIgnoreCase("gzip")) {
            return decompressWithGzip(bArr);
        }
        return (isZstdValid() && str.equalsIgnoreCase("zstd")) ? Zstd.decompress(bArr) : bArr;
    }

    public static byte[] decompressWithGzip(byte[] bArr) throws Exception {
        GZIPInputStream gZIPInputStream;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPInputStream gZIPInputStream2 = null;
        try {
            gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        } catch (Throwable th) {
            th = th;
        }
        try {
            byte[] bArr2 = new byte[1024];
            while (true) {
                int i = gZIPInputStream.read(bArr2);
                if (i > 0) {
                    byteArrayOutputStream.write(bArr2, 0, i);
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            }
            gZIPInputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPInputStream2 = gZIPInputStream;
            if (gZIPInputStream2 != null) {
                try {
                    gZIPInputStream2.close();
                } catch (Exception unused2) {
                    throw th;
                }
            }
            byteArrayOutputStream.close();
            throw th;
        }
    }

    public static int getBodyDeflatedType(String str) {
        if ("gzip".equalsIgnoreCase(str)) {
            return 1;
        }
        if (BrightRemindSetting.BRIGHT_REMIND.equalsIgnoreCase(str)) {
            return 2;
        }
        if ("zstd".equalsIgnoreCase(str)) {
            return 3;
        }
        return "zstd-d".equalsIgnoreCase(str) ? 4 : 0;
    }

    public static byte[] compress(String str, byte[] bArr) throws IOException {
        if (bArr != null && bArr.length > 0) {
            if (str.equalsIgnoreCase("gzip")) {
                return compressWithGzip(bArr);
            }
            if (isZstdValid() && str.equalsIgnoreCase("zstd")) {
                return Zstd.compress(bArr, 1);
            }
        }
        return null;
    }

    public static byte[] compressWithGzip(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static Pair<OutputStream, ZstdStreamDeflater> getOutputStream(String str, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        if (str.equalsIgnoreCase("gzip")) {
            return Pair.create(new GZIPOutputStream(byteArrayOutputStream), null);
        }
        if (!str.equalsIgnoreCase("zstd") || !isZstdValid()) {
            return null;
        }
        ZstdStreamDeflater zstdStreamDeflater = new ZstdStreamDeflater(1);
        return Pair.create(new ZstdOutputStream(byteArrayOutputStream, zstdStreamDeflater), zstdStreamDeflater);
    }
}

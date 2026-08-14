package mtopsdk.network.domain;

import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.network.util.NetworkUtils;

/* JADX INFO: loaded from: classes8.dex */
public abstract class ResponseBody {
    private static final String TAG = "mtopsdk.ResponseBody";
    private byte[] bodyBytes = null;

    public abstract InputStream byteStream();

    public abstract long contentLength() throws IOException;

    public abstract String contentType();

    public byte[] getBytes() throws IOException {
        if (this.bodyBytes == null) {
            this.bodyBytes = readBytes();
        }
        return this.bodyBytes;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] readBytes() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataInputStream dataInputStream;
        byte[] byteArray;
        byte[] bArr;
        long jContentLength = contentLength();
        if (jContentLength > 2147483647L) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        DataInputStream dataInputStream2 = null;
        try {
            dataInputStream = new DataInputStream(byteStream());
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        bArr = new byte[1024];
                    } catch (Exception e) {
                        e = e;
                        TBSdkLog.m86613e(TAG, "[readBytes] read bytes from byteStream error.", e);
                        NetworkUtils.closeQuietly(dataInputStream);
                        NetworkUtils.closeQuietly(byteArrayOutputStream);
                        byteArray = null;
                    }
                } catch (Throwable th) {
                    th = th;
                    dataInputStream2 = dataInputStream;
                    NetworkUtils.closeQuietly(dataInputStream2);
                    NetworkUtils.closeQuietly(byteArrayOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                byteArrayOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream = null;
                dataInputStream2 = dataInputStream;
                NetworkUtils.closeQuietly(dataInputStream2);
                NetworkUtils.closeQuietly(byteArrayOutputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            byteArrayOutputStream = null;
            dataInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
            NetworkUtils.closeQuietly(dataInputStream2);
            NetworkUtils.closeQuietly(byteArrayOutputStream);
            throw th;
        }
        while (true) {
            int i = dataInputStream.read(bArr);
            if (i == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
            if (byteArray != null) {
                return null;
            }
            if (jContentLength == -1 || jContentLength == byteArray.length) {
                return byteArray;
            }
            throw new IOException("Content-Length and stream length disagree");
        }
        byteArrayOutputStream.flush();
        byteArray = byteArrayOutputStream.toByteArray();
        NetworkUtils.closeQuietly(dataInputStream);
        NetworkUtils.closeQuietly(byteArrayOutputStream);
        if (byteArray != null) {
        }
    }
}

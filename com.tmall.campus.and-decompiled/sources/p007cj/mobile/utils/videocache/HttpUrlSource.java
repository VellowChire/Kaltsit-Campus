package p007cj.mobile.utils.videocache;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import p007cj.mobile.utils.videocache.sourcestorage.SourceInfoStorage;
import p007cj.mobile.utils.videocache.sourcestorage.SourceInfoStorageFactory;

/* JADX INFO: loaded from: classes.dex */
public class HttpUrlSource implements Source {
    public static final int MAX_REDIRECTS = 5;
    public HttpURLConnection connection;
    public InputStream inputStream;
    public SourceInfo sourceInfo;
    public final SourceInfoStorage sourceInfoStorage;

    public HttpUrlSource(String str) {
        this(str, SourceInfoStorageFactory.newEmptySourceInfoStorage());
    }

    private void fetchContentInfo() throws Throwable {
        InputStream inputStream;
        InputStream inputStream2;
        HttpURLConnection httpURLConnectionOpenConnection;
        HttpURLConnection httpURLConnection = null;
        inputStream = null;
        InputStream inputStream3 = null;
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnectionOpenConnection = openConnection(0, 10000);
        } catch (IOException unused) {
            inputStream2 = null;
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            int contentLength = httpURLConnectionOpenConnection.getContentLength();
            String contentType = httpURLConnectionOpenConnection.getContentType();
            inputStream3 = httpURLConnectionOpenConnection.getInputStream();
            SourceInfo sourceInfo = new SourceInfo(this.sourceInfo.url, contentLength, contentType);
            this.sourceInfo = sourceInfo;
            this.sourceInfoStorage.put(sourceInfo.url, sourceInfo);
            ProxyCacheUtils.close(inputStream3);
        } catch (IOException unused2) {
            InputStream inputStream4 = inputStream3;
            httpURLConnection2 = httpURLConnectionOpenConnection;
            inputStream2 = inputStream4;
            ProxyCacheUtils.close(inputStream2);
            if (httpURLConnection2 == null) {
                return;
            } else {
                httpURLConnectionOpenConnection = httpURLConnection2;
            }
        } catch (Throwable th2) {
            th = th2;
            InputStream inputStream5 = inputStream3;
            httpURLConnection = httpURLConnectionOpenConnection;
            inputStream = inputStream5;
            ProxyCacheUtils.close(inputStream);
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
        httpURLConnectionOpenConnection.disconnect();
    }

    private HttpURLConnection openConnection(int i, int i2) throws ProxyCacheException, IOException {
        HttpURLConnection httpURLConnection;
        boolean z;
        String headerField = this.sourceInfo.url;
        int i3 = 0;
        do {
            httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
            if (i > 0) {
                httpURLConnection.setRequestProperty("Range", "bytes=" + i + "-");
            }
            if (i2 > 0) {
                httpURLConnection.setConnectTimeout(i2);
                httpURLConnection.setReadTimeout(i2);
            }
            int responseCode = httpURLConnection.getResponseCode();
            z = responseCode == 301 || responseCode == 302 || responseCode == 303;
            if (z) {
                headerField = httpURLConnection.getHeaderField("Location");
                i3++;
                httpURLConnection.disconnect();
            }
            if (i3 > 5) {
                throw new ProxyCacheException("Too many redirects: " + i3);
            }
        } while (z);
        return httpURLConnection;
    }

    private int readSourceAvailableBytes(HttpURLConnection httpURLConnection, int i, int i2) throws IOException {
        int contentLength = httpURLConnection.getContentLength();
        return i2 == 200 ? contentLength : i2 == 206 ? contentLength + i : this.sourceInfo.length;
    }

    @Override // p007cj.mobile.utils.videocache.Source
    public void close() throws ProxyCacheException {
        HttpURLConnection httpURLConnection = this.connection;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (IllegalArgumentException | NullPointerException e) {
                throw new RuntimeException("Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.", e);
            }
        }
    }

    public synchronized String getMime() throws ProxyCacheException {
        try {
            if (TextUtils.isEmpty(this.sourceInfo.mime)) {
                fetchContentInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.sourceInfo.mime;
    }

    public String getUrl() {
        return this.sourceInfo.url;
    }

    @Override // p007cj.mobile.utils.videocache.Source
    public synchronized int length() throws ProxyCacheException {
        try {
            if (this.sourceInfo.length == Integer.MIN_VALUE) {
                fetchContentInfo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.sourceInfo.length;
    }

    @Override // p007cj.mobile.utils.videocache.Source
    public void open(int i) throws ProxyCacheException {
        try {
            HttpURLConnection httpURLConnectionOpenConnection = openConnection(i, -1);
            this.connection = httpURLConnectionOpenConnection;
            String contentType = httpURLConnectionOpenConnection.getContentType();
            this.inputStream = new BufferedInputStream(this.connection.getInputStream(), 8192);
            HttpURLConnection httpURLConnection = this.connection;
            SourceInfo sourceInfo = new SourceInfo(this.sourceInfo.url, readSourceAvailableBytes(httpURLConnection, i, httpURLConnection.getResponseCode()), contentType);
            this.sourceInfo = sourceInfo;
            this.sourceInfoStorage.put(sourceInfo.url, sourceInfo);
        } catch (IOException e) {
            throw new ProxyCacheException("Error opening connection for " + this.sourceInfo.url + " with offset " + i, e);
        }
    }

    @Override // p007cj.mobile.utils.videocache.Source
    public int read(byte[] bArr) throws ProxyCacheException {
        InputStream inputStream = this.inputStream;
        if (inputStream == null) {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url + ": connection is absent!");
        }
        try {
            return inputStream.read(bArr, 0, bArr.length);
        } catch (InterruptedIOException e) {
            throw new InterruptedProxyCacheException("Reading source " + this.sourceInfo.url + " is interrupted", e);
        } catch (IOException e2) {
            throw new ProxyCacheException("Error reading data from " + this.sourceInfo.url, e2);
        }
    }

    public String toString() {
        return "HttpUrlSource{sourceInfo='" + this.sourceInfo + C3781i.f5608d;
    }

    public HttpUrlSource(String str, SourceInfoStorage sourceInfoStorage) {
        this.sourceInfoStorage = (SourceInfoStorage) Preconditions.checkNotNull(sourceInfoStorage);
        SourceInfo sourceInfo = sourceInfoStorage.get(str);
        this.sourceInfo = sourceInfo == null ? new SourceInfo(str, Integer.MIN_VALUE, ProxyCacheUtils.getSupposablyMime(str)) : sourceInfo;
    }

    public HttpUrlSource(HttpUrlSource httpUrlSource) {
        this.sourceInfo = httpUrlSource.sourceInfo;
        this.sourceInfoStorage = httpUrlSource.sourceInfoStorage;
    }
}

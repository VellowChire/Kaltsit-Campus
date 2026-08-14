package com.taobao.android.riverlogger.inspector;

import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes6.dex */
class Downloader implements Runnable {
    private final FinishedCallback _callback;
    private final String _url;
    public String errorMsg;
    public Map<String, List<String>> header;
    public int statusCode;
    private final ByteArrayOutputStream _data = new ByteArrayOutputStream(8192);
    public int errorCode = 0;

    public interface FinishedCallback {
        void finished(int i, Downloader downloader);
    }

    private Downloader(String str, FinishedCallback finishedCallback) {
        this._url = str;
        this._callback = finishedCallback;
    }

    public String contentString() {
        if (this.errorCode == 0) {
            try {
                return this._data.toString(SymbolExpUtil.CHARSET_UTF8);
            } catch (UnsupportedEncodingException unused) {
                return "";
            }
        }
        return "";
    }

    public byte[] contentData() {
        if (this.errorCode == 0) {
            return this._data.toByteArray();
        }
        return null;
    }

    public static void sendRequest(@NonNull String str, @NonNull FinishedCallback finishedCallback) {
        AsyncTask.THREAD_POOL_EXECUTOR.execute(new Downloader(str, finishedCallback));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        InputStream inputStream = null;
        Object[] objArr = 0;
        InputStream inputStream2 = null;
        Object[] objArr2 = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(this._url).openConnection();
                try {
                    httpURLConnection.setInstanceFollowRedirects(true);
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
                    int responseCode = httpURLConnection.getResponseCode();
                    this.statusCode = responseCode;
                    if (responseCode == 200) {
                        inputStream2 = httpURLConnection.getInputStream();
                        this.header = httpURLConnection.getHeaderFields();
                        if (TextUtils.equals("gzip", httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_ENCODING))) {
                            inputStream2 = new GZIPInputStream(inputStream2);
                        }
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = inputStream2.read(bArr, 0, 8192);
                            if (i == -1) {
                                break;
                            } else {
                                this._data.write(bArr, 0, i);
                            }
                        }
                    } else {
                        this.errorCode = -1;
                        this.errorMsg = "status code " + this.statusCode;
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    this.errorCode = -2;
                    this.errorMsg = e.toString();
                    if (0 != 0) {
                        try {
                            (objArr2 == true ? 1 : 0).close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (httpURLConnection != null) {
                    }
                    this._callback.finished(this.errorCode, this);
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    try {
                        inputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                if (0 != 0) {
                    throw th;
                }
                (objArr == true ? 1 : 0).disconnect();
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
            }
            if (0 != 0) {
            }
        }
        httpURLConnection.disconnect();
        this._callback.finished(this.errorCode, this);
    }
}

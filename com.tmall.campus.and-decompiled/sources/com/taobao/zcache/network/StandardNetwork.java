package com.taobao.zcache.network;

import android.text.TextUtils;
import com.taobao.zcache.NetworkAdaptor;
import com.taobao.zcache.NetworkRequest;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes7.dex */
public class StandardNetwork extends NetworkAdaptor {
    public final HttpURLConnection connection;

    public StandardNetwork(NetworkRequest networkRequest) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(networkRequest.getUrl()).openConnection();
        this.connection = httpURLConnection;
        if (networkRequest.getTimeout() > 0) {
            httpURLConnection.setConnectTimeout(networkRequest.getTimeout() * 1000);
        }
        httpURLConnection.setInstanceFollowRedirects(true);
        try {
            httpURLConnection.setRequestMethod("GET");
        } catch (ProtocolException unused) {
        }
        if (networkRequest.getHeader() != null) {
            for (Map.Entry<String, String> entry : networkRequest.getHeader().entrySet()) {
                this.connection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public int getStatusCode() {
        try {
            return this.connection.getResponseCode();
        } catch (IOException e) {
            setExceptionError(-4, e);
            return 0;
        }
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public String getHeaderField(String str) {
        return this.connection.getHeaderField(str);
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public Map<String, List<String>> getOriginHeaderFields() {
        return this.connection.getHeaderFields();
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public InputStream getInputStream() {
        try {
            InputStream inputStream = this.connection.getInputStream();
            if (!TextUtils.equals("gzip", getHeaderField(Constants.Protocol.CONTENT_ENCODING))) {
                return inputStream;
            }
            try {
                return new GZIPInputStream(inputStream);
            } catch (IOException e) {
                setExceptionError(-6, e);
                return null;
            }
        } catch (IOException e2) {
            setExceptionError(-5, e2);
            return null;
        }
    }

    @Override // com.taobao.zcache.NetworkAdaptor
    public void close() {
        this.connection.disconnect();
    }
}

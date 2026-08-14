package com.taobao.downloader.download.protocol.huc;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.downloader.Configuration;
import com.taobao.downloader.download.protocol.DLConfig;
import com.taobao.downloader.download.protocol.DLConnection;
import com.taobao.downloader.download.protocol.DLInputStream;
import com.taobao.downloader.util.LogUtil;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes6.dex */
public class HUCConnection implements DLConnection {
    public HttpURLConnection httpURLConnection;

    @Override // com.taobao.downloader.download.protocol.DLConnection
    public void openConnection(URL url, DLConfig dLConfig) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((!url.getProtocol().equals("http") || dLConfig.isLastConnect()) ? url : new URL(replaceUrlByIp(url.toString(), dLConfig.getConnectFailTime()))).openConnection();
        this.httpURLConnection = httpURLConnection;
        httpURLConnection.addRequestProperty("Host", url.getHost());
        this.httpURLConnection.setConnectTimeout(dLConfig.getConnectTimeout());
        this.httpURLConnection.setReadTimeout(dLConfig.getReadTimeout());
        this.httpURLConnection.setInstanceFollowRedirects(DLConfig.REDIRECTABLE);
    }

    @Override // com.taobao.downloader.download.protocol.DLConnection
    public void connect() throws IOException {
        this.httpURLConnection.connect();
    }

    @Override // com.taobao.downloader.download.protocol.DLConnection
    public int getStatusCode() throws Exception {
        return this.httpURLConnection.getResponseCode();
    }

    @Override // com.taobao.downloader.download.protocol.DLConnection
    public long getDownloadLength() {
        String headerField = this.httpURLConnection.getHeaderField(Constants.Protocol.CONTENT_LENGTH);
        if (TextUtils.isEmpty(headerField) || !TextUtils.isDigitsOnly(headerField)) {
            return 0L;
        }
        return Long.valueOf(headerField).longValue();
    }

    @Override // com.taobao.downloader.download.protocol.DLConnection
    public DLInputStream getInputStream() throws IOException {
        return new HUCInputStream(this.httpURLConnection.getInputStream());
    }

    @Override // com.taobao.downloader.download.protocol.DLConnection
    public void addRequestProperty(String str, String str2) {
        this.httpURLConnection.addRequestProperty(str, str2);
    }

    @Override // com.taobao.downloader.download.protocol.DLConnection
    public void disConnect() {
        this.httpURLConnection.disconnect();
    }

    @Override // com.taobao.downloader.download.protocol.DLConnection
    public String getErrorMsg() {
        if (this.httpURLConnection == null) {
            return "HttpResponse is empty!";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.httpURLConnection.getResponseCode());
            sb.append("\n");
            sb.append(this.httpURLConnection.getResponseMessage());
            sb.append("\n");
            Map<String, List<String>> headerFields = this.httpURLConnection.getHeaderFields();
            for (String str : headerFields.keySet()) {
                sb.append((Object) str);
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append(headerFields.get(str));
                sb.append("\n");
            }
            return sb.toString();
        } catch (Throwable th) {
            LogUtil.error("huc", "get error msg", th);
            return "";
        }
    }

    public final String replaceUrlByIp(String str, int i) {
        Context context = Configuration.sContext;
        return str;
    }
}

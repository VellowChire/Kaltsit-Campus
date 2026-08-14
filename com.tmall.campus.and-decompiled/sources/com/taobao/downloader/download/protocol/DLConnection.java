package com.taobao.downloader.download.protocol;

import java.io.IOException;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public interface DLConnection {
    void addRequestProperty(String str, String str2);

    void connect() throws IOException;

    void disConnect();

    long getDownloadLength();

    String getErrorMsg();

    DLInputStream getInputStream() throws IOException;

    int getStatusCode() throws Exception;

    void openConnection(URL url, DLConfig dLConfig) throws IOException;
}

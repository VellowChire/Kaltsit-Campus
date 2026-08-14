package com.taobao.slide.request;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes6.dex */
public interface IConnection {
    void addHeader(String str, String str2);

    void connect() throws IOException;

    void disconnect();

    String getResponse() throws IOException;

    int getResponseCode() throws IOException;

    void openConnection(String str) throws IOException;

    void setMethod(String str) throws ProtocolException;
}

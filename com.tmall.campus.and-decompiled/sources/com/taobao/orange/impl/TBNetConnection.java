package com.taobao.orange.impl;

import android.os.RemoteException;
import anet.channel.request.ByteArrayEntry;
import anetwork.channel.Request;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import anetwork.channel.entity.StringParam;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.util.OrangeUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class TBNetConnection implements INetConnection {
    public Connection connection;
    public DegradableNetwork network;
    public Map<String, String> params;
    public Request request;

    @Override // com.taobao.orange.inner.INetConnection
    public void openConnection(String str) throws IOException {
        this.network = new DegradableNetwork(GlobalOrange.context);
        RequestImpl requestImpl = new RequestImpl(str);
        this.request = requestImpl;
        requestImpl.setCharset(SymbolExpUtil.CHARSET_UTF8);
        this.request.setConnectTimeout(5000);
        this.request.setReadTimeout(5000);
        Map<String, String> map = this.params;
        if (map == null || map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, String> entry : this.params.entrySet()) {
            arrayList.add(new StringParam(entry.getKey(), entry.getValue()));
        }
        this.request.setParams(arrayList);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setMethod(String str) throws ProtocolException {
        Request request = this.request;
        if (request != null) {
            request.setMethod(str);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setParams(Map<String, String> map) {
        this.params = map;
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void addHeader(String str, String str2) {
        Request request = this.request;
        if (request != null) {
            request.addHeader(str, str2);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void setBody(byte[] bArr) throws IOException {
        Request request = this.request;
        if (request != null) {
            request.setBodyEntry(new ByteArrayEntry(bArr));
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public int getResponseCode() throws IOException {
        Connection connection = this.connection;
        if (connection == null) {
            return 0;
        }
        try {
            return connection.getStatusCode();
        } catch (RemoteException e) {
            throw new IOException(e);
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public String getResponse() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        ParcelableInputStream inputStream;
        RemoteException e;
        byte[] bArr;
        Connection connection = this.connection;
        if (connection == null) {
            return null;
        }
        try {
            inputStream = connection.getInputStream();
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        bArr = new byte[2048];
                    } catch (RemoteException e2) {
                        e = e2;
                        throw new IOException(e);
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (RemoteException e3) {
                byteArrayOutputStream = null;
                e = e3;
            } catch (Throwable th3) {
                byteArrayOutputStream = null;
                th = th3;
            }
        } catch (RemoteException e4) {
            byteArrayOutputStream = null;
            e = e4;
            inputStream = null;
        } catch (Throwable th4) {
            byteArrayOutputStream = null;
            th = th4;
            inputStream = null;
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
            th = th2;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (RemoteException unused) {
                }
            }
            OrangeUtils.close(byteArrayOutputStream);
            throw th;
        }
        String str = new String(byteArrayOutputStream.toByteArray(), SymbolExpUtil.CHARSET_UTF8);
        try {
            inputStream.close();
        } catch (RemoteException unused2) {
        }
        OrangeUtils.close(byteArrayOutputStream);
        return str;
    }

    @Override // com.taobao.orange.inner.INetConnection
    public Map<String, List<String>> getHeadFields() {
        Connection connection = this.connection;
        if (connection == null) {
            return null;
        }
        try {
            return connection.getConnHeadFields();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void connect() throws IOException {
        this.connection = this.network.getConnection(this.request, null);
    }

    @Override // com.taobao.orange.inner.INetConnection
    public void disconnect() {
        try {
            Connection connection = this.connection;
            if (connection != null) {
                connection.cancel();
            }
        } catch (RemoteException unused) {
        }
    }
}

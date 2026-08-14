package com.taobao.slide.request;

import android.content.Context;
import android.os.RemoteException;
import anetwork.channel.Request;
import anetwork.channel.aidl.Connection;
import anetwork.channel.aidl.ParcelableInputStream;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import anetwork.channel.entity.StringParam;
import com.taobao.slide.util.CommonUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TBConnection implements IConnection {
    public Connection connection;
    public Context ctx;
    public DegradableNetwork network;
    public Map<String, String> params;
    public Request request;

    public TBConnection(Context context) {
        this.ctx = context;
    }

    @Override // com.taobao.slide.request.IConnection
    public void openConnection(String str) {
        this.network = new DegradableNetwork(this.ctx);
        RequestImpl requestImpl = new RequestImpl(str);
        this.request = requestImpl;
        requestImpl.setCharset("UTF-8");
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

    @Override // com.taobao.slide.request.IConnection
    public void setMethod(String str) {
        this.request.setMethod(str);
    }

    @Override // com.taobao.slide.request.IConnection
    public void addHeader(String str, String str2) {
        this.request.addHeader(str, str2);
    }

    @Override // com.taobao.slide.request.IConnection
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // com.taobao.slide.request.IConnection
    public String getResponse() throws Throwable {
        ?? r0;
        Connection connection = this.connection;
        ParcelableInputStream parcelableInputStream = null;
        try {
            if (connection == null) {
                return null;
            }
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ParcelableInputStream inputStream = this.connection.getInputStream();
                    if (inputStream != null) {
                        byte[] bArr = new byte[2048];
                        while (true) {
                            int i = inputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i);
                        }
                    }
                    String str = new String(byteArrayOutputStream.toByteArray(), "UTF-8");
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (RemoteException unused) {
                        }
                    }
                    CommonUtil.close(byteArrayOutputStream);
                    return str;
                } catch (RemoteException e) {
                    e = e;
                    throw new IOException(e);
                }
            } catch (RemoteException e2) {
                e = e2;
            } catch (Throwable th) {
                th = th;
                r0 = 0;
                if (0 != 0) {
                    try {
                        parcelableInputStream.close();
                    } catch (RemoteException unused2) {
                    }
                }
                CommonUtil.close(r0);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r0 = connection;
        }
    }

    @Override // com.taobao.slide.request.IConnection
    public void connect() {
        this.connection = this.network.getConnection(this.request, null);
    }

    @Override // com.taobao.slide.request.IConnection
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

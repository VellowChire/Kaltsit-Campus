package com.byazt.p547nn;

import com.byazt.p323dg.C7503a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10788i;
import com.byazt.p772xn.InterfaceC10807w;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1129, 16})
public class C9191vf implements InterfaceC10788i<C9188dt> {
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(5:47|3|4|50|5)|(7:52|6|(1:8)(1:55)|41|40|43|44)|15|48|16|(1:18)|24|43|44|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        r10 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.ByteArrayOutputStream, java.io.Closeable] */
    @Override // com.byazt.p772xn.InterfaceC10788i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C9188dt<byte[]> call(InterfaceC10807w interfaceC10807w) throws Throwable {
        Closeable closeable;
        InputStream inputStream;
        byte[] byteArray;
        ?? byteArrayOutputStream;
        String message;
        ?? r6;
        HttpURLConnection httpURLConnection;
        byte[] bArr;
        InputStream inputStream2 = null;
        Map<String, String> mapM43266vf = null;
        int i = 0;
        try {
            try {
                httpURLConnection = (HttpURLConnection) new URL(interfaceC10807w.mo43265vf()).openConnection();
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setReadTimeout(5000);
                httpURLConnection.connect();
                inputStream = httpURLConnection.getInputStream();
            } catch (Throwable th) {
                th = th;
            }
            try {
                bArr = new byte[1024];
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (MalformedURLException e) {
                e = e;
                byteArray = null;
                byteArrayOutputStream = byteArray;
            } catch (IOException e2) {
                e = e2;
                byteArray = null;
                byteArrayOutputStream = byteArray;
                C8826qa.m41121a("InternalHttpClient", "IOException:" + e.getMessage());
                message = e.getMessage();
                r6 = byteArrayOutputStream;
                C7503a.m32099vf(inputStream);
                C7503a.m32099vf(r6);
                return new C9188dt<>(i, byteArray, message, mapM43266vf);
            } catch (Throwable th2) {
                th = th2;
                closeable = null;
                inputStream2 = inputStream;
                C7503a.m32099vf(inputStream2);
                C7503a.m32099vf(closeable);
                throw th;
            }
        } catch (MalformedURLException e3) {
            e = e3;
            inputStream = null;
            byteArray = null;
        } catch (IOException e4) {
            e = e4;
            inputStream = null;
            byteArray = null;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            C7503a.m32099vf(inputStream2);
            C7503a.m32099vf(closeable);
            throw th;
        }
        while (true) {
            try {
                int i2 = inputStream.read(bArr);
                if (i2 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            } catch (MalformedURLException e5) {
                e = e5;
                byteArray = null;
            } catch (IOException e6) {
                e = e6;
                byteArray = null;
            }
            C8826qa.m41121a("InternalHttpClient", "MalformedURLException:" + e.getMessage());
            message = e.getMessage();
            r6 = byteArrayOutputStream;
            C7503a.m32099vf(inputStream);
            C7503a.m32099vf(r6);
            return new C9188dt<>(i, byteArray, message, mapM43266vf);
        }
        i = 200;
        byteArray = byteArrayOutputStream.toByteArray();
        mapM43266vf = interfaceC10807w.mo43262a() ? m43266vf(httpURLConnection) : null;
        C7503a.m32099vf(inputStream);
        C7503a.m32099vf(byteArrayOutputStream);
        message = "success";
        return new C9188dt<>(i, byteArray, message, mapM43266vf);
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, String> m43266vf(HttpURLConnection httpURLConnection) {
        HashMap map = new HashMap();
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        for (String str : headerFields.keySet()) {
            List<String> list = headerFields.get(str);
            if (list != null && list.size() > 0) {
                map.put(str, list.get(0));
            }
        }
        return map;
    }
}

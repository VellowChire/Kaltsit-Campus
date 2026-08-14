package com.huawei.hms.framework.network.grs.p851c;

import android.content.Context;
import android.os.SystemClock;
import com.huawei.hms.framework.common.IoUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p849a.C12568c;
import com.huawei.hms.framework.network.grs.p854d.p855a.C12598a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.j */
/* JADX INFO: loaded from: classes5.dex */
public class CallableC12591j extends C12579b implements Callable<C12587f> {

    /* JADX INFO: renamed from: i */
    private static final String f53223i = "j";

    public CallableC12591j(String str, int i, InterfaceC12577a interfaceC12577a, Context context, String str2, GrsBaseInfo grsBaseInfo, C12568c c12568c) {
        super(str, i, interfaceC12577a, context, str2, grsBaseInfo, c12568c);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public C12587f call() {
        long j;
        long jCurrentTimeMillis;
        long jElapsedRealtime;
        String str = f53223i;
        Logger.m56457i(str, "Post call execute");
        long jCurrentTimeMillis2 = 0;
        try {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } catch (IOException e) {
            e = e;
            j = 0;
        }
        try {
            jCurrentTimeMillis2 = System.currentTimeMillis();
            HttpsURLConnection httpsURLConnectionM56639a = C12598a.m56639a(m56536c(), m56535b(), m56538e());
            byte[] bArr = null;
            InputStream inputStream = null;
            if (httpsURLConnectionM56639a == null) {
                Logger.m56461w(str, "create HttpsURLConnection instance by url return null.");
                return null;
            }
            httpsURLConnectionM56639a.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            httpsURLConnectionM56639a.setRequestMethod("POST");
            httpsURLConnectionM56639a.setDoOutput(true);
            httpsURLConnectionM56639a.setDoInput(true);
            httpsURLConnectionM56639a.connect();
            OutputStream outputStream = httpsURLConnectionM56639a.getOutputStream();
            outputStream.write(m56539f().m56494a("services", "").getBytes("UTF-8"));
            outputStream.close();
            int responseCode = httpsURLConnectionM56639a.getResponseCode();
            if (responseCode == 200) {
                try {
                    inputStream = httpsURLConnectionM56639a.getInputStream();
                    byte[] byteArray = IoUtils.toByteArray(inputStream);
                    IoUtils.closeSecure(inputStream);
                    bArr = byteArray;
                } catch (Throwable th) {
                    IoUtils.closeSecure(inputStream);
                    throw th;
                }
            }
            Map<String, List<String>> headerFields = httpsURLConnectionM56639a.getHeaderFields();
            httpsURLConnectionM56639a.disconnect();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            jCurrentTimeMillis = System.currentTimeMillis();
            this.f53160a = new C12587f(responseCode, headerFields, bArr == null ? new byte[0] : bArr, jElapsedRealtime2 - jElapsedRealtime);
        } catch (IOException e2) {
            e = e2;
            long j2 = jCurrentTimeMillis2;
            jCurrentTimeMillis2 = jElapsedRealtime;
            j = j2;
            long jElapsedRealtime3 = SystemClock.elapsedRealtime();
            jCurrentTimeMillis = System.currentTimeMillis();
            Logger.m56462w(f53223i, "RequestCallableV2 run task catch IOException", e);
            this.f53160a = new C12587f(e, jElapsedRealtime3 - jCurrentTimeMillis2);
            jCurrentTimeMillis2 = j;
        }
        long j3 = jCurrentTimeMillis;
        this.f53160a.m56584a(m56536c());
        this.f53160a.m56582a(m56537d());
        this.f53160a.m56586b(jCurrentTimeMillis2);
        this.f53160a.m56583a(j3);
        if (m56534a() != null) {
            m56534a().mo56530a(this.f53160a);
        }
        return this.f53160a;
    }
}

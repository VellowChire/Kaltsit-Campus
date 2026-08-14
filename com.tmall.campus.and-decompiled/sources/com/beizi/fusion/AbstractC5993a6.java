package com.beizi.fusion;

import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.a6 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5993a6 {
    /* JADX INFO: renamed from: a */
    public static HttpURLConnection m19470a(InterfaceC6393me interfaceC6393me) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(interfaceC6393me.mo22996a()).openConnection();
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(10000);
        String strM21235b = interfaceC6393me.mo22997b().m21235b();
        if (strM21235b.equalsIgnoreCase(EnumC6206fm.DOWNLOAD.m21235b()) || strM21235b.equalsIgnoreCase(EnumC6206fm.CACHE_IMAGE.m21235b())) {
            strM21235b = EnumC6206fm.GET.m21235b();
        }
        if (strM21235b.equalsIgnoreCase(EnumC6206fm.STREAM.m21235b())) {
            strM21235b = EnumC6206fm.POST.m21235b();
        }
        httpURLConnection.setRequestMethod(strM21235b);
        httpURLConnection.setInstanceFollowRedirects(false);
        C6428n5 c6428n5Mo23000e = interfaceC6393me.mo23000e();
        if (!c6428n5Mo23000e.isEmpty()) {
            Iterator it = c6428n5Mo23000e.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return httpURLConnection;
    }
}

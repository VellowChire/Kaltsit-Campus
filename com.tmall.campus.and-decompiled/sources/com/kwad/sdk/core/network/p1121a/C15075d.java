package com.kwad.sdk.core.network.p1121a;

import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1155ip.direct.C15368a;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15075d implements Dns {
    private static final Dns SYSTEM = Dns.SYSTEM;

    @Override // okhttp3.Dns
    public final List<InetAddress> lookup(String str) {
        String strM70075gM = C15368a.m70075gM(str);
        if (!TextUtils.isEmpty(strM70075gM)) {
            List<InetAddress> listAsList = Arrays.asList(InetAddress.getAllByName(strM70075gM));
            if (listAsList == null || listAsList.isEmpty()) {
                return SYSTEM.lookup(str);
            }
            C14994c.m68247d("IpDirect_OkHttpDns", "inetAddresses:" + listAsList);
            return listAsList;
        }
        C14994c.m68247d("IpDirect_OkHttpDns", "Dns.SYSTEM.lookup(hostname):" + Dns.SYSTEM.lookup(str));
        return SYSTEM.lookup(str);
    }
}

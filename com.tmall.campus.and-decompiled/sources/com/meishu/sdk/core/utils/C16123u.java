package com.meishu.sdk.core.utils;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.u */
/* JADX INFO: compiled from: FixedIpDns.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16123u implements Dns {

    /* JADX INFO: renamed from: a */
    public static volatile List<InetAddress> f60326a = new ArrayList();

    public C16123u(String str) {
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String str) throws UnknownHostException {
        return (!"sdk.1rtb.net".equals(str) || f60326a == null || f60326a.isEmpty()) ? Dns.SYSTEM.lookup(str) : f60326a;
    }
}

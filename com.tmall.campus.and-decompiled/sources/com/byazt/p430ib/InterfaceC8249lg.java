package com.byazt.p430ib;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ib.lg */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC8249lg {

    /* JADX INFO: renamed from: vf */
    public static final InterfaceC8249lg f36066vf = new InterfaceC8249lg() { // from class: com.byazt.ib.lg.1
        @Override // com.byazt.p430ib.InterfaceC8249lg
        /* JADX INFO: renamed from: vf */
        public List<InetAddress> mo37477vf(String str) throws UnknownHostException {
            if (str == null) {
                throw new UnknownHostException("hostname == null");
            }
            try {
                return Arrays.asList(InetAddress.getAllByName(str));
            } catch (Throwable unused) {
                return new ArrayList();
            }
        }
    };

    /* JADX INFO: renamed from: vf */
    List<InetAddress> mo37477vf(String str) throws UnknownHostException;
}

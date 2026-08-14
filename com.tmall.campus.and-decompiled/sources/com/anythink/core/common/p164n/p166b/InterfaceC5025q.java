package com.anythink.core.common.p164n.p166b;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.q */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC5025q {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC5025q f16435a = new InterfaceC5025q() { // from class: com.anythink.core.common.n.b.q.1
        @Override // com.anythink.core.common.p164n.p166b.InterfaceC5025q
        /* JADX INFO: renamed from: a */
        public final List<InetAddress> mo11567a(String str) throws UnknownHostException {
            if (str == null) {
                throw new UnknownHostException("hostname == null");
            }
            try {
                return Arrays.asList(InetAddress.getAllByName(str));
            } catch (NullPointerException e) {
                UnknownHostException unknownHostException = new UnknownHostException("Broken system behaviour for dns lookup of ".concat(str));
                unknownHostException.initCause(e);
                throw unknownHostException;
            }
        }
    };

    /* JADX INFO: renamed from: a */
    List<InetAddress> mo11567a(String str);
}

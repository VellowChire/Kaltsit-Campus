package com.kwad.framework.filedownloader.download;

import android.text.TextUtils;
import com.kwad.framework.filedownloader.p1063a.C14257d;
import com.kwad.framework.filedownloader.p1063a.InterfaceC14255b;
import com.kwad.framework.filedownloader.p1066d.C14271b;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class ConnectTask {
    final int aAO;
    final C14271b aAP;
    private C14276a aAQ;
    private String aAR;
    private Map<String, List<String>> aAS;
    private List<String> aAT;
    final String url;

    public /* synthetic */ ConnectTask(C14276a c14276a, int i, String str, String str2, C14271b c14271b, byte b) {
        this(c14276a, i, str, str2, c14271b);
    }

    private ConnectTask(C14276a c14276a, int i, String str, String str2, C14271b c14271b) {
        this.aAO = i;
        this.url = str;
        this.aAR = str2;
        this.aAP = c14271b;
        this.aAQ = c14276a;
    }

    /* JADX INFO: renamed from: BV */
    public final InterfaceC14255b m65744BV() {
        InterfaceC14255b interfaceC14255bM65794ca = C14277b.m65780Ca().m65794ca(this.url);
        m65741a(interfaceC14255bM65794ca);
        m65742b(interfaceC14255bM65794ca);
        m65743c(interfaceC14255bM65794ca);
        this.aAS = interfaceC14255bM65794ca.mo65603BO();
        if (C14292d.aDr) {
            C14292d.m65880c(this, "%s request header %s", Integer.valueOf(this.aAO), this.aAS);
        }
        interfaceC14255bM65794ca.execute();
        ArrayList arrayList = new ArrayList();
        this.aAT = arrayList;
        return C14257d.m65611a(this.aAS, interfaceC14255bM65794ca, arrayList);
    }

    /* JADX INFO: renamed from: a */
    private void m65741a(InterfaceC14255b interfaceC14255b) {
        HashMap<String, List<String>> mapM65711CW;
        C14271b c14271b = this.aAP;
        if (c14271b == null || (mapM65711CW = c14271b.m65711CW()) == null) {
            return;
        }
        if (C14292d.aDr) {
            C14292d.m65882e(this, "%d add outside header: %s", Integer.valueOf(this.aAO), mapM65711CW);
        }
        for (Map.Entry<String, List<String>> entry : mapM65711CW.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (value != null) {
                Iterator<String> it = value.iterator();
                while (it.hasNext()) {
                    interfaceC14255b.addHeader(key, it.next());
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m65742b(InterfaceC14255b interfaceC14255b) {
        String strM65906c;
        if (!TextUtils.isEmpty(this.aAR)) {
            interfaceC14255b.addHeader("If-Match", this.aAR);
        }
        C14276a c14276a = this.aAQ;
        if (c14276a.aAY == 0) {
            strM65906c = C14294f.m65906c("bytes=%d-", Long.valueOf(c14276a.aAX));
        } else {
            strM65906c = C14294f.m65906c("bytes=%d-%d", Long.valueOf(c14276a.aAX), Long.valueOf(this.aAQ.aAY));
        }
        interfaceC14255b.addHeader("Range", strM65906c);
    }

    /* JADX INFO: renamed from: c */
    private void m65743c(InterfaceC14255b interfaceC14255b) {
        C14271b c14271b = this.aAP;
        if (c14271b == null || c14271b.m65711CW().get(RequestParamsUtils.USER_AGENT_KEY) == null) {
            interfaceC14255b.addHeader(RequestParamsUtils.USER_AGENT_KEY, C14294f.m65893DF());
        }
    }

    /* JADX INFO: renamed from: BW */
    public final boolean m65745BW() {
        return this.aAQ.aAX > 0;
    }

    /* JADX INFO: renamed from: BX */
    public final String m65746BX() {
        List<String> list = this.aAT;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.aAT.get(r0.size() - 1);
    }

    public final Map<String, List<String>> getRequestHeader() {
        return this.aAS;
    }

    /* JADX INFO: renamed from: BY */
    public final C14276a m65747BY() {
        return this.aAQ;
    }

    public class Reconnect extends Throwable {
        private static final long serialVersionUID = 2940866805654257562L;

        public Reconnect() {
        }
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.ConnectTask$a */
    public static class C14274a {
        private C14271b aAP;
        private String aAR;
        private Integer aAU;
        private C14276a aAV;
        private String url;

        /* JADX INFO: renamed from: cK */
        public final C14274a m65753cK(int i) {
            this.aAU = Integer.valueOf(i);
            return this;
        }

        /* JADX INFO: renamed from: bY */
        public final C14274a m65751bY(String str) {
            this.url = str;
            return this;
        }

        /* JADX INFO: renamed from: bZ */
        public final C14274a m65752bZ(String str) {
            this.aAR = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C14274a m65749a(C14271b c14271b) {
            this.aAP = c14271b;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C14274a m65750a(C14276a c14276a) {
            this.aAV = c14276a;
            return this;
        }

        /* JADX INFO: renamed from: BZ */
        public final ConnectTask m65748BZ() {
            C14276a c14276a;
            Integer num = this.aAU;
            if (num == null || (c14276a = this.aAV) == null || this.url == null) {
                throw new IllegalArgumentException();
            }
            return new ConnectTask(c14276a, num.intValue(), this.url, this.aAR, this.aAP, (byte) 0);
        }
    }
}

package com.anythink.core.common.p164n.p165a;

import android.text.TextUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;

/* JADX INFO: renamed from: com.anythink.core.common.n.a.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4925c {

    /* JADX INFO: renamed from: a */
    private static volatile C4925c f15406a;

    /* JADX INFO: renamed from: c */
    private volatile InterfaceC4931i[] f15408c;

    /* JADX INFO: renamed from: d */
    private volatile C4933k f15409d = null;

    /* JADX INFO: renamed from: e */
    private InterfaceC4931i f15410e = null;

    /* JADX INFO: renamed from: b */
    private final C4932j<String, C4934l[]> f15407b = new C4932j<>();

    private C4925c() {
    }

    /* JADX INFO: renamed from: a */
    public static C4925c m11817a() {
        if (f15406a == null) {
            synchronized (C4925c.class) {
                try {
                    if (f15406a == null) {
                        f15406a = new C4925c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15406a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m11827a(C4933k c4933k, InterfaceC4931i[] interfaceC4931iArr) {
        if (c4933k == null) {
            try {
                c4933k = C4933k.f15454j;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f15409d = c4933k;
        this.f15408c = interfaceC4931iArr;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized boolean m11828b() {
        if (this.f15408c != null) {
            if (this.f15408c.length > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static C4934l[] m11819a(C4934l[] c4934lArr) {
        ArrayList arrayList = new ArrayList(c4934lArr.length);
        for (C4934l c4934l : c4934lArr) {
            if (c4934l != null && (c4934l.m11869a() || c4934l.m11870b())) {
                arrayList.add(c4934l);
            }
        }
        return (C4934l[]) arrayList.toArray(new C4934l[arrayList.size()]);
    }

    /* JADX INFO: renamed from: b */
    private static String[] m11822b(C4934l[] c4934lArr) {
        if (c4934lArr == null || c4934lArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(c4934lArr.length);
        for (C4934l c4934l : c4934lArr) {
            arrayList.add(c4934l.f15467g);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m11818a(String str) {
        if (str == null || str.length() < 7 || str.length() > 15 || str.contains("-")) {
            return false;
        }
        try {
            int iIndexOf = str.indexOf(46);
            if (iIndexOf != -1 && Integer.parseInt(str.substring(0, iIndexOf)) > 255) {
                return false;
            }
            int i = iIndexOf + 1;
            int iIndexOf2 = str.indexOf(46, i);
            if (iIndexOf2 != -1 && Integer.parseInt(str.substring(i, iIndexOf2)) > 255) {
                return false;
            }
            int i2 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(46, i2);
            if (iIndexOf3 != -1 && Integer.parseInt(str.substring(i2, iIndexOf3)) > 255 && Integer.parseInt(str.substring(iIndexOf3 + 1, str.length() - 1)) > 255) {
                if (str.charAt(str.length() - 1) != '.') {
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m11823c() {
        this.f15407b.clear();
    }

    /* JADX INFO: renamed from: b */
    private C4934l[] m11821b(String str) {
        return m11820b(new C4930h(str));
    }

    /* JADX INFO: renamed from: b */
    private C4934l[] m11820b(C4930h c4930h) throws IOException {
        if (c4930h == null) {
            throw new IOException("null domain");
        }
        String str = c4930h.f15438a;
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("empty domain " + c4930h.f15438a);
        }
        if (m11818a(c4930h.f15438a)) {
            return new C4934l[]{new C4934l(c4930h.f15438a, 1, -1, new Date().getTime(), 0, "")};
        }
        return m11824c(c4930h);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0049  */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C4934l[] m11824c(C4930h c4930h) throws UnknownHostException {
        C4934l[] c4934lArr;
        C4934l[] c4934lArrMo11833a = this.f15407b.get(c4930h.f15438a);
        Exception e = null;
        if (c4934lArrMo11833a == null || c4934lArrMo11833a.length == 0) {
            c4934lArr = null;
        } else {
            ArrayList arrayList = new ArrayList(c4934lArrMo11833a.length);
            for (C4934l c4934l : c4934lArrMo11833a) {
                if (c4934l != null && !TextUtils.isEmpty(c4934l.f15467g)) {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    int i = c4934l.f15469i;
                    if (i == -1 || c4934l.f15470j + ((long) i) > jCurrentTimeMillis) {
                        arrayList.add(c4934l);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                c4934lArr = (C4934l[]) arrayList.toArray(new C4934l[arrayList.size()]);
            }
        }
        if (c4934lArr != null && c4934lArr.length > 0) {
            return c4934lArr;
        }
        if (this.f15408c == null || this.f15408c.length == 0) {
            throw new IllegalArgumentException("no resolver");
        }
        for (InterfaceC4931i interfaceC4931i : this.f15408c) {
            try {
                c4934lArrMo11833a = interfaceC4931i.mo11833a(c4930h);
                if (c4934lArrMo11833a != null && c4934lArrMo11833a.length > 0) {
                    this.f15410e = interfaceC4931i;
                    break;
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        if (c4934lArrMo11833a == null || c4934lArrMo11833a.length == 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(c4930h.f15438a);
            sb.append(TextNode.PADDING_TEXT);
            sb.append(e != null ? e.getMessage() : "");
            throw new UnknownHostException(sb.toString());
        }
        C4934l[] c4934lArrM11819a = m11819a(c4934lArrMo11833a);
        if (c4934lArrM11819a.length == 0) {
            throw new UnknownHostException("no A/AAAA records");
        }
        this.f15407b.put(c4930h.f15438a, c4934lArrM11819a);
        return c4934lArrM11819a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized C4935m m11826a(C4930h c4930h) {
        String[] strArr;
        try {
            C4934l[] c4934lArrM11820b = m11820b(c4930h);
            if (c4934lArrM11820b == null || c4934lArrM11820b.length == 0) {
                strArr = null;
            } else {
                ArrayList arrayList = new ArrayList(c4934lArrM11820b.length);
                for (C4934l c4934l : c4934lArrM11820b) {
                    arrayList.add(c4934l.f15467g);
                }
                if (arrayList.size() != 0) {
                    strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
                }
            }
            if (strArr != null && strArr.length != 0) {
                InetAddress[] inetAddressArr = new InetAddress[strArr.length];
                for (int i = 0; i < strArr.length; i++) {
                    inetAddressArr[i] = InetAddress.getByName(strArr[i]);
                }
                return new C4935m(inetAddressArr, this.f15410e);
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    private static C4934l[] m11825c(C4934l[] c4934lArr) {
        if (c4934lArr == null || c4934lArr.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(c4934lArr.length);
        for (C4934l c4934l : c4934lArr) {
            if (c4934l != null && !TextUtils.isEmpty(c4934l.f15467g)) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                int i = c4934l.f15469i;
                if (i == -1 || c4934l.f15470j + ((long) i) > jCurrentTimeMillis) {
                    arrayList.add(c4934l);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (C4934l[]) arrayList.toArray(new C4934l[arrayList.size()]);
    }
}

package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.maps.AMapException;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.amap.api.col.3l.ey */
/* JADX INFO: compiled from: AbstractBasicHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3936ey<T, V> extends AbstractC3887db {

    /* JADX INFO: renamed from: a */
    public T f6615a;

    /* JADX INFO: renamed from: c */
    public Context f6617c;

    /* JADX INFO: renamed from: d */
    public String f6618d;

    /* JADX INFO: renamed from: b */
    public int f6616b = 1;

    /* JADX INFO: renamed from: e */
    public boolean f6619e = false;

    /* JADX INFO: renamed from: a */
    public V mo3684a(C4021ib c4021ib) throws C3935ex {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public abstract V mo3685a(String str) throws C3935ex;

    public AbstractC3936ey(Context context, T t) {
        m4226a(context, t);
    }

    /* JADX INFO: renamed from: a */
    public final void m4226a(Context context, T t) {
        this.f6617c = context;
        this.f6615a = t;
        this.f6616b = 1;
        setSoTimeout(30000);
        setConnectionTimeout(30000);
    }

    /* JADX INFO: renamed from: a */
    public V mo3686a(byte[] bArr) throws C3935ex {
        String str;
        try {
            str = new String(bArr, SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (str == null || "".equals(str)) {
            return null;
        }
        C3939fa.m4235a(str);
        return mo3685a(str);
    }

    /* JADX INFO: renamed from: d */
    public final V m4227d() throws C3935ex {
        if (this.f6615a == null) {
            return null;
        }
        try {
            return m4228e();
        } catch (C3935ex e) {
            C3908dx.m3952a(e);
            throw e;
        }
    }

    /* JADX INFO: renamed from: e */
    public final V m4228e() throws C3935ex {
        V vMo3688b = null;
        int i = 0;
        while (i < this.f6616b) {
            try {
                setProxy(C3955fq.m4500a(this.f6617c));
                if (this.f6619e) {
                    vMo3688b = mo3687b(makeHttpRequestNeedHeader());
                } else {
                    vMo3688b = mo3688b(makeHttpRequest());
                }
                i = this.f6616b;
            } catch (C3935ex e) {
                i++;
                if (i >= this.f6616b) {
                    throw new C3935ex(e.m4225a());
                }
            } catch (C3944ff e2) {
                i++;
                if (i < this.f6616b) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused) {
                        if (AMapException.ERROR_CONNECTION.equals(e2.getMessage()) || AMapException.ERROR_SOCKET.equals(e2.getMessage()) || AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                            throw new C3935ex(com.amap.api.services.core.AMapException.AMAP_CLIENT_NETWORK_EXCEPTION);
                        }
                        throw new C3935ex(e2.m4271a());
                    }
                } else {
                    if (AMapException.ERROR_CONNECTION.equals(e2.getMessage()) || AMapException.ERROR_SOCKET.equals(e2.getMessage()) || AMapException.ERROR_UNKNOWN.equals(e2.m4271a()) || AMapException.ERROR_UNKNOW_SERVICE.equals(e2.getMessage())) {
                        throw new C3935ex(com.amap.api.services.core.AMapException.AMAP_CLIENT_NETWORK_EXCEPTION);
                    }
                    throw new C3935ex(e2.m4271a());
                }
            }
        }
        return vMo3688b;
    }

    /* JADX INFO: renamed from: b */
    public final V mo3688b(byte[] bArr) throws C3935ex {
        return mo3686a(bArr);
    }

    /* JADX INFO: renamed from: b */
    public final V mo3687b(C4021ib c4021ib) throws C3935ex {
        return mo3684a(c4021ib);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getRequestHead() {
        C3956fr c3956frM3941a = C3908dx.m3941a();
        String strM4507b = c3956frM3941a != null ? c3956frM3941a.m4507b() : null;
        Hashtable hashtable = new Hashtable(16);
        hashtable.put(RequestParamsUtils.USER_AGENT_KEY, C4112w.f7978c);
        hashtable.put("Accept-Encoding", "gzip");
        hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", strM4507b, "3dmap"));
        hashtable.put("X-INFO", C3947fi.m4367b(this.f6617c));
        hashtable.put("key", C3945fg.m4293f(this.f6617c));
        hashtable.put("logversion", XStateConstants.VALUE_SSR_PV);
        return hashtable;
    }
}

package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.col.p094s.AbstractC4218du;
import com.amap.api.col.p094s.C4125ai;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.amap.api.col.s.a */
/* JADX INFO: compiled from: BasicHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4116a<T, V> extends AbstractC4168by {

    /* JADX INFO: renamed from: b */
    public T f8082b;

    /* JADX INFO: renamed from: e */
    public Context f8085e;

    /* JADX INFO: renamed from: a */
    public boolean f8081a = true;

    /* JADX INFO: renamed from: c */
    public int f8083c = 1;

    /* JADX INFO: renamed from: d */
    public String f8084d = "";

    /* JADX INFO: renamed from: g */
    public int f8087g = 1;

    /* JADX INFO: renamed from: f */
    public String f8086f = "";

    /* JADX INFO: renamed from: a */
    public abstract V mo5698a(String str) throws AMapException;

    /* JADX INFO: renamed from: d */
    public C4125ai.b mo5705d() {
        return null;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: f */
    public Map<String, String> mo5706f() {
        return null;
    }

    public AbstractC4116a(Context context, T t) {
        m5700a(context, t);
    }

    /* JADX INFO: renamed from: a */
    public final void m5700a(Context context, T t) {
        this.f8085e = context;
        this.f8082b = t;
        this.f8083c = 1;
        m6499b(ServiceSettings.getInstance().getSoTimeOut());
        m6495a(ServiceSettings.getInstance().getConnectionTimeOut());
    }

    /* JADX INFO: renamed from: j */
    private String m5695j() {
        return this.f8086f;
    }

    /* JADX INFO: renamed from: z */
    private String m5696z() {
        String strMo5979a = mo5979a();
        if (strMo5979a == null) {
            return null;
        }
        try {
            int iIndexOf = strMo5979a.indexOf(".com/");
            int iIndexOf2 = strMo5979a.indexOf("?");
            if (iIndexOf2 == -1) {
                return strMo5979a.substring(iIndexOf + 5);
            }
            return strMo5979a.substring(iIndexOf + 5, iIndexOf2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public V mo5699a(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, SymbolExpUtil.CHARSET_UTF8);
        } catch (Exception e) {
            C4249j.m6618a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        C4249j.m6621b(str);
        return mo5698a(str);
    }

    /* JADX INFO: renamed from: b */
    public final V m5702b() throws AMapException {
        if (this.f8082b == null) {
            return null;
        }
        try {
            return m5697A();
        } catch (AMapException e) {
            C4135as.m5797a(m5696z(), m5695j(), e);
            throw e;
        }
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: c */
    public final String mo5704c() {
        return "sea";
    }

    /* JADX INFO: renamed from: A */
    public final V m5697A() throws AMapException {
        Object obj;
        C4125ai c4125aiM5724a;
        C4125ai.c cVarM5725a;
        Object obj2;
        try {
            C4125ai.b bVarMo5705d = mo5705d();
            boolean zM5731b = C4125ai.m5724a().m5731b(bVarMo5705d);
            boolean z = false;
            int i = 0;
            boolean z2 = false;
            V vM5703b = null;
            while (i < this.f8083c) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    try {
                        try {
                            int protocol = ServiceSettings.getInstance().getProtocol();
                            C4167bx.m6077a().m6082a(this.f8085e);
                            C4217dt c4217dtM6488b = C4217dt.m6488b();
                            if (zM5731b && (cVarM5725a = C4125ai.m5724a().m5725a(bVarMo5705d)) != null && (obj2 = cVarM5725a.f8113a) != null) {
                                try {
                                    C4135as.m5796a(this.f8085e, bVarMo5705d.f8111a, cVarM5725a.f8114b);
                                    z2 = true;
                                    vM5703b = (V) obj2;
                                } catch (C4160bq e) {
                                    e = e;
                                    z2 = true;
                                    vM5703b = (V) obj2;
                                    C4135as.m5795a(this.f8085e, m5696z(), System.currentTimeMillis() - jCurrentTimeMillis, z);
                                    i++;
                                    if (i >= this.f8083c) {
                                        if (!com.amap.api.maps.AMapException.ERROR_CONNECTION.equals(e.getMessage()) && !com.amap.api.maps.AMapException.ERROR_SOCKET.equals(e.getMessage()) && !com.amap.api.maps.AMapException.ERROR_UNKNOWN.equals(e.m5905a()) && !com.amap.api.maps.AMapException.ERROR_UNKNOW_SERVICE.equals(e.getMessage())) {
                                            throw new AMapException(e.m5905a(), 1, e.m5909c());
                                        }
                                        throw new AMapException(AMapException.AMAP_CLIENT_NETWORK_EXCEPTION, 1, e.m5909c());
                                    }
                                    try {
                                        Thread.sleep(this.f8087g * 1000);
                                        if (zM5731b && !z2) {
                                            C4125ai.m5724a().m5728a(bVarMo5705d, vM5703b);
                                        }
                                    } catch (InterruptedException unused) {
                                        if (!com.amap.api.maps.AMapException.ERROR_CONNECTION.equals(e.getMessage()) && !com.amap.api.maps.AMapException.ERROR_SOCKET.equals(e.getMessage()) && !com.amap.api.maps.AMapException.ERROR_UNKNOW_SERVICE.equals(e.getMessage())) {
                                            throw new AMapException(e.m5905a(), 1, e.m5909c());
                                        }
                                        throw new AMapException(AMapException.AMAP_CLIENT_NETWORK_EXCEPTION, 1, e.m5909c());
                                    }
                                } catch (AMapException e2) {
                                    e = e2;
                                    z2 = true;
                                    vM5703b = (V) obj2;
                                    C4135as.m5795a(this.f8085e, m5696z(), System.currentTimeMillis() - jCurrentTimeMillis, z);
                                    i++;
                                    if (i >= this.f8083c) {
                                        throw e;
                                    }
                                    if (zM5731b && !z2) {
                                        c4125aiM5724a = C4125ai.m5724a();
                                        c4125aiM5724a.m5728a(bVarMo5705d, vM5703b);
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    z2 = true;
                                    obj = obj2;
                                    if (zM5731b) {
                                        C4125ai.m5724a().m5728a(bVarMo5705d, obj);
                                    }
                                    throw th;
                                }
                            }
                            if (vM5703b == null) {
                                byte[] bArrM5701a = m5701a(protocol, c4217dtM6488b, this);
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                vM5703b = m5703b(bArrM5701a);
                                C4135as.m5795a(this.f8085e, m5696z(), jCurrentTimeMillis2 - jCurrentTimeMillis, true);
                            }
                            i = this.f8083c;
                        } catch (Throwable th2) {
                            th = th2;
                            obj = vM5703b;
                            if (zM5731b && !z2) {
                                C4125ai.m5724a().m5728a(bVarMo5705d, obj);
                            }
                            throw th;
                        }
                    } catch (C4160bq e3) {
                        e = e3;
                    } catch (AMapException e4) {
                        e = e4;
                    }
                    if (!zM5731b || z2) {
                        z = false;
                    } else {
                        c4125aiM5724a = C4125ai.m5724a();
                        c4125aiM5724a.m5728a(bVarMo5705d, vM5703b);
                    }
                } catch (Throwable th3) {
                    th = th3;
                    obj = null;
                }
            }
            return vM5703b;
        } catch (AMapException e5) {
            throw e5;
        } catch (Throwable th4) {
            th4.printStackTrace();
            throw new AMapException(AMapException.AMAP_CLIENT_UNKNOWN_ERROR);
        }
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m5701a(int i, C4217dt c4217dt, AbstractC4168by abstractC4168by) throws C4160bq {
        C4219dv c4219dvM6491e;
        m6498a(i == 1 ? AbstractC4218du.c.HTTP : AbstractC4218du.c.HTTPS);
        if (this.f8081a) {
            c4219dvM6491e = C4212do.m6415a(abstractC4168by);
        } else {
            c4219dvM6491e = C4217dt.m6491e(abstractC4168by);
        }
        if (c4219dvM6491e == null) {
            return null;
        }
        byte[] bArr = c4219dvM6491e.f8874a;
        this.f8086f = c4219dvM6491e.f8877d;
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public final V m5703b(byte[] bArr) throws AMapException {
        return mo5699a(bArr);
    }
}

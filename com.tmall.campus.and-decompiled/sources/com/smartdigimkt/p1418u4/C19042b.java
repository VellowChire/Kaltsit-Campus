package com.smartdigimkt.p1418u4;

import android.text.TextUtils;
import com.smartdigimkt.p1399r4.C18807d;
import com.smartdigimkt.p1399r4.InterfaceC18804a;
import com.smartdigimkt.p1405s4.AbstractC18874d;
import com.smartdigimkt.p1405s4.AbstractC18890r;
import com.smartdigimkt.p1405s4.C18878f;
import com.smartdigimkt.p1405s4.C18896x;
import com.smartdigimkt.p1405s4.C18898z;
import com.smartdigimkt.p1405s4.RunnableC18893u;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.u4.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C19042b implements InterfaceC18804a {

    /* JADX INFO: renamed from: a */
    public final C18898z f70231a;

    /* JADX INFO: renamed from: b */
    public final int f70232b;

    public C19042b(C18807d c18807d) {
        C18898z c18898z;
        C18896x c18896x = new C18896x(c18807d.f68817a, c18807d.f68818b);
        c18896x.f68953c = false;
        if (TextUtils.isEmpty(c18896x.f68951a) || TextUtils.isEmpty(c18896x.f68952b)) {
            c18898z = null;
        } else {
            String str = c18896x.f68951a + c18896x.f68952b;
            ConcurrentHashMap concurrentHashMap = C18896x.f68950d;
            c18898z = (C18898z) concurrentHashMap.get(str);
            if (c18898z == null) {
                synchronized (C18896x.class) {
                    try {
                        c18898z = (C18898z) concurrentHashMap.get(str);
                        if (c18898z == null) {
                            c18898z = new C18898z(c18896x.f68951a, c18896x.f68952b, c18896x.f68953c);
                            concurrentHashMap.put(str, c18898z);
                        }
                    } finally {
                    }
                }
            }
        }
        this.f70231a = c18898z;
        this.f70232b = c18807d.f68820d;
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77577a(Object obj, String str) {
        mo77578a(str, obj, this.f70232b);
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: b */
    public final Object mo77580b(Object obj, String str) {
        C18898z c18898z;
        if (TextUtils.isEmpty(str) || (c18898z = this.f70231a) == null) {
            return obj;
        }
        try {
            if (obj instanceof String) {
                return c18898z.getString(str, (String) obj);
            }
            if (obj instanceof Integer) {
                return Integer.valueOf(c18898z.getInt(str, ((Integer) obj).intValue()));
            }
            if (obj instanceof Long) {
                return Long.valueOf(c18898z.getLong(str, ((Long) obj).longValue()));
            }
            if (!(obj instanceof Double)) {
                return obj instanceof Float ? Float.valueOf(c18898z.getFloat(str, ((Float) obj).floatValue())) : obj instanceof Boolean ? Boolean.valueOf(c18898z.getBoolean(str, ((Boolean) obj).booleanValue())) : c18898z.m77649d(str);
            }
            double dDoubleValue = ((Double) obj).doubleValue();
            synchronized (c18898z) {
                AbstractC18874d abstractC18874d = (AbstractC18874d) c18898z.f68906g.get(str);
                if (abstractC18874d != null && abstractC18874d.mo77659a() == 5) {
                    dDoubleValue = ((C18878f) abstractC18874d).f68927b;
                }
            }
            return Double.valueOf(dDoubleValue);
        } catch (Throwable th) {
            th.getMessage();
            return obj;
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final void clear() {
        C18898z c18898z = this.f70231a;
        if (c18898z != null) {
            synchronized (c18898z) {
                c18898z.mo77647c();
                c18898z.m77697i();
                c18898z.m77701m();
            }
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final Map getAll() {
        C18898z c18898z = this.f70231a;
        if (c18898z != null) {
            return c18898z.getAll();
        }
        return null;
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    public final void remove(String str) {
        C18898z c18898z = this.f70231a;
        if (c18898z != null) {
            c18898z.remove(str);
            m77956a(this.f70232b);
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77578a(String str, Object obj, int i) {
        if (TextUtils.isEmpty(str) || obj == null || this.f70231a == null) {
            return;
        }
        try {
            String string = obj.toString();
            if (obj instanceof String) {
                this.f70231a.putString(str, (String) obj);
            } else if (obj instanceof Integer) {
                this.f70231a.putInt(str, Integer.parseInt(string));
            } else if (obj instanceof Long) {
                this.f70231a.putLong(str, Long.parseLong(string));
            } else if (obj instanceof Double) {
                this.f70231a.m77634a(str, Double.parseDouble(string));
            } else if (obj instanceof Float) {
                this.f70231a.putFloat(str, Float.parseFloat(string));
            } else if (obj instanceof Boolean) {
                this.f70231a.putBoolean(str, Boolean.parseBoolean(string));
            }
            m77956a(i);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.smartdigimkt.p1399r4.InterfaceC18804a
    /* JADX INFO: renamed from: a */
    public final void mo77579a(HashMap map) {
        C18898z c18898z;
        int i = this.f70232b;
        if (map.isEmpty() || (c18898z = this.f70231a) == null) {
            return;
        }
        try {
            c18898z.m77639a(map);
            m77956a(i);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public final void m77956a(int i) {
        C18898z c18898z = this.f70231a;
        if (c18898z == 0) {
            return;
        }
        if (c18898z instanceof AbstractC18890r) {
            i = 0;
        } else if (i == 0) {
            i = 1;
        }
        if (i == 1) {
            c18898z.f68915p.execute(new RunnableC18893u(c18898z));
        } else if (i == 2) {
            c18898z.m77706r();
        }
    }
}

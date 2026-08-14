package com.anythink.core.common.p186s.p189b;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p186s.C5124c;
import com.anythink.core.common.p186s.InterfaceC5100a;
import com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a;
import com.anythink.core.common.p186s.p187a.C5110g;
import com.anythink.core.common.p186s.p187a.C5113j;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.s.b.c */
/* JADX INFO: loaded from: classes2.dex */
public class C5120c implements InterfaceC5100a {

    /* JADX INFO: renamed from: a */
    private static final String f17174a = "c";

    /* JADX INFO: renamed from: b */
    private final String f17175b;

    /* JADX INFO: renamed from: c */
    private boolean f17176c;

    /* JADX INFO: renamed from: d */
    private final AbstractSharedPreferencesC5101a f17177d;

    /* JADX INFO: renamed from: e */
    private final int f17178e;

    public C5120c(C5124c c5124c) {
        C5113j.a aVar = new C5113j.a(c5124c.m13854a(), c5124c.m13855b());
        aVar.m13802a();
        C5113j c5113jM13803b = aVar.m13803b();
        this.f17177d = c5113jM13803b;
        this.f17178e = c5124c.m13857d();
        String strM13855b = c5124c.m13855b();
        this.f17175b = strM13855b;
        if (strM13855b.endsWith(C4570t.f11812a)) {
            this.f17176c = true;
        } else {
            this.f17176c = c5113jM13803b.getBoolean(C4570t.a.f11829a, false);
        }
    }

    /* JADX INFO: renamed from: a */
    private static AbstractSharedPreferencesC5101a m13834a(C5124c c5124c) {
        C5113j.a aVar = new C5113j.a(c5124c.m13854a(), c5124c.m13855b());
        aVar.m13802a();
        return aVar.m13803b();
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final <V> void mo13603a(String str, V v) {
        mo13604a(str, v, this.f17178e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final <V> void mo13604a(String str, V v, int i) {
        if (TextUtils.isEmpty(str) || v == 0 || this.f17177d == null) {
            return;
        }
        try {
            String string = v.toString();
            if (v instanceof String) {
                this.f17177d.putString(str, (String) v);
            } else if (v instanceof Integer) {
                this.f17177d.putInt(str, Integer.parseInt(string));
            } else if (v instanceof Long) {
                this.f17177d.putLong(str, Long.parseLong(string));
            } else if (v instanceof Double) {
                this.f17177d.m13668b(str, Double.parseDouble(string));
            } else if (v instanceof Float) {
                this.f17177d.putFloat(str, Float.parseFloat(string));
            } else if (v instanceof Boolean) {
                this.f17177d.putBoolean(str, Boolean.parseBoolean(string));
            }
            m13835a(i);
        } catch (Throwable unused) {
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final void mo13605a(Map<String, Object> map) {
        mo13606a(map, this.f17178e);
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final void mo13606a(Map<String, Object> map, int i) {
        AbstractSharedPreferencesC5101a abstractSharedPreferencesC5101a;
        if (map == null || map.isEmpty() || (abstractSharedPreferencesC5101a = this.f17177d) == null) {
            return;
        }
        try {
            abstractSharedPreferencesC5101a.mo13665a(map, (Map<Class, InterfaceC5103b>) null);
            m13835a(i);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [V] */
    /* JADX WARN: Type inference failed for: r5v1, types: [V] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final <V> V mo13608b(String str, V v) {
        AbstractSharedPreferencesC5101a abstractSharedPreferencesC5101a;
        if (!TextUtils.isEmpty(str) && v != 0 && (abstractSharedPreferencesC5101a = this.f17177d) != null) {
            try {
                if (v instanceof String) {
                    v = (V) abstractSharedPreferencesC5101a.getString(str, (String) v);
                } else if (v instanceof Integer) {
                    v = Integer.valueOf(abstractSharedPreferencesC5101a.getInt(str, ((Integer) v).intValue()));
                } else if (v instanceof Long) {
                    v = Long.valueOf(abstractSharedPreferencesC5101a.getLong(str, ((Long) v).longValue()));
                } else if (v instanceof Double) {
                    v = Double.valueOf(abstractSharedPreferencesC5101a.m13650a(str, ((Double) v).doubleValue()));
                } else if (v instanceof Float) {
                    v = Float.valueOf(abstractSharedPreferencesC5101a.getFloat(str, ((Float) v).floatValue()));
                } else if (v instanceof Boolean) {
                    v = Boolean.valueOf(abstractSharedPreferencesC5101a.getBoolean(str, ((Boolean) v).booleanValue()));
                } else {
                    v = abstractSharedPreferencesC5101a.m13675d(str);
                }
            } catch (Throwable unused) {
            }
        }
        return (V) v;
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final void mo13610b(String str) {
        AbstractSharedPreferencesC5101a abstractSharedPreferencesC5101a = this.f17177d;
        if (abstractSharedPreferencesC5101a != null) {
            abstractSharedPreferencesC5101a.remove(str);
            m13835a(this.f17178e);
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: b */
    public final void mo13609b() {
        AbstractSharedPreferencesC5101a abstractSharedPreferencesC5101a = this.f17177d;
        if (abstractSharedPreferencesC5101a != null) {
            abstractSharedPreferencesC5101a.clear();
        }
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo13602a() {
        AbstractSharedPreferencesC5101a abstractSharedPreferencesC5101a = this.f17177d;
        if (abstractSharedPreferencesC5101a != null) {
            return abstractSharedPreferencesC5101a.getAll();
        }
        return null;
    }

    @Override // com.anythink.core.common.p186s.InterfaceC5100a
    /* JADX INFO: renamed from: a */
    public final boolean mo13607a(String str) {
        AbstractSharedPreferencesC5101a abstractSharedPreferencesC5101a = this.f17177d;
        return abstractSharedPreferencesC5101a != null && abstractSharedPreferencesC5101a.contains(str);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m13836c() {
        return this.f17176c;
    }

    /* JADX INFO: renamed from: d */
    public final void m13837d() {
        this.f17176c = true;
        mo13603a(C4570t.a.f11829a, Boolean.TRUE);
    }

    /* JADX INFO: renamed from: a */
    private void m13835a(int i) {
        AbstractSharedPreferencesC5101a abstractSharedPreferencesC5101a = this.f17177d;
        if (abstractSharedPreferencesC5101a == null) {
            return;
        }
        if (abstractSharedPreferencesC5101a instanceof C5110g) {
            i = ((C5110g) abstractSharedPreferencesC5101a).m13757j();
        } else if ((abstractSharedPreferencesC5101a instanceof C5113j) && i == 0) {
            i = 1;
        }
        if (i == 1) {
            this.f17177d.apply();
        } else if (i == 2) {
            this.f17177d.commit();
        }
    }
}

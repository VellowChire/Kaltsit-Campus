package com.anythink.core.common.p205w.p206a.p209c;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4610ai;
import com.anythink.core.common.p121h.C4611aj;
import com.anythink.core.common.p121h.C4614am;
import com.anythink.core.common.p121h.C4615an;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p157m.AbstractC4877c;
import com.anythink.core.common.p157m.C4909m;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p205w.p206a.C5215a;
import com.anythink.core.common.p205w.p206a.p208b.InterfaceC5224d;
import com.anythink.core.p215e.C5273l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.w.a.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5226a {

    /* JADX INFO: renamed from: a */
    private static final String f17921a = C4614am.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    private final Context f17922b;

    /* JADX INFO: renamed from: c */
    private final C5273l f17923c;

    /* JADX INFO: renamed from: d */
    private final C4610ai f17924d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC5224d f17925e;

    /* JADX INFO: renamed from: f */
    private a f17926f;

    /* JADX INFO: renamed from: com.anythink.core.common.w.a.c.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo14800a(List<C4611aj> list, boolean z);

        /* JADX INFO: renamed from: a */
        void mo14801a(boolean z);
    }

    public C5226a(Context context, C5273l c5273l, C4610ai c4610ai, InterfaceC5224d interfaceC5224d) {
        this.f17922b = context;
        this.f17923c = c5273l;
        this.f17925e = interfaceC5224d;
        this.f17924d = c4610ai;
    }

    /* JADX INFO: renamed from: a */
    public final void m14807a(a aVar) {
        this.f17926f = aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m14808a(final boolean z) {
        try {
            new C4909m(m14805b()).mo7194a(0, (InterfaceC4915s) new AbstractC4877c() { // from class: com.anythink.core.common.w.a.c.a.1
                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadFinish(int i, Object obj) {
                    JSONArray jSONArrayOptJSONArray;
                    CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                    try {
                        if ((obj instanceof JSONObject) && (jSONArrayOptJSONArray = ((JSONObject) obj).optJSONArray("u_d")) != null && jSONArrayOptJSONArray.length() > 0) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                copyOnWriteArrayList.add(C4611aj.m8988a(String.valueOf(jSONArrayOptJSONArray.optInt(i2)), C5215a.a.f17882a));
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    if (C5226a.this.f17926f != null) {
                        C5226a.this.f17926f.mo14800a(copyOnWriteArrayList, z);
                    }
                    C5226a.m14806b(C5226a.this);
                }

                @Override // com.anythink.core.common.p157m.InterfaceC4915s
                public final void onLoadError(int i, String str, AdError adError) {
                    if (C5226a.this.f17926f != null) {
                        a aVar = C5226a.this.f17926f;
                        adError.getCode();
                        adError.getDesc();
                        aVar.mo14801a(z);
                    }
                    C5226a.m14806b(C5226a.this);
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14804a() {
        C5273l c5273l;
        InterfaceC5224d interfaceC5224d = this.f17925e;
        if (interfaceC5224d == null || (c5273l = this.f17923c) == null) {
            return;
        }
        interfaceC5224d.mo14788b(c5273l.m15725i());
    }

    /* JADX INFO: renamed from: b */
    private C4615an m14805b() {
        C5273l c5273l;
        Map<String, Integer> mapM9019b;
        Map<String, List<C4614am.a>> mapM9017a;
        List<C4614am.a> list;
        Integer num;
        C4615an c4615an = new C4615an();
        c4615an.m9027a(C4569s.m8182b().m8334p());
        c4615an.m9031b(C4569s.m8182b().m8337q());
        c4615an.m9026a(this.f17922b);
        C5273l c5273l2 = this.f17923c;
        if (c5273l2 != null) {
            c4615an.m9030b(c5273l2.m15676aw());
            c4615an.m9025a(this.f17923c.m15660ag());
            c4615an.m9035d(this.f17923c.m15725i());
        }
        C4610ai c4610ai = this.f17924d;
        if (c4610ai != null) {
            c4615an.m9033c(c4610ai.m8987g());
        }
        InterfaceC5224d interfaceC5224d = this.f17925e;
        if (interfaceC5224d != null && (c5273l = this.f17923c) != null) {
            C4614am c4614amMo14786a = interfaceC5224d.mo14786a(c5273l.m15725i());
            if (c4614amMo14786a != null) {
                mapM9019b = c4614amMo14786a.m9019b();
                mapM9017a = c4614amMo14786a.m9017a();
            } else {
                mapM9019b = null;
                mapM9017a = null;
            }
            Map<String, C4652bx> mapM15739w = this.f17923c.m15739w();
            if (mapM15739w != null) {
                Set<String> setKeySet = mapM15739w.keySet();
                ArrayList arrayList = new ArrayList();
                for (String str : setKeySet) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        C4652bx c4652bx = mapM15739w.get(str);
                        if (c4652bx != null) {
                            jSONObject.put("unitid", Integer.parseInt(c4652bx.m9576G()));
                            jSONObject.put("nwfid", c4652bx.m9795n());
                            jSONObject.put("ecpm", c4652bx.m9584K());
                            jSONObject.put("unit_type", c4652bx.m9655aU());
                        }
                        if (mapM9019b != null && (num = mapM9019b.get(str)) != null && num.intValue() > 0) {
                            jSONObject.put("request", num.intValue());
                        }
                        if (mapM9017a != null && (list = mapM9017a.get(str)) != null && !list.isEmpty()) {
                            JSONObject jSONObject2 = new JSONObject();
                            for (C4614am.a aVar : list) {
                                String strM9021a = aVar.m9021a();
                                if (!TextUtils.isEmpty(strM9021a)) {
                                    jSONObject2.put(strM9021a, aVar.m9022b());
                                }
                            }
                            if (jSONObject2.length() > 0) {
                                jSONObject.put("error_code", jSONObject2);
                            }
                        }
                        arrayList.add(jSONObject);
                    } catch (Throwable unused) {
                    }
                }
                c4615an.m9028a(new JSONArray((Collection<?>) arrayList));
            }
        }
        return c4615an;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m14806b(C5226a c5226a) {
        C5273l c5273l;
        InterfaceC5224d interfaceC5224d = c5226a.f17925e;
        if (interfaceC5224d == null || (c5273l = c5226a.f17923c) == null) {
            return;
        }
        interfaceC5224d.mo14788b(c5273l.m15725i());
    }
}

package com.byazt.p429ia;

import android.text.TextUtils;
import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8212cp;
import com.byazt.p429ia.C8225ot;
import com.byazt.p429ia.C8230tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: renamed from: com.byazt.ia.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 120})
public class C8224mj implements C8212cp.vf {

    /* JADX INFO: renamed from: a */
    public final C8211c f35903a;

    /* JADX INFO: renamed from: fo */
    public final AbstractC8231vf f35905fo;

    /* JADX INFO: renamed from: g */
    public final boolean f35906g;

    /* JADX INFO: renamed from: mj */
    public final InterfaceC8221ju f35908mj;

    /* JADX INFO: renamed from: vf */
    public final C8233y f35910vf;

    /* JADX INFO: renamed from: y */
    public final boolean f35912y;

    /* JADX INFO: renamed from: t */
    public final Map<String, AbstractC8210a> f35909t = new HashMap();

    /* JADX INFO: renamed from: dt */
    public final Map<String, AbstractC8214dt.a> f35904dt = new HashMap();

    /* JADX INFO: renamed from: i */
    public final List<C8228qa> f35907i = new ArrayList();

    /* JADX INFO: renamed from: w */
    public final Set<AbstractC8214dt> f35911w = new HashSet();

    public C8224mj(C8216fo c8216fo, AbstractC8231vf abstractC8231vf, C8225ot c8225ot) {
        this.f35905fo = abstractC8231vf;
        this.f35910vf = c8216fo.f35885dt;
        C8211c c8211c = new C8211c(c8225ot, c8216fo.f35891l, c8216fo.f35890ju);
        this.f35903a = c8211c;
        c8211c.m37267vf(this);
        c8211c.m37268vf(c8216fo.f35894qa);
        this.f35908mj = c8216fo.f35887g;
        this.f35912y = c8216fo.f35898y;
        this.f35906g = c8216fo.f35892lg;
    }

    /* JADX INFO: renamed from: vf */
    public vf m37327vf(C8228qa c8228qa, C8232w c8232w) throws Exception {
        AbstractC8210a abstractC8210a = this.f35909t.get(c8228qa.f35942dt);
        if (abstractC8210a != null) {
            try {
                EnumC8226p enumC8226pM37318a = m37318a(c8232w.f35971a, abstractC8210a);
                c8232w.f35972dt = enumC8226pM37318a;
                if (enumC8226pM37318a == null) {
                    C8217g.m37310vf("Permission denied, call: ".concat(String.valueOf(c8228qa)));
                    throw new C8220jq(-1);
                }
                if (abstractC8210a instanceof AbstractC8219i) {
                    return m37322vf(c8228qa, (AbstractC8219i) abstractC8210a, c8232w);
                }
                if (abstractC8210a instanceof AbstractC8229t) {
                    return m37323vf(c8228qa, (AbstractC8229t) abstractC8210a, enumC8226pM37318a);
                }
            } catch (C8225ot.vf e) {
                C8217g.m37311vf("No remote permission config fetched, call pending: ".concat(String.valueOf(c8228qa)), e);
                this.f35907i.add(c8228qa);
                return new vf(false, C8215e.m37294vf());
            }
        }
        AbstractC8214dt.a aVar = this.f35904dt.get(c8228qa.f35942dt);
        if (aVar != null) {
            AbstractC8214dt abstractC8214dtMo37291vf = aVar.mo37291vf();
            abstractC8214dtMo37291vf.m37261vf(c8228qa.f35942dt);
            EnumC8226p enumC8226pM37318a2 = m37318a(c8232w.f35971a, abstractC8214dtMo37291vf);
            c8232w.f35972dt = enumC8226pM37318a2;
            if (enumC8226pM37318a2 == null) {
                C8217g.m37310vf("Permission denied, call: ".concat(String.valueOf(c8228qa)));
                abstractC8214dtMo37291vf.m37284i();
                throw new C8220jq(-1);
            }
            return m37321vf(c8228qa, abstractC8214dtMo37291vf, c8232w);
        }
        C8217g.m37307a("Received call: " + c8228qa + ", but not registered.");
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m37330vf(String str, AbstractC8219i<?, ?> abstractC8219i) {
        abstractC8219i.m37261vf(str);
        this.f35909t.put(str, abstractC8219i);
    }

    /* JADX INFO: renamed from: vf */
    public void m37329vf(String str, AbstractC8214dt.a aVar) {
        this.f35904dt.put(str, aVar);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m37331vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (this.f35909t.containsKey(str)) {
            return true;
        }
        return this.f35904dt.containsKey(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m37328vf() {
        Iterator<AbstractC8214dt> it = this.f35911w.iterator();
        while (it.hasNext()) {
            it.next().m37290w();
        }
        this.f35911w.clear();
        this.f35909t.clear();
        this.f35904dt.clear();
        this.f35903a.m37264a(this);
    }

    /* JADX INFO: renamed from: vf */
    private vf m37322vf(C8228qa c8228qa, AbstractC8219i abstractC8219i, C8232w c8232w) throws Exception {
        return new vf(true, C8215e.m37295vf(this.f35910vf.m37378vf(abstractC8219i.mo34650vf(m37325vf(c8228qa.f35943i, (AbstractC8210a) abstractC8219i), c8232w))));
    }

    /* JADX INFO: renamed from: vf */
    private vf m37321vf(final C8228qa c8228qa, final AbstractC8214dt abstractC8214dt, C8232w c8232w) throws Exception {
        this.f35911w.add(abstractC8214dt);
        abstractC8214dt.m37288vf(m37325vf(c8228qa.f35943i, abstractC8214dt), c8232w, new AbstractC8214dt.vf() { // from class: com.byazt.ia.mj.1
            @Override // com.byazt.p429ia.AbstractC8214dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo37292vf(Object obj) {
                if (C8224mj.this.f35905fo == null) {
                    return;
                }
                C8224mj.this.f35905fo.m37370a(C8215e.m37295vf(C8224mj.this.f35910vf.m37378vf(obj)), c8228qa);
                C8224mj.this.f35911w.remove(abstractC8214dt);
            }

            @Override // com.byazt.p429ia.AbstractC8214dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo37293vf(Throwable th) {
                if (C8224mj.this.f35905fo == null) {
                    return;
                }
                C8224mj.this.f35905fo.m37370a(C8215e.m37296vf(th), c8228qa);
                C8224mj.this.f35911w.remove(abstractC8214dt);
            }
        });
        return new vf(false, C8215e.m37294vf());
    }

    /* JADX INFO: renamed from: vf */
    private vf m37323vf(final C8228qa c8228qa, AbstractC8229t abstractC8229t, EnumC8226p enumC8226p) throws Exception {
        new C8230tn(c8228qa.f35942dt, enumC8226p, new C8230tn.vf() { // from class: com.byazt.ia.mj.2
        });
        return new vf(false, C8215e.m37294vf());
    }

    /* JADX INFO: renamed from: vf */
    private Object m37325vf(String str, AbstractC8210a abstractC8210a) throws JSONException {
        return this.f35910vf.m37377vf(str, m37326vf(abstractC8210a)[0]);
    }

    /* JADX INFO: renamed from: a */
    private EnumC8226p m37318a(String str, AbstractC8210a abstractC8210a) {
        if (this.f35906g) {
            return EnumC8226p.PRIVATE;
        }
        return this.f35903a.m37266vf(this.f35912y, str, abstractC8210a);
    }

    /* JADX INFO: renamed from: vf */
    private static Type[] m37326vf(Object obj) {
        Type genericSuperclass = obj.getClass().getGenericSuperclass();
        if (genericSuperclass == null) {
            throw new IllegalStateException("Method is not parameterized?!");
        }
        return ((ParameterizedType) genericSuperclass).getActualTypeArguments();
    }

    /* JADX INFO: renamed from: com.byazt.ia.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 888, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public String f35918a;

        /* JADX INFO: renamed from: vf */
        public boolean f35919vf;

        private vf(boolean z, String str) {
            this.f35919vf = z;
            this.f35918a = str;
        }
    }
}

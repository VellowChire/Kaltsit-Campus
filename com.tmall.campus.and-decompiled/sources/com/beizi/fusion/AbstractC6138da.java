package com.beizi.fusion;

import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.da */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6138da {

    /* JADX INFO: renamed from: a */
    protected final String f23516a;

    /* JADX INFO: renamed from: b */
    protected final int f23517b;

    /* JADX INFO: renamed from: c */
    protected final float[] f23518c;

    /* JADX INFO: renamed from: d */
    protected final long f23519d;

    /* JADX INFO: renamed from: e */
    protected final EnumC6127d f23520e;

    /* JADX INFO: renamed from: f */
    protected final C6473om f23521f;

    /* JADX INFO: renamed from: g */
    private final List f23522g;

    /* JADX INFO: renamed from: h */
    private final ScopeVideoView.InterfaceC6046d f23523h;

    /* JADX INFO: renamed from: i */
    private final Map f23524i;

    /* JADX INFO: renamed from: com.beizi.fusion.da$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b implements ScopeVideoView.InterfaceC6046d {

        /* JADX INFO: renamed from: a */
        private final boolean f23525a;

        /* JADX INFO: renamed from: b */
        private final boolean f23526b;

        /* JADX INFO: renamed from: c */
        private final int f23527c;

        /* JADX INFO: renamed from: d */
        private final boolean f23528d;

        @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView.InterfaceC6046d
        /* JADX INFO: renamed from: a */
        public boolean mo19845a() {
            return this.f23525a;
        }

        @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView.InterfaceC6046d
        /* JADX INFO: renamed from: b */
        public boolean mo19846b() {
            return this.f23528d;
        }

        @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView.InterfaceC6046d
        /* JADX INFO: renamed from: c */
        public boolean mo19847c() {
            return this.f23526b;
        }

        @Override // com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.render.ScopeVideoView.InterfaceC6046d
        /* JADX INFO: renamed from: d */
        public int mo19848d() {
            return this.f23527c;
        }

        private b(d dVar) {
            this.f23525a = dVar.f23542i;
            this.f23526b = dVar.f23541h;
            this.f23527c = dVar.f23540g;
            this.f23528d = dVar.f23543j;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.da$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum c {
        ALWAYS(0),
        WIFI_ONLY(1),
        NEVER(2);


        /* JADX INFO: renamed from: a */
        private final int f23533a;

        c(int i) {
            this.f23533a = i;
        }

        /* JADX INFO: renamed from: b */
        public int m20690b() {
            return this.f23533a;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.da$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class d {

        /* JADX INFO: renamed from: a */
        private String f23534a;

        /* JADX INFO: renamed from: b */
        private int f23535b;

        /* JADX INFO: renamed from: d */
        private long f23537d;

        /* JADX INFO: renamed from: e */
        private String f23538e;

        /* JADX INFO: renamed from: f */
        private List f23539f;

        /* JADX INFO: renamed from: k */
        private Map f23544k;

        /* JADX INFO: renamed from: c */
        private float[] f23536c = {0.0f, 0.0f};

        /* JADX INFO: renamed from: g */
        private int f23540g = c.ALWAYS.m20690b();

        /* JADX INFO: renamed from: h */
        private boolean f23541h = false;

        /* JADX INFO: renamed from: i */
        private boolean f23542i = true;

        /* JADX INFO: renamed from: j */
        private boolean f23543j = true;

        /* JADX INFO: renamed from: a */
        public abstract EnumC6127d mo19386a();

        /* JADX INFO: renamed from: l */
        public abstract AbstractC6138da mo19387l(d dVar);

        /* JADX INFO: renamed from: a */
        public AbstractC6138da m20707a(String str) {
            this.f23534a = str;
            return mo19387l(this);
        }

        /* JADX INFO: renamed from: b */
        public d m20708b(String str) {
            this.f23538e = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public d m20703a(int i) {
            this.f23535b = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public d m20702a(float f, float f2) {
            this.f23536c = new float[]{f, f2};
            return this;
        }

        /* JADX INFO: renamed from: a */
        public d m20704a(long j) {
            this.f23537d = j;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public d m20705a(List list) {
            this.f23539f = list;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public d m20706a(Map map) {
            this.f23544k = map;
            return this;
        }
    }

    public AbstractC6138da(d dVar) {
        this.f23516a = dVar.f23534a;
        this.f23517b = dVar.f23535b;
        this.f23518c = dVar.f23536c;
        this.f23519d = dVar.f23537d;
        this.f23520e = dVar.mo19386a();
        this.f23522g = dVar.f23539f;
        if (dVar.f23544k != null) {
            this.f23524i = new HashMap(dVar.f23544k);
        } else {
            this.f23524i = new HashMap();
        }
        if (TextUtils.isEmpty(dVar.f23538e)) {
            this.f23521f = null;
        } else {
            this.f23521f = new C6473om(dVar.f23538e);
        }
        this.f23523h = new b(dVar);
    }

    /* JADX INFO: renamed from: a */
    public int m20681a() {
        int i = this.f23517b;
        if (i > 0) {
            return i;
        }
        return 1;
    }

    /* JADX INFO: renamed from: b */
    public EnumC6127d m20682b() {
        return this.f23520e;
    }

    /* JADX INFO: renamed from: c */
    public Map m20683c() {
        return this.f23524i;
    }

    /* JADX INFO: renamed from: d */
    public float[] m20684d() {
        return this.f23518c;
    }

    /* JADX INFO: renamed from: e */
    public ScopeVideoView.InterfaceC6046d m20685e() {
        return this.f23523h;
    }

    /* JADX INFO: renamed from: f */
    public C6473om m20686f() {
        return this.f23521f;
    }

    /* JADX INFO: renamed from: g */
    public String m20687g() {
        return this.f23516a;
    }

    /* JADX INFO: renamed from: h */
    public long m20688h() {
        return this.f23519d;
    }
}

package com.byazt.p388gh;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p772xn.InterfaceC10810y;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.gh.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 780, 71})
public class C7970dt<T> implements InterfaceC10800qa {

    /* JADX INFO: renamed from: a */
    public String f34366a;

    /* JADX INFO: renamed from: dt */
    public T f34367dt;

    /* JADX INFO: renamed from: fo */
    public InterfaceC10810y f34368fo;

    /* JADX INFO: renamed from: g */
    public boolean f34369g;

    /* JADX INFO: renamed from: i */
    public int f34370i;

    /* JADX INFO: renamed from: mj */
    public Map<String, String> f34371mj;

    /* JADX INFO: renamed from: t */
    public T f34372t;

    /* JADX INFO: renamed from: vf */
    public String f34373vf;

    /* JADX INFO: renamed from: w */
    public int f34374w;

    /* JADX INFO: renamed from: y */
    public boolean f34375y;

    /* JADX INFO: renamed from: z */
    public int f34376z;

    /* JADX INFO: renamed from: vf */
    public C7970dt m35546vf(C7973t c7973t, T t) {
        this.f34372t = t;
        this.f34373vf = c7973t.getMemoryCacheKey();
        this.f34366a = c7973t.getUrl();
        this.f34370i = c7973t.getWidth();
        this.f34374w = c7973t.getHeight();
        this.f34369g = c7973t.m35607y();
        this.f34368fo = c7973t.m35589fo();
        this.f34376z = c7973t.m35608z();
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7970dt m35547vf(C7973t c7973t, T t, Map<String, String> map, boolean z) {
        this.f34371mj = map;
        this.f34375y = z;
        return m35546vf(c7973t, t);
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public String getCacheKey() {
        return this.f34373vf;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public String getUrl() {
        return this.f34366a;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public T getResult() {
        return this.f34372t;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public T getOriginResult() {
        return this.f34367dt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.p772xn.InterfaceC10800qa
    public void setResult(Object obj) {
        this.f34367dt = this.f34372t;
        this.f34372t = obj;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public int getWidth() {
        return this.f34370i;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public int getHeight() {
        return this.f34374w;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public Map<String, String> getHeaders() {
        return this.f34371mj;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public boolean isGif() {
        return this.f34375y;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public boolean isLocal() {
        return this.f34369g;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public InterfaceC10810y getHttpTime() {
        return this.f34368fo;
    }

    @Override // com.byazt.p772xn.InterfaceC10800qa
    public int getFileSize() {
        return this.f34376z;
    }
}

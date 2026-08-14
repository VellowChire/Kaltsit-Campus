package com.byazt.p388gh;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.byazt.eyz.C7725vf;
import com.byazt.p333ds.C7552vf;
import com.byazt.p519mf.C8923a;
import com.byazt.p547nn.C9187a;
import com.byazt.p571or.C9356a;
import com.byazt.p571or.C9357t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import com.byazt.p772xn.InterfaceC10781dt;
import com.byazt.p772xn.InterfaceC10783fj;
import com.byazt.p772xn.InterfaceC10786gn;
import com.byazt.p772xn.InterfaceC10788i;
import com.byazt.p772xn.InterfaceC10789jq;
import com.byazt.p772xn.InterfaceC10795n;
import com.byazt.p772xn.InterfaceC10801r;
import com.byazt.p772xn.InterfaceC10805tn;
import com.byazt.p790yj.C10912i;
import com.byazt.p790yj.C10914vf;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.byazt.gh.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 780, 80})
public class C7975w {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10805tn f34466a;

    /* JADX INFO: renamed from: g */
    public InterfaceC10786gn f34468g;

    /* JADX INFO: renamed from: mj */
    public InterfaceC10789jq f34470mj;

    /* JADX INFO: renamed from: w */
    public InterfaceC10788i f34473w;

    /* JADX INFO: renamed from: y */
    public ExecutorService f34474y;

    /* JADX INFO: renamed from: vf */
    public Map<String, List<C7973t>> f34472vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: t */
    public Map<String, InterfaceC10795n> f34471t = new HashMap();

    /* JADX INFO: renamed from: dt */
    public Map<String, InterfaceC10801r> f34467dt = new HashMap();

    /* JADX INFO: renamed from: i */
    public Map<String, InterfaceC10781dt> f34469i = new HashMap();

    public C7975w(Context context, InterfaceC10805tn interfaceC10805tn) {
        this.f34466a = (InterfaceC10805tn) C7976y.m35661vf(interfaceC10805tn);
        if (context != null) {
            C7552vf.m32244vf(context, interfaceC10805tn.mo35551g());
        }
    }

    /* JADX INFO: renamed from: vf */
    public Collection<InterfaceC10795n> m35658vf() {
        return this.f34471t.values();
    }

    /* JADX INFO: renamed from: a */
    public Collection<InterfaceC10801r> m35649a() {
        return this.f34467dt.values();
    }

    /* JADX INFO: renamed from: t */
    public Collection<InterfaceC10781dt> m35654t() {
        return this.f34469i.values();
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC10795n m35657vf(InterfaceC10777a interfaceC10777a) {
        if (interfaceC10777a == null) {
            interfaceC10777a = C7552vf.m32242vf();
        }
        String string = interfaceC10777a.getCacheDir().toString();
        InterfaceC10795n interfaceC10795n = this.f34471t.get(string);
        if (interfaceC10795n != null) {
            return interfaceC10795n;
        }
        InterfaceC10795n interfaceC10795nM35641dt = m35641dt(interfaceC10777a);
        this.f34471t.put(string, interfaceC10795nM35641dt);
        return interfaceC10795nM35641dt;
    }

    /* JADX INFO: renamed from: dt */
    private InterfaceC10795n m35641dt(InterfaceC10777a interfaceC10777a) {
        InterfaceC10795n interfaceC10795nMo35552i = this.f34466a.mo35552i();
        if (interfaceC10795nMo35552i != null) {
            return C10914vf.m53229vf(interfaceC10795nMo35552i);
        }
        return C10914vf.m53228vf(interfaceC10777a.getMemoryCacheSize());
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC10801r m35648a(InterfaceC10777a interfaceC10777a) {
        if (interfaceC10777a == null) {
            interfaceC10777a = C7552vf.m32242vf();
        }
        String string = interfaceC10777a.getCacheDir().toString();
        InterfaceC10801r interfaceC10801r = this.f34467dt.get(string);
        if (interfaceC10801r != null) {
            return interfaceC10801r;
        }
        InterfaceC10801r interfaceC10801rM35644i = m35644i(interfaceC10777a);
        this.f34467dt.put(string, interfaceC10801rM35644i);
        return interfaceC10801rM35644i;
    }

    /* JADX INFO: renamed from: i */
    private InterfaceC10801r m35644i(InterfaceC10777a interfaceC10777a) {
        InterfaceC10801r interfaceC10801rMo35556w = this.f34466a.mo35556w();
        return interfaceC10801rMo35556w != null ? interfaceC10801rMo35556w : C10912i.m53226vf(interfaceC10777a.getRawMemoryCacheSize());
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC10781dt m35653t(InterfaceC10777a interfaceC10777a) {
        if (interfaceC10777a == null) {
            interfaceC10777a = C7552vf.m32242vf();
        }
        String string = interfaceC10777a.getCacheDir().toString();
        InterfaceC10781dt interfaceC10781dt = this.f34469i.get(string);
        if (interfaceC10781dt != null) {
            return interfaceC10781dt;
        }
        InterfaceC10781dt interfaceC10781dtM35646w = m35646w(interfaceC10777a);
        this.f34469i.put(string, interfaceC10781dtM35646w);
        return interfaceC10781dtM35646w;
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC10781dt m35656vf(String str) {
        return m35653t(C7552vf.m32243vf(new File(str)));
    }

    /* JADX INFO: renamed from: w */
    private InterfaceC10781dt m35646w(InterfaceC10777a interfaceC10777a) {
        InterfaceC10781dt interfaceC10781dtMo35553mj = this.f34466a.mo35553mj();
        return interfaceC10781dtMo35553mj != null ? interfaceC10781dtMo35553mj : new C8923a(interfaceC10777a.getCacheDir(), interfaceC10777a.getFileCacheSize(), m35659w());
    }

    /* JADX INFO: renamed from: dt */
    public InterfaceC10788i m35650dt() {
        if (this.f34473w == null) {
            this.f34473w = m35643g();
        }
        return this.f34473w;
    }

    /* JADX INFO: renamed from: g */
    private InterfaceC10788i m35643g() {
        InterfaceC10788i interfaceC10788iMo35550dt = this.f34466a.mo35550dt();
        return interfaceC10788iMo35550dt == null ? C9187a.m43252vf() : interfaceC10788iMo35550dt;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC10789jq m35651i() {
        if (this.f34470mj == null) {
            this.f34470mj = m35642fo();
        }
        return this.f34470mj;
    }

    /* JADX INFO: renamed from: fo */
    private InterfaceC10789jq m35642fo() {
        InterfaceC10789jq interfaceC10789jqMo35555vf = this.f34466a.mo35555vf();
        return interfaceC10789jqMo35555vf != null ? interfaceC10789jqMo35555vf : C9356a.m44231vf();
    }

    /* JADX INFO: renamed from: w */
    public ExecutorService m35659w() {
        ExecutorService executorServiceM52858vf;
        InterfaceC10783fj interfaceC10783fjMo35554t = this.f34466a.mo35554t();
        if (interfaceC10783fjMo35554t != null && (executorServiceM52858vf = interfaceC10783fjMo35554t.m52858vf()) != null) {
            return executorServiceM52858vf;
        }
        if (this.f34474y == null) {
            this.f34474y = m35647z();
        }
        return this.f34474y;
    }

    /* JADX INFO: renamed from: z */
    private ExecutorService m35647z() {
        ExecutorService executorServiceMo35549a = this.f34466a.mo35549a();
        return executorServiceMo35549a != null ? executorServiceMo35549a : C9357t.m44235vf();
    }

    /* JADX INFO: renamed from: mj */
    public Map<String, List<C7973t>> m35652mj() {
        return this.f34472vf;
    }

    /* JADX INFO: renamed from: vf */
    public C7725vf m35655vf(C7973t c7973t) {
        ImageView.ScaleType scaleType = c7973t.getScaleType();
        if (scaleType == null) {
            scaleType = C7725vf.f32964vf;
        }
        ImageView.ScaleType scaleType2 = scaleType;
        Bitmap.Config configM35588dt = c7973t.m35588dt();
        if (configM35588dt == null) {
            configM35588dt = C7725vf.f32963a;
        }
        return new C7725vf(c7973t.getWidth(), c7973t.getHeight(), scaleType2, configM35588dt, c7973t.m35599vf(), c7973t.m35585a());
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC10786gn m35660y() {
        if (this.f34468g == null) {
            this.f34468g = m35645l();
        }
        return this.f34468g;
    }

    /* JADX INFO: renamed from: l */
    private InterfaceC10786gn m35645l() {
        InterfaceC10786gn interfaceC10786gnMo35557y = this.f34466a.mo35557y();
        return interfaceC10786gnMo35557y == null ? new C7972mj() : interfaceC10786gnMo35557y;
    }
}

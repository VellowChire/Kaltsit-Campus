package com.byazt.p530mv;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.p254ad.C6962t;
import com.byazt.p312cu.InterfaceC7432vf;
import com.byazt.p325di.C7515vf;
import com.byazt.p376ft.C7880vf;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7876g;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7878mj;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8826qa;
import com.byazt.p655sk.AbstractRunnableC9942a;
import com.byazt.p655sk.C9943vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p755wv.C10558a;
import com.byazt.pgv.C9470a;
import com.byazt.pgv.C9471vf;
import com.byazt.qov.C9631a;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mv.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1986, 63})
public class C8996a implements InterfaceC7878mj {

    /* JADX INFO: renamed from: dt */
    public static volatile InterfaceC7432vf f39984dt;

    /* JADX INFO: renamed from: a */
    public Context f39985a;

    /* JADX INFO: renamed from: t */
    public InterfaceC7876g f39986t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7877i f39987vf;

    public C8996a(C7880vf c7880vf) {
        m42103vf(c7880vf);
    }

    public C8996a() {
    }

    /* JADX INFO: renamed from: i */
    public static InterfaceC7432vf m42090i() {
        if (f39984dt == null) {
            synchronized (C8996a.class) {
                try {
                    if (f39984dt == null) {
                        f39984dt = new C9943vf();
                    }
                } finally {
                }
            }
        }
        return f39984dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m42103vf(InterfaceC7877i interfaceC7877i) {
        m42102a(interfaceC7877i);
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: t */
    public InterfaceC7876g mo34802t() {
        return this.f39986t;
    }

    /* JADX INFO: renamed from: a */
    public void m42102a(InterfaceC7877i interfaceC7877i) {
        this.f39987vf = interfaceC7877i;
        this.f39985a = interfaceC7877i.getContext();
        this.f39986t = new C10558a(this.f39987vf);
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: dt */
    public InterfaceC7874dt mo34801dt() {
        InterfaceC7877i interfaceC7877i = this.f39987vf;
        if (interfaceC7877i == null) {
            return null;
        }
        return interfaceC7877i.mo34785dt();
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: a */
    public InterfaceC7877i mo34799a() {
        InterfaceC7877i interfaceC7877i = this.f39987vf;
        if (interfaceC7877i == null) {
            return null;
        }
        return interfaceC7877i;
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: vf */
    public void mo34805vf(InterfaceC7881w interfaceC7881w) {
        InterfaceC7877i interfaceC7877i = this.f39987vf;
        if (interfaceC7877i != null) {
            if (interfaceC7881w == null) {
                interfaceC7881w = C9631a.f43267vf;
            }
            interfaceC7877i.mo34794vf(interfaceC7881w);
        }
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: a */
    public void mo34800a(boolean z) {
        InterfaceC7877i interfaceC7877i = this.f39987vf;
        if (interfaceC7877i != null) {
            interfaceC7877i.mo34795vf(z);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m42100vf(Context context, InterfaceC7874dt interfaceC7874dt) {
        if (context == null || interfaceC7874dt == null) {
            return false;
        }
        if (interfaceC7874dt.mo34763fo() == 1) {
            return interfaceC7874dt.mo34767ju();
        }
        try {
            return C8806c.m40980vf(context);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return true;
        }
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: vf */
    public void mo34808vf(final boolean z) {
        final InterfaceC7874dt interfaceC7874dtMo34785dt;
        InterfaceC7877i interfaceC7877i = this.f39987vf;
        if (interfaceC7877i == null || (interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt()) == null || this.f39987vf.getContext() == null || interfaceC7874dtMo34785dt.mo34778y() == null) {
            return;
        }
        if (this.f39987vf.mo34798z()) {
            if (m42100vf(this.f39987vf.getContext(), interfaceC7874dtMo34785dt)) {
                InterfaceC7876g interfaceC7876g = this.f39986t;
                if (interfaceC7876g != null) {
                    interfaceC7876g.mo34783vf(z);
                    return;
                }
                return;
            }
            if (m42101w()) {
                interfaceC7874dtMo34785dt.mo34778y().execute(new AbstractRunnableC9942a("start") { // from class: com.byazt.mv.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        InterfaceC7877i unused = C8996a.this.f39987vf;
                        C8996a.this.m42092vf(interfaceC7874dtMo34785dt.mo34763fo(), z);
                    }
                });
                return;
            } else {
                m42092vf(interfaceC7874dtMo34785dt.mo34763fo(), z);
                return;
            }
        }
        InterfaceC7876g interfaceC7876g2 = this.f39986t;
        if (interfaceC7876g2 != null) {
            interfaceC7876g2.mo34783vf(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42092vf(int i, boolean z) {
        if (i == 0 || i == 2) {
            C9471vf.m45177vf(this.f39987vf, z);
        } else if (i == 1) {
            C9470a.m45168vf(this.f39987vf, z);
        }
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: vf */
    public void mo34804vf(InterfaceC7873a interfaceC7873a) {
        m42089a(interfaceC7873a);
    }

    /* JADX INFO: renamed from: w */
    private boolean m42101w() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    /* JADX INFO: renamed from: a */
    private void m42089a(final InterfaceC7873a interfaceC7873a) {
        InterfaceC7877i interfaceC7877i = this.f39987vf;
        if (interfaceC7877i == null || this.f39986t == null) {
            C8826qa.m41125dt("log_error", "dispatch event configManager is null");
            return;
        }
        final InterfaceC7874dt interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt();
        if (interfaceC7873a == null || interfaceC7874dtMo34785dt == null || this.f39987vf.getContext() == null || interfaceC7874dtMo34785dt.mo34778y() == null) {
            return;
        }
        if (this.f39987vf.mo34798z()) {
            if (m42100vf(this.f39987vf.getContext(), interfaceC7874dtMo34785dt)) {
                this.f39986t.mo34782vf(interfaceC7873a);
                return;
            }
            m42101w();
            if (m42101w()) {
                interfaceC7874dtMo34785dt.mo34778y().execute(new AbstractRunnableC9942a("dispatchEvent") { // from class: com.byazt.mv.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C8996a.this.m42093vf(interfaceC7873a, interfaceC7874dtMo34785dt.mo34763fo());
                    }
                });
                return;
            } else {
                m42093vf(interfaceC7873a, interfaceC7874dtMo34785dt.mo34763fo());
                return;
            }
        }
        this.f39986t.mo34782vf(interfaceC7873a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42093vf(InterfaceC7873a interfaceC7873a, int i) {
        if (i == 0 || i == 2) {
            C9471vf.m45176vf(interfaceC7873a, this.f39987vf);
        } else if (i == 1) {
            C9470a.m45167vf(interfaceC7873a, this.f39987vf);
        }
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: vf */
    public void mo34807vf(final String str, final List<String> list, final boolean z, Map<String, String> map, final JSONObject jSONObject) {
        InterfaceC7877i interfaceC7877i = this.f39987vf;
        if (interfaceC7877i == null) {
            C8826qa.m41125dt("log_error", "track configManager is null");
            return;
        }
        final InterfaceC7874dt interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt();
        if (interfaceC7874dtMo34785dt == null || this.f39987vf.getContext() == null || interfaceC7874dtMo34785dt.mo34778y() == null || !interfaceC7874dtMo34785dt.mo34777w()) {
            return;
        }
        if (interfaceC7874dtMo34785dt.mo34763fo() == 1) {
            if (list == null || list.isEmpty()) {
                return;
            }
        } else if (interfaceC7874dtMo34785dt.mo34763fo() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
            return;
        }
        if (!this.f39987vf.mo34798z() || m42100vf(this.f39987vf.getContext(), interfaceC7874dtMo34785dt)) {
            C7515vf.m32144vf(this.f39987vf).mo32125vf(str, list, z, map, jSONObject);
        } else if (m42101w()) {
            interfaceC7874dtMo34785dt.mo34778y().execute(new AbstractRunnableC9942a("trackFailed") { // from class: com.byazt.mv.a.3
                @Override // java.lang.Runnable
                public void run() {
                    C8996a.this.m42099vf(str, (List<String>) list, z, interfaceC7874dtMo34785dt.mo34763fo(), jSONObject);
                }
            });
        } else {
            m42099vf(str, list, z, interfaceC7874dtMo34785dt.mo34763fo(), jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42099vf(String str, List<String> list, boolean z, int i, JSONObject jSONObject) {
        if (i == 0) {
            C9471vf.m45179vf(str, list, z, this.f39987vf, jSONObject);
        } else if (i == 1) {
            C9470a.m45170vf(str, list, z, this.f39987vf);
        }
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: vf */
    public void mo34806vf(final String str) {
        InterfaceC7877i interfaceC7877i = this.f39987vf;
        if (interfaceC7877i == null) {
            C6962t.m26527t("log_error", "trackFailedUrls configManager is null", interfaceC7877i);
            return;
        }
        final InterfaceC7874dt interfaceC7874dtMo34785dt = interfaceC7877i.mo34785dt();
        if (interfaceC7874dtMo34785dt == null || this.f39987vf.getContext() == null || interfaceC7874dtMo34785dt.mo34778y() == null || !interfaceC7874dtMo34785dt.mo34777w()) {
            return;
        }
        if (interfaceC7874dtMo34785dt.mo34763fo() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (!this.f39987vf.mo34798z() || m42100vf(this.f39987vf.getContext(), interfaceC7874dtMo34785dt)) {
            C7515vf.m32144vf(this.f39987vf).mo32124vf(str);
        } else if (m42101w()) {
            interfaceC7874dtMo34785dt.mo34778y().execute(new AbstractRunnableC9942a("trackFailed") { // from class: com.byazt.mv.a.4
                @Override // java.lang.Runnable
                public void run() {
                    C8996a.this.m42098vf(str, interfaceC7874dtMo34785dt.mo34763fo());
                }
            });
        } else {
            m42098vf(str, interfaceC7874dtMo34785dt.mo34763fo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m42098vf(String str, int i) {
        if (i == 0) {
            C9471vf.m45178vf(str, this.f39987vf);
        } else if (i == 1) {
            C9470a.m45169vf(str, this.f39987vf);
        }
    }

    @Override // com.byazt.p376ft.InterfaceC7878mj
    /* JADX INFO: renamed from: vf */
    public void mo34803vf() {
        InterfaceC7876g interfaceC7876g = this.f39986t;
        if (interfaceC7876g != null) {
            interfaceC7876g.mo34781vf();
        }
    }
}

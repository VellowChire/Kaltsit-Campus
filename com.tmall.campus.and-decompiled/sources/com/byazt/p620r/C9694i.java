package com.byazt.p620r;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p453j.AbstractC8488vf;
import com.byazt.p532mx.InterfaceC9015mj;
import com.byazt.p532mx.InterfaceC9019tn;
import com.byazt.p532mx.InterfaceC9022y;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9048e;
import com.byazt.p535n.InterfaceC9053h;
import com.byazt.p535n.InterfaceC9055jq;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p645s.C9879t;
import com.byazt.p669t.InterfaceC10092w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.EnqueueType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.r.i */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 474, 73})
public class C9694i {

    /* JADX INFO: renamed from: a */
    public Context f43486a;

    /* JADX INFO: renamed from: au */
    public long f43488au;

    /* JADX INFO: renamed from: b */
    public String f43489b;

    /* JADX INFO: renamed from: bp */
    public InterfaceC10092w f43490bp;

    /* JADX INFO: renamed from: c */
    public InterfaceC9019tn f43491c;

    /* JADX INFO: renamed from: cp */
    public boolean f43492cp;

    /* JADX INFO: renamed from: cz */
    public boolean f43493cz;

    /* JADX INFO: renamed from: dd */
    public int f43494dd;

    /* JADX INFO: renamed from: dg */
    public String f43495dg;

    /* JADX INFO: renamed from: dt */
    public List<String> f43496dt;

    /* JADX INFO: renamed from: e */
    public String f43497e;

    /* JADX INFO: renamed from: em */
    public InterfaceC9061n f43498em;

    /* JADX INFO: renamed from: fj */
    public boolean f43500fj;

    /* JADX INFO: renamed from: gn */
    public boolean f43503gn;

    /* JADX INFO: renamed from: h */
    public IDownloadListener f43504h;

    /* JADX INFO: renamed from: i */
    public String f43505i;

    /* JADX INFO: renamed from: if */
    public boolean f43506if;

    /* JADX INFO: renamed from: jq */
    public InterfaceC9015mj f43507jq;

    /* JADX INFO: renamed from: jr */
    public JSONObject f43508jr;

    /* JADX INFO: renamed from: ju */
    public IDownloadListener f43509ju;

    /* JADX INFO: renamed from: k */
    public InterfaceC9053h f43510k;

    /* JADX INFO: renamed from: lg */
    public String f43512lg;

    /* JADX INFO: renamed from: m */
    public InterfaceC9048e f43514m;

    /* JADX INFO: renamed from: mg */
    public int f43515mg;

    /* JADX INFO: renamed from: mj */
    public String f43516mj;

    /* JADX INFO: renamed from: mp */
    public int f43517mp;

    /* JADX INFO: renamed from: n */
    public String f43518n;

    /* JADX INFO: renamed from: oi */
    public IDownloadFileUriProvider f43520oi;

    /* JADX INFO: renamed from: ot */
    public AbstractC8488vf f43521ot;

    /* JADX INFO: renamed from: p */
    public boolean f43522p;

    /* JADX INFO: renamed from: pw */
    public String f43524pw;

    /* JADX INFO: renamed from: s */
    public boolean f43527s;

    /* JADX INFO: renamed from: sh */
    public InterfaceC9055jq f43528sh;

    /* JADX INFO: renamed from: t */
    public String f43529t;

    /* JADX INFO: renamed from: td */
    public boolean f43531td;

    /* JADX INFO: renamed from: tn */
    public InterfaceC9022y f43532tn;

    /* JADX INFO: renamed from: u */
    public int f43533u;

    /* JADX INFO: renamed from: vf */
    public Activity f43534vf;

    /* JADX INFO: renamed from: w */
    public String f43535w;

    /* JADX INFO: renamed from: ww */
    public long f43536ww;

    /* JADX INFO: renamed from: x */
    public String f43537x;

    /* JADX INFO: renamed from: xj */
    public boolean f43538xj;

    /* JADX INFO: renamed from: xp */
    public boolean f43539xp;

    /* JADX INFO: renamed from: y */
    public List<C9879t> f43540y;

    /* JADX INFO: renamed from: yf */
    public int[] f43541yf;

    /* JADX INFO: renamed from: yq */
    public boolean f43542yq;

    /* JADX INFO: renamed from: g */
    public boolean f43502g = true;

    /* JADX INFO: renamed from: fo */
    public boolean f43501fo = false;

    /* JADX INFO: renamed from: z */
    public boolean f43544z = true;

    /* JADX INFO: renamed from: l */
    public boolean f43511l = false;

    /* JADX INFO: renamed from: qa */
    public String f43525qa = AdBaseConstants.MIME_APK;

    /* JADX INFO: renamed from: yz */
    public int f43543yz = 5;

    /* JADX INFO: renamed from: r */
    public boolean f43526r = true;

    /* JADX INFO: renamed from: po */
    public EnqueueType f43523po = EnqueueType.ENQUEUE_NONE;

    /* JADX INFO: renamed from: ab */
    public int f43487ab = 150;

    /* JADX INFO: renamed from: f */
    public boolean f43499f = true;

    /* JADX INFO: renamed from: o */
    public List<InterfaceC9056ju> f43519o = new ArrayList();

    /* JADX INFO: renamed from: tc */
    public boolean f43530tc = true;

    /* JADX INFO: renamed from: ls */
    public boolean f43513ls = true;

    public C9694i(@NonNull Context context, @NonNull String str) {
        this.f43486a = context.getApplicationContext();
        this.f43529t = str;
    }

    public Activity getActivity() {
        return this.f43534vf;
    }

    public Context getContext() {
        return this.f43486a;
    }

    /* JADX INFO: renamed from: vf */
    public String m46415vf() {
        return this.f43529t;
    }

    /* JADX INFO: renamed from: a */
    public String m46337a() {
        return this.f43505i;
    }

    /* JADX INFO: renamed from: t */
    public String m46400t() {
        return this.f43516mj;
    }

    /* JADX INFO: renamed from: dt */
    public List<C9879t> m46350dt() {
        return this.f43540y;
    }

    /* JADX INFO: renamed from: i */
    public boolean m46367i() {
        return this.f43502g;
    }

    /* JADX INFO: renamed from: w */
    public boolean m46420w() {
        return this.f43501fo;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m46383mj() {
        return this.f43544z;
    }

    /* JADX INFO: renamed from: y */
    public boolean m46426y() {
        return this.f43511l;
    }

    /* JADX INFO: renamed from: g */
    public IDownloadListener m46358g() {
        return this.f43509ju;
    }

    /* JADX INFO: renamed from: fo */
    public IDownloadListener m46355fo() {
        return this.f43504h;
    }

    /* JADX INFO: renamed from: z */
    public String m46431z() {
        return this.f43512lg;
    }

    /* JADX INFO: renamed from: l */
    public String m46375l() {
        return this.f43525qa;
    }

    /* JADX INFO: renamed from: ju */
    public boolean m46372ju() {
        return this.f43493cz;
    }

    /* JADX INFO: renamed from: h */
    public AbstractC8488vf m46362h() {
        return this.f43521ot;
    }

    /* JADX INFO: renamed from: lg */
    public InterfaceC9022y m46376lg() {
        return this.f43532tn;
    }

    /* JADX INFO: renamed from: qa */
    public InterfaceC9015mj m46392qa() {
        return this.f43507jq;
    }

    /* JADX INFO: renamed from: cz */
    public boolean m46344cz() {
        return this.f43492cp;
    }

    /* JADX INFO: renamed from: jq */
    public boolean m46369jq() {
        return this.f43522p;
    }

    /* JADX INFO: renamed from: tn */
    public int m46403tn() {
        return this.f43494dd;
    }

    /* JADX INFO: renamed from: vf */
    public void m46416vf(int i) {
        this.f43494dd = i;
    }

    /* JADX INFO: renamed from: c */
    public String m46342c() {
        return this.f43497e;
    }

    /* JADX INFO: renamed from: ot */
    public String m46388ot() {
        return this.f43524pw;
    }

    /* JADX INFO: renamed from: cp */
    public long m46343cp() {
        return this.f43536ww;
    }

    /* JADX INFO: renamed from: p */
    public int m46389p() {
        return this.f43543yz;
    }

    /* JADX INFO: renamed from: e */
    public int m46351e() {
        return this.f43515mg;
    }

    /* JADX INFO: renamed from: pw */
    public boolean m46391pw() {
        return this.f43503gn;
    }

    /* JADX INFO: renamed from: ww */
    public String m46421ww() {
        return this.f43518n;
    }

    /* JADX INFO: renamed from: td */
    public boolean m46402td() {
        return this.f43526r;
    }

    /* JADX INFO: renamed from: yz */
    public boolean m46428yz() {
        return this.f43527s;
    }

    /* JADX INFO: renamed from: mg */
    public InterfaceC9019tn m46380mg() {
        return this.f43491c;
    }

    /* JADX INFO: renamed from: gn */
    public int m46361gn() {
        return this.f43487ab;
    }

    /* JADX INFO: renamed from: n */
    public int m46385n() {
        return this.f43517mp;
    }

    /* JADX INFO: renamed from: r */
    public boolean m46394r() {
        return this.f43538xj;
    }

    /* JADX INFO: renamed from: s */
    public boolean m46395s() {
        return this.f43500fj;
    }

    /* JADX INFO: renamed from: xj */
    public boolean m46422xj() {
        return this.f43499f;
    }

    /* JADX INFO: renamed from: fj */
    public boolean m46354fj() {
        return this.f43542yq;
    }

    /* JADX INFO: renamed from: po */
    public EnqueueType m46390po() {
        return this.f43523po;
    }

    /* JADX INFO: renamed from: ab */
    public boolean m46338ab() {
        return this.f43531td;
    }

    /* JADX INFO: renamed from: mp */
    public String m46384mp() {
        return this.f43535w;
    }

    /* JADX INFO: renamed from: f */
    public InterfaceC9048e m46353f() {
        return this.f43514m;
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC9053h m46379m() {
        return this.f43510k;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC10092w m46373k() {
        return this.f43490bp;
    }

    /* JADX INFO: renamed from: bp */
    public IDownloadFileUriProvider m46341bp() {
        return this.f43520oi;
    }

    /* JADX INFO: renamed from: oi */
    public InterfaceC9061n m46387oi() {
        return this.f43498em;
    }

    /* JADX INFO: renamed from: sh */
    public List<InterfaceC9056ju> m46396sh() {
        return this.f43519o;
    }

    /* JADX INFO: renamed from: yq */
    public String m46427yq() {
        return this.f43495dg;
    }

    /* JADX INFO: renamed from: em */
    public boolean m46352em() {
        return this.f43506if;
    }

    /* JADX INFO: renamed from: if */
    public int m46368if() {
        return this.f43533u;
    }

    /* JADX INFO: renamed from: jr */
    public long m46370jr() {
        return this.f43488au;
    }

    /* JADX INFO: renamed from: b */
    public boolean m46340b() {
        return this.f43513ls;
    }

    /* JADX INFO: renamed from: o */
    public String m46386o() {
        return this.f43537x;
    }

    /* JADX INFO: renamed from: u */
    public int[] m46404u() {
        return this.f43541yf;
    }

    /* JADX INFO: renamed from: au */
    public boolean m46339au() {
        return this.f43539xp;
    }

    /* JADX INFO: renamed from: dd */
    public boolean m46345dd() {
        return this.f43530tc;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46411vf(String str) {
        this.f43505i = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9694i m46334a(String str) {
        this.f43535w = str;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C9694i m46398t(@NonNull String str) {
        this.f43516mj = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46412vf(List<C9879t> list) {
        this.f43540y = list;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46414vf(boolean z) {
        this.f43502g = z;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public C9694i m46348dt(String str) {
        this.f43495dg = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9694i m46336a(boolean z) {
        this.f43501fo = z;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C9694i m46399t(boolean z) {
        this.f43511l = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46407vf(IDownloadListener iDownloadListener) {
        this.f43509ju = iDownloadListener;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C9694i m46365i(String str) {
        this.f43512lg = str;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public C9694i m46418w(String str) {
        this.f43525qa = str;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public C9694i m46349dt(boolean z) {
        this.f43493cz = z;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C9694i m46366i(boolean z) {
        this.f43492cp = z;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public C9694i m46419w(boolean z) {
        this.f43522p = z;
        return this;
    }

    /* JADX INFO: renamed from: mj */
    public C9694i m46381mj(String str) {
        this.f43497e = str;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public C9694i m46424y(String str) {
        this.f43524pw = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46405vf(long j) {
        this.f43536ww = j;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9694i m46333a(int i) {
        this.f43543yz = i;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C9694i m46397t(int i) {
        this.f43515mg = i;
        return this;
    }

    /* JADX INFO: renamed from: mj */
    public C9694i m46382mj(boolean z) {
        this.f43503gn = z;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C9694i m46359g(String str) {
        this.f43518n = str;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public C9694i m46425y(boolean z) {
        this.f43542yq = z;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C9694i m46360g(boolean z) {
        this.f43526r = z;
        return this;
    }

    /* JADX INFO: renamed from: fo */
    public C9694i m46357fo(boolean z) {
        this.f43527s = z;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public C9694i m46430z(boolean z) {
        this.f43538xj = z;
        return this;
    }

    /* JADX INFO: renamed from: l */
    public C9694i m46374l(boolean z) {
        this.f43500fj = z;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public C9694i m46347dt(int i) {
        this.f43487ab = i;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C9694i m46364i(int i) {
        this.f43517mp = i;
        return this;
    }

    /* JADX INFO: renamed from: ju */
    public C9694i m46371ju(boolean z) {
        this.f43499f = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46410vf(EnqueueType enqueueType) {
        this.f43523po = enqueueType;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C9694i m46363h(boolean z) {
        this.f43531td = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46406vf(IDownloadFileUriProvider iDownloadFileUriProvider) {
        this.f43520oi = iDownloadFileUriProvider;
        return this;
    }

    /* JADX INFO: renamed from: fo */
    public C9694i m46356fo(String str) {
        this.f43537x = str;
        return this;
    }

    /* JADX INFO: renamed from: z */
    public C9694i m46429z(String str) {
        this.f43489b = str;
        return this;
    }

    /* JADX INFO: renamed from: xp */
    public String m46423xp() {
        return this.f43489b;
    }

    /* JADX INFO: renamed from: w */
    public C9694i m46417w(int i) {
        this.f43533u = i;
        return this;
    }

    /* JADX INFO: renamed from: tc */
    public List<String> m46401tc() {
        return this.f43496dt;
    }

    /* JADX INFO: renamed from: a */
    public C9694i m46335a(List<String> list) {
        this.f43496dt = list;
        return this;
    }

    /* JADX INFO: renamed from: dg */
    public InterfaceC9055jq m46346dg() {
        return this.f43528sh;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46408vf(InterfaceC9055jq interfaceC9055jq) {
        this.f43528sh = interfaceC9055jq;
        return this;
    }

    /* JADX INFO: renamed from: ls */
    public JSONObject m46378ls() {
        return this.f43508jr;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46413vf(JSONObject jSONObject) {
        this.f43508jr = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9694i m46409vf(InterfaceC9056ju interfaceC9056ju) {
        synchronized (this.f43519o) {
            if (interfaceC9056ju != null) {
                try {
                    if (!this.f43519o.contains(interfaceC9056ju)) {
                        this.f43519o.add(interfaceC9056ju);
                        return this;
                    }
                } finally {
                }
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: lg */
    public C9694i m46377lg(boolean z) {
        this.f43539xp = z;
        return this;
    }

    /* JADX INFO: renamed from: qa */
    public C9694i m46393qa(boolean z) {
        this.f43530tc = z;
        return this;
    }
}

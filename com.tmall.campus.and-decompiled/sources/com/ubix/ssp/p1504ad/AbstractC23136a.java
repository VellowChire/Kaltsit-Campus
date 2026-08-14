package com.ubix.ssp.p1504ad;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.anythink.core.common.C4813k;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1274qq.p1275e.comm.constants.ErrorCode;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1508d.C23159c;
import com.ubix.ssp.p1504ad.p1508d.C23161e;
import com.ubix.ssp.p1504ad.p1508d.C23162f;
import com.ubix.ssp.p1504ad.p1508d.C23164h;
import com.ubix.ssp.p1504ad.p1508d.C23167k;
import com.ubix.ssp.p1504ad.p1508d.C23168l;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23183b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23184c;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23187f;
import com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23185d;
import com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23215f;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23220k;
import com.ubix.ssp.p1504ad.p1509e.p1520r.InterfaceC23214e;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1521q.C23226a;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1522r.C23228a;
import com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23235b;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23237d;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23240g;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23242b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23243c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23244d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23245e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23246f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23249i;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23251k;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1530u.ViewOnClickListenerC23265d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23268a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23322m;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23324o;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23332w;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23354b;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23413c;
import com.ubixnow.ooooo.oOO000o;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.a */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC23136a extends AbstractC23234a.f {

    /* JADX INFO: renamed from: b */
    public static final String f71548b = "a";

    /* JADX INFO: renamed from: c */
    protected Context f71549c;

    /* JADX INFO: renamed from: d */
    protected String f71550d;

    /* JADX INFO: renamed from: e */
    protected List<C23157a> f71551e;

    /* JADX INFO: renamed from: g */
    protected boolean f71553g;

    /* JADX INFO: renamed from: k */
    protected String f71557k;

    /* JADX INFO: renamed from: l */
    protected long f71558l;

    /* JADX INFO: renamed from: m */
    private long f71559m;

    /* JADX INFO: renamed from: q */
    protected s f71563q;

    /* JADX INFO: renamed from: r */
    protected SoftReference<AbstractViewOnClickListenerC23267f> f71564r;

    /* JADX INFO: renamed from: h */
    protected int f71554h = 1;

    /* JADX INFO: renamed from: i */
    protected int f71555i = 0;

    /* JADX INFO: renamed from: j */
    private long f71556j = 0;

    /* JADX INFO: renamed from: n */
    protected long f71560n = 0;

    /* JADX INFO: renamed from: o */
    private int f71561o = 0;

    /* JADX INFO: renamed from: p */
    protected boolean f71562p = false;

    /* JADX INFO: renamed from: s */
    private HashMap<String, Object> f71565s = new HashMap<>();

    /* JADX INFO: renamed from: t */
    protected int f71566t = 1;

    /* JADX INFO: renamed from: u */
    protected boolean f71567u = false;

    /* JADX INFO: renamed from: v */
    private boolean f71568v = false;

    /* JADX INFO: renamed from: w */
    protected HashMap<String, String> f71569w = new HashMap<>();

    /* JADX INFO: renamed from: f */
    protected q f71552f = new q(this);

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$a */
    public class a implements C23313d.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ long f71570a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f71571b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23157a f71572c;

        public a(long j, Context context, C23157a c23157a) {
            this.f71570a = j;
            this.f71571b = context;
            this.f71572c = c23157a;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.d
        /* JADX INFO: renamed from: a */
        public void mo78758a(int i) {
            if (i == 100) {
                if (C23158b.f71805x <= 0 || SystemClock.elapsedRealtime() - this.f71570a <= C23158b.f71805x) {
                    Context context = this.f71571b;
                    C23241a c23241a = this.f71572c.f71760a;
                    String str = c23241a.ubixCreative.ubixTargetUrl;
                    AbstractC23136a abstractC23136a = AbstractC23136a.this;
                    C23315f.m80071a(context, str, abstractC23136a.f71555i, abstractC23136a.f71550d, c23241a);
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.d
        /* JADX INFO: renamed from: b */
        public void mo78759b(int i) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$b */
    public class b implements C23313d.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f71574a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f71575b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23157a f71576c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ t f71577d;

        public b(int i, Context context, C23157a c23157a, t tVar) {
            this.f71574a = i;
            this.f71575b = context;
            this.f71576c = c23157a;
            this.f71577d = tVar;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.d
        /* JADX INFO: renamed from: a */
        public void mo78758a(int i) {
            if (i == 100 && this.f71574a == 1) {
                Context context = this.f71575b;
                C23241a c23241a = this.f71576c.f71760a;
                String str = c23241a.ubixCreative.ubixTargetUrl;
                AbstractC23136a abstractC23136a = AbstractC23136a.this;
                C23315f.m80071a(context, str, abstractC23136a.f71555i, abstractC23136a.f71550d, c23241a);
                t tVar = this.f71577d;
                if (tVar != null) {
                    tVar.mo78789a(3);
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.d
        /* JADX INFO: renamed from: b */
        public void mo78759b(int i) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$c */
    public class c implements C23313d.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f71579a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f71580b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23157a f71581c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ t f71582d;

        public c(int i, Context context, C23157a c23157a, t tVar) {
            this.f71579a = i;
            this.f71580b = context;
            this.f71581c = c23157a;
            this.f71582d = tVar;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.c
        /* JADX INFO: renamed from: a */
        public void mo78760a(long j) {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.c
        /* JADX INFO: renamed from: b */
        public void mo78761b(long j) {
            if (j >= 1000 || this.f71579a != 1) {
                return;
            }
            Context context = this.f71580b;
            C23241a c23241a = this.f71581c.f71760a;
            String str = c23241a.ubixCreative.ubixTargetUrl;
            AbstractC23136a abstractC23136a = AbstractC23136a.this;
            C23315f.m80071a(context, str, abstractC23136a.f71555i, abstractC23136a.f71550d, c23241a);
            t tVar = this.f71582d;
            if (tVar != null) {
                tVar.mo78789a(3);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$d */
    public class d implements C23313d.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23313d f71584a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f71585b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23228a f71586c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C23313d.e f71587d;

        public d(C23313d c23313d, String str, C23228a c23228a, C23313d.e eVar) {
            this.f71584a = c23313d;
            this.f71585b = str;
            this.f71586c = c23228a;
            this.f71587d = eVar;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.e
        /* JADX INFO: renamed from: a */
        public void mo78762a(long j, boolean z) {
            try {
                C23329t.m80223e(AbstractC23136a.f71548b, "blockPredict-onPopup " + j + " ; " + z);
                if (z) {
                    this.f71584a.m80058c();
                }
                if (!TextUtils.isEmpty(this.f71585b)) {
                    this.f71586c.m79595a(this.f71585b, false);
                }
            } catch (Exception unused) {
            }
            C23313d.e eVar = this.f71587d;
            if (eVar != null) {
                eVar.mo78762a(j, z);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.e
        /* JADX INFO: renamed from: b */
        public void mo78763b(long j, boolean z) {
            try {
                C23329t.m80223e(AbstractC23136a.f71548b, "blockPredict-onPopup " + j + " ; " + z);
                if (z) {
                    this.f71584a.m80058c();
                }
                if (!TextUtils.isEmpty(this.f71585b)) {
                    this.f71586c.m79595a(this.f71585b, true);
                }
            } catch (Exception unused) {
            }
            C23313d.e eVar = this.f71587d;
            if (eVar != null) {
                eVar.mo78763b(j, z);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$e */
    public class e implements C23313d.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f71589a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23228a f71590b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23313d.d f71591c;

        public e(String str, C23228a c23228a, C23313d.d dVar) {
            this.f71589a = str;
            this.f71590b = c23228a;
            this.f71591c = dVar;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.d
        /* JADX INFO: renamed from: a */
        public void mo78758a(int i) {
            try {
                C23329t.m80223e(AbstractC23136a.f71548b, "blockPredict-onDenied " + i);
                if (!TextUtils.isEmpty(this.f71589a)) {
                    this.f71590b.m79593a(this.f71589a, 2);
                }
            } catch (Exception unused) {
            }
            C23313d.d dVar = this.f71591c;
            if (dVar != null) {
                dVar.mo78758a(i);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.d
        /* JADX INFO: renamed from: b */
        public void mo78759b(int i) {
            try {
                C23329t.m80223e(AbstractC23136a.f71548b, "blockPredict-onAllowed " + i);
                if (!TextUtils.isEmpty(this.f71589a)) {
                    this.f71590b.m79593a(this.f71589a, 1);
                }
            } catch (Exception unused) {
            }
            C23313d.d dVar = this.f71591c;
            if (dVar != null) {
                dVar.mo78759b(i);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$f */
    public class f implements C23313d.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23228a f71593a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f71594b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Context f71595c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C23313d.c f71596d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C23313d f71597e;

        public f(C23228a c23228a, String str, Context context, C23313d.c cVar, C23313d c23313d) {
            this.f71593a = c23228a;
            this.f71594b = str;
            this.f71595c = context;
            this.f71596d = cVar;
            this.f71597e = c23313d;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.c
        /* JADX INFO: renamed from: a */
        public void mo78760a(long j) {
            try {
                C23329t.m80223e(AbstractC23136a.f71548b, "blockPredict-onLaunched ");
                this.f71593a.m79592a(this.f71594b);
            } catch (Exception unused) {
            }
            try {
                if (!TextUtils.isEmpty(this.f71594b)) {
                    HashMap<String, Object> map = (HashMap) AbstractC23136a.this.f71565s.clone();
                    HashMap map2 = new HashMap();
                    map2.put("ubix_dp_tag_id", this.f71594b);
                    map.put("EVENT_DURATION", Long.valueOf(j));
                    map.put("EVENT_ATTRS", map2);
                    C23215f.m79515a(this.f71595c).mo79501b(map, "04001", "");
                }
            } catch (Exception unused2) {
            }
            C23313d.c cVar = this.f71596d;
            if (cVar != null) {
                cVar.mo78760a(j);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.c
        /* JADX INFO: renamed from: b */
        public void mo78761b(long j) {
            try {
                C23329t.m80223e(AbstractC23136a.f71548b, "blockPredict-onReturned " + j);
                this.f71597e.m80058c();
                if (!TextUtils.isEmpty(this.f71594b)) {
                    this.f71593a.m79594a(this.f71594b, j);
                }
            } catch (Exception unused) {
            }
            try {
                if (!TextUtils.isEmpty(this.f71594b)) {
                    HashMap<String, Object> map = (HashMap) AbstractC23136a.this.f71565s.clone();
                    HashMap map2 = new HashMap();
                    map2.put("ubix_dp_tag_id", this.f71594b);
                    map.put("EVENT_DURATION", Long.valueOf(j));
                    map.put("EVENT_ATTRS", map2);
                    C23215f.m79515a(this.f71595c).mo79501b(map, "04002", "");
                }
            } catch (Exception unused2) {
            }
            C23313d.c cVar = this.f71596d;
            if (cVar != null) {
                cVar.mo78761b(j);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$g */
    public class g implements C23313d.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f71599a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23313d f71600b;

        public g(int i, C23313d c23313d) {
            this.f71599a = i;
            this.f71600b = c23313d;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.f
        /* JADX INFO: renamed from: a */
        public void mo78764a() {
            try {
                C23329t.m80223e(AbstractC23136a.f71548b, "onActivity onHide" + this.f71599a);
                this.f71600b.m80058c();
                q qVar = AbstractC23136a.this.f71552f;
                if (qVar != null) {
                    int i = this.f71599a;
                    if (i == 0) {
                        qVar.sendEmptyMessage(12);
                    } else {
                        qVar.sendEmptyMessageDelayed(12, i);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.f
        /* JADX INFO: renamed from: b */
        public void mo78765b() {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$h */
    public class h implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f71602a;

        public h(int i) {
            this.f71602a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC23136a.this.mo78710a("EVENT_AD_TYPE", Integer.valueOf(this.f71602a));
            Context context = AbstractC23136a.this.f71549c;
            if (context != null) {
                C23215f.m79515a(context).mo79494a(AbstractC23136a.this.f71565s);
            }
            AbstractC23136a abstractC23136a = AbstractC23136a.this;
            AdError adErrorM78716b = abstractC23136a.m78716b(abstractC23136a.f71550d);
            if (adErrorM78716b != null) {
                Message message = new Message();
                message.what = 9;
                message.obj = adErrorM78716b;
                AbstractC23136a.this.f71552f.sendMessage(message);
                return;
            }
            C23235b c23235bM79621a = C23235b.m79621a(AbstractC23136a.this.f71549c);
            AbstractC23136a abstractC23136a2 = AbstractC23136a.this;
            String str = abstractC23136a2.f71550d;
            c23235bM79621a.m79623a(str, abstractC23136a2.m78687a(abstractC23136a2.f71549c, str, this.f71602a), AbstractC23136a.this);
            C23215f.m79515a(AbstractC23136a.this.f71549c).mo79510h(AbstractC23136a.this.f71565s);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$i */
    public class i implements AbstractC23206e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC23137b f71604a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23168l.a f71605b;

        public i(AbstractC23137b abstractC23137b, C23168l.a aVar) {
            this.f71604a = abstractC23137b;
            this.f71605b = aVar;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            if (this.f71604a.m78814a(this.f71605b)) {
                AbstractC23136a.this.m78681i();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$j */
    public class j implements AbstractC23137b.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23157a f71607a;

        public j(C23157a c23157a) {
            this.f71607a = c23157a;
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23137b.e
        /* JADX INFO: renamed from: a */
        public void mo78768a(int i, HashMap<String, String> map) {
            AbstractC23136a.this.mo78726b(this.f71607a, map);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$k */
    public class k implements AbstractViewOnClickListenerC23267f.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23168l f71609a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23157a f71610b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC23413c f71611c;

        public k(C23168l c23168l, C23157a c23157a, InterfaceC23413c interfaceC23413c) {
            this.f71609a = c23168l;
            this.f71610b = c23157a;
            this.f71611c = interfaceC23413c;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78769a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78770a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            InterfaceC23413c interfaceC23413c = this.f71611c;
            if (interfaceC23413c != null) {
                interfaceC23413c.mo80541a();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78771a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f, HashMap<String, String> map) {
            try {
                AbstractC23136a.this.f71568v = true;
                abstractViewOnClickListenerC23267f.m79834a();
                Toast toastMakeText = Toast.makeText(C23312c.m80008e(), "谢谢您的反馈！我们将给您带来更优质的广告体验", 0);
                toastMakeText.setGravity(17, 0, 0);
                toastMakeText.show();
                String str = map.get("dislikeId");
                String str2 = map.get("dislikeContent");
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (TextUtils.isEmpty(str2)) {
                    str2 = "";
                }
                HashMap map2 = new HashMap();
                if (!TextUtils.isEmpty(C23158b.f71782a.getUserId())) {
                    map2.put("ubix_tx_uid", C23158b.f71782a.getUserId());
                }
                map2.put("ubix_tx_ctr_config", this.f71609a.m79101o() + "");
                map2.put("ubix_tx_creative_title", this.f71610b.f71760a.ubixCreative.ubixTitle);
                map2.put("ubix_tx_creative_desc", this.f71610b.f71760a.ubixCreative.ubixDescription);
                map2.put("ubix_tx_ad_source", this.f71610b.f71760a.ubixCreative.ubixSource);
                map2.put("ubix_tx_ad_render_method", AbstractC23136a.this.f71566t + "");
                AbstractC23136a.this.mo78710a("EVENT_ATTRS", map2);
                C23215f.m79515a(AbstractC23136a.this.f71549c).mo79496a(AbstractC23136a.this.f71565s, str, str2);
                InterfaceC23413c interfaceC23413c = this.f71611c;
                if (interfaceC23413c != null) {
                    interfaceC23413c.mo80542a(str);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78772b() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78773b(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78774c() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78775c(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$l */
    public class l extends s {

        /* JADX INFO: renamed from: f */
        final /* synthetic */ HashMap f71613f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(HashMap map, int i, InterfaceC23186e interfaceC23186e, HashMap map2) {
            super(map, i, interfaceC23186e);
            this.f71613f = map2;
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.s, com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78776a(int i) {
            super.mo78776a(i);
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.s, com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78777a(int i, int i2) {
            super.mo78777a(i, i2);
            ((ViewOnClickListenerC23265d) AbstractC23136a.this.f71564r.get()).setText("继续下载" + i2 + "%");
            C23184c.m79271a().m79276a(this, null);
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.s, com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78778a(int i, AdError adError, String str) {
            super.mo78778a(i, adError, str);
            ((ViewOnClickListenerC23265d) AbstractC23136a.this.f71564r.get()).setText("重新下载");
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.s, com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78779a(int i, String str) {
            super.mo78779a(i, str);
            ((ViewOnClickListenerC23265d) AbstractC23136a.this.f71564r.get()).setText("立即安装");
            try {
                if (this.f71613f.containsKey("__NO_CLICK_CONFIRM_KEY__")) {
                    return;
                }
                this.f71613f.put("__NO_CLICK_CONFIRM_KEY__", "TRUE");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.s, com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: b */
        public void mo78780b(int i, int i2) {
            super.mo78780b(i, i2);
            ((ViewOnClickListenerC23265d) AbstractC23136a.this.f71564r.get()).setText("下载中" + i2 + "%");
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.s, com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: c */
        public void mo78781c(int i, int i2) {
            super.mo78781c(i, i2);
            C23329t.m80223e(AbstractC23136a.f71548b, "onUpdate " + i2);
            ((ViewOnClickListenerC23265d) AbstractC23136a.this.f71564r.get()).m79829a(i2);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$m */
    public class m implements C23315f.j {
        public m() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f.j
        /* JADX INFO: renamed from: a */
        public void mo78782a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            AbstractC23136a.this.f71564r = new SoftReference<>(abstractViewOnClickListenerC23267f);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$n */
    public class n implements C23315f.k {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23157a f71616a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ HashMap f71617b;

        public n(C23157a c23157a, HashMap map) {
            this.f71616a = c23157a;
            this.f71617b = map;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f.k
        /* JADX INFO: renamed from: a */
        public void mo78783a() {
            AbstractC23136a.this.mo78703a(this.f71616a, this.f71617b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$o */
    public class o implements C23315f.l {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f71619a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23157a f71620b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ HashMap f71621c;

        public o(boolean z, C23157a c23157a, HashMap map) {
            this.f71619a = z;
            this.f71620b = c23157a;
            this.f71621c = map;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f.l
        /* JADX INFO: renamed from: a */
        public boolean mo78784a() {
            if (this.f71619a) {
                return true;
            }
            return AbstractC23136a.this.mo78730c(this.f71620b, this.f71621c);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$p */
    public class p implements C23315f.i {
        public p() {
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f.i
        /* JADX INFO: renamed from: a */
        public void mo78785a() {
            AbstractC23136a.this.mo78740e();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$q */
    public static class q extends Handler {

        /* JADX INFO: renamed from: a */
        private SoftReference<AbstractC23136a> f71624a;

        public q(AbstractC23136a abstractC23136a) {
            super(Looper.getMainLooper());
            this.f71624a = new SoftReference<>(abstractC23136a);
        }

        @Override // android.os.Handler
        public void dispatchMessage(@NonNull Message message) {
            try {
                Field declaredField = Handler.class.getDeclaredField("mCallback");
                declaredField.setAccessible(true);
                declaredField.set(this, null);
                super.dispatchMessage(message);
            } catch (Throwable unused) {
                super.dispatchMessage(message);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                super.handleMessage(message);
                SoftReference<AbstractC23136a> softReference = this.f71624a;
                if (softReference == null || softReference.get() == null) {
                    return;
                }
                if (message.what == 9) {
                    try {
                        AdError adError = (AdError) message.obj;
                        C23215f.m79515a(this.f71624a.get().f71549c).mo79503c(this.f71624a.get().f71565s, Integer.parseInt(((C23353a) adError).m80322a()), adError.getErrorMessage());
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    message.what = 6;
                }
                SoftReference<AbstractC23136a> softReference2 = this.f71624a;
                if (softReference2 == null || softReference2.get() == null) {
                    return;
                }
                this.f71624a.get().mo78697a(message);
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    AdError adErrorM80320h = C23353a.m80320h(12, "错误！可能对象已经被释放");
                    C23215f.m79515a(this.f71624a.get().f71549c).mo79503c(this.f71624a.get().f71565s, Integer.parseInt(((C23353a) adErrorM80320h).m80322a()), adErrorM80320h.getErrorMessage());
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$r */
    public interface r {
        /* JADX INFO: renamed from: a */
        void mo78786a();

        /* JADX INFO: renamed from: a */
        boolean mo78787a(boolean z);
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$s */
    public abstract class s implements InterfaceC23186e {

        /* JADX INFO: renamed from: a */
        protected int f71625a;

        /* JADX INFO: renamed from: b */
        protected int f71626b;

        /* JADX INFO: renamed from: c */
        protected InterfaceC23186e f71627c;

        /* JADX INFO: renamed from: d */
        protected HashMap<String, String> f71628d;

        public s() {
            this.f71628d = new HashMap<>();
            this.f71625a = 0;
            this.f71626b = AbstractC23136a.this.f71551e.get(0).f71760a.ubixCreative.ubixCreativeId.hashCode();
        }

        public s(int i) {
            this.f71628d = new HashMap<>();
            this.f71625a = i;
            this.f71626b = AbstractC23136a.this.f71551e.get(i).f71760a.ubixCreative.ubixCreativeId.hashCode();
        }

        public s(int i, int i2) {
            this.f71628d = new HashMap<>();
            this.f71625a = i2;
            this.f71626b = i;
        }

        public s(AbstractC23136a abstractC23136a, HashMap<String, String> map) {
            this(abstractC23136a, map, (s) null);
        }

        public s(HashMap<String, String> map, int i, InterfaceC23186e interfaceC23186e) {
            this.f71628d = new HashMap<>();
            if (map != null) {
                this.f71628d = map;
            }
            this.f71625a = i;
            this.f71626b = AbstractC23136a.this.f71551e.get(i).f71773n;
            this.f71627c = interfaceC23186e;
        }

        public s(AbstractC23136a abstractC23136a, HashMap<String, String> map, s sVar) {
            this(map, 0, sVar);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public int mo78788a() {
            return this.f71626b;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78776a(int i) {
            AbstractC23136a abstractC23136a = AbstractC23136a.this;
            abstractC23136a.m78707a(abstractC23136a.f71551e.get(this.f71625a).f71760a, this.f71628d, 301);
            Context context = AbstractC23136a.this.f71549c;
            if (context != null) {
                Toast.makeText(context, "开始下载", 1).show();
            }
            InterfaceC23186e interfaceC23186e = this.f71627c;
            if (interfaceC23186e != null) {
                interfaceC23186e.mo78776a(i);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78777a(int i, int i2) {
            AbstractC23136a abstractC23136a = AbstractC23136a.this;
            abstractC23136a.m78707a(abstractC23136a.f71551e.get(this.f71625a).f71760a, this.f71628d, 305);
            InterfaceC23186e interfaceC23186e = this.f71627c;
            if (interfaceC23186e != null) {
                interfaceC23186e.mo78777a(i, i2);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo78778a(int i, AdError adError, String str) {
            String str2;
            C23184c.m79271a().m79276a(this, str);
            if (adError == null) {
                str2 = "30809";
            } else if (adError.getErrorCode() == 5) {
                str2 = "30802";
            } else if (adError.getErrorCode() == 8) {
                str2 = "30801";
            }
            this.f71628d.put("__DOWN_ERR_ID__", str2);
            AbstractC23136a abstractC23136a = AbstractC23136a.this;
            abstractC23136a.m78707a(abstractC23136a.f71551e.get(this.f71625a).f71760a, this.f71628d, 308);
            InterfaceC23186e interfaceC23186e = this.f71627c;
            if (interfaceC23186e != null) {
                interfaceC23186e.mo78778a(i, adError, str);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78779a(int i, String str) {
            C23184c.m79271a().m79276a(this, str);
            AbstractC23136a abstractC23136a = AbstractC23136a.this;
            abstractC23136a.m78707a(abstractC23136a.f71551e.get(this.f71625a).f71760a, this.f71628d, 302);
            AbstractC23136a abstractC23136a2 = AbstractC23136a.this;
            abstractC23136a2.m78707a(abstractC23136a2.f71551e.get(this.f71625a).f71760a, this.f71628d, 303);
            InterfaceC23186e interfaceC23186e = this.f71627c;
            if (interfaceC23186e != null) {
                interfaceC23186e.mo78779a(i, str);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: b */
        public void mo78780b(int i, int i2) {
            AbstractC23136a abstractC23136a = AbstractC23136a.this;
            abstractC23136a.m78707a(abstractC23136a.f71551e.get(this.f71625a).f71760a, this.f71628d, 306);
            InterfaceC23186e interfaceC23186e = this.f71627c;
            if (interfaceC23186e != null) {
                interfaceC23186e.mo78780b(i, i2);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: c */
        public void mo78781c(int i, int i2) {
            InterfaceC23186e interfaceC23186e = this.f71627c;
            if (interfaceC23186e != null) {
                interfaceC23186e.mo78781c(i, i2);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.a$t */
    public interface t {
        /* JADX INFO: renamed from: a */
        void mo78789a(int i);
    }

    public AbstractC23136a(Context context, String str) {
        this.f71557k = "";
        this.f71550d = str;
        this.f71557k = UUID.randomUUID().toString().replace("-", "");
        if (context != null) {
            this.f71549c = context.getApplicationContext();
        }
        mo78710a("EVENT_REQUEST_ID", this.f71557k);
        mo78710a("EVENT_SLOT_ID", str);
    }

    /* JADX INFO: renamed from: a */
    private String m78671a(String str) {
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    private void m78673a(C23241a c23241a, boolean z, HashMap<String, String> map) {
        if (z) {
            try {
                if (c23241a.ubixAdProjectId.equals("121")) {
                    map.put("__U_TB_CHECK__", C23312c.m80031r() + "");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m78675a(C23168l.a aVar) {
        try {
            if (aVar.m79137d() <= 0 && aVar.m79135b() <= 0) {
                return true;
            }
            String strM80234d = C23330u.m80234d(this.f71549c, "ubix_sp_gift" + this.f71550d, "joyful");
            if (TextUtils.isEmpty(strM80234d)) {
                strM80234d = "{}";
            }
            JSONObject jSONObject = new JSONObject(strM80234d);
            String str = new SimpleDateFormat(oOO000o.OooO00o).format(new Date());
            if (str.equals(jSONObject.optString("dataTime", ""))) {
                return (aVar.m79137d() <= 0 || jSONObject.optInt("occurred", 0) < aVar.m79137d()) && Math.abs(System.currentTimeMillis() - jSONObject.optLong("lastTime", 0L)) / 1000 > ((long) (aVar.m79135b() * 60));
            }
            jSONObject.put("dataTime", str);
            jSONObject.put("occurred", 0);
            jSONObject.put("lastTime", 0);
            C23330u.m80232b(this.f71549c, "ubix_sp_gift" + this.f71550d, "joyful", jSONObject.toString());
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m78676a(HashMap<String, String> map, Rect rect) {
        if (rect != null) {
            try {
                if (!TextUtils.isEmpty(map.get("adLeft")) && !TextUtils.isEmpty(map.get("adRight")) && !TextUtils.isEmpty(map.get("adTop")) && !TextUtils.isEmpty(map.get("adBottom"))) {
                    String str = map.get("adLeft");
                    Objects.requireNonNull(str);
                    int i2 = Integer.parseInt(str);
                    String str2 = map.get("adRight");
                    Objects.requireNonNull(str2);
                    int i3 = Integer.parseInt(str2);
                    String str3 = map.get("adTop");
                    Objects.requireNonNull(str3);
                    int i4 = Integer.parseInt(str3);
                    String str4 = map.get("adBottom");
                    Objects.requireNonNull(str4);
                    int i5 = Integer.parseInt(str4);
                    int i6 = i3 - i2;
                    int i7 = i5 - i4;
                    rect.left = i2 + ((rect.left * i6) / 100);
                    rect.top = i4 + ((rect.top * i7) / 100);
                    rect.right = i3 - ((i6 * rect.right) / 100);
                    rect.bottom = i5 - ((i7 * rect.bottom) / 100);
                }
                if (!TextUtils.isEmpty(map.get("__UP_X__")) && !TextUtils.isEmpty(map.get("__UP_Y__"))) {
                    String str5 = map.get("__UP_X__");
                    Objects.requireNonNull(str5);
                    int iIntValue = Float.valueOf(str5).intValue();
                    String str6 = map.get("__UP_Y__");
                    Objects.requireNonNull(str6);
                    if (rect.contains(iIntValue, Float.valueOf(str6).intValue())) {
                        map.put("__CLICK_AREA__", "1");
                        return true;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private boolean m78678f(C23157a c23157a) {
        C23241a c23241a;
        C23241a.a aVar;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null) {
            return false;
        }
        return TextUtils.isEmpty(aVar.ubixDownloadUrl) || C23312c.m79989a(aVar);
    }

    /* JADX INFO: renamed from: h */
    private int m78679h() {
        HashMap<String, String> map = this.f71569w;
        if (map != null && !map.isEmpty()) {
            String str = this.f71569w.get("sensor_disabled");
            if (!TextUtils.isEmpty(str) && str.equals("1")) {
                return 1;
            }
        }
        return 2;
    }

    /* JADX INFO: renamed from: h */
    private void m78680h(C23157a c23157a) {
        C23241a.a aVar;
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f71558l;
            if (jElapsedRealtime <= 0) {
                jElapsedRealtime = 0;
            }
            mo78710a("EVENT_DURATION", Long.valueOf(jElapsedRealtime));
            mo78710a("EVENT_BID_CPM", Long.valueOf(c23157a.f71760a.ubixBidPrice));
            mo78710a("EVENT_MATERIAL_ID", c23157a.f71760a.ubixCreative.ubixCreativeId);
            C23241a c23241a = c23157a.f71760a;
            if (c23241a != null && (aVar = c23241a.ubixCreative) != null) {
                if (aVar.ubixImage != null) {
                    int i2 = 0;
                    while (true) {
                        C23241a.a.b[] bVarArr = c23157a.f71760a.ubixCreative.ubixImage;
                        if (i2 >= bVarArr.length) {
                            break;
                        }
                        C23241a.a.b bVar = bVarArr[i2];
                        if (bVar != null) {
                            m78724b("EVENT_CREATIVE_URL", bVar.ubixUrl);
                        }
                        i2++;
                    }
                }
                C23241a.a.j jVar = c23157a.f71760a.ubixCreative.ubixVideo;
                if (jVar != null) {
                    m78724b("EVENT_CREATIVE_URL", jVar.ubixUrl);
                    m78724b("EVENT_CREATIVE_URL", jVar.ubixCoverImage);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        C23215f.m79515a(this.f71549c).mo79506e(this.f71565s);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m78681i() {
        try {
            String strM80234d = C23330u.m80234d(this.f71549c, "ubix_sp_gift" + this.f71550d, "joyful");
            if (TextUtils.isEmpty(strM80234d)) {
                strM80234d = "{}";
            }
            JSONObject jSONObject = new JSONObject(strM80234d);
            String strOptString = jSONObject.optString("dataTime", "");
            String str = new SimpleDateFormat(oOO000o.OooO00o).format(new Date());
            if (str.equals(strOptString)) {
                jSONObject.put("lastTime", System.currentTimeMillis());
                jSONObject.put("occurred", jSONObject.optInt("occurred") + 1);
            } else {
                jSONObject.put("dataTime", str);
                jSONObject.put("occurred", 1);
                jSONObject.put("lastTime", System.currentTimeMillis());
            }
            C23330u.m80232b(this.f71549c, "ubix_sp_gift" + this.f71550d, "joyful", jSONObject.toString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m78682a(C23157a c23157a, int i2, HashMap<String, String> map, int i3, int i4, boolean z) {
        return new C23315f(map).m80081a(c23157a.f71760a, i2, this.f71550d, i3, i4, new m(), new n(c23157a, map), new o(z, c23157a, map), new p());
    }

    /* JADX INFO: renamed from: a */
    public int m78683a(C23157a c23157a, int i2, HashMap<String, String> map, int i3, boolean z) {
        C23241a c23241a = c23157a.f71760a;
        if (c23157a.f71772m) {
            map.put("__AUCTION_PRICE__", c23157a.f71771l);
        }
        C23168l c23168lM78715b = m78715b(c23241a);
        map.put("__SHOULD_CHECK__", c23168lM78715b.m79045T() + "");
        m78673a(c23241a, c23168lM78715b.m79045T(), map);
        m78707a(c23241a, map, 201);
        return m78682a(c23157a, i2, map, c23168lM78715b.m79115u(), i3, z);
    }

    /* JADX INFO: renamed from: a */
    public Bundle m78684a(String... strArr) {
        Bundle bundle = new Bundle();
        bundle.putStringArray("IMAGE_URL", strArr);
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public s m78685a(HashMap<String, String> map, int i2, InterfaceC23186e interfaceC23186e) {
        return new l(map, i2, interfaceC23186e, map);
    }

    /* JADX INFO: renamed from: a */
    public C23157a m78686a(C23241a c23241a, String str, String str2) {
        C23157a c23157a = new C23157a();
        if (C23158b.f71800s != 0 && !C23158b.f71801t && this.f71567u) {
            c23241a.ubixCreative.ubixSuperIntents = null;
        }
        c23157a.f71760a = c23241a;
        c23157a.f71764e = this.f71555i;
        c23157a.f71762c = UUID.randomUUID().toString().replace("-", "");
        c23157a.f71763d = str;
        c23157a.f71769j = 1;
        c23157a.f71765f = C23158b.f71792k;
        c23157a.f71766g = this.f71550d;
        c23157a.f71767h = C23322m.m80128b().m80138b(AbstractC23259f.toByteArray(c23241a));
        long j2 = c23241a.ubixExpirationTimestamp;
        if (j2 > 0) {
            c23157a.f71768i = j2;
        }
        c23157a.f71770k = System.currentTimeMillis();
        c23157a.f71771l = str2;
        c23157a.f71774o = c23241a.ubixCreative.ubixTemplateId;
        c23157a.f71773n = str.hashCode();
        return c23157a;
    }

    /* JADX INFO: renamed from: a */
    public C23244d m78687a(Context context, String str, int i2) {
        C23244d c23244d = new C23244d();
        try {
            C23251k c23251k = new C23251k();
            c23251k.ubixAge = C23158b.f71782a.getAge();
            c23251k.ubixGender = C23158b.f71782a.getGender().ordinal();
            c23251k.ubixUid = C23158b.f71782a.getUserId();
            c23251k.ubixLimitPersonalized = C23158b.m78962a().getPersonalizedState();
            c23251k.ubixLimitProgrammaticAd = C23158b.m78962a().getProgrammaticRecommendState();
            C23249i c23249i = new C23249i();
            c23249i.ubixWidth = C23326q.m80161a().m80174h(context);
            c23249i.ubixHeight = C23326q.m80161a().m80169c(context);
            C23242b.a aVar = new C23242b.a();
            aVar.ubixCreativeType = i2 == 9 ? 3 : 2;
            aVar.ubixAcceptedSizes = new C23249i[]{c23249i};
            C23242b c23242b = new C23242b();
            c23242b.ubixId = m78671a(str);
            c23242b.ubixAdType = i2;
            c23242b.ubixAdRenderType = this.f71566t;
            c23242b.ubixSecure = true;
            c23242b.ubixIsSupportDpl = 1;
            c23242b.ubixAcceptedCreativeSpecs = new C23242b.a[]{aVar};
            c23242b.ubixIsSupportMp = C23332w.m80241b();
            c23242b.ubixSensorAuthStatus = m78679h();
            C23159c c23159c = new C23159c();
            c23159c.f71808a = m78671a(C23158b.f71792k);
            C23164h c23164h = new C23164h();
            C23243c.a aVar2 = new C23243c.a();
            aVar2.ubixLocalTzName = m78671a(C23312c.m80015h());
            double[] dArr = c23164h.f71861I;
            aVar2.ubixLatitude = dArr[0];
            aVar2.ubixLongitude = dArr[1];
            C23243c c23243c = new C23243c();
            c23243c.ubixAppId = m78671a(c23159c.f71808a);
            c23243c.ubixName = m78671a(c23159c.f71809b);
            c23243c.ubixPackageName = m78671a(c23159c.f71810c);
            c23243c.ubixVersion = m78671a(c23159c.f71811d);
            c23243c.ubixPublisherId = m78671a(c23159c.f71814g);
            c23243c.ubixGeo = aVar2;
            c23243c.ubixIsPaidApp = c23159c.f71813f;
            c23243c.ubixInstallTime = c23159c.f71815h;
            c23243c.ubixAppTargetVersion = m78671a(c23159c.f71812e);
            C23161e c23161e = new C23161e();
            C23246f.b bVar = new C23246f.b();
            bVar.ubixImei = m78671a(c23161e.f71819a);
            bVar.ubixImeiMd5 = m78671a(c23161e.f71820b);
            bVar.ubixAndroidId = m78671a(c23161e.f71824f);
            bVar.ubixAndroidIdMd5 = m78671a(c23161e.f71825g);
            bVar.ubixOaid = m78671a(c23161e.f71822d);
            bVar.ubixOaidMd5 = m78671a(c23161e.f71823e);
            bVar.ubixMac = m78671a(c23161e.f71826h);
            bVar.ubixWifiMac = m78671a(c23161e.f71828j);
            bVar.ubixSsid = m78671a(c23161e.f71830l);
            bVar.ubixImsi = m78671a(c23161e.f71821c);
            C23246f c23246f = new C23246f();
            c23246f.ubixDeviceType = c23164h.f71866e;
            c23246f.ubixCustomOsName = m78671a(c23164h.f71864c);
            c23246f.ubixCustomOsVersion = m78671a(c23164h.f71865d);
            c23246f.ubixOsType = c23164h.f71867f;
            c23246f.ubixOsVersion = m78671a(c23164h.f71868g);
            c23246f.ubixVendor = m78671a(c23164h.f71869h);
            c23246f.ubixModel = m78671a(c23164h.f71870i);
            c23246f.ubixHwMachine = m78671a(c23164h.f71872k);
            c23246f.ubixHwModel = m78671a(c23164h.f71871j);
            c23246f.ubixLanguage = m78671a(c23164h.f71874m);
            c23246f.ubixConnType = c23164h.f71880s;
            c23246f.ubixHuaweiVerCodeOfAg = m78671a(c23164h.f71859G);
            c23246f.ubixHuaweiVerCodeOfHms = m78671a(c23164h.f71860H);
            c23246f.ubixVivoStoreVer = m78671a(c23164h.f71858F);
            boolean z = c23164h.f71863b;
            c23246f.ubixIsDebugMode = z;
            int i3 = c23164h.f71862a;
            c23246f.ubixSimStatus = i3;
            if (C23158b.f71800s != 0 && (z || i3 == 2)) {
                this.f71567u = true;
            }
            C23249i c23249i2 = new C23249i();
            c23249i2.ubixWidth = C23326q.m80161a().m80171e(context);
            c23249i2.ubixHeight = C23326q.m80161a().m80170d(context);
            c23246f.ubixScreenSize = c23249i2;
            c23246f.ubixDpi = c23164h.f71876o;
            c23246f.ubixDensity = c23164h.f71877p;
            c23246f.ubixDeviceName = m78671a(c23164h.f71878q);
            c23246f.ubixSchemaList = null;
            c23246f.ubixOrientation = c23164h.f71879r;
            c23246f.ubixCarrierType = m78671a(c23164h.f71881t);
            c23246f.ubixCarrierCode = c23164h.f71882u;
            c23246f.ubixCpuNum = c23164h.f71885x;
            c23246f.ubixDiskCapacity = c23164h.f71886y;
            c23246f.ubixMemCapacity = c23164h.f71887z;
            c23246f.ubixBatteryPower = c23164h.f71854B;
            c23246f.ubixDid = bVar;
            c23246f.ubixStartupTime = m78671a(c23164h.f71883v);
            c23246f.ubixMbTime = m78671a(c23164h.f71884w);
            c23246f.ubixCountryCode = m78671a(c23164h.f71855C);
            c23246f.ubixTimeZone = m78671a(c23164h.f71856D);
            try {
                C23324o.m80154b(context);
                c23246f.ubixTagList = C23324o.m80157c();
                c23246f.ubixUntagList = C23324o.m80159d();
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                if (C23158b.f71797p) {
                    ArrayList<C23162f> arrayListM79591a = C23228a.m79589a(context).m79591a(new String[]{"14101120", "14101101", "14101127"});
                    if (!arrayListM79591a.isEmpty()) {
                        C23246f.a[] aVarArr = new C23246f.a[arrayListM79591a.size()];
                        for (int i4 = 0; i4 < arrayListM79591a.size(); i4++) {
                            aVarArr[i4] = arrayListM79591a.get(i4).m78970a();
                        }
                        c23246f.ubixAppPopupInfo = aVarArr;
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            c23244d.ubixUser = c23251k;
            c23244d.ubixIsSupportMacro = 1;
            c23244d.ubixApiVersion = m78671a("2.6.3");
            c23244d.ubixApp = c23243c;
            c23244d.ubixDevice = c23246f;
            c23244d.ubixAdSlots = new C23242b[]{c23242b};
            c23244d.ubixUa = m78671a(C23158b.f71791j);
            c23244d.ubixIpv4 = "";
            c23244d.ubixIpv6 = "";
            c23244d.ubixRequestId = m78671a(this.f71557k);
        } catch (Exception e2) {
            e2.printStackTrace();
            Message message = new Message();
            message.what = 9;
            message.obj = C23353a.m80321i(2, "请求参数异常，请检查传入的广告参数是否正确");
            this.f71552f.sendMessage(message);
        }
        return c23244d;
    }

    /* JADX INFO: renamed from: a */
    public ParamsReview m78688a(C23241a c23241a) {
        if (c23241a != null) {
            try {
                if (c23241a.ubixCreative != null) {
                    if (m78731c(c23241a)) {
                        ArrayList arrayList = new ArrayList();
                        if (!TextUtils.isEmpty(c23241a.ubixCreative.ubixVideo.ubixCoverImage)) {
                            arrayList.add(c23241a.ubixCreative.ubixVideo.ubixCoverImage);
                        }
                        if (!TextUtils.isEmpty(c23241a.ubixCreative.ubixVideo.ubixUrl)) {
                            arrayList.add(c23241a.ubixCreative.ubixVideo.ubixUrl);
                        }
                        C23241a.a aVar = c23241a.ubixCreative;
                        return C23167k.m79022a(arrayList, true, aVar.ubixTitle, aVar.ubixDescription, aVar.ubixCreativeId);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (C23241a.a.b bVar : c23241a.ubixCreative.ubixImage) {
                        if (!TextUtils.isEmpty(bVar.ubixUrl)) {
                            arrayList2.add(bVar.ubixUrl);
                        }
                    }
                    arrayList2.add(c23241a.ubixCreative.ubixVideo.ubixUrl);
                    C23241a.a aVar2 = c23241a.ubixCreative;
                    return C23167k.m79022a(arrayList2, false, aVar2.ubixTitle, aVar2.ubixDescription, aVar2.ubixCreativeId);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public HashMap<String, String> m78689a(C23157a c23157a, long j2, long j3, long j4) {
        HashMap<String, String> map = new HashMap<>();
        map.put("__DURATION__", j3 + "");
        map.put("__PLAY_TIME__", j2 + "");
        map.put("__SKIP_TIME__", j4 + "");
        if (c23157a.f71772m) {
            map.put("__AUCTION_PRICE__", c23157a.f71771l);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public void m78690a(Context context, C23157a c23157a) {
        if (C23158b.f71804w != 2 || TextUtils.isEmpty(c23157a.f71760a.ubixCreative.ubixTargetUrl)) {
            return;
        }
        m78694a(context, "", true, (C23313d.e) null, (C23313d.d) new a(SystemClock.elapsedRealtime(), context, c23157a), (C23313d.c) null);
    }

    /* JADX INFO: renamed from: a */
    public void m78691a(Context context, C23157a c23157a, int i2) {
        m78692a(context, c23157a, i2, (t) null);
    }

    /* JADX INFO: renamed from: a */
    public void m78692a(Context context, C23157a c23157a, int i2, t tVar) {
        if (i2 == 1) {
            C23241a c23241a = c23157a.f71760a;
            C23315f.m80071a(context, c23241a.ubixCreative.ubixTargetUrl, this.f71555i, this.f71550d, c23241a);
            if (tVar != null) {
                tVar.mo78789a(3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78693a(Context context, String str, boolean z) {
        m78694a(context, str, z, (C23313d.e) null, (C23313d.d) null, (C23313d.c) null);
    }

    /* JADX INFO: renamed from: a */
    public void m78694a(Context context, String str, boolean z, C23313d.e eVar, C23313d.d dVar, C23313d.c cVar) {
        if (z) {
            C23313d c23313d = new C23313d(context);
            C23228a c23228aM79589a = C23228a.m79589a(context);
            c23313d.m80056a(new d(c23313d, str, c23228aM79589a, eVar));
            c23313d.m80055a(new e(str, c23228aM79589a, dVar));
            c23313d.m80054a(new f(c23228aM79589a, str, context, cVar, c23313d));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78695a(Context context, boolean z, int i2) {
        if (z) {
            C23313d c23313d = new C23313d(context);
            c23313d.m80057a(new g(i2, c23313d));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78696a(Bundle bundle) {
        HashMap<String, Object> map;
        InterfaceC23214e interfaceC23214eM79515a;
        String str;
        try {
            if (bundle.getInt("__SENSOR_INFO_TYPE__") == 1) {
                map = (HashMap) this.f71565s.clone();
                HashMap map2 = new HashMap();
                map2.put("ubix_tx_ca", String.format("%.2f_%.2f_%.2f", Float.valueOf(bundle.getFloat("__UBIX_ACC_X__")), Float.valueOf(bundle.getFloat("__UBIX_ACC_Y__")), Float.valueOf(bundle.getFloat("__UBIX_ACC_Z__"))));
                map2.put("ubix_tx_ma", String.format("%.2f_%.2f_%.2f", Float.valueOf(bundle.getFloat("__X_MAX_ACC__")), Float.valueOf(bundle.getFloat("__Y_MAX_ACC__")), Float.valueOf(bundle.getFloat("__Z_MAX_ACC__"))));
                map2.put("ubix_tx_tr", String.format("%.2f_%.2f_%.2f", Float.valueOf(bundle.getFloat("__TURN_X__")), Float.valueOf(bundle.getFloat("__TURN_Y__")), Float.valueOf(bundle.getFloat("__TURN_Z__"))));
                map2.put("ubix_tx_tt", String.format("%s", Long.valueOf(bundle.getLong("__TURN_TIME__"))));
                map.put("EVENT_ATTRS", map2);
                interfaceC23214eM79515a = C23215f.m79515a(this.f71549c);
                str = "08001";
            } else {
                if (bundle.getInt("__SENSOR_INFO_TYPE__") != 0) {
                    return;
                }
                map = (HashMap) this.f71565s.clone();
                HashMap map3 = new HashMap();
                map3.put("ubix_tx_nss", bundle.getString("__SENSOR_UN_SUPPORT_LIST__"));
                map3.put("ubix_tx_sc", bundle.getString("__SENSOR_UN_RECEIVE__"));
                map.put("EVENT_ATTRS", map3);
                interfaceC23214eM79515a = C23215f.m79515a(this.f71549c);
                str = "08002";
            }
            interfaceC23214eM79515a.mo79501b(map, str, "");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo78697a(Message message);

    /* JADX INFO: renamed from: a */
    public void m78698a(AbstractC23137b abstractC23137b, C23168l c23168l) {
        C23168l.a aVarM79107q = c23168l.m79107q();
        if (c23168l.m79044S() && m78675a(aVarM79107q)) {
            if (aVarM79107q.m79141h()) {
                if (abstractC23137b.m78814a(aVarM79107q)) {
                    m78681i();
                }
            } else {
                if (TextUtils.isEmpty(aVarM79107q.m79138e())) {
                    return;
                }
                AbstractC23206e.m79414b().mo79400a(aVarM79107q.m79138e(), new i(abstractC23137b, aVarM79107q));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78699a(C23157a c23157a, int i2, long j2, long j3, long j4) {
        C23241a c23241a;
        HashMap<String, String> mapM78689a;
        int i3;
        int i4 = this.f71561o;
        if (i2 >= i4 * 25) {
            if (i4 == 0) {
                C23329t.m80216b("Video at start: (" + i2 + "%)");
                c23241a = c23157a.f71760a;
                mapM78689a = m78689a(c23157a, 0L, j3, j4);
                i3 = 5000;
            } else if (i4 == 1) {
                C23329t.m80216b("Video at first quartile: (" + i2 + "%)");
                c23241a = c23157a.f71760a;
                mapM78689a = m78689a(c23157a, j2, j3, j4);
                i3 = ErrorCode.NO_AD_FILL_FOR_LIST_EMPTY;
            } else {
                if (i4 != 2) {
                    if (i4 == 3) {
                        C23329t.m80216b("Video at third quartile: (" + i2 + "%)");
                        c23241a = c23157a.f71760a;
                        mapM78689a = m78689a(c23157a, j2, j3, j4);
                        i3 = 5075;
                    }
                    this.f71561o++;
                }
                C23329t.m80216b("Video at midpoint: (" + i2 + "%)");
                c23241a = c23157a.f71760a;
                mapM78689a = m78689a(c23157a, j2, j3, j4);
                i3 = 5050;
            }
            m78707a(c23241a, mapM78689a, i3);
            this.f71561o++;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78700a(C23157a c23157a, AbstractC23137b abstractC23137b, C23168l c23168l, HashMap<String, String> map) {
        int iAbs;
        if (m78714a(map, c23168l.m79092l(), c23168l.m79053a())) {
            if (map.get("__CLICK_AREA__").equals("3")) {
                abstractC23137b.setShakeTrigger(true);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f71560n;
                if (jCurrentTimeMillis <= c23168l.m79027C()) {
                    return;
                }
                if (jCurrentTimeMillis <= c23168l.m79027C() + c23168l.m79029D() && (iAbs = (int) Math.abs(jCurrentTimeMillis - ((long) (c23168l.m79027C() + c23168l.m79029D())))) > 50) {
                    abstractC23137b.m78797a(iAbs, new j(c23157a));
                    return;
                }
            } else if ("6".equals(map.get("__CLICK_AREA__"))) {
                abstractC23137b.setShakeTrigger(true);
            } else if (abstractC23137b != null) {
                abstractC23137b.m78817e();
            }
            mo78726b(c23157a, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78701a(C23157a c23157a, C23168l c23168l) {
        m78702a(c23157a, c23168l, (InterfaceC23413c) null);
    }

    /* JADX INFO: renamed from: a */
    public void m78702a(C23157a c23157a, C23168l c23168l, InterfaceC23413c interfaceC23413c) {
        if (this.f71568v) {
            Toast toastMakeText = Toast.makeText(C23312c.m80008e(), "您已提交反馈！请勿重复提交", 0);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
        } else {
            Bundle bundle = new Bundle();
            bundle.putInt("TYPE", 4);
            C23312c.m79988a(this.f71549c, bundle, new k(c23168l, c23157a, interfaceC23413c));
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo78703a(C23157a c23157a, HashMap<String, String> map) {
        m78713a(c23157a);
        map.put("__DOWN_ERR_ID__", "30803");
        m78707a(c23157a.f71760a, map, 308);
    }

    /* JADX INFO: renamed from: a */
    public void m78704a(C23241a c23241a, int i2) {
        m78707a(c23241a, new HashMap<>(), i2);
    }

    /* JADX INFO: renamed from: a */
    public void m78705a(C23241a c23241a, long j2) {
        try {
            HashMap<String, String> map = new HashMap<>();
            map.put("__second_price__", j2 + "");
            C23220k.m79541a(this.f71549c).m79560a(c23241a.ubixCreative, map, 701);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78706a(C23241a c23241a, HashMap<String, String> map) {
        try {
            C23220k.m79541a(this.f71549c).m79560a(c23241a.ubixCreative, map, 702);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78707a(C23241a c23241a, HashMap<String, String> map, int i2) {
        C23220k.m79541a(this.f71549c).m79560a(c23241a.ubixCreative, map, i2);
    }

    /* JADX INFO: renamed from: a */
    public void m78708a(AdError adError) {
        if (this.f71562p) {
            return;
        }
        this.f71562p = true;
        C23215f.m79515a(this.f71549c).mo79495a(this.f71565s, Integer.parseInt(((C23353a) adError).m80322a()), adError.getErrorMessage());
    }

    /* JADX INFO: renamed from: a */
    public void mo78710a(String str, Object obj) {
        this.f71565s.put(str, obj);
    }

    /* JADX INFO: renamed from: a */
    public void mo78711a(HashMap<String, String> map) {
        if (map == null) {
            return;
        }
        this.f71569w = map;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo78712a(Context context) {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m78713a(C23157a c23157a) {
        InterfaceC23185d interfaceC23185dM79260b;
        Context context;
        try {
            Context context2 = this.f71549c;
            boolean zM79295a = C23187f.m79295a(context2, context2.getPackageName());
            C23168l c23168lM78715b = m78715b(c23157a.f71760a);
            if (c23168lM78715b != null) {
                int iM79069e = c23168lM78715b.m79069e();
                if (iM79069e == 1) {
                    interfaceC23185dM79260b = C23183b.m79260b();
                    context = this.f71549c;
                } else if (iM79069e == 2 && !zM79295a) {
                    interfaceC23185dM79260b = C23183b.m79260b();
                    context = this.f71549c;
                }
                interfaceC23185dM79260b.mo79264a(context, c23157a.f71773n);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m78714a(HashMap<String, String> map, Rect rect, boolean z) {
        if (TextUtils.isEmpty(map.get("__CLICK_TRIGGER__"))) {
            return m78676a(map, rect);
        }
        if (!"4".equals(map.get("__CLICK_AREA__")) && !AgooConstants.ACK_BODY_NULL.equals(map.get("__CLICK_AREA__")) && !"7".equals(map.get("__CLICK_AREA__"))) {
            if (TextUtils.isEmpty(map.get("__INSIDE_AREA__")) || "true".equals(map.get("__INSIDE_AREA__"))) {
                return true;
            }
            return m78676a(map, rect);
        }
        if (z) {
            return true;
        }
        if (TextUtils.isEmpty(map.get("__INSIDE_AREA__")) || !"true".equals(map.get("__INSIDE_AREA__"))) {
            return m78676a(map, rect);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005c  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C23168l m78715b(C23241a c23241a) {
        String str;
        C23168l c23168l = new C23168l();
        C23241a.b bVar = c23241a.ubixStrategy;
        if (bVar != null && !TextUtils.isEmpty(bVar.ubixExt)) {
            try {
                if (C23158b.f71800s != 0) {
                    try {
                        if (C23158b.f71801t) {
                            str = "replay_sw";
                        } else {
                            str = "replay_sw";
                            if (this.f71567u) {
                                return c23168l;
                            }
                        }
                        JSONObject jSONObject = new JSONObject(c23241a.ubixStrategy.ubixExt);
                        if (jSONObject.has("video_cfm_sw")) {
                            c23168l.m79103o(jSONObject.optBoolean("video_cfm_sw", true));
                        }
                        if (jSONObject.has("video_click_cfm_sw")) {
                            c23168l.m79100n(jSONObject.optBoolean("video_click_cfm_sw", false));
                        }
                        if (jSONObject.has("skip_dly_sw")) {
                            c23168l.m79091k(jSONObject.optBoolean("skip_dly_sw", false));
                        }
                        if (jSONObject.has("skip_dly")) {
                            c23168l.m79124y(jSONObject.optInt("skip_dly", 0));
                        }
                        if (jSONObject.has("skip_style")) {
                            c23168l.m79126z(jSONObject.optInt("skip_style", 3));
                            c23168l.m79096m(jSONObject.optInt("skip_style", 0));
                        }
                        if (jSONObject.has("shake_val")) {
                            c23168l.m79060c(jSONObject.optDouble("shake_val", 3.0d));
                        }
                        if (jSONObject.has("slide_val")) {
                            c23168l.m79065d(jSONObject.optDouble("slide_val", 0.2d));
                        }
                        if (jSONObject.has("interaction_type")) {
                            c23168l.m79093l(jSONObject.optInt("interaction_type", 1));
                        }
                        if (jSONObject.has("native_interaction_type")) {
                            c23168l.m79099n(jSONObject.optInt("native_interaction_type", 0));
                        }
                        if (jSONObject.has("hot_area")) {
                            c23168l.m79051a(jSONObject.optString("hot_area", ""));
                        }
                        if (jSONObject.has("volume_sw")) {
                            c23168l.m79106p(jSONObject.optBoolean("volume_sw", true));
                        }
                        if (jSONObject.has("autoplay_cond")) {
                            c23168l.m79050a(jSONObject.optInt("autoplay_cond", 2));
                        }
                        String str2 = str;
                        if (jSONObject.has(str2)) {
                            c23168l.m79088j(jSONObject.optBoolean(str2, true));
                        }
                        if (jSONObject.has("refresh_inr")) {
                            c23168l.m79055b(jSONObject.optInt("refresh_inr", 30));
                        }
                        if (jSONObject.has("shake_tri_dly")) {
                            c23168l.m79118v(jSONObject.optInt("shake_tri_dly", 150));
                        }
                        if (jSONObject.has("shake_tri_rdm")) {
                            c23168l.m79120w(jSONObject.optInt("shake_tri_rdm", 0));
                        }
                        if (jSONObject.has("legal_click_sw")) {
                            c23168l.m79063c(jSONObject.optBoolean("legal_click_sw", false));
                        }
                        if (jSONObject.has("shake_tri_angle")) {
                            c23168l.m79114t(jSONObject.optInt("shake_tri_angle", 5));
                        }
                        if (jSONObject.has("wipe_val")) {
                            c23168l.m79054b(jSONObject.optDouble("wipe_val", 0.2d));
                        }
                        if (jSONObject.has("interaction_title")) {
                            c23168l.m79076f(true);
                            c23168l.m79062c(jSONObject.optString("interaction_title", ""));
                        } else {
                            c23168l.m79076f(false);
                        }
                        if (jSONObject.has("interaction_subtitle")) {
                            c23168l.m79072e(true);
                            c23168l.m79056b(jSONObject.optString("interaction_subtitle", ""));
                        } else {
                            c23168l.m79072e(false);
                        }
                        if (jSONObject.has("joyful_widget")) {
                            c23168l.m79067d(jSONObject.optString("joyful_widget", ""));
                        }
                        if (jSONObject.has("confirm_close_action")) {
                            c23168l.m79061c(jSONObject.optInt("confirm_close_action", 0));
                        }
                        if (jSONObject.has("confirm_download_action")) {
                            c23168l.m79066d(jSONObject.optInt("confirm_download_action", 0));
                        }
                        if (jSONObject.has("adsource_show")) {
                            c23168l.m79052a(jSONObject.optBoolean("adsource_show", false));
                        }
                        if (jSONObject.has("pan_begin_freedom")) {
                            c23168l.m79097m(jSONObject.optBoolean("pan_begin_freedom", false));
                        }
                        if (jSONObject.has("countdown_ctrl")) {
                            c23168l.m79070e(jSONObject.optInt("countdown_ctrl", 0));
                        }
                        if (jSONObject.has("instant_reward")) {
                            c23168l.m79079g(jSONObject.optBoolean("instant_reward", false));
                        }
                        if (jSONObject.has("lets_dance")) {
                            c23168l.m79082h(jSONObject.optBoolean("lets_dance", false));
                        }
                        if (jSONObject.has("dance_delay")) {
                            c23168l.m79074f(jSONObject.optInt("dance_delay", 100));
                        }
                        if (jSONObject.has(C4813k.f14652aG)) {
                            c23168l.m79122x(jSONObject.optInt(C4813k.f14652aG, 0));
                        }
                        if (jSONObject.has("shake_multi_angle")) {
                            c23168l.m79071e(jSONObject.optString("shake_multi_angle", "35"));
                        }
                        if (jSONObject.has("shake_win_val")) {
                            c23168l.m79116u(jSONObject.optInt("shake_win_val", 5000));
                        }
                        if (jSONObject.has("tb_chk_sw")) {
                            c23168l.m79094l(jSONObject.optBoolean("tb_chk_sw", false));
                        }
                        if (jSONObject.has("expose_adv_sw")) {
                            c23168l.m79068d(jSONObject.optBoolean("expose_adv_sw", false));
                        }
                        if (jSONObject.has("expose_adv_inr")) {
                            c23168l.m79084i(jSONObject.optInt("expose_adv_inr", 100));
                        }
                        if (jSONObject.has("expose_adv_max")) {
                            c23168l.m79087j(jSONObject.optInt("expose_adv_max", -1));
                        }
                        if (jSONObject.has("expose_adv_per")) {
                            c23168l.m79090k(jSONObject.optInt("expose_adv_per", 50));
                        }
                        if (jSONObject.has("dp_fail_opt")) {
                            c23168l.m79081h(jSONObject.optInt("dp_fail_opt", 0));
                        }
                        if (jSONObject.has("slide_angle")) {
                            c23168l.m79026B(jSONObject.optInt("slide_angle", 5));
                        }
                        if (jSONObject.has("one_key_down")) {
                            c23168l.m79085i(jSONObject.optBoolean("one_key_down", true));
                        }
                        if (jSONObject.has("window_popup_type")) {
                            c23168l.m79105p(jSONObject.optInt("window_popup_type", 1));
                        }
                        if (jSONObject.has("default_tri_val")) {
                            c23168l.m79049a(jSONObject.optDouble("default_tri_val", 5.0d));
                        }
                        if (jSONObject.has("reward_type")) {
                            c23168l.m79112s(jSONObject.optInt("reward_type", 0));
                        }
                        if (jSONObject.has("reward_duration")) {
                            c23168l.m79108q(jSONObject.optInt("reward_duration", -999));
                        }
                        if (jSONObject.has("reward_description")) {
                            c23168l.m79075f(jSONObject.optString("reward_description", ""));
                        }
                        if (jSONObject.has("check_expired")) {
                            c23168l.m79057b(jSONObject.optBoolean("check_expired", false));
                        }
                        if (jSONObject.has("dp_detect_type")) {
                            c23168l.m79078g(jSONObject.optInt("dp_detect_type", 0));
                        }
                        if (jSONObject.has("native_shk_val")) {
                            c23168l.m79102o(jSONObject.optInt("native_shk_val", 0));
                        }
                        if (jSONObject.has("video_render_type")) {
                            c23168l.m79028C(jSONObject.optInt("video_render_type", 0));
                        }
                        if (jSONObject.has("reward_play_per")) {
                            c23168l.m79109r(jSONObject.optInt("reward_play_per", 90));
                        }
                        if (jSONObject.has("skip_time")) {
                            c23168l.m79024A(jSONObject.optInt("skip_time", 5));
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
        }
        return c23168l;
    }

    /* JADX INFO: renamed from: b */
    public AdError m78716b(String str) {
        if (this.f71549c == null) {
            return C23353a.m80320h(4, "Activity/Context为空");
        }
        if (C23158b.f71784c) {
            return C23353a.m80320h(11, "系统版本过低，无法返回广告");
        }
        if (C23158b.f71783b) {
            return C23353a.m80320h(8, "SDK未初始化");
        }
        if (C23158b.f71788g == 2) {
            return C23353a.m80320h(9, "SDK功能已经关闭");
        }
        if (TextUtils.isEmpty(C23158b.f71792k)) {
            return C23353a.m80320h(1, "APP_ID为空");
        }
        if (TextUtils.isEmpty(str)) {
            return C23353a.m80320h(2, "POS_ID为空");
        }
        if (mo78712a(this.f71549c)) {
            return C23353a.m80320h(7, "超过请求频次，请勿频繁调用");
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public List<C23157a> m78717b(C23245e c23245e) {
        C23241a[] c23241aArr = c23245e.ubixAds;
        if (c23241aArr == null) {
            return null;
        }
        if (c23241aArr.length > 0) {
            m78739e(c23245e);
            return this.f71551e;
        }
        ArrayList arrayList = new ArrayList();
        C23157a c23157a = new C23157a();
        c23157a.f71776q = true;
        c23157a.f71775p = c23245e.ubixStatusCode;
        arrayList.add(c23157a);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public void m78718b(Context context, C23157a c23157a, int i2) {
        m78719b(context, c23157a, i2, null);
    }

    /* JADX INFO: renamed from: b */
    public void m78719b(Context context, C23157a c23157a, int i2, t tVar) {
        try {
            m78694a(context, c23157a.f71760a.ubixCreative.ubixPackageTagId, true, (C23313d.e) null, (C23313d.d) new b(i2, context, c23157a, tVar), (C23313d.c) new c(i2, context, c23157a, tVar));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m78720b(AbstractC23137b abstractC23137b, C23168l c23168l) {
        double dM79035J;
        int iM79101o = c23168l.m79101o();
        if (this.f71555i == 2) {
            iM79101o = c23168l.m79111s();
        }
        int i2 = iM79101o;
        if ((i2 & 6) == 6) {
            dM79035J = (c23168l.m79025B() * 1000000.0d) + (c23168l.m79035J() * 100.0d);
        } else if ((i2 & 32) == 32 || (i2 & 16) == 16 || (i2 & 68) == 68 || (i2 & MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA) == 132) {
            dM79035J = c23168l.m79035J();
        } else if ((i2 & 2) == 2) {
            dM79035J = c23168l.m79025B();
        } else if ((i2 & 4) != 4) {
            dM79035J = (i2 & 8) == 8 ? c23168l.m79089k() : 0.0d;
        }
        double d2 = dM79035J;
        int iM79030E = c23168l.m79030E();
        abstractC23137b.mo78796a(i2, iM79030E, d2, c23168l.m79034I(), iM79030E == 1 ? c23168l.m79110r() : new int[]{c23168l.m79125z()}, c23168l.m79027C(), c23168l.m79098n(), c23168l.m79095m(), c23168l.m79023A(), c23168l.m79048W());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
    /* JADX INFO: renamed from: b */
    public void mo78721b(C23237d c23237d) {
        Message message = new Message();
        message.what = 6;
        try {
            if (c23237d == null) {
                message.obj = C23353a.m80321i(2, "请求参数异常，请检查传入的广告参数是否正确");
            } else if (c23237d.f72542c >= 400) {
                message.obj = C23353a.m80321i(4, "响应异常，请根据返回码检查问题" + c23237d.f72542c);
            } else {
                Exception exc = c23237d.f72544e;
                if (exc != null) {
                    message.obj = C23353a.m80321i(1, exc.toString());
                } else {
                    InputStream inputStream = c23237d.f72541b;
                    if (inputStream != null) {
                        message.obj = C23353a.m80321i(1, AbstractC23234a.m79612a(inputStream));
                    } else {
                        message.obj = C23353a.m80321i(5, "响应异常，请根据返回码检查问题" + c23237d.f72542c);
                    }
                }
            }
            this.f71552f.sendMessage(message);
        } catch (Exception e2) {
            message.obj = C23353a.m80321i(1, e2.toString());
            this.f71552f.sendMessage(message);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m78722b(C23241a c23241a, HashMap<String, String> map) {
        m78707a(c23241a, map, 5200);
        m78707a(c23241a, map, 5100);
    }

    /* JADX INFO: renamed from: b */
    public void mo78723b(AdError adError) {
        C23215f.m79515a(this.f71549c).mo79507e(this.f71565s, Integer.parseInt(((C23353a) adError).m80322a()), adError.getErrorMessage());
    }

    /* JADX INFO: renamed from: b */
    public void m78724b(String str, Object obj) {
        String str2;
        if (obj != null) {
            if (TextUtils.isEmpty(obj + "")) {
                return;
            }
            String str3 = (String) m78743g().get(str);
            if (TextUtils.isEmpty(str3)) {
                str2 = obj + "";
            } else {
                str2 = str3 + SymbolExpUtil.SYMBOL_COMMA + obj;
            }
            mo78710a(str, str2);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m78725b(C23157a c23157a) {
        SoftReference<AbstractViewOnClickListenerC23267f> softReference;
        SoftReference<AbstractViewOnClickListenerC23267f> softReference2;
        Context context = this.f71549c;
        boolean zM79295a = C23187f.m79295a(context, context.getPackageName());
        C23168l c23168lM78715b = m78715b(c23157a.f71760a);
        if (c23168lM78715b == null) {
            return true;
        }
        int iM79073f = c23168lM78715b.m79073f();
        if (iM79073f != 0) {
            if (iM79073f != 2 || (softReference2 = this.f71564r) == null || softReference2.get() == null) {
                return true;
            }
        } else if (!zM79295a || (softReference = this.f71564r) == null || softReference.get() == null) {
            return true;
        }
        this.f71564r.get().m79834a();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public boolean mo78726b(C23157a c23157a, HashMap<String, String> map) {
        this.f71553g = true;
        if (map.containsKey("__MULTI_CLICK_KEY__")) {
            m78751n();
        } else {
            m78752o();
        }
        return true;
    }

    @Deprecated
    /* JADX INFO: renamed from: c */
    public void m78727c(C23157a c23157a) {
        try {
            if (C23158b.f71796o) {
                return;
            }
            C23226a.m79583a(this.f71549c).m79587a(c23157a.f71762c);
        } catch (Exception unused) {
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void mo78709a(C23245e c23245e) {
        Message message = new Message();
        try {
            List<C23157a> listM78733d = m78733d(c23245e);
            this.f71551e = listM78733d;
            if (listM78733d == null) {
                AdError adErrorM80321i = C23353a.m80321i(7, "Ads解析异常");
                message.what = 6;
                message.obj = adErrorM80321i;
            } else {
                m78680h(listM78733d.get(0));
                message.what = 5;
                message.obj = this.f71551e;
            }
            this.f71552f.sendMessage(message);
        } catch (C23354b e2) {
            message.what = 6;
            message.obj = e2.m80323a();
            this.f71552f.sendMessage(message);
        }
    }

    /* JADX INFO: renamed from: c */
    public void mo78729c(AdError adError) {
        C23215f.m79515a(this.f71549c).mo79505d(this.f71565s, Integer.parseInt(((C23353a) adError).m80322a()), adError.getErrorMessage());
    }

    /* JADX INFO: renamed from: c */
    public boolean mo78730c(C23157a c23157a, HashMap<String, String> map) {
        try {
            int iMo79268b = C23183b.m79260b().mo79268b(c23157a.f71773n);
            m78725b(c23157a);
            if (iMo79268b == 47) {
                this.f71563q = null;
            }
            if (iMo79268b == 44) {
                C23183b.m79260b().mo79264a(this.f71549c, c23157a.f71773n);
                ((ViewOnClickListenerC23265d) this.f71564r.get()).setText("下载继续");
                return false;
            }
            if (iMo79268b == 45) {
                C23183b.m79260b().mo79269b(this.f71549c, c23157a.f71773n);
                return false;
            }
            if (this.f71563q != null) {
                return true;
            }
            C23184c c23184cM79271a = C23184c.m79271a();
            s sVarM78685a = m78685a(map, this.f71551e.indexOf(c23157a), (InterfaceC23186e) null);
            this.f71563q = sVarM78685a;
            c23184cM79271a.m79275a(sVarM78685a);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m78731c(C23241a c23241a) {
        try {
            int i2 = c23241a.ubixCreative.ubixTemplateId;
            if (i2 == 1002 || i2 == 1005 || i2 == 4004 || i2 == 9001 || i2 == 9002) {
                return true;
            }
            switch (i2) {
                case GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE /* 2011 */:
                case GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP /* 2012 */:
                case GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE /* 2013 */:
                case 2014:
                    return true;
                default:
                    switch (i2) {
                        case 6012:
                        case 6013:
                        case 6014:
                            return true;
                        default:
                            return false;
                    }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m78732c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals("14101127") || str.equals("14101120") || str.equals("14101101");
    }

    /* JADX INFO: renamed from: d */
    public List<C23157a> m78733d(C23245e c23245e) throws C23354b {
        List<C23157a> listM78717b = m78717b(c23245e);
        if (listM78717b == null) {
            return null;
        }
        for (C23157a c23157a : new ArrayList(listM78717b)) {
            if (c23157a.f71776q) {
                listM78717b.remove(c23157a);
                if (listM78717b.isEmpty()) {
                    throw new C23354b(C23353a.m80321i(5, c23157a.f71775p + ""));
                }
            } else if (!mo78744g(c23157a)) {
                listM78717b.remove(c23157a);
                if (listM78717b.isEmpty()) {
                    throw new C23354b(C23353a.m80321i(9, "广告模板Id异常,或资源与模板不匹配"));
                }
            } else if (m78678f(c23157a)) {
                continue;
            } else {
                listM78717b.remove(c23157a);
                if (listM78717b.isEmpty()) {
                    throw new C23354b(C23353a.m80321i(11, "合规信息缺失"));
                }
            }
        }
        if (listM78717b.isEmpty()) {
            return null;
        }
        return listM78717b;
    }

    /* JADX INFO: renamed from: d */
    public void mo78734d() {
    }

    /* JADX INFO: renamed from: d */
    public void m78735d(C23157a c23157a) {
        HashMap<String, String> map = new HashMap<>();
        if (c23157a.f71772m) {
            map.put("__AUCTION_PRICE__", c23157a.f71771l);
        }
        m78707a(c23157a.f71760a, map, 101);
    }

    /* JADX INFO: renamed from: d */
    public void m78736d(AdError adError) {
        this.f71562p = true;
        C23215f.m79515a(this.f71549c).mo79500b(this.f71565s, Integer.parseInt(((C23353a) adError).m80322a()), adError.getErrorMessage());
    }

    /* JADX INFO: renamed from: d */
    public void m78737d(String str) {
        String strM79837b;
        Message message = new Message();
        message.what = 11;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("message");
            String strOptString2 = jSONObject.optString("auction_price");
            strM79837b = "";
            try {
                strM79837b = TextUtils.isEmpty(strOptString2) ? "" : C23268a.m79837b(strOptString2.getBytes(Charset.forName("UTF-8")));
                C23329t.m80213a(f71548b, "price=" + strOptString2 + ";encrypt=" + strM79837b);
            } catch (Exception unused) {
            }
            this.f71551e = new ArrayList();
            C23157a c23157aM78686a = m78686a(C23241a.parseFrom(Base64.decode(strOptString, 8)), this.f71557k, strM79837b);
            c23157aM78686a.f71772m = true;
            this.f71551e.add(c23157aM78686a);
            if (mo78744g(c23157aM78686a)) {
                m78680h(c23157aM78686a);
                message.what = 10;
                message.obj = this.f71551e;
            } else {
                message.obj = C23353a.m80321i(9, "广告模板Id异常,或资源与模板不匹配");
            }
            this.f71552f.sendMessage(message);
        } catch (Exception e2) {
            message.obj = C23353a.m80320h(10, "广告解析异常");
            this.f71552f.sendMessage(message);
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: e */
    public long m78738e(C23157a c23157a) {
        long j2 = 0;
        try {
            if (!c23157a.f71772m) {
                return c23157a.f71760a.ubixBidPrice;
            }
            if (!TextUtils.isEmpty(c23157a.f71771l)) {
                try {
                    j2 = Long.parseLong(C23268a.m79836a(Base64.decode(c23157a.f71771l, 8)));
                    return j2;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return 0L;
        } catch (Exception unused) {
            return j2;
        }
    }

    /* JADX INFO: renamed from: e */
    public List<C23157a> m78739e(C23245e c23245e) {
        this.f71551e = new ArrayList();
        for (C23241a c23241a : c23245e.ubixAds) {
            this.f71551e.add(m78686a(c23241a, c23245e.ubixRequestId, "__AUCTION_PRICE__"));
        }
        return this.f71551e;
    }

    /* JADX INFO: renamed from: e */
    public void mo78740e() {
    }

    /* JADX INFO: renamed from: e */
    public void m78741e(String str) {
        try {
            AbstractC23206e.m79414b().mo79400a(str, (AbstractC23206e.b) null);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m78742f() {
        if (System.currentTimeMillis() - this.f71556j < 1000) {
            return true;
        }
        this.f71556j = System.currentTimeMillis();
        return false;
    }

    /* JADX INFO: renamed from: g */
    public HashMap<String, Object> m78743g() {
        return this.f71565s;
    }

    /* JADX INFO: renamed from: g */
    public abstract boolean mo78744g(C23157a c23157a);

    /* JADX INFO: renamed from: j */
    public void m78745j() {
        try {
            Context contextM80008e = C23312c.m80008e();
            if (contextM80008e == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setComponent(new ComponentName(contextM80008e.getPackageName(), "com.ubix.ssp.open.comm.AdActivity"));
            intent.putExtra("dance", true);
            contextM80008e.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    public String m78746k(int i2) {
        this.f71555i = i2;
        this.f71558l = SystemClock.elapsedRealtime();
        mo78710a("EVENT_AD_TYPE", Integer.valueOf(i2));
        Context context = this.f71549c;
        if (context != null) {
            C23215f.m79515a(context).mo79494a(m78743g());
        }
        AdError adErrorM78716b = m78716b(this.f71550d);
        if (adErrorM78716b != null) {
            C23329t.m80219c(f71548b, "loadAd failed, errorCode:" + adErrorM78716b.getErrorCode() + ", errorMsg:" + adErrorM78716b.getErrorMessage());
            Context context2 = this.f71549c;
            if (context2 != null) {
                C23215f.m79515a(context2).mo79503c(m78743g(), Integer.parseInt(((C23353a) adErrorM78716b).m80322a()), adErrorM78716b.getErrorMessage());
            }
            return null;
        }
        C23244d c23244dM78687a = m78687a(this.f71549c, this.f71550d, i2);
        if (c23244dM78687a != null) {
            try {
                String str = new String(Base64.encode(AbstractC23259f.toByteArray(c23244dM78687a), 10));
                Context context3 = this.f71549c;
                if (context3 != null) {
                    C23215f.m79515a(context3).mo79510h(m78743g());
                }
                return str;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (this.f71549c != null) {
            AdError adErrorM80320h = C23353a.m80320h(12, "请求参数异常，请检查传入的广告参数是否正确");
            C23215f.m79515a(this.f71549c).mo79503c(m78743g(), Integer.parseInt(((C23353a) adErrorM80320h).m80322a()), adErrorM80320h.getErrorMessage());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public void m78747k() {
        this.f71562p = true;
    }

    /* JADX INFO: renamed from: l */
    public void m78748l() {
    }

    /* JADX INFO: renamed from: l */
    public void mo78749l(int i2) {
        this.f71555i = i2;
        this.f71558l = SystemClock.elapsedRealtime();
        this.f71562p = false;
        C23240g.m79644b();
        C23240g.f72548a.execute(new h(i2));
    }

    /* JADX INFO: renamed from: m */
    public void m78750m() {
        this.f71562p = true;
    }

    /* JADX INFO: renamed from: n */
    public void m78751n() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f71560n;
        if (jElapsedRealtime <= 0) {
            jElapsedRealtime = 0;
        }
        mo78710a("EVENT_DURATION", Long.valueOf(jElapsedRealtime));
        C23215f.m79515a(this.f71549c).mo79499b(this.f71565s);
    }

    /* JADX INFO: renamed from: o */
    public void m78752o() {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f71560n;
        if (jElapsedRealtime <= 0) {
            jElapsedRealtime = 0;
        }
        mo78710a("EVENT_DURATION", Long.valueOf(jElapsedRealtime));
        C23215f.m79515a(this.f71549c).mo79504d(this.f71565s);
    }

    /* JADX INFO: renamed from: p */
    public void m78753p() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f71559m = jElapsedRealtime;
        long j2 = jElapsedRealtime - this.f71558l;
        if (j2 <= 0) {
            j2 = 0;
        }
        mo78710a("EVENT_DURATION", Long.valueOf(j2));
        C23215f.m79515a(this.f71549c).mo79513k(this.f71565s);
    }

    /* JADX INFO: renamed from: q */
    public void mo78754q() {
        C23215f.m79515a(this.f71549c).mo79508f(this.f71565s);
    }

    /* JADX INFO: renamed from: r */
    public void mo78755r() {
        C23215f.m79515a(this.f71549c).mo79514l(this.f71565s);
    }

    /* JADX INFO: renamed from: s */
    public void mo78756s() {
        C23215f.m79515a(this.f71549c).mo79509g(this.f71565s);
    }

    /* JADX INFO: renamed from: t */
    public void m78757t() {
        this.f71560n = SystemClock.elapsedRealtime();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f71559m;
        if (jElapsedRealtime <= 0) {
            jElapsedRealtime = 0;
        }
        mo78710a("EVENT_DURATION", Long.valueOf(jElapsedRealtime));
        C23215f.m79515a(this.f71549c).mo79511i(this.f71565s);
    }
}

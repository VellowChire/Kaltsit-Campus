package com.beizi.fusion;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.beizi.fusion.AbstractC6776y1;
import com.beizi.fusion.C6557rn;
import com.beizi.fusion.InterfaceC6497pi;
import com.beizi.p235ad.internal.activity.BeiZiDownloadDialogActivity;
import com.beizi.p235ad.lance.ApkBean;
import com.beizi.p235ad.p236v2.activity.BeiZiLandingPageActivity;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.d4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6132d4 implements InterfaceC6497pi {

    /* JADX INFO: renamed from: A0 */
    public static C6132d4 f23407A0;

    /* JADX INFO: renamed from: A */
    private boolean f23408A;

    /* JADX INFO: renamed from: B */
    private C6189f5 f23409B;

    /* JADX INFO: renamed from: C */
    private View f23410C;

    /* JADX INFO: renamed from: D */
    private List f23411D;

    /* JADX INFO: renamed from: E */
    private InterfaceC6397mi f23412E;

    /* JADX INFO: renamed from: F */
    private View.OnClickListener f23413F;

    /* JADX INFO: renamed from: H */
    private long f23415H;

    /* JADX INFO: renamed from: I */
    private float f23416I;

    /* JADX INFO: renamed from: J */
    private float f23417J;

    /* JADX INFO: renamed from: K */
    private float f23418K;

    /* JADX INFO: renamed from: L */
    private float f23419L;

    /* JADX INFO: renamed from: M */
    private int f23420M;

    /* JADX INFO: renamed from: N */
    private String f23421N;

    /* JADX INFO: renamed from: O */
    private String f23422O;

    /* JADX INFO: renamed from: P */
    private String f23423P;

    /* JADX INFO: renamed from: Q */
    private String f23424Q;

    /* JADX INFO: renamed from: R */
    private String f23425R;

    /* JADX INFO: renamed from: S */
    private String f23426S;

    /* JADX INFO: renamed from: T */
    private String f23427T;

    /* JADX INFO: renamed from: U */
    private String f23428U;

    /* JADX INFO: renamed from: V */
    private String f23429V;

    /* JADX INFO: renamed from: W */
    private String f23430W;

    /* JADX INFO: renamed from: X */
    private String f23431X;

    /* JADX INFO: renamed from: Y */
    private AbstractC6776y1.b.C25948b f23432Y;

    /* JADX INFO: renamed from: Z */
    private AbstractC6776y1.b.a f23433Z;

    /* JADX INFO: renamed from: a */
    private InterfaceC6497pi.a f23434a;

    /* JADX INFO: renamed from: a0 */
    private boolean f23435a0;

    /* JADX INFO: renamed from: b */
    private String f23436b;

    /* JADX INFO: renamed from: b0 */
    private boolean f23437b0;

    /* JADX INFO: renamed from: c */
    private String f23438c;

    /* JADX INFO: renamed from: d */
    private String f23440d;

    /* JADX INFO: renamed from: d0 */
    private int f23441d0;

    /* JADX INFO: renamed from: f */
    private String f23444f;

    /* JADX INFO: renamed from: g */
    private String f23446g;

    /* JADX INFO: renamed from: h */
    private String f23448h;

    /* JADX INFO: renamed from: i */
    private AbstractC6776y1.b f23450i;

    /* JADX INFO: renamed from: i0 */
    private C6524qh f23451i0;

    /* JADX INFO: renamed from: j */
    private String f23452j;

    /* JADX INFO: renamed from: j0 */
    private int f23453j0;

    /* JADX INFO: renamed from: k */
    private double f23454k;

    /* JADX INFO: renamed from: k0 */
    private String f23455k0;

    /* JADX INFO: renamed from: l */
    private String f23456l;

    /* JADX INFO: renamed from: l0 */
    private String f23457l0;

    /* JADX INFO: renamed from: m */
    private String f23458m;

    /* JADX INFO: renamed from: m0 */
    private String f23459m0;

    /* JADX INFO: renamed from: n */
    private String f23460n;

    /* JADX INFO: renamed from: n0 */
    private C6442nj f23461n0;

    /* JADX INFO: renamed from: o */
    private HashMap f23462o;

    /* JADX INFO: renamed from: o0 */
    private boolean f23463o0;

    /* JADX INFO: renamed from: p0 */
    private List f23465p0;

    /* JADX INFO: renamed from: q0 */
    private C6320jp f23467q0;

    /* JADX INFO: renamed from: r0 */
    private boolean f23469r0;

    /* JADX INFO: renamed from: s0 */
    private String f23471s0;

    /* JADX INFO: renamed from: t0 */
    private String f23473t0;

    /* JADX INFO: renamed from: u0 */
    private boolean f23475u0;

    /* JADX INFO: renamed from: v0 */
    private int f23477v0;

    /* JADX INFO: renamed from: w0 */
    private int f23479w0;

    /* JADX INFO: renamed from: x */
    private C6557rn.e f23480x;

    /* JADX INFO: renamed from: x0 */
    private C6767xk f23481x0;

    /* JADX INFO: renamed from: y */
    private C6557rn.e f23482y;

    /* JADX INFO: renamed from: y0 */
    private int f23483y0;

    /* JADX INFO: renamed from: z */
    private String f23484z;

    /* JADX INFO: renamed from: z0 */
    private C6217g5 f23485z0;

    /* JADX INFO: renamed from: e */
    private ArrayList f23442e = new ArrayList();

    /* JADX INFO: renamed from: p */
    private boolean f23464p = false;

    /* JADX INFO: renamed from: q */
    private boolean f23466q = false;

    /* JADX INFO: renamed from: r */
    private boolean f23468r = false;

    /* JADX INFO: renamed from: s */
    private ArrayList f23470s = new ArrayList();

    /* JADX INFO: renamed from: t */
    private ArrayList f23472t = new ArrayList();

    /* JADX INFO: renamed from: u */
    private ArrayList f23474u = new ArrayList();

    /* JADX INFO: renamed from: v */
    private ArrayList f23476v = new ArrayList();

    /* JADX INFO: renamed from: w */
    private ArrayList f23478w = new ArrayList();

    /* JADX INFO: renamed from: G */
    private String f23414G = "";

    /* JADX INFO: renamed from: c0 */
    private int f23439c0 = 0;

    /* JADX INFO: renamed from: e0 */
    private boolean f23443e0 = true;

    /* JADX INFO: renamed from: f0 */
    private boolean f23445f0 = false;

    /* JADX INFO: renamed from: g0 */
    private long f23447g0 = System.currentTimeMillis();

    /* JADX INFO: renamed from: h0 */
    private boolean f23449h0 = true;

    /* JADX INFO: renamed from: com.beizi.fusion.d4$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6096bo {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f23486a;

        public a(View view) {
            this.f23486a = view;
        }

        @Override // com.beizi.fusion.InterfaceC6096bo
        /* JADX INFO: renamed from: a */
        public void mo20271a() {
            if (C6132d4.this.f23476v == null || C6132d4.this.f23476v.size() == 0) {
                return;
            }
            ArrayList arrayList = C6132d4.this.f23476v;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                new AsyncTaskC6124co(C6132d4.this.m20577a((String) obj, this.f23486a)).m20501b();
            }
            C6132d4.this.f23476v = null;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d4$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements GestureDetector.OnGestureListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f23488a;

        public b(View view) {
            this.f23488a = view;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            C6132d4.this.f23415H = System.currentTimeMillis();
            if (motionEvent == null) {
                return false;
            }
            C6132d4.this.f23416I = motionEvent.getX();
            C6132d4.this.f23417J = motionEvent.getY();
            C6132d4.this.f23418K = motionEvent.getRawX();
            C6132d4.this.f23419L = motionEvent.getRawY();
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (C6132d4.this.f23478w != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                ArrayList arrayList = C6132d4.this.f23478w;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String strM24539a = AbstractC6587sp.m24539a((String) obj, x + "", y + "", rawX + "", rawY + "", String.valueOf(C6132d4.this.f23415H), String.valueOf(System.currentTimeMillis()), "", 0, C6132d4.this.f23483y0);
                    if (!TextUtils.isEmpty(C6132d4.this.f23414G)) {
                        strM24539a = strM24539a.replace("__REQUESTUUID__", C6132d4.this.f23414G);
                    }
                    if (C6132d4.this.f23408A) {
                        strM24539a = strM24539a.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24527a(this.f23488a, strM24539a)).execute(new Void[0]);
                }
            }
            C6132d4.this.f23478w = null;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d4$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ GestureDetector f23490a;

        public c(GestureDetector gestureDetector) {
            this.f23490a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return this.f23490a.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d4$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements GestureDetector.OnGestureListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f23492a;

        public d(View view) {
            this.f23492a = view;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            C6132d4.this.f23415H = System.currentTimeMillis();
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (C6132d4.this.f23478w != null) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                ArrayList arrayList = C6132d4.this.f23478w;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    String strM24539a = AbstractC6587sp.m24539a((String) obj, x + "", y + "", rawX + "", rawY + "", String.valueOf(C6132d4.this.f23415H), String.valueOf(System.currentTimeMillis()), "", 0, C6132d4.this.f23483y0);
                    if (!TextUtils.isEmpty(C6132d4.this.f23414G)) {
                        strM24539a = strM24539a.replace("__REQUESTUUID__", C6132d4.this.f23414G);
                    }
                    if (C6132d4.this.f23408A) {
                        strM24539a = strM24539a.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24527a(this.f23492a, strM24539a)).execute(new Void[0]);
                }
            }
            C6132d4.this.f23478w = null;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d4$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ GestureDetector f23494a;

        public e(GestureDetector gestureDetector) {
            this.f23494a = gestureDetector;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return this.f23494a.onTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d4$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                if (C6132d4.this.f23478w != null) {
                    ArrayList arrayList = C6132d4.this.f23478w;
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        String strM24539a = AbstractC6587sp.m24539a((String) obj, C6132d4.this.f23416I + "", C6132d4.this.f23417J + "", C6132d4.this.f23418K + "", C6132d4.this.f23419L + "", String.valueOf(C6132d4.this.f23415H), String.valueOf(System.currentTimeMillis()), "", 0, C6132d4.this.f23483y0);
                        if (!TextUtils.isEmpty(C6132d4.this.f23414G)) {
                            strM24539a = strM24539a.replace("__REQUESTUUID__", C6132d4.this.f23414G);
                        }
                        if (C6132d4.this.f23408A) {
                            strM24539a = strM24539a.replace(AbstractC6771xo.f27601b, "1");
                        }
                        new AsyncTaskC6273i5(AbstractC6586so.m24527a(view, strM24539a)).execute(new Void[0]);
                    }
                }
                Context context = view.getContext();
                View rootView = view.getRootView();
                if (rootView != null) {
                    context = rootView.getContext();
                }
                C6132d4.this.f23439c0 = 0;
                C6132d4 c6132d4 = C6132d4.this;
                c6132d4.m20548a(c6132d4.f23448h, C6132d4.this.f23446g, context);
                if (C6132d4.this.f23412E != null) {
                    C6132d4.this.f23412E.mo21434a();
                }
                C6132d4.this.f23478w = null;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d4$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements InterfaceC6380m1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f23497a;

        public g(Context context) {
            this.f23497a = context;
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: a */
        public void mo18988a() {
            try {
                if (C6132d4.this.f23432Y != null) {
                    List listM25881k = C6132d4.this.f23432Y.m25881k();
                    C6132d4.this.f23432Y.m25888q(null);
                    AbstractC6177em.m21088a(listM25881k);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: b */
        public void mo18989b() {
            try {
                if (C6132d4.this.f23449h0 && System.currentTimeMillis() - C6132d4.this.f23447g0 <= 2000) {
                    if (C6132d4.this.f23432Y != null) {
                        List listM25879j = C6132d4.this.f23432Y.m25879j();
                        C6132d4.this.f23432Y.m25887p(null);
                        AbstractC6177em.m21088a(listM25879j);
                    }
                    C6132d4 c6132d4 = C6132d4.this;
                    c6132d4.m20547a(c6132d4.f23446g, this.f23497a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.d4$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h implements InterfaceC6380m1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f23499a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f23500b;

        public h(int i, Context context) {
            this.f23499a = i;
            this.f23500b = context;
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: a */
        public void mo18988a() {
        }

        @Override // com.beizi.fusion.InterfaceC6380m1
        /* JADX INFO: renamed from: b */
        public void mo18989b() {
            try {
                if (this.f23499a == 0) {
                    C6132d4.this.f23449h0 = true;
                    C6132d4.this.m20552b(this.f23500b);
                }
            } catch (Exception unused) {
                C6132d4.this.f23449h0 = false;
                if (C6132d4.this.f23432Y != null) {
                    List listM25865c = C6132d4.this.f23432Y.m25865c();
                    C6132d4.this.f23432Y.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                C6132d4 c6132d4 = C6132d4.this;
                c6132d4.m20540a(this.f23500b, c6132d4.f23446g);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private void m20532B() {
        this.f23413F = new f();
    }

    /* JADX INFO: renamed from: w */
    private boolean m20572w() {
        C6551rh c6551rhM21448e;
        try {
            C6217g5 c6217g5 = this.f23485z0;
            if (c6217g5 == null || (c6551rhM21448e = c6217g5.m21448e()) == null) {
                return false;
            }
            int iM24183e = c6551rhM21448e.m24183e();
            return iM24183e == 1 || iM24183e == 2;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: x */
    private boolean m20573x() {
        int i = this.f23420M;
        return i == 2 ? !TextUtils.isEmpty(this.f23424Q) && this.f23424Q.startsWith("http") : i == 5 && !TextUtils.isEmpty(this.f23424Q);
    }

    /* JADX INFO: renamed from: y */
    private boolean m20574y() {
        if (TextUtils.isEmpty(this.f23421N) || TextUtils.isEmpty(this.f23426S) || TextUtils.isEmpty(this.f23425R) || TextUtils.isEmpty(this.f23429V) || TextUtils.isEmpty(this.f23431X)) {
            return false;
        }
        if (TextUtils.isEmpty(this.f23428U) && TextUtils.isEmpty(this.f23427T)) {
            return false;
        }
        int i = this.f23420M;
        return i == 2 || i == 5;
    }

    /* JADX INFO: renamed from: A */
    public boolean m20575A() {
        return this.f23469r0;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    public void destroy() {
        C6189f5 c6189f5 = this.f23409B;
        if (c6189f5 != null) {
            c6189f5.m21174a();
        }
        this.f23464p = true;
        this.f23410C = null;
        this.f23411D = null;
        this.f23412E = null;
        m20622r();
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    public String getAppName() {
        return this.f23459m0;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    public String getIconUrl() {
        return this.f23444f;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    public String getImageUrl() {
        return this.f23440d;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: q */
    public String mo20621q() {
        return this.f23471s0;
    }

    /* JADX INFO: renamed from: r */
    public void m20622r() {
        f23407A0 = null;
    }

    /* JADX INFO: renamed from: s */
    public List m20623s() {
        return this.f23465p0;
    }

    /* JADX INFO: renamed from: t */
    public int m20624t() {
        return this.f23439c0;
    }

    /* JADX INFO: renamed from: u */
    public C6442nj m20625u() {
        return this.f23461n0;
    }

    /* JADX INFO: renamed from: v */
    public C6320jp m20626v() {
        return this.f23467q0;
    }

    /* JADX INFO: renamed from: z */
    public boolean m20627z() {
        return this.f23463o0;
    }

    /* JADX INFO: renamed from: e */
    public void m20608e(String str) {
        this.f23414G = str;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: f */
    public boolean mo20610f() {
        return this.f23464p;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: g */
    public String mo20611g() {
        return this.f23473t0;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: h */
    public boolean mo20612h() {
        return this.f23475u0;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: i */
    public String mo20613i() {
        return TextUtils.isEmpty(this.f23455k0) ? "0" : this.f23455k0;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: j */
    public ArrayList mo20614j() {
        return this.f23470s;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: k */
    public String mo20615k() {
        return this.f23452j;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: l */
    public ArrayList mo20616l() {
        return this.f23474u;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: m */
    public int mo20617m() {
        return this.f23477v0;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: n */
    public C6557rn.e mo20618n() {
        return this.f23482y;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: o */
    public int mo20619o() {
        return this.f23479w0;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: p */
    public ApkBean mo20620p() {
        int i = this.f23420M;
        if (i != 2 && i != 5) {
            return null;
        }
        ApkBean apkBean = new ApkBean();
        apkBean.setApkName(this.f23421N);
        apkBean.setAppVersion(this.f23425R);
        apkBean.setAppDeveloper(this.f23426S);
        apkBean.setAppPermissionsDesc(this.f23427T);
        apkBean.setAppPermissionsUrl(this.f23428U);
        apkBean.setAppPrivacyUrl(this.f23429V);
        apkBean.setAppintro(this.f23431X);
        apkBean.setPkgName(this.f23422O);
        return apkBean;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: c */
    public String mo20601c() {
        return this.f23446g;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: d */
    public String mo20604d() {
        return this.f23438c;
    }

    /* JADX INFO: renamed from: e */
    public void m20609e(boolean z) {
        this.f23408A = z;
    }

    /* JADX INFO: renamed from: b */
    public void m20597b(C6557rn.e eVar) {
        this.f23480x = eVar;
    }

    /* JADX INFO: renamed from: c */
    public void m20602c(String str) {
        this.f23446g = str;
    }

    /* JADX INFO: renamed from: d */
    public void m20605d(String str) {
        this.f23448h = str;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: e */
    public String mo20607e() {
        return this.f23457l0;
    }

    /* JADX INFO: renamed from: c */
    private void m20556c(Context context) {
        this.f23447g0 = System.currentTimeMillis();
        C6076b4.m20076j().m20082a(new g(context));
        if (m20543a(context)) {
            return;
        }
        m20552b(context);
    }

    /* JADX INFO: renamed from: d */
    private boolean m20559d(Context context) {
        AbstractC6776y1.b bVar = this.f23450i;
        if (bVar == null) {
            return false;
        }
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (bVar.m25842o() == 0) {
            return false;
        }
        String strM25848r = this.f23450i.m25848r();
        String strM25850s = this.f23450i.m25850s();
        String strM25846q = this.f23450i.m25846q();
        if (!TextUtils.isEmpty(strM25848r) && !TextUtils.isEmpty(strM25850s)) {
            return AbstractC6349kq.m22622a(context, strM25848r, strM25850s, strM25846q);
        }
        String strM25854w = this.f23450i.m25854w();
        if (!TextUtils.isEmpty(strM25854w)) {
            return AbstractC6349kq.m22621a(context, strM25854w);
        }
        return false;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: b */
    public String mo20595b() {
        return this.f23436b;
    }

    /* JADX INFO: renamed from: b */
    public void m20598b(String str) {
        this.f23476v.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m20552b(Context context) {
        if (context == null) {
            return;
        }
        Uri uri = Uri.parse(this.f23448h);
        if (uri.getScheme() != null && uri.getScheme().equals("bzopen") && !TextUtils.isEmpty(uri.getHost()) && uri.getPathSegments().size() > 0) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MAIN");
            intent.setFlags(268435456);
            intent.addCategory("android.intent.category.LAUNCHER");
            String queryParameter = uri.getQueryParameter("flags");
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    if (!queryParameter.startsWith("0x") && !queryParameter.startsWith("0X")) {
                        intent.setFlags(Integer.parseInt(queryParameter));
                    } else {
                        intent.setFlags(Integer.parseInt(queryParameter.substring(2), 16));
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            intent.setComponent(new ComponentName(uri.getHost(), uri.getPathSegments().get(0)));
            String queryParameter2 = uri.getQueryParameter("rect");
            if (!TextUtils.isEmpty(queryParameter2)) {
                try {
                    String[] strArrSplit = queryParameter2.split(SymbolExpUtil.SYMBOL_COLON);
                    if (strArrSplit.length == 4) {
                        Rect rect = new Rect();
                        rect.set(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                        intent.setSourceBounds(rect);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            context.startActivity(intent);
            return;
        }
        if (this.f23448h.startsWith("hwpps://landingpage")) {
            Intent intent2 = new Intent();
            intent2.setData(uri);
            intent2.addFlags(268435456);
            context.startActivity(intent2);
            return;
        }
        if (this.f23448h.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK)) {
            Intent uri2 = null;
            try {
                uri2 = Intent.parseUri(this.f23448h, 1);
                uri2.addFlags(268435456);
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            context.startActivity(uri2);
            return;
        }
        Intent intent3 = new Intent("android.intent.action.VIEW", uri);
        intent3.addFlags(805339136);
        context.startActivity(intent3);
    }

    /* JADX INFO: renamed from: a */
    public void m20584a(C6557rn.e eVar) {
        this.f23482y = eVar;
    }

    /* JADX INFO: renamed from: a */
    public static C6132d4 m20536a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        ArrayList arrayListM23987a = AbstractC6523qg.m23987a(AbstractC6523qg.m23989a(jSONObject, "ImpressionTrackers"));
        C6132d4 c6132d4 = new C6132d4();
        if (arrayListM23987a != null) {
            c6132d4.f23476v = arrayListM23987a;
        }
        c6132d4.f23436b = AbstractC6523qg.m23993e(jSONObject, "Headline");
        c6132d4.f23438c = AbstractC6523qg.m23993e(jSONObject, "Body");
        c6132d4.f23440d = AbstractC6523qg.m23993e(jSONObject, "Image");
        JSONArray jSONArrayM23989a = AbstractC6523qg.m23989a(jSONObject, "Images");
        JSONArray jSONArrayM23989a2 = AbstractC6523qg.m23989a(jSONObject, "Videos");
        JSONArray jSONArrayM23989a3 = AbstractC6523qg.m23989a(jSONObject, "Texts");
        if (jSONArrayM23989a != null) {
            for (int i = 0; i < jSONArrayM23989a.length(); i++) {
                c6132d4.f23470s.add((String) jSONArrayM23989a.get(i));
            }
        }
        if (jSONArrayM23989a2 != null) {
            for (int i2 = 0; i2 < jSONArrayM23989a2.length(); i2++) {
                c6132d4.f23472t.add((String) jSONArrayM23989a2.get(i2));
            }
        }
        if (jSONArrayM23989a3 != null) {
            for (int i3 = 0; i3 < jSONArrayM23989a3.length(); i3++) {
                c6132d4.f23474u.add((String) jSONArrayM23989a3.get(i3));
            }
        }
        if (jSONObject.has("AppIcon")) {
            c6132d4.f23434a = InterfaceC6497pi.a.APP_INSTALL;
            c6132d4.f23444f = AbstractC6523qg.m23993e(jSONObject, "AppIcon");
            c6132d4.f23452j = AbstractC6523qg.m23993e(jSONObject, "Action");
            c6132d4.f23454k = AbstractC6523qg.m23990b(jSONObject, "Star");
            c6132d4.f23456l = AbstractC6523qg.m23993e(jSONObject, "Store");
            c6132d4.f23458m = AbstractC6523qg.m23993e(jSONObject, "Price");
        } else {
            c6132d4.f23434a = InterfaceC6497pi.a.CONTENT;
            c6132d4.f23444f = AbstractC6523qg.m23993e(jSONObject, "Logo");
            c6132d4.f23452j = AbstractC6523qg.m23993e(jSONObject, "Action");
            c6132d4.f23460n = AbstractC6523qg.m23993e(jSONObject, "Advertiser");
        }
        ArrayList arrayListM23987a2 = AbstractC6523qg.m23987a(AbstractC6523qg.m23989a(jSONObject, "ClickTrackers"));
        if (arrayListM23987a2 != null) {
            c6132d4.f23478w = arrayListM23987a2;
        }
        c6132d4.f23462o = AbstractC6523qg.m23988a(AbstractC6523qg.m23992d(jSONObject, TypedValues.Custom.NAME));
        c6132d4.f23455k0 = AbstractC6523qg.m23993e(jSONObject, "taskAction");
        c6132d4.f23457l0 = AbstractC6523qg.m23993e(jSONObject, "packName");
        c6132d4.f23459m0 = AbstractC6523qg.m23993e(jSONObject, "appName");
        c6132d4.f23471s0 = AbstractC6523qg.m23993e(jSONObject, "videoUrl");
        c6132d4.f23473t0 = AbstractC6523qg.m23993e(jSONObject, "lauchImageUrl");
        c6132d4.f23477v0 = AbstractC6523qg.m23991c(jSONObject, "videoW");
        c6132d4.f23479w0 = AbstractC6523qg.m23991c(jSONObject, "videoH");
        return c6132d4;
    }

    /* JADX INFO: renamed from: d */
    public void m20606d(boolean z) {
        this.f23469r0 = z;
    }

    /* JADX INFO: renamed from: c */
    public void m20603c(boolean z) {
        this.f23463o0 = z;
    }

    /* JADX INFO: renamed from: c */
    public AbstractC6776y1.d m20600c(int i) {
        List list = this.f23465p0;
        if (list != null && !list.isEmpty()) {
            for (AbstractC6776y1.d dVar : this.f23465p0) {
                if (dVar.m25956y() == i) {
                    return dVar;
                }
            }
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: a */
    public boolean mo20593a(View view, InterfaceC6552ri interfaceC6552ri) {
        if (!this.f23464p && view != null) {
            C6189f5 c6189f5 = this.f23409B;
            if (c6189f5 != null) {
                this.f23410C = null;
                c6189f5.m21174a();
                this.f23409B = null;
            }
            this.f23409B = new C6189f5(view, interfaceC6552ri, new a(view));
            this.f23410C = view;
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private boolean m20553b(String str, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.setFlags(268435456);
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: b */
    public void mo20596b(int i) {
        this.f23453j0 = i;
    }

    /* JADX INFO: renamed from: b */
    public void m20599b(boolean z) {
        this.f23475u0 = z;
    }

    /* JADX INFO: renamed from: a */
    public String m20577a(String str, View view) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(this.f23484z)) {
            str = str.replace(AbstractC6771xo.f27600a, this.f23484z);
        }
        String strReplace = str;
        if (view != null) {
            if (!TextUtils.isEmpty(this.f23414G)) {
                strReplace = strReplace.replace("__REQUESTUUID__", this.f23414G);
            }
            if (this.f23408A) {
                strReplace = strReplace.replace(AbstractC6771xo.f27601b, "1");
            }
            return AbstractC6586so.m24526a(0, view, strReplace);
        }
        return AbstractC6587sp.m24538a(strReplace, "", "", "", "", "", "", "");
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: a */
    public C6557rn.e mo20576a() {
        return this.f23480x;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: a */
    public boolean mo20592a(View view, InterfaceC6397mi interfaceC6397mi) {
        if (this.f23464p || view == null) {
            return false;
        }
        this.f23412E = interfaceC6397mi;
        this.f23410C = view;
        GestureDetector gestureDetector = new GestureDetector(new b(view));
        m20532B();
        view.setOnTouchListener(new c(gestureDetector));
        view.setOnClickListener(this.f23413F);
        return true;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: a */
    public boolean mo20594a(View view, List list, InterfaceC6397mi interfaceC6397mi) {
        if (!mo20592a(view, interfaceC6397mi)) {
            return false;
        }
        if (list == null || list.size() <= 0) {
            return true;
        }
        view.setOnClickListener(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            View view2 = (View) it.next();
            view2.setOnTouchListener(new e(new GestureDetector(new d(view))));
            view2.setOnClickListener(this.f23413F);
        }
        this.f23411D = list;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m20586a(AbstractC6776y1.b bVar) {
        this.f23450i = bVar;
        this.f23432Y = bVar.m25838m();
        this.f23420M = bVar.m25840n();
        this.f23421N = bVar.m25806a();
        this.f23422O = bVar.m25851t();
        this.f23423P = bVar.m25814b();
        this.f23424Q = bVar.m25820d();
        if (TextUtils.isEmpty(this.f23421N)) {
            this.f23421N = "BeiZi";
        }
        if (TextUtils.isEmpty(this.f23423P)) {
            this.f23423P = "Ad Download";
        }
        this.f23425R = bVar.m25830i();
        this.f23426S = bVar.m25817c();
        this.f23427T = bVar.m25824f();
        this.f23428U = bVar.m25826g();
        this.f23429V = bVar.m25828h();
        this.f23430W = bVar.m25822e();
        this.f23431X = bVar.m25832j();
        AbstractC6776y1.b.a aVarM25836l = bVar.m25836l();
        this.f23433Z = aVarM25836l;
        if (aVarM25836l != null) {
            if (aVarM25836l.m25855a() == 1) {
                this.f23435a0 = true;
            }
            if (this.f23433Z.m25857b() == 1) {
                this.f23437b0 = true;
            }
            this.f23441d0 = this.f23433Z.m25859c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20589a(String str) {
        this.f23478w.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m20548a(String str, String str2, Context context) {
        AbstractC6776y1.b.C25948b c25948b;
        AbstractC6776y1.b.C25948b c25948b2;
        if (m20572w()) {
            return true;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                boolean z = AbstractC6578sg.m24490a(context, str) || AbstractC6108c8.m20425a(context, this.f23422O) || str.startsWith("hwpps://landingpage") || str.startsWith(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK) || str.startsWith("hap://");
                if (z && (c25948b2 = this.f23432Y) != null) {
                    List listM25871f = c25948b2.m25871f();
                    this.f23432Y.m25876h(null);
                    AbstractC6177em.m21088a(listM25871f);
                }
                this.f23449h0 = true;
                m20556c(context);
                if (!z && (c25948b = this.f23432Y) != null) {
                    List listM25873g = c25948b.m25873g();
                    this.f23432Y.m25878i(null);
                    AbstractC6177em.m21088a(listM25873g);
                }
                AbstractC6776y1.b.C25948b c25948b3 = this.f23432Y;
                if (c25948b3 != null) {
                    List listM25867d = c25948b3.m25867d();
                    this.f23432Y.m25872f(null);
                    AbstractC6177em.m21088a(listM25867d);
                }
                return true;
            } catch (Exception unused) {
                this.f23449h0 = false;
                AbstractC6776y1.b.C25948b c25948b4 = this.f23432Y;
                if (c25948b4 != null) {
                    List listM25865c = c25948b4.m25865c();
                    this.f23432Y.m25870e(null);
                    AbstractC6177em.m21088a(listM25865c);
                }
                m20540a(context, str2);
                return true;
            }
        }
        m20540a(context, str2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m20540a(Context context, String str) {
        try {
            if (m20574y() && m20573x()) {
                int i = this.f23420M;
                if (i == 2) {
                    if (AbstractC6108c8.m20425a(context, this.f23422O)) {
                        AbstractC6108c8.m20429b(context, this.f23422O);
                        AbstractC6776y1.b.C25948b c25948b = this.f23432Y;
                        if (c25948b != null) {
                            List listM25877i = c25948b.m25877i();
                            this.f23432Y.m25883l(null);
                            AbstractC6177em.m21088a(listM25877i);
                            return;
                        }
                        return;
                    }
                    m20539a(context, 1);
                    return;
                }
                if (i == 5) {
                    if (AbstractC6578sg.m24490a(context, this.f23424Q)) {
                        if (!this.f23437b0 && this.f23439c0 != 0) {
                            m20539a(context, 2);
                            return;
                        }
                        m20553b(this.f23424Q, context);
                        AbstractC6776y1.b.C25948b c25948b2 = this.f23432Y;
                        if (c25948b2 != null) {
                            List listM25877i2 = c25948b2.m25877i();
                            this.f23432Y.m25883l(null);
                            AbstractC6177em.m21088a(listM25877i2);
                            return;
                        }
                        return;
                    }
                    m20547a(str, context);
                    return;
                }
                return;
            }
            m20547a(str, context);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m20539a(Context context, int i) {
        try {
            File fileM20433f = AbstractC6108c8.m20433f(context);
            String absolutePath = "";
            if (fileM20433f != null) {
                absolutePath = fileM20433f.getAbsolutePath();
            }
            String str = absolutePath;
            ApkBean apkBean = new ApkBean(this.f23424Q, this.f23422O + ".apk", this.f23422O, str, this.f23421N, this.f23423P, context.getPackageName() + ".bz.fileprovider", this.f23432Y, this.f23425R, this.f23426S, this.f23427T, this.f23428U, this.f23429V, this.f23430W, this.f23431X);
            apkBean.setSendLocalBroadcast(true);
            Bundle bundle = new Bundle();
            bundle.putSerializable("apkBean", apkBean);
            bundle.putInt("type", i);
            bundle.putBoolean("isCanJump", this.f23435a0);
            bundle.putBoolean("isDownload", m20574y());
            if (i == 2) {
                AbstractC6776y1.b.C25948b c25948b = this.f23432Y;
                if (c25948b != null) {
                    bundle.putStringArrayList("openList", (ArrayList) c25948b.m25877i());
                }
                bundle.putString("landingPageUrl", this.f23446g);
            }
            if (!TextUtils.isEmpty(this.f23448h)) {
                bundle.putString("deeplinkUrl", this.f23448h);
                bundle.putInt("webDeepLink", this.f23441d0);
            }
            Serializable serializable = this.f23451i0;
            if (serializable != null) {
                bundle.putSerializable("lpOptimizeModule", serializable);
            }
            Intent intent = new Intent(context, (Class<?>) BeiZiDownloadDialogActivity.class);
            intent.putExtra("data", bundle);
            intent.setFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m20547a(String str, Context context) {
        if (str != null && !str.isEmpty()) {
            if (m20559d(context)) {
                AbstractC6776y1.b.C25948b c25948b = this.f23432Y;
                if (c25948b != null) {
                    List listM25875h = c25948b.m25875h();
                    this.f23432Y.m25882k(null);
                    AbstractC6177em.m21088a(listM25875h);
                }
                return true;
            }
            if (!this.f23443e0) {
                if (!m20553b(str, context)) {
                    return false;
                }
                InterfaceC6397mi interfaceC6397mi = this.f23412E;
                if (interfaceC6397mi != null) {
                    interfaceC6397mi.mo21435b();
                }
                return true;
            }
            try {
                Intent intent = new Intent(context, (Class<?>) BeiZiLandingPageActivity.class);
                Bundle bundle = new Bundle();
                bundle.putBoolean("isRedirectionCanJump", this.f23435a0);
                bundle.putBoolean("isDownload", m20574y());
                if (!TextUtils.isEmpty(this.f23448h)) {
                    bundle.putBoolean("webDeepLink", this.f23441d0 == 1);
                    bundle.putString("deeplinkUrl", this.f23448h);
                }
                if (!TextUtils.isEmpty(str)) {
                    bundle.putString("landingPageUrl", str);
                }
                AbstractC6776y1.b.C25948b c25948b2 = this.f23432Y;
                if (c25948b2 != null) {
                    bundle.putSerializable("followTrackExt", c25948b2);
                }
                C6524qh c6524qh = this.f23451i0;
                if (c6524qh != null) {
                    bundle.putSerializable("lpOptimizeModule", c6524qh);
                }
                intent.putExtra("data", bundle);
                intent.setFlags(268435456);
                context.startActivity(intent);
                return true;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: a */
    public void mo20579a(View view, String str, String str2, String str3, String str4, int i, InterfaceC6397mi interfaceC6397mi) {
        try {
            this.f23439c0 = i;
            ArrayList arrayList = this.f23478w;
            if (arrayList != null) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    int i3 = i2 + 1;
                    String strM24539a = AbstractC6587sp.m24539a((String) arrayList.get(i2), str + "", str2 + "", str3 + "", str4 + "", String.valueOf(System.currentTimeMillis()), String.valueOf(System.currentTimeMillis()), "", i, this.f23483y0);
                    if (!TextUtils.isEmpty(this.f23414G)) {
                        strM24539a = strM24539a.replace("__REQUESTUUID__", this.f23414G);
                    }
                    if (this.f23408A) {
                        strM24539a = strM24539a.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24527a(view, strM24539a)).execute(new Void[0]);
                    i2 = i3;
                }
            }
            this.f23478w = null;
            Context context = view.getContext();
            View rootView = view.getRootView();
            if (rootView != null) {
                context = rootView.getContext();
            }
            m20548a(this.f23448h, this.f23446g, context);
            if (interfaceC6397mi != null) {
                interfaceC6397mi.mo21434a();
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20591a(boolean z) {
        this.f23449h0 = z;
    }

    /* JADX INFO: renamed from: a */
    public void m20583a(C6524qh c6524qh) {
        this.f23451i0 = c6524qh;
    }

    /* JADX INFO: renamed from: a */
    public void m20582a(C6442nj c6442nj) {
        this.f23461n0 = c6442nj;
    }

    /* JADX INFO: renamed from: a */
    public void m20590a(List list) {
        this.f23465p0 = list;
    }

    /* JADX INFO: renamed from: a */
    public void m20587a(AbstractC6776y1.d dVar, View view) {
        AbstractC6776y1.b bVarM25944m;
        String strM25993g;
        if (dVar == null || (bVarM25944m = dVar.m25944m()) == null) {
            return;
        }
        dVar.m25927b(true);
        List listM25853v = bVarM25944m.m25853v();
        if (listM25853v != null) {
            for (int i = 0; i < listM25853v.size(); i++) {
                AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i);
                if (hVar != null && !TextUtils.isEmpty(hVar.m25993g()) && view != null) {
                    if (!TextUtils.isEmpty(this.f23414G)) {
                        strM25993g = hVar.m25993g().replace("__REQUESTUUID__", this.f23414G);
                    } else {
                        strM25993g = hVar.m25993g();
                    }
                    if (!TextUtils.isEmpty(this.f23484z)) {
                        strM25993g = strM25993g.replace(AbstractC6771xo.f27600a, this.f23484z);
                    }
                    if (this.f23408A) {
                        strM25993g = strM25993g.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24526a(0, view, strM25993g)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
                }
                hVar.m25997j(null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20588a(AbstractC6776y1.d dVar, View view, C6245h5 c6245h5, String str, String str2, int i) {
        String strM24537a;
        AbstractC6776y1.b bVarM25944m = dVar.m25944m();
        if (bVarM25944m == null) {
            return;
        }
        dVar.m25922a(true);
        List listM25853v = bVarM25944m.m25853v();
        if (listM25853v != null) {
            for (int i2 = 0; i2 < listM25853v.size(); i2++) {
                AbstractC6776y1.h hVar = (AbstractC6776y1.h) listM25853v.get(i2);
                if (hVar != null && !TextUtils.isEmpty(hVar.m25981a())) {
                    if (!TextUtils.isEmpty(this.f23414G)) {
                        strM24537a = AbstractC6587sp.m24537a(hVar.m25981a(), c6245h5, str, str2, "", i).replace("__REQUESTUUID__", this.f23414G);
                    } else {
                        strM24537a = AbstractC6587sp.m24537a(hVar.m25981a(), c6245h5, str, str2, "", i);
                    }
                    if (this.f23408A) {
                        strM24537a = strM24537a.replace(AbstractC6771xo.f27601b, "1");
                    }
                    new AsyncTaskC6273i5(AbstractC6586so.m24527a(view, strM24537a)).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
                }
                hVar.m25982a(null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m20581a(C6320jp c6320jp) {
        this.f23467q0 = c6320jp;
    }

    /* JADX INFO: renamed from: a */
    public void m20585a(C6767xk c6767xk) {
        this.f23481x0 = c6767xk;
    }

    /* JADX INFO: renamed from: a */
    private boolean m20543a(Context context) {
        try {
            C6767xk c6767xk = this.f23481x0;
            if (c6767xk == null) {
                return false;
            }
            String strM25736c = c6767xk.m25736c();
            String strM25734b = this.f23481x0.m25734b();
            int iM25731a = this.f23481x0.m25731a();
            if (TextUtils.isEmpty(strM25736c) || TextUtils.isEmpty(strM25734b) || !C6076b4.m20076j().m20099p()) {
                return false;
            }
            String strM21993a = AbstractC6271i3.m21993a(strM25736c);
            if (TextUtils.isEmpty(strM21993a)) {
                return false;
            }
            new C6118ci().m20454a(this.f23448h, strM21993a, strM25734b, new h(iM25731a, context));
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6497pi
    /* JADX INFO: renamed from: a */
    public void mo20578a(int i) {
        this.f23483y0 = i;
    }

    /* JADX INFO: renamed from: a */
    public void m20580a(C6217g5 c6217g5) {
        this.f23485z0 = c6217g5;
    }
}

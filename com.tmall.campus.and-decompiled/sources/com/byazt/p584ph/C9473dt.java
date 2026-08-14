package com.byazt.p584ph;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.beizi.fusion.widget.ScrollClickView;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p369fl.C7798y;
import com.byazt.p369fl.HandlerC7792g;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p537nb.C9098lg;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p802yz.AbstractC11027a;
import com.byazt.p815zl.C11095w;
import com.byazt.p815zl.InterfaceC11088h;
import com.byazt.p815zl.InterfaceC11090ju;
import com.byazt.p815zl.InterfaceC11097z;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ph.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 610, 71})
public class C9473dt {
    /* JADX INFO: renamed from: vf */
    public static void m45203vf(C7088k c7088k, C9098lg c9098lg, int i, AtomicBoolean atomicBoolean) {
        if (c7088k == null || c9098lg == null || i != 1) {
            return;
        }
        JSONObject jSONObjectM28056ju = C7084if.m28056ju(c7088k);
        int iOptInt = 0;
        if (jSONObjectM28056ju != null) {
            try {
                iOptInt = jSONObjectM28056ju.optInt("tap_min_duration_threshold", 0);
            } catch (Exception unused) {
            }
        }
        if (iOptInt <= 0) {
            return;
        }
        c9098lg.m42672vf(new a(iOptInt, atomicBoolean));
    }

    /* JADX INFO: renamed from: com.byazt.ph.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 610, 494})
    public static class a implements InterfaceC11088h, HandlerC7792g.vf {

        /* JADX INFO: renamed from: a */
        public float f42234a;

        /* JADX INFO: renamed from: dt */
        public final int f42235dt;

        /* JADX INFO: renamed from: g */
        public final Handler f42236g = new HandlerC7792g(Looper.getMainLooper(), this);

        /* JADX INFO: renamed from: i */
        public AbstractViewOnTouchListenerC8137t f42237i;

        /* JADX INFO: renamed from: mj */
        public InterfaceC11097z f42238mj;

        /* JADX INFO: renamed from: t */
        public boolean f42239t;

        /* JADX INFO: renamed from: vf */
        public float f42240vf;

        /* JADX INFO: renamed from: w */
        public AbstractC11027a f42241w;

        /* JADX INFO: renamed from: y */
        public final AtomicBoolean f42242y;

        public a(int i, AtomicBoolean atomicBoolean) {
            this.f42235dt = i;
            this.f42242y = atomicBoolean;
        }

        @Override // com.byazt.p815zl.InterfaceC11088h
        /* JADX INFO: renamed from: vf */
        public boolean mo45205vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent, InterfaceC11097z interfaceC11097z, AbstractC11027a abstractC11027a) {
            boolean z;
            C11095w c11095wM53819fo = abstractC11027a.m53819fo();
            if (c11095wM53819fo == null || c11095wM53819fo.m54126a().isEmpty()) {
                z = false;
            } else {
                Iterator<C11095w.vf> it = c11095wM53819fo.m54126a().iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().m54130a(), "convert")) {
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            return m45204vf(abstractViewOnTouchListenerC8137t, motionEvent, abstractC11027a, interfaceC11097z, z);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
        /* JADX INFO: renamed from: vf */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean m45204vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent, AbstractC11027a abstractC11027a, InterfaceC11097z interfaceC11097z, boolean z) {
            int i;
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f42242y.set(false);
                this.f42240vf = motionEvent.getRawX();
                this.f42234a = motionEvent.getRawY();
                this.f42237i = abstractViewOnTouchListenerC8137t;
                this.f42241w = abstractC11027a;
                this.f42238mj = interfaceC11097z;
                if (z && (i = this.f42235dt) > 0) {
                    this.f42236g.sendEmptyMessageDelayed(1, i);
                }
            } else if (action == 1) {
                this.f42236g.removeMessages(1);
                this.f42237i = null;
                this.f42241w = null;
                this.f42238mj = null;
                if (this.f42239t) {
                    this.f42239t = false;
                    this.f42240vf = 0.0f;
                    this.f42234a = 0.0f;
                    return false;
                }
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(rawX - this.f42240vf) >= 15.0f || Math.abs(rawY - this.f42234a) >= 15.0f) {
                    this.f42239t = false;
                    return false;
                }
                if (!this.f42242y.get()) {
                    this.f42242y.set(true);
                    if (interfaceC11097z != null) {
                        interfaceC11097z.mo54112vf(abstractViewOnTouchListenerC8137t, abstractC11027a.m53821mj(), abstractC11027a.m53819fo().m54126a(), this.f42241w.m53819fo());
                        this.f42240vf = 0.0f;
                        this.f42234a = 0.0f;
                        return true;
                    }
                }
            } else if (action == 2) {
                float rawX2 = motionEvent.getRawX();
                float rawY2 = motionEvent.getRawY();
                if (Math.abs(rawX2 - this.f42240vf) >= 15.0f || Math.abs(rawY2 - this.f42234a) >= 15.0f) {
                    this.f42239t = true;
                }
            } else if (action == 3) {
                this.f42239t = false;
                float rawX3 = motionEvent.getRawX();
                if (motionEvent.getRawY() == 0.0f && rawX3 == 0.0f) {
                    this.f42236g.removeMessages(1);
                    this.f42237i = null;
                    this.f42241w = null;
                    this.f42238mj = null;
                }
            }
            return true;
        }

        @Override // com.byazt.p369fl.HandlerC7792g.vf
        /* JADX INFO: renamed from: vf */
        public void mo34317vf(Message message) {
            if (this.f42238mj == null || this.f42237i == null || this.f42241w == null || this.f42239t) {
                return;
            }
            if (!this.f42242y.get()) {
                this.f42242y.set(true);
                this.f42238mj.mo54112vf(this.f42237i, this.f42241w.m53821mj(), this.f42241w.m53819fo().m54126a(), this.f42241w.m53819fo());
            }
            this.f42237i = null;
            this.f42241w = null;
            this.f42238mj = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m45202a(C7088k c7088k, C9098lg c9098lg, int i, AtomicBoolean atomicBoolean) {
        int iOptInt;
        boolean zM52230cf;
        if (c7088k == null || c9098lg == null) {
            return;
        }
        JSONObject jSONObjectM28056ju = C7084if.m28056ju(c7088k);
        int i2 = -1;
        if (jSONObjectM28056ju == null || i != 1) {
            iOptInt = -1;
        } else {
            try {
                int iOptInt2 = jSONObjectM28056ju.optInt("slide_ignore_up", -1);
                try {
                    iOptInt = jSONObjectM28056ju.optInt("slide_min_threshold", -1);
                    i2 = iOptInt2;
                } catch (Exception unused) {
                    iOptInt = -1;
                    i2 = iOptInt2;
                    zM52230cf = false;
                    c9098lg.m42673vf(new vf(i2, iOptInt, zM52230cf, atomicBoolean));
                }
            } catch (Exception unused2) {
                iOptInt = -1;
            }
        }
        try {
            zM52230cf = C9390c.m44357a().m52230cf();
        } catch (Exception unused3) {
            zM52230cf = false;
        }
        c9098lg.m42673vf(new vf(i2, iOptInt, zM52230cf, atomicBoolean));
    }

    /* JADX INFO: renamed from: com.byazt.ph.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 610, 111})
    public static class vf implements InterfaceC11090ju {

        /* JADX INFO: renamed from: a */
        public float f42243a;

        /* JADX INFO: renamed from: i */
        public int f42245i;

        /* JADX INFO: renamed from: mj */
        public boolean f42246mj;

        /* JADX INFO: renamed from: t */
        public final AtomicBoolean f42247t;

        /* JADX INFO: renamed from: vf */
        public float f42248vf;

        /* JADX INFO: renamed from: w */
        public int f42249w;

        /* JADX INFO: renamed from: dt */
        public final Map<String, t> f42244dt = new HashMap();

        /* JADX INFO: renamed from: y */
        public boolean f42250y = true;

        /* JADX INFO: renamed from: com.byazt.ph.dt$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 610, 1320})
        public static class C26043vf {

            /* JADX INFO: renamed from: a */
            public final AtomicInteger f42260a;

            /* JADX INFO: renamed from: dt */
            public final String f42261dt;

            /* JADX INFO: renamed from: i */
            public final boolean f42262i;

            /* JADX INFO: renamed from: t */
            public final int f42263t;

            /* JADX INFO: renamed from: vf */
            public final int f42264vf;

            public C26043vf(String str, int i, AtomicInteger atomicInteger, int i2, boolean z) {
                this.f42261dt = str;
                this.f42264vf = i;
                this.f42260a = atomicInteger;
                this.f42263t = i2;
                this.f42262i = z;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: vf */
            public int m45259vf() {
                return this.f42264vf;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public AtomicInteger m45251a() {
                return this.f42260a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: t */
            public int m45257t() {
                return this.f42263t;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: dt */
            public String m45254dt() {
                return this.f42261dt;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: i */
            public boolean m45256i() {
                return this.f42262i;
            }
        }

        /* JADX INFO: renamed from: com.byazt.ph.dt$vf$t */
        @InterfaceC10114vf(m49241vf = {0, 1, 610, 1025})
        public static class t {

            /* JADX INFO: renamed from: a */
            public float f42257a;

            /* JADX INFO: renamed from: t */
            public boolean f42258t;

            /* JADX INFO: renamed from: vf */
            public float f42259vf;

            private t() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: vf */
            public void m45248vf(float f, float f2) {
                this.f42259vf = f;
                this.f42257a = f2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: vf */
            public float m45247vf() {
                return this.f42259vf;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public float m45241a() {
                return this.f42257a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: t */
            public boolean m45246t() {
                return this.f42258t;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: dt */
            public void m45243dt() {
                this.f42258t = true;
            }
        }

        /* JADX INFO: renamed from: com.byazt.ph.dt$vf$a */
        @InterfaceC10114vf(m49241vf = {0, 1, 610, 1011})
        public static class a {

            /* JADX INFO: renamed from: a */
            public final MotionEvent f42251a;

            /* JADX INFO: renamed from: dt */
            public final InterfaceC11097z f42252dt;

            /* JADX INFO: renamed from: i */
            public final boolean f42253i;

            /* JADX INFO: renamed from: t */
            public final AbstractC11027a f42254t;

            /* JADX INFO: renamed from: vf */
            public final AbstractViewOnTouchListenerC8137t f42255vf;

            /* JADX INFO: renamed from: w */
            public final C26043vf f42256w;

            public a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent, AbstractC11027a abstractC11027a, InterfaceC11097z interfaceC11097z, boolean z, C26043vf c26043vf) {
                this.f42255vf = abstractViewOnTouchListenerC8137t;
                this.f42251a = motionEvent;
                this.f42254t = abstractC11027a;
                this.f42252dt = interfaceC11097z;
                this.f42253i = z;
                this.f42256w = c26043vf;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: vf */
            public AbstractViewOnTouchListenerC8137t m45238vf() {
                return this.f42255vf;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: a */
            public MotionEvent m45227a() {
                return this.f42251a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: t */
            public AbstractC11027a m45235t() {
                return this.f42254t;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: dt */
            public InterfaceC11097z m45230dt() {
                return this.f42252dt;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: i */
            public boolean m45231i() {
                return this.f42253i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: w */
            public C26043vf m45240w() {
                return this.f42256w;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: mj */
            public boolean m45234mj() {
                return this.f42252dt != null;
            }
        }

        public vf(int i, int i2, boolean z, AtomicBoolean atomicBoolean) {
            this.f42245i = i;
            this.f42249w = i2;
            this.f42246mj = z;
            this.f42247t = atomicBoolean;
        }

        @Override // com.byazt.p815zl.InterfaceC11090ju
        /* JADX INFO: renamed from: vf */
        public void mo45224vf(String str, Object obj) {
            try {
                if (str.hashCode() == 2001723438 && str.equals("lastEventInView")) {
                    this.f42250y = ((Boolean) obj).booleanValue();
                }
            } catch (Exception unused) {
            }
        }

        @Override // com.byazt.p815zl.InterfaceC11090ju
        /* JADX INFO: renamed from: vf */
        public boolean mo45225vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent, InterfaceC11097z interfaceC11097z, AbstractC11027a abstractC11027a, String str, int i, AtomicInteger atomicInteger, int i2, boolean z) {
            boolean z2;
            C26043vf c26043vf = new C26043vf(str, i, atomicInteger, i2, z);
            C11095w c11095wM53819fo = abstractC11027a.m53819fo();
            if (c11095wM53819fo == null || c11095wM53819fo.m54126a().isEmpty()) {
                z2 = false;
            } else {
                Iterator<C11095w.vf> it = c11095wM53819fo.m54126a().iterator();
                while (it.hasNext()) {
                    if (TextUtils.equals(it.next().m54130a(), "convert")) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
            }
            return m45226vf(new a(abstractViewOnTouchListenerC8137t, motionEvent, abstractC11027a, interfaceC11097z, z2 && this.f42245i == 1, c26043vf));
        }

        /* JADX INFO: renamed from: vf */
        private String m45211vf(int i, AbstractC11027a abstractC11027a) {
            return i + "_" + System.identityHashCode(abstractC11027a);
        }

        /* JADX INFO: renamed from: a */
        private boolean m45207a(a aVar) {
            MotionEvent motionEventM45227a = aVar.m45227a();
            int actionMasked = motionEventM45227a.getActionMasked();
            int actionIndex = motionEventM45227a.getActionIndex();
            int pointerId = motionEventM45227a.getPointerId(actionIndex);
            String strM45211vf = m45211vf(pointerId, aVar.m45235t());
            motionEventM45227a.getPointerCount();
            if (actionMasked == 0) {
                this.f42247t.set(false);
            } else {
                if (actionMasked != 1) {
                    if (actionMasked == 2) {
                        return m45210t(aVar);
                    }
                    if (actionMasked == 3) {
                        this.f42244dt.clear();
                        return true;
                    }
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            return true;
                        }
                    }
                }
                return m45219vf(aVar, actionIndex, pointerId, strM45211vf);
            }
            m45213vf(motionEventM45227a, actionIndex, strM45211vf);
            return true;
        }

        /* JADX INFO: renamed from: vf */
        private void m45213vf(MotionEvent motionEvent, int i, String str) {
            t tVar = new t();
            tVar.m45248vf(motionEvent.getX(i), motionEvent.getY(i));
            this.f42244dt.put(str, tVar);
        }

        /* JADX INFO: renamed from: t */
        private boolean m45210t(a aVar) {
            MotionEvent motionEventM45227a = aVar.m45227a();
            for (int i = 0; i < motionEventM45227a.getPointerCount(); i++) {
                int pointerId = motionEventM45227a.getPointerId(i);
                t tVar = this.f42244dt.get(m45211vf(pointerId, aVar.m45235t()));
                if (m45220vf(aVar, tVar) && m45222vf(aVar, tVar, pointerId, i)) {
                    return true;
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: vf */
        private boolean m45220vf(a aVar, t tVar) {
            return (!aVar.m45231i() || tVar == null || tVar.m45246t() || this.f42247t.get()) ? false : true;
        }

        /* JADX INFO: renamed from: vf */
        private boolean m45222vf(a aVar, t tVar, int i, int i2) {
            MotionEvent motionEventM45227a = aVar.m45227a();
            float x = motionEventM45227a.getX(i2);
            float y = motionEventM45227a.getY(i2);
            if (!m45214vf(x, y, tVar.m45247vf(), tVar.m45241a(), aVar.m45240w())) {
                return false;
            }
            tVar.m45243dt();
            return aVar.m45234mj() && m45217vf(aVar, x, y);
        }

        /* JADX INFO: renamed from: vf */
        private boolean m45219vf(a aVar, int i, int i2, String str) {
            MotionEvent motionEventM45227a = aVar.m45227a();
            t tVar = this.f42244dt.get(str);
            if (tVar != null) {
                try {
                    if (!tVar.m45246t() && !this.f42247t.get()) {
                        float x = motionEventM45227a.getX(i);
                        float y = motionEventM45227a.getY(i);
                        if (aVar.m45240w().m45259vf() == 0) {
                            if (!m45221vf(aVar, tVar, x, y, "Slide event for pointer " + i2 + ", check limit threshold 0")) {
                            }
                        }
                        if (m45214vf(x, y, tVar.m45247vf(), tVar.m45241a(), aVar.m45240w())) {
                            m45221vf(aVar, tVar, x, y, (String) null);
                        }
                    }
                    return true;
                } finally {
                    this.f42244dt.remove(str);
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: vf */
        private boolean m45221vf(a aVar, t tVar, float f, float f2, String str) {
            if (!aVar.m45234mj() || tVar.m45246t() || this.f42247t.get()) {
                return false;
            }
            TextUtils.isEmpty(str);
            tVar.m45243dt();
            return m45217vf(aVar, f, f2);
        }

        /* JADX INFO: renamed from: dt */
        private boolean m45208dt(a aVar) {
            MotionEvent motionEventM45227a = aVar.m45227a();
            int action = motionEventM45227a.getAction();
            if (action == 0) {
                return m45215vf(motionEventM45227a);
            }
            if (action != 1) {
                if (action == 2) {
                    return m45209i(aVar);
                }
                if (action != 3 || m45206a(motionEventM45227a)) {
                    return true;
                }
            }
            return m45223w(aVar);
        }

        /* JADX INFO: renamed from: vf */
        private boolean m45215vf(MotionEvent motionEvent) {
            this.f42247t.set(false);
            this.f42248vf = motionEvent.getX();
            this.f42243a = motionEvent.getY();
            return true;
        }

        /* JADX INFO: renamed from: i */
        private boolean m45209i(a aVar) {
            if (aVar.m45231i() && !this.f42247t.get()) {
                MotionEvent motionEventM45227a = aVar.m45227a();
                float x = motionEventM45227a.getX();
                float y = motionEventM45227a.getY();
                if (m45214vf(x, y, this.f42248vf, this.f42243a, aVar.m45240w()) && aVar.m45234mj()) {
                    m45212vf();
                    return m45217vf(aVar, x, y);
                }
            }
            return true;
        }

        /* JADX INFO: renamed from: a */
        private boolean m45206a(MotionEvent motionEvent) {
            return motionEvent.getRawY() == 0.0f && motionEvent.getRawX() == 0.0f;
        }

        /* JADX INFO: renamed from: w */
        private boolean m45223w(a aVar) {
            if (this.f42247t.get()) {
                return true;
            }
            MotionEvent motionEventM45227a = aVar.m45227a();
            float x = motionEventM45227a.getX();
            float y = motionEventM45227a.getY();
            if (aVar.m45240w().m45259vf() == 0 && m45218vf(aVar, x, y, "Slide event, check limit threshold 0")) {
                return true;
            }
            if (!m45214vf(x, y, this.f42248vf, this.f42243a, aVar.m45240w())) {
                return false;
            }
            m45218vf(aVar, x, y, (String) null);
            return true;
        }

        /* JADX INFO: renamed from: vf */
        private boolean m45218vf(a aVar, float f, float f2, String str) {
            if (!aVar.m45234mj() || this.f42247t.get()) {
                return false;
            }
            TextUtils.isEmpty(str);
            m45212vf();
            return m45217vf(aVar, f, f2);
        }

        /* JADX INFO: renamed from: vf */
        private void m45212vf() {
            this.f42248vf = 0.0f;
            this.f42243a = 0.0f;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m45226vf(a aVar) {
            if (this.f42246mj) {
                return m45207a(aVar);
            }
            return m45208dt(aVar);
        }

        /* JADX INFO: renamed from: vf */
        private boolean m45216vf(View view, float f, float f2) {
            return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
        }

        /* JADX INFO: renamed from: vf */
        private boolean m45217vf(a aVar, float f, float f2) {
            C26043vf c26043vfM45240w = aVar.m45240w();
            AtomicInteger atomicIntegerM45251a = c26043vfM45240w.m45251a();
            if ((atomicIntegerM45251a != null && atomicIntegerM45251a.get() <= 0) || !c26043vfM45240w.m45256i()) {
                return false;
            }
            if (c26043vfM45240w.m45257t() == 1 && (!m45216vf(aVar.m45238vf().m36677g(), f, f2) || !this.f42250y)) {
                return false;
            }
            this.f42247t.set(true);
            aVar.m45230dt().mo54112vf(aVar.m45238vf(), aVar.m45235t().m53821mj(), aVar.m45235t().m53819fo().m54126a(), aVar.m45235t().m53819fo());
            if (atomicIntegerM45251a != null && atomicIntegerM45251a.get() != Integer.MAX_VALUE) {
                atomicIntegerM45251a.decrementAndGet();
            }
            return true;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
        /* JADX INFO: renamed from: vf */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private boolean m45214vf(float f, float f2, float f3, float f4, C26043vf c26043vf) {
            byte b;
            int iM34334a = C7798y.m34334a(C9390c.getContext(), f - f3);
            int iM34334a2 = C7798y.m34334a(C9390c.getContext(), f2 - f4);
            String strM45254dt = c26043vf.m45254dt();
            switch (strM45254dt.hashCode()) {
                case 3739:
                    b = !strM45254dt.equals(ScrollClickView.DIR_UP) ? (byte) -1 : (byte) 0;
                    break;
                case 96673:
                    if (strM45254dt.equals("all")) {
                        b = 4;
                        break;
                    }
                    break;
                case 3089570:
                    if (strM45254dt.equals(ScrollClickView.DIR_DOWN)) {
                        b = 1;
                        break;
                    }
                    break;
                case 3317767:
                    if (strM45254dt.equals("left")) {
                        b = 2;
                        break;
                    }
                    break;
                case 108511772:
                    if (strM45254dt.equals("right")) {
                        b = 3;
                        break;
                    }
                    break;
            }
            if (b == 0) {
                iM34334a = -iM34334a2;
            } else if (b == 1) {
                iM34334a = iM34334a2;
            } else if (b == 2) {
                iM34334a = -iM34334a;
            } else if (b != 3) {
                iM34334a = (int) Math.abs(Math.sqrt(Math.pow(iM34334a, 2.0d) + Math.pow(iM34334a2, 2.0d)));
            }
            int i = this.f42249w;
            return i >= 0 ? iM34334a >= i : iM34334a >= c26043vf.m45259vf();
        }
    }
}

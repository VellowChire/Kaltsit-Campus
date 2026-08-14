package com.ubix.ssp.p1504ad.p1569i;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.p1274qq.p1275e.comm.constants.ErrorCode;
import com.p1574uc.crashsdk.export.LogType;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.nativee.NativeAd;
import com.ubix.ssp.open.nativee.UBiXImage;
import com.ubix.ssp.open.nativee.UBiXNativeInteractionListener;
import com.ubix.ssp.open.nativee.UBiXNativeVideoListener;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener;
import com.ubix.ssp.p1504ad.AbstractC23136a;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1508d.C23165i;
import com.ubix.ssp.p1504ad.p1508d.C23168l;
import com.ubix.ssp.p1504ad.p1508d.ViewOnClickListenerC23163g;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23183b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23184c;
import com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1530u.ViewOnClickListenerC23265d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23323n;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23330u;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.C23334b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.C23337c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.InterfaceC23335a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23408e;
import com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23413c;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.android.agoo.common.AgooConstants;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: renamed from: com.ubix.ssp.ad.i.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23432c extends AbstractC23136a {

    /* JADX INFO: renamed from: x */
    static ConcurrentHashMap<String, Integer> f73409x = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: y */
    static ConcurrentHashMap<Integer, List<View.OnAttachStateChangeListener>> f73410y = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: A */
    private InterfaceC23408e f73411A;

    /* JADX INFO: renamed from: B */
    private ConcurrentHashMap<Integer, HashMap<String, Object>> f73412B;

    /* JADX INFO: renamed from: z */
    private SoftReference<Context> f73413z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$a */
    public class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f73414a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23157a f73415b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ float f73416c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ UBiXNativeInteractionListener f73417d;

        public a(ViewGroup viewGroup, C23157a c23157a, float f, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
            this.f73414a = viewGroup;
            this.f73415b = c23157a;
            this.f73416c = f;
            this.f73417d = uBiXNativeInteractionListener;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            try {
                this.f73414a.removeOnAttachStateChangeListener(this);
                C23432c.this.m80675a(this.f73415b, this.f73414a, this.f73416c, this.f73417d);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$b */
    public class b implements InterfaceC23335a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f73419a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23157a f73420b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ UBiXNativeInteractionListener f73421c;

        public b(ViewGroup viewGroup, C23157a c23157a, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
            this.f73419a = viewGroup;
            this.f73420b = c23157a;
            this.f73421c = uBiXNativeInteractionListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.InterfaceC23335a
        /* JADX INFO: renamed from: a */
        public void mo80254a(int i) {
            C23432c.this.m80672a(this.f73419a, this.f73420b, this.f73421c, (UBiXNativeExpressInteractionListener) null);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.InterfaceC23335a
        /* JADX INFO: renamed from: b */
        public void mo80255b(int i) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$c */
    public class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23157a f73423a;

        public c(C23157a c23157a) {
            this.f73423a = c23157a;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            HashMap map = new HashMap();
            HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73423a.hashCode()));
            if (map2 == null) {
                C23432c.this.f73412B.put(Integer.valueOf(this.f73423a.hashCode()), new HashMap());
            } else if (map2.get("native_click_map_key") != null && (map = (HashMap) map2.get("native_click_map_key")) != null) {
                map.put("__CLICK_AREA__", "1");
                map.put("__CLICK_TRIGGER__", "1");
            }
            C23432c.this.m80688a((HashMap<String, String>) map, view, motionEvent);
            C23432c.this.m80671a(this.f73423a.hashCode(), "native_click_map_key", map);
            if (motionEvent.getAction() == 1) {
                view.performClick();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$d */
    public class d implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23157a f73425a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ UBiXNativeInteractionListener f73426b;

        public d(C23157a c23157a, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
            this.f73425a = c23157a;
            this.f73426b = uBiXNativeInteractionListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            try {
                HashMap map = new HashMap();
                HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73425a.hashCode()));
                if (map2 != null) {
                    if (map2.get("native_click_map_key") != null && (map = (HashMap) map2.get("native_click_map_key")) != null) {
                        map.put("__CLICK_AREA__", "1");
                        map.put("__CLICK_TRIGGER__", "1");
                    }
                    C23329t.m80212a("shouldClick");
                    C23432c.this.m80674a(this.f73425a, view, (HashMap<String, String>) map, this.f73426b);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$e */
    public class e implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXNativeInteractionListener f73428a;

        public e(UBiXNativeInteractionListener uBiXNativeInteractionListener) {
            this.f73428a = uBiXNativeInteractionListener;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UBiXNativeInteractionListener uBiXNativeInteractionListener = this.f73428a;
            if (uBiXNativeInteractionListener != null) {
                uBiXNativeInteractionListener.onAdClosed();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$f */
    public class f implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f73430a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23157a f73431b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ UBiXNativeInteractionListener f73432c;

        public f(ViewGroup viewGroup, C23157a c23157a, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
            this.f73430a = viewGroup;
            this.f73431b = c23157a;
            this.f73432c = uBiXNativeInteractionListener;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            try {
                this.f73430a.removeOnAttachStateChangeListener(this);
                C23432c.this.m80672a(this.f73430a, this.f73431b, this.f73432c, (UBiXNativeExpressInteractionListener) null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$g */
    public class g implements AbstractC23136a.r {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f73434a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ View f73435b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23157a f73436c;

        public g(int i, View view, C23157a c23157a) {
            this.f73434a = i;
            this.f73435b = view;
            this.f73436c = c23157a;
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.r
        /* JADX INFO: renamed from: a */
        public void mo78786a() {
        }

        @Override // com.ubix.ssp.p1504ad.AbstractC23136a.r
        /* JADX INFO: renamed from: a */
        public boolean mo78787a(boolean z) {
            if (!z) {
                return true;
            }
            int i = this.f73434a;
            if (i == 44) {
                C23183b.m79260b().mo79264a(this.f73435b.getContext(), this.f73436c.f71773n);
                return false;
            }
            if (i != 45) {
                return true;
            }
            C23183b.m79260b().mo79269b(this.f73435b.getContext(), this.f73436c.f71773n);
            return false;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$h */
    public class h extends C23417g {

        /* JADX INFO: renamed from: a */
        private int f73438a = 0;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23157a f73439b;

        public h(C23157a c23157a) {
            this.f73439b = c23157a;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: a */
        public void mo80545a(int i, long j, long j2) {
            C23432c c23432c;
            C23157a c23157a;
            int i2;
            if (j2 > 0) {
                int i3 = (int) ((100 * j) / (j2 == 0 ? 1L : j2));
                int i4 = this.f73438a;
                if (i3 >= i4 * 25) {
                    if (i4 == 0) {
                        c23432c = C23432c.this;
                        c23157a = this.f73439b;
                        i2 = 5000;
                    } else if (i4 == 1) {
                        c23432c = C23432c.this;
                        c23157a = this.f73439b;
                        i2 = ErrorCode.NO_AD_FILL_FOR_LIST_EMPTY;
                    } else if (i4 == 2) {
                        c23432c = C23432c.this;
                        c23157a = this.f73439b;
                        i2 = 5050;
                    } else {
                        if (i4 == 3) {
                            c23432c = C23432c.this;
                            c23157a = this.f73439b;
                            i2 = 5075;
                        }
                        this.f73438a++;
                    }
                    c23432c.m80693a(c23157a, i2);
                    this.f73438a++;
                }
            }
            UBiXNativeVideoListener uBiXNativeVideoListener = (UBiXNativeVideoListener) ((HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73439b.hashCode()))).get("video_listener_key");
            if (uBiXNativeVideoListener != null) {
                uBiXNativeVideoListener.onVideoProgressUpdate(j, j2);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
        /* JADX INFO: renamed from: a */
        public void mo78846a(int i, View view, HashMap<String, String> map) {
            UBiXNativeInteractionListener uBiXNativeInteractionListener = (UBiXNativeInteractionListener) ((HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73439b.hashCode()))).get("interaction_listener_key");
            if (map != null) {
                map.put("__CLICK_AREA__", "1");
                map.put("__CLICK_TRIGGER__", "1");
            }
            C23432c.this.m80674a(this.f73439b, view, map, uBiXNativeInteractionListener);
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: a */
        public void mo80546a(int i, AdError adError) {
            UBiXNativeVideoListener uBiXNativeVideoListener = (UBiXNativeVideoListener) ((HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73439b.hashCode()))).get("video_listener_key");
            C23432c.this.m80693a(this.f73439b, 5200);
            if (uBiXNativeVideoListener != null) {
                uBiXNativeVideoListener.onVideoError(adError);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: c */
        public void mo80547c(int i) {
            C23432c.this.m80693a(this.f73439b, 5100);
            C23432c.this.m80693a(this.f73439b, 5200);
            UBiXNativeVideoListener uBiXNativeVideoListener = (UBiXNativeVideoListener) ((HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73439b.hashCode()))).get("video_listener_key");
            if (uBiXNativeVideoListener != null) {
                uBiXNativeVideoListener.onVideoComplete();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: g */
        public void mo80548g(int i) {
            UBiXNativeVideoListener uBiXNativeVideoListener = (UBiXNativeVideoListener) ((HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73439b.hashCode()))).get("video_listener_key");
            if (uBiXNativeVideoListener != null) {
                uBiXNativeVideoListener.onVideoPause();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: h */
        public void mo80549h(int i) {
            UBiXNativeVideoListener uBiXNativeVideoListener = (UBiXNativeVideoListener) ((HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73439b.hashCode()))).get("video_listener_key");
            if (uBiXNativeVideoListener != null) {
                uBiXNativeVideoListener.onVideoStart();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.C23417g
        /* JADX INFO: renamed from: j */
        public void mo80550j(int i) {
            UBiXNativeVideoListener uBiXNativeVideoListener = (UBiXNativeVideoListener) ((HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73439b.hashCode()))).get("video_listener_key");
            if (uBiXNativeVideoListener != null) {
                uBiXNativeVideoListener.onVideoResume();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$i */
    public class i implements InterfaceC23413c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXNativeExpressInteractionListener f73441a;

        public i(UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
            this.f73441a = uBiXNativeExpressInteractionListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23413c
        /* JADX INFO: renamed from: a */
        public void mo80541a() {
        }

        @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23413c
        /* JADX INFO: renamed from: a */
        public void mo80542a(String str) {
            UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener = this.f73441a;
            if (uBiXNativeExpressInteractionListener != null) {
                uBiXNativeExpressInteractionListener.onAdClosed();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$j */
    public class j implements C23327r.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f73443a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23157a f73444b;

        public j(Object obj, C23157a c23157a) {
            this.f73443a = obj;
            this.f73444b = c23157a;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80143a(float f, float f2) {
            try {
                if (!((ViewGroup) this.f73443a).isShown() || C23334b.m80252a((View) this.f73443a, 0.75f, false, (List<Integer>) null) || C23334b.m80251a((ViewGroup) this.f73443a)) {
                    return;
                }
                HashMap map = new HashMap();
                HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73444b.hashCode()));
                if (map2 != null && map2.get("native_click_map_key") != null) {
                    map = (HashMap) map2.get("native_click_map_key");
                }
                map.put("__TRI_VAL__", Base64.encodeToString((f + "").getBytes(), 10));
                map.put("__CLICK_AREA__", "3");
                map.put("__CLICK_TRIGGER__", "3");
                C23432c.this.m80674a(this.f73444b, (ViewGroup) this.f73443a, (HashMap<String, String>) map, (UBiXNativeInteractionListener) map2.get("interaction_listener_key"));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
        /* JADX INFO: renamed from: a */
        public void mo80144a(Bundle bundle) {
            try {
                if (!((ViewGroup) this.f73443a).isShown() || C23334b.m80252a((View) this.f73443a, 0.75f, false, (List<Integer>) null) || C23334b.m80251a((ViewGroup) this.f73443a)) {
                    return;
                }
                HashMap map = new HashMap();
                HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73444b.hashCode()));
                if (map2 != null && map2.get("native_click_map_key") != null) {
                    map = (HashMap) map2.get("native_click_map_key");
                }
                if (bundle.getInt("__SENSOR_INFO_TYPE__") == 1) {
                    map.put("__X_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__X_MAX_ACC__"))));
                    map.put("__Y_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Y_MAX_ACC__"))));
                    map.put("__Z_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Z_MAX_ACC__"))));
                    map.put("__TURN_X__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_X__"))));
                    map.put("__TURN_Y__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Y__"))));
                    map.put("__TURN_Z__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Z__"))));
                    map.put("__UBIX_TURN_TARGET__", bundle.getInt("__UBIX_TURN_TARGET__") + "");
                    map.put("__TURN_TIME__", bundle.getLong("__TURN_TIME__") + "");
                }
                C23432c.this.m78696a(bundle);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$k */
    public class k implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f73446a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Object f73447b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23157a f73448c;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$k$a */
        public class a implements C23327r.d {
            public a() {
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
            /* JADX INFO: renamed from: a */
            public void mo80143a(float f, float f2) {
                try {
                    if (!((ViewGroup) k.this.f73447b).isShown() || C23334b.m80252a((View) k.this.f73447b, 0.75f, false, (List<Integer>) null) || C23334b.m80251a((ViewGroup) k.this.f73447b)) {
                        return;
                    }
                    HashMap map = new HashMap();
                    HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(k.this.f73448c.hashCode()));
                    if (map2 != null && map2.get("native_click_map_key") != null) {
                        map = (HashMap) map2.get("native_click_map_key");
                    }
                    map.put("__TRI_VAL__", Base64.encodeToString((f + "").getBytes(), 10));
                    map.put("__CLICK_AREA__", "3");
                    map.put("__CLICK_TRIGGER__", "3");
                    k kVar = k.this;
                    C23432c.this.m80674a(kVar.f73448c, (ViewGroup) kVar.f73447b, (HashMap<String, String>) map, (UBiXNativeInteractionListener) map2.get("interaction_listener_key"));
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23327r.d
            /* JADX INFO: renamed from: a */
            public void mo80144a(Bundle bundle) {
                try {
                    if (!((ViewGroup) k.this.f73447b).isShown() || C23334b.m80252a((View) k.this.f73447b, 0.75f, false, (List<Integer>) null) || C23334b.m80251a((ViewGroup) k.this.f73447b)) {
                        return;
                    }
                    HashMap map = new HashMap();
                    HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(k.this.f73448c.hashCode()));
                    if (map2 != null && map2.get("native_click_map_key") != null) {
                        map = (HashMap) map2.get("native_click_map_key");
                    }
                    if (bundle.getInt("__SENSOR_INFO_TYPE__") == 1) {
                        map.put("__X_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__X_MAX_ACC__"))));
                        map.put("__Y_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Y_MAX_ACC__"))));
                        map.put("__Z_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Z_MAX_ACC__"))));
                        map.put("__TURN_X__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_X__"))));
                        map.put("__TURN_Y__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Y__"))));
                        map.put("__TURN_Z__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Z__"))));
                        map.put("__UBIX_TURN_TARGET__", bundle.getInt("__UBIX_TURN_TARGET__") + "");
                        map.put("__TURN_TIME__", bundle.getLong("__TURN_TIME__") + "");
                    }
                    C23432c.this.m78696a(bundle);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public k(Object obj, Object obj2, C23157a c23157a) {
            this.f73446a = obj;
            this.f73447b = obj2;
            this.f73448c = c23157a;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            Object obj = this.f73446a;
            if (obj != null) {
                ((C23327r) obj).m80193a(new a());
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ((ViewGroup) this.f73447b).removeOnAttachStateChangeListener(this);
            ((C23327r) this.f73446a).m80194f();
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$l */
    public class l extends FrameLayout {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f73451a;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$l$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int height = (l.this.f73451a.getMeasuredHeight() - l.this.f73451a.getPaddingTop()) - l.this.f73451a.getPaddingTop() <= 0 ? l.this.f73451a.getHeight() : (l.this.f73451a.getMeasuredHeight() - l.this.f73451a.getPaddingTop()) - l.this.f73451a.getPaddingTop();
                l.this.getLayoutParams().width = (l.this.f73451a.getMeasuredWidth() - l.this.f73451a.getPaddingLeft()) - l.this.f73451a.getPaddingRight();
                l.this.getLayoutParams().height = height;
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$l$b */
        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (l.this.getLayoutParams() != null) {
                    l.this.getLayoutParams().width = 0;
                    l.this.getLayoutParams().height = 0;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context, ViewGroup viewGroup) {
            super(context);
            this.f73451a = viewGroup;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            if (getVisibility() == 8) {
                setVisibility(0);
                post(new a());
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
            setVisibility(8);
            post(new b());
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$m */
    public class m implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23157a f73455a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f73456b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f73457c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ UBiXNativeInteractionListener f73458d;

        public m(C23157a c23157a, ViewGroup viewGroup, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
            this.f73455a = c23157a;
            this.f73456b = viewGroup;
            this.f73457c = view;
            this.f73458d = uBiXNativeInteractionListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (C23158b.f71806y == 1 && this.f73455a.f71778s) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(C23432c.this.m80668a(this.f73456b));
                C23432c.this.m80680a(this.f73455a, arrayList, this.f73457c, 256, this.f73458d);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$n */
    public class n implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ViewGroup f73460a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23323n f73461b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23168l f73462c;

        public n(ViewGroup viewGroup, C23323n c23323n, C23168l c23168l) {
            this.f73460a = viewGroup;
            this.f73461b = c23323n;
            this.f73462c = c23168l;
        }

        @Override // java.lang.Runnable
        public void run() {
            C23323n c23323n;
            ViewGroup viewGroup = this.f73460a;
            if (viewGroup == null || (c23323n = this.f73461b) == null || this.f73462c == null) {
                return;
            }
            viewGroup.addView(c23323n, new ViewGroup.LayoutParams(-1, -1));
            this.f73461b.m80141a(this.f73462c.m79030E(), this.f73462c.m79025B(), this.f73462c.m79030E() == 1 ? this.f73462c.m79110r() : new int[]{this.f73462c.m79125z()}, this.f73462c.m79027C(), this.f73462c.m79023A(), this.f73462c.m79048W());
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$o */
    public class o implements C23323n.e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23157a f73464a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f73465b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ UBiXNativeInteractionListener f73466c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C23323n f73467d;

        public o(C23157a c23157a, ViewGroup viewGroup, UBiXNativeInteractionListener uBiXNativeInteractionListener, C23323n c23323n) {
            this.f73464a = c23157a;
            this.f73465b = viewGroup;
            this.f73466c = uBiXNativeInteractionListener;
            this.f73467d = c23323n;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23323n.e
        /* JADX INFO: renamed from: a */
        public void mo80145a(float f, float f2) {
            try {
                HashMap map = new HashMap();
                HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73464a.hashCode()));
                if (map2 != null && map2.get("native_click_map_key") != null) {
                    map = (HashMap) map2.get("native_click_map_key");
                }
                map.put("__TRI_VAL__", Base64.encodeToString((f + "").getBytes(), 10));
                map.put("__CLICK_AREA__", "3");
                map.put("__CLICK_TRIGGER__", "3");
                Integer num = C23432c.f73409x.get(this.f73464a.f71766g);
                C23432c.f73409x.put(this.f73464a.f71766g, Integer.valueOf(num.intValue() + 1));
                int i = (Calendar.getInstance().get(1) * 1000) + (Calendar.getInstance().get(2) * 100) + Calendar.getInstance().get(5);
                if (i != C23330u.m80230b(this.f73465b.getContext().getApplicationContext(), "ubix_sp_native_max_volume", this.f73464a.f71766g + "_date")) {
                    C23432c.f73409x.put(this.f73464a.f71766g, 1);
                    C23330u.m80231b(this.f73465b.getContext().getApplicationContext(), "ubix_sp_native_max_volume", this.f73464a.f71766g + "_date", i);
                }
                C23330u.m80231b(this.f73465b.getContext().getApplicationContext(), "ubix_sp_native_max_volume", this.f73464a.f71766g + "_cur", num.intValue());
                C23432c.this.m80674a(this.f73464a, this.f73465b, (HashMap<String, String>) map, this.f73466c);
                this.f73467d.m80140a();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23323n.e
        /* JADX INFO: renamed from: a */
        public void mo80146a(Bundle bundle) {
            HashMap map = new HashMap();
            HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73464a.hashCode()));
            if (map2 != null && map2.get("native_click_map_key") != null) {
                map = (HashMap) map2.get("native_click_map_key");
            }
            if (bundle.getInt("__SENSOR_INFO_TYPE__") == 1) {
                map.put("__X_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__X_MAX_ACC__"))));
                map.put("__Y_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Y_MAX_ACC__"))));
                map.put("__Z_MAX_ACC__", String.format("%.2f", Float.valueOf(bundle.getFloat("__Z_MAX_ACC__"))));
                map.put("__TURN_X__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_X__"))));
                map.put("__TURN_Y__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Y__"))));
                map.put("__TURN_Z__", String.format("%.2f", Float.valueOf(bundle.getFloat("__TURN_Z__"))));
                map.put("__UBIX_TURN_TARGET__", bundle.getInt("__UBIX_TURN_TARGET__") + "");
                map.put("__TURN_TIME__", bundle.getLong("__TURN_TIME__") + "");
            }
            C23432c.this.m78696a(bundle);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23323n.e
        /* JADX INFO: renamed from: a */
        public boolean mo80147a() {
            HashMap map = new HashMap();
            HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73464a.hashCode()));
            if (map2 != null && map2.get("native_click_map_key") != null) {
                map = (HashMap) map2.get("native_click_map_key");
            }
            return !TextUtils.isEmpty((CharSequence) map.get("__MULTI_CLICK_KEY__"));
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.i.c$p */
    public class p implements View.OnTouchListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23157a f73469a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f73470b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ View f73471c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ UBiXNativeInteractionListener f73472d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ View f73473e;

        public p(C23157a c23157a, int i, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener, View view2) {
            this.f73469a = c23157a;
            this.f73470b = i;
            this.f73471c = view;
            this.f73472d = uBiXNativeInteractionListener;
            this.f73473e = view2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 0) {
                    try {
                        if (this.f73473e != null) {
                            Rect rect = new Rect();
                            this.f73473e.getGlobalVisibleRect(rect);
                            if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                                return false;
                            }
                        }
                        View viewFindViewById = ((ViewGroup) this.f73471c.getParent()).findViewById(ErrorInfo.Code.WM_200019);
                        if (viewFindViewById != null) {
                            Rect rect2 = new Rect();
                            viewFindViewById.getGlobalVisibleRect(rect2);
                            if (rect2.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                                return false;
                            }
                        }
                        HashMap map = new HashMap();
                        HashMap map2 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73469a.hashCode()));
                        if (map2 == null) {
                            C23432c.this.f73412B.put(Integer.valueOf(this.f73469a.hashCode()), new HashMap());
                        } else if (map2.get("native_click_map_key") != null) {
                            map = (HashMap) map2.get("native_click_map_key");
                        }
                        C23432c.this.m80688a((HashMap<String, String>) map, this.f73471c, motionEvent);
                        C23432c.this.m80671a(this.f73469a.hashCode(), "native_click_map_key", map);
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return false;
                    }
                }
                return true;
            }
            try {
                HashMap map3 = new HashMap();
                HashMap map4 = (HashMap) C23432c.this.f73412B.get(Integer.valueOf(this.f73469a.hashCode()));
                if (map4 != null) {
                    if (map4.get("native_click_map_key") != null && (map3 = (HashMap) map4.get("native_click_map_key")) != null) {
                        String str = (String) map3.get("__DOWN_X__");
                        String str2 = (String) map3.get("__DOWN_Y__");
                        float f = !TextUtils.isEmpty(str) ? Float.parseFloat(str) : 0.0f;
                        float f2 = TextUtils.isEmpty(str2) ? 0.0f : Float.parseFloat(str2);
                        if (Math.abs(f - motionEvent.getX()) >= 5.0f || Math.abs(f2 - motionEvent.getY()) >= 5.0f) {
                            map3.put("__CLICK_AREA__", AgooConstants.ACK_PACK_NULL);
                            map3.put("__CLICK_TRIGGER__", AgooConstants.ACK_PACK_NULL);
                            this.f73469a.f71778s = true;
                            if (this.f73470b == 256 && C23158b.f71806y == 1) {
                                this.f73471c.setOnTouchListener(null);
                            }
                            C23432c.this.m80671a(this.f73469a.hashCode(), "easy_slide_trigger", "true");
                        } else {
                            map3.put("__CLICK_AREA__", "1");
                            map3.put("__CLICK_TRIGGER__", "1");
                        }
                    }
                    C23329t.m80212a("shouldClick");
                    C23432c.this.m80674a(this.f73469a, view, (HashMap<String, String>) map3, this.f73472d);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }
    }

    public C23432c(Context context, String str, int i2, InterfaceC23408e interfaceC23408e) {
        super(context, str);
        this.f73412B = new ConcurrentHashMap<>();
        this.f73413z = new SoftReference<>(context);
        this.f73411A = interfaceC23408e;
        this.f71566t = 2;
        m80713p(i2);
        int iM80225a = C23330u.m80225a(context.getApplicationContext(), "ubix_sp_native_max_volume", str + "_cur", 0);
        if (f73409x.containsKey(str)) {
            return;
        }
        f73409x.put(str, Integer.valueOf(iM80225a));
    }

    public C23432c(Context context, String str, InterfaceC23408e interfaceC23408e) {
        super(context, str);
        this.f73412B = new ConcurrentHashMap<>();
        this.f73413z = new SoftReference<>(context);
        this.f73411A = interfaceC23408e;
        m80713p(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized FrameLayout m80668a(ViewGroup viewGroup) {
        l lVar;
        synchronized (viewGroup) {
            try {
                if (viewGroup.findViewById(910200) != null) {
                    viewGroup.removeViewAt(viewGroup.indexOfChild(viewGroup.findViewById(910200)));
                }
                lVar = new l(viewGroup.getContext(), viewGroup);
                lVar.setId(910200);
                viewGroup.addView(lVar, new ViewGroup.LayoutParams((viewGroup.getMeasuredWidth() - viewGroup.getPaddingLeft()) - viewGroup.getPaddingRight(), (viewGroup.getMeasuredHeight() - viewGroup.getPaddingTop()) - viewGroup.getPaddingTop() <= 0 ? viewGroup.getHeight() : (viewGroup.getMeasuredHeight() - viewGroup.getPaddingTop()) - viewGroup.getPaddingTop()));
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m80671a(int i2, String str, Object obj) {
        HashMap<String, Object> map = this.f73412B.get(Integer.valueOf(i2));
        if (map != null) {
            map.put(str, obj);
            return;
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(str, obj);
        this.f73412B.put(Integer.valueOf(i2), map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m80672a(View view, C23157a c23157a, UBiXNativeInteractionListener uBiXNativeInteractionListener, UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
        C23241a.a aVar;
        String str;
        HashMap map;
        try {
            HashMap map2 = new HashMap();
            if (view != null) {
                HashMap<String, Object> map3 = this.f73412B.get(Integer.valueOf(c23157a.hashCode()));
                if (map3 != null && map3.get("native_click_map_key") != null && (map = (HashMap) map3.get("native_click_map_key")) != null) {
                    map2 = map;
                }
                map2.put("__WIDTH__", view.getWidth() + "");
                map2.put("__HEIGHT__", view.getHeight() + "");
                map2.put("__IMP_AREA__", view.getLeft() + "_" + view.getTop() + "_" + view.getRight() + "_" + view.getBottom());
                m80671a(c23157a.hashCode(), "native_click_map_key", map2);
            }
            if (m80689k(c23157a)) {
                m80671a(c23157a.hashCode(), "native_exposed_key", Boolean.TRUE);
                super.mo78756s();
                if (!m80710m(c23157a)) {
                    AdError adErrorM80313b = C23353a.m80313b(4, "文件已经过期");
                    super.m78736d(adErrorM80313b);
                    if (uBiXNativeInteractionListener != null) {
                        uBiXNativeInteractionListener.onAdExposeFailed(adErrorM80313b);
                    }
                    if (uBiXNativeExpressInteractionListener != null) {
                        uBiXNativeExpressInteractionListener.onAdExposeFailed(adErrorM80313b);
                        return;
                    }
                    return;
                }
                m78735d(c23157a);
                super.m78757t();
                if (uBiXNativeInteractionListener != null) {
                    uBiXNativeInteractionListener.onAdExposed();
                }
                if (uBiXNativeExpressInteractionListener != null) {
                    uBiXNativeExpressInteractionListener.onAdExposed();
                }
                C23241a c23241a = c23157a.f71760a;
                if (c23241a == null || (aVar = c23241a.ubixCreative) == null || (str = aVar.ubixIcon) == null) {
                    return;
                }
                m78741e(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m80673a(ViewGroup viewGroup, C23157a c23157a, List<View> list, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        if (list != null && list.size() > 0) {
            for (View view2 : list) {
                if (view2 != null) {
                    view2.setOnTouchListener(new c(c23157a));
                    view2.setOnClickListener(new d(c23157a, uBiXNativeInteractionListener));
                }
            }
        }
        if (view != null) {
            view.setOnClickListener(new e(uBiXNativeInteractionListener));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m80674a(C23157a c23157a, View view, HashMap<String, String> map, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        int iMo79268b = C23183b.m79260b().mo79268b(c23157a.f71773n);
        if (iMo79268b == 46) {
            try {
                if (!map.containsKey("__NO_CLICK_CONFIRM_KEY__")) {
                    map.put("__NO_CLICK_CONFIRM_KEY__", "TRUE");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        m80696a(c23157a, new g(iMo79268b, view, c23157a));
        if (m80701a(c23157a, view, map, uBiXNativeInteractionListener, (UBiXNativeExpressInteractionListener) null)) {
            Object obj = this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_core_view");
            if (obj instanceof ViewOnClickListenerC23163g) {
                ((ViewOnClickListenerC23163g) obj).m78985b();
            }
            map.put("__MULTI_CLICK_KEY__", "TRUE");
            m80671a(c23157a.hashCode(), "native_click_map_key", map);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m80675a(C23157a c23157a, ViewGroup viewGroup, float f2, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        C23337c.m80259a().m80261a(f2).m80262a(c23157a.f71773n, viewGroup, new b(viewGroup, c23157a, uBiXNativeInteractionListener));
    }

    /* JADX INFO: renamed from: a */
    private void m80676a(C23157a c23157a, ViewGroup viewGroup, C23168l c23168l, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        HashMap<String, Object> map = this.f73412B.get(Integer.valueOf(c23157a.hashCode()));
        m80671a(c23157a.hashCode(), "custom_native_container", viewGroup);
        Object obj = map.get("custom_shake_sensor");
        if (obj != null) {
            ((C23327r) obj).m80194f();
        }
        m80671a(c23157a.hashCode(), "custom_shake_sensor", c23168l.m79030E() == 1 ? new C23327r(viewGroup.getContext(), c23168l.m79025B(), c23168l.m79110r(), c23168l.m79023A(), c23168l.m79048W()) : new C23327r(viewGroup.getContext(), c23168l.m79025B(), c23168l.m79125z(), c23168l.m79048W()));
    }

    /* JADX INFO: renamed from: a */
    private void m80677a(C23157a c23157a, ViewGroup viewGroup, List<View> list, View view, float f2, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        m80671a(c23157a.hashCode(), "native_notify_id_key", Integer.valueOf(c23157a.f71773n));
        m80671a(c23157a.hashCode(), "interaction_listener_key", uBiXNativeInteractionListener);
        if (viewGroup != null && m80689k(c23157a)) {
            if (viewGroup.isAttachedToWindow()) {
                m80675a(c23157a, viewGroup, f2, uBiXNativeInteractionListener);
            } else {
                viewGroup.addOnAttachStateChangeListener(new a(viewGroup, c23157a, f2, uBiXNativeInteractionListener));
            }
        }
        m80673a(viewGroup, c23157a, list, view, uBiXNativeInteractionListener);
    }

    /* JADX INFO: renamed from: a */
    private void m80678a(C23157a c23157a, ViewGroup viewGroup, List<View> list, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        m80671a(c23157a.hashCode(), "native_notify_id_key", Integer.valueOf(c23157a.f71773n));
        m80671a(c23157a.hashCode(), "interaction_listener_key", uBiXNativeInteractionListener);
        if (viewGroup != null && viewGroup.isAttachedToWindow()) {
            m80672a(viewGroup, c23157a, uBiXNativeInteractionListener, (UBiXNativeExpressInteractionListener) null);
        } else if (viewGroup != null) {
            viewGroup.addOnAttachStateChangeListener(new f(viewGroup, c23157a, uBiXNativeInteractionListener));
        }
        m80673a(viewGroup, c23157a, list, view, uBiXNativeInteractionListener);
    }

    /* JADX INFO: renamed from: a */
    private void m80679a(C23157a c23157a, C23168l c23168l, ViewGroup viewGroup, View view, List<View> list, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        int iIndexOfChild;
        int iM79111s = c23168l.m79111s();
        if (iM79111s != 2) {
            if (iM79111s == 256) {
                viewGroup.post(new m(c23157a, viewGroup, view, uBiXNativeInteractionListener));
                return;
            } else if (iM79111s == 514) {
                m80676a(c23157a, viewGroup, c23168l, uBiXNativeInteractionListener);
                return;
            } else {
                if (iM79111s != 768) {
                    return;
                }
                m80680a(c23157a, list, view, LogType.UNEXP_OTHER, uBiXNativeInteractionListener);
                return;
            }
        }
        try {
            Integer num = f73409x.get(c23157a.f71766g);
            if (num == null) {
                return;
            }
            if (c23168l.m79113t() < 0 || num.intValue() < c23168l.m79113t()) {
                if (viewGroup.findViewById(910100) != null) {
                    viewGroup.removeView(viewGroup.findViewById(910100));
                }
                if (viewGroup.findViewById(910100) != null && (iIndexOfChild = viewGroup.indexOfChild(viewGroup.findViewById(910100))) >= 0) {
                    viewGroup.removeViewAt(iIndexOfChild);
                }
                C23323n c23323n = new C23323n(viewGroup.getContext(), c23168l.m79041P() ? c23168l.m79098n() : null, c23168l.m79040O() ? c23168l.m79095m() : null);
                viewGroup.post(new n(viewGroup, c23323n, c23168l));
                c23323n.setCallback(new o(c23157a, viewGroup, uBiXNativeInteractionListener, c23323n));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m80680a(C23157a c23157a, List<View> list, View view, int i2, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        for (View view2 : list) {
            if (view2 != null) {
                view2.setOnTouchListener(new p(c23157a, i2, view2, uBiXNativeInteractionListener, view));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m80687a(ArrayList<NativeAd> arrayList) {
        if (this.f71555i != 3) {
            super.m78753p();
        }
        InterfaceC23408e interfaceC23408e = this.f73411A;
        if (interfaceC23408e != null) {
            interfaceC23408e.mo80533a(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m80688a(HashMap<String, String> map, View view, MotionEvent motionEvent) {
        String str;
        String str2;
        try {
            if (C23329t.f73006c) {
                C23329t.m80217b("--------touchXY", "action: " + motionEvent.getAction() + " getX:" + motionEvent.getX());
            }
            if (motionEvent.getAction() == 0) {
                map.put("__DOWN_X__", motionEvent.getX() + "");
                map.put("__DOWN_Y__", motionEvent.getY() + "");
                map.put("__RAW_DOWN_X__", motionEvent.getRawX() + "");
                str = motionEvent.getRawY() + "";
                str2 = "__RAW_DOWN_Y__";
            } else {
                if (motionEvent.getAction() != 1) {
                    return;
                }
                map.put("__UP_X__", motionEvent.getX() + "");
                map.put("__UP_Y__", motionEvent.getY() + "");
                map.put("__WIDTH__", view.getWidth() + "");
                map.put("__HEIGHT__", view.getHeight() + "");
                map.put("__RAW_UP_X__", motionEvent.getRawX() + "");
                map.put("__RAW_UP_Y__", motionEvent.getRawY() + "");
                str = motionEvent.getX() + "_" + motionEvent.getY();
                str2 = "__CLICK_XY__";
            }
            map.put(str2, str);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: k */
    private boolean m80689k(C23157a c23157a) {
        HashMap<String, Object> map = this.f73412B.get(Integer.valueOf(c23157a.hashCode()));
        return (map == null || map.containsKey("native_exposed_key")) ? false : true;
    }

    /* JADX INFO: renamed from: l */
    private boolean m80690l(C23157a c23157a) {
        C23168l c23168lM80712o;
        return c23157a != null && (c23168lM80712o = m80712o(this.f71551e.indexOf(c23157a))) != null && c23168lM80712o.m79037L() && System.currentTimeMillis() / 1000 > c23157a.f71768i;
    }

    /* JADX INFO: renamed from: n */
    private int m80691n(int i2) {
        if (i2 == 1002 || i2 == 1005) {
            return 3;
        }
        if (i2 == 2005) {
            return 2;
        }
        if (i2 == 4004 || i2 == 6012 || i2 == 6013 || i2 == 9001 || i2 == 9002) {
            return 3;
        }
        switch (i2) {
            case GLMapStaticValue.MAP_PARAMETERNAME_SATELLITE /* 2011 */:
            case GLMapStaticValue.AM_PARAMETERNAME_SETISSTIMAP /* 2012 */:
            case GLMapStaticValue.AM_PARAMETERNAME_MAPMODESTATE /* 2013 */:
            case 2014:
                return 3;
            default:
                return 1;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80692a(int i2, AbstractC23137b abstractC23137b) {
        m78720b(abstractC23137b, m78715b(this.f71551e.get(i2).f71760a));
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78697a(Message message) {
        int i2 = message.what;
        if (i2 != 5) {
            if (i2 != 6) {
                if (i2 != 10) {
                    if (i2 != 11) {
                        return;
                    }
                }
            }
            super.mo78723b((AdError) message.obj);
            m80705e((AdError) message.obj);
            return;
        }
        ArrayList<NativeAd> arrayList = new ArrayList<>();
        for (C23157a c23157a : this.f71551e) {
            C23241a c23241a = c23157a.f71760a;
            c23157a.f71773n = c23157a.f71763d.hashCode();
            C23168l c23168lM78715b = m78715b(c23157a.f71760a);
            C23165i c23165i = new C23165i();
            c23165i.m78997b(m78738e(c23157a));
            C23241a.a aVar = c23241a.ubixCreative;
            c23165i.m79002d(aVar.ubixCreativeId);
            c23165i.m78990a(c23157a);
            c23165i.m78992a(this);
            c23165i.m78996b(c23168lM78715b.m79111s());
            c23165i.m79003e(aVar.ubixDescription);
            c23165i.m79006h(aVar.ubixTitle);
            c23165i.m78998b(aVar.ubixSource);
            c23165i.m78987a(m80691n(c23157a.f71774o));
            c23165i.m78999b(m78731c(c23241a));
            ArrayList<UBiXImage> arrayList2 = new ArrayList<>();
            C23241a.a.b[] bVarArr = aVar.ubixImage;
            if (bVarArr != null && bVarArr.length != 0) {
                C23241a.a.b bVar = bVarArr[0];
                if (bVar != null && !TextUtils.isEmpty(bVar.ubixUrl)) {
                    c23165i.m79005g(aVar.ubixImage[0].ubixUrl);
                }
                for (C23241a.a.b bVar2 : aVar.ubixImage) {
                    UBiXImage uBiXImage = new UBiXImage();
                    if (bVar2 != null && !TextUtils.isEmpty(bVar2.ubixUrl)) {
                        uBiXImage.setUrl(bVar2.ubixUrl);
                        uBiXImage.setWidth(bVar2.ubixWidth);
                        uBiXImage.setHeight(bVar2.ubixHeight);
                        arrayList2.add(uBiXImage);
                    }
                }
            }
            if (!TextUtils.isEmpty(aVar.ubixVideo.ubixUrl)) {
                c23165i.m79007i(aVar.ubixVideo.ubixUrl);
                c23165i.m79001c(aVar.ubixVideo.ubixCoverImage);
                c23165i.m79000c(((long) aVar.ubixVideo.ubixDuration) * 1000);
                Bundle bundle = new Bundle();
                bundle.putInt("AUTO_PLAY", c23168lM78715b.m79059c());
                bundle.putBoolean("AUTO_MUTE", c23168lM78715b.m79047V());
                bundle.putString("BUTTON_TEXT", c23157a.f71760a.ubixCreative.ubixButtonText);
                bundle.putInt("VIDEO_RENDER_TYPE", c23168lM78715b.m79036K());
                ViewOnClickListenerC23163g viewOnClickListenerC23163g = new ViewOnClickListenerC23163g(this.f73413z.get(), bundle);
                viewOnClickListenerC23163g.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                c23165i.m78991a(viewOnClickListenerC23163g);
                m80671a(c23157a.hashCode(), "native_core_view", viewOnClickListenerC23163g);
            }
            c23165i.m78994a(arrayList2);
            c23165i.m78993a(aVar.ubixButtonText);
            c23165i.m78995a(C23312c.m79989a(aVar));
            c23165i.m79010l(aVar.ubixAppName);
            c23165i.m79015q(aVar.ubixDownAppVersion);
            c23165i.m79011m(aVar.ubixPermissionLink);
            c23165i.m79012n(aVar.ubixPrivacyLink);
            c23165i.m79013o(aVar.ubixAppPublisher);
            c23165i.m79009k(aVar.ubixIntroduceLink);
            c23165i.m78988a(aVar.ubixAppSize);
            c23165i.m79008j(aVar.ubixAppLcpNumber);
            c23165i.m79014p(aVar.ubixAppSuitableAge);
            c23165i.m78989a(C23180l.m79245a("ubix/ic_logo.png"));
            c23165i.m79004f(aVar.ubixIcon);
            arrayList.add(c23165i);
        }
        m80687a(arrayList);
    }

    /* JADX INFO: renamed from: a */
    public void m80693a(C23157a c23157a, int i2) {
        try {
            C23329t.m80216b("traceEvent " + i2 + this);
            if (i2 == 5000 || i2 == 5025 || i2 == 5050 || i2 == 5075 || i2 == 5100 || i2 == 5200) {
                m78704a(c23157a.f71760a, i2);
            } else {
                C23329t.m80216b("unsupport eventid " + i2);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80694a(C23157a c23157a, long j2) {
        C23241a c23241a;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78705a(c23241a, j2);
    }

    /* JADX INFO: renamed from: a */
    public void m80695a(C23157a c23157a, ViewGroup viewGroup, List<View> list, List<View> list2, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        try {
            C23168l c23168lM78715b = m78715b(c23157a.f71760a);
            if (c23168lM78715b.m79039N()) {
                m80677a(c23157a, viewGroup, list, view, c23168lM78715b.m79086j(), uBiXNativeInteractionListener);
            } else {
                m80678a(c23157a, viewGroup, list, view, uBiXNativeInteractionListener);
            }
            if (this.f71566t == 2 && this.f71555i == 2) {
                m80679a(c23157a, c23168lM78715b, viewGroup, view, list2, uBiXNativeInteractionListener);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80696a(C23157a c23157a, AbstractC23136a.r rVar) {
        m80671a(c23157a.hashCode(), "native_confirm_window_listener_key", rVar);
    }

    /* JADX INFO: renamed from: a */
    public void m80697a(C23157a c23157a, InterfaceC23186e interfaceC23186e) {
        m80671a(c23157a.hashCode(), "native_outer_download_listener_key", interfaceC23186e);
    }

    /* JADX INFO: renamed from: a */
    public void m80698a(C23157a c23157a, UBiXNativeVideoListener uBiXNativeVideoListener) {
        m80671a(c23157a.hashCode(), "video_listener_key", uBiXNativeVideoListener);
    }

    /* JADX INFO: renamed from: a */
    public void m80699a(C23157a c23157a, UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
        m78702a(c23157a, m78715b(c23157a.f71760a), new i(uBiXNativeExpressInteractionListener));
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78703a(C23157a c23157a, HashMap<String, String> map) {
        try {
            AbstractC23136a.r rVar = (AbstractC23136a.r) this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_confirm_window_listener_key");
            if (rVar != null) {
                rVar.mo78787a(false);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        super.mo78703a(c23157a, map);
    }

    /* JADX INFO: renamed from: a */
    public void m80700a(C23157a c23157a, boolean z) {
        List<View.OnAttachStateChangeListener> list;
        HashMap<String, Object> map = this.f73412B.get(Integer.valueOf(c23157a.hashCode()));
        Object obj = map.get("custom_shake_sensor");
        Object obj2 = map.get("custom_native_container");
        if (obj != null) {
            if (!z) {
                ((C23327r) obj).m80194f();
                return;
            }
            C23327r c23327r = (C23327r) obj;
            c23327r.m80194f();
            if (obj2 != null) {
                ConcurrentHashMap<Integer, List<View.OnAttachStateChangeListener>> concurrentHashMap = f73410y;
                if (concurrentHashMap != null && !concurrentHashMap.isEmpty() && (list = f73410y.get(Integer.valueOf(obj2.hashCode()))) != null && !list.isEmpty()) {
                    for (View.OnAttachStateChangeListener onAttachStateChangeListener : list) {
                        if (onAttachStateChangeListener != null) {
                            ((ViewGroup) obj2).removeOnAttachStateChangeListener(onAttachStateChangeListener);
                        }
                    }
                }
                ViewGroup viewGroup = (ViewGroup) obj2;
                if (viewGroup.isAttachedToWindow()) {
                    c23327r.m80193a(new j(obj2, c23157a));
                }
                List<View.OnAttachStateChangeListener> arrayList = f73410y.get(Integer.valueOf(obj2.hashCode()));
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    f73410y.put(Integer.valueOf(obj2.hashCode()), arrayList);
                }
                k kVar = new k(obj, obj2, c23157a);
                arrayList.add(kVar);
                viewGroup.addOnAttachStateChangeListener(kVar);
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78710a(String str, Object obj) {
        super.mo78710a(str, obj);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:4|(1:6)|7|46|(2:9|(1:11))(2:15|(2:17|(1:19))(7:21|(1:(1:24))(2:25|(1:(1:28))(2:29|(1:32)))|33|48|34|(1:41)|42))|45|33|48|34|(2:39|41)|42) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x010f, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0110, code lost:
    
        r8.printStackTrace();
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m80701a(C23157a c23157a, View view, HashMap<String, String> map, UBiXNativeInteractionListener uBiXNativeInteractionListener, UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
        if (m78742f()) {
            return false;
        }
        m80672a(view, c23157a, uBiXNativeInteractionListener, uBiXNativeExpressInteractionListener);
        if (view != null) {
            map.put("__BUTTON_AREA__", view.getLeft() + "_" + view.getTop() + "_" + view.getRight() + "_" + view.getBottom());
            StringBuilder sb = new StringBuilder();
            sb.append(view.getWidth());
            sb.append("");
            map.put("__WIDTH__", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(view.getHeight());
            sb2.append("");
            map.put("__HEIGHT__", sb2.toString());
        }
        int iM78683a = m78683a(c23157a, this.f71555i, map, c23157a.f71773n, false);
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (iM78683a == 6) {
            AbstractC23136a.r rVar = (AbstractC23136a.r) this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_confirm_window_listener_key");
            if (rVar != null) {
                rVar.mo78786a();
            }
        } else {
            if (iM78683a != 4) {
                if (iM78683a == 22) {
                    if (view != null) {
                        m78718b(view.getContext(), c23157a, m78715b(c23157a.f71760a).m79083i());
                    }
                } else if (iM78683a == 23) {
                    if (view != null) {
                        m78691a(view.getContext(), c23157a, m78715b(c23157a.f71760a).m79083i());
                    }
                } else if (iM78683a == 2 && view != null) {
                    m78690a(view.getContext(), c23157a);
                }
                m80704e(c23157a, map);
                C23168l c23168l = new C23168l();
                c23168l = m78715b(c23157a.f71760a);
                if (uBiXNativeInteractionListener != null && !c23168l.m79038M()) {
                    uBiXNativeInteractionListener.onAdClicked(view);
                }
                return true;
            }
            AbstractC23136a.r rVar2 = (AbstractC23136a.r) this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_confirm_window_listener_key");
            if (rVar2 != null) {
                rVar2.mo78787a(true);
            }
        }
        m80704e(c23157a, map);
        C23168l c23168l2 = new C23168l();
        c23168l2 = m78715b(c23157a.f71760a);
        if (uBiXNativeInteractionListener != null) {
            uBiXNativeInteractionListener.onAdClicked(view);
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public void m80702b(C23157a c23157a, ViewGroup viewGroup, List<View> list, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        m80695a(c23157a, viewGroup, list, (List<View>) null, view, uBiXNativeInteractionListener);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: b */
    public boolean mo78726b(C23157a c23157a, HashMap<String, String> map) {
        try {
            AbstractC23136a.r rVar = (AbstractC23136a.r) this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_confirm_window_listener_key");
            if (rVar != null) {
                return rVar.mo78787a(true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: c */
    public void mo78729c(AdError adError) {
        super.mo78729c(adError);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: c */
    public boolean mo78730c(C23157a c23157a, HashMap<String, String> map) {
        try {
            int iMo79268b = C23183b.m79260b().mo79268b(c23157a.f71773n);
            m78725b(c23157a);
            if (iMo79268b == 44) {
                C23183b.m79260b().mo79264a(this.f71549c, c23157a.f71773n);
                ((ViewOnClickListenerC23265d) this.f71564r.get()).setText("下载继续");
                return false;
            }
            if (iMo79268b == 45) {
                Object obj = this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_inner_download_listener_key");
                if (!C23184c.m79271a().m79277b((InterfaceC23186e) obj)) {
                    C23184c.m79271a().m79275a((InterfaceC23186e) obj);
                }
                C23183b.m79260b().mo79269b(this.f71549c, c23157a.f71773n);
                return false;
            }
            Object objM78685a = this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_inner_download_listener_key");
            if (objM78685a == null) {
                objM78685a = m78685a(map, this.f71551e.indexOf(c23157a), (InterfaceC23186e) this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_outer_download_listener_key"));
                m80671a(c23157a.hashCode(), "native_inner_download_listener_key", objM78685a);
            }
            if (C23184c.m79271a().m79277b((InterfaceC23186e) objM78685a)) {
                return true;
            }
            C23184c.m79271a().m79275a((InterfaceC23186e) objM78685a);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m80703d(C23157a c23157a, HashMap<String, String> map) {
        C23241a c23241a;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78706a(c23241a, map);
    }

    /* JADX INFO: renamed from: e */
    public void m80704e(C23157a c23157a, HashMap<String, String> map) {
        super.mo78726b(c23157a, map);
    }

    /* JADX INFO: renamed from: e */
    public void m80705e(AdError adError) {
        super.m78708a(adError);
        InterfaceC23408e interfaceC23408e = this.f73411A;
        if (interfaceC23408e != null) {
            interfaceC23408e.onAdLoadFailed(adError);
        }
    }

    /* JADX INFO: renamed from: f */
    public void m80706f(String str) {
        if (TextUtils.isEmpty(str)) {
            mo78723b(C23353a.m80320h(10, "竞价广告体为空或解析异常，请检查传入的参数是否正确"));
        } else {
            m78737d(str);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: g */
    public boolean mo78744g(C23157a c23157a) {
        return true;
    }

    /* JADX INFO: renamed from: i */
    public void m80707i(C23157a c23157a) {
        ViewGroup viewGroup;
        super.mo78734d();
        try {
            if (this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_core_view") != null && (viewGroup = (ViewGroup) this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_core_view")) != null) {
                viewGroup.removeAllViews();
            }
            if (this.f73412B.get(Integer.valueOf(c23157a.hashCode())) != null) {
                this.f73412B.get(Integer.valueOf(c23157a.hashCode())).clear();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    public ParamsReview m80708j(C23157a c23157a) {
        return super.m78688a(c23157a.f71760a);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: l */
    public void mo78749l(int i2) {
        this.f71554h = i2;
        super.mo78749l(this.f71555i);
    }

    /* JADX INFO: renamed from: m */
    public C23157a m80709m(int i2) {
        List<C23157a> list = this.f71551e;
        if (list == null || list.size() <= i2) {
            return null;
        }
        return this.f71551e.get(i2);
    }

    /* JADX INFO: renamed from: m */
    public boolean m80710m(C23157a c23157a) {
        return !m80690l(c23157a);
    }

    /* JADX INFO: renamed from: n */
    public void m80711n(C23157a c23157a) {
        ViewOnClickListenerC23163g viewOnClickListenerC23163g;
        if (!mo78744g(c23157a) || !m78731c(c23157a.f71760a) || this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_core_view") == null || (viewOnClickListenerC23163g = (ViewOnClickListenerC23163g) this.f73412B.get(Integer.valueOf(c23157a.hashCode())).get("native_core_view")) == null) {
            return;
        }
        AbstractC23206e.m79414b().mo79399a(c23157a.f71760a.ubixCreative.ubixVideo.ubixCoverImage, viewOnClickListenerC23163g.getCoverImage(), -1, null);
        viewOnClickListenerC23163g.m78984a(c23157a.f71760a.ubixCreative.ubixVideo.ubixUrl, new h(c23157a));
    }

    /* JADX INFO: renamed from: o */
    public C23168l m80712o(int i2) {
        return m78715b(this.f71551e.get(i2).f71760a);
    }

    /* JADX INFO: renamed from: p */
    public void m80713p(int i2) {
        this.f71555i = i2;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: q */
    public void mo78754q() {
        super.mo78754q();
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: r */
    public void mo78755r() {
        super.mo78755r();
    }

    /* JADX INFO: renamed from: u */
    public String m80714u() {
        return m78746k(this.f71555i);
    }

    /* JADX INFO: renamed from: v */
    public void m80715v() {
        mo78749l(1);
    }

    /* JADX INFO: renamed from: w */
    public void m80716w() {
        super.m78753p();
    }
}

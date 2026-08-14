package com.byazt.p592pr;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.ValueCallback;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.byazt.p334dt.C7555a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p542nh.InterfaceC9139dt;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.permissions.PermissionConfig;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.event.MUSEvent;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pr.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 497, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9518y {

    /* JADX INFO: renamed from: a */
    public final String f42625a;

    /* JADX INFO: renamed from: ab */
    public long f42626ab;

    /* JADX INFO: renamed from: ac */
    public boolean f42627ac;

    /* JADX INFO: renamed from: ag */
    public String f42628ag;

    /* JADX INFO: renamed from: au */
    public boolean f42629au;

    /* JADX INFO: renamed from: b */
    public int f42630b;

    /* JADX INFO: renamed from: bh */
    public String f42631bh;

    /* JADX INFO: renamed from: bm */
    public boolean f42632bm;

    /* JADX INFO: renamed from: bp */
    public String f42633bp;

    /* JADX INFO: renamed from: bt */
    public String f42634bt;

    /* JADX INFO: renamed from: c */
    public String f42635c;

    /* JADX INFO: renamed from: ce */
    public Map<String, String> f42636ce;

    /* JADX INFO: renamed from: cm */
    public int f42637cm;

    /* JADX INFO: renamed from: cp */
    public boolean f42638cp;

    /* JADX INFO: renamed from: cz */
    public boolean f42639cz;

    /* JADX INFO: renamed from: d */
    public int f42640d;

    /* JADX INFO: renamed from: da */
    public int f42641da;

    /* JADX INFO: renamed from: dd */
    public int f42642dd;

    /* JADX INFO: renamed from: dg */
    public int f42643dg;

    /* JADX INFO: renamed from: dh */
    public vf f42644dh;

    /* JADX INFO: renamed from: dt */
    public final String f42645dt;

    /* JADX INFO: renamed from: e */
    public boolean f42646e;

    /* JADX INFO: renamed from: ef */
    public int f42647ef;

    /* JADX INFO: renamed from: em */
    public int f42648em;

    /* JADX INFO: renamed from: f */
    public String f42649f;

    /* JADX INFO: renamed from: fc */
    public String f42650fc;

    /* JADX INFO: renamed from: fj */
    public long f42651fj;

    /* JADX INFO: renamed from: fk */
    public String f42652fk;

    /* JADX INFO: renamed from: fo */
    public Runnable f42653fo;

    /* JADX INFO: renamed from: fy */
    public int f42654fy;

    /* JADX INFO: renamed from: g */
    public Runnable f42655g;

    /* JADX INFO: renamed from: gm */
    public float f42656gm;

    /* JADX INFO: renamed from: gn */
    public long f42657gn;

    /* JADX INFO: renamed from: gq */
    public C9517w f42658gq;

    /* JADX INFO: renamed from: gt */
    public WeakReference<View> f42659gt;

    /* JADX INFO: renamed from: h */
    public Runnable f42660h;

    /* JADX INFO: renamed from: hu */
    public ViewTreeObserver.OnGlobalLayoutListener f42661hu;

    /* JADX INFO: renamed from: hz */
    public InterfaceC9139dt f42662hz;

    /* JADX INFO: renamed from: i */
    public final String f42663i;

    /* JADX INFO: renamed from: if */
    public int f42664if;

    /* JADX INFO: renamed from: il */
    public boolean f42665il;

    /* JADX INFO: renamed from: jl */
    public int f42666jl;

    /* JADX INFO: renamed from: jq */
    public boolean f42667jq;

    /* JADX INFO: renamed from: jr */
    public int f42668jr;

    /* JADX INFO: renamed from: ju */
    public Runnable f42669ju;

    /* JADX INFO: renamed from: jw */
    public boolean f42670jw;

    /* JADX INFO: renamed from: k */
    public String f42671k;

    /* JADX INFO: renamed from: kd */
    public int f42672kd;

    /* JADX INFO: renamed from: kn */
    public Context f42673kn;

    /* JADX INFO: renamed from: l */
    public final Handler f42674l;

    /* JADX INFO: renamed from: lg */
    public C9509a f42675lg;

    /* JADX INFO: renamed from: ls */
    public long f42676ls;

    /* JADX INFO: renamed from: lw */
    public boolean f42677lw;

    /* JADX INFO: renamed from: lz */
    public String f42678lz;

    /* JADX INFO: renamed from: m */
    public String f42679m;

    /* JADX INFO: renamed from: mg */
    public int f42680mg;

    /* JADX INFO: renamed from: mj */
    public final String f42681mj;

    /* JADX INFO: renamed from: mp */
    public long f42682mp;

    /* JADX INFO: renamed from: mq */
    public InterfaceC9515t f42683mq;

    /* JADX INFO: renamed from: mv */
    public boolean f42684mv;

    /* JADX INFO: renamed from: my */
    public AbstractC9516vf f42685my;

    /* JADX INFO: renamed from: n */
    public long f42686n;

    /* JADX INFO: renamed from: o */
    public int f42687o;

    /* JADX INFO: renamed from: oi */
    public int f42688oi;

    /* JADX INFO: renamed from: or */
    public int f42689or;

    /* JADX INFO: renamed from: ot */
    public String f42690ot;

    /* JADX INFO: renamed from: ox */
    public JSONObject f42691ox;

    /* JADX INFO: renamed from: p */
    public boolean f42692p;

    /* JADX INFO: renamed from: pb */
    public String f42693pb;

    /* JADX INFO: renamed from: po */
    public long f42694po;

    /* JADX INFO: renamed from: pw */
    public boolean f42695pw;

    /* JADX INFO: renamed from: qa */
    public boolean f42696qa;

    /* JADX INFO: renamed from: r */
    public long f42697r;

    /* JADX INFO: renamed from: rx */
    public int f42698rx;

    /* JADX INFO: renamed from: s */
    public long f42699s;

    /* JADX INFO: renamed from: sh */
    public int f42700sh;

    /* JADX INFO: renamed from: st */
    public JSONObject f42701st;

    /* JADX INFO: renamed from: sx */
    public JSONObject f42702sx;

    /* JADX INFO: renamed from: t */
    public final String f42703t;

    /* JADX INFO: renamed from: tb */
    public int f42704tb;

    /* JADX INFO: renamed from: tc */
    public int f42705tc;

    /* JADX INFO: renamed from: td */
    public long f42706td;

    /* JADX INFO: renamed from: tn */
    public Set<String> f42707tn;

    /* JADX INFO: renamed from: to */
    public int f42708to;

    /* JADX INFO: renamed from: u */
    public String f42709u;

    /* JADX INFO: renamed from: ud */
    public float f42710ud;

    /* JADX INFO: renamed from: uh */
    public String f42711uh;

    /* JADX INFO: renamed from: uj */
    public int f42712uj;

    /* JADX INFO: renamed from: ut */
    public boolean f42713ut;

    /* JADX INFO: renamed from: v */
    public List<JSONObject> f42714v;

    /* JADX INFO: renamed from: vc */
    public int f42715vc;

    /* JADX INFO: renamed from: vf */
    public final String f42716vf;

    /* JADX INFO: renamed from: vi */
    public int f42717vi;

    /* JADX INFO: renamed from: w */
    public final String f42718w;

    /* JADX INFO: renamed from: we */
    public String f42719we;

    /* JADX INFO: renamed from: wh */
    public String f42720wh;

    /* JADX INFO: renamed from: wm */
    public float f42721wm;

    /* JADX INFO: renamed from: ww */
    public String f42722ww;

    /* JADX INFO: renamed from: x */
    public long f42723x;

    /* JADX INFO: renamed from: xj */
    public long f42724xj;

    /* JADX INFO: renamed from: xp */
    public int f42725xp;

    /* JADX INFO: renamed from: xz */
    public String f42726xz;

    /* JADX INFO: renamed from: y */
    public final Handler f42727y;

    /* JADX INFO: renamed from: yb */
    public String f42728yb;

    /* JADX INFO: renamed from: yf */
    public JSONObject f42729yf;

    /* JADX INFO: renamed from: yq */
    public boolean f42730yq;

    /* JADX INFO: renamed from: yz */
    public long f42731yz;

    /* JADX INFO: renamed from: z */
    public Runnable f42732z;

    /* JADX INFO: renamed from: com.byazt.pr.y$vf */
    public enum vf {
        LAND_PAGE,
        FEED,
        OTHER,
        FEED_AWEME
    }

    /* JADX INFO: renamed from: ju */
    public static /* synthetic */ int m45533ju(C9518y c9518y) {
        int i = c9518y.f42700sh;
        c9518y.f42700sh = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ int m45534l(C9518y c9518y) {
        int i = c9518y.f42688oi;
        c9518y.f42688oi = i + 1;
        return i;
    }

    private C9518y(Context context, InterfaceC9139dt interfaceC9139dt, InterfaceC9515t interfaceC9515t, AbstractC9516vf abstractC9516vf, vf vfVar, boolean z) {
        this.f42718w = "playable_stuck_check_ping";
        this.f42681mj = "playable_apply_media_permission_callback";
        this.f42727y = new Handler(Looper.getMainLooper());
        this.f42674l = new Handler(Looper.getMainLooper());
        this.f42696qa = true;
        this.f42639cz = true;
        this.f42667jq = true;
        this.f42716vf = "PL_sdk_playable_global_viewable";
        this.f42625a = "PL_sdk_page_screen_blank";
        this.f42703t = "PL_sdk_playable_destroy_analyze_summary";
        this.f42645dt = "PL_sdk_playable_hardware_dialog_cancel";
        this.f42663i = "PL_sdk_playable_hardware_dialog_setting";
        this.f42707tn = new HashSet(Arrays.asList("adInfo", "appInfo", "subscribe_app_ad", "download_app_ad"));
        this.f42635c = null;
        this.f42690ot = C7555a.AD_TAG_FEED;
        this.f42638cp = true;
        this.f42692p = true;
        this.f42646e = true;
        this.f42695pw = false;
        this.f42722ww = "";
        this.f42706td = 10L;
        this.f42731yz = 10L;
        this.f42680mg = 700;
        this.f42657gn = 0L;
        this.f42686n = 0L;
        this.f42697r = -1L;
        this.f42699s = -1L;
        this.f42724xj = -1L;
        this.f42651fj = -1L;
        this.f42694po = -1L;
        this.f42626ab = -1L;
        this.f42682mp = -1L;
        this.f42649f = "";
        this.f42679m = "";
        this.f42671k = "";
        this.f42633bp = "";
        this.f42688oi = 0;
        this.f42700sh = 0;
        this.f42730yq = false;
        this.f42648em = 0;
        this.f42664if = -1;
        this.f42668jr = 0;
        this.f42630b = 0;
        this.f42687o = 0;
        this.f42709u = null;
        this.f42629au = false;
        this.f42642dd = 0;
        this.f42725xp = 0;
        this.f42705tc = 0;
        this.f42643dg = 0;
        this.f42676ls = 0L;
        this.f42723x = 0L;
        this.f42640d = -2;
        this.f42689or = 0;
        this.f42715vc = 0;
        this.f42641da = 0;
        this.f42691ox = new JSONObject();
        this.f42636ce = new HashMap();
        this.f42702sx = new JSONObject();
        this.f42652fk = "";
        this.f42710ud = 0.0f;
        this.f42721wm = 0.0f;
        this.f42632bm = false;
        this.f42670jw = false;
        this.f42677lw = false;
        this.f42714v = new ArrayList();
        this.f42661hu = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.byazt.pr.y.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                try {
                    View view = (View) C9518y.this.f42659gt.get();
                    if (view == null) {
                        return;
                    }
                    C9518y.this.m45521a(view);
                } catch (Throwable th) {
                    C9514mj.m45500vf("PlayablePlugin", "onSizeChanged error", th);
                }
            }
        };
        this.f42640d = 0;
        this.f42644dh = vfVar;
        this.f42662hz = interfaceC9139dt;
        C9512g.m45490vf(interfaceC9139dt);
        if (!z) {
            m45607vf(interfaceC9139dt.getView());
        }
        m45542vf(context, interfaceC9515t, abstractC9516vf);
    }

    private C9518y(Context context, InterfaceC9139dt interfaceC9139dt, InterfaceC9515t interfaceC9515t, AbstractC9516vf abstractC9516vf, Set<String> set, vf vfVar, boolean z) {
        this(context, interfaceC9139dt, interfaceC9515t, abstractC9516vf, vfVar, z);
        this.f42707tn = set;
    }

    /* JADX INFO: renamed from: vf */
    private void m45542vf(Context context, InterfaceC9515t interfaceC9515t, AbstractC9516vf abstractC9516vf) {
        this.f42635c = UUID.randomUUID().toString();
        this.f42673kn = context;
        this.f42685my = abstractC9516vf;
        this.f42683mq = interfaceC9515t;
        C9511fo.m45487vf(abstractC9516vf);
        this.f42658gq = new C9517w(this);
        m45526fj();
    }

    /* JADX INFO: renamed from: fj */
    private void m45526fj() {
        this.f42675lg = new C9509a(this, this.f42680mg);
        this.f42655g = new Runnable() { // from class: com.byazt.pr.y.3
            @Override // java.lang.Runnable
            public void run() {
                if (C9518y.this.f42692p) {
                    C9518y.this.f42692p = false;
                    C9518y.this.f42727y.removeCallbacks(C9518y.this.f42653fo);
                    C9518y.this.m45605vf(2, "容器加载超时");
                }
            }
        };
        this.f42653fo = new Runnable() { // from class: com.byazt.pr.y.4
            @Override // java.lang.Runnable
            public void run() {
                if (C9518y.this.f42692p) {
                    C9518y.this.f42692p = false;
                    C9518y.this.f42727y.removeCallbacks(C9518y.this.f42655g);
                    C9518y.this.m45605vf(3, "JSSDK加载超时");
                }
            }
        };
        this.f42669ju = new Runnable() { // from class: com.byazt.pr.y.5
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                if (C9518y.this.f42662hz != null) {
                    C9518y.this.f42662hz.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.byazt.pr.y.5.1
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            if (C9518y.this.f42675lg != null) {
                                C9518y.this.f42675lg.m45478vf(System.currentTimeMillis());
                            }
                        }
                    });
                }
                if (C9518y.this.f42674l != null) {
                    C9518y.this.f42674l.postDelayed(this, 500L);
                }
            }
        };
        this.f42660h = new Runnable() { // from class: com.byazt.pr.y.6
            @Override // java.lang.Runnable
            public void run() {
                System.currentTimeMillis();
                C9518y.this.m45608vf("playable_stuck_check_ping", new JSONObject());
                if (C9518y.this.f42674l != null) {
                    C9518y.this.f42674l.postDelayed(this, 500L);
                }
            }
        };
        this.f42732z = new Runnable() { // from class: com.byazt.pr.y.7
            @Override // java.lang.Runnable
            public void run() {
                if (C9518y.this.f42723x <= 0) {
                    C9518y.this.m45553a(1, "点击热区卡死");
                } else {
                    if (C9518y.this.f42723x - C9518y.this.f42676ls <= C9518y.this.f42680mg) {
                        C9518y.this.m45571gn();
                        C9518y.this.f42676ls = 0L;
                        C9518y.this.f42723x = 0L;
                        return;
                    }
                    C9518y.this.m45553a(1, "点击热区卡死");
                }
            }
        };
    }

    /* JADX INFO: renamed from: fo */
    private boolean m45528fo(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("/union-fe/playable/") || str.contains("/union-fe-sg/playable/") || str.contains("/union-fe-i18n/playable/");
    }

    /* JADX INFO: renamed from: vf */
    public void m45607vf(View view) {
        if (view == null) {
            return;
        }
        try {
            this.f42659gt = new WeakReference<>(view);
            m45521a(view);
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.f42661hu);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "setViewForScreenSize error", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45521a(View view) {
        if (view == null) {
            return;
        }
        try {
            if (this.f42715vc == view.getWidth() && this.f42641da == view.getHeight()) {
                return;
            }
            this.f42715vc = view.getWidth();
            this.f42641da = view.getHeight();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.f42715vc);
            jSONObject.put("height", this.f42641da);
            m45608vf(MUSEvent.ON_RESIZE, jSONObject);
            this.f42691ox = jSONObject;
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "resetViewDataJsonByView error", th);
        }
    }

    public Context getContext() {
        return this.f42673kn;
    }

    /* JADX INFO: renamed from: vf */
    public C9518y m45602vf(String str, String str2) {
        this.f42636ce.put(str, str2);
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, String> m45604vf() {
        return this.f42636ce;
    }

    /* JADX INFO: renamed from: vf */
    public C9518y m45601vf(String str) {
        this.f42720wh = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9518y m45550a(String str) {
        this.f42650fc = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m45552a() {
        return this.f42701st;
    }

    /* JADX INFO: renamed from: t */
    public String m45593t() {
        return this.f42650fc;
    }

    /* JADX INFO: renamed from: dt */
    public String m45562dt() {
        return this.f42720wh;
    }

    /* JADX INFO: renamed from: t */
    public C9518y m45591t(String str) {
        this.f42726xz = str;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public String m45575i() {
        return this.f42726xz;
    }

    /* JADX INFO: renamed from: dt */
    public C9518y m45560dt(String str) {
        this.f42634bt = str;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public String m45611w() {
        return this.f42634bt;
    }

    /* JADX INFO: renamed from: vf */
    public C9518y m45603vf(boolean z) {
        this.f42627ac = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("endcard_mute", this.f42627ac);
            m45608vf("volumeChange", jSONObject);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "setIsMute error", th);
        }
        return this;
    }

    /* JADX INFO: renamed from: mj */
    public boolean m45583mj() {
        return this.f42627ac;
    }

    /* JADX INFO: renamed from: vf */
    public C9518y m45600vf(long j) {
        if (j <= 0) {
            this.f42706td = 10L;
        } else {
            this.f42706td = j;
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9518y m45549a(long j) {
        if (j <= 0) {
            this.f42731yz = 10L;
        } else {
            this.f42731yz = j;
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9518y m45551a(boolean z) {
        if (this.f42713ut == z) {
            return this;
        }
        this.f42713ut = z;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!this.f42713ut) {
                jSONObject.put("playable_background_show_type", this.f42725xp);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        m45595t(this.f42713ut ? "PL_sdk_viewable_true" : "PL_sdk_viewable_false", jSONObject);
        if (this.f42699s == -1 && this.f42713ut) {
            this.f42699s = System.currentTimeMillis();
            m45595t("PL_sdk_page_show", (JSONObject) null);
        }
        if (this.f42699s != -1 && !this.f42713ut && !this.f42632bm) {
            this.f42632bm = true;
        }
        if (this.f42713ut) {
            this.f42697r = System.currentTimeMillis();
        } else if (this.f42697r != -1) {
            this.f42657gn += System.currentTimeMillis() - this.f42697r;
            this.f42697r = -1L;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("viewStatus", this.f42713ut);
            m45608vf("viewableChange", jSONObject2);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "setViewable error", th);
        }
        if (this.f42713ut) {
            m45571gn();
        } else {
            m45584n();
        }
        return this;
    }

    /* JADX INFO: renamed from: y */
    public boolean m45618y() {
        return this.f42713ut;
    }

    /* JADX INFO: renamed from: t */
    public C9518y m45592t(boolean z) {
        this.f42665il = z;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.f42665il);
            m45608vf("change_playable_click", jSONObject);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "setPlayableClick error", th);
        }
        return this;
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m45568g() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("send_click", this.f42665il);
            return jSONObject;
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "getPlayableClickStatus error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: fo */
    public Set<String> m45566fo() {
        Set<String> setM45517vf = this.f42658gq.m45517vf();
        Set<String> set = this.f42707tn;
        if (set == null || set.size() <= 0) {
            return setM45517vf;
        }
        HashSet hashSet = new HashSet();
        for (String str : setM45517vf) {
            if (!this.f42707tn.contains(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: z */
    public JSONObject m45620z() {
        try {
            boolean zM45498vf = C9513i.m45498vf(this.f42673kn, "android.permission.RECORD_AUDIO");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zM45498vf);
            return jSONObject;
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: l */
    public JSONObject m45578l() {
        try {
            boolean zM45498vf = C9513i.m45498vf(this.f42673kn, "android.permission.CAMERA");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("result", zM45498vf);
            return jSONObject;
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: ju */
    public JSONObject m45577ju() {
        boolean zM45498vf;
        boolean zM45498vf2;
        try {
            boolean z = true;
            if (Build.VERSION.SDK_INT >= 33) {
                zM45498vf = C9513i.m45498vf(this.f42673kn, PermissionConfig.READ_MEDIA_IMAGES);
                zM45498vf2 = true;
            } else {
                zM45498vf = C9513i.m45498vf(this.f42673kn, "android.permission.READ_EXTERNAL_STORAGE");
                zM45498vf2 = C9513i.m45498vf(this.f42673kn, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isHasRead", zM45498vf);
            jSONObject.put("isHasWrite", zM45498vf2);
            if (!zM45498vf || !zM45498vf2) {
                z = false;
            }
            jSONObject.put("result", z);
            return jSONObject;
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "getCameraPermission error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45609vf(JSONObject jSONObject) {
        if (this.f42685my != null) {
            m45579lg();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45556a(JSONObject jSONObject) {
        int iOptInt = 0;
        if (jSONObject != null) {
            iOptInt = jSONObject.optInt("resource_type", 0);
            C9513i.f42549t = jSONObject.optInt("video_min_duration", 1);
            C9513i.f42543dt = jSONObject.optInt("video_max_duration", 20);
            C9513i.f42546i = Math.min(jSONObject.optLong("video_max_size", 15360L), 15360L);
        }
        if (this.f42685my != null) {
            m45599vf(iOptInt);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m45596t(JSONObject jSONObject) {
        AbstractC9516vf abstractC9516vf = this.f42685my;
        if (abstractC9516vf == null || abstractC9516vf.m45505vf(jSONObject) || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("resource_base64");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        int iOptInt = jSONObject.optInt("resource_type", -1);
        String strOptString2 = jSONObject.optString("resource_name", "playable_media");
        if (iOptInt == 1) {
            m45554a(strOptString2, strOptString);
        } else if (iOptInt == 2) {
            m45594t(strOptString2, strOptString);
        }
    }

    /* JADX INFO: renamed from: dt */
    public void m45564dt(JSONObject jSONObject) {
        if (this.f42685my != null) {
            try {
                jSONObject.optBoolean("isPrevent", false);
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public JSONObject m45572h() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_type", this.f42644dh.ordinal());
            jSONObject.put("safe_area_top_height", this.f42710ud);
            jSONObject.put("safe_area_bottom_height", this.f42721wm);
            jSONObject.put("playable_enter_from", this.f42630b);
            jSONObject.put("playable_retry_count", this.f42668jr);
            jSONObject.put("playable_card_session", this.f42649f);
            jSONObject.put("playable_video_session", this.f42679m);
            jSONObject.put("playable_network_type", m45588qa());
            jSONObject.put("aweme_id", this.f42633bp);
            return jSONObject;
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "playableInfo error", th);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: lg */
    public Intent m45579lg() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File fileM45493vf = C9513i.m45493vf();
        if (fileM45493vf == null) {
            return null;
        }
        intent.putExtra("output", FileProvider.getUriForFile(this.f42673kn, this.f42673kn.getPackageName() + ".playable.fileProvider", fileM45493vf));
        return intent;
    }

    /* JADX INFO: renamed from: vf */
    public Intent m45599vf(int i) {
        Intent intent = new Intent("android.intent.action.PICK");
        if (i == 0) {
            intent.setType("*/*");
        } else if (i == 1) {
            intent.setType(SelectMimeType.SYSTEM_IMAGE);
        } else if (i == 2) {
            intent.setType("video/mp4");
        } else {
            intent.setType("*/*");
        }
        return intent;
    }

    /* JADX INFO: renamed from: vf */
    public void m45608vf(String str, JSONObject jSONObject) {
        InterfaceC9515t interfaceC9515t = this.f42683mq;
        if (interfaceC9515t != null) {
            interfaceC9515t.mo29914vf(str, jSONObject);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m45554a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            Toast.makeText(this.f42673kn, "照片保存失败", 0).show();
            return;
        }
        Bitmap bitmapM45491a = C9513i.m45491a(str2);
        if (bitmapM45491a != null) {
            MediaStore.Images.Media.insertImage(this.f42673kn.getContentResolver(), bitmapM45491a, str, "");
            Toast.makeText(this.f42673kn, "照片已保存到相册", 0).show();
        } else {
            Toast.makeText(this.f42673kn, "照片保存失败", 0).show();
        }
    }

    /* JADX INFO: renamed from: t */
    public void m45594t(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str2)) {
            Toast.makeText(this.f42673kn, "视频保存失败", 0).show();
            return;
        }
        File fileM45495vf = C9513i.m45495vf(str, str2);
        if (fileM45495vf == null || !fileM45495vf.exists()) {
            Toast.makeText(this.f42673kn, "视频保存失败", 0).show();
            return;
        }
        Uri uriFromFile = Uri.fromFile(fileM45495vf);
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(uriFromFile);
        this.f42673kn.sendBroadcast(intent);
        Toast.makeText(this.f42673kn, "视频已保存到相册", 0).show();
    }

    /* JADX INFO: renamed from: qa */
    public String m45588qa() {
        AbstractC9516vf abstractC9516vf;
        if (TextUtils.isEmpty(this.f42671k) && (abstractC9516vf = this.f42685my) != null) {
            this.f42671k = abstractC9516vf.mo29912dt().toString();
        }
        return this.f42671k;
    }

    /* JADX INFO: renamed from: cz */
    public AbstractC9516vf m45559cz() {
        return this.f42685my;
    }

    /* JADX INFO: renamed from: jq */
    public JSONObject m45576jq() {
        if (this.f42691ox.isNull("width")) {
            View view = this.f42659gt.get();
            if (view == null) {
                return this.f42691ox;
            }
            m45521a(view);
        }
        return this.f42691ox;
    }

    /* JADX INFO: renamed from: tn */
    public JSONObject m45598tn() {
        return this.f42702sx;
    }

    /* JADX INFO: renamed from: i */
    public C9518y m45574i(JSONObject jSONObject) {
        this.f42702sx = jSONObject;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C9518y m45573i(String str) {
        int iIndexOf;
        String strDecode;
        this.f42652fk = str;
        try {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                m45548a(0);
                if (str != null && (iIndexOf = str.indexOf("?")) != -1) {
                    str = str.substring(0, iIndexOf);
                }
            } else {
                String host = uri.getHost();
                if ("webview".equalsIgnoreCase(host) || (host != null && host.contains("webview"))) {
                    m45548a(0);
                    String queryParameter = uri.getQueryParameter("url");
                    if (!TextUtils.isEmpty(queryParameter) && (strDecode = Uri.decode(queryParameter)) != null) {
                        int iIndexOf2 = strDecode.indexOf("?");
                        str = iIndexOf2 != -1 ? strDecode.substring(0, iIndexOf2) : strDecode;
                    }
                } else if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                    if (this.f42640d == -1) {
                        m45548a(2);
                    } else {
                        m45548a(1);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        this.f42711uh = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9518y m45548a(int i) {
        this.f42640d = i;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public C9518y m45561dt(boolean z) {
        this.f42646e = z;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m45557c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("devicePixelRatio", this.f42656gm);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("width", this.f42654fy);
            jSONObject2.put("height", this.f42647ef);
            jSONObject.put("screen", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("x", this.f42708to);
            jSONObject3.put("y", this.f42637cm);
            jSONObject3.put("width", this.f42717vi);
            jSONObject3.put("height", this.f42666jl);
            jSONObject.put("webview", jSONObject3);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("x", this.f42712uj);
            jSONObject4.put("y", this.f42672kd);
            jSONObject4.put("width", this.f42704tb);
            jSONObject4.put("height", this.f42698rx);
            jSONObject.put("visible", jSONObject4);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "getViewport error", th);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: ot */
    public void m45585ot() {
        AbstractC9516vf abstractC9516vf = this.f42685my;
        if (abstractC9516vf != null) {
            abstractC9516vf.mo45503vf();
        }
    }

    /* JADX INFO: renamed from: cp */
    public void m45558cp() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f42694po > 0) {
                jSONObject.put("playable_material_interactable_duration", System.currentTimeMillis() - this.f42694po);
            } else {
                jSONObject.put("playable_material_interactable_duration", 0L);
            }
            if (this.f42724xj > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f42724xj;
                this.f42682mp = jCurrentTimeMillis;
                jSONObject.put("playable_material_interactable_load_duration", jCurrentTimeMillis);
            } else {
                jSONObject.put("playable_material_interactable_load_duration", 0L);
            }
            m45595t("PL_sdk_material_interactable", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: w */
    public void m45613w(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f42709u = jSONObject.optString("section");
        }
    }

    /* JADX INFO: renamed from: p */
    public void m45586p() {
        this.f42664if = 2;
    }

    /* JADX INFO: renamed from: e */
    public void m45565e() {
        this.f42629au = true;
    }

    /* JADX INFO: renamed from: pw */
    public void m45587pw() {
        if (this.f42685my != null) {
            vf vfVar = vf.LAND_PAGE;
        }
    }

    /* JADX INFO: renamed from: ww */
    public void m45614ww() {
        if (this.f42685my != null) {
            vf vfVar = vf.LAND_PAGE;
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m45582mj(JSONObject jSONObject) {
        this.f42729yf = jSONObject;
        this.f42687o++;
        m45584n();
        this.f42727y.removeCallbacks(this.f42732z);
        if (this.f42646e) {
            this.f42626ab = System.currentTimeMillis();
            this.f42676ls = System.currentTimeMillis();
            this.f42723x = 0L;
            int i = this.f42640d;
            if (i == 0) {
                InterfaceC9139dt interfaceC9139dt = this.f42662hz;
                if (interfaceC9139dt != null) {
                    interfaceC9139dt.evaluateJavascript("javascript:typeof playable_callJS === 'function' && playable_callJS()", new ValueCallback<String>() { // from class: com.byazt.pr.y.8
                        @Override // android.webkit.ValueCallback
                        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                        public void onReceiveValue(String str) {
                            C9518y.this.f42723x = System.currentTimeMillis();
                        }
                    });
                }
            } else if (i == 1 || i == 2) {
                m45608vf("playable_stuck_check_ping", new JSONObject());
            }
            this.f42727y.postDelayed(this.f42732z, this.f42680mg);
        }
    }

    /* JADX INFO: renamed from: td */
    public void m45597td() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f42694po > 0) {
                jSONObject.put("playable_material_first_frame_show_duration", System.currentTimeMillis() - this.f42694po);
            } else {
                jSONObject.put("playable_material_first_frame_show_duration", 0L);
            }
            if (this.f42724xj > 0) {
                jSONObject.put("playable_material_first_frame_load_duration", System.currentTimeMillis() - this.f42724xj);
            } else {
                jSONObject.put("playable_material_first_frame_load_duration", 0L);
            }
            m45595t("PL_sdk_material_first_frame_show", jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: y */
    public void m45617y(JSONObject jSONObject) {
        m45553a(2, jSONObject != null ? jSONObject.optString(MUSAppMonitor.ERROR_MSG, "素材直接调用端上异常兜底蒙层") : "素材直接调用端上异常兜底蒙层");
    }

    /* JADX INFO: renamed from: yz */
    public void m45619yz() {
        C9509a c9509a;
        this.f42723x = System.currentTimeMillis();
        int i = this.f42640d;
        if ((i == 1 || i == 2) && (c9509a = this.f42675lg) != null) {
            c9509a.m45478vf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: renamed from: g */
    public JSONObject m45569g(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt == 1) {
            return m45620z();
        }
        if (iOptInt != 2) {
            return iOptInt != 3 ? jSONObject2 : m45577ju();
        }
        return m45578l();
    }

    /* JADX INFO: renamed from: fo */
    public JSONObject m45567fo(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new JSONObject();
        }
        int iOptInt = jSONObject.optInt("type", 0);
        JSONObject jSONObject2 = new JSONObject();
        if (iOptInt == 1) {
            jSONObject2.put("result", C9513i.m45492a(this.f42673kn, "android.permission.RECORD_AUDIO"));
        } else {
            if (iOptInt != 2) {
                if (iOptInt == 3) {
                    jSONObject2.put("result", C9513i.m45496vf(this.f42673kn));
                }
                return jSONObject2;
            }
            jSONObject2.put("result", C9513i.m45492a(this.f42673kn, "android.permission.CAMERA"));
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: w */
    public void m45612w(String str) {
        int i;
        int i2;
        this.f42689or = 1;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f42724xj = jCurrentTimeMillis;
            long j = this.f42699s;
            jSONObject.put("playable_page_show_duration", j != -1 ? jCurrentTimeMillis - j : 0L);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "reportUrlLoadStart error", th);
        }
        m45595t("PL_sdk_html_load_start", jSONObject);
        if (this.f42638cp && ((i = this.f42640d) == 0 || i == 1 || i == 2)) {
            this.f42727y.postDelayed(this.f42655g, this.f42706td * 1000);
            if (m45528fo(this.f42711uh) || (i2 = this.f42640d) == 1 || i2 == 2) {
                this.f42727y.postDelayed(this.f42653fo, this.f42731yz * 1000);
            }
            this.f42638cp = false;
        }
        if (this.f42639cz) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                StringBuffer stringBuffer2 = new StringBuffer();
                StringBuffer stringBuffer3 = new StringBuffer();
                if (C9513i.m45497vf(this.f42673kn, C9513i.f42547l)) {
                    stringBuffer.append("Microphone_");
                    stringBuffer2.append("1");
                    if (C9513i.m45492a(this.f42673kn, "android.permission.RECORD_AUDIO")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C9513i.m45497vf(this.f42673kn, C9513i.f42553z)) {
                    stringBuffer.append("Magetometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C9513i.m45497vf(this.f42673kn, C9513i.f42544fo)) {
                    stringBuffer.append("Accelerometer_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C9513i.m45497vf(this.f42673kn, C9513i.f42545g)) {
                    stringBuffer.append("Gyro_");
                    stringBuffer2.append("1");
                    stringBuffer3.append("1");
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C9513i.m45497vf(this.f42673kn, C9513i.f42552y)) {
                    stringBuffer.append("Camera_");
                    stringBuffer2.append("1");
                    if (C9513i.m45492a(this.f42673kn, "android.permission.CAMERA")) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                if (C9513i.m45497vf(this.f42673kn, C9513i.f42548mj)) {
                    stringBuffer.append("Photo");
                    stringBuffer2.append("1");
                    if (C9513i.m45496vf(this.f42673kn)) {
                        stringBuffer3.append("1");
                    } else {
                        stringBuffer3.append("0");
                    }
                } else {
                    stringBuffer2.append("0");
                    stringBuffer3.append("0");
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_available_hardware_name", stringBuffer.toString());
                jSONObject2.put("playable_available_hardware_code", stringBuffer2.toString());
                jSONObject2.put("playable_available_hardware_auth_code", stringBuffer3.toString());
                m45595t("PL_sdk_hardware_detect", jSONObject2);
                this.f42639cz = false;
            } catch (Throwable th2) {
                C9514mj.m45500vf("PlayablePlugin", "Hardware detect error", th2);
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    public void m45581mj(String str) {
        InterfaceC9139dt interfaceC9139dt;
        this.f42689or = 2;
        this.f42728yb = str;
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f42651fj = jCurrentTimeMillis;
            long j = this.f42724xj;
            jSONObject.put("playable_html_load_start_duration", j != -1 ? jCurrentTimeMillis - j : 0L);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "reportUrlLoadFinish error", th);
        }
        m45595t("PL_sdk_html_load_finish", jSONObject);
        this.f42727y.removeCallbacks(this.f42655g);
        try {
            if (this.f42640d == 0) {
                if (this.f42696qa && (interfaceC9139dt = this.f42662hz) != null) {
                    this.f42696qa = false;
                    interfaceC9139dt.evaluateJavascript(m45615xj(), new ValueCallback<String>() { // from class: com.byazt.pr.y.9
                        @Override // android.webkit.ValueCallback
                        public /* bridge */ /* synthetic */ void onReceiveValue(String str2) {
                        }
                    });
                }
                m45571gn();
            }
        } catch (Throwable th2) {
            C9514mj.m45500vf("PlayablePlugin", "crashMonitor error", th2);
        }
    }

    /* JADX INFO: renamed from: mg */
    public void m45580mg() {
        this.f42727y.removeCallbacks(this.f42655g);
        this.f42727y.removeCallbacks(this.f42653fo);
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f42724xj > 0) {
                jSONObject.put("playable_jssdk_load_success_duration", System.currentTimeMillis() - this.f42724xj);
            } else {
                jSONObject.put("playable_jssdk_load_success_duration", 0L);
            }
            m45595t("PL_sdk_jssdk_load_success", jSONObject);
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: z */
    public void m45621z(JSONObject jSONObject) {
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("success", true);
            if (zOptBoolean) {
                this.f42689or = 3;
                m45571gn();
            } else {
                this.f42689or = -2;
            }
            if (zOptBoolean || !this.f42692p) {
                return;
            }
            this.f42692p = false;
            this.f42727y.removeCallbacks(this.f42655g);
            this.f42727y.removeCallbacks(this.f42653fo);
            m45605vf(4, "素材渲染失败");
        }
    }

    /* JADX INFO: renamed from: t */
    private void m45538t(int i, String str) {
        AbstractC9516vf abstractC9516vf = this.f42685my;
        if (abstractC9516vf != null) {
            abstractC9516vf.mo45504vf(i, str);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45605vf(int i, String str) {
        m45584n();
        m45538t(i, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "reportRenderFatal error", th);
        }
        m45595t("PL_sdk_global_faild", jSONObject);
    }

    /* JADX INFO: renamed from: a */
    public void m45553a(int i, String str) {
        this.f42664if = i;
        if (this.f42729yf == null) {
            this.f42729yf = new JSONObject();
        }
        try {
            this.f42729yf.put("playable_stuck_type", i);
            this.f42729yf.put("playable_stuck_reason", str);
            if (this.f42626ab > 0) {
                this.f42729yf.put("playable_stuck_duration", System.currentTimeMillis() - this.f42626ab);
            } else {
                this.f42729yf.put("playable_stuck_duration", 0L);
            }
        } catch (Throwable unused) {
        }
        m45595t("PL_sdk_page_stuck", this.f42729yf);
        m45584n();
        if (this.f42685my == null || i != 2) {
            return;
        }
        this.f42729yf = new JSONObject();
    }

    /* JADX INFO: renamed from: a */
    public void m45555a(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m45532i(str, jSONObject);
    }

    /* JADX INFO: renamed from: dt */
    private String m45525dt(String str, String str2) {
        String queryParameter;
        String queryParameter2;
        if (TextUtils.isEmpty(this.f42678lz) && !TextUtils.isEmpty(this.f42652fk)) {
            Uri uri = Uri.parse(this.f42652fk);
            String host = uri.getHost();
            if ("lynxview".equalsIgnoreCase(host) || (host != null && host.contains("lynxview"))) {
                queryParameter = uri.getQueryParameter("surl");
                queryParameter2 = uri.getQueryParameter("playable_hash");
            } else {
                queryParameter = "";
                queryParameter2 = "";
            }
            Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme(uri.getScheme()).authority(host).appendQueryParameter("surl", queryParameter);
            if (!TextUtils.isEmpty(queryParameter2)) {
                builderAppendQueryParameter.appendQueryParameter("playable_hash", queryParameter2);
            }
            this.f42678lz = builderAppendQueryParameter.toString();
        }
        return this.f42678lz;
    }

    /* JADX INFO: renamed from: i */
    private String m45531i(String str, String str2) {
        String str3 = String.format("rubeex://playable-minigamelite?id=%1s&schema=%2s", str, Uri.encode(str2));
        this.f42711uh = str3;
        return str3;
    }

    /* JADX INFO: renamed from: po */
    private void m45536po() {
        String str;
        if (this.f42702sx == null || (str = this.f42711uh) == null || str.contains("/cid_")) {
            return;
        }
        String strOptString = this.f42702sx.optString(InnoMain.INNO_KEY_CID);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String host = Uri.parse(this.f42711uh).getHost();
        if (TextUtils.isEmpty(host)) {
            this.f42711uh += "/cid_" + strOptString;
            return;
        }
        this.f42711uh = this.f42711uh.replace(host, host + "/cid_" + strOptString);
    }

    /* JADX INFO: renamed from: i */
    private void m45532i(String str, JSONObject jSONObject) {
        try {
            int i = this.f42640d;
            if (i == 0) {
                if (this.f42644dh != vf.LAND_PAGE && !m45528fo(this.f42711uh)) {
                    m45536po();
                }
                jSONObject.put("playable_url", this.f42711uh);
            } else if (i == 3 || i == 4) {
                jSONObject.put("playable_url", m45531i(this.f42693pb, this.f42628ag));
            } else if (i == 1 || i == 2) {
                jSONObject.put("playable_url", m45525dt(this.f42719we, this.f42631bh));
            }
            jSONObject.put("playable_render_type", this.f42640d);
            if (this.f42685my != null && this.f42640d == 0 && this.f42644dh == vf.LAND_PAGE) {
                m45528fo(this.f42711uh);
            }
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    public void m45595t(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (!this.f42730yq && this.f42700sh > 0) {
                this.f42730yq = true;
            }
            jSONObject.put("playable_event", str);
            jSONObject.put("playable_ts", System.currentTimeMillis());
            jSONObject.put("playable_viewable", this.f42713ut);
            jSONObject.put("playable_session_id", this.f42635c);
            int i = this.f42640d;
            if (i == 0) {
                if (this.f42644dh != vf.LAND_PAGE && !m45528fo(this.f42711uh)) {
                    m45536po();
                }
                jSONObject.put("playable_url", this.f42711uh);
            } else if (i == 3 || i == 4) {
                jSONObject.put("playable_url", m45531i(this.f42693pb, this.f42628ag));
            } else if (i == 1 || i == 2) {
                jSONObject.put("playable_url", m45525dt(this.f42719we, this.f42631bh));
            }
            jSONObject.put("playable_full_url", this.f42652fk);
            jSONObject.put("playable_replay_count", this.f42648em);
            jSONObject.put("playable_is_prerender", this.f42684mv);
            jSONObject.put("playable_is_preload", this.f42730yq);
            jSONObject.put("playable_render_type", this.f42640d);
            jSONObject.put("playable_scenes_type", this.f42644dh.ordinal());
            String str2 = "";
            jSONObject.put("playable_gecko_key", TextUtils.isEmpty(this.f42719we) ? "" : this.f42719we);
            if (!TextUtils.isEmpty(this.f42631bh)) {
                str2 = this.f42631bh;
            }
            jSONObject.put("playable_gecko_channel", str2);
            jSONObject.put("playable_sdk_version", "6.5.1");
            jSONObject.put("playable_minigamelite_id", this.f42693pb);
            jSONObject.put("playable_minigamelite_schema", this.f42628ag);
            jSONObject.put("playable_is_debug", this.f42670jw);
            jSONObject.put("playable_retry_count", this.f42668jr);
            jSONObject.put("playable_enter_from", this.f42630b);
            jSONObject.put("playable_sequence", this.f42687o);
            jSONObject.put("playable_current_section", this.f42709u);
            jSONObject.put("is_playable_finish", this.f42629au);
            jSONObject.put("playable_card_session", this.f42649f);
            jSONObject.put("playable_video_session", this.f42679m);
            jSONObject.put("playable_network_type", m45588qa());
            jSONObject.put("playable_lynx_version", this.f42722ww);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject);
            jSONObject2.put("tag", this.f42690ot);
            jSONObject2.put("nt", 4);
            jSONObject2.put("category", BaseConstants.CATEGORY_UMENG);
            jSONObject2.put(BaseConstants.EVENT_LABEL_IS_AD_EVENT, "1");
            jSONObject2.put("refer", "playable");
            jSONObject2.put("value", this.f42702sx.opt(InnoMain.INNO_KEY_CID));
            jSONObject2.put("log_extra", this.f42702sx.opt("log_extra"));
            int i2 = this.f42640d;
            if (i2 != -1 && i2 != -2) {
                if (this.f42685my != null) {
                    List<JSONObject> list = this.f42714v;
                    if (list != null && !list.isEmpty()) {
                        Iterator<JSONObject> it = this.f42714v.iterator();
                        while (it.hasNext()) {
                            JSONObject jSONObjectOptJSONObject = it.next().optJSONObject(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject.put("playable_render_type", this.f42640d);
                                jSONObjectOptJSONObject.put("playable_url", this.f42711uh);
                            }
                        }
                        this.f42714v.clear();
                    }
                    if (this.f42640d == 0 && this.f42644dh == vf.LAND_PAGE) {
                        m45528fo(this.f42711uh);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.f42714v == null) {
                this.f42714v = new ArrayList();
            }
            this.f42714v.add(jSONObject2);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "reportEvent error", th);
        }
    }

    /* JADX INFO: renamed from: y */
    public void m45616y(String str) {
        this.f42727y.post(new Runnable() { // from class: com.byazt.pr.y.10
            @Override // java.lang.Runnable
            public void run() {
                C9518y.m45534l(C9518y.this);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public void m45570g(String str) {
        this.f42727y.post(new Runnable() { // from class: com.byazt.pr.y.2
            @Override // java.lang.Runnable
            public void run() {
                C9518y.m45533ju(C9518y.this);
            }
        });
    }

    /* JADX INFO: renamed from: gn */
    public void m45571gn() {
        if (this.f42646e) {
            this.f42626ab = System.currentTimeMillis();
            if (this.f42644dh == vf.FEED_AWEME) {
                if (this.f42713ut && this.f42689or == 3) {
                    C9509a c9509a = this.f42675lg;
                    if (c9509a != null && c9509a.m45475a()) {
                        m45523ab();
                        return;
                    } else {
                        if (this.f42675lg == null) {
                            this.f42675lg = new C9509a(this, this.f42680mg);
                            m45523ab();
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            if (this.f42713ut && this.f42689or == 2) {
                C9509a c9509a2 = this.f42675lg;
                if (c9509a2 != null && c9509a2.m45475a()) {
                    m45523ab();
                } else if (this.f42675lg == null) {
                    this.f42675lg = new C9509a(this, this.f42680mg);
                    m45523ab();
                }
            }
        }
    }

    /* JADX INFO: renamed from: ab */
    private void m45523ab() {
        Runnable runnable;
        Runnable runnable2;
        this.f42675lg.m45478vf(System.currentTimeMillis());
        Handler handler = this.f42674l;
        if (handler != null) {
            int i = this.f42640d;
            if (i == 0 && (runnable2 = this.f42669ju) != null) {
                handler.post(runnable2);
            } else if ((i == 1 || i == 2) && (runnable = this.f42660h) != null) {
                handler.post(runnable);
            }
            this.f42675lg.m45477vf(500);
        }
    }

    /* JADX INFO: renamed from: n */
    public void m45584n() {
        try {
            C9509a c9509a = this.f42675lg;
            if (c9509a != null) {
                c9509a.m45476vf();
            }
            Handler handler = this.f42674l;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: r */
    public void m45589r() {
        this.f42715vc = 0;
        this.f42641da = 0;
        this.f42656gm = 0.0f;
        this.f42654fy = 0;
        this.f42647ef = 0;
        this.f42637cm = 0;
        this.f42708to = 0;
        this.f42717vi = 0;
        this.f42666jl = 0;
        this.f42672kd = 0;
        this.f42712uj = 0;
        this.f42704tb = 0;
        this.f42698rx = 0;
    }

    /* JADX INFO: renamed from: s */
    public void m45590s() {
        if (this.f42677lw) {
            return;
        }
        this.f42677lw = true;
        this.f42686n = 0L;
        this.f42639cz = true;
        m45589r();
        try {
            View view = this.f42659gt.get();
            if (view != null) {
                view.getViewTreeObserver().removeOnGlobalLayoutListener(this.f42661hu);
            }
        } catch (Throwable unused) {
        }
        try {
            this.f42658gq.m45516a();
        } catch (Throwable unused2) {
        }
        try {
            C9509a c9509a = this.f42675lg;
            if (c9509a != null) {
                c9509a.m45476vf();
                this.f42675lg = null;
            }
            Handler handler = this.f42674l;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (!TextUtils.isEmpty(this.f42711uh)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("playable_all_times", this.f42688oi);
                jSONObject.put("playable_hit_times", this.f42700sh);
                int i = this.f42688oi;
                if (i > 0) {
                    jSONObject.put("playable_hit_ratio", ((double) this.f42700sh) / (((double) i) * 1.0d));
                } else {
                    jSONObject.put("playable_hit_ratio", 0);
                }
                m45595t("PL_sdk_preload_times", jSONObject);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (!TextUtils.isEmpty(this.f42711uh)) {
                if (this.f42697r != -1) {
                    this.f42657gn += System.currentTimeMillis() - this.f42697r;
                    this.f42697r = -1L;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("playable_user_play_duration", this.f42657gn);
                m45595t("PL_sdk_user_play_duration", jSONObject2);
            }
        } catch (Throwable unused5) {
        }
        this.f42727y.removeCallbacks(this.f42655g);
        this.f42727y.removeCallbacks(this.f42653fo);
        this.f42727y.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: vf */
    public void m45606vf(int i, String str, String str2) {
        this.f42689or = -1;
        this.f42728yb = str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_code", i);
            jSONObject.put("playable_msg", str);
            jSONObject.put("playable_fail_url", str2);
        } catch (Throwable th) {
            C9514mj.m45500vf("PlayablePlugin", "onWebReceivedError error", th);
        }
        m45595t("PL_sdk_html_load_error", jSONObject);
        if (this.f42692p) {
            this.f42692p = false;
            this.f42727y.removeCallbacks(this.f42655g);
            this.f42727y.removeCallbacks(this.f42653fo);
            m45605vf(1, "容器加载失败");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m45610vf(boolean z, String str, int i) {
        if (z) {
            this.f42689or = -1;
            this.f42728yb = str;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("playable_code", i);
                jSONObject.put("playable_msg", "url load error");
                jSONObject.put("playable_fail_url", str);
            } catch (Throwable th) {
                C9514mj.m45500vf("PlayablePlugin", "onWebReceivedHttpError error", th);
            }
            m45595t("PL_sdk_html_load_error", jSONObject);
            if (this.f42692p) {
                this.f42692p = false;
                this.f42727y.removeCallbacks(this.f42655g);
                this.f42727y.removeCallbacks(this.f42653fo);
                m45605vf(1, "容器加载失败");
            }
        }
    }

    /* JADX INFO: renamed from: xj */
    public String m45615xj() {
        return "function playable_callJS(){return \"Android调用了JS的callJS方法\";}";
    }

    /* JADX INFO: renamed from: dt */
    public JSONObject m45563dt(String str, JSONObject jSONObject) {
        System.currentTimeMillis();
        JSONObject jSONObjectM45518vf = this.f42658gq.m45518vf(str, jSONObject);
        if (C9514mj.m45501vf()) {
            System.currentTimeMillis();
        }
        return jSONObjectM45518vf;
    }

    /* JADX INFO: renamed from: vf */
    public static C9518y m45540vf(Context context, InterfaceC9139dt interfaceC9139dt, InterfaceC9515t interfaceC9515t, AbstractC9516vf abstractC9516vf, Set<String> set, vf vfVar, boolean z) {
        if (interfaceC9139dt == null || interfaceC9515t == null || abstractC9516vf == null) {
            return null;
        }
        return new C9518y(context, interfaceC9139dt, interfaceC9515t, abstractC9516vf, set, vfVar, z);
    }
}

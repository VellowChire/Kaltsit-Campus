package com.byazt.p806zc;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7120wh;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8569g;
import com.byazt.p468js.C8575y;
import com.byazt.p500lg.AbstractC8789vf;
import com.byazt.p500lg.C8790w;
import com.byazt.p505ln.C8805a;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11134ot;
import com.byazt.p817zn.C11136po;
import com.byazt.uwb.C10277dt;
import com.byazt.uwb.InterfaceC10278fo;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.zc.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_ENHANCE, 73})
public class C11052i {

    /* JADX INFO: renamed from: mj */
    public static volatile boolean f50670mj = false;

    /* JADX INFO: renamed from: a */
    public final Context f50671a;

    /* JADX INFO: renamed from: dt */
    public String f50672dt;

    /* JADX INFO: renamed from: fo */
    public Map<String, Object> f50673fo;

    /* JADX INFO: renamed from: g */
    public final boolean f50674g;

    /* JADX INFO: renamed from: i */
    public boolean f50675i;

    /* JADX INFO: renamed from: t */
    public int f50676t;

    /* JADX INFO: renamed from: vf */
    public Toast f50677vf;

    /* JADX INFO: renamed from: w */
    public C7120wh f50678w;

    /* JADX INFO: renamed from: y */
    public final InterfaceC10278fo f50679y;

    /* JADX INFO: renamed from: com.byazt.zc.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo35816vf();

        /* JADX INFO: renamed from: vf */
        void mo35817vf(AbstractC8789vf abstractC8789vf);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m53944vf() {
        return f50670mj;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53943vf(boolean z) {
        f50670mj = z;
    }

    public C11052i(InterfaceC10278fo interfaceC10278fo, Context context, boolean z) {
        this.f50679y = interfaceC10278fo;
        this.f50671a = context;
        this.f50674g = z;
    }

    /* JADX INFO: renamed from: vf */
    public C11052i m53950vf(String str) {
        this.f50672dt = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C11052i m53949vf(int i) {
        this.f50676t = i;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C11052i m53948a(boolean z) {
        this.f50675i = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C11052i m53951vf(Map<String, Object> map) {
        this.f50673fo = map;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m53952vf(vf vfVar) {
        if (this.f50678w == null) {
            InterfaceC10278fo interfaceC10278fo = this.f50679y;
            this.f50678w = interfaceC10278fo != null ? interfaceC10278fo.mo28112A_() : null;
        }
        if (this.f50678w == null) {
            return false;
        }
        if (this.f50674g) {
            InterfaceC10278fo interfaceC10278fo2 = this.f50679y;
            if (interfaceC10278fo2 instanceof C10277dt) {
                return m53945vf(((C10277dt) interfaceC10278fo2).m50294fo(), vfVar);
            }
        }
        return m53930a(vfVar);
    }

    /* JADX INFO: renamed from: a */
    private boolean m53930a(vf vfVar) {
        int iM53935t;
        int iM28953a = this.f50678w.m28953a();
        if (iM28953a != 1) {
            if (iM28953a != 2 || (iM53935t = m53935t()) == 0) {
                return false;
            }
            if (iM53935t == 1) {
                m53939vf(vfVar, this.f50678w);
                return true;
            }
            if (TextUtils.isEmpty(this.f50678w.m28965vf())) {
                return false;
            }
            m53940vf(vfVar, this.f50678w, 2000L);
            return true;
        }
        if (this.f50675i) {
            if (TextUtils.isEmpty(this.f50678w.m28969y())) {
                return true;
            }
            if (m53935t() == 1) {
                m53939vf(vfVar, this.f50678w);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53945vf(int i, vf vfVar) {
        if (i == 1) {
            m53939vf(vfVar, this.f50678w);
            return true;
        }
        if (i == 2) {
            if (TextUtils.isEmpty(this.f50678w.m28965vf())) {
                return false;
            }
            m53940vf(vfVar, this.f50678w, 2000L);
            return true;
        }
        if (i != 3 || !this.f50675i) {
            return false;
        }
        m53939vf(vfVar, this.f50678w);
        return true;
    }

    /* JADX INFO: renamed from: t */
    private int m53935t() {
        C7120wh c7120wh = this.f50678w;
        if (c7120wh == null) {
            return 0;
        }
        if (c7120wh.m28968w() == 1 && C11051dt.m53921t().m53928vf()) {
            return TextUtils.isEmpty(this.f50678w.m28961mj()) ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: vf */
    private void m53939vf(final vf vfVar, C7120wh c7120wh) {
        m53931dt();
        InterfaceC10278fo interfaceC10278fo = this.f50679y;
        if ((interfaceC10278fo instanceof C10277dt) && !TextUtils.isEmpty(((C10277dt) interfaceC10278fo).m50296mj()) && !TextUtils.isEmpty(((C10277dt) this.f50679y).m50295g())) {
            C11051dt c11051dtM53921t = C11051dt.m53921t();
            InterfaceC10278fo interfaceC10278fo2 = this.f50679y;
            c11051dtM53921t.m53927vf(interfaceC10278fo2, ((C10277dt) interfaceC10278fo2).m50295g(), ((C10277dt) this.f50679y).m50296mj(), vfVar, this.f50672dt, this.f50675i, this.f50673fo);
        } else {
            C9390c.m44358vf().mo44457vf(c7120wh, this.f50679y.mo28513y(), this.f50679y.mo28488w_(), new a(vfVar, c7120wh, this.f50677vf) { // from class: com.byazt.zc.i.1
                @Override // com.byazt.p806zc.C11052i.a, com.byazt.p575oy.InterfaceC9408p.t
                /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public void mo44704vf(JSONObject jSONObject) {
                    String strOptString = jSONObject.optString(DMRequester.KEY_USER_NAME);
                    String strOptString2 = jSONObject.optString(FileProvider.ATTR_PATH);
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (C11052i.this.f50677vf != null) {
                            C11052i.this.f50677vf.cancel();
                        }
                        C11051dt.m53921t().m53927vf(C11052i.this.f50679y, strOptString, strOptString2, vfVar, C11052i.this.f50672dt, C11052i.this.f50675i, C11052i.this.f50673fo);
                        return;
                    }
                    mo44703vf(605, " userName or path is null!");
                }

                @Override // com.byazt.p806zc.C11052i.a, com.byazt.p575oy.InterfaceC9408p.t
                /* JADX INFO: renamed from: vf */
                public void mo44703vf(int i, String str) {
                    C8790w c8790w;
                    C11052i.this.f50678w.m28954a(0);
                    if (C11052i.this.f50677vf != null) {
                        C11052i.this.f50677vf.cancel();
                    }
                    if (i == 606) {
                        c8790w = C8790w.f39005fo;
                    } else {
                        c8790w = C8790w.f39006g;
                    }
                    vf vfVar2 = vfVar;
                    if (vfVar2 != null) {
                        vfVar2.mo35817vf(c8790w);
                    }
                }
            }, 1, 2000L);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m53940vf(vf vfVar, C7120wh c7120wh, long j) {
        m53931dt();
        C9390c.m44358vf().mo44457vf(c7120wh, this.f50679y.mo28513y(), this.f50679y.mo28488w_(), new a(vfVar, c7120wh, this.f50677vf), 2, j);
    }

    /* JADX INFO: renamed from: com.byazt.zc.i$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_ENHANCE, 842})
    public class a implements InterfaceC9408p.t<JSONObject> {

        /* JADX INFO: renamed from: a */
        public final C7120wh f50688a;

        /* JADX INFO: renamed from: dt */
        public final Toast f50689dt;

        /* JADX INFO: renamed from: vf */
        public final vf f50691vf;

        public a(vf vfVar, C7120wh c7120wh, Toast toast) {
            this.f50691vf = vfVar;
            this.f50688a = c7120wh;
            this.f50689dt = toast;
        }

        @Override // com.byazt.p575oy.InterfaceC9408p.t
        /* JADX INFO: renamed from: vf */
        public void mo44703vf(int i, String str) {
            C8790w c8790w;
            C8826qa.m41121a("WechatClickHandler", "getWechatLink failed:" + i + ", " + str);
            this.f50688a.m28954a(0);
            Toast toast = this.f50689dt;
            if (toast != null) {
                toast.cancel();
            }
            if (i == 606) {
                c8790w = C8790w.f39011w;
            } else {
                c8790w = C8790w.f39007i;
            }
            vf vfVar = this.f50691vf;
            if (vfVar != null) {
                vfVar.mo35817vf(c8790w);
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.byazt.p575oy.InterfaceC9408p.t
        /* JADX INFO: renamed from: vf */
        public void mo44704vf(JSONObject jSONObject) {
            String strOptString = jSONObject.optString(NativeModel.JSON_KEY_SCHEME);
            if (!TextUtils.isEmpty(strOptString)) {
                C11052i.this.m53942vf(strOptString, this.f50688a, this.f50691vf);
            } else {
                mo44703vf(606, " scheme is null!");
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m53931dt() {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.zc.i.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (C11052i.this.f50677vf != null) {
                        C11052i.this.f50677vf.cancel();
                    }
                    C11052i c11052i = C11052i.this;
                    c11052i.f50677vf = C8820mg.m41053vf(c11052i.f50671a, "即将跳转微信...", 1, 17, 0, 0);
                    C11052i.this.f50677vf.show();
                } catch (Throwable th) {
                    C8826qa.m41126t("toast error:" + th.getMessage());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53942vf(String str, final C7120wh c7120wh, final vf vfVar) {
        Toast toast = this.f50677vf;
        if (toast != null) {
            toast.cancel();
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        final String strM54552vf = C11134ot.m54447a(m53947a()) ? this.f50672dt : C11136po.m54552vf(this.f50676t);
        HashMap map = new HashMap();
        map.put("source", "WechatClickProcesser");
        map.put(NativeModel.JSON_KEY_SCHEME, C11136po.m54556vf(str));
        C8567dt.m39501vf(m53947a(), strM54552vf, (Map<String, Object>) map, false);
        C8805a.m40975vf(this.f50671a, intent, new C8805a.vf() { // from class: com.byazt.zc.i.3
            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32159vf() {
                c7120wh.m28954a(1);
                C8567dt.m39498vf(C11052i.this.m53947a(), strM54552vf, (Throwable) null, false, true);
                C8575y.m39660vf().m39662vf(C11052i.this.m53947a(), strM54552vf, false, false, new C8569g.vf() { // from class: com.byazt.zc.i.3.1
                    @Override // com.byazt.p468js.C8569g.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo35769vf(String str2) {
                    }

                    @Override // com.byazt.p468js.C8569g.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo35768vf(long j) {
                        vf vfVar2 = vfVar;
                        if (vfVar2 != null) {
                            vfVar2.mo35817vf(C8790w.f39012y);
                        }
                    }

                    @Override // com.byazt.p468js.C8569g.vf
                    /* JADX INFO: renamed from: vf */
                    public void mo35770vf(boolean z) {
                        vf vfVar2 = vfVar;
                        if (vfVar2 != null) {
                            vfVar2.mo35816vf();
                        }
                    }
                });
            }

            @Override // com.byazt.p505ln.C8805a.vf
            /* JADX INFO: renamed from: vf */
            public void mo32160vf(Throwable th) {
                C8567dt.m39498vf(C11052i.this.m53947a(), strM54552vf, th, false, false);
                c7120wh.m28954a(0);
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo35817vf(C8790w.f39009mj);
                }
            }
        }, TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR));
    }

    /* JADX INFO: renamed from: a */
    public C7088k m53947a() {
        return C10556t.m51574vf(this.f50679y, this.f50673fo);
    }
}

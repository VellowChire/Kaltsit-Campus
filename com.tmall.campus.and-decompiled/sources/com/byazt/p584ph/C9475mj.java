package com.byazt.p584ph;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.fdf.C7761vf;
import com.byazt.lgj.C8791a;
import com.byazt.p271az.C7072e;
import com.byazt.p271az.C7080gt;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p277be.C7169vf;
import com.byazt.p357ew.C7716a;
import com.byazt.p370fm.InterfaceC7845z;
import com.byazt.p399gv.C8076z;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p537nb.C9093h;
import com.byazt.p537nb.InterfaceC9087c;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.InterfaceC10656mj;
import com.byazt.p762xc.InterfaceC10661y;
import com.byazt.p781xy.AbstractC10861vf;
import com.byazt.p815zl.C11095w;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11140s;
import com.byazt.sto.InterfaceC10011t;
import com.byazt.vaf.C10304vf;
import com.byazt.vaf.InterfaceC10303a;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ph.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 610, 120})
public class C9475mj extends C9474i implements InterfaceC9477vf {

    /* JADX INFO: renamed from: cp */
    public InterfaceC7845z f42318cp;

    /* JADX INFO: renamed from: p */
    public InterfaceC10303a f42319p;

    @Override // com.byazt.p584ph.C9474i, com.byazt.p454ja.InterfaceC8490dt
    /* JADX INFO: renamed from: vf */
    public void mo34448vf(CharSequence charSequence, int i, int i2, boolean z) {
    }

    public C9475mj(Context context, C7088k c7088k, C9472a c9472a, ViewGroup viewGroup) {
        super(context, c7088k, c9472a, viewGroup);
        if (c9472a != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C9473dt.m45203vf(this.f42288w, this.f42287vf, c9472a.m45182fj(), atomicBoolean);
            C9473dt.m45202a(this.f42288w, this.f42287vf, c9472a.m45182fj(), atomicBoolean);
        }
    }

    @Override // com.byazt.p584ph.C9474i
    /* JADX INFO: renamed from: vf */
    public JSONObject mo43841vf() {
        return this.f42279mj.m52000i().optJSONObject("xTemplate");
    }

    @Override // com.byazt.p584ph.C9474i
    /* JADX INFO: renamed from: a */
    public void mo45279a(InterfaceC10656mj interfaceC10656mj) {
        m45306jq();
        this.f42287vf.m42669vf((InterfaceC9095jq) this);
        this.f42287vf.m42667vf((InterfaceC9087c) this);
        C7080gt c7080gtM28058mj = C7084if.m28058mj(this.f42288w);
        try {
            if (c7080gtM28058mj != null) {
                this.f42284t = this.f42287vf.m42663vf(this.f42269dt, this.f42274i, c7080gtM28058mj.m27994i());
            } else {
                this.f42284t = this.f42287vf.m42663vf(this.f42269dt, this.f42274i, (JSONObject) null);
            }
            if (this.f42287vf.m42675vf()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("component_not_exist", new JSONArray((Collection<?>) this.f42287vf.m42656a()));
                this.f42279mj.m45186s().mo34494vf(jSONObject);
                interfaceC10656mj.mo30413vf(MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, "ugen unknown component");
                return;
            }
            if (this.f42287vf.m42658t()) {
                interfaceC10656mj.mo30413vf(MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO, "ugen root disable");
                return;
            }
            if (this.f42284t != null) {
                if (this.f42280ot == null) {
                    this.f42280ot = new C7169vf(this.f42279mj.m52000i());
                }
                this.f42280ot.m29361vf(this.f42287vf, this.f42284t);
            }
            this.f42279mj.m45186s().mo34475a();
            this.f42279mj.m45186s().mo34487t();
        } catch (NoClassDefFoundError unused) {
            if (interfaceC10656mj != null) {
                interfaceC10656mj.mo30413vf(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID, "ugen no class def found error");
            }
        } catch (UnsatisfiedLinkError unused2) {
            if (interfaceC10656mj != null) {
                interfaceC10656mj.mo30413vf(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE, "ugen yoga so load fail");
            }
        } catch (Throwable unused3) {
            if (interfaceC10656mj != null) {
                interfaceC10656mj.mo30413vf(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID, "ugen other fail");
            }
        }
    }

    /* JADX INFO: renamed from: jq */
    private void m45306jq() {
        C9093h c9093h = new C9093h();
        HashMap map = new HashMap();
        C7088k c7088k = this.f42288w;
        if (c7088k != null) {
            map.put("shake_value", Integer.valueOf(c7088k.m28193fb()));
            map.put("calculation_method", Integer.valueOf(this.f42288w.m28137bh()));
            map.put("rotation_angle", Integer.valueOf(this.f42288w.m28207fx()));
            map.put("calculation_method_twist", Integer.valueOf(this.f42288w.m28338pb()));
            map.put("twist_config", this.f42288w.m28508xn());
            map.put("image_info", C8791a.m40891i(this.f42288w));
            map.put("cache_dir", C8076z.m36213i());
            map.put("shake_interact_conf", this.f42288w.m28130am());
            map.put("twist_interact_conf", this.f42288w.m28250iu());
        }
        c9093h.m42646vf(map);
        c9093h.m42645vf(this.f42265a);
        c9093h.m42647vf(this.f42269dt);
        c9093h.m42643a(this.f42274i);
        this.f42287vf.m42674vf("ad", c9093h);
    }

    @Override // com.byazt.p584ph.C9474i
    /* JADX INFO: renamed from: w */
    public AbstractViewOnTouchListenerC8137t mo45301w() {
        AbstractViewOnTouchListenerC8137t<View> abstractViewOnTouchListenerC8137t = this.f42284t;
        if (abstractViewOnTouchListenerC8137t == null) {
            return null;
        }
        return abstractViewOnTouchListenerC8137t.m36681i("VideoV3");
    }

    @Override // com.byazt.p584ph.C9474i
    /* JADX INFO: renamed from: z */
    public JSONObject mo45303z() {
        return this.f42279mj.m52000i();
    }

    @Override // com.byazt.p584ph.C9474i, com.byazt.p537nb.InterfaceC9095jq
    /* JADX INFO: renamed from: vf */
    public void mo27536vf(final AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, final String str, final C11095w.vf vfVar) {
        if (vfVar == null) {
            return;
        }
        if (TextUtils.equals(str, "shake") || TextUtils.equals(str, "twist")) {
            WeakReference<ViewGroup> weakReference = this.f42278lg;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            C11140s.m54623vf(this.f42278lg, new InterfaceC10011t() { // from class: com.byazt.ph.mj.1
                @Override // com.byazt.sto.InterfaceC10011t
                /* JADX INFO: renamed from: vf */
                public void mo34602vf() {
                    WeakReference<ViewGroup> weakReference2 = C9475mj.this.f42278lg;
                    if (weakReference2 == null || weakReference2.get() == null || !C11140s.m54625vf(C9475mj.this.f42278lg.get())) {
                        return;
                    }
                    C9475mj.this.m45305a(abstractViewOnTouchListenerC8137t, str, vfVar);
                }
            });
            return;
        }
        m45305a(abstractViewOnTouchListenerC8137t, str, vfVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m45305a(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, String str, C11095w.vf vfVar) {
        int i;
        CharSequence text;
        String strM54130a = vfVar.m54130a();
        Map<String, Object> mapM54135t = vfVar.m54135t();
        if (m45280a()) {
            HashMap map = new HashMap();
            map.put("ugen_click_event_params", this.f42273h);
            map.put("convert_action_type", Integer.valueOf(m45307t(str)));
            map.put("v3_trigger_name", str);
            if (C7761vf.m34098vf().m34113vf(vfVar, this.f42288w, this.f42265a, abstractViewOnTouchListenerC8137t, mo45303z(), this.f42276ju, map)) {
                return;
            }
        }
        if (C10304vf.f46840vf.contains(strM54130a)) {
            C10304vf.m50383vf(this.f42318cp, this.f42319p, this.f42288w, this.f42265a, strM54130a, vfVar, this.f42275jq, abstractViewOnTouchListenerC8137t);
            return;
        }
        if ("uchain".equals(strM54130a)) {
            HashMap map2 = new HashMap();
            map2.put("material_meta", this.f42288w);
            map2.put(AtomString.ATOM_EXT_context, this.f42265a);
            map2.put("event_tag", C11136po.m54473a(this.f42288w));
            C10556t.m51580vf(this.f42288w, (HashMap<String, Object>) map2, vfVar);
            return;
        }
        strM54130a.hashCode();
        i = 3;
        switch (strM54130a) {
            case "openAppPermission":
                i = 10;
                break;
            case "openCommonUrl":
                i = 13;
                break;
            case "renderScene":
                if (mapM54135t != null) {
                    m45299vf(Objects.toString(mapM54135t.get("scene"), ""), Objects.toString(mapM54135t.get("ugen_id"), ""), Objects.toString(mapM54135t.get("ugen_md5"), ""), Objects.toString(mapM54135t.get("ugen_url"), ""), Objects.toString(mapM54135t.get("displayAreaAndroid"), ""), Objects.toString(mapM54135t.get("render_sequence"), ""));
                    return;
                }
                return;
            case "openPrivacy":
                i = 7;
                break;
            case "resumeVideo":
                InterfaceC7845z interfaceC7845z = this.f42318cp;
                if (interfaceC7845z != null) {
                    interfaceC7845z.mo30488vf(3);
                    return;
                }
                return;
            case "pauseVideo":
                InterfaceC7845z interfaceC7845z2 = this.f42318cp;
                if (interfaceC7845z2 != null) {
                    interfaceC7845z2.mo30488vf(2);
                    return;
                }
                return;
            case "skip":
                i = 6;
                break;
            case "close":
                i = 8;
                break;
            case "openAppFunction":
                i = 12;
                break;
            case "dismissScene":
                if (mapM54135t != null) {
                    m45298vf(Objects.toString(mapM54135t.get("scene"), ""));
                    return;
                }
                return;
            case "videoControl":
                i = 4;
                break;
            case "convert":
                i = 2;
                break;
            case "muteVideo":
                i = 5;
                break;
            case "openAppPolicy":
                i = 9;
                break;
            case "dislike":
                break;
            default:
                i = 0;
                break;
        }
        C7072e.vf vfVarM27813vf = new C7072e.vf().m27805dt(this.f42273h.m27862cz()).m27810t(this.f42273h.m27873jq()).m27801a(this.f42273h.m27887tn()).m27814vf(this.f42273h.m27860c()).m27818vf(abstractViewOnTouchListenerC8137t.m36693n()).m27803a(this.f42273h.m27876lg()).m27816vf(this.f42273h.m27881qa()).m27813vf(m45304a(str));
        JSONObject jSONObject = new JSONObject();
        int iM45307t = m45307t(str);
        if (iM45307t > 0) {
            try {
                jSONObject.put("convertActionType", iM45307t);
            } catch (Throwable unused) {
            }
        }
        try {
            Object obj = mapM54135t.get("webUrl");
            Object obj2 = mapM54135t.get("webTitle");
            String strM33684vf = C7716a.m33684vf(Objects.toString(obj, ""), mo45303z());
            String strM33684vf2 = C7716a.m33684vf(Objects.toString(obj2, ""), mo45303z());
            jSONObject.put("openCommonWebUrl", strM33684vf);
            jSONObject.put("openCommonWebTitle", strM33684vf2);
        } catch (JSONException unused2) {
        }
        View viewM36677g = abstractViewOnTouchListenerC8137t.m36677g();
        try {
            if ((viewM36677g instanceof TextView) && (text = ((TextView) viewM36677g).getText()) != null && text.toString().contains("下载")) {
                jSONObject.put("is_compliant_download", true);
            }
        } catch (JSONException unused3) {
        }
        vfVarM27813vf.m27819vf(jSONObject);
        C7072e c7072eM27821vf = vfVarM27813vf.m27821vf();
        InterfaceC10661y interfaceC10661y = this.f42272g;
        if (interfaceC10661y != null) {
            interfaceC10661y.mo30416vf(viewM36677g, i, c7072eM27821vf, -1);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte m45304a(String str) {
        if (TextUtils.isEmpty(str)) {
            return (byte) 0;
        }
        str.hashCode();
        switch (str) {
            case "tap":
                return (byte) 1;
            case "shake":
                return (byte) 3;
            case "slide":
                return (byte) 2;
            case "twist":
                return (byte) 4;
            case "longTap":
                return (byte) 5;
            default:
                return (byte) 0;
        }
    }

    /* JADX INFO: renamed from: t */
    private int m45307t(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        str.hashCode();
        if (str.equals("shake")) {
            return 1;
        }
        return !str.equals("twist") ? 0 : 2;
    }

    /* JADX INFO: renamed from: vf */
    public void m45311vf(String str, Map<String, String> map) {
        if (this.f42284t == null) {
            return;
        }
        C11095w.vf vfVar = new C11095w.vf();
        vfVar.m54138vf("custom");
        vfVar.m54131a("emit");
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        map2.put("name", str);
        vfVar.m54139vf(map2);
        AbstractC10861vf.vf.m53015vf(this.f42284t, "jsb", vfVar).mo50382vf();
    }

    @Override // com.byazt.p584ph.InterfaceC9477vf
    /* JADX INFO: renamed from: vf */
    public void mo45309vf(InterfaceC7845z interfaceC7845z) {
        this.f42318cp = interfaceC7845z;
    }

    /* JADX INFO: renamed from: vf */
    public void m45310vf(InterfaceC10303a interfaceC10303a) {
        this.f42319p = interfaceC10303a;
    }
}

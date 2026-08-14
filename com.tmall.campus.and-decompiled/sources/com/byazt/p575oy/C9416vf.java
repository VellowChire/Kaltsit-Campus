package com.byazt.p575oy;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.anythink.core.p212d.p214b.C5255e;
import com.byazt.p271az.C7059ab;
import com.byazt.p271az.C7061b;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7064cp;
import com.byazt.p271az.C7065cz;
import com.byazt.p271az.C7066d;
import com.byazt.p271az.C7068dd;
import com.byazt.p271az.C7070dh;
import com.byazt.p271az.C7073em;
import com.byazt.p271az.C7074f;
import com.byazt.p271az.C7075fj;
import com.byazt.p271az.C7081h;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7086jr;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7089kn;
import com.byazt.p271az.C7091lg;
import com.byazt.p271az.C7094mg;
import com.byazt.p271az.C7096mp;
import com.byazt.p271az.C7099n;
import com.byazt.p271az.C7101oi;
import com.byazt.p271az.C7103ot;
import com.byazt.p271az.C7104ox;
import com.byazt.p271az.C7107pw;
import com.byazt.p271az.C7109r;
import com.byazt.p271az.C7110s;
import com.byazt.p271az.C7111sh;
import com.byazt.p271az.C7113tc;
import com.byazt.p271az.C7114td;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7116u;
import com.byazt.p271az.C7118vf;
import com.byazt.p271az.C7119w;
import com.byazt.p271az.C7120wh;
import com.byazt.p271az.C7121ww;
import com.byazt.p271az.C7122x;
import com.byazt.p271az.C7123xj;
import com.byazt.p271az.C7124xp;
import com.byazt.p271az.C7126yf;
import com.byazt.p271az.C7127yq;
import com.byazt.p271az.C7128yz;
import com.byazt.p271az.C7129z;
import com.byazt.p326dk.C7521vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p377fu.C7885dt;
import com.byazt.p399gv.C8064a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p533my.C9031ju;
import com.byazt.p568on.C9321a;
import com.byazt.p587pl.C9491mj;
import com.byazt.p595pw.C9528a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11132mp;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11143tn;
import com.byazt.p817zn.C11149yz;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.sql.C9992vf;
import com.byazt.wuu.C10556t;
import com.byazt.xjb.C10735vf;
import com.byazt.zmq.C11104t;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meishu.sdk.activity.MeishuOpenDeepLinkActivity;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.sopatch.common.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.oy.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 37, 16})
public class C9416vf {
    /* JADX INFO: renamed from: vf */
    public static Pair<C7118vf, ArrayList<Integer>> m44825vf(JSONObject jSONObject, C7762a c7762a, C7101oi c7101oi, long j) {
        if (jSONObject == null) {
            return null;
        }
        try {
            C7118vf c7118vf = new C7118vf();
            c7118vf.m28921vf(jSONObject.optString("request_id"));
            c7118vf.m28918vf(jSONObject.optInt("ret"));
            c7118vf.m28915a(jSONObject.optString("message"));
            String strOptString = jSONObject.optString("auction_price");
            C11143tn.m54637vf(jSONObject.optString("client_ipv4", ""));
            boolean zOptBoolean = jSONObject.optBoolean("need_get_materials");
            if (c7118vf.m28917vf() != 0) {
                return null;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int i = 0;
                while (i < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    i++;
                    C7088k c7088kM44828vf = m44828vf(jSONObjectOptJSONObject, c7762a, c7101oi, i);
                    int iM44824vf = m44824vf(c7088kM44828vf, c7762a != null ? c7762a.mo28807c() : 0);
                    boolean zM28522yf = c7088kM44828vf.m28522yf();
                    String strM28327or = c7088kM44828vf.m28327or();
                    if (iM44824vf != 200 && ((!zOptBoolean && !zM28522yf) || TextUtils.isEmpty(strM28327or))) {
                        arrayList.add(Integer.valueOf(iM44824vf));
                    }
                    c7088kM44828vf.m28317n(strOptString);
                    c7088kM44828vf.m28392t(j);
                    c7088kM44828vf.m28518y(zOptBoolean);
                    c7118vf.m28920vf(c7088kM44828vf);
                }
            }
            return new Pair<>(c7118vf, arrayList);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7088k m44827vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return m44828vf(jSONObject, (C7762a) null, (C7101oi) null, 0);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x05cb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x065e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x06a7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0906  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0914  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x09ee  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0560  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x05a0  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7088k m44828vf(JSONObject jSONObject, C7762a c7762a, C7101oi c7101oi, int i) {
        String strM52728t;
        int i2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        C7096mp c7096mp;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        String strOptString;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        Map<String, Object> mapM28372rm;
        String strM28300mi;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject8;
        C7521vf c7521vfM44829vf;
        if (jSONObject == null) {
            return null;
        }
        if (c7101oi != null && c7762a != null) {
            C9390c.m44357a().m52385t(jSONObject.optInt("settings_open", 1));
        }
        final C7088k c7088k = new C7088k();
        c7088k.m28376s(jSONObject.optString("s_sig_ts"));
        c7088k.m28535z(jSONObject.optLong("ad_rec_stamp", 0L));
        c7088k.m28343po(jSONObject.optInt("interaction_type"));
        c7088k.m28156cz(jSONObject.optString("target_url"));
        c7088k.m28285lg(jSONObject.optInt("use_sdk_player", 0));
        c7088k.m28228h(jSONObject.optInt("use_media_video_player", 0));
        c7088k.m28308mp(jSONObject.optInt("landing_scroll_percentage", -1));
        c7088k.m28261jq(jSONObject.optString("gecko_id"));
        c7088k.m28205fo(jSONObject.optBoolean("is_cache"));
        c7088k.m28380sh(jSONObject.optInt("cache_type", 100));
        C11104t.m54145vf(c7088k, jSONObject);
        if (jSONObject.has("set_click_type")) {
            JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("set_click_type");
            c7088k.m28118a(jSONObjectOptJSONObject9.optDouble("cta", 2.0d));
            c7088k.m28426vf(jSONObjectOptJSONObject9.optDouble("other", 2.0d));
        }
        c7088k.m28265ju(jSONObject.optInt("feed_video_finish_type"));
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("extension");
        c7088k.m28175dt(jSONObjectOptJSONObject10);
        c7088k.m28239i(jSONObject.optJSONObject("overlay"));
        c7088k.m28337p(jSONObject.optString(MediationConstant.EXTRA_ADID));
        c7088k.m28172dt(jSONObject.optInt("get_phone_num_status"));
        c7088k.m28354qa(jSONObject.optString("source"));
        c7088k.m28221gn(jSONObject.optString("package_name"));
        c7088k.m28348pw(jSONObject.optInt("play_bar_show_time", -200));
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject(RemoteMessageConst.Notification.ICON);
        c7088k.m28214g(jSONObject.optBoolean("screenshot", false));
        c7088k.m28152cp(jSONObject.optInt("play_bar_style", 0));
        c7088k.m28299mg(jSONObject.optString("market_url", ""));
        c7088k.m28144c(jSONObject.optInt("video_adaptation", 0));
        c7088k.m28260jq(jSONObject.optInt("feed_video_opentype", 0));
        c7088k.m28408tn(jSONObject.optInt("feed_reward_type", -1));
        c7088k.m28486w(jSONObject.optJSONObject("session_params"));
        c7088k.m28305mj(jSONObject.optJSONObject("cache_control"));
        c7088k.m28317n(jSONObject.optString("auction_price", ""));
        c7088k.m28245if(jSONObject.optInt("no_default_ttdsp_price", 0));
        int iOptInt = jSONObject.optInt("meta_hashcode", 0);
        c7088k.m28483w(iOptInt != 0 ? iOptInt : (int) SystemClock.elapsedRealtime());
        String str = "width";
        String str2 = "height";
        if (jSONObjectOptJSONObject11 != null) {
            C7109r c7109r = new C7109r();
            c7109r.m28762vf(jSONObjectOptJSONObject11.optString("url"));
            c7109r.m28753a(jSONObjectOptJSONObject11.optInt("height"));
            c7109r.m28761vf(jSONObjectOptJSONObject11.optInt("width"));
            c7088k.m28453vf(c7109r);
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("image");
        if (jSONArrayOptJSONArray2 != null) {
            int i3 = 0;
            while (i3 < jSONArrayOptJSONArray2.length()) {
                C7109r c7109r2 = new C7109r();
                JSONObject jSONObject2 = jSONObjectOptJSONObject10;
                JSONObject jSONObjectOptJSONObject12 = jSONArrayOptJSONArray2.optJSONObject(i3);
                c7109r2.m28762vf(jSONObjectOptJSONObject12.optString("url"));
                c7109r2.m28753a(jSONObjectOptJSONObject12.optInt(str2));
                c7109r2.m28761vf(jSONObjectOptJSONObject12.optInt(str));
                c7109r2.m28760vf(jSONObjectOptJSONObject12.optInt("duration"));
                c7109r2.m28763vf(jSONObjectOptJSONObject12.optBoolean("image_preview"));
                c7109r2.m28754a(jSONObjectOptJSONObject12.optString("image_key"));
                c7088k.m28122a(c7109r2);
                i3++;
                jSONObjectOptJSONObject10 = jSONObject2;
                jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                str = str;
                str2 = str2;
            }
        }
        JSONObject jSONObject3 = jSONObjectOptJSONObject10;
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("show_url");
        if (jSONArrayOptJSONArray3 != null) {
            for (int i4 = 0; i4 < jSONArrayOptJSONArray3.length(); i4++) {
                c7088k.m28312mu().add(jSONArrayOptJSONArray3.optString(i4));
            }
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("click_url");
        if (jSONArrayOptJSONArray4 != null) {
            for (int i5 = 0; i5 < jSONArrayOptJSONArray4.length(); i5++) {
                c7088k.m28356qb().add(jSONArrayOptJSONArray4.optString(i5));
            }
        }
        c7088k.m28457vf(new C7114td(jSONObject.optJSONObject("extension")));
        c7088k.m28455vf(new C7111sh(jSONObject.optJSONObject("overlay")));
        c7088k.m28468vf(new C7128yz(jSONObject.optJSONArray("effects")));
        c7088k.m28336p(jSONObject.optInt("intercept_flag", 0));
        c7088k.m28179e(jSONObject.optInt("web_inspector", 0));
        c7088k.m28409tn(jSONObject.optString("phone_num"));
        c7088k.m28145c(jSONObject.optString("title"));
        c7088k.m28173dt(jSONObject.optLong("download_num"));
        c7088k.m28332ot(jSONObject.optString("description"));
        c7088k.m28153cp(jSONObject.optString("button_text"));
        c7088k.m28331ot(jSONObject.optInt("ad_logo", 1));
        c7088k.m28395t(jSONObject.optBoolean("isDirectDownload", false));
        String strOptString2 = jSONObject.optString("ext");
        c7088k.m28180e(strOptString2);
        try {
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        if (TextUtils.isEmpty(strOptString2)) {
            strM52728t = null;
        } else {
            JSONObject jSONObject4 = new JSONObject(strOptString2);
            c7088k.m28349pw(jSONObject4.optString("req_id"));
            c7088k.m28212g(jSONObject4.optString("req_id"));
            c7088k.m28496ww(jSONObject4.optString(MediationConstant.EXTRA_ADID));
            DeviceUtils.m54191vf(jSONObject4.optLong("global_did", -1L));
            strM52728t = jSONObject4.optString("app_id");
        }
        if (TextUtils.isEmpty(strM52728t)) {
            strM52728t = C10735vf.m52728t();
        }
        c7088k.m28196fj(strM52728t);
        JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("adslot");
        if (jSONObjectOptJSONObject13 != null) {
            c7088k.m28471vf(C11149yz.m54701vf(jSONObjectOptJSONObject13.toString(), strM52728t));
        } else {
            c7088k.m28471vf(c7762a);
        }
        c7088k.m28280l(jSONObject.optString(C5255e.a.f18114h));
        c7088k.m28271k(jSONObject.optInt("image_mode"));
        c7088k.m28263jr(jSONObject.optInt(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, 1));
        c7088k.m28427vf((float) jSONObject.optDouble("aspect_ratio", 100.0d));
        c7088k.m28119a((float) jSONObject.optDouble("aspect_margin", 0.07000000029802322d));
        c7088k.m28390t((float) jSONObject.optDouble("corner_radius", 0.0d));
        JSONObject jSONObjectOptJSONObject14 = jSONObject.optJSONObject("app");
        JSONObject jSONObjectOptJSONObject15 = jSONObject.optJSONObject("download_sdk_conf");
        c7088k.m28442vf(m44816a(jSONObjectOptJSONObject14));
        c7088k.m28450vf(m44832w(jSONObjectOptJSONObject15));
        c7088k.m28121a(jSONObject.optLong("parse_material_ts", System.currentTimeMillis()));
        JSONObject jSONObjectOptJSONObject16 = jSONObject.optJSONObject(MeishuOpenDeepLinkActivity.KEY_DEEP_LINK);
        if (jSONObjectOptJSONObject16 != null) {
            c7088k.m28434vf(new C7065cz(jSONObjectOptJSONObject16));
        }
        c7088k.m28459vf(new C7116u(jSONObject));
        c7088k.m28443vf(new C7084if(jSONObject, String.valueOf(C11136po.m54514l(c7088k)), c7101oi));
        c7088k.m28438vf(new C7073em(jSONObject));
        c7088k.m28458vf(new C7115tn(jSONObject));
        c7088k.m28463vf(new C7122x(jSONObject));
        c7088k.m28473vf(new C9321a(jSONObject, C7885dt.m34865vf()));
        c7088k.m28467vf(new C7127yq(jSONObject));
        c7088k.m28440vf(new C7075fj(jSONObject));
        c7088k.m28431vf(new C7061b(jSONObject));
        c7088k.m28444vf(new C7086jr(jSONObject));
        c7088k.m28454vf(new C7110s(jSONObject));
        c7088k.m28139bp(jSONObject.optInt("count_down"));
        c7088k.m28237i(jSONObject.optLong("expiration_time"));
        c7088k.m28484w(jSONObject.optLong("client_expiration_time"));
        c7088k.m28190f(jSONObject.optString("_child_metas"));
        c7088k.m28531yz(jSONObject.optString("src_req_id"));
        c7088k.m28375s(jSONObject.optInt("video_encode_type", 0));
        c7088k.m28162dd(jSONObject.optInt("player_type", 0));
        c7088k.m28506xj(jSONObject.optInt("video_voice_control", -1));
        c7088k.m28195fj(jSONObject.optInt("if_show_win", 1));
        if (!C9414td.m44756i() && c7088k.m28133ay() == 1) {
            c7088k.m28375s(0);
            c7088k.m28162dd(0);
        }
        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("download_conf");
        if (jSONObjectOptJSONObject17 != null) {
            c7088k.m28432vf(new C7063c(jSONObjectOptJSONObject17));
        }
        JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("self_reward_callback");
        if (jSONObjectOptJSONObject18 != null) {
            C7113tc c7113tc = new C7113tc(jSONObjectOptJSONObject18);
            c7088k.m28456vf(c7113tc);
            if (c7113tc.m28834vf()) {
                c7088k.m28125ab(m44833y(jSONObject));
            }
        }
        c7088k.m28525yq(jSONObject.optInt("if_both_open"));
        c7088k.m28186em(jSONObject.optInt("if_double_deeplink"));
        JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("app_manage");
        if (jSONObjectOptJSONObject19 != null) {
            c7088k.m28460vf(m44818i(jSONObjectOptJSONObject19));
            c7088k.m28286lg(jSONObjectOptJSONObject19.toString());
        }
        JSONObject jSONObjectOptJSONObject20 = jSONObject.optJSONObject("easy_dl_dialog");
        if (jSONObjectOptJSONObject20 != null) {
            c7088k.m28452vf(m44820t(jSONObjectOptJSONObject20));
        }
        JSONObject jSONObjectOptJSONObject21 = jSONObject.optJSONObject("easy_pl_material");
        if (jSONObjectOptJSONObject21 != null) {
            c7088k.m28517y(jSONObjectOptJSONObject21);
            c7088k.m28462vf(m44817dt(jSONObjectOptJSONObject21));
        }
        c7088k.m28364r(jSONObject.optString("lp_down_rule", "0").equals("1") ? 1 : 0);
        c7088k.m28428vf(jSONObject.optInt("micro_app_type", -1));
        String strOptString3 = jSONObject.optString("app_manage_type", "0");
        if (strOptString3.equals("1")) {
            c7088k.m28316n(1);
        } else if (strOptString3.equals("2")) {
            c7088k.m28316n(2);
        } else {
            i2 = 0;
            c7088k.m28316n(0);
            c7088k.m28476vf(m44819mj(jSONObject.optJSONObject("media_ext")));
            c7088k.m28353qa(jSONObject.optInt("if_block_lp", i2));
            c7088k.m28495ww(jSONObject.optInt("cache_sort", 1));
            c7088k.m28402td(jSONObject.optInt("if_sp_cache", 1));
            c7088k.m28530yz(jSONObject.optInt("splash_timeout_stage", 1));
            c7088k.m28534z(jSONObject.optInt("page_render_type", 0));
            if (c7088k.m28399tc() == 1 && (jSONObjectOptJSONObject8 = jSONObject.optJSONObject("ugeno")) != null) {
                c7521vfM44829vf = m44829vf(jSONObjectOptJSONObject8, c7088k);
                c7088k.m28470vf(c7521vfM44829vf);
                if (!C9491mj.m45394vf().m45395a(c7521vfM44829vf.m32188vf(), c7521vfM44829vf.m32183a())) {
                    C9528a.m45666vf(c7521vfM44829vf, (C9528a.a) null);
                }
            }
            c7088k.m28201fo(jSONObject.optInt("native_lp_tpl_id"));
            c7088k.m28238i(jSONObject.optString("native_lp_data"));
            c7088k.m28485w(jSONObject.optString("native_lp_ugen_url"));
            c7088k.m28304mj(jSONObject.optString("native_lp_ugen_md5"));
            c7088k.m28487w(jSONObject.optBoolean("native_lp_is_preload"));
            c7088k.m28174dt(jSONObject.optString("download_url"));
            if (c7088k.m28322o()) {
                JSONObject jSONObjectOptJSONObject22 = jSONObject.optJSONObject("native_lp_content");
                if (jSONObjectOptJSONObject22 != null) {
                    c7088k.m28123a(jSONObjectOptJSONObject22);
                } else {
                    C9528a.m45667vf(c7088k.m28185em(), new C9528a.vf() { // from class: com.byazt.oy.vf.1
                        @Override // com.byazt.p595pw.C9528a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo44834vf(int i6, String str3) {
                        }

                        @Override // com.byazt.p595pw.C9528a.vf
                        /* JADX INFO: renamed from: vf */
                        public void mo44835vf(JSONObject jSONObject5) {
                            c7088k.m28123a(jSONObject5);
                        }
                    });
                }
            }
            c7088k.m28279l(jSONObject.optInt("promotion_type"));
            jSONObjectOptJSONObject = jSONObject.optJSONObject("dylite_info");
            if (jSONObjectOptJSONObject != null) {
                C9992vf c9992vf = new C9992vf();
                JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject.optJSONArray("product_infos");
                if (jSONArrayOptJSONArray5 != null) {
                    c9992vf.m48244vf(jSONArrayOptJSONArray5);
                }
                JSONObject jSONObjectOptJSONObject23 = jSONObjectOptJSONObject.optJSONObject("coupon");
                if (jSONObjectOptJSONObject23 != null) {
                    c9992vf.m48245vf(jSONObjectOptJSONObject23);
                }
                JSONObject jSONObjectOptJSONObject24 = jSONObjectOptJSONObject.optJSONObject("render_config");
                if (jSONObjectOptJSONObject24 != null) {
                    c9992vf.m48237a(jSONObjectOptJSONObject24);
                }
                JSONObject jSONObjectOptJSONObject25 = jSONObjectOptJSONObject.optJSONObject("live_room_data");
                if (jSONObjectOptJSONObject25 != null) {
                    c9992vf.m48242t(jSONObjectOptJSONObject25);
                }
                JSONObject jSONObjectOptJSONObject26 = jSONObjectOptJSONObject.optJSONObject("ec_mall_conf");
                if (jSONObjectOptJSONObject26 != null) {
                    c9992vf.m48239dt(jSONObjectOptJSONObject26);
                }
                c7088k.m28474vf(c9992vf);
            }
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("splash_control");
            if (jSONObjectOptJSONObject2 != null) {
                c7088k.m28435vf(m44826vf(jSONObjectOptJSONObject2, c7088k.m28362qw()));
            }
            c7088k.m28365r(jSONObject.optString("ad_info"));
            c7088k.m28230h(jSONObject.optBoolean("close_on_dislike", false));
            c7088k.m28507xj(jSONObject.optString("adx_name"));
            c7088k.m28413u(jSONObject.optInt("endcard_close_time", 0));
            c7088k.m28132au(jSONObject.optInt("proportion_watching", 100));
            c7088k.m28291ls(jSONObject.optInt("video_skip_result", 3));
            c7088k.m28287lg(jSONObject.optInt("is_ec_mall", 0) != 1);
            c7096mp = new C7096mp(jSONObject);
            c7088k.m28448vf(c7096mp);
            if (c7096mp.m28603vf()) {
                if (C9414td.m44756i()) {
                    c7088k.m28162dd(-2);
                } else {
                    c7088k.m28162dd(0);
                }
            }
            c7088k.m28451vf(new C7104ox(jSONObject));
            c7088k.m28433vf(new C7064cp(jSONObject, true));
            c7088k.m28464vf(new C7123xj(jSONObject));
            m44830vf(c7088k, jSONObject);
            jSONObjectOptJSONObject3 = jSONObject.optJSONObject("skip_control");
            if (jSONObjectOptJSONObject3 != null) {
                C7070dh c7070dh = new C7070dh();
                c7070dh.m27768vf(jSONObjectOptJSONObject3.optInt("position", 2));
                c7070dh.m27760a(jSONObjectOptJSONObject3.optInt("left_or_right_margin", 16));
                c7070dh.m27766t(jSONObjectOptJSONObject3.optInt("top_or_bottom_margin", 30));
                c7070dh.m27762dt(jSONObjectOptJSONObject3.optInt("skip_style", 1));
                c7070dh.m27764i(jSONObjectOptJSONObject3.optInt("hide_native_skip_logo", 0));
                c7088k.m28437vf(c7070dh);
            }
            c7088k.m28136b(jSONObject.optInt("shake_value", 13));
            c7088k.m28499x(jSONObject.optInt("deep_shake_value"));
            c7088k.m28321o(jSONObject.optInt("rotation_angle", 50));
            c7088k.m28189f(jSONObject.optInt("dynamic_join_type", 0));
            c7088k.m28295m(jSONObject.optInt("dynamic_join_duration", 0));
            c7088k.m28298mg(jSONObject.optInt("calculation_method", 0));
            jSONObjectOptJSONObject4 = jSONObject.optJSONObject("splash_compliance_bar");
            if (jSONObjectOptJSONObject4 != null) {
                C7126yf c7126yf = new C7126yf();
                c7126yf.m29106vf(jSONObjectOptJSONObject4.optInt("show_type", 0));
                c7126yf.m29102a(jSONObjectOptJSONObject4.optInt("blank", 90));
                c7126yf.m29104t(jSONObjectOptJSONObject4.optInt("half_blank", 90));
                c7088k.m28466vf(c7126yf);
            }
            c7088k.m28510xp(jSONObject.optInt("show_poll_time", Integer.MIN_VALUE));
            c7088k.m28266ju(jSONObject.optString("adm"));
            c7088k.m28306mj(jSONObject.optBoolean("is_cache"));
            c7088k.m28203fo(jSONObject.optString("log_ext"));
            c7088k.m28516y(jSONObject.optString("cache_ext"));
            strOptString = jSONObject.optString("req_id");
            if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(c7088k.m28498x())) {
                c7088k.m28212g(strOptString);
            }
            c7088k.m28429vf(jSONObject.optLong("cache_time"));
            c7088k.m28536z(jSONObject.optString("material_key"));
            c7088k.m28518y(jSONObject.optBoolean("need_get_materials"));
            c7088k.m28392t(jSONObject.optLong("s_send_ts"));
            c7088k.m28461vf(C7120wh.m28952vf(jSONObject.optJSONObject("wc_miniapp_info")));
            c7088k.m28126ab(jSONObject.optString("live_room_id", ""));
            c7088k.m28400tc(jSONObject.optInt("ad_type", 0));
            c7088k.m28166dg(jSONObject.optInt("live_interaction_type", 1));
            c7088k.m28229h(jSONObject.optString("ec_schema", ""));
            c7088k.m28155cz(jSONObject.optInt("draw_video_playcount", 2));
            jSONObjectOptJSONObject5 = jSONObject.optJSONObject("dynamic_join_coupon_style");
            if (jSONObjectOptJSONObject5 != null) {
                C7091lg c7091lg = new C7091lg();
                c7091lg.m28559vf(jSONObjectOptJSONObject5.optInt("style_type"));
                c7091lg.m28560vf(jSONObjectOptJSONObject5.optString("image_url"));
                c7091lg.m28550a(jSONObjectOptJSONObject5.optInt("position"));
                c7091lg.m28558vf(jSONObjectOptJSONObject5.optDouble("image_height"));
                c7091lg.m28551a(jSONObjectOptJSONObject5.optString("image_gif_url"));
                c7091lg.m28549a(jSONObjectOptJSONObject5.optDouble("image_scale_rate"));
                c7091lg.m28556t(jSONObjectOptJSONObject5.optDouble("image_gif_aspect_ratio"));
                c7088k.m28446vf(c7091lg);
            }
            c7088k.m28309mp(jSONObject.optString("ecom_live_params"));
            c7088k.m28394t(jSONObject.optJSONObject("group_info"));
            c7088k.m28441vf(C7081h.m28000vf(jSONObject.optJSONObject("coupon")));
            c7088k.m28439vf(C7074f.m27826vf(jSONObject.optJSONObject("live_info")));
            c7088k.m28436vf(C7068dd.m27744vf(jSONObject.optJSONObject("saas_info")));
            c7088k.m28465vf(C7124xp.m29014vf(jSONObject.optJSONObject("saas_on_click_material")));
            c7088k.m28167dh(jSONObject.optInt("live_sdk_status_while_first_click", -1001));
            jSONObjectOptJSONObject6 = jSONObject.optJSONObject("video_config");
            if (jSONObjectOptJSONObject6 != null) {
                C7089kn c7089kn = new C7089kn();
                c7089kn.m28547vf(jSONObjectOptJSONObject6.optInt("video_adapter_type", 1));
                c7089kn.m28545a(jSONObjectOptJSONObject6.optInt("video_mute_type", 1));
                c7088k.m28445vf(c7089kn);
            }
            jSONObjectOptJSONObject7 = jSONObject.optJSONObject("click_trigger_config");
            if (jSONObjectOptJSONObject7 != null) {
                C7129z c7129z = new C7129z();
                c7129z.m29127vf(jSONObjectOptJSONObject7.optInt("click_trigger_type"));
                c7129z.m29126vf((float) jSONObjectOptJSONObject7.optDouble("shake_start_time", 0.0d));
                c7129z.m29123a((float) jSONObjectOptJSONObject7.optDouble("shake_end_time", 2.147483648E9d));
                c7088k.m28469vf(c7129z);
            }
            c7088k.m28220gn(jSONObject.optInt("calculation_method_twist"));
            c7088k.m28344po(jSONObject.optString("dynamic_configs"));
            c7088k.m28521yf(jSONObject.optInt("gnd_prefetch_timing"));
            c7088k.m28296m(jSONObject.optString("gnd_prefetch_cache_key"));
            mapM28372rm = c7088k.m28372rm();
            if (mapM28372rm == null) {
                mapM28372rm = new HashMap<>();
                c7088k.m28476vf(mapM28372rm);
            }
            strM28300mi = c7088k.m28300mi();
            if (strM28300mi != null) {
                mapM28372rm.put("ad_token", strM28300mi);
                C9393dt.m44375vf().m44381a(strM28300mi);
            }
            if (jSONObject3 != null && C7114td.m28841vf(c7088k)) {
                mapM28372rm.put("style_category", Integer.valueOf(C7114td.m28836dt(c7088k)));
            }
            c7088k.m28267ju(jSONObject.optJSONObject("applist_info"));
            c7088k.m28159d(jSONObject.optInt("click_freq"));
            c7088k.m28328or(jSONObject.optInt("if_lpua_package"));
            c7088k.m28213g(jSONObject.optJSONObject("twist_config"));
            c7088k.m28204fo(jSONObject.optJSONObject("shake_interact_conf"));
            c7088k.m28537z(jSONObject.optJSONObject("twist_interact_conf"));
            c7088k.m28447vf(C7094mg.m28578vf(jSONObject));
            c7088k.m28477vf(jSONObject.optJSONObject("sdk_derive_info"));
            c7088k.m28236i(jSONObject.optInt("disable_video_join"));
            c7088k.m28514y(jSONObject.optInt("disable_top_bar"));
            c7088k.m28210g(jSONObject.optInt("disable_rtn_button"));
            c7088k.m28120a(jSONObject.optInt("web_monitor_rate", 0));
            c7088k.m28302mj(jSONObject.optInt("disable_slide_return"));
            c7088k.m28275kn(jSONObject.optInt("is_height_resize", 1));
            c7088k.m28124a(jSONObject.optBoolean("disable_safe_area"));
            jSONArrayOptJSONArray = jSONObject.optJSONArray("haptic");
            if (jSONArrayOptJSONArray != null) {
                for (int i6 = 0; i6 < jSONArrayOptJSONArray.length(); i6++) {
                    c7088k.m28449vf(new C7099n(jSONArrayOptJSONArray.optJSONObject(i6)));
                }
            }
            c7088k.m28391t(jSONObject.optInt("fix_click_sequence"));
            c7088k.m28281l(jSONObject.optJSONObject("_meta_life_record"));
            c7088k.m28324oi(i <= 0 ? i : jSONObject.optInt("_ad_index", 1));
            return c7088k;
        }
        i2 = 0;
        c7088k.m28476vf(m44819mj(jSONObject.optJSONObject("media_ext")));
        c7088k.m28353qa(jSONObject.optInt("if_block_lp", i2));
        c7088k.m28495ww(jSONObject.optInt("cache_sort", 1));
        c7088k.m28402td(jSONObject.optInt("if_sp_cache", 1));
        c7088k.m28530yz(jSONObject.optInt("splash_timeout_stage", 1));
        c7088k.m28534z(jSONObject.optInt("page_render_type", 0));
        if (c7088k.m28399tc() == 1) {
            c7521vfM44829vf = m44829vf(jSONObjectOptJSONObject8, c7088k);
            c7088k.m28470vf(c7521vfM44829vf);
            if (!C9491mj.m45394vf().m45395a(c7521vfM44829vf.m32188vf(), c7521vfM44829vf.m32183a())) {
            }
        }
        c7088k.m28201fo(jSONObject.optInt("native_lp_tpl_id"));
        c7088k.m28238i(jSONObject.optString("native_lp_data"));
        c7088k.m28485w(jSONObject.optString("native_lp_ugen_url"));
        c7088k.m28304mj(jSONObject.optString("native_lp_ugen_md5"));
        c7088k.m28487w(jSONObject.optBoolean("native_lp_is_preload"));
        c7088k.m28174dt(jSONObject.optString("download_url"));
        if (c7088k.m28322o()) {
        }
        c7088k.m28279l(jSONObject.optInt("promotion_type"));
        jSONObjectOptJSONObject = jSONObject.optJSONObject("dylite_info");
        if (jSONObjectOptJSONObject != null) {
        }
        jSONObjectOptJSONObject2 = jSONObject.optJSONObject("splash_control");
        if (jSONObjectOptJSONObject2 != null) {
        }
        c7088k.m28365r(jSONObject.optString("ad_info"));
        c7088k.m28230h(jSONObject.optBoolean("close_on_dislike", false));
        c7088k.m28507xj(jSONObject.optString("adx_name"));
        c7088k.m28413u(jSONObject.optInt("endcard_close_time", 0));
        c7088k.m28132au(jSONObject.optInt("proportion_watching", 100));
        c7088k.m28291ls(jSONObject.optInt("video_skip_result", 3));
        c7088k.m28287lg(jSONObject.optInt("is_ec_mall", 0) != 1);
        c7096mp = new C7096mp(jSONObject);
        c7088k.m28448vf(c7096mp);
        if (c7096mp.m28603vf()) {
        }
        c7088k.m28451vf(new C7104ox(jSONObject));
        c7088k.m28433vf(new C7064cp(jSONObject, true));
        c7088k.m28464vf(new C7123xj(jSONObject));
        m44830vf(c7088k, jSONObject);
        jSONObjectOptJSONObject3 = jSONObject.optJSONObject("skip_control");
        if (jSONObjectOptJSONObject3 != null) {
        }
        c7088k.m28136b(jSONObject.optInt("shake_value", 13));
        c7088k.m28499x(jSONObject.optInt("deep_shake_value"));
        c7088k.m28321o(jSONObject.optInt("rotation_angle", 50));
        c7088k.m28189f(jSONObject.optInt("dynamic_join_type", 0));
        c7088k.m28295m(jSONObject.optInt("dynamic_join_duration", 0));
        c7088k.m28298mg(jSONObject.optInt("calculation_method", 0));
        jSONObjectOptJSONObject4 = jSONObject.optJSONObject("splash_compliance_bar");
        if (jSONObjectOptJSONObject4 != null) {
        }
        c7088k.m28510xp(jSONObject.optInt("show_poll_time", Integer.MIN_VALUE));
        c7088k.m28266ju(jSONObject.optString("adm"));
        c7088k.m28306mj(jSONObject.optBoolean("is_cache"));
        c7088k.m28203fo(jSONObject.optString("log_ext"));
        c7088k.m28516y(jSONObject.optString("cache_ext"));
        strOptString = jSONObject.optString("req_id");
        if (!TextUtils.isEmpty(strOptString)) {
            c7088k.m28212g(strOptString);
        }
        c7088k.m28429vf(jSONObject.optLong("cache_time"));
        c7088k.m28536z(jSONObject.optString("material_key"));
        c7088k.m28518y(jSONObject.optBoolean("need_get_materials"));
        c7088k.m28392t(jSONObject.optLong("s_send_ts"));
        c7088k.m28461vf(C7120wh.m28952vf(jSONObject.optJSONObject("wc_miniapp_info")));
        c7088k.m28126ab(jSONObject.optString("live_room_id", ""));
        c7088k.m28400tc(jSONObject.optInt("ad_type", 0));
        c7088k.m28166dg(jSONObject.optInt("live_interaction_type", 1));
        c7088k.m28229h(jSONObject.optString("ec_schema", ""));
        c7088k.m28155cz(jSONObject.optInt("draw_video_playcount", 2));
        jSONObjectOptJSONObject5 = jSONObject.optJSONObject("dynamic_join_coupon_style");
        if (jSONObjectOptJSONObject5 != null) {
        }
        c7088k.m28309mp(jSONObject.optString("ecom_live_params"));
        c7088k.m28394t(jSONObject.optJSONObject("group_info"));
        c7088k.m28441vf(C7081h.m28000vf(jSONObject.optJSONObject("coupon")));
        c7088k.m28439vf(C7074f.m27826vf(jSONObject.optJSONObject("live_info")));
        c7088k.m28436vf(C7068dd.m27744vf(jSONObject.optJSONObject("saas_info")));
        c7088k.m28465vf(C7124xp.m29014vf(jSONObject.optJSONObject("saas_on_click_material")));
        c7088k.m28167dh(jSONObject.optInt("live_sdk_status_while_first_click", -1001));
        jSONObjectOptJSONObject6 = jSONObject.optJSONObject("video_config");
        if (jSONObjectOptJSONObject6 != null) {
        }
        jSONObjectOptJSONObject7 = jSONObject.optJSONObject("click_trigger_config");
        if (jSONObjectOptJSONObject7 != null) {
        }
        c7088k.m28220gn(jSONObject.optInt("calculation_method_twist"));
        c7088k.m28344po(jSONObject.optString("dynamic_configs"));
        c7088k.m28521yf(jSONObject.optInt("gnd_prefetch_timing"));
        c7088k.m28296m(jSONObject.optString("gnd_prefetch_cache_key"));
        mapM28372rm = c7088k.m28372rm();
        if (mapM28372rm == null) {
        }
        strM28300mi = c7088k.m28300mi();
        if (strM28300mi != null) {
        }
        if (jSONObject3 != null) {
            mapM28372rm.put("style_category", Integer.valueOf(C7114td.m28836dt(c7088k)));
        }
        c7088k.m28267ju(jSONObject.optJSONObject("applist_info"));
        c7088k.m28159d(jSONObject.optInt("click_freq"));
        c7088k.m28328or(jSONObject.optInt("if_lpua_package"));
        c7088k.m28213g(jSONObject.optJSONObject("twist_config"));
        c7088k.m28204fo(jSONObject.optJSONObject("shake_interact_conf"));
        c7088k.m28537z(jSONObject.optJSONObject("twist_interact_conf"));
        c7088k.m28447vf(C7094mg.m28578vf(jSONObject));
        c7088k.m28477vf(jSONObject.optJSONObject("sdk_derive_info"));
        c7088k.m28236i(jSONObject.optInt("disable_video_join"));
        c7088k.m28514y(jSONObject.optInt("disable_top_bar"));
        c7088k.m28210g(jSONObject.optInt("disable_rtn_button"));
        c7088k.m28120a(jSONObject.optInt("web_monitor_rate", 0));
        c7088k.m28302mj(jSONObject.optInt("disable_slide_return"));
        c7088k.m28275kn(jSONObject.optInt("is_height_resize", 1));
        c7088k.m28124a(jSONObject.optBoolean("disable_safe_area"));
        jSONArrayOptJSONArray = jSONObject.optJSONArray("haptic");
        if (jSONArrayOptJSONArray != null) {
        }
        c7088k.m28391t(jSONObject.optInt("fix_click_sequence"));
        c7088k.m28281l(jSONObject.optJSONObject("_meta_life_record"));
        c7088k.m28324oi(i <= 0 ? i : jSONObject.optInt("_ad_index", 1));
        return c7088k;
    }

    /* JADX INFO: renamed from: vf */
    private static C7521vf m44829vf(JSONObject jSONObject, C7088k c7088k) {
        C7521vf c7521vf = new C7521vf();
        c7521vf.m32190vf(jSONObject.optString("id"));
        c7521vf.m32184a(jSONObject.optString("md5"));
        c7521vf.m32187t(jSONObject.optString("url"));
        c7521vf.m32189vf(jSONObject.optInt("scene"));
        return c7521vf;
    }

    /* JADX INFO: renamed from: vf */
    private static void m44830vf(C7088k c7088k, JSONObject jSONObject) {
        C7065cz c7065czMo28227h;
        if (c7088k == null || jSONObject == null) {
            return;
        }
        if ((C7096mp.m28597vf(c7088k) || C7061b.m27605vf(c7088k)) && (c7065czMo28227h = c7088k.mo28227h()) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reward_live_deep_link_params");
            C7059ab c7059ab = new C7059ab();
            if (jSONObjectOptJSONObject != null) {
                c7059ab.m27587vf(jSONObjectOptJSONObject.optString("reward_live_deep_link_user_id"));
                c7059ab.m27582i(jSONObjectOptJSONObject.optString("reward_live_deep_link_request_id"));
                c7059ab.m27578a(jSONObjectOptJSONObject.optString("reward_live_deep_link_room_id"));
                c7059ab.m27584t(jSONObjectOptJSONObject.optString("reawrd_live_short_touch_params"));
                c7059ab.m27580dt(jSONObjectOptJSONObject.optString("reawrd_live_extra_pangle_scheme_params"));
                c7059ab.m27586vf(jSONObjectOptJSONObject.optLong("reward_live_last_time"));
                c7088k.m28430vf(c7059ab);
            } else {
                Map<String, String> mapM54440vf = C11132mp.m54440vf(c7065czMo28227h.m27665a());
                if (mapM54440vf == null || mapM54440vf.size() <= 0) {
                    return;
                }
                c7059ab.m27587vf(mapM54440vf.get("user_id"));
                c7059ab.m27582i(mapM54440vf.get("request_id"));
                c7059ab.m27578a(mapM54440vf.get("room_id"));
                c7059ab.m27584t(mapM54440vf.get("live_short_touch_params"));
                c7059ab.m27580dt(mapM54440vf.get("extra_pangle_scheme_params"));
                c7088k.m28430vf(c7059ab);
            }
            c7088k.m28268ju(jSONObject.optBoolean("not_valid_download_url", false));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C7083i m44816a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7083i c7083i = new C7083i();
        c7083i.m28043t(jSONObject.optString("app_name"));
        c7083i.m28038dt(jSONObject.optString("package_name"));
        c7083i.m28036a(jSONObject.optString("download_url"));
        c7083i.m28045vf(jSONObject.optInt("score", 4));
        c7083i.m28035a(jSONObject.optInt("comment_num", 0));
        c7083i.m28042t(jSONObject.optInt("app_size", 0));
        c7083i.m28046vf(jSONObject.optString("quick_app_url", ""));
        return c7083i;
    }

    /* JADX INFO: renamed from: w */
    private static C7103ot m44832w(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7103ot c7103ot = new C7103ot();
        c7103ot.m28707vf(jSONObject.optInt("ah", 1));
        c7103ot.m28704a(jSONObject.optInt("am", 1));
        return c7103ot;
    }

    /* JADX INFO: renamed from: vf */
    private static C7066d m44826vf(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return null;
        }
        C7066d c7066d = new C7066d();
        double dOptDouble = jSONObject.optDouble("splash_clickarea", 1.0d);
        c7066d.m27721vf((int) ((dOptDouble == 1.0d || dOptDouble == 2.0d) ? dOptDouble : 1.0d));
        c7066d.m27709mj(jSONObject.optInt("splash_style_id", 0));
        c7066d.m27722vf(jSONObject.optString("splash_clicktext", ""));
        c7066d.m27684a(jSONObject.optInt("area_height", 50));
        c7066d.m27715t(jSONObject.optInt("area_width", 236));
        if (i == 2) {
            c7066d.m27691dt(jSONObject.optInt("area_blank_height", 32));
        } else {
            c7066d.m27691dt(jSONObject.optInt("area_blank_height", 82));
        }
        c7066d.m27700i(jSONObject.optInt("half_blank_height", 56));
        c7066d.m27685a(jSONObject.optString("btn_background_dest_color", "#008DEA"));
        c7066d.m27716t(jSONObject.optString("top_splash_clicktext"));
        c7066d.m27723vf(jSONObject.optJSONObject("text_config"));
        c7066d.m27686a(jSONObject.optJSONObject("top_text_config"));
        c7066d.m27728y(jSONObject.optInt("sliding_distance", 5));
        c7066d.m27724vf(jSONObject.optJSONObject("slide_area"), i);
        c7066d.m27726w(jSONObject.optInt("splash_load_time_optimization"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mock_interact");
        if (jSONObjectOptJSONObject != null) {
            try {
                c7066d.m27720vf((float) jSONObjectOptJSONObject.optDouble("enable_ratio", 0.0d));
                c7066d.m27696g(jSONObjectOptJSONObject.optInt("backup_add", 0));
                c7066d.m27694fo(jSONObjectOptJSONObject.optInt("slide_direction", 0));
                c7066d.m27730z(jSONObjectOptJSONObject.optInt("slide_threshold", 55));
                c7066d.m27705l(jSONObjectOptJSONObject.optInt("view_height_dynamic", 0));
                c7066d.m27683a((float) jSONObjectOptJSONObject.optDouble("view_height_percent", 0.0d));
                c7066d.m27703ju(jSONObjectOptJSONObject.optInt("view_post", 100));
                c7066d.m27698h(jSONObjectOptJSONObject.optInt("ignore_up", 0));
                c7066d.m27707lg(jSONObjectOptJSONObject.optInt("long_press_duration", 0));
                c7066d.m27714qa(jSONObjectOptJSONObject.optInt("long_press_threshold", 10));
            } catch (Exception unused) {
                C8826qa.m41125dt("SplashControl", "interact parse error");
            }
        }
        return c7066d;
    }

    /* JADX INFO: renamed from: t */
    public static C7107pw m44820t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7107pw c7107pw = new C7107pw();
        c7107pw.m28742t(jSONObject.optString("ugen_dialog_md5"));
        c7107pw.m28740a(jSONObject.optString("ugen_dialog_url"));
        c7107pw.m28744vf(jSONObject.optString("dialog_style"));
        return c7107pw;
    }

    /* JADX INFO: renamed from: dt */
    public static C7121ww m44817dt(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7121ww c7121ww = new C7121ww();
        c7121ww.m28971dt(jSONObject.optString("bg_url"));
        c7121ww.m28973t(jSONObject.optString("title"));
        c7121ww.m28975vf(jSONObject.optString("reward_image_url"));
        c7121ww.m28970a(jSONObject.optString("reward_title"));
        c7121ww.m28972i(jSONObject.optString(MediaFormat.KEY_SUBTITLE));
        return c7121ww;
    }

    /* JADX INFO: renamed from: i */
    public static C7119w m44818i(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7119w c7119w = new C7119w();
        c7119w.m28928dt(jSONObject.optString("developer_name"));
        c7119w.m28925a(jSONObject.optString("app_version"));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("permissions");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            c7119w.m28926a(jSONArrayOptJSONArray);
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    c7119w.m28945vf(jSONObjectOptJSONObject.optString("permission_name"), jSONObjectOptJSONObject.optString("permission_desc"));
                }
            }
        }
        c7119w.m28944vf(jSONObject.optString("permissions_url"));
        c7119w.m28943vf(jSONObject.optInt("score", 0));
        c7119w.m28946vf(jSONObject.optJSONArray("creative_tags"));
        c7119w.m28935i(jSONObject.optString("privacy_policy_url"));
        c7119w.m28948w(jSONObject.optString("desc_url"));
        c7119w.m28939mj(jSONObject.optString("reg_number"));
        c7119w.m28950y(jSONObject.optString("reg_url"));
        c7119w.m28930fo(jSONObject.optString("app_name"));
        c7119w.m28932g(jSONObject.optString("package_name"));
        return c7119w;
    }

    /* JADX INFO: renamed from: mj */
    private static Map<String, Object> m44819mj(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!TextUtils.isEmpty(next)) {
                map.put(next, jSONObject.opt(next));
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0088  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m44824vf(C7088k c7088k, int i) {
        if (TextUtils.isEmpty(c7088k.mo28171dt()) || c7088k.mo28171dt().length() <= 1) {
            return 401;
        }
        int iM44821vf = m44821vf(c7088k.mo28227h());
        if (iM44821vf != 200) {
            return iM44821vf;
        }
        int iM44823vf = m44823vf(c7088k);
        if (iM44823vf != 200) {
            return iM44823vf;
        }
        int iMo28209g = c7088k.mo28209g();
        if (iMo28209g == 2 || iMo28209g == 3) {
            if (TextUtils.isEmpty(c7088k.mo28513y())) {
                return 405;
            }
        } else if (iMo28209g == 4) {
            iM44823vf = m44822vf(c7088k.mo28284lg());
            if (iM44823vf != 200) {
                return iM44823vf;
            }
        } else if (iMo28209g == 5 && TextUtils.isEmpty(c7088k.m28370rj())) {
            return 408;
        }
        int iM28539zc = c7088k.m28539zc();
        if (iM28539zc == 2 || iM28539zc == 3 || iM28539zc == 4) {
            iM44823vf = m44815a(c7088k.m28346pv());
            if (iM44823vf != 200) {
            }
        } else if (iM28539zc == 5 || iM28539zc == 15) {
            iM44823vf = C7104ox.m28712fo(c7088k);
            if (iM44823vf != 200) {
                return iM44823vf;
            }
        } else if (iM28539zc != 16) {
            if (iM28539zc == 166 && (iM44823vf = m44814a(c7088k, i)) != 200) {
                return iM44823vf;
            }
        }
        return iM44823vf;
    }

    /* JADX INFO: renamed from: a */
    private static int m44814a(C7088k c7088k, int i) {
        if (i != 3 && i != 4 && i != 0) {
            if (!C7096mp.m28597vf(c7088k)) {
                return 416;
            }
            if (TextUtils.isEmpty(C7096mp.m28595mj(c7088k))) {
                return 417;
            }
        }
        return 200;
    }

    /* JADX INFO: renamed from: vf */
    private static int m44823vf(C7088k c7088k) {
        if (c7088k.m28539zc() != 166 || !C7096mp.m28597vf(c7088k) || C9414td.m44756i()) {
            return 200;
        }
        C8826qa.m41126t("穿山甲sdk没有集成点播/直播aar，不支持直播物料");
        return 404;
    }

    /* JADX INFO: renamed from: vf */
    private static int m44821vf(C7065cz c7065cz) {
        if (c7065cz == null) {
            return 200;
        }
        if (!TextUtils.isEmpty(c7065cz.m27665a()) && !TextUtils.isEmpty(c7065cz.m27667dt())) {
            return (c7065cz.m27668i() == 1 || c7065cz.m27668i() == 2) ? 200 : 403;
        }
        if (TextUtils.isEmpty(c7065cz.m27665a())) {
            return 402;
        }
        return TTAdConstant.DEEPLINK_FALL_BACK_CODE;
    }

    /* JADX INFO: renamed from: vf */
    private static int m44822vf(C7083i c7083i) {
        if (c7083i == null) {
            return 406;
        }
        return TextUtils.isEmpty(c7083i.m28034a()) ? 407 : 200;
    }

    /* JADX INFO: renamed from: a */
    private static int m44815a(List<C7109r> list) {
        if (list == null) {
            return TTAdConstant.IMAGE_LIST_CODE;
        }
        if (list.size() <= 0) {
            return TTAdConstant.IMAGE_LIST_SIZE_CODE;
        }
        for (C7109r c7109r : list) {
            if (c7109r == null) {
                return TTAdConstant.IMAGE_CODE;
            }
            if (TextUtils.isEmpty(c7109r.m28759vf())) {
                return TTAdConstant.IMAGE_URL_CODE;
            }
        }
        return 200;
    }

    /* JADX INFO: renamed from: vf */
    public static void m44831vf(List<C7088k> list) {
        if (list == null || list.size() <= 1) {
            return;
        }
        List<C7088k> listSubList = list.subList(1, list.size());
        JSONArray jSONArray = new JSONArray();
        Iterator<C7088k> it = listSubList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m28288ll());
        }
        if (jSONArray.length() > 0) {
            list.get(0).m28190f(jSONArray.toString());
        }
    }

    /* JADX INFO: renamed from: y */
    private static int m44833y(JSONObject jSONObject) {
        int i = 4;
        if (Constants.Stage.DOWNLOAD.equals(C10556t.m51576vf(jSONObject))) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app");
            String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("package_name") : null;
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString("package_name");
            }
            if (C9031ju.m42398i(C9390c.getContext(), strOptString)) {
                return 4;
            }
            i = 2;
            if (TextUtils.isEmpty(jSONObject.optString("market_url", ""))) {
                return C8064a.m36148vf(jSONObject) ? 2 : 1;
            }
        }
        return i;
    }
}

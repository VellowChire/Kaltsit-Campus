package com.baidu.mobads.sdk.internal.p232b;

import com.baidu.mobads.proxy.C5662R;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5721a implements IOAdEventListener {

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.b.a$a */
    public static class a {

        /* JADX INFO: renamed from: A */
        public static final String f21144A = "ic_white_cross";

        /* JADX INFO: renamed from: B */
        public static final String f21145B = "ic_gray_complaints";

        /* JADX INFO: renamed from: C */
        public static final String f21146C = "ic_gray_low_quality";

        /* JADX INFO: renamed from: D */
        public static final String f21147D = "ic_gray_repeat";

        /* JADX INFO: renamed from: E */
        public static final String f21148E = "ic_gray_unlike";

        /* JADX INFO: renamed from: F */
        public static final String f21149F = "ic_white_ad_logo_gray_bg";

        /* JADX INFO: renamed from: G */
        public static final String f21150G = "ic_white_bqt_logo_gray_bg";

        /* JADX INFO: renamed from: H */
        public static final String f21151H = "ic_white_shake_gesture";

        /* JADX INFO: renamed from: I */
        public static final String f21152I = "ic_arrow_up";

        /* JADX INFO: renamed from: J */
        public static final String f21153J = "ic_blue_no_ad";

        /* JADX INFO: renamed from: K */
        public static final String f21154K = "ic_fallback_gray";

        /* JADX INFO: renamed from: L */
        public static final String f21155L = "ic_gift_box";

        /* JADX INFO: renamed from: M */
        public static final String f21156M = "ic_gift_ribbon";

        /* JADX INFO: renamed from: N */
        public static final String f21157N = "ic_gold_star";

        /* JADX INFO: renamed from: O */
        public static final String f21158O = "ic_gray_left_quot";

        /* JADX INFO: renamed from: P */
        public static final String f21159P = "ic_gray_right_quot";

        /* JADX INFO: renamed from: Q */
        public static final String f21160Q = "ic_gray_star";

        /* JADX INFO: renamed from: R */
        public static final String f21161R = "ic_half_gold_star";

        /* JADX INFO: renamed from: S */
        public static final String f21162S = "ic_orange_cross";

        /* JADX INFO: renamed from: T */
        public static final String f21163T = "ic_twist_phone";

        /* JADX INFO: renamed from: U */
        public static final String f21164U = "ic_white_answer_error";

        /* JADX INFO: renamed from: V */
        public static final String f21165V = "ic_white_answer_right";

        /* JADX INFO: renamed from: W */
        public static final String f21166W = "ic_white_ad_logo";

        /* JADX INFO: renamed from: X */
        public static final String f21167X = "ic_white_cross_in_circle";

        /* JADX INFO: renamed from: Y */
        public static final String f21168Y = "ic_black_arrow_left";

        /* JADX INFO: renamed from: Z */
        public static final String f21169Z = "ic_black_three_points";

        /* JADX INFO: renamed from: a */
        public static final String f21170a = "rsp_big_red_heart";

        /* JADX INFO: renamed from: aA */
        public static final String f21171aA = "ic_white_three_points";

        /* JADX INFO: renamed from: aB */
        public static final String f21172aB = "ic_white_voice";

        /* JADX INFO: renamed from: aC */
        public static final String f21173aC = "ic_white_voice_mute";

        /* JADX INFO: renamed from: aD */
        public static final String f21174aD = "ic_white_pause_gray_round";

        /* JADX INFO: renamed from: aE */
        public static final String f21175aE = "ic_yellow_dl_black_bg";

        /* JADX INFO: renamed from: aF */
        public static final String f21176aF = "ic_yellow_lp_black_bg";

        /* JADX INFO: renamed from: aG */
        public static final String f21177aG = "ic_live";

        /* JADX INFO: renamed from: aH */
        public static final String f21178aH = "ic_rmb";

        /* JADX INFO: renamed from: aI */
        public static final String f21179aI = "ic_highest";

        /* JADX INFO: renamed from: aJ */
        public static final String f21180aJ = "bg_magnetic_sticker_center";

        /* JADX INFO: renamed from: aK */
        public static final String f21181aK = "bg_magnetic_sticker_right";

        /* JADX INFO: renamed from: aL */
        public static final String f21182aL = "ic_bookmark_line";

        /* JADX INFO: renamed from: aM */
        public static final String f21183aM = "ic_fb_img_splash";

        /* JADX INFO: renamed from: aN */
        public static final String f21184aN = "ic_entry_guidance_default_icon";

        /* JADX INFO: renamed from: aO */
        public static final String f21185aO = "ic_entry_guidance_arrow";

        /* JADX INFO: renamed from: aP */
        public static final String f21186aP = "splash_noti_bg";

        /* JADX INFO: renamed from: aQ */
        public static final String f21187aQ = "tpl_discount_bg";

        /* JADX INFO: renamed from: aa */
        public static final String f21188aa = "ic_gray_ad";

        /* JADX INFO: renamed from: ab */
        public static final String f21189ab = "ic_gray_ad_logo";

        /* JADX INFO: renamed from: ac */
        public static final String f21190ac = "ic_gray_bqt_logo";

        /* JADX INFO: renamed from: ad */
        public static final String f21191ad = "ic_gray_cross_black_round";

        /* JADX INFO: renamed from: ae */
        public static final String f21192ae = "ic_gray_cross_white_oval";

        /* JADX INFO: renamed from: af */
        public static final String f21193af = "ic_gray_logo";

        /* JADX INFO: renamed from: ag */
        public static final String f21194ag = "ic_slide_arrow_duplicate";

        /* JADX INFO: renamed from: ah */
        public static final String f21195ah = "ic_slide_arrow_point";

        /* JADX INFO: renamed from: ai */
        public static final String f21196ai = "ic_white_ad_gray_bg";

        /* JADX INFO: renamed from: aj */
        public static final String f21197aj = "ic_white_arrow_left";

        /* JADX INFO: renamed from: ak */
        public static final String f21198ak = "ic_white_arrow_right";

        /* JADX INFO: renamed from: al */
        public static final String f21199al = "ic_white_bqt_gray_bg";

        /* JADX INFO: renamed from: am */
        public static final String f21200am = "ic_white_bqt_logo";

        /* JADX INFO: renamed from: an */
        public static final String f21201an = "ic_white_comments";

        /* JADX INFO: renamed from: ao */
        public static final String f21202ao = "ic_white_cross_circle_shadow";

        /* JADX INFO: renamed from: ap */
        public static final String f21203ap = "ic_white_finger_shadow";

        /* JADX INFO: renamed from: aq */
        public static final String f21204aq = "ic_white_logo";

        /* JADX INFO: renamed from: ar */
        public static final String f21205ar = "ic_white_logo_gray_bg";

        /* JADX INFO: renamed from: as */
        public static final String f21206as = "ic_white_replay";

        /* JADX INFO: renamed from: at */
        public static final String f21207at = "ic_white_replay_gray_round";

        /* JADX INFO: renamed from: au */
        public static final String f21208au = "ic_white_speed075";

        /* JADX INFO: renamed from: av */
        public static final String f21209av = "ic_white_speed100";

        /* JADX INFO: renamed from: aw */
        public static final String f21210aw = "ic_white_speed125";

        /* JADX INFO: renamed from: ax */
        public static final String f21211ax = "ic_white_speed150";

        /* JADX INFO: renamed from: ay */
        public static final String f21212ay = "ic_white_speed175";

        /* JADX INFO: renamed from: az */
        public static final String f21213az = "ic_white_speed200";

        /* JADX INFO: renamed from: b */
        public static final String f21214b = "rsp_small_red_heart";

        /* JADX INFO: renamed from: c */
        public static final String f21215c = "bg_blur_white";

        /* JADX INFO: renamed from: d */
        public static final String f21216d = "bg_app_icon";

        /* JADX INFO: renamed from: e */
        public static final String f21217e = "bg_hot_recommendation";

        /* JADX INFO: renamed from: f */
        public static final String f21218f = "bg_black_round_rectangle";

        /* JADX INFO: renamed from: g */
        public static final String f21219g = "bg_red_rectangle";

        /* JADX INFO: renamed from: h */
        public static final String f21220h = "bg_red_circle";

        /* JADX INFO: renamed from: i */
        public static final String f21221i = "bg_red_ribbon_rectangle";

        /* JADX INFO: renamed from: j */
        public static final String f21222j = "bg_red_ribbon_circle";

        /* JADX INFO: renamed from: k */
        public static final String f21223k = "ic_video_play";

        /* JADX INFO: renamed from: l */
        public static final String f21224l = "ic_stars";

        /* JADX INFO: renamed from: m */
        public static final String f21225m = "ic_fallback";

        /* JADX INFO: renamed from: n */
        public static final String f21226n = "ic_guide_circle";

        /* JADX INFO: renamed from: o */
        public static final String f21227o = "ic_guide_finger";

        /* JADX INFO: renamed from: p */
        public static final String f21228p = "ic_white_play";

        /* JADX INFO: renamed from: q */
        public static final String f21229q = "ic_white_pause";

        /* JADX INFO: renamed from: r */
        public static final String f21230r = "ic_white_apo";

        /* JADX INFO: renamed from: s */
        public static final String f21231s = "ic_white_dl";

        /* JADX INFO: renamed from: t */
        public static final String f21232t = "ic_white_link";

        /* JADX INFO: renamed from: u */
        public static final String f21233u = "ic_white_fullscreen_shrink";

        /* JADX INFO: renamed from: v */
        public static final String f21234v = "ic_white_fullscreen_stretch";

        /* JADX INFO: renamed from: w */
        public static final String f21235w = "ic_black_cross";

        /* JADX INFO: renamed from: x */
        public static final String f21236x = "ic_white_cross_dark_round";

        /* JADX INFO: renamed from: y */
        public static final String f21237y = "ic_gray_cross";

        /* JADX INFO: renamed from: z */
        public static final String f21238z = "ic_light_gray_cross";
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.b.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final String f21239a = "layout_bd_oauth_sdk_webview_with_title";

        /* JADX INFO: renamed from: b */
        public static final String f21240b = "layout_bd_oauth_sdk_network_unavailable";

        /* JADX INFO: renamed from: c */
        public static final String f21241c = "layout_bd_oauth_sdk_loading_timeout";

        /* JADX INFO: renamed from: d */
        public static final String f21242d = "oauth_title_back";

        /* JADX INFO: renamed from: e */
        public static final String f21243e = "oauth_webview_container";

        /* JADX INFO: renamed from: f */
        public static final String f21244f = "oauth_title";

        /* JADX INFO: renamed from: g */
        public static final String f21245g = "btn_network_settings";

        /* JADX INFO: renamed from: h */
        public static final String f21246h = "btn_retry";
    }

    /* JADX INFO: renamed from: c */
    private Integer m18155c(String str) {
        return null;
    }

    /* JADX INFO: renamed from: d */
    private Integer m18156d(String str) {
        return null;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        Integer numM18156d;
        if (iOAdEvent != null) {
            String type = iOAdEvent.getType();
            Map<String, Object> data = iOAdEvent.getData();
            String str = (String) data.get("name");
            if ("drawable".equals(type)) {
                numM18156d = m18154b(str);
            } else if (DinamicConstant.DEFAULT_TEMPLATE_TYPE.equals(type)) {
                numM18156d = m18153a(str);
            } else if ("string".equals(type)) {
                numM18156d = m18155c(str);
            } else {
                numM18156d = "style".equals(type) ? m18156d(str) : null;
            }
            data.put("id", numM18156d);
        }
    }

    /* JADX INFO: renamed from: b */
    private Integer m18154b(String str) {
        if (a.f21215c.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_blur_white);
        }
        if (a.f21216d.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_app_icon);
        }
        if (a.f21217e.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_hot_recommendation);
        }
        if (a.f21218f.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_black_round_rectangle);
        }
        if (a.f21219g.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_red_rect);
        }
        if (a.f21220h.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_red_circle);
        }
        if (a.f21221i.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_red_ribbon_rect);
        }
        if (a.f21222j.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_red_ribbon_circle);
        }
        if (a.f21223k.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_video_play);
        }
        if (a.f21224l.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_stars);
        }
        if (a.f21225m.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_fallback);
        }
        if (a.f21226n.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_guide_circle);
        }
        if (a.f21227o.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_guide_finger);
        }
        if (a.f21228p.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_play);
        }
        if (a.f21229q.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_pause);
        }
        if (a.f21230r.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_apo);
        }
        if (a.f21231s.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_dl);
        }
        if (a.f21232t.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_link);
        }
        if (a.f21233u.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_fullscreen_shrink);
        }
        if (a.f21234v.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_fullscreen_stretch);
        }
        if (a.f21235w.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_black_cross);
        }
        if (a.f21236x.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_cross_dark_round);
        }
        if (a.f21170a.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_rsp_big_red_heart);
        }
        if (a.f21214b.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_rsp_small_red_heart);
        }
        if (a.f21237y.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_cross);
        }
        if (a.f21238z.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_light_gray_cross);
        }
        if (a.f21144A.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_cross);
        }
        if (a.f21145B.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_complaints);
        }
        if (a.f21146C.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_low_quality);
        }
        if (a.f21147D.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_repeat);
        }
        if (a.f21148E.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_unlike);
        }
        if (a.f21149F.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_ad_logo_gray_bg);
        }
        if (a.f21150G.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_bqt_logo_gray_bg);
        }
        if (a.f21151H.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_shake_gesture);
        }
        if (a.f21152I.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_arrow_up);
        }
        if (a.f21153J.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_blue_no_ad);
        }
        if (a.f21154K.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_fallback_gray);
        }
        if (a.f21155L.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gift_box);
        }
        if (a.f21156M.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gift_ribbon);
        }
        if (a.f21157N.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gold_star);
        }
        if (a.f21158O.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_left_quot);
        }
        if (a.f21159P.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_right_quot);
        }
        if (a.f21160Q.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_star);
        }
        if (a.f21161R.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_half_gold_star);
        }
        if (a.f21162S.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_orange_cross);
        }
        if (a.f21163T.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_twist_phone);
        }
        if (a.f21166W.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_ad_logo);
        }
        if (a.f21164U.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_answer_error);
        }
        if (a.f21165V.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_answer_right);
        }
        if (a.f21167X.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_cross_in_circle);
        }
        if (a.f21168Y.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_black_arrow_left);
        }
        if (a.f21169Z.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_black_three_points);
        }
        if (a.f21188aa.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_ad);
        }
        if (a.f21189ab.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_ad_logo);
        }
        if (a.f21190ac.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_bqt_logo);
        }
        if (a.f21191ad.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_cross_black_round);
        }
        if (a.f21192ae.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_cross_white_oval);
        }
        if (a.f21193af.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_gray_logo);
        }
        if (a.f21194ag.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_slide_arrow_duplicate);
        }
        if (a.f21195ah.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_slide_arrow_point);
        }
        if (a.f21196ai.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_ad_gray_bg);
        }
        if (a.f21197aj.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_arrow_left);
        }
        if (a.f21198ak.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_arrow_right);
        }
        if (a.f21199al.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_bqt_gray_bg);
        }
        if (a.f21200am.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_bqt_logo);
        }
        if (a.f21201an.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_comments);
        }
        if (a.f21202ao.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_cross_circle_shadow);
        }
        if (a.f21203ap.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_finger_shadow);
        }
        if (a.f21204aq.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_logo);
        }
        if (a.f21205ar.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_logo_gray_bg);
        }
        if (a.f21174aD.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_pause_gray_round);
        }
        if (a.f21206as.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_replay);
        }
        if (a.f21207at.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_replay_gray_round);
        }
        if (a.f21208au.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_speed075);
        }
        if (a.f21209av.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_speed100);
        }
        if (a.f21210aw.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_speed125);
        }
        if (a.f21211ax.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_speed150);
        }
        if (a.f21212ay.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_speed175);
        }
        if (a.f21213az.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_speed200);
        }
        if (a.f21171aA.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_three_points);
        }
        if (a.f21172aB.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_voice);
        }
        if (a.f21173aC.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_white_voice_mute);
        }
        if (a.f21175aE.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_yellow_dl_black_bg);
        }
        if (a.f21176aF.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_yellow_lp_black_bg);
        }
        if (a.f21177aG.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_live);
        }
        if (a.f21179aI.equals(str)) {
            return Integer.valueOf(C5662R.drawable.highest);
        }
        if (a.f21178aH.equals(str)) {
            return Integer.valueOf(C5662R.drawable.rmb);
        }
        if (a.f21180aJ.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_magnetic_sticker_middle);
        }
        if (a.f21181aK.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_magnetic_sticker_right);
        }
        if (a.f21182aL.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_mob_ad_bookmark_line);
        }
        if (a.f21183aM.equals(str)) {
            return Integer.valueOf(C5662R.drawable.fb_img);
        }
        if (a.f21184aN.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_splash_guide_default_icon);
        }
        if (a.f21185aO.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_ic_splash_guide_arrow);
        }
        if (a.f21186aP.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_bg_splash_noti_bg);
        }
        if (a.f21187aQ.equals(str)) {
            return Integer.valueOf(C5662R.drawable.bd_mob_tpl_discount_bg);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static Integer m18153a(String str) {
        if (b.f21239a.equals(str)) {
            return Integer.valueOf(C5662R.layout.layout_bd_oauth_sdk_webview_with_title);
        }
        if (b.f21240b.equals(str)) {
            return Integer.valueOf(C5662R.layout.layout_bd_oauth_sdk_network_unavailable);
        }
        if (b.f21241c.equals(str)) {
            return Integer.valueOf(C5662R.layout.layout_bd_oauth_sdk_loading_timeout);
        }
        if (b.f21244f.equals(str)) {
            return Integer.valueOf(C5662R.id.oauth_title);
        }
        if (b.f21242d.equals(str)) {
            return Integer.valueOf(C5662R.id.oauth_title_back);
        }
        if (b.f21243e.equals(str)) {
            return Integer.valueOf(C5662R.id.oauth_webview_container);
        }
        if (b.f21245g.equals(str)) {
            return Integer.valueOf(C5662R.id.btn_network_settings);
        }
        if (b.f21246h.equals(str)) {
            return Integer.valueOf(C5662R.id.btn_retry);
        }
        return null;
    }
}

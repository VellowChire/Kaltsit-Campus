package com.byazt.p587pl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.anythink.core.common.p119f.C4582g;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7107pw;
import com.byazt.p271az.C7115tn;
import com.byazt.p326dk.C7521vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p595pw.C9530i;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10339t;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11133n;
import com.byazt.sql.C9992vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.pl.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_REAL_TIME, 88})
public class C9488fo {
    /* JADX INFO: renamed from: vf */
    public static int m45371vf(C7088k c7088k) {
        C9992vf c9992vfM28290ls;
        JSONObject jSONObjectM48241t;
        int iOptInt;
        if (c7088k == null || (c9992vfM28290ls = c7088k.m28290ls()) == null || (jSONObjectM48241t = c9992vfM28290ls.m48241t()) == null || (iOptInt = jSONObjectM48241t.optInt("pre_request_ad_num", 4)) <= 0) {
            return 4;
        }
        return iOptInt;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m45365a(C7088k c7088k) {
        C9992vf c9992vfM28290ls;
        JSONObject jSONObjectM48241t;
        return (c7088k == null || (c9992vfM28290ls = c7088k.m28290ls()) == null || (jSONObjectM48241t = c9992vfM28290ls.m48241t()) == null || jSONObjectM48241t.optInt("reward_slide_type", 0) != 1) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m45370t(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        int iM28399tc = c7088k.m28399tc();
        C7521vf c7521vfM28165dg = c7088k.m28165dg();
        return c7521vfM28165dg != null && iM28399tc == 1 && c7521vfM28165dg.m32185dt() == 4;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m45366dt(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        int iM28399tc = c7088k.m28399tc();
        C7521vf c7521vfM28165dg = c7088k.m28165dg();
        return c7521vfM28165dg != null && iM28399tc == 1 && c7521vfM28165dg.m32185dt() == 3;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m45368i(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        int iM28399tc = c7088k.m28399tc();
        C7521vf c7521vfM28165dg = c7088k.m28165dg();
        return c7521vfM28165dg != null && iM28399tc == 1 && c7521vfM28165dg.m32185dt() == 2;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m45377w(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        return m45369mj(c7088k) || m45378y(c7088k);
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m45369mj(C7088k c7088k) {
        return (c7088k == null || c7088k.m28399tc() != 1 || C7115tn.m28861vf(c7088k)) ? false : true;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m45378y(C7088k c7088k) {
        return c7088k != null && c7088k.m28244if() > 0;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m45373vf(C7088k c7088k, View view, boolean z) {
        JSONObject jSONObjectM28288ll = c7088k.m28288ll();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            boolean z2 = false;
            jSONObject.put("voice_control", c7088k.m28388sz() == 1);
            Context context = C9390c.getContext();
            jSONObject3.put("width", C11112ab.m54235dt(context, C11112ab.m54234dt(context)));
            jSONObject3.put("height", C11112ab.m54235dt(context, C11112ab.m54244i(context)));
            if (view != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("width", C11112ab.m54235dt(context, width) * 1.0f);
                jSONObject4.put("height", C11112ab.m54235dt(context, height) * 1.0f);
                jSONObject2.put("content_size", jSONObject4);
            }
            jSONObject2.put("screen_size", jSONObject3);
            jSONObjectM28288ll.put("env_info", jSONObject2);
            jSONObjectM28288ll.put(C3770a.f5520v, jSONObject);
            jSONObjectM28288ll.put("meta_hashcode", c7088k.m28315n());
            if (z && C9390c.m44357a().m52219ag()) {
                z2 = true;
            }
            jSONObjectM28288ll.put("gesture_through_enable", z2);
            jSONObjectM28288ll.put("is_adapt_two_finger", C9390c.m44357a().m52230cf());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObjectM28288ll;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m45364a(final boolean z, final String str, final InterfaceC9492t interfaceC9492t) {
        if (interfaceC9492t != null) {
            C8811fo.m40998a().post(new AbstractRunnableC10183mj("tt_ugen_tpl") { // from class: com.byazt.pl.fo.1
                @Override // java.lang.Runnable
                public void run() {
                    if (z) {
                        interfaceC9492t.mo30652vf(str);
                    } else {
                        interfaceC9492t.mo30651vf();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m45363a(String str, final String str2, final InterfaceC9492t interfaceC9492t) {
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            m45364a(false, (String) null, interfaceC9492t);
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = str;
        }
        C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
        if (c10339tM53994t == null) {
            m45364a(false, (String) null, interfaceC9492t);
        } else {
            c10339tM53994t.m50510vf(str);
            c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.pl.fo.2
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    if (c11065a != null) {
                        try {
                            if (c11065a.m53977g() && c11065a.m53978i() != null) {
                                InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951iM54445vf = C11133n.m54445vf("ugeno_template_kv");
                                String strM53978i = c11065a.m53978i();
                                interfaceSharedPreferencesC9951iM54445vf.put(str2, strM53978i);
                                C9488fo.m45364a(true, strM53978i, interfaceC9492t);
                                return;
                            }
                        } catch (Exception unused) {
                            C9488fo.m45364a(false, (String) null, interfaceC9492t);
                            return;
                        }
                    }
                    C9488fo.m45364a(false, (String) null, interfaceC9492t);
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    C9488fo.m45364a(false, (String) null, interfaceC9492t);
                }
            });
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m45367g(C7088k c7088k) {
        return (c7088k == null || c7088k.m28154cw() == null) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m45376vf(Context context, C7088k c7088k, String str) {
        return m45362a(context, c7088k, str) == 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m45362a(Context context, C7088k c7088k, String str) {
        if (c7088k == null) {
            return -1;
        }
        C7107pw c7107pwM28154cw = c7088k.m28154cw();
        if (c7107pwM28154cw == null) {
            return -2;
        }
        if (TextUtils.isEmpty(str)) {
            return -3;
        }
        if (str.length() > 15) {
            return 4;
        }
        if (context != null && context.getResources().getConfiguration().orientation != 1) {
            return 9;
        }
        String strM28739a = c7107pwM28154cw.m28739a();
        if (m45374vf(strM28739a, c7107pwM28154cw.m28741t(), (InterfaceC9492t) null) == null) {
            return TextUtils.isEmpty(strM28739a) ? 2 : 3;
        }
        return 1;
    }

    /* JADX INFO: renamed from: vf */
    public static String m45372vf(Context context, String str, C7088k c7088k, String str2) {
        C7107pw c7107pwM28154cw = c7088k.m28154cw();
        JSONObject jSONObjectM28243ie = c7088k.m28243ie();
        if (str == null) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put(C4582g.a.f12064p, str2);
            }
            String strM28345pr = c7088k.m28345pr();
            if (!TextUtils.isEmpty(strM28345pr)) {
                jSONObject.put("description", strM28345pr);
            }
            if (jSONObjectM28243ie != null) {
                jSONObject.put("easy_pl_material", jSONObjectM28243ie.toString());
            }
            if (c7107pwM28154cw != null) {
                jSONObject.put("ugen_dialog_url", c7107pwM28154cw.m28739a());
                jSONObject.put("ugen_dialog_md5", c7107pwM28154cw.m28741t());
            }
            if (context != null) {
                if (context.getResources().getConfiguration().orientation == 1) {
                    jSONObject.put("vertical", "true");
                } else {
                    jSONObject.put("vertical", "false");
                }
            }
            return jSONObject.toString();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m45374vf(String str, String str2, InterfaceC9492t interfaceC9492t) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            if (interfaceC9492t != null) {
                interfaceC9492t.mo30651vf();
            }
            return null;
        }
        InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951iM54445vf = C11133n.m54445vf("ugeno_template_kv");
        if (interfaceSharedPreferencesC9951iM54445vf == null) {
            if (interfaceC9492t != null) {
                interfaceC9492t.mo30651vf();
            }
            return null;
        }
        try {
            str3 = interfaceSharedPreferencesC9951iM54445vf.get(str2, "");
        } catch (Exception unused) {
            if (interfaceC9492t != null) {
                interfaceC9492t.mo30651vf();
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            if (interfaceC9492t != null) {
                interfaceC9492t.mo30652vf(str3);
            }
            return new JSONObject(str3);
        }
        if (!TextUtils.isEmpty(str)) {
            m45363a(str, str2, interfaceC9492t);
            return null;
        }
        if (interfaceC9492t != null) {
            interfaceC9492t.mo30651vf();
        }
        return null;
    }
}

package com.byazt.xft;

import android.content.Context;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p575oy.C9390c;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.wft.C10436a;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xft.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1919, 16})
public class C10710vf {

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f49014vf = false;

    /* JADX INFO: renamed from: vf */
    private static void m52544vf(Context context, C10706a c10706a) {
        if (c10706a != null && C10436a.f47462vf == null && C8806c.m40980vf(C9390c.getContext()) && c10706a.m52509dt()) {
            String path = C8821mj.m41055a(context, false, null).getPath();
            String string = C9151a.m42946vf(context).toString();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("buffer_dir_path", path + "/aa");
                jSONObject.putOpt("log_dir_path", string + "/aa");
                Boolean bool = Boolean.TRUE;
                jSONObject.putOpt(ProtocolConst.KEY_COMPRESS, bool);
                jSONObject.putOpt("encrypt", bool);
                jSONObject.putOpt(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, Integer.valueOf(c10706a.m52512vf()));
                jSONObject.putOpt("log_file_exp_days", Integer.valueOf(c10706a.m52507a()));
                jSONObject.putOpt("max_dir_size", Integer.valueOf(c10706a.m52510t() * 1048576));
                jSONObject.putOpt("per_size", 2097152);
                jSONObject.putOpt("offload_main_write", bool);
                if (!C10709t.m52537vf(context, jSONObject)) {
                    C8826qa.m41125dt("ACL", "init failed");
                    return;
                }
                C8826qa.m41134vf(new C10708i());
                C10709t.m52531vf(context, "3892", ((InterfaceC9824t) C9619dt.getService("embed_applog")).getDid());
                C10709t.m52533vf("mon.zijieapi.com");
                f49014vf = true;
                C10709t.m52527t();
            } catch (JSONException e) {
                C8826qa.m41125dt("ACL", "init failed:" + e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m52545vf(C10706a c10706a) {
        if (!f49014vf) {
            m52544vf(C9390c.getContext(), c10706a);
        } else if (c10706a == null || !c10706a.m52509dt()) {
            C10709t.m52529vf();
        } else {
            C10709t.m52530vf(c10706a.m52512vf());
            C8811fo.m41000vf().postDelayed(new Runnable() { // from class: com.byazt.xft.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    C10710vf.m52538a();
                }
            }, 5000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m52538a() {
        C10182i.m49719a(new AbstractRunnableC10183mj("fetch_lg_command") { // from class: com.byazt.xft.vf.2
            @Override // java.lang.Runnable
            public void run() {
                C10709t.m52522a();
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m52546vf(String str, String str2) {
        if (f49014vf) {
            C10709t.m52534vf(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m52539a(String str, String str2) {
        if (f49014vf) {
            C10709t.m52523a(str, str2);
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m52542t(String str, String str2) {
        if (f49014vf) {
            C10709t.m52528t(str, str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m52547vf(String str, String str2, Throwable th) {
        if (f49014vf) {
            C10709t.m52535vf(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static void m52541dt(String str, String str2) {
        if (f49014vf) {
            C10709t.m52526dt(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m52540a(String str, String str2, Throwable th) {
        if (f49014vf) {
            C10709t.m52524a(str, str2, th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m52548vf(String str, Throwable th) {
        if (f49014vf) {
            C10709t.m52536vf(str, th);
        }
    }
}

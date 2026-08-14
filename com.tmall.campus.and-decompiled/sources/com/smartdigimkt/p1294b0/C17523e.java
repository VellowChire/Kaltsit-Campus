package com.smartdigimkt.p1294b0;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1368m4.C18249g;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.b0.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17523e {

    /* JADX INFO: renamed from: g */
    public static final String f65079g = AbstractC19240d.m78247a("eyJkc3BfY2xpY2tfbWFjcm9fY29uZmlnIjp7IjQ5Ijp7Im1hcHBpbmdzIjpbeyJtYWNybyI6Il9fUkVfQ19ET1dOX1hfXyIsImFjdGlvbiI6IjMiLCJ2YWx1ZSI6IiRkeCQifSx7Im1hY3JvIjoiX19SRV9DX0RPV05fWV9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJGR5JCJ9LHsibWFjcm8iOiJfX1JFX0NfVVBfWF9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHV4JCJ9LHsibWFjcm8iOiJfX1JFX0NfVVBfWV9fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHV5JCJ9LHsibWFjcm8iOiJfX01fWF9BQ0NfXyIsImFjdGlvbiI6IjMiLCJ2YWx1ZSI6IiR6bWEkIn0seyJtYWNybyI6Il9fTV9ZX0FDQ19fIiwiYWN0aW9uIjoiMyIsInZhbHVlIjoiJHltYSQifSx7Im1hY3JvIjoiX19NX1pfQUNDX18iLCJhY3Rpb24iOiIzIiwidmFsdWUiOiIkem1hJCJ9XX19fQ==");

    /* JADX INFO: renamed from: b */
    public volatile String f65081b;

    /* JADX INFO: renamed from: c */
    public final File f65082c;

    /* JADX INFO: renamed from: e */
    public final HashMap f65084e;

    /* JADX INFO: renamed from: a */
    public final String f65080a = C17523e.class.getSimpleName();

    /* JADX INFO: renamed from: d */
    public final Object f65083d = new Object();

    /* JADX INFO: renamed from: f */
    public boolean f65085f = false;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C17523e() {
        File file;
        Context contextM78225d;
        File filesDir;
        try {
            contextM78225d = C19229g.m78213f().m78225d();
        } catch (Throwable unused) {
        }
        if (contextM78225d != null && (filesDir = contextM78225d.getFilesDir()) != null) {
            file = new File(filesDir.getAbsoluteFile().getAbsolutePath() + "/sdm_tracker_mapping/");
            this.f65082c = file;
            this.f65084e = new HashMap();
            if (file == null) {
                C19202e.m78157a().m78165c(new RunnableC17519a(this));
                return;
            }
            return;
        }
        file = null;
        this.f65082c = file;
        this.f65084e = new HashMap();
        if (file == null) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76498a(Context context, String str) {
        if (this.f65085f) {
            return;
        }
        if (context == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        String strM78366b = AbstractC19261y.m78366b(applicationContext, "sdm_adx_rp_sdk", "tracker_mapping");
        if (TextUtils.isEmpty(strM78366b) || !TextUtils.equals(strM78366b, str)) {
            this.f65085f = true;
            try {
                new C18249g(str).mo76528a(1, (InterfaceC18021b) new C17520b(this, str, applicationContext));
            } catch (Throwable unused) {
                this.f65085f = false;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76499a(String str) {
        JSONArray jSONArrayOptJSONArray;
        try {
            HashMap map = this.f65084e;
            if (map == null) {
                return;
            }
            map.clear();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("dsp_click_macro_config");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(next);
                    if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("mappings")) != null) {
                        C17525g c17525g = new C17525g();
                        c17525g.m76500a(jSONArrayOptJSONArray);
                        this.f65084e.put(next, c17525g);
                    }
                }
            }
            Objects.toString(jSONObjectOptJSONObject);
        } catch (Throwable unused) {
        }
    }
}

package com.anythink.core.common;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4563m;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4577b;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4673o;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.C5212z;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5275n;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.q */
/* JADX INFO: loaded from: classes2.dex */
public class C5071q {

    /* JADX INFO: renamed from: a */
    public static final String f16722a = "MsgManager";

    /* JADX INFO: renamed from: b */
    private static volatile C5071q f16723b;

    /* JADX INFO: renamed from: c */
    private Context f16724c;

    /* JADX INFO: renamed from: d */
    private boolean f16725d;

    private C5071q(Context context) {
        if (context != null) {
            this.f16724c = context.getApplicationContext();
        }
        this.f16725d = false;
    }

    /* JADX INFO: renamed from: a */
    public static C5071q m13335a(Context context) {
        if (f16723b == null) {
            synchronized (C5071q.class) {
                try {
                    if (f16723b == null) {
                        f16723b = new C5071q(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16723b;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037 A[FALL_THROUGH, PHI: r3
  0x0037: PHI (r3v6 boolean) = (r3v1 boolean), (r3v7 boolean), (r3v0 boolean), (r3v9 boolean) binds: [B:30:0x007c, B:24:0x0062, B:12:0x0034, B:18:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13337a(int i, C4673o c4673o, C5263b c5263b) {
        String str;
        try {
            System.currentTimeMillis();
            if (C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(c4673o.f13477b.m9532aO()) == null) {
                return;
            }
            String strM10150M = ((C4672n) c4673o.f13477b).m10150M();
            if (TextUtils.isEmpty(strM10150M)) {
                return;
            }
            if (i == 4) {
                z = ((C4672n) c4673o.f13477b).m10140H() == 1;
                Map<String, String> mapM15188O = c5263b.m15188O();
                if (mapM15188O != null) {
                    str = mapM15188O.get("show");
                }
            } else if (i == 6) {
                z = ((C4672n) c4673o.f13477b).m10142I() == 1;
                Map<String, String> mapM15188O2 = c5263b.m15188O();
                if (mapM15188O2 != null) {
                    str = mapM15188O2.get("click");
                }
            } else {
                switch (i) {
                    case 18:
                    case 19:
                    case 20:
                        z = ((C4672n) c4673o.f13477b).m10297l() == 1;
                        Map<String, String> mapM15188O3 = c5263b.m15188O();
                        if (mapM15188O3 != null) {
                            str = mapM15188O3.get("dl");
                            break;
                        }
                    default:
                        str = null;
                        break;
                }
            }
            if (!z || TextUtils.isEmpty(str)) {
                return;
            }
            String string = C5212z.m14769a().toString();
            String string2 = c4673o.mo9112a().toString();
            C4672n c4672n = (C4672n) c4673o.f13477b;
            if (this.f16724c != null) {
                Intent intent = new Intent(str);
                intent.putExtra("common", string);
                intent.putExtra("data", string2);
                intent.putExtra("adsourceId", strM10150M);
                intent.putExtra("networkType", String.valueOf(c4672n.m10173Y()));
                intent.putExtra("format", c4672n.m9534aQ());
                intent.putExtra("showid", c4672n.m10357z());
                intent.putExtra("tktype", i);
                intent.putExtra(C4577b.a.f12017f, C4561k.m8135a(c4672n, (ATBaseAdAdapter) null).toString());
                intent.setPackage(this.f16724c.getPackageName());
                C4563m.m8141a(this.f16724c).m8144a(intent);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13338a(final C5263b c5263b) {
        C5185d.m14395a().m14406a(new Runnable() { // from class: com.anythink.core.common.q.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C5071q.this.f16724c == null) {
                        return;
                    }
                    String packageName = C5071q.this.f16724c.getPackageName();
                    String str = "";
                    for (int i = 0; i < 2; i++) {
                        str = str + packageName;
                    }
                    String strM14601c = C5200n.m14601c(str);
                    Intent intent = new Intent(strM14601c);
                    intent.putExtra(strM14601c, c5263b.m15184K());
                    intent.putExtra("data", C5212z.m14769a().toString());
                    intent.putExtra("denied", C4569s.m8182b().m8316f());
                    intent.putExtra("tksw", c5263b.m15272k());
                    intent.setPackage(packageName);
                    C4563m.m8141a(C5071q.this.f16724c).m8144a(intent);
                    C5160f.m14060a(c5263b.m15272k());
                } catch (Throwable unused) {
                }
            }
        }, 1000L);
    }

    /* JADX INFO: renamed from: a */
    private void m13336a(int i, String str, String str2, String str3, String str4, C4672n c4672n) {
        if (this.f16724c == null) {
            return;
        }
        try {
            Intent intent = new Intent(str);
            intent.putExtra("common", str2);
            intent.putExtra("data", str3);
            intent.putExtra("adsourceId", str4);
            intent.putExtra("networkType", String.valueOf(c4672n.m10173Y()));
            intent.putExtra("format", c4672n.m9534aQ());
            intent.putExtra("showid", c4672n.m10357z());
            intent.putExtra("tktype", i);
            intent.putExtra(C4577b.a.f12017f, C4561k.m8135a(c4672n, (ATBaseAdAdapter) null).toString());
            intent.setPackage(this.f16724c.getPackageName());
            C4563m.m8141a(this.f16724c).m8144a(intent);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13340a(boolean z) {
        this.f16725d = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[FALL_THROUGH] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m13339a(final Map<String, Object> map, final C4672n c4672n, final int i) {
        String str;
        if (this.f16725d) {
            C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
            if (i == 4) {
                Map<String, String> mapM15188O = c5263bM15374b.m15188O();
                if (mapM15188O != null) {
                    str = mapM15188O.get("show");
                }
            } else if (i == 6) {
                Map<String, String> mapM15188O2 = c5263bM15374b.m15188O();
                if (mapM15188O2 != null) {
                    str = mapM15188O2.get("click");
                }
            } else {
                switch (i) {
                    case 18:
                    case 19:
                    case 20:
                        Map<String, String> mapM15188O3 = c5263bM15374b.m15188O();
                        if (mapM15188O3 != null) {
                            str = mapM15188O3.get("dl");
                            break;
                        }
                    default:
                        str = null;
                        break;
                }
            }
            final String str2 = str;
            if (this.f16724c == null) {
                return;
            }
            if (str2 == null) {
                if (C4569s.m8182b().m8231H()) {
                    Log.d(f16722a, "sendAdxTraminiInfo: fail with empty action,businessType is ".concat(String.valueOf(i)));
                    return;
                }
                return;
            }
            C5185d.m14395a().m14405a(new Runnable() { // from class: com.anythink.core.common.q.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Intent intent = new Intent(str2);
                        intent.putExtra("tktype", i);
                        C4561k c4561kM8135a = C4561k.m8135a(c4672n, (ATBaseAdAdapter) null);
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("info_string", c4561kM8135a.toString());
                        jSONObject.put("info_result", map != null);
                        Map map2 = map;
                        if (map2 != null) {
                            jSONObject.put("ad_title", C5202p.m14646a((Map<String, Object>) map2, C4489a.b.f10542m, ""));
                            jSONObject.put("ad_desc", C5202p.m14646a((Map<String, Object>) map, C4489a.b.f10543n, ""));
                            jSONObject.put("ad_image_url", C5202p.m14646a((Map<String, Object>) map, C4489a.b.f10544o, ""));
                            jSONObject.put("ad_video_url", C5202p.m14646a((Map<String, Object>) map, C4489a.b.f10545p, ""));
                            jSONObject.put("ad_click_url", C5202p.m14646a((Map<String, Object>) map, C4489a.b.f10546q, ""));
                            jSONObject.put("ad_package_name", C5202p.m14646a((Map<String, Object>) map, C4489a.b.f10547r, ""));
                        }
                        intent.putExtra("adx_extra_info", jSONObject.toString());
                        intent.setPackage(C5071q.this.f16724c.getPackageName());
                        C4563m.m8141a(C5071q.this.f16724c).m8144a(intent);
                    } catch (Throwable th) {
                        if (C4569s.m8182b().m8231H()) {
                            Log.d(C5071q.f16722a, "sendAdxTraminiInfo: fail with throwable" + th.getMessage());
                        }
                    }
                }
            }, 2);
        }
    }
}

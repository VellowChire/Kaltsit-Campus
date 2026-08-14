package com.beizi.fusion;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import com.beizi.fusion.C6162e7;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: renamed from: com.beizi.fusion.zj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6822zj {

    /* JADX INFO: renamed from: a */
    private String f28009a;

    /* JADX INFO: renamed from: b */
    private String f28010b;

    /* JADX INFO: renamed from: c */
    private volatile boolean f28011c;

    /* JADX INFO: renamed from: com.beizi.fusion.zj$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f28012a;

        public a(Context context) {
            this.f28012a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6822zj.this.m26337b(this.f28012a);
            C6822zj c6822zj = C6822zj.this;
            c6822zj.m26331a(this.f28012a, new d(c6822zj, null));
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.zj$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class c {

        /* JADX INFO: renamed from: a */
        private static C6822zj f28017a = new C6822zj(null);
    }

    /* JADX INFO: renamed from: com.beizi.fusion.zj$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d {

        /* JADX INFO: renamed from: com.beizi.fusion.zj$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements C6162e7.a {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Context f28019a;

            public a(Context context) {
                this.f28019a = context;
            }

            @Override // com.beizi.fusion.C6162e7.a
            /* JADX INFO: renamed from: a */
            public void mo21002a(String str) {
                try {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    C6822zj.this.m26333a(this.f28019a, str, "CN");
                } catch (Throwable th) {
                    AbstractC6556rm.m24193a(th);
                }
            }
        }

        public /* synthetic */ d(C6822zj c6822zj, a aVar) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private void m26344b(Context context) {
            try {
                new C6162e7(new a(context)).m20999b(context);
            } catch (Throwable th) {
                AbstractC6556rm.m24193a(th);
            }
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m26342a(Context context) {
            m26344b(context);
        }
    }

    public /* synthetic */ C6822zj(a aVar) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m26337b(Context context) {
        if (Build.BRAND.equals(RomHelper.MANUFACTURER_HONOR)) {
            try {
                String string = Settings.Global.getString(context.getContentResolver(), "oaid_limit_state");
                if (TextUtils.isEmpty(string) || Boolean.parseBoolean(string)) {
                    return;
                }
                String string2 = Settings.Global.getString(context.getContentResolver(), "oaid");
                if (TextUtils.isEmpty(string2)) {
                    return;
                }
                m26332a(context, string2);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public String m26339c(Context context) {
        if (TextUtils.isEmpty(this.f28009a)) {
            this.f28009a = C6215g3.m21307b(AbstractC6595t5.m24567a(context, AbstractC6595t5.m24566a(), "OAID_CIP", ""));
        }
        return this.f28009a;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m26340d(Context context) {
        if (this.f28011c) {
            return;
        }
        this.f28011c = true;
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(context)).mo21090a(new a(context));
    }

    private C6822zj() {
        this.f28011c = false;
        if (c.f28017a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6822zj m26330a() {
        return c.f28017a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m26331a(Context context, d dVar) {
        try {
            AbstractC6652v6.m24955a((Application) context.getApplicationContext());
            if (C6596t6.m24579a(context)) {
                C6596t6.m24578a(context, new b(context, dVar));
            }
        } catch (Throwable th) {
            AbstractC6556rm.m24193a(th);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.zj$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6391mc {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f28014a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ d f28015b;

        public b(Context context, d dVar) {
            this.f28014a = context;
            this.f28015b = dVar;
        }

        @Override // com.beizi.fusion.InterfaceC6391mc
        /* JADX INFO: renamed from: a */
        public void mo23005a(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    C6822zj.this.m26333a(this.f28014a, str, "SM");
                    return;
                }
            } catch (Throwable th) {
                AbstractC6556rm.m24193a(th);
            }
            d dVar = this.f28015b;
            if (dVar != null) {
                dVar.m26342a(this.f28014a);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6391mc
        /* JADX INFO: renamed from: a */
        public void mo23004a(Exception exc) {
            d dVar = this.f28015b;
            if (dVar != null) {
                dVar.m26342a(this.f28014a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m26332a(Context context, String str) {
        AbstractC6556rm.m24192a("OAIDHelper", "保存Honor OAID: " + str);
        this.f28010b = str;
        AbstractC6595t5.m24574b(context, AbstractC6595t5.m24566a(), "HONOR_OAID_CIP", C6215g3.m21308c(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m26333a(Context context, String str, String str2) {
        AbstractC6556rm.m24192a("OAIDHelper", str2 + "保存 OAID: " + str);
        StringBuilder sb = new StringBuilder();
        sb.append("OAID => ");
        sb.append(str);
        Log.d("OAID", sb.toString());
        this.f28009a = str;
        AbstractC6595t5.m24574b(context, AbstractC6595t5.m24566a(), "OAID_CIP", C6215g3.m21308c(str));
    }

    /* JADX INFO: renamed from: a */
    public String m26338a(Context context) {
        if (TextUtils.isEmpty(this.f28010b)) {
            this.f28010b = C6215g3.m21307b(AbstractC6595t5.m24567a(context, AbstractC6595t5.m24566a(), "HONOR_OAID_CIP", ""));
        }
        return this.f28010b;
    }
}

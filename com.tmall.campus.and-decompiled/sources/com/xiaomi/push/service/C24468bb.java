package com.xiaomi.push.service;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.taobao.android.weex_framework.util.AtomString;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.AbstractC24303fl;
import com.xiaomi.push.C24198bh;
import com.xiaomi.push.C24230cp;
import com.xiaomi.push.C24234ct;
import com.xiaomi.push.C24332gn;
import com.xiaomi.push.C24342gx;
import com.xiaomi.push.C24344gz;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.EnumC24287ew;
import com.xiaomi.push.InterfaceC24233cs;
import com.xiaomi.push.dt$a;
import com.xiaomi.push.du$b;
import com.xiaomi.push.service.C24478bl;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.service.bb */
/* JADX INFO: loaded from: classes8.dex */
public class C24468bb extends C24478bl.a implements C24234ct.a {

    /* JADX INFO: renamed from: a */
    public long f78019a;

    /* JADX INFO: renamed from: a */
    public XMPushService f78020a;

    /* JADX INFO: renamed from: com.xiaomi.push.service.bb$a */
    public static class a implements C24234ct.b {
        @Override // com.xiaomi.push.C24234ct.b
        /* JADX INFO: renamed from: a */
        public String mo84374a(String str) throws IOException {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter("sdkver", String.valueOf(45));
            builderBuildUpon.appendQueryParameter("osver", String.valueOf(Build.VERSION.SDK_INT));
            builderBuildUpon.appendQueryParameter("os", C24332gn.m85050a(Build.MODEL + SymbolExpUtil.SYMBOL_COLON + Build.VERSION.INCREMENTAL));
            builderBuildUpon.appendQueryParameter("mi", String.valueOf(C24526t.m86350a()));
            String string = builderBuildUpon.toString();
            AbstractC24090b.m83717c("fetch bucket from : " + string);
            URL url = new URL(string);
            int port = url.getPort() == -1 ? 80 : url.getPort();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strM84145a = C24198bh.m84145a(C24526t.m86351a(), url);
                C24344gz.m85106a(url.getHost() + SymbolExpUtil.SYMBOL_COLON + port, (int) (System.currentTimeMillis() - jCurrentTimeMillis), null);
                return strM84145a;
            } catch (IOException e) {
                C24344gz.m85106a(url.getHost() + SymbolExpUtil.SYMBOL_COLON + port, -1, e);
                throw e;
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.bb$b */
    public static class b extends C24234ct {
        public b(Context context, InterfaceC24233cs interfaceC24233cs, C24234ct.b bVar, String str) {
            super(context, interfaceC24233cs, bVar, str);
        }

        @Override // com.xiaomi.push.C24234ct
        /* JADX INFO: renamed from: a */
        public String mo84353a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
            try {
                if (C24342gx.m85088a().m85097a()) {
                    str2 = C24478bl.m86183a();
                }
                return super.mo84353a(arrayList, str, str2, z);
            } catch (IOException e) {
                C24344gz.m85103a(0, EnumC24287ew.GSLB_ERR.m84774a(), 1, null, C24198bh.m84154c(C24234ct.f76249a) ? 1 : 0);
                throw e;
            }
        }
    }

    public C24468bb(XMPushService xMPushService) {
        this.f78020a = xMPushService;
    }

    /* JADX INFO: renamed from: a */
    public static void m86157a(XMPushService xMPushService) {
        C24468bb c24468bb = new C24468bb(xMPushService);
        C24478bl.m86182a().m86190a(c24468bb);
        synchronized (C24234ct.class) {
            C24234ct.m84349a(c24468bb);
            C24234ct.m84348a(xMPushService, null, new a(), "0", AtomString.ATOM_EXT_push, "2.2");
        }
    }

    @Override // com.xiaomi.push.C24234ct.a
    /* JADX INFO: renamed from: a */
    public C24234ct mo84373a(Context context, InterfaceC24233cs interfaceC24233cs, C24234ct.b bVar, String str) {
        return new b(context, interfaceC24233cs, bVar, str);
    }

    @Override // com.xiaomi.push.service.C24478bl.a
    /* JADX INFO: renamed from: a */
    public void mo86158a(dt$a dt_a) {
    }

    @Override // com.xiaomi.push.service.C24478bl.a
    /* JADX INFO: renamed from: a */
    public void mo85099a(du$b du_b) {
        C24230cp c24230cpM84360b;
        if (du_b.m84520b() && du_b.m84518a() && System.currentTimeMillis() - this.f78019a > C12930bg.f54279s) {
            AbstractC24090b.m83710a("fetch bucket :" + du_b.m84518a());
            this.f78019a = System.currentTimeMillis();
            C24234ct c24234ctM84345a = C24234ct.m84345a();
            c24234ctM84345a.m84356a();
            c24234ctM84345a.m84362b();
            AbstractC24303fl abstractC24303flM85897a = this.f78020a.m85897a();
            if (abstractC24303flM85897a == null || (c24230cpM84360b = c24234ctM84345a.m84360b(abstractC24303flM85897a.m84893a().m84925c())) == null) {
                return;
            }
            ArrayList<String> arrayListM84312a = c24230cpM84360b.m84312a();
            Iterator<String> it = arrayListM84312a.iterator();
            while (it.hasNext()) {
                if (it.next().equals(abstractC24303flM85897a.mo84894a())) {
                    return;
                }
            }
            if (arrayListM84312a.isEmpty()) {
                return;
            }
            AbstractC24090b.m83710a("bucket changed, force reconnect");
            this.f78020a.m85904a(0, (Exception) null);
            this.f78020a.m85917a(false);
        }
    }
}

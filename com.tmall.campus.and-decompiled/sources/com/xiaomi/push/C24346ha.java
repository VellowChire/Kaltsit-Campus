package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24457ar;
import com.xiaomi.push.service.XMPushService;
import java.io.File;

/* JADX INFO: renamed from: com.xiaomi.push.ha */
/* JADX INFO: loaded from: classes8.dex */
public class C24346ha implements XMPushService.InterfaceC24435l {

    /* JADX INFO: renamed from: a */
    public static boolean f76878a = false;

    /* JADX INFO: renamed from: a */
    public int f76879a;

    /* JADX INFO: renamed from: a */
    public Context f76880a;

    /* JADX INFO: renamed from: b */
    public boolean f76881b;

    public C24346ha(Context context) {
        this.f76880a = context;
    }

    /* JADX INFO: renamed from: a */
    public static void m85114a(boolean z) {
        f76878a = z;
    }

    /* JADX INFO: renamed from: a */
    public final String m85115a(String str) {
        return "com.xiaomi.xmsf".equals(str) ? "1000271" : this.f76880a.getSharedPreferences("pref_registered_pkg_names", 0).getString(str, null);
    }

    @Override // com.xiaomi.push.service.XMPushService.InterfaceC24435l
    /* JADX INFO: renamed from: a */
    public void mo85116a() {
        m85117a(this.f76880a);
        if (this.f76881b && m85118a()) {
            AbstractC24090b.m83710a("TinyData TinyDataCacheProcessor.pingFollowUpAction ts:" + System.currentTimeMillis());
            InterfaceC24350he interfaceC24350heM85131a = C24349hd.m85130a(this.f76880a).m85131a();
            if (m85119a(interfaceC24350heM85131a)) {
                f76878a = true;
                C24347hb.m85121a(this.f76880a, interfaceC24350heM85131a);
            } else {
                AbstractC24090b.m83710a("TinyData TinyDataCacheProcessor.pingFollowUpAction !canUpload(uploader) ts:" + System.currentTimeMillis());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m85117a(Context context) {
        this.f76881b = C24457ar.m86099a(context).m86107a(EnumC24356hk.TinyDataUploadSwitch.m85185a(), true);
        int iM86100a = C24457ar.m86099a(context).m86100a(EnumC24356hk.TinyDataUploadFrequency.m85185a(), 7200);
        this.f76879a = iM86100a;
        this.f76879a = Math.max(60, iM86100a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m85118a() {
        return Math.abs((System.currentTimeMillis() / 1000) - this.f76880a.getSharedPreferences("mipush_extra", 4).getLong("last_tiny_data_upload_timestamp", -1L)) > ((long) this.f76879a);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m85119a(InterfaceC24350he interfaceC24350he) {
        if (!C24198bh.m84153b(this.f76880a) || interfaceC24350he == null || TextUtils.isEmpty(m85115a(this.f76880a.getPackageName())) || !new File(this.f76880a.getFilesDir(), "tiny_data.data").exists() || f76878a) {
            return false;
        }
        return !C24457ar.m86099a(this.f76880a).m86107a(EnumC24356hk.ScreenOnOrChargingTinyDataUploadSwitch.m85185a(), false) || C24372i.m85424a(this.f76880a) || C24372i.m85430b(this.f76880a);
    }
}

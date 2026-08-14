package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.service.C24460au;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.p */
/* JADX INFO: loaded from: classes8.dex */
public final class C24152p extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76020a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24377ie f76021a;

    public C24152p(C24377ie c24377ie, Context context) {
        this.f76021a = c24377ie;
        this.f76020a = context;
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return AgooConstants.REPORT_ENCRYPT_FAIL;
    }

    @Override // java.lang.Runnable
    public void run() {
        C24377ie c24377ie = this.f76021a;
        if (c24377ie != null) {
            c24377ie.m85509a(C24460au.m86117a());
            C24129an.m83860a(this.f76020a.getApplicationContext()).m83881a(this.f76021a, EnumC24351hf.Notification, true, (C24364hs) null, true);
        }
    }
}

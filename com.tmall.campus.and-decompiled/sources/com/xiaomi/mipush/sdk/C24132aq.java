package com.xiaomi.mipush.sdk;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.C24198bh;
import com.xiaomi.push.service.C24470bd;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.aq */
/* JADX INFO: loaded from: classes8.dex */
public class C24132aq extends ContentObserver {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24129an f75968a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24132aq(C24129an c24129an, Handler handler) {
        super(handler);
        this.f75968a = c24129an;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        C24129an c24129an = this.f75968a;
        c24129an.f75958a = Integer.valueOf(C24470bd.m86159a(c24129an.f75954a).m86160a());
        if (this.f75968a.f75958a.intValue() != 0) {
            this.f75968a.f75954a.getContentResolver().unregisterContentObserver(this);
            if (C24198bh.m84153b(this.f75968a.f75954a)) {
                this.f75968a.m83897c();
            }
        }
    }
}

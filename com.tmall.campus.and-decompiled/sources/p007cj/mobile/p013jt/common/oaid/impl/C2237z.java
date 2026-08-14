package p007cj.mobile.p013jt.common.oaid.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p080p0.C3756c;
import java.util.Objects;
import p007cj.mobile.p013jt.common.oaid.AbstractC2189d;
import p007cj.mobile.p013jt.common.oaid.C2188c;
import p007cj.mobile.p013jt.common.oaid.InterfaceC2187b;
import p007cj.mobile.p013jt.common.utils.C2355w0;

/* JADX INFO: renamed from: cj.mobile.jt.common.oaid.impl.z */
/* JADX INFO: loaded from: classes.dex */
public final class C2237z implements InterfaceC2187b {

    /* JADX INFO: renamed from: a */
    public final Context f3153a;

    public C2237z(Context context) {
        this.f3153a = context;
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final boolean mo1369a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return AbstractC2189d.m1370a(C3756c.f5447c, "0").equals("1");
    }

    @Override // p007cj.mobile.p013jt.common.oaid.InterfaceC2187b
    /* JADX INFO: renamed from: a */
    public final void mo1368a(C2355w0 c2355w0) {
        if (this.f3153a != null) {
            try {
                Cursor cursorQuery = this.f3153a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string != null && string.length() != 0) {
                    c2355w0.mo1367a(string);
                    cursorQuery.close();
                    return;
                }
                throw new C2188c("OAID query failed");
            } catch (Exception e) {
                c2355w0.mo1366a(e);
            }
        }
    }
}

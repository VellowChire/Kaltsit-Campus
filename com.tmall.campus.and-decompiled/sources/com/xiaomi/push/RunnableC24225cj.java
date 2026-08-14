package com.xiaomi.push;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24224ch;

/* JADX INFO: renamed from: com.xiaomi.push.cj */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24225cj implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76222a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24224ch.a f76223a;

    public RunnableC24225cj(C24224ch.a aVar, Context context) {
        this.f76223a = aVar;
        this.f76222a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        SQLiteDatabase sQLiteDatabaseMo84299a = null;
        try {
            try {
                sQLiteDatabaseMo84299a = this.f76223a.mo84299a();
                if (sQLiteDatabaseMo84299a != null && sQLiteDatabaseMo84299a.isOpen()) {
                    sQLiteDatabaseMo84299a.beginTransaction();
                    this.f76223a.mo84302a(this.f76222a, sQLiteDatabaseMo84299a);
                    sQLiteDatabaseMo84299a.setTransactionSuccessful();
                }
                if (sQLiteDatabaseMo84299a != null) {
                    try {
                        sQLiteDatabaseMo84299a.endTransaction();
                    } catch (Exception e) {
                        e = e;
                        AbstractC24090b.m83713a(e);
                    }
                }
                AbstractC24223cf abstractC24223cf = this.f76223a.f76205a;
                if (abstractC24223cf != null) {
                    abstractC24223cf.close();
                }
            } catch (Exception e2) {
                AbstractC24090b.m83713a(e2);
                if (sQLiteDatabaseMo84299a != null) {
                    try {
                        sQLiteDatabaseMo84299a.endTransaction();
                    } catch (Exception e3) {
                        e = e3;
                        AbstractC24090b.m83713a(e);
                    }
                }
                AbstractC24223cf abstractC24223cf2 = this.f76223a.f76205a;
                if (abstractC24223cf2 != null) {
                    abstractC24223cf2.close();
                }
            }
            this.f76223a.m84301a(this.f76222a);
        } catch (Throwable th) {
            if (sQLiteDatabaseMo84299a != null) {
                try {
                    sQLiteDatabaseMo84299a.endTransaction();
                } catch (Exception e4) {
                    AbstractC24090b.m83713a(e4);
                    this.f76223a.m84301a(this.f76222a);
                    throw th;
                }
            }
            AbstractC24223cf abstractC24223cf3 = this.f76223a.f76205a;
            if (abstractC24223cf3 != null) {
                abstractC24223cf3.close();
            }
            this.f76223a.m84301a(this.f76222a);
            throw th;
        }
    }
}

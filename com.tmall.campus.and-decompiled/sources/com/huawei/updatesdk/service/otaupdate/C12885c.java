package com.huawei.updatesdk.service.otaupdate;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p874b.p884h.C12852b;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.c */
/* JADX INFO: loaded from: classes5.dex */
public class C12885c {

    /* JADX INFO: renamed from: a */
    private static String f54140a;

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo57991a(Boolean bool);
    }

    /* JADX INFO: renamed from: com.huawei.updatesdk.service.otaupdate.c$b */
    public static class b extends AsyncTask<Void, Void, Boolean> {

        /* JADX INFO: renamed from: a */
        a f54141a;

        public b(a aVar) {
            this.f54141a = aVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0073 A[EXC_TOP_SPLITTER, PHI: r1 r2
  0x0073: PHI (r1v1 android.database.Cursor) = (r1v0 android.database.Cursor), (r1v2 android.database.Cursor) binds: [B:21:0x008f, B:17:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x0073: PHI (r2v2 boolean) = (r2v0 boolean), (r2v4 boolean) binds: [B:21:0x008f, B:17:0x0071] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Boolean doInBackground(Void... voidArr) {
            Cursor cursorQuery = null;
            boolean z = false;
            try {
                try {
                    cursorQuery = C12810a.m57717c().m57718a().getContentResolver().query(Uri.parse(C12885c.f54140a), null, null, null, null);
                    if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                        C12793a.m57626a("AutoUpdateUtil", "cursor == null");
                    } else {
                        boolean zBooleanValue = Boolean.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("isagree"))).booleanValue();
                        boolean zBooleanValue2 = Boolean.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("isopenautoupdate"))).booleanValue();
                        boolean zBooleanValue3 = Boolean.valueOf(cursorQuery.getString(cursorQuery.getColumnIndex("isneverreminder"))).booleanValue();
                        if (zBooleanValue && !zBooleanValue2 && !zBooleanValue3) {
                            z = true;
                        }
                    }
                } catch (Exception e) {
                    C12793a.m57626a("AutoUpdateUtil", "close cursor error: " + e.toString());
                    if (0 != 0) {
                    }
                }
                return Boolean.valueOf(z);
            } finally {
                if (0 != 0) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused) {
                        C12796a.m57642b("AutoUpdateUtil", "cursor Execption");
                    }
                }
            }
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Boolean bool) {
            a aVar = this.f54141a;
            if (aVar != null) {
                aVar.mo57991a(bool);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m57996a(Context context, String str, a aVar) {
        if (!C12852b.m57895e(context, str) || !C12888f.m58015f().m58023d()) {
            aVar.mo57991a(Boolean.FALSE);
            return;
        }
        b bVar = new b(aVar);
        bVar.executeOnExecutor(Executors.newSingleThreadExecutor(), new Void[0]);
        try {
            f54140a = String.format(Locale.ROOT, "content://%s.commondata/item/4", str);
            bVar.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            bVar.cancel(true);
            C12793a.m57626a("AutoUpdateUtil", "init AutoUpdateInfo error: " + e.toString());
            aVar.mo57991a(Boolean.FALSE);
        }
    }
}

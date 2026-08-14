package com.huawei.updatesdk.p874b.p881e;

import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.huawei.updatesdk.p860a.p861a.C12793a;
import com.huawei.updatesdk.p860a.p861a.p863c.p864a.p865a.C12796a;
import com.huawei.updatesdk.p860a.p869b.p870a.C12810a;
import com.huawei.updatesdk.p874b.p878b.C12824a;
import com.huawei.updatesdk.service.otaupdate.C12888f;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.e.d */
/* JADX INFO: loaded from: classes5.dex */
public class AsyncTaskC12843d extends AsyncTask<Void, Void, String> {

    /* JADX INFO: renamed from: a */
    private String f54057a;

    /* JADX INFO: renamed from: b */
    private String f54058b;

    public AsyncTaskC12843d(String str, String str2) {
        this.f54057a = str;
        this.f54058b = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f A[Catch: all -> 0x0058, Exception -> 0x005a, TRY_LEAVE, TryCatch #7 {Exception -> 0x005a, all -> 0x0058, blocks: (B:8:0x002a, B:10:0x0030, B:15:0x005f), top: B:46:0x002a }] */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String doInBackground(Void... voidArr) throws Throwable {
        Throwable th;
        Cursor cursorQuery;
        String str;
        Cursor cursor = null;
        string = null;
        String string = null;
        cursor = null;
        if (TextUtils.isEmpty(this.f54057a)) {
            return null;
        }
        try {
            try {
                cursorQuery = C12810a.m57717c().m57718a().getContentResolver().query(Uri.parse(this.f54057a), null, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndex("homecountry"));
                            C12888f.m58015f().m58017a(string);
                            C12824a.m57791d().m57795a(this.f54058b, System.currentTimeMillis());
                            C12824a.m57791d().m57799b(this.f54058b, string);
                        } else {
                            C12793a.m57626a("GetAccountZoneTask", "cursor == null: ");
                        }
                        if (cursorQuery == null) {
                            return string;
                        }
                        try {
                            cursorQuery.close();
                            return string;
                        } catch (Exception unused) {
                        }
                    } catch (Exception e) {
                        e = e;
                        String str2 = string;
                        cursor = cursorQuery;
                        str = str2;
                        C12793a.m57626a("GetAccountZoneTask", "close cursor error: " + e.toString());
                        if (cursor != null) {
                            try {
                                cursor.close();
                            } catch (Exception unused2) {
                                string = str;
                            }
                        }
                        return str;
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception unused3) {
                                C12796a.m57642b("GetAccountZoneTask", "cursor Execption");
                            }
                        }
                        throw th;
                    }
                }
                C12796a.m57642b("GetAccountZoneTask", "cursor Execption");
                return string;
            } catch (Exception e2) {
                e = e2;
                str = null;
            }
        } catch (Throwable th3) {
            Cursor cursor2 = cursor;
            th = th3;
            cursorQuery = cursor2;
        }
    }
}

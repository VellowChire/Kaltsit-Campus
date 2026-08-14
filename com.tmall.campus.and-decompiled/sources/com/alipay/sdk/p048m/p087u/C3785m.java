package com.alipay.sdk.p048m.p087u;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.alipay.sdk.app.EnvUtils;
import com.alipay.sdk.p048m.p071l.C3721a;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.m */
/* JADX INFO: loaded from: classes2.dex */
public class C3785m {

    /* JADX INFO: renamed from: a */
    public static final String f5619a = "content://com.alipay.android.app.settings.data.ServerProvider/current_server";

    /* JADX INFO: renamed from: a */
    public static String m2994a(Context context) {
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(f5619a), null, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndex("url")) : null;
            cursorQuery.close();
        }
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static String m2995b(Context context) {
        if (EnvUtils.isPreSandBox()) {
            return C3721a.f5180b;
        }
        if (EnvUtils.isNewSanBox()) {
            return C3721a.f5181c;
        }
        if (context == null) {
            return C3721a.f5179a;
        }
        String str = C3721a.f5179a;
        return TextUtils.isEmpty(str) ? C3721a.f5179a : str;
    }
}

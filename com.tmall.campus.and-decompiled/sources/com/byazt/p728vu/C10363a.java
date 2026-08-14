package com.byazt.p728vu;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.vu.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILE_FORMAT, 63})
public class C10363a {
    public static void insert(Context context, String str, ContentValues contentValues, InterfaceC7877i interfaceC7877i) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C10366vf.m50615vf(context).m50616vf().insert(interfaceC7877i, str, (String) null, contentValues);
        } catch (Throwable unused) {
        }
    }

    public static void insert(Context context, String str, List<InterfaceC7873a> list, InterfaceC7877i interfaceC7877i) {
        if (list == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C10366vf.m50615vf(context).m50616vf().insert(interfaceC7877i, str, (String) null, list);
        } catch (Throwable unused) {
        }
    }

    public static int delete(Context context, String str, String str2, String[] strArr, InterfaceC7877i interfaceC7877i) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return C10366vf.m50615vf(context).m50616vf().delete(interfaceC7877i, str, str2, strArr);
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static int update(Context context, String str, ContentValues contentValues, String str2, String[] strArr, InterfaceC7877i interfaceC7877i) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                return C10366vf.m50615vf(context).m50616vf().update(interfaceC7877i, str, contentValues, str2, strArr);
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static Cursor query(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, InterfaceC7877i interfaceC7877i) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return C10366vf.m50615vf(context).m50616vf().query(interfaceC7877i, str, strArr, str2, strArr2, null, null, str5);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m50611vf(Context context, String str, InterfaceC7877i interfaceC7877i) {
        if (TextUtils.isEmpty(str)) {
            return "sql is null";
        }
        try {
            C10366vf.m50615vf(context).m50616vf().m50619vf(interfaceC7877i, Uri.decode(str));
            return "execSql ok";
        } catch (Throwable th) {
            return "exec sql exception:" + th.getMessage();
        }
    }
}

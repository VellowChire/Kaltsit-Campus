package com.byazt.p445ir;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.byazt.p336dv.C7567vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ir.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 73})
public class C8397i {
    public static void insert(ContentValues contentValues) {
        if (contentValues == null) {
            return;
        }
        C7567vf.insert(C9390c.getContext(), "union_tmax_record", contentValues);
    }

    /* JADX INFO: renamed from: vf */
    public static void m38460vf(ContentValues contentValues) {
        if (contentValues == null) {
            return;
        }
        String asString = contentValues.getAsString("load_id");
        if (!TextUtils.isEmpty(asString) && C7567vf.update(C9390c.getContext(), "union_tmax_record", contentValues, "load_id=?", new String[]{asString}) <= 0) {
            C7567vf.insert(C9390c.getContext(), "union_tmax_record", contentValues);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Cursor m38459vf(int i, String str, long j, String str2) {
        if (TextUtils.isEmpty(str) || j <= 0) {
            return null;
        }
        return C7567vf.query(C9390c.getContext(), "union_tmax_record", null, "ad_slot_type=? AND ad_slot_id=? AND record_time>=?", new String[]{String.valueOf(i), str, String.valueOf(j)}, null, null, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static Cursor m38458vf(int i, long j, String str) {
        if (j <= 0) {
            return null;
        }
        return C7567vf.query(C9390c.getContext(), "union_tmax_record", null, "ad_slot_type=? AND record_time>=?", new String[]{String.valueOf(i), String.valueOf(j)}, null, null, str);
    }

    /* JADX INFO: renamed from: vf */
    public static int m38457vf(long j) {
        return C7567vf.delete(C9390c.getContext(), "union_tmax_record", "record_time<?", new String[]{String.valueOf(j)});
    }
}

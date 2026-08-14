package com.byazt.cti;

import android.content.ContentValues;
import android.database.Cursor;
import com.byazt.p271az.C7105p;
import com.byazt.p336dv.C7567vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cti.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH, 16})
public class C7427vf {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m31325vf() {
        int i;
        int i2;
        if (C7105p.m28733vf() <= 0 || C7105p.m28731a() <= 0) {
            return new JSONObject();
        }
        int iM28733vf = C7105p.m28733vf();
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "dpl_status_record", null, "create_time >= ?", new String[]{String.valueOf(System.currentTimeMillis() - (((long) iM28733vf) * 60000))}, null, null, null);
        int i3 = 0;
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            i = 0;
            i2 = 0;
        } else {
            i = 0;
            i2 = 0;
            do {
                int i4 = cursorQuery.getInt(cursorQuery.getColumnIndex("status"));
                if (i4 == 1) {
                    i3++;
                } else if (i4 == 2) {
                    i++;
                } else if (i4 == 3) {
                    i2++;
                }
            } while (cursorQuery.moveToNext());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("minute", iM28733vf);
            jSONObject.put("trigger_count", i3);
            jSONObject.put("dialog_count", i);
            jSONObject.put("reject_count", i2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static void m31326vf(final int i) {
        if (C7105p.m28733vf() <= 0 || C7105p.m28731a() <= 0) {
            return;
        }
        C8075y.m36204vf(new AbstractRunnableC10183mj("recordStatus") { // from class: com.byazt.cti.vf.1
            @Override // java.lang.Runnable
            public void run() {
                ContentValues contentValues = new ContentValues();
                contentValues.put("create_time", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("status", Integer.valueOf(i));
                C7567vf.insert(C9390c.getContext(), "dpl_status_record", contentValues);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m31324a() {
        try {
            C7567vf.delete(C9390c.getContext(), "dpl_status_record", "create_time < ?", new String[]{String.valueOf(System.currentTimeMillis() - 604800000)});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m31327vf(JSONObject jSONObject) {
        if (C7105p.m28733vf() <= 0 || C7105p.m28731a() <= 0) {
            return;
        }
        try {
            jSONObject.put("dpl_status_counter", m31325vf());
        } catch (JSONException unused) {
        }
    }
}

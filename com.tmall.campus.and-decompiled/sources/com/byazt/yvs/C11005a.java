package com.byazt.yvs;

import android.content.ContentValues;
import android.database.Cursor;
import com.byazt.p336dv.C7567vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.yvs.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 63})
public class C11005a {

    /* JADX INFO: renamed from: vf */
    public static final C11005a f50406vf = new C11005a();

    public void insert(C11010vf c11010vf) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("dev1", Long.valueOf(c11010vf.m53777g()));
        contentValues.put("dev2", Long.valueOf(c11010vf.m53776fo()));
        contentValues.put("dev3", Long.valueOf(c11010vf.m53787z()));
        contentValues.put("dev4", Long.valueOf(c11010vf.m53780l()));
        contentValues.put("dev5", Integer.valueOf(c11010vf.m53779ju()));
        contentValues.put("dev6", Long.valueOf(c11010vf.m53786y()));
        contentValues.put("dev7", Long.valueOf(c11010vf.m53783vf()));
        contentValues.put("dev8", Long.valueOf(c11010vf.m53772a()));
        C7567vf.insert(C9390c.getContext(), "sdk_launch", contentValues);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00b8 A[DONT_GENERATE, PHI: r1 r3
  0x00b8: PHI (r1v1 java.util.ArrayList) = (r1v3 java.util.ArrayList), (r1v5 java.util.ArrayList) binds: [B:25:0x00bf, B:22:0x00b6] A[DONT_GENERATE, DONT_INLINE]
  0x00b8: PHI (r3v3 android.database.Cursor) = (r3v4 android.database.Cursor), (r3v5 android.database.Cursor) binds: [B:25:0x00bf, B:22:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<C11010vf> m53725vf(long j) {
        ArrayList arrayList;
        C11010vf c11010vf;
        long j2 = j - 518400000;
        ArrayList arrayList2 = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = C7567vf.query(C9390c.getContext(), "sdk_launch", null, "dev1 > ?", new String[]{String.valueOf(j2)}, null, null, "dev1 DESC");
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        long j3 = cursorQuery.getLong(cursorQuery.getColumnIndex("dev1"));
                        long j4 = cursorQuery.getLong(cursorQuery.getColumnIndex("dev2"));
                        long j5 = cursorQuery.getLong(cursorQuery.getColumnIndex("dev3"));
                        long j6 = cursorQuery.getLong(cursorQuery.getColumnIndex("dev4"));
                        long j7 = cursorQuery.getLong(cursorQuery.getColumnIndex("dev5"));
                        long j8 = cursorQuery.getLong(cursorQuery.getColumnIndex("dev6"));
                        long j9 = cursorQuery.getLong(cursorQuery.getColumnIndex("dev7"));
                        ArrayList arrayList3 = arrayList2;
                        try {
                            long j10 = cursorQuery.getLong(cursorQuery.getColumnIndex("dev8"));
                            c11010vf = new C11010vf();
                            c11010vf.m53775dt(j3);
                            c11010vf.m53778i(j4);
                            c11010vf.m53785w(j5);
                            c11010vf.m53781mj(j6);
                            c11010vf.m53773a((int) j7);
                            c11010vf.m53782t(j8);
                            c11010vf.m53784vf(j9);
                            c11010vf.m53774a(j10);
                            arrayList = arrayList3;
                        } catch (Exception e) {
                            e = e;
                            arrayList = arrayList3;
                        }
                        try {
                            arrayList.add(c11010vf);
                            arrayList2 = arrayList;
                        } catch (Exception e2) {
                            e = e2;
                            C8826qa.m41139vf(e);
                            if (cursorQuery != null) {
                            }
                            return arrayList;
                        }
                    }
                }
                arrayList = arrayList2;
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        } catch (Exception e3) {
            e = e3;
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m53726vf() {
        C7567vf.delete(C9390c.getContext(), "sdk_launch", "dev1 < ?", new String[]{String.valueOf(C11009t.m53743t().m53755mj() - 2592000000L)});
    }
}

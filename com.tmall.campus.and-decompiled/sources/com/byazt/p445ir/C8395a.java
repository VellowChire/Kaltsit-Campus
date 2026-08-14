package com.byazt.p445ir;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.LruCache;
import com.byazt.cxp.C7463t;
import com.byazt.p271az.C7125y;
import com.byazt.p341eb.C7612a;
import com.byazt.p399gv.C8075y;
import com.byazt.p545nl.C9151a;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.ir.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 63})
public class C8395a {

    /* JADX INFO: renamed from: vf */
    public static final C8395a f36956vf = new C8395a();

    /* JADX INFO: renamed from: a */
    public final LruCache<String, vf> f36957a = new LruCache<>(64);

    /* JADX INFO: renamed from: t */
    public final ConcurrentHashMap<String, Boolean> f36958t = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: vf */
    public static C8395a m38450vf() {
        return f36956vf;
    }

    /* JADX INFO: renamed from: vf */
    public long m38455vf(int i, String str) {
        long j;
        C7125y.t tVarM29028vf = C7125y.m29028vf(i);
        if (tVarM29028vf != null && tVarM29028vf.m29079cz() != null) {
            C7125y.i iVarM29079cz = tVarM29028vf.m29079cz();
            if (iVarM29079cz.m29054a() && iVarM29079cz.m29071t() > 0) {
                String strM38451vf = m38451vf(iVarM29079cz, i, str);
                if (TextUtils.isEmpty(strM38451vf)) {
                    return -1L;
                }
                vf vfVar = this.f36957a.get(strM38451vf);
                if (vfVar == null) {
                    j = -1;
                } else {
                    if (!vfVar.m38456vf(iVarM29079cz)) {
                        return vfVar.f36966vf;
                    }
                    j = vfVar.f36966vf;
                }
                vf vfVarM38449vf = m38449vf(strM38451vf);
                if (vfVarM38449vf != null) {
                    if (!vfVarM38449vf.m38456vf(iVarM29079cz)) {
                        this.f36957a.put(strM38451vf, vfVarM38449vf);
                        return vfVarM38449vf.f36966vf;
                    }
                    j = vfVarM38449vf.f36966vf;
                }
                long j2 = j;
                m38453vf(strM38451vf, iVarM29079cz, i, str, j2);
                if (j2 > 0) {
                    return j2;
                }
            }
        }
        return -1L;
    }

    /* JADX INFO: renamed from: vf */
    private void m38453vf(final String str, final C7125y.i iVar, final int i, final String str2, final long j) {
        if (this.f36958t.putIfAbsent(str, Boolean.TRUE) != null) {
            return;
        }
        C8075y.m36204vf(new AbstractRunnableC10183mj("dynamic_tmax_calc") { // from class: com.byazt.ir.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    vf vfVarM38447vf = C8395a.this.m38447vf(iVar, i, str2, j);
                    if (vfVarM38447vf != null) {
                        C8395a.this.f36957a.put(str, vfVarM38447vf);
                        C8395a.this.m38454vf(str, vfVarM38447vf);
                    }
                } finally {
                    C8395a.this.f36958t.remove(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0273 A[Catch: all -> 0x0286, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0286, blocks: (B:17:0x0034, B:23:0x0054, B:31:0x006a, B:32:0x0075, B:34:0x007b, B:36:0x0081, B:38:0x008f, B:40:0x0097, B:42:0x009f, B:44:0x00a9, B:48:0x00b6, B:50:0x00c2, B:53:0x00cd, B:58:0x00da, B:60:0x00e5, B:65:0x00f0, B:67:0x00f9, B:68:0x00fc, B:70:0x011e, B:73:0x0126, B:76:0x0131, B:81:0x013e, B:83:0x0149, B:87:0x0190, B:89:0x0196, B:90:0x0199, B:94:0x01a6, B:96:0x01ac, B:102:0x01c6, B:104:0x01d0, B:112:0x01f6, B:114:0x0208, B:115:0x0227, B:117:0x0238, B:128:0x025c, B:134:0x0273, B:120:0x0244, B:122:0x024c, B:93:0x01a2, B:86:0x018a), top: B:163:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x026e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vf m38447vf(C7125y.i iVar, int i, String str, long j) {
        Cursor cursorM38458vf;
        long j2;
        float f;
        long j3;
        long jM38461vf;
        long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
        long j4 = 0;
        if (jCurrentTimeMillis <= 0) {
            return null;
        }
        try {
            if (iVar.m29062i() != 0) {
                cursorM38458vf = C8397i.m38458vf(i, jCurrentTimeMillis, "record_time DESC");
            } else {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                cursorM38458vf = C8397i.m38459vf(i, str, jCurrentTimeMillis, "record_time DESC");
            }
            if (cursorM38458vf == null) {
                if (cursorM38458vf != null) {
                    try {
                        cursorM38458vf.close();
                    } catch (Throwable unused) {
                    }
                }
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int columnIndex = cursorM38458vf.getColumnIndex("loaded_duration");
                int columnIndex2 = cursorM38458vf.getColumnIndex("is_shown");
                if (columnIndex >= 0 && columnIndex2 >= 0) {
                    long jM29071t = j <= 0 ? iVar.m29071t() : j;
                    if (jM29071t <= 0) {
                        try {
                            cursorM38458vf.close();
                        } catch (Throwable unused2) {
                        }
                        return null;
                    }
                    long jFloor = (long) Math.floor(jM29071t * 0.8d);
                    long j5 = 0;
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    while (cursorM38458vf.moveToNext() && i3 < iVar.m29067mj()) {
                        i3++;
                        long j6 = cursorM38458vf.getLong(columnIndex);
                        int i6 = cursorM38458vf.getInt(columnIndex2);
                        if (j6 > j4 && j6 >= iVar.m29058dt() && j6 <= iVar.m29071t()) {
                            arrayList.add(Long.valueOf(j6));
                            if (i6 == 1) {
                                arrayList2.add(Long.valueOf(j6));
                            }
                        }
                        if (j6 <= j4 || j6 > jM29071t) {
                            j5 = j5;
                        } else {
                            i4++;
                            j5 += j6;
                            i5++;
                            if (j6 >= jFloor) {
                                i2++;
                            }
                        }
                        j4 = 0;
                    }
                    long j7 = j5;
                    if (arrayList.isEmpty()) {
                        try {
                            cursorM38458vf.close();
                            return null;
                        } catch (Throwable unused3) {
                            return null;
                        }
                    }
                    int iMax = Math.max(0, iVar.m29074w());
                    if (iMax > 0 && arrayList.size() < iMax) {
                        try {
                            cursorM38458vf.close();
                            return null;
                        } catch (Throwable unused4) {
                            return null;
                        }
                    }
                    Collections.sort(arrayList);
                    if (!arrayList2.isEmpty()) {
                        Collections.sort(arrayList2);
                    }
                    C8399vf.m38462vf(arrayList, (int) (iVar.m29060g() * 100.0f));
                    long jM38462vf = C8399vf.m38462vf(arrayList, (int) (iVar.m29059fo() * 100.0f));
                    C8399vf.m38462vf(arrayList, (int) (iVar.m29076z() * 100.0f));
                    float f2 = i3 > 0 ? (i4 * 1.0f) / i3 : 0.0f;
                    float f3 = i5 > 0 ? ((j7 * 1.0f) / i5) / jM29071t : 0.0f;
                    float f4 = i4 > 0 ? (i2 * 1.0f) / i4 : 0.0f;
                    float f5 = jM38462vf > 0 ? ((jM29071t - jM38462vf) * 1.0f) / jM38462vf : 0.0f;
                    int iMin = Math.min(99, Math.max(1, Math.round(iVar.m29064ju() * 100.0f)));
                    int iMin2 = Math.min(99, Math.max(1, Math.round(iVar.m29061h() * 100.0f)));
                    int iMin3 = Math.min(99, Math.max(1, Math.round(iVar.m29066lg() * 100.0f)));
                    long jM38462vf2 = arrayList2.isEmpty() ? 0L : C8399vf.m38462vf(arrayList2, iMin);
                    if (!arrayList2.isEmpty()) {
                        C8399vf.m38462vf(arrayList2, iMin2);
                    }
                    long jM38462vf3 = arrayList2.isEmpty() ? 0L : C8399vf.m38462vf(arrayList2, iMin3);
                    float size = !arrayList.isEmpty() ? (arrayList2.size() * 1.0f) / arrayList.size() : 0.0f;
                    if (jM38462vf3 <= 0 || jM38462vf <= 0) {
                        j2 = jM38462vf;
                        f = 0.0f;
                    } else {
                        f = (jM38462vf3 * 1.0f) / jM38462vf;
                        j2 = jM38462vf;
                    }
                    long jM38445vf = m38445vf(jM29071t, j2, f2, f3, f4, f5, iVar);
                    if (arrayList2.size() >= 5 && size > 0.02f && f > 0.0f && f < 0.95f) {
                        float f6 = jM38462vf3;
                        long jFloor2 = (long) Math.floor(iVar.m29065l() * f6);
                        if (jFloor2 > 0) {
                            float f7 = jM29071t;
                            float fMin = (Math.min(1.0f, (Math.abs(jM29071t - jFloor2) * 1.0f) / f7) * 0.35f) + 0.15f;
                            jM38445vf = (long) ((f7 * (1.0f - fMin)) + (jFloor2 * fMin));
                        }
                        long jFloor3 = (long) Math.floor(f6 * iVar.m29070qa());
                        jM38462vf2 = jFloor3 > 0 ? Math.min(jM38445vf, jFloor3) : jM38445vf;
                    } else if (f5 <= iVar.m29057cz() || f4 >= iVar.m29063jq() || jM38462vf2 <= 0) {
                        j3 = jM38445vf;
                        jM38461vf = C8399vf.m38461vf(j3, iVar.m29058dt(), iVar.m29071t());
                        if (jM38461vf > 0) {
                            try {
                                cursorM38458vf.close();
                                return null;
                            } catch (Throwable unused5) {
                                return null;
                            }
                        }
                        vf vfVar = new vf(jM38461vf, System.currentTimeMillis());
                        try {
                            cursorM38458vf.close();
                        } catch (Throwable unused6) {
                        }
                        return vfVar;
                    }
                    j3 = jM38462vf2;
                    jM38461vf = C8399vf.m38461vf(j3, iVar.m29058dt(), iVar.m29071t());
                    if (jM38461vf > 0) {
                    }
                }
                try {
                    cursorM38458vf.close();
                    return null;
                } catch (Throwable unused7) {
                    return null;
                }
            } catch (Throwable unused8) {
                if (cursorM38458vf == null) {
                    return null;
                }
                try {
                    cursorM38458vf.close();
                    return null;
                } catch (Throwable unused9) {
                    return null;
                }
            }
        } catch (Throwable unused10) {
            cursorM38458vf = null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static long m38445vf(long j, long j2, float f, float f2, float f3, float f4, C7125y.i iVar) {
        if (j <= 0 || j2 <= 0) {
            return -1L;
        }
        boolean z = true;
        boolean z2 = f2 < iVar.m29072tn() || (f4 > iVar.m29057cz() && f3 < iVar.m29063jq());
        if (f >= iVar.m29055c() && f3 <= iVar.m29056cp() && (f4 >= iVar.m29069p() || f >= iVar.m29068ot())) {
            z = false;
        }
        if (!z2 || z) {
            if (!z) {
                return j;
            }
            if (((long) Math.ceil(j2 * 1.15d)) <= j) {
                return j;
            }
            return Math.min(((long) Math.ceil((r6 - j) * (f < 0.85f ? 0.4f : f < 0.9f ? 0.25f : 0.15f))) + j, (long) Math.floor(j * 1.25d));
        }
        float f5 = 0.1f;
        if (f3 > 0.1f) {
            return j;
        }
        if (f2 < 0.2f) {
            f5 = 0.3f;
        } else if (f2 < 0.3f) {
            f5 = 0.2f;
        } else if (f4 < 0.2f || f4 > 0.3f) {
            f5 = 0.0f;
        }
        return Math.max(Math.max((long) ((j * (1.0f - f5)) + (j2 * f5)), (long) Math.ceil(j * 0.85d)), j2);
    }

    /* JADX INFO: renamed from: vf */
    private static String m38451vf(C7125y.i iVar, int i, String str) {
        if (iVar == null) {
            return null;
        }
        if (iVar.m29062i() == 0) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return "slot_" + i + "_" + str;
        }
        return "type_".concat(String.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    private SharedPreferences m38443a() {
        return C9151a.m42942a(C9390c.getContext(), "sp_dynamic_tmax_timeout", 0);
    }

    /* JADX INFO: renamed from: vf */
    private vf m38449vf(String str) {
        long jM32965vf;
        long jM32965vf2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (C7463t.m31802vf().m31809a()) {
                jM32965vf = C7612a.m32965vf("sp_dynamic_tmax_timeout", str + "_v", -1L);
                jM32965vf2 = C7612a.m32965vf("sp_dynamic_tmax_timeout", str + "_ts", 0L);
            } else {
                SharedPreferences sharedPreferencesM38443a = m38443a();
                jM32965vf = sharedPreferencesM38443a.getLong(str + "_v", -1L);
                jM32965vf2 = sharedPreferencesM38443a.getLong(str + "_ts", 0L);
            }
            if (jM32965vf <= 0) {
                return null;
            }
            return new vf(jM32965vf, jM32965vf2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38454vf(String str, vf vfVar) {
        if (TextUtils.isEmpty(str) || vfVar == null) {
            return;
        }
        try {
            if (C7463t.m31802vf().m31809a()) {
                C7612a.m32970vf("sp_dynamic_tmax_timeout", str + "_v", Long.valueOf(vfVar.f36966vf));
                C7612a.m32970vf("sp_dynamic_tmax_timeout", str + "_ts", Long.valueOf(vfVar.f36965a));
                return;
            }
            SharedPreferences.Editor editorEdit = m38443a().edit();
            editorEdit.putLong(str + "_v", vfVar.f36966vf);
            editorEdit.putLong(str + "_ts", vfVar.f36965a);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.byazt.ir.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ALWAYS_DO_AV_SYNC, 108})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public final long f36965a;

        /* JADX INFO: renamed from: vf */
        public final long f36966vf;

        public vf(long j, long j2) {
            this.f36966vf = j;
            this.f36965a = j2;
        }

        /* JADX INFO: renamed from: vf */
        public boolean m38456vf(C7125y.i iVar) {
            return this.f36965a <= 0 || System.currentTimeMillis() - this.f36965a > ((long) iVar.m29075y()) * 1000;
        }
    }
}

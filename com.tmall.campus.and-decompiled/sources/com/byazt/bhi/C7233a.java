package com.byazt.bhi;

import android.text.TextUtils;
import com.byazt.p271az.C7080gt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10339t;
import com.byazt.p809zf.C11065a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bhi.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, 63})
public class C7233a {

    /* JADX INFO: renamed from: vf */
    public static volatile C7233a f30322vf;

    /* JADX INFO: renamed from: com.byazt.bhi.a$vf */
    public interface vf {
    }

    /* JADX INFO: renamed from: vf */
    public static C7233a m29839vf() {
        if (f30322vf == null) {
            synchronized (C7233a.class) {
                try {
                    if (f30322vf == null) {
                        f30322vf = new C7233a();
                    }
                } finally {
                }
            }
        }
        return f30322vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m29848vf(C7080gt c7080gt, String str, String str2) {
        if (c7080gt == null) {
            return;
        }
        if (TextUtils.isEmpty(c7080gt.m27997vf())) {
            C8826qa.m41125dt("UGTemplateManager", "save ugen template error : tmpId is empty");
            return;
        }
        final String str3 = str2 + "_" + c7080gt.m27997vf();
        final String strM27996t = c7080gt.m27996t();
        final String strM27991a = c7080gt.m27991a();
        final String strM27992dt = c7080gt.m27992dt();
        if (TextUtils.isEmpty(str) && str2.equals("ad")) {
            str = C9420y.m44864qa().m44925ot();
        }
        final String str4 = str;
        C10182i.m49728vf(new AbstractRunnableC10183mj("saveUGenTemplate") { // from class: com.byazt.bhi.a.1
            @Override // java.lang.Runnable
            public void run() {
                C7233a.this.m29845vf(str3, strM27996t, strM27991a, strM27992dt, str4);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m29845vf(String str, String str2, String str3, String str4, String str5) {
        if (m29840vf(str, str3) != null) {
            if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str3)) {
                return;
            }
            m29838a(str2, str3, str5, str4, str);
            return;
        }
        if (TextUtils.isEmpty(str4)) {
            m29844vf(str2, str, str3, str5, (vf) null);
        } else {
            m29838a(str2, str3, str5, str4, str);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29844vf(final String str, final String str2, final String str3, final String str4, final vf vfVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        C10339t c10339tM53994t = C9530i.m45672vf().m45673a().m53994t();
        c10339tM53994t.m50510vf(str);
        c10339tM53994t.m50524vf(new AbstractC10149vf() { // from class: com.byazt.bhi.a.2
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (c11065a != null && c11065a.m53977g()) {
                    String strM53978i = c11065a.m53978i();
                    if (TextUtils.isEmpty(strM53978i)) {
                        return;
                    }
                    C7234t.m29852vf().m29857vf(new C7235vf().m29869vf(str2).m29860a(str3).m29866t(str).m29864i(str4).m29862dt(strM53978i).m29868vf(Long.valueOf(System.currentTimeMillis())), false);
                    C7233a.this.m29837a();
                    if (vfVar != null) {
                        try {
                            new JSONObject(strM53978i);
                        } catch (JSONException unused) {
                        }
                    }
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                if (vfVar != null) {
                    iOException.getMessage();
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public Set<C7235vf> m29847vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return C7234t.m29852vf().m29856vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public String m29846vf(String str, String str2, String str3) {
        C7235vf c7235vfM29840vf = m29840vf(str + "_" + str2, str3);
        if (c7235vfM29840vf == null) {
            return null;
        }
        m29843vf(c7235vfM29840vf);
        return c7235vfM29840vf.m29865i();
    }

    /* JADX INFO: renamed from: vf */
    private C7235vf m29840vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return C7234t.m29852vf().m29855vf(str, str2);
    }

    /* JADX INFO: renamed from: a */
    private void m29838a(String str, String str2, String str3, String str4, String str5) {
        C7235vf c7235vf = new C7235vf();
        c7235vf.m29866t(str).m29864i(str3).m29862dt(str4).m29860a(str2).m29869vf(str5).m29868vf(Long.valueOf(System.currentTimeMillis()));
        C7234t.m29852vf().m29857vf(c7235vf, false);
        m29837a();
    }

    /* JADX INFO: renamed from: vf */
    private void m29843vf(final C7235vf c7235vf) {
        c7235vf.m29868vf(Long.valueOf(System.currentTimeMillis()));
        C10182i.m49728vf(new AbstractRunnableC10183mj("updateTmplTime") { // from class: com.byazt.bhi.a.3
            @Override // java.lang.Runnable
            public void run() {
                C7234t.m29852vf().m29857vf(c7235vf, true);
            }
        }, 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m29837a() {
        int iM52382sz = C9390c.m44357a().m52382sz();
        if (iM52382sz <= 0) {
            iM52382sz = 100;
        }
        List<C7235vf> listM29853a = C7234t.m29852vf().m29853a();
        if (listM29853a == null || listM29853a.isEmpty() || iM52382sz >= listM29853a.size()) {
            if (listM29853a != null) {
                listM29853a.size();
                return;
            }
            return;
        }
        int size = (int) (listM29853a.size() - (iM52382sz * 0.75f));
        if (size <= 0) {
            return;
        }
        TreeMap treeMap = new TreeMap();
        for (C7235vf c7235vf : listM29853a) {
            treeMap.put(c7235vf.m29863dt(), c7235vf);
        }
        HashSet hashSet = new HashSet();
        int i = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            if (entry != null && i < size) {
                i++;
                C7235vf c7235vf2 = (C7235vf) entry.getValue();
                if (c7235vf2 != null) {
                    hashSet.add(c7235vf2.m29870vf());
                }
            }
        }
        m29849vf(hashSet);
    }

    /* JADX INFO: renamed from: vf */
    public void m29849vf(Set<String> set) {
        try {
            C7234t.m29852vf().m29858vf(set);
        } catch (Throwable th) {
            th.getMessage();
        }
    }
}

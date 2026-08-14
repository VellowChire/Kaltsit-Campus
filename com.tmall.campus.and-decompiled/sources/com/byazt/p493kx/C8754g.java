package com.byazt.p493kx;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.asm.Opcodes;
import com.byazt.p295cb.C7321l;
import com.byazt.p432ie.C8273i;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9628w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kx.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8754g {
    private C8754g() {
    }

    /* JADX INFO: renamed from: com.byazt.kx.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, 147})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static C8754g f38848vf = new C8754g();
    }

    /* JADX INFO: renamed from: vf */
    public static C8754g m40667vf() {
        return vf.f38848vf;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public SharedPreferences m40665t() {
        return C9628w.getKVStore(C7321l.getContext(), "sp_ad_download_event", 0);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<Long, C8782a> m40668a() {
        ConcurrentHashMap<Long, C8782a> concurrentHashMap = new ConcurrentHashMap<>();
        Map<String, ?> all = m40665t().getAll();
        if (all == null) {
            return concurrentHashMap;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() != null) {
                try {
                    Long lValueOf = Long.valueOf(entry.getKey());
                    long jLongValue = lValueOf.longValue();
                    C8782a c8782aM40778a = C8782a.m40778a(new JSONObject(String.valueOf(entry.getValue())));
                    if (jLongValue > 0 && c8782aM40778a != null) {
                        concurrentHashMap.put(lValueOf, c8782aM40778a);
                    }
                } catch (Exception e) {
                    C8826qa.m41139vf(e);
                }
            }
        }
        return concurrentHashMap;
    }

    /* JADX INFO: renamed from: vf */
    public void m40669vf(C8782a c8782a) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(c8782a);
        m40670vf((Collection<C8782a>) arrayList);
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m40670vf(final Collection<C8782a> collection) {
        if (collection != null) {
            if (!collection.isEmpty()) {
                C8273i.m37763vf().m37773vf(new Runnable() { // from class: com.byazt.kx.g.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SharedPreferences.Editor editorEdit = C8754g.this.m40665t().edit();
                        for (C8782a c8782a : collection) {
                            if (c8782a != null && c8782a.mo40673a() != 0) {
                                editorEdit.putString(String.valueOf(c8782a.mo40673a()), c8782a.m40790d().toString());
                            }
                        }
                        editorEdit.apply();
                    }
                }, true);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m40671vf(final List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C8273i.m37763vf().m37773vf(new Runnable() { // from class: com.byazt.kx.g.2
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor editorEdit = C8754g.this.m40665t().edit();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    editorEdit.remove((String) it.next());
                }
                editorEdit.apply();
            }
        }, true);
    }
}

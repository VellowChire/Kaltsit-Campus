package com.byazt.p371fn;

import com.byazt.p388gh.C7973t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.fn.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 120})
public class C7854mj extends AbstractC7856vf {
    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        List<C7973t> linkedList;
        String strM35587cz = c7973t.m35587cz();
        Map<String, List<C7973t>> mapM35652mj = c7973t.m35593ju().m35652mj();
        synchronized (mapM35652mj) {
            try {
                linkedList = mapM35652mj.get(strM35587cz);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                }
            } finally {
            }
        }
        synchronized (linkedList) {
            try {
                linkedList.add(c7973t);
                mapM35652mj.put(strM35587cz, linkedList);
                if (linkedList.size() <= 1) {
                    c7973t.m35605vf(new C7847dt());
                }
            } finally {
            }
        }
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "check_duplicate";
    }
}

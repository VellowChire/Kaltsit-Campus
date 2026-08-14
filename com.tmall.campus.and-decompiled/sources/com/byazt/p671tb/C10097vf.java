package com.byazt.p671tb;

import android.text.TextUtils;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p622rc.C9709a;
import com.byazt.p622rc.C9711fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p680tm.C10128vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.tb.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_POSITION_UPDATE_INTERVAL, 16})
public class C10097vf {
    /* JADX INFO: renamed from: vf */
    public static void m49119vf(C9709a c9709a, C10127a c10127a, List<C9711fo> list) {
        if (c9709a == null || c10127a == null || list == null || list.size() == 0) {
            return;
        }
        for (AbstractC10288t abstractC10288t : c10127a.m49371l()) {
            Iterator<C9711fo> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    C9711fo next = it.next();
                    if (abstractC10288t == null || next == null || !abstractC10288t.getAdNetworkSlotId().equals(next.m46698jq())) {
                    }
                } else {
                    C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(c9709a) + "已经响应的广告: " + abstractC10288t.getAdNetworkSlotId() + "  没有在severBidding的waterFall列表中，需要被移除掉");
                    c10127a.m49371l().remove(abstractC10288t);
                    c10127a.m49370ju().add(abstractC10288t);
                    break;
                }
            }
        }
        C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(c9709a) + "已经响应的广告被serverBidding过滤完还剩: " + c10127a.m49371l().size());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m49120vf(C10128vf c10128vf, List<C9711fo> list, String str) {
        if (list == null || c10128vf == null || TextUtils.isEmpty(str) || c10128vf.m49413a() != 1) {
            return false;
        }
        Iterator<C9711fo> it = list.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().m46698jq())) {
                return false;
            }
        }
        return true;
    }
}

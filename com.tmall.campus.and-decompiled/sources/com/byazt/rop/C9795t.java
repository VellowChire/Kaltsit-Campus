package com.byazt.rop;

import android.content.Context;
import android.os.Handler;
import com.byazt.aze.C7132fo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.rop.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FIND_STREAM_INFO_PROBE_SIZE, 15})
public final class C9795t {

    /* JADX INFO: renamed from: vf */
    public List<AbstractRunnableC9796vf> f44064vf;

    private C9795t(Handler handler, Context context) {
        ArrayList arrayList = new ArrayList(3);
        this.f44064vf = arrayList;
        arrayList.add(new C9794a(handler, 0L, 15000L));
    }

    /* JADX INFO: renamed from: vf */
    public static C9795t m47230vf(Handler handler, Context context) {
        return new C9795t(handler, context);
    }

    /* JADX INFO: renamed from: vf */
    public void m47231vf() {
        C7132fo.m29144vf("[ScheduleTaskManager] execute, task size=" + this.f44064vf.size());
        Iterator<AbstractRunnableC9796vf> it = this.f44064vf.iterator();
        while (it.hasNext()) {
            try {
                it.next().m47234vf();
            } catch (Throwable unused) {
            }
        }
    }
}

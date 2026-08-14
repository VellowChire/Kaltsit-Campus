package com.byazt.p764xe;

import android.graphics.Path;
import com.amap.api.services.core.AMapException;
import com.byazt.p448iu.C8434h;
import com.byazt.p448iu.C8446y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xe.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_SERVICE_MISSING_REQUIRED_PARAMS, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10690y {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC10688vf<Integer, Integer>> f48987a;

    /* JADX INFO: renamed from: t */
    public final List<C8446y> f48988t;

    /* JADX INFO: renamed from: vf */
    public final List<AbstractC10688vf<C8434h, Path>> f48989vf;

    public C10690y(List<C8446y> list) {
        this.f48988t = list;
        this.f48989vf = new ArrayList(list.size());
        this.f48987a = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.f48989vf.add(list.get(i).m38606a().mo31024vf());
            this.f48987a.add(list.get(i).m38608t().mo31024vf());
        }
    }

    /* JADX INFO: renamed from: vf */
    public List<C8446y> m52496vf() {
        return this.f48988t;
    }

    /* JADX INFO: renamed from: a */
    public List<AbstractC10688vf<C8434h, Path>> m52494a() {
        return this.f48989vf;
    }

    /* JADX INFO: renamed from: t */
    public List<AbstractC10688vf<Integer, Integer>> m52495t() {
        return this.f48987a;
    }
}

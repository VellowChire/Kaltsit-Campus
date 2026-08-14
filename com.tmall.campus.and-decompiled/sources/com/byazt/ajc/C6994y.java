package com.byazt.ajc;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.ajc.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C6994y {

    /* JADX INFO: renamed from: dt */
    public final int f28394dt;

    /* JADX INFO: renamed from: i */
    public int f28395i = -1;

    /* JADX INFO: renamed from: mj */
    public final int f28396mj;

    /* JADX INFO: renamed from: t */
    public final ArrayList<vf> f28397t;

    /* JADX INFO: renamed from: w */
    public int f28398w;

    /* JADX INFO: renamed from: vf */
    public static final Set<String> f28393vf = new HashSet();

    /* JADX INFO: renamed from: a */
    public static final Set<String> f28392a = new HashSet();

    public C6994y(List<String> list) {
        int iIntValue;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("urls can't be empty");
        }
        int size = list.size();
        this.f28394dt = size;
        this.f28397t = new ArrayList<>(size);
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        for (String str : list) {
            vf vfVar = new vf(str);
            if (f28393vf.contains(str)) {
                arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                arrayList2.add(vfVar);
            } else if (f28392a.contains(str)) {
                arrayList = arrayList == null ? new ArrayList() : arrayList;
                arrayList.add(vfVar);
            } else {
                this.f28397t.add(vfVar);
            }
        }
        if (arrayList != null) {
            this.f28397t.addAll(arrayList);
        }
        if (arrayList2 != null) {
            this.f28397t.addAll(arrayList2);
        }
        Integer num = C6988dt.f28325dt;
        if (num == null || num.intValue() <= 0) {
            iIntValue = this.f28394dt >= 2 ? 1 : 2;
        } else {
            iIntValue = num.intValue();
        }
        this.f28396mj = iIntValue;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m26872vf() {
        return this.f28398w < this.f28396mj;
    }

    /* JADX INFO: renamed from: a */
    public vf m26871a() {
        if (!m26872vf()) {
            throw new NoSuchElementException();
        }
        int i = this.f28395i + 1;
        if (i >= this.f28394dt - 1) {
            this.f28395i = -1;
            this.f28398w++;
        } else {
            this.f28395i = i;
        }
        vf vfVar = this.f28397t.get(i);
        vfVar.f28399a = (this.f28398w * this.f28394dt) + this.f28395i;
        return vfVar;
    }

    /* JADX INFO: renamed from: com.byazt.ajc.y$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SAFETOKEN_LOW_VERISON_JPG, MediaPlayer.MEDIA_PLAYER_OPTION_TT_HLS_DRM_TOKEN})
    public class vf {

        /* JADX INFO: renamed from: a */
        public int f28399a;

        /* JADX INFO: renamed from: vf */
        public final String f28401vf;

        public vf(String str) {
            this.f28401vf = str;
        }

        /* JADX INFO: renamed from: vf */
        public void m26874vf() {
            C6994y.f28393vf.add(this.f28401vf);
        }

        /* JADX INFO: renamed from: a */
        public void m26873a() {
            C6994y.f28392a.add(this.f28401vf);
        }

        public String toString() {
            return this.f28401vf;
        }
    }
}

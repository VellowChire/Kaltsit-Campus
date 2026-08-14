package com.byazt.p822zs;

import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.zs.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, 120})
public class C11184mj implements Comparable<C11184mj> {

    /* JADX INFO: renamed from: a */
    public long f51289a;

    /* JADX INFO: renamed from: dt */
    public C10105a f51290dt;

    /* JADX INFO: renamed from: t */
    public boolean f51291t = false;

    /* JADX INFO: renamed from: vf */
    public AbstractC10288t f51292vf;

    public C11184mj(AbstractC10288t abstractC10288t, long j, C10105a c10105a) {
        this.f51292vf = abstractC10288t;
        this.f51289a = j;
        this.f51290dt = c10105a;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(C11184mj c11184mj) {
        return this.f51292vf.compareTo(c11184mj.f51292vf);
    }

    /* JADX INFO: renamed from: vf */
    public long m54911vf() {
        return this.f51289a;
    }

    /* JADX INFO: renamed from: a */
    public String m54904a() {
        AbstractC10288t abstractC10288t = this.f51292vf;
        if (abstractC10288t == null) {
            return null;
        }
        return abstractC10288t.getAdNetworkSlotId();
    }

    /* JADX INFO: renamed from: t */
    public boolean m54909t() {
        return this.f51291t;
    }

    /* JADX INFO: renamed from: vf */
    public void m54912vf(boolean z) {
        this.f51291t = z;
    }

    /* JADX INFO: renamed from: dt */
    public C10105a m54906dt() {
        return this.f51290dt;
    }

    /* JADX INFO: renamed from: i */
    public boolean m54907i() {
        AbstractC10288t abstractC10288t = this.f51292vf;
        return (abstractC10288t == null || this.f51290dt == null || abstractC10288t.isHasShown() || !this.f51292vf.isReady(this.f51290dt.mo49178c())) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public String m54913w() {
        C10105a c10105a = this.f51290dt;
        if (c10105a == null) {
            return null;
        }
        return c10105a.mo49178c();
    }

    /* JADX INFO: renamed from: a */
    public void m54905a(boolean z) {
        AbstractC10288t abstractC10288t = this.f51292vf;
        if (abstractC10288t == null) {
            return;
        }
        abstractC10288t.setUseFromCache(z);
    }

    /* JADX INFO: renamed from: mj */
    public boolean m54908mj() {
        AbstractC10288t abstractC10288t = this.f51292vf;
        if (abstractC10288t == null) {
            return false;
        }
        return abstractC10288t.isUseFromCache();
    }
}

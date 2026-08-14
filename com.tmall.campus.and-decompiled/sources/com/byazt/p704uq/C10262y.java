package com.byazt.p704uq;

import com.byazt.ezd.C7726a;
import com.byazt.p271az.C7088k;
import com.byazt.p649se.AbstractC9895a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p809zf.C11065a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.uq.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1308, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10262y extends C10260vf {

    /* JADX INFO: renamed from: cz */
    public String f46538cz;

    /* JADX INFO: renamed from: dt */
    public C7726a f46539dt;

    /* JADX INFO: renamed from: fo */
    public long f46540fo;

    /* JADX INFO: renamed from: g */
    public long f46541g;

    /* JADX INFO: renamed from: h */
    public boolean f46542h;

    /* JADX INFO: renamed from: jq */
    public long f46544jq;

    /* JADX INFO: renamed from: ju */
    public String f46545ju;

    /* JADX INFO: renamed from: l */
    public Map<String, String> f46546l;

    /* JADX INFO: renamed from: lg */
    public boolean f46547lg;

    /* JADX INFO: renamed from: qa */
    public AbstractC9895a f46549qa;

    /* JADX INFO: renamed from: w */
    public C11065a f46551w;

    /* JADX INFO: renamed from: z */
    public long f46553z;

    /* JADX INFO: renamed from: i */
    public boolean f46543i = false;

    /* JADX INFO: renamed from: mj */
    public boolean f46548mj = false;

    /* JADX INFO: renamed from: y */
    public boolean f46552y = false;

    /* JADX INFO: renamed from: tn */
    public AtomicBoolean f46550tn = new AtomicBoolean(false);

    @Override // com.byazt.p704uq.C10260vf
    /* JADX INFO: renamed from: vf */
    public int mo50211vf() {
        return this.f46531vf;
    }

    @Override // com.byazt.p704uq.C10260vf
    /* JADX INFO: renamed from: vf */
    public void mo50212vf(int i) {
        this.f46531vf = i;
    }

    @Override // com.byazt.p704uq.C10260vf
    /* JADX INFO: renamed from: a */
    public C7088k mo50210a() {
        return this.f46529a;
    }

    @Override // com.byazt.p704uq.C10260vf
    /* JADX INFO: renamed from: vf */
    public void mo50213vf(C7088k c7088k) {
        this.f46529a = c7088k;
    }

    public C10262y(C7088k c7088k, boolean z) {
        this.f46529a = c7088k;
        this.f46542h = z;
    }

    public C10262y(C7726a c7726a, C7088k c7088k, boolean z) {
        this.f46539dt = c7726a;
        this.f46529a = c7088k;
        this.f46542h = z;
    }

    /* JADX INFO: renamed from: dt */
    public C7726a m50227dt() {
        return this.f46539dt;
    }

    /* JADX INFO: renamed from: i */
    public boolean m50235i() {
        return this.f46543i;
    }

    /* JADX INFO: renamed from: vf */
    public void m50246vf(boolean z) {
        this.f46543i = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m50243vf(C11065a c11065a) {
        this.f46551w = c11065a;
    }

    /* JADX INFO: renamed from: w */
    public boolean m50247w() {
        return this.f46548mj;
    }

    /* JADX INFO: renamed from: a */
    public void m50226a(boolean z) {
        this.f46548mj = z;
    }

    /* JADX INFO: renamed from: mj */
    public long m50239mj() {
        return this.f46541g;
    }

    /* JADX INFO: renamed from: a */
    public void m50224a(long j) {
        this.f46541g = j;
    }

    /* JADX INFO: renamed from: t */
    public void m50240t(long j) {
        this.f46540fo = j;
    }

    /* JADX INFO: renamed from: y */
    public long m50248y() {
        return this.f46553z;
    }

    /* JADX INFO: renamed from: dt */
    public void m50228dt(long j) {
        this.f46553z = j;
    }

    /* JADX INFO: renamed from: g */
    public Map<String, String> m50231g() {
        return this.f46546l;
    }

    /* JADX INFO: renamed from: vf */
    public void m50245vf(Map<String, String> map) {
        this.f46546l = map;
    }

    /* JADX INFO: renamed from: fo */
    public boolean m50230fo() {
        return this.f46552y;
    }

    /* JADX INFO: renamed from: t */
    public void m50241t(boolean z) {
        this.f46552y = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m50244vf(String str) {
        this.f46545ju = str;
    }

    /* JADX INFO: renamed from: z */
    public boolean m50249z() {
        return this.f46542h;
    }

    /* JADX INFO: renamed from: dt */
    public void m50229dt(boolean z) {
        this.f46547lg = z;
    }

    /* JADX INFO: renamed from: l */
    public AbstractC9895a m50237l() {
        return this.f46549qa;
    }

    /* JADX INFO: renamed from: vf */
    public void m50242vf(AbstractC9895a abstractC9895a) {
        this.f46549qa = abstractC9895a;
    }

    /* JADX INFO: renamed from: ju */
    public String m50236ju() {
        return this.f46538cz;
    }

    /* JADX INFO: renamed from: a */
    public void m50225a(String str) {
        this.f46538cz = str;
    }

    /* JADX INFO: renamed from: h */
    public long m50232h() {
        return this.f46544jq;
    }

    /* JADX INFO: renamed from: i */
    public void m50233i(long j) {
        this.f46544jq = j;
    }

    /* JADX INFO: renamed from: lg */
    public boolean m50238lg() {
        return this.f46550tn.get();
    }

    /* JADX INFO: renamed from: i */
    public void m50234i(boolean z) {
        this.f46550tn.set(z);
    }
}

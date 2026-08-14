package com.byazt.p644rz;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.rz.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 150, 15})
public class C9859t {

    /* JADX INFO: renamed from: vf */
    public boolean f44286vf = false;

    /* JADX INFO: renamed from: a */
    public boolean f44275a = true;

    /* JADX INFO: renamed from: t */
    public Map<String, Integer> f44285t = null;

    /* JADX INFO: renamed from: dt */
    public Map<String, String> f44276dt = null;

    /* JADX INFO: renamed from: i */
    public int f44280i = 10;

    /* JADX INFO: renamed from: w */
    public int f44287w = 1;

    /* JADX INFO: renamed from: mj */
    public int f44284mj = 1;

    /* JADX INFO: renamed from: y */
    public int f44288y = 10;

    /* JADX INFO: renamed from: g */
    public int f44278g = 1;

    /* JADX INFO: renamed from: fo */
    public int f44277fo = 1;

    /* JADX INFO: renamed from: z */
    public int f44289z = 900;

    /* JADX INFO: renamed from: l */
    public int f44282l = 120;

    /* JADX INFO: renamed from: ju */
    public String f44281ju = null;

    /* JADX INFO: renamed from: h */
    public int f44279h = 0;

    /* JADX INFO: renamed from: lg */
    public long f44283lg = 0;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" localEnable: ");
        sb.append(this.f44286vf);
        sb.append(" probeEnable: ");
        sb.append(this.f44275a);
        sb.append(" hostFilter: ");
        Map<String, Integer> map = this.f44285t;
        sb.append(map != null ? map.size() : 0);
        sb.append(" hostMap: ");
        Map<String, String> map2 = this.f44276dt;
        sb.append(map2 != null ? map2.size() : 0);
        sb.append(" reqTo: ");
        sb.append(this.f44280i);
        sb.append("#");
        sb.append(this.f44287w);
        sb.append("#");
        sb.append(this.f44284mj);
        sb.append(" reqErr: ");
        sb.append(this.f44288y);
        sb.append("#");
        sb.append(this.f44278g);
        sb.append("#");
        sb.append(this.f44277fo);
        sb.append(" updateInterval: ");
        sb.append(this.f44289z);
        sb.append(" updateRandom: ");
        sb.append(this.f44282l);
        sb.append(" httpBlack: ");
        sb.append(this.f44281ju);
        return sb.toString();
    }
}

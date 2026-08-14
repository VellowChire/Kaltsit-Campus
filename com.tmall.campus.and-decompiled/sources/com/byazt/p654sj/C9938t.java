package com.byazt.p654sj;

import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sj.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 482, 15})
public class C9938t {

    /* JADX INFO: renamed from: a */
    public long f44739a;

    /* JADX INFO: renamed from: dt */
    public String f44740dt;

    /* JADX INFO: renamed from: fo */
    public JSONObject f44741fo;

    /* JADX INFO: renamed from: g */
    public int f44742g = 1;

    /* JADX INFO: renamed from: i */
    public long f44743i;

    /* JADX INFO: renamed from: mj */
    public String f44744mj;

    /* JADX INFO: renamed from: t */
    public int f44745t;

    /* JADX INFO: renamed from: vf */
    public Map<String, TreeMap<Float, String>> f44746vf;

    /* JADX INFO: renamed from: w */
    public vf f44747w;

    /* JADX INFO: renamed from: y */
    public String f44748y;

    /* JADX INFO: renamed from: com.byazt.sj.t$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 482, 77})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f44749a;

        /* JADX INFO: renamed from: vf */
        public String f44750vf;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m47950vf() {
        return this.f44741fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m47956vf(JSONObject jSONObject) {
        this.f44741fo = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, TreeMap<Float, String>> m47939a() {
        return this.f44746vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m47955vf(Map<String, TreeMap<Float, String>> map) {
        this.f44746vf = map;
    }

    /* JADX INFO: renamed from: t */
    public long m47948t() {
        return this.f44739a;
    }

    /* JADX INFO: renamed from: vf */
    public void m47952vf(long j) {
        this.f44739a = j;
    }

    /* JADX INFO: renamed from: dt */
    public int m47943dt() {
        return this.f44745t;
    }

    /* JADX INFO: renamed from: vf */
    public void m47951vf(int i) {
        this.f44745t = i;
    }

    /* JADX INFO: renamed from: i */
    public String m47946i() {
        return this.f44740dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m47954vf(String str) {
        this.f44740dt = str;
    }

    /* JADX INFO: renamed from: w */
    public long m47957w() {
        return this.f44743i;
    }

    /* JADX INFO: renamed from: a */
    public void m47941a(long j) {
        this.f44743i = j;
    }

    /* JADX INFO: renamed from: mj */
    public vf m47947mj() {
        return this.f44747w;
    }

    /* JADX INFO: renamed from: vf */
    public void m47953vf(vf vfVar) {
        this.f44747w = vfVar;
    }

    /* JADX INFO: renamed from: y */
    public String m47958y() {
        return this.f44744mj;
    }

    /* JADX INFO: renamed from: a */
    public void m47942a(String str) {
        this.f44744mj = str;
    }

    /* JADX INFO: renamed from: g */
    public String m47945g() {
        return this.f44748y;
    }

    /* JADX INFO: renamed from: t */
    public void m47949t(String str) {
        this.f44748y = str;
    }

    /* JADX INFO: renamed from: fo */
    public int m47944fo() {
        return this.f44742g;
    }

    /* JADX INFO: renamed from: a */
    public void m47940a(int i) {
        this.f44742g = i;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.f44746vf + ", mDuration=" + this.f44739a + ", mPlayCount=" + this.f44745t + ", mPlayDirection=" + this.f44740dt + ", mDelay=" + this.f44743i + ", mName=" + this.f44748y + ", mPlayState=" + this.f44742g + ", mTransformOrigin='" + this.f44747w + DinamicTokenizer.TokenSQ + ", mTimingFunction='" + this.f44744mj + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}

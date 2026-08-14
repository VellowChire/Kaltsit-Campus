package com.byazt.p538nc;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.nc.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 258, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9111g extends AbstractC9109dt {

    /* JADX INFO: renamed from: mj */
    public String f40397mj;

    /* JADX INFO: renamed from: w */
    public long f40398w;

    /* JADX INFO: renamed from: y */
    public long f40399y;

    public C9111g(String str, String str2, String str3, String str4, int i, String str5, String str6) {
        super(str, str2, str3, str4, i);
        this.f40399y = 0L;
        this.f40398w = 0L;
        try {
            this.f40398w = Long.parseLong(str5);
        } catch (Exception unused) {
        }
        this.f40397mj = str6;
    }

    public C9111g(String str, String str2, String str3, String str4, int i, String str5, String str6, String str7) {
        this(str, str2, str3, str4, i, str5, str6);
        this.f40399y = 0L;
        try {
            this.f40399y = Long.parseLong(str7);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m42761vf(long j) {
        this.f40399y = j;
    }

    /* JADX INFO: renamed from: g */
    public long m42759g() {
        return this.f40398w;
    }

    /* JADX INFO: renamed from: fo */
    public String m42758fo() {
        return this.f40397mj;
    }

    /* JADX INFO: renamed from: z */
    public long m42762z() {
        return this.f40399y;
    }

    /* JADX INFO: renamed from: l */
    public boolean m42760l() {
        return this.f40399y != 0;
    }

    @Override // com.byazt.p538nc.AbstractC9109dt
    /* JADX INFO: renamed from: y */
    public boolean mo42748y() {
        return (TextUtils.isEmpty(this.f40397mj) || this.f40398w == 0) ? false : true;
    }

    @Override // com.byazt.p538nc.AbstractC9109dt
    public String toString() {
        return "BaseIntervalBean{waterfallId='" + this.f40391vf + DinamicTokenizer.TokenSQ + ", showRulesVersion='" + this.f40390t + DinamicTokenizer.TokenSQ + ", timingMode=" + this.f40389i + DinamicTokenizer.TokenRBR + "IntervalPacingBean{pacing=" + this.f40398w + ", pacingRuleId='" + this.f40397mj + DinamicTokenizer.TokenSQ + ", effectiveTime=" + this.f40399y + DinamicTokenizer.TokenRBR;
    }
}

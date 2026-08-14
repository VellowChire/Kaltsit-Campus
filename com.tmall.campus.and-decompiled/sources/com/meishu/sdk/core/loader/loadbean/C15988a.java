package com.meishu.sdk.core.loader.loadbean;

import com.anythink.core.p212d.p214b.C5255e;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.loadbean.a */
/* JADX INFO: compiled from: SmallGroupBean.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15988a {

    /* JADX INFO: renamed from: a */
    public SdkAdInfo f59936a;

    /* JADX INFO: renamed from: b */
    public Object f59937b;

    /* JADX INFO: renamed from: e */
    public int f59940e;

    /* JADX INFO: renamed from: g */
    public boolean f59942g;

    /* JADX INFO: renamed from: h */
    public boolean f59943h;

    /* JADX INFO: renamed from: c */
    public int f59938c = 1;

    /* JADX INFO: renamed from: d */
    public int f59939d = 0;

    /* JADX INFO: renamed from: f */
    public int f59941f = -1;

    /* JADX INFO: renamed from: a */
    public int m71730a() {
        if (!this.f59942g) {
            if ("bidding".equals(this.f59936a.getOtype())) {
                return this.f59941f;
            }
            if (DXDataParserVideoControlConfig.ORDER.equals(this.f59936a.getOtype())) {
                return (this.f59940e + 100000) - this.f59936a.getScore();
            }
            if (C5255e.a.f18114h.equals(this.f59936a.getOtype())) {
                return this.f59936a.getCodPrice() + this.f59940e;
            }
        }
        return this.f59941f;
    }

    public String toString() {
        StringBuilder sbM71655a = C15897a.m71655a("SmallGroupBean{platform =");
        sbM71655a.append(this.f59942g ? "MS" : this.f59936a.getSdk());
        sbM71655a.append(", state=");
        sbM71655a.append(this.f59938c);
        sbM71655a.append(", timeoutState=");
        sbM71655a.append(this.f59939d);
        sbM71655a.append(", firstScore=");
        sbM71655a.append(this.f59940e);
        sbM71655a.append(", secondScore=");
        sbM71655a.append(m71730a());
        sbM71655a.append(", isMs=");
        sbM71655a.append(this.f59942g);
        sbM71655a.append(", isCache=");
        sbM71655a.append(this.f59943h);
        sbM71655a.append(", hashCode=");
        sbM71655a.append(hashCode());
        sbM71655a.append(DinamicTokenizer.TokenRBR);
        return sbM71655a.toString();
    }
}

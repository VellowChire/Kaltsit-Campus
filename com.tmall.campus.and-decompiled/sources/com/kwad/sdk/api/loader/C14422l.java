package com.kwad.sdk.api.loader;

import com.kwad.sdk.api.C14399c;
import com.kwad.sdk.api.loader.C14408a;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.api.loader.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C14422l {
    public static int aIm;

    /* JADX INFO: renamed from: a */
    public static void m66489a(C14408a.a aVar) {
        aIm++;
        m66488a(1, aVar, 0L, 0, "");
    }

    /* JADX INFO: renamed from: a */
    public static void m66491a(C14408a.a aVar, long j) {
        m66488a(2, aVar, j, 0, "");
    }

    /* JADX INFO: renamed from: a */
    public static void m66492a(C14408a.a aVar, long j, String str) {
        m66488a(3, aVar, j, 0, str);
    }

    /* JADX INFO: renamed from: a */
    public static void m66490a(C14408a.a aVar, int i, String str) {
        m66488a(4, aVar, 0L, i, str);
    }

    /* JADX INFO: renamed from: b */
    public static void m66493b(C14408a.a aVar) {
        m66488a(5, aVar, 0L, 0, "");
    }

    /* JADX INFO: renamed from: b */
    public static void m66495b(C14408a.a aVar, long j) {
        m66488a(6, aVar, j, 0, "");
    }

    /* JADX INFO: renamed from: b */
    public static void m66494b(C14408a.a aVar, int i, String str) {
        m66488a(7, aVar, 0L, i, str);
    }

    /* JADX INFO: renamed from: a */
    private static void m66488a(int i, C14408a.a aVar, long j, int i2, String str) {
        if (aVar == null) {
            return;
        }
        try {
            JSONObject json = new a((byte) 0).m66508dp(i).m66509dq(aIm).m66505db(aVar.sdkVersion).m66506dc(aVar.aHD).m66500av(j).m66510dr(i2).m66507dd(str).toJson();
            Objects.toString(json);
            C14399c.m66382g("reportDynamicUpdate", json);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.api.loader.l$a */
    public static class a {
        private int aIn;
        private int aIo;
        private String aIp;
        private String aIq;
        private long aIr;
        private int aIs;
        private String aIt;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: dp */
        public a m66508dp(int i) {
            this.aIn = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: dq */
        public a m66509dq(int i) {
            this.aIo = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: db */
        public a m66505db(String str) {
            this.aIp = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: dc */
        public a m66506dc(String str) {
            this.aIq = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: av */
        public a m66500av(long j) {
            this.aIr = j;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: dr */
        public a m66510dr(int i) {
            this.aIs = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: dd */
        public a m66507dd(String str) {
            this.aIt = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("load_status", Integer.valueOf(this.aIn));
                jSONObject.putOpt("update_count", Integer.valueOf(this.aIo));
                jSONObject.putOpt("dynamic_version", this.aIp);
                jSONObject.putOpt("download_url", this.aIq);
                jSONObject.putOpt("duration_ms", Long.valueOf(this.aIr));
                jSONObject.putOpt("error_code", Integer.valueOf(this.aIs));
                jSONObject.putOpt(MUSAppMonitor.ERROR_MSG, this.aIt);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public final String toString() {
            return "MonitorInfo{load_status=" + this.aIn + ", update_count=" + this.aIo + ", dynamic_version='" + this.aIp + DinamicTokenizer.TokenSQ + ", download_url='" + this.aIq + DinamicTokenizer.TokenSQ + ", duration_ms=" + this.aIr + ", error_code=" + this.aIs + ", error_msg='" + this.aIt + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }
}

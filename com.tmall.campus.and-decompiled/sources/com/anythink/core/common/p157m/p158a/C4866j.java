package com.anythink.core.common.p157m.p158a;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.m.a.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C4866j {

    /* JADX INFO: renamed from: a */
    public C4865i f14922a;

    /* JADX INFO: renamed from: b */
    public int f14923b;

    /* JADX INFO: renamed from: c */
    public String f14924c;

    /* JADX INFO: renamed from: d */
    public Throwable f14925d;

    /* JADX INFO: renamed from: e */
    public AbstractC4867k f14926e;

    /* JADX INFO: renamed from: f */
    public Map<String, List<String>> f14927f;

    public /* synthetic */ C4866j(byte b) {
        this();
    }

    private C4866j() {
    }

    public final String toString() {
        return "NetBridgeResponse{request=" + this.f14922a + ", code=" + this.f14923b + ", errorMsg='" + this.f14924c + DinamicTokenizer.TokenSQ + ", exception=" + this.f14925d + ", responseBody=" + this.f14926e + ", responseHeader=" + this.f14927f + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: a */
    private boolean m11598a() {
        int i = this.f14923b;
        return i == 200 || i == 201 || i == 204;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.a.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private C4865i f14928a;

        /* JADX INFO: renamed from: b */
        private int f14929b;

        /* JADX INFO: renamed from: c */
        private String f14930c;

        /* JADX INFO: renamed from: d */
        private Throwable f14931d;

        /* JADX INFO: renamed from: e */
        private AbstractC4867k f14932e;

        /* JADX INFO: renamed from: f */
        private Map<String, List<String>> f14933f;

        /* JADX INFO: renamed from: a */
        public final a m11600a(C4865i c4865i) {
            this.f14928a = c4865i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11599a(int i) {
            this.f14929b = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11602a(String str) {
            this.f14930c = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11603a(Throwable th) {
            this.f14931d = th;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11601a(AbstractC4867k abstractC4867k) {
            this.f14932e = abstractC4867k;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m11604a(Map<String, List<String>> map) {
            this.f14933f = map;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final C4866j m11605a() {
            C4866j c4866j = new C4866j((byte) 0);
            c4866j.f14922a = this.f14928a;
            c4866j.f14923b = this.f14929b;
            c4866j.f14924c = this.f14930c;
            c4866j.f14925d = this.f14931d;
            c4866j.f14926e = this.f14932e;
            c4866j.f14927f = this.f14933f;
            return c4866j;
        }
    }
}

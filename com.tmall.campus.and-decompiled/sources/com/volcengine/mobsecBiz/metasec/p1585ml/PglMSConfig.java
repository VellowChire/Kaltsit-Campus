package com.volcengine.mobsecBiz.metasec.p1585ml;

import java.util.Map;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblv;

/* JADX INFO: loaded from: classes8.dex */
public final class PglMSConfig extends pblv {

    /* JADX INFO: renamed from: q */
    private final pblv f75861q;

    public static class Builder extends pblv.pgla<Builder> {
        public Builder(String str, String str2) {
            super(str, str2, pblv.COLLECT_MODE_DEFAULT);
        }

        public Builder(String str, String str2, int i) {
            super(str, str2, i);
        }

        public Builder(String str, String str2, String str3) {
            super(str, str2, str3, pblv.COLLECT_MODE_DEFAULT);
        }

        public Builder(String str, String str2, String str3, int i) {
            super(str, str2, str3, i);
        }

        public Builder addAdvanceInfo(String str, String str2) {
            addAdvanceInfo0(str, str2);
            return this;
        }

        public PglMSConfig build() {
            return new PglMSConfig(m86552a(), 0);
        }

        public Builder setChannel(String str) {
            setChannel0(str);
            return this;
        }

        public Builder setClientType(int i) {
            setClientType0(i);
            return this;
        }

        public Builder setCustomInfo(Map<String, String> map) {
            setCustomInfo0(map);
            return this;
        }

        public Builder setDeviceID(String str) {
            setDeviceID0(str);
            return this;
        }

        public Builder setInstallID(String str) {
            setInstallID0(str);
            return this;
        }

        public Builder setOaid(String str) {
            setOaid0(str);
            return this;
        }
    }

    private PglMSConfig(pblv.pgla pglaVar) {
        this.f75861q = pglaVar;
    }

    public /* synthetic */ PglMSConfig(pblv.pgla pglaVar, int i) {
        this(pglaVar);
    }

    /* JADX INFO: renamed from: a */
    public final pblv m83697a() {
        return this.f75861q;
    }
}

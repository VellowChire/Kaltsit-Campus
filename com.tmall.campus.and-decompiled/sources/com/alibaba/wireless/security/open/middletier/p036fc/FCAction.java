package com.alibaba.wireless.security.open.middletier.p036fc;

/* JADX INFO: loaded from: classes2.dex */
public class FCAction {

    public enum FCMainAction {
        SUCCESS,
        FAIL,
        CANCEL,
        RETRY,
        TIMEOUT
    }

    public enum FCSubAction {
        WUA(1),
        NC(2),
        FL(4),
        LOGIN(8),
        DENY(16);


        /* JADX INFO: renamed from: a */
        private long f4590a;

        FCSubAction(long j) {
            this.f4590a = j;
        }

        public long getValue() {
            return this.f4590a;
        }
    }
}

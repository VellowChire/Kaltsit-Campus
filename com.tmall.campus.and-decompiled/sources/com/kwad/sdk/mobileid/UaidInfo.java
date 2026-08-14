package com.kwad.sdk.mobileid;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class UaidInfo extends AbstractC14472a implements Serializable {
    public static final int STATUS_AFTER_REQUEST_TOKEN = 3;
    public static final int STATUS_AFTER_REQUEST_UAID = 5;
    public static final int STATUS_BEFORE_REQUEST_TOKEN = 2;
    public static final int STATUS_BEFORE_REQUEST_UAID = 4;
    public static final int STATUS_INIT_CHECK = 1;
    private static final long serialVersionUID = 7940080171183060311L;
    public String canRequest;
    public boolean dcontrollerEnableNetwork;
    public boolean dcontrollerEnablePhoneState;
    public String errorCode;
    public String errorMsg;
    public boolean imsiNotEmpty;
    public int networkType;
    public int operatorType;
    public int result;
    public int status;
    public String token;
    public String traceId;
    public String uaid;

    private UaidInfo(C15453a c15453a) {
        this.status = c15453a.status;
        this.canRequest = c15453a.canRequest;
        this.traceId = c15453a.traceId;
        this.operatorType = c15453a.operatorType;
        this.networkType = c15453a.networkType;
        this.uaid = c15453a.uaid;
        this.result = c15453a.result;
        this.token = c15453a.token;
        this.errorCode = c15453a.errorCode;
        this.errorMsg = c15453a.errorMsg;
        this.dcontrollerEnableNetwork = c15453a.dcontrollerEnableNetwork;
        this.dcontrollerEnablePhoneState = c15453a.dcontrollerEnablePhoneState;
        this.imsiNotEmpty = c15453a.imsiNotEmpty;
    }

    public static C15453a newBuilder() {
        return new C15453a();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.mobileid.UaidInfo$a */
    public static class C15453a {
        private String canRequest;
        private boolean dcontrollerEnableNetwork;
        private boolean dcontrollerEnablePhoneState;
        private String errorCode;
        private String errorMsg;
        private boolean imsiNotEmpty;
        private int networkType;
        private int operatorType;
        private int result;
        private int status;
        private String token;
        private String traceId;
        private String uaid;

        /* JADX INFO: renamed from: ff */
        public final C15453a m70329ff(int i) {
            this.status = i;
            return this;
        }

        /* JADX INFO: renamed from: hc */
        public final C15453a m70332hc(String str) {
            this.canRequest = str;
            return this;
        }

        /* JADX INFO: renamed from: hd */
        public final C15453a m70333hd(String str) {
            this.traceId = str;
            return this;
        }

        /* JADX INFO: renamed from: fg */
        public final C15453a m70330fg(int i) {
            this.operatorType = i;
            return this;
        }

        /* JADX INFO: renamed from: fh */
        public final C15453a m70331fh(int i) {
            this.networkType = i;
            return this;
        }

        /* JADX INFO: renamed from: he */
        public final C15453a m70334he(String str) {
            this.errorMsg = str;
            return this;
        }

        /* JADX INFO: renamed from: ce */
        public final C15453a m70326ce(boolean z) {
            this.dcontrollerEnableNetwork = z;
            return this;
        }

        /* JADX INFO: renamed from: cf */
        public final C15453a m70327cf(boolean z) {
            this.dcontrollerEnablePhoneState = z;
            return this;
        }

        /* JADX INFO: renamed from: cg */
        public final C15453a m70328cg(boolean z) {
            this.imsiNotEmpty = z;
            return this;
        }

        /* JADX INFO: renamed from: So */
        public final UaidInfo m70325So() {
            return new UaidInfo(this);
        }
    }
}

package com.taobao.weaver.prefetch;

import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes7.dex */
public class PerformanceData {
    public String url = "";
    public PFResult status = PFResult.SUCCESS;
    public String handler = "";
    public long requestTime = 0;
    public long readTime = 0;

    public enum PFResult {
        EXCEPT(BiddingConst.ADN_ID.OTHER, "exception"),
        SUCCESS("0", "success"),
        INVAILD_URL("101", "Invalid URL"),
        NO_PREFETCH_DATA("102", "No prefetch data"),
        DATA_EXPIRED("201", "Data expired");

        String code;
        String msg;

        PFResult(String str, String str2) {
            this.code = str;
            this.msg = str2;
        }

        public void setCode(String str) {
            this.code = str;
        }

        public void setMsg(String str) {
            this.msg = str;
        }

        public String getCode() {
            return this.code;
        }

        public String getMsg() {
            return this.msg;
        }
    }

    public PFResult getStatus() {
        return this.status;
    }
}

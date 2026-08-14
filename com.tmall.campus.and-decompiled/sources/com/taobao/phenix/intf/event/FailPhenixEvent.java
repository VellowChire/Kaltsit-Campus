package com.taobao.phenix.intf.event;

import com.taobao.phenix.intf.PhenixTicket;

/* JADX INFO: loaded from: classes6.dex */
public class FailPhenixEvent extends PhenixEvent {
    public int httpCode;
    public String httpMessage;
    public int resultCode;

    public FailPhenixEvent(PhenixTicket phenixTicket) {
        super(phenixTicket);
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public void setResultCode(int i) {
        this.resultCode = i;
    }

    public void setHttpCode(int i) {
        this.httpCode = i;
    }

    public void setHttpMessage(String str) {
        this.httpMessage = str;
    }
}

package com.taobao.android;

import com.taobao.phenix.intf.PhenixTicket;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixTicketAdapter implements AliImageTicketInterface {
    private final PhenixTicket mPhenixTicket;

    public PhenixTicketAdapter(PhenixTicket phenixTicket) {
        this.mPhenixTicket = phenixTicket;
    }

    public void setUrl(String u) {
        this.mPhenixTicket.setUrl(u);
    }

    public boolean isDone() {
        return this.mPhenixTicket.isDone();
    }

    public void setDone(boolean done) {
        this.mPhenixTicket.setDone(done);
    }

    public boolean theSame(String anotherUrl) {
        return this.mPhenixTicket.theSame(anotherUrl);
    }

    public boolean isDownloading() {
        return this.mPhenixTicket.isDownloading();
    }

    @Override // com.taobao.android.AliImageTicketInterface
    public boolean cancel() {
        return this.mPhenixTicket.cancel();
    }
}

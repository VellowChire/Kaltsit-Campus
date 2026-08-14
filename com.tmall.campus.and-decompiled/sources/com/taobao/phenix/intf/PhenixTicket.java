package com.taobao.phenix.intf;

import com.taobao.rxm.request.RequestContext;

/* JADX INFO: loaded from: classes6.dex */
public class PhenixTicket {
    public RequestContext mRequestContext;
    public String url = "";
    public boolean done = false;

    public PhenixTicket(RequestContext requestContext) {
        this.mRequestContext = requestContext;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public boolean isDone() {
        return this.done;
    }

    public void setDone(boolean z) {
        this.done = z;
        if (z) {
            this.mRequestContext = null;
        }
    }

    public boolean theSame(String str) {
        String str2 = this.url;
        return str2 != null && str2.compareToIgnoreCase(str) == 0;
    }

    public boolean isDownloading() {
        RequestContext requestContext = this.mRequestContext;
        return (requestContext == null || requestContext.isCancelledInMultiplex()) ? false : true;
    }

    public boolean cancel() {
        RequestContext requestContext;
        synchronized (this) {
            requestContext = this.mRequestContext;
            this.mRequestContext = null;
        }
        if (requestContext == null) {
            return false;
        }
        requestContext.cancel();
        return false;
    }
}

package com.taobao.android.dinamicx.util;

import android.content.Context;
import com.taobao.android.dinamicx.DinamicXEngine;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class DXttid {
    private boolean init;
    private boolean isGp;
    private String ttid;

    private DXttid() {
        this.isGp = false;
        this.ttid = BiddingConst.ADN_ID.OTHER;
        this.init = false;
    }

    public static class DXttidHolder {
        private static final DXttid INSTANCE = new DXttid();

        private DXttidHolder() {
        }
    }

    public static DXttid getInstance() {
        return DXttidHolder.INSTANCE;
    }

    public void init() {
        Context applicationContext = DinamicXEngine.getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        int identifier = applicationContext.getResources().getIdentifier("ttid", "string", applicationContext.getPackageName());
        if (identifier <= 0) {
            this.ttid = BiddingConst.ADN_ID.OTHER;
            this.isGp = false;
            this.init = true;
        } else {
            String string = applicationContext.getString(identifier);
            this.ttid = string;
            this.isGp = "212200".equals(string);
            this.init = true;
        }
    }

    public boolean isGp() {
        if (!this.init) {
            init();
        }
        return this.isGp;
    }

    public String getTtid() {
        if (!this.init) {
            init();
        }
        return this.ttid;
    }
}

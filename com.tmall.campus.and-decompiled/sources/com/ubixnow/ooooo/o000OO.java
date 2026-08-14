package com.ubixnow.ooooo;

/* JADX INFO: compiled from: BaseAdBean.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class o000OO {
    public abstract void destroy();

    public int getIntegerValue(String str) {
        try {
            return (int) Double.parseDouble(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public void notifyClick() {
    }

    public void notifyLoss(o00O00 o00o00) {
    }

    public void notifyShow() {
    }

    public void notifyWin(o00O00 o00o00) {
    }

    public void showLog(String str, String str2) {
        oO00o00O.OooO0O0(str, str2);
    }
}

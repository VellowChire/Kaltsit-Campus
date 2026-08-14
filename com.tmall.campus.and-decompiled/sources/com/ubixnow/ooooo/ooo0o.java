package com.ubixnow.ooooo;

/* JADX INFO: compiled from: ConnectErrorException.java */
/* JADX INFO: loaded from: classes8.dex */
public class ooo0o extends Exception {
    private int OooO00o;

    public ooo0o(String str) {
        super(str);
        this.OooO00o = 30000;
    }

    public int OooO00o() {
        return this.OooO00o;
    }

    public ooo0o(String str, String str2) {
        super(str);
        try {
            this.OooO00o = Integer.parseInt(str2);
        } catch (NumberFormatException unused) {
            this.OooO00o = 0;
        }
    }

    public ooo0o(Throwable th) {
        super(th);
    }
}

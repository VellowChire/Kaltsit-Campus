package com.ubixnow.ooooo;

import com.ubixnow.ooooo.AbstractC23651n;
import com.ubixnow.ooooo.InterfaceRunnableC23658s;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: logTask.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O0OOOo extends AbstractC23651n {
    private final String OooO0o;
    private final String OooO0oO;

    public o0O0OOOo(String str, String str2) {
        super(AbstractC23651n.OooO0O0.Post);
        this.OooO0o = str;
        this.OooO0oO = str2;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public InterfaceRunnableC23658s.OooO00o OooO00o() {
        return InterfaceRunnableC23658s.OooO00o.ADD_NEW;
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public void OooO0O0(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public byte[] OooO0OO() {
        return this.OooO0o.getBytes();
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public String OooO0Oo() throws Exception {
        return this.OooO0oO;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public String getName() {
        return getClass().getSimpleName();
    }
}

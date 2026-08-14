package com.ubixnow.ooooo;

import com.ubixnow.ooooo.AbstractC23651n;
import com.ubixnow.ooooo.InterfaceRunnableC23658s;
import com.ubixnow.ooooo.o0OO000;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: MaterialRealtimeTask.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O0O0Oo extends AbstractC23651n {
    private o0OOo000 OooO0o;

    public o0O0O0Oo(o0OOo000 o0ooo000) {
        super(AbstractC23651n.OooO0O0.Post);
        this.OooO0o = o0ooo000;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public InterfaceRunnableC23658s.OooO00o OooO00o() {
        return InterfaceRunnableC23658s.OooO00o.ADD_NEW;
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public void OooO0O0(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty("Content-Type", "application/x-protobuf");
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public byte[] OooO0OO() {
        return oO0o0o.OooO00o(this.OooO0o);
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public String OooO0Oo() throws Exception {
        String str = o0OO000.OooO00o.OooO0O0 + o0OO000.OooO00o.OooOOO;
        oO00o00O.OooO0O0("------MaterialRealtimeTask", "url " + str);
        return str;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public String getName() {
        return getClass().getSimpleName();
    }
}

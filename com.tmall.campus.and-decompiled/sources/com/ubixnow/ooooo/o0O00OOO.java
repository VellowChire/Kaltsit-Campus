package com.ubixnow.ooooo;

import com.ubixnow.core.api.UMNAdConfig;
import com.ubixnow.ooooo.AbstractC23651n;
import com.ubixnow.ooooo.InterfaceRunnableC23658s;
import com.ubixnow.ooooo.o0OO000;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: InitConfigTask.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O00OOO extends AbstractC23651n {
    private final UMNAdConfig OooO0o;

    public o0O00OOO(UMNAdConfig uMNAdConfig) {
        super(AbstractC23651n.OooO0O0.Get);
        this.OooO0o = uMNAdConfig;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public InterfaceRunnableC23658s.OooO00o OooO00o() {
        return InterfaceRunnableC23658s.OooO00o.REPLACE_OLD;
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public void OooO0O0(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty("Content-Type", "application/x-protobuf");
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public byte[] OooO0OO() {
        return null;
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public String OooO0Oo() throws Exception {
        String str = o0OO000.OooO00o.OooO00o + String.format(o0OO000.OooO00o.OooOO0, o0000O0.OooO0O0, this.OooO0o.appId);
        oO00o00O.OooO0OO("---InitConfigTask: ", "initUrl: " + str);
        return str;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public String getName() {
        return getClass().getSimpleName();
    }
}

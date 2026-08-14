package com.ubixnow.ooooo;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.core.api.UMNAdManager;
import com.ubixnow.ooooo.AbstractC23651n;
import com.ubixnow.ooooo.InterfaceRunnableC23658s;
import com.ubixnow.ooooo.o0OO000;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: MaterialWlistTask.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0O0OO0 extends AbstractC23651n {
    public o0O0OO0() {
        super(AbstractC23651n.OooO0O0.Post);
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
        oO0Oo oo0oo = new oO0Oo();
        oo0oo.OooO0Oo = UMNAdManager.getInstance().mConfig.appId;
        oo0oo.OooO0OO = o0000O0.OooO0O0;
        oO00o00O.OooO0O0("------MaterialWlistProcessor", "appId " + oo0oo.OooO0Oo + TextNode.PADDING_TEXT + oo0oo.OooO0OO);
        return oO0o0o.OooO00o(oo0oo);
    }

    @Override // com.ubixnow.ooooo.AbstractC23651n
    public String OooO0Oo() throws Exception {
        String str = o0OO000.OooO00o.OooO0O0 + o0OO000.OooO00o.OooOO0o;
        oO00o00O.OooO0O0("------MaterialWlistProcessor", "url " + str);
        return str;
    }

    @Override // com.ubixnow.ooooo.InterfaceRunnableC23658s
    public String getName() {
        return getClass().getSimpleName();
    }
}

package com.heytap.mcssdk.p838d;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.p837c.C12354a;
import com.heytap.mcssdk.p840f.C12363a;
import com.heytap.mcssdk.p840f.C12365c;
import com.heytap.msp.push.mode.BaseMode;

/* JADX INFO: renamed from: com.heytap.mcssdk.d.a */
/* JADX INFO: loaded from: classes4.dex */
public class C12356a extends AbstractC12358c {
    @Override // com.heytap.mcssdk.p838d.InterfaceC12359d
    /* JADX INFO: renamed from: a */
    public BaseMode mo55986a(Context context, int i, Intent intent) {
        if (4105 == i) {
            return m55987a(intent);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public BaseMode m55987a(Intent intent) {
        try {
            C12354a c12354a = new C12354a();
            c12354a.m55934a(Integer.parseInt(C12363a.m55996b(intent.getStringExtra("command"))));
            c12354a.m55936b(Integer.parseInt(C12363a.m55996b(intent.getStringExtra("code"))));
            c12354a.m55939e(C12363a.m55996b(intent.getStringExtra("content")));
            c12354a.m55935a(C12363a.m55996b(intent.getStringExtra("appKey")));
            c12354a.m55937b(C12363a.m55996b(intent.getStringExtra("appSecret")));
            c12354a.m55941f(C12363a.m55996b(intent.getStringExtra("appPackage")));
            C12365c.m55999b("OnHandleIntent-message:" + c12354a.toString());
            return c12354a;
        } catch (Exception e) {
            C12365c.m55999b("OnHandleIntent--" + e.getMessage());
            return null;
        }
    }
}

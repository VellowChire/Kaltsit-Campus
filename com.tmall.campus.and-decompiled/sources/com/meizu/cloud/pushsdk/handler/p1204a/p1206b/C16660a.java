package com.meizu.cloud.pushsdk.handler.p1204a.p1206b;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.AbstractC16656a;
import com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16664b;
import com.meizu.cloud.pushsdk.handler.p1204a.p1207c.C16669g;
import com.meizu.cloud.pushsdk.notification.InterfaceC16700c;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.platform.p1214a.C16725b;
import com.meizu.cloud.pushsdk.util.C16734a;
import com.meizu.cloud.pushsdk.util.C16737d;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import java.io.File;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.b.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16660a extends AbstractC16657a<C16669g> {
    public C16660a(Context context, AbstractC16656a abstractC16656a) {
        super(context, abstractC16656a);
    }

    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    public int mo72983a() {
        return 65536;
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo72955b(C16669g c16669g) {
        C16737d.m73379b(m72963d(), m72963d().getPackageName(), c16669g.m73071d().m73010b().m73063d(), c16669g.m73071d().m73010b().m73056a(), c16669g.m73071d().m73010b().m73065e(), c16669g.m73071d().m73010b().m73059b());
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo72946a(C16669g c16669g, InterfaceC16700c interfaceC16700c) {
        String str;
        String message;
        String str2;
        DebugLogger.flush();
        String strM73056a = c16669g.m73071d().m73010b().m73056a();
        String strM73063d = c16669g.m73071d().m73010b().m73063d();
        if (Build.VERSION.SDK_INT >= 29) {
            str = MzSystemUtils.getDocumentsPath(m72963d()) + "/pushSdktmp/" + strM73056a + "_" + strM73063d + ".zip";
        } else {
            str = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/pushSdktmp/" + strM73056a + "_" + strM73063d + ".zip";
        }
        File file = null;
        try {
            new C16661b(str).m72993a(c16669g.m73070c());
            File file2 = new File(str);
            message = null;
            file = file2;
        } catch (Exception e) {
            message = e.getMessage();
            DebugLogger.m72305e("AbstractMessageHandler", "zip error message " + message);
        }
        if (file != null && file.length() / 1024 > c16669g.m73068a()) {
            message = "the upload file exceeds the max size";
        } else if (c16669g.m73069b() && !C16734a.m73321b(m72963d())) {
            message = "current network not allowed upload log file";
        }
        C16585c<String> c16585cM73228a = C16725b.m73227a(m72963d()).m73228a(c16669g.m73071d().m73010b().m73056a(), c16669g.m73071d().m73010b().m73063d(), message, file);
        if (c16585cM73228a != null && c16585cM73228a.m72545b()) {
            if (file != null) {
                file.delete();
            }
            DebugLogger.m72305e("AbstractMessageHandler", "upload success " + c16585cM73228a.m72543a());
            return;
        }
        if (c16585cM73228a != null) {
            str2 = "upload error code " + c16585cM73228a.m72546c() + c16585cM73228a.m72543a();
        } else {
            str2 = "upload error";
        }
        DebugLogger.m72307i("AbstractMessageHandler", str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0027  */
    @Override // com.meizu.cloud.pushsdk.handler.InterfaceC16690c
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo72985a(Intent intent) {
        int iM73000a;
        DebugLogger.m72307i("AbstractMessageHandler", "start LogUploadMessageHandler match");
        String stringExtra = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
        if (!TextUtils.isEmpty(stringExtra)) {
            C16664b c16664bM73006a = C16664b.m73006a(stringExtra);
            iM73000a = c16664bM73006a.m73007a() != null ? c16664bM73006a.m73007a().m73000a() : 0;
        }
        return PushConstants.MZ_PUSH_ON_MESSAGE_ACTION.equals(intent.getAction()) && "2".equals(String.valueOf(iM73000a));
    }

    @Override // com.meizu.cloud.pushsdk.handler.p1204a.AbstractC16657a
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public C16669g mo72959c(Intent intent) {
        String stringExtra = intent.getStringExtra(PushConstants.MZ_PUSH_CONTROL_MESSAGE);
        String stringExtra2 = intent.getStringExtra(PushConstants.EXTRA_APP_PUSH_SEQ_ID);
        return new C16669g(intent.getStringExtra(PushConstants.MZ_PUSH_PRIVATE_MESSAGE), stringExtra, intent.getStringExtra(PushConstants.MZ_PUSH_MESSAGE_STATISTICS_IMEI_KEY), stringExtra2);
    }
}

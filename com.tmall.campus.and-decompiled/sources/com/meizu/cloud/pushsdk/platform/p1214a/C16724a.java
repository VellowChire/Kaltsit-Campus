package com.meizu.cloud.pushsdk.platform.p1214a;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.p1186c.C16582a;
import com.meizu.cloud.pushsdk.p1186c.p1187a.C16585c;
import com.meizu.cloud.pushsdk.platform.C16726b;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;
import java.io.File;
import java.util.LinkedHashMap;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.platform.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16724a {

    /* JADX INFO: renamed from: a */
    public String f62111a;

    /* JADX INFO: renamed from: b */
    public String f62112b;

    /* JADX INFO: renamed from: c */
    public String f62113c;

    /* JADX INFO: renamed from: d */
    public String f62114d;

    /* JADX INFO: renamed from: e */
    public String f62115e;

    /* JADX INFO: renamed from: f */
    public String f62116f;

    /* JADX INFO: renamed from: g */
    public String f62117g;

    /* JADX INFO: renamed from: h */
    public String f62118h;

    /* JADX INFO: renamed from: i */
    public String f62119i;

    /* JADX INFO: renamed from: j */
    public String f62120j;

    /* JADX INFO: renamed from: k */
    public String f62121k;

    /* JADX INFO: renamed from: l */
    public String f62122l;

    /* JADX INFO: renamed from: m */
    public String f62123m;

    /* JADX INFO: renamed from: n */
    public String f62124n;

    /* JADX INFO: renamed from: o */
    public String f62125o;

    public C16724a(Context context) {
        this.f62111a = "https://api-push.meizu.com/garcia/api/client/";
        this.f62112b = this.f62111a + "message/registerPush";
        this.f62113c = this.f62111a + "message/unRegisterPush";
        this.f62114d = this.f62111a + "advance/unRegisterPush";
        this.f62115e = this.f62111a + "message/getRegisterSwitch";
        this.f62116f = this.f62111a + "message/changeRegisterSwitch";
        this.f62117g = this.f62111a + "message/changeAllSwitch";
        this.f62118h = this.f62111a + "message/subscribeTags";
        this.f62119i = this.f62111a + "message/unSubscribeTags";
        this.f62120j = this.f62111a + "message/unSubAllTags";
        this.f62121k = this.f62111a + "message/getSubTags";
        this.f62122l = this.f62111a + "message/subscribeAlias";
        this.f62123m = this.f62111a + "message/unSubscribeAlias";
        this.f62124n = this.f62111a + "message/getSubAlias";
        this.f62125o = this.f62111a + "advance/changeRegisterSwitch";
        C16582a.m72451a();
        if (MzSystemUtils.isOverseas()) {
            this.f62111a = "https://api-push.in.meizu.com/garcia/api/client/";
            this.f62112b = this.f62111a + "message/registerPush";
            this.f62113c = this.f62111a + "message/unRegisterPush";
            this.f62114d = this.f62111a + "advance/unRegisterPush";
            this.f62115e = this.f62111a + "message/getRegisterSwitch";
            this.f62116f = this.f62111a + "message/changeRegisterSwitch";
            this.f62117g = this.f62111a + "message/changeAllSwitch";
            this.f62118h = this.f62111a + "message/subscribeTags";
            this.f62119i = this.f62111a + "message/unSubscribeTags";
            this.f62120j = this.f62111a + "message/unSubAllTags";
            this.f62121k = this.f62111a + "message/getSubTags";
            this.f62122l = this.f62111a + "message/subscribeAlias";
            this.f62123m = this.f62111a + "message/unSubscribeAlias";
            this.f62124n = this.f62111a + "message/getSubAlias";
            this.f62125o = this.f62111a + "advance/changeRegisterSwitch";
        }
    }

    /* JADX INFO: renamed from: a */
    public C16585c m73215a(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put("deviceId", str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "register post map " + linkedHashMap2);
        return C16582a.m72452b(this.f62112b).m72539a(linkedHashMap2).m72540a().m72460a();
    }

    /* JADX INFO: renamed from: a */
    public C16585c m73216a(String str, String str2, String str3, int i, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("msgType", String.valueOf(i));
        linkedHashMap.put("subSwitch", z ? "1" : "0");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", this.f62116f + " switchPush post map " + linkedHashMap2);
        return C16582a.m72452b(this.f62116f).m72539a(linkedHashMap2).m72540a().m72460a();
    }

    /* JADX INFO: renamed from: a */
    public C16585c<String> m73217a(String str, String str2, String str3, File file) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(RemoteMessageConst.MSGID, str);
        linkedHashMap.put("deviceId", str2);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, "4a2ca769d79f4856bb3bd982d30de790"));
        if (!TextUtils.isEmpty(str3)) {
            linkedHashMap2.put(MediationConstant.KEY_ERROR_MSG, str3);
        }
        DebugLogger.m72307i("PushAPI", "uploadLogFile post map " + linkedHashMap2);
        return C16582a.m72453c("https://api-push.meizu.com/garcia/api/client/log/upload").m72520a(linkedHashMap2).m72519a("logFile", file).m72521a().m72460a();
    }

    /* JADX INFO: renamed from: a */
    public C16585c m73218a(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put(C5735bn.f21301l, str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "subScribeTags post map " + linkedHashMap2);
        return C16582a.m72452b(this.f62118h).m72539a(linkedHashMap2).m72540a().m72460a();
    }

    /* JADX INFO: renamed from: a */
    public C16585c m73219a(String str, String str2, String str3, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("subSwitch", z ? "1" : "0");
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", this.f62117g + " switchPush post map " + linkedHashMap2);
        return C16582a.m72452b(this.f62117g).m72539a(linkedHashMap2).m72540a().m72460a();
    }

    /* JADX INFO: renamed from: b */
    public C16585c m73220b(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put("deviceId", str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "unregister post map " + linkedHashMap2);
        return C16582a.m72450a(this.f62113c).m72505a(linkedHashMap2).m72506a().m72460a();
    }

    /* JADX INFO: renamed from: b */
    public C16585c m73221b(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put(C5735bn.f21301l, str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "subScribeTags post map " + linkedHashMap2);
        return C16582a.m72452b(this.f62119i).m72539a(linkedHashMap2).m72540a().m72460a();
    }

    /* JADX INFO: renamed from: c */
    public C16585c m73222c(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "checkPush post map " + linkedHashMap2);
        return C16582a.m72450a(this.f62115e).m72505a(linkedHashMap2).m72506a().m72460a();
    }

    /* JADX INFO: renamed from: c */
    public C16585c m73223c(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put("appKey", str2);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("alias", str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "subScribeTags post map " + linkedHashMap2);
        return C16582a.m72452b(this.f62122l).m72539a(linkedHashMap2).m72540a().m72460a();
    }

    /* JADX INFO: renamed from: d */
    public C16585c m73224d(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "subScribeAllTags post map " + linkedHashMap2);
        return C16582a.m72452b(this.f62120j).m72539a(linkedHashMap2).m72540a().m72460a();
    }

    /* JADX INFO: renamed from: d */
    public C16585c m73225d(String str, String str2, String str3, String str4) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        linkedHashMap.put("alias", str4);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "subScribeTags post map " + linkedHashMap2);
        return C16582a.m72452b(this.f62123m).m72539a(linkedHashMap2).m72540a().m72460a();
    }

    /* JADX INFO: renamed from: e */
    public C16585c m73226e(String str, String str2, String str3) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appId", str);
        linkedHashMap.put(PushConstants.KEY_PUSH_ID, str3);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        linkedHashMap2.put("sign", C16726b.m73246a(linkedHashMap, str2));
        DebugLogger.m72307i("PushAPI", "checkPush post map " + linkedHashMap2);
        return C16582a.m72450a(this.f62121k).m72505a(linkedHashMap2).m72506a().m72460a();
    }
}

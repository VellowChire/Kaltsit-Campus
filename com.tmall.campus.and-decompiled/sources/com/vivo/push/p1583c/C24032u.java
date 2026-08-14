package com.vivo.push.p1583c;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.C24045e;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.UPSNotificationMessage;
import com.vivo.push.p1582b.C23992p;
import com.vivo.push.p1582b.C24000x;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24078p;
import com.vivo.push.util.C24088z;
import com.vivo.push.util.NotifyAdapterUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.vivo.push.c.u */
/* JADX INFO: compiled from: OnNotificationClickTask.java */
/* JADX INFO: loaded from: classes8.dex */
final class C24032u extends AbstractC24036y {
    public C24032u(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    @Override // com.vivo.push.AbstractRunnableC24052l
    /* JADX INFO: renamed from: a */
    public final void mo83440a(AbstractC24057o abstractC24057o) {
        C23992p c23992p = (C23992p) abstractC24057o;
        InsideNotificationItem insideNotificationItemM83425f = c23992p.m83425f();
        if (insideNotificationItemM83425f == null) {
            C24077o.m83645d("OnNotificationClickTask", "current notification item is null");
            return;
        }
        UPSNotificationMessage uPSNotificationMessageM83648a = C24078p.m83648a(insideNotificationItemM83425f);
        boolean zEquals = this.f75759a.getPackageName().equals(c23992p.m83423d());
        if (zEquals) {
            NotifyAdapterUtil.cancelNotify(this.f75759a);
        }
        if (zEquals) {
            C24000x c24000x = new C24000x(1030L);
            HashMap<String, String> map = new HashMap<>();
            map.put("type", "2");
            map.put("messageID", String.valueOf(c23992p.m83424e()));
            map.put("platform", this.f75759a.getPackageName());
            Context context = this.f75759a;
            String strM83687b = C24088z.m83687b(context, context.getPackageName());
            if (!TextUtils.isEmpty(strM83687b)) {
                map.put("remoteAppId", strM83687b);
            }
            c24000x.m83438a(map);
            C24045e.m83498a().m83515a(c24000x);
            C24077o.m83645d("OnNotificationClickTask", "notification is clicked by skip type[" + uPSNotificationMessageM83648a.getSkipType() + "]");
            int skipType = uPSNotificationMessageM83648a.getSkipType();
            if (skipType == 1) {
                new Thread(new RunnableC24033v(this, this.f75759a, uPSNotificationMessageM83648a.getParams())).start();
                return;
            }
            if (skipType == 2) {
                String skipContent = uPSNotificationMessageM83648a.getSkipContent();
                if (!skipContent.startsWith("http://") && !skipContent.startsWith("https://")) {
                    C24077o.m83632a("OnNotificationClickTask", "url not legal");
                    return;
                }
                Uri uri = Uri.parse(skipContent);
                Intent intent = new Intent("android.intent.action.VIEW", uri);
                intent.setFlags(268435456);
                m83471b(intent, uPSNotificationMessageM83648a.getParams());
                try {
                    this.f75759a.startActivity(intent);
                    return;
                } catch (Exception unused) {
                    C24077o.m83632a("OnNotificationClickTask", "startActivity error : ".concat(String.valueOf(uri)));
                    return;
                }
            }
            if (skipType == 3 || skipType == 4) {
                String skipContent2 = uPSNotificationMessageM83648a.getSkipContent();
                try {
                    Intent uri2 = Intent.parseUri(skipContent2, 1);
                    String str = uri2.getPackage();
                    if (!TextUtils.isEmpty(str) && !this.f75759a.getPackageName().equals(str)) {
                        C24077o.m83632a("OnNotificationClickTask", "open activity error : local pkgName is " + this.f75759a.getPackageName() + "; but remote pkgName is " + uri2.getPackage());
                        return;
                    }
                    String packageName = uri2.getComponent() == null ? null : uri2.getComponent().getPackageName();
                    if (!TextUtils.isEmpty(packageName) && !this.f75759a.getPackageName().equals(packageName)) {
                        C24077o.m83632a("OnNotificationClickTask", "open activity component error : local pkgName is " + this.f75759a.getPackageName() + "; but remote pkgName is " + uri2.getPackage());
                        return;
                    }
                    uri2.setSelector(null);
                    uri2.setPackage(this.f75759a.getPackageName());
                    uri2.addFlags(335544320);
                    m83471b(uri2, uPSNotificationMessageM83648a.getParams());
                    ActivityInfo activityInfoResolveActivityInfo = uri2.resolveActivityInfo(this.f75759a.getPackageManager(), 65536);
                    if (activityInfoResolveActivityInfo != null && !activityInfoResolveActivityInfo.exported) {
                        C24077o.m83632a("OnNotificationClickTask", "activity is not exported : " + activityInfoResolveActivityInfo.toString());
                        return;
                    }
                    this.f75759a.startActivity(uri2);
                    return;
                } catch (Exception e) {
                    C24077o.m83633a("OnNotificationClickTask", "open activity error : ".concat(String.valueOf(skipContent2)), e);
                    return;
                }
            }
            C24077o.m83632a("OnNotificationClickTask", "illegitmacy skip type error : " + uPSNotificationMessageM83648a.getSkipType());
            return;
        }
        C24077o.m83632a("OnNotificationClickTask", "notify is " + uPSNotificationMessageM83648a + " ; isMatch is " + zEquals);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static Intent m83471b(Intent intent, Map<String, String> map) {
        if (map != null && map.entrySet() != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null && entry.getKey() != null) {
                    intent.putExtra(entry.getKey(), entry.getValue());
                }
            }
        }
        return intent;
    }
}

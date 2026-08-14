package com.vivo.push.p1583c;

import android.text.TextUtils;
import android.util.Base64;
import com.vivo.push.AbstractC24057o;
import com.vivo.push.AbstractRunnableC24052l;
import com.vivo.push.C24045e;
import com.vivo.push.sdk.PushMessageCallback;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24082t;
import java.security.PublicKey;

/* JADX INFO: renamed from: com.vivo.push.c.y */
/* JADX INFO: compiled from: OnReceiveTask.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC24036y extends AbstractRunnableC24052l {

    /* JADX INFO: renamed from: b */
    protected PushMessageCallback f75710b;

    public AbstractC24036y(AbstractC24057o abstractC24057o) {
        super(abstractC24057o);
    }

    /* JADX INFO: renamed from: a */
    public final void m83473a(PushMessageCallback pushMessageCallback) {
        this.f75710b = pushMessageCallback;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m83474a(PublicKey publicKey, String str, String str2) {
        if (!C24045e.m83498a().m83531d()) {
            C24077o.m83645d("OnVerifyCallBackCommand", "vertify is not support , vertify is ignore");
            return true;
        }
        if (publicKey == null) {
            C24077o.m83645d("OnVerifyCallBackCommand", "vertify key is null");
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            C24077o.m83645d("OnVerifyCallBackCommand", "contentTag is null");
            return false;
        }
        if (!TextUtils.isEmpty(str2)) {
            try {
                C24077o.m83645d("OnVerifyCallBackCommand", str.hashCode() + " = " + str2);
                if (C24082t.m83667a(str.getBytes("UTF-8"), publicKey, Base64.decode(str2, 2))) {
                    C24077o.m83645d("OnVerifyCallBackCommand", "vertify id is success");
                    return true;
                }
                C24077o.m83645d("OnVerifyCallBackCommand", "vertify fail srcDigest is ".concat(str));
                C24077o.m83644c(this.f75759a, "vertify fail srcDigest is ".concat(str));
                return false;
            } catch (Exception e) {
                e.printStackTrace();
                C24077o.m83645d("OnVerifyCallBackCommand", "vertify exception");
                return false;
            }
        }
        C24077o.m83645d("OnVerifyCallBackCommand", "vertify id is null");
        return false;
    }
}

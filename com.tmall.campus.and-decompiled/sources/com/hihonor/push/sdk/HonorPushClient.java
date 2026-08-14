package com.hihonor.push.sdk;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class HonorPushClient {

    /* JADX INFO: renamed from: a */
    public static final HonorPushClient f52640a = new HonorPushClient();

    public static HonorPushClient getInstance() {
        return f52640a;
    }

    public boolean checkSupportHonorPush(Context context) {
        return C12404l.f52696e.m56065a(context);
    }

    public void deletePushToken(HonorPushCallback<Void> honorPushCallback) {
        C12404l c12404l = C12404l.f52696e;
        c12404l.m56064a(new RunnableC12392g(c12404l, honorPushCallback), honorPushCallback);
    }

    public void getNotificationCenterStatus(HonorPushCallback<Boolean> honorPushCallback) {
        C12404l c12404l = C12404l.f52696e;
        c12404l.m56064a(new RunnableC12395h(c12404l, honorPushCallback), honorPushCallback);
    }

    public void getPushToken(HonorPushCallback<String> honorPushCallback) {
        C12404l c12404l = C12404l.f52696e;
        c12404l.m56064a(new RunnableC12389f(c12404l, honorPushCallback, false), honorPushCallback);
    }

    public void getUnReadMessageBox(HonorPushCallback<List<HonorPushDataMsg>> honorPushCallback) {
        C12404l c12404l = C12404l.f52696e;
        c12404l.m56064a(new RunnableC12402k(c12404l, honorPushCallback), honorPushCallback);
    }

    public void init(Context context, boolean z) {
        C12404l c12404l = C12404l.f52696e;
        C12424v c12424v = new C12424v();
        c12424v.f52738a = context.getApplicationContext();
        c12424v.f52739b = z;
        C12378b1.m56043a(new RunnableC12386e(c12404l, c12424v));
    }

    public void turnOffNotificationCenter(HonorPushCallback<Void> honorPushCallback) {
        C12404l c12404l = C12404l.f52696e;
        c12404l.m56064a(new RunnableC12400j(c12404l, honorPushCallback), honorPushCallback);
    }

    public void turnOnNotificationCenter(HonorPushCallback<Void> honorPushCallback) {
        C12404l c12404l = C12404l.f52696e;
        c12404l.m56064a(new RunnableC12398i(c12404l, honorPushCallback), honorPushCallback);
    }
}

package com.vivo.push;

import android.content.Context;
import com.vivo.push.p1582b.C23982f;
import com.vivo.push.util.VivoPushException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class PushClient {
    public static final String DEFAULT_REQUEST_ID = "1";
    private static volatile PushClient sPushClient;

    private PushClient(Context context) {
        C24045e.m83498a().m83512a(context);
    }

    public static synchronized PushClient getInstance(Context context) {
        try {
            if (sPushClient == null) {
                sPushClient = new PushClient(context.getApplicationContext());
            }
        } catch (Throwable th) {
            throw th;
        }
        return sPushClient;
    }

    public void initialize() {
        C24045e.m83498a().m83515a(new C23982f());
    }

    public void checkManifest() throws VivoPushException {
        C24045e.m83498a().m83523b();
    }

    private void checkParam(String str) {
        if (str == null) {
            throw new IllegalArgumentException("PushManager String param should not be ".concat(String.valueOf(str)));
        }
    }

    public void bindAlias(String str, IPushActionListener iPushActionListener) {
        checkParam(str);
        C24045e.m83498a().m83519a(str, iPushActionListener);
    }

    public void unBindAlias(String str, IPushActionListener iPushActionListener) {
        checkParam(str);
        C24045e.m83498a().m83526b(str, iPushActionListener);
    }

    public void turnOnPush(IPushActionListener iPushActionListener) {
        C24045e.m83498a().m83514a(iPushActionListener);
    }

    public void turnOffPush(IPushActionListener iPushActionListener) {
        C24045e.m83498a().m83524b(iPushActionListener);
    }

    public String getAlias() {
        return C24045e.m83498a().m83537j();
    }

    public String getRegId() {
        return C24045e.m83498a().m83533f();
    }

    public String getVersion() {
        return "3.4.0.0";
    }

    public void setTopic(String str, IPushActionListener iPushActionListener) {
        ArrayList<String> arrayList = new ArrayList<>(1);
        arrayList.add(str);
        C24045e.m83498a().m83520a(arrayList, iPushActionListener);
    }

    public void delTopic(String str, IPushActionListener iPushActionListener) {
        ArrayList<String> arrayList = new ArrayList<>(1);
        arrayList.add(str);
        C24045e.m83498a().m83527b(arrayList, iPushActionListener);
    }

    public List<String> getTopics() {
        return C24045e.m83498a().m83529c();
    }

    public void setSystemModel(boolean z) {
        C24045e.m83498a().m83522a(z);
    }

    public boolean isSupport() {
        return C24045e.m83498a().m83531d();
    }
}

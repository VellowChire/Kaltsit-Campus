package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.eb */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24268eb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f76474a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24267ea f76475a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f76476a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f76477b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f76478c;

    public RunnableC24268eb(C24267ea c24267ea, String str, Context context, String str2, String str3) {
        this.f76475a = c24267ea;
        this.f76476a = str;
        this.f76474a = context;
        this.f76477b = str2;
        this.f76478c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        String str;
        String str2;
        Context context2;
        String str3;
        String str4;
        C24267ea c24267ea;
        Context context3;
        C24267ea c24267ea2;
        EnumC24269ec enumC24269ec;
        Context context4;
        if (TextUtils.isEmpty(this.f76476a)) {
            context = this.f76474a;
            str = "null";
            str2 = "A receive a incorrect message with empty info";
        } else {
            try {
                C24262dw.m84651a(this.f76474a, this.f76476a, 1001, "get message");
                JSONObject jSONObject = new JSONObject(this.f76476a);
                String strOptString = jSONObject.optString("action");
                String strOptString2 = jSONObject.optString("awakened_app_packagename");
                String strOptString3 = jSONObject.optString("awake_app_packagename");
                String strOptString4 = jSONObject.optString("awake_app");
                String strOptString5 = jSONObject.optString("awake_type");
                int iOptInt = jSONObject.optInt("awake_foreground", 0);
                if (this.f76477b.equals(strOptString3) && this.f76478c.equals(strOptString4)) {
                    if (!TextUtils.isEmpty(strOptString5) && !TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4) && !TextUtils.isEmpty(strOptString2)) {
                        this.f76475a.m84690b(strOptString3);
                        this.f76475a.m84687a(strOptString4);
                        C24265dz c24265dz = new C24265dz();
                        c24265dz.m84666b(strOptString);
                        c24265dz.m84664a(strOptString2);
                        c24265dz.m84663a(iOptInt);
                        c24265dz.m84670d(this.f76476a);
                        if ("service".equals(strOptString5)) {
                            if (TextUtils.isEmpty(strOptString)) {
                                c24265dz.m84668c("com.xiaomi.mipush.sdk.PushMessageHandler");
                                c24267ea2 = this.f76475a;
                                enumC24269ec = EnumC24269ec.SERVICE_COMPONENT;
                                context4 = this.f76474a;
                            } else {
                                c24267ea2 = this.f76475a;
                                enumC24269ec = EnumC24269ec.SERVICE_ACTION;
                                context4 = this.f76474a;
                            }
                            c24267ea2.m84685a(enumC24269ec, context4, c24265dz);
                            return;
                        }
                        EnumC24269ec enumC24269ec2 = EnumC24269ec.ACTIVITY;
                        if (enumC24269ec2.f76484a.equals(strOptString5)) {
                            c24267ea = this.f76475a;
                            context3 = this.f76474a;
                        } else {
                            enumC24269ec2 = EnumC24269ec.PROVIDER;
                            if (enumC24269ec2.f76484a.equals(strOptString5)) {
                                c24267ea = this.f76475a;
                                context3 = this.f76474a;
                            } else {
                                context2 = this.f76474a;
                                str3 = this.f76476a;
                                str4 = "A receive a incorrect message with unknown type " + strOptString5;
                            }
                        }
                        c24267ea.m84685a(enumC24269ec2, context3, c24265dz);
                        return;
                    }
                    context2 = this.f76474a;
                    str3 = this.f76476a;
                    str4 = "A receive a incorrect message with empty type";
                    C24262dw.m84651a(context2, str3, 1008, str4);
                    return;
                }
                C24262dw.m84651a(this.f76474a, this.f76476a, 1008, "A receive a incorrect message with incorrect package info" + strOptString3);
                return;
            } catch (JSONException e) {
                AbstractC24090b.m83713a(e);
                context = this.f76474a;
                str = this.f76476a;
                str2 = "A meet a exception when receive the message";
            }
        }
        C24262dw.m84651a(context, str, 1008, str2);
    }
}

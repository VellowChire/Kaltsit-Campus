package com.baidu.oauth.sdkbqt.p233a.p234a;

import android.os.Looper;
import com.baidu.passbqt.http.HttpErrorException;
import com.baidu.passbqt.http.HttpResponseHandler;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.a.d */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerC5826d extends HttpResponseHandler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C5827f f21914a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f21915b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C5828g f21916c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ HashMap f21917d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ List f21918e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f21919f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ int f21920g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C5825a f21921h;

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    /* JADX INFO: renamed from: a */
    public void mo18712a() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC5826d(C5825a c5825a, Looper looper, boolean z, C5827f c5827f, String str, C5828g c5828g, HashMap map, List list, String str2, int i) {
        super(looper, z);
        this.f21921h = c5825a;
        this.f21914a = c5827f;
        this.f21915b = str;
        this.f21916c = c5828g;
        this.f21917d = map;
        this.f21918e = list;
        this.f21919f = str2;
        this.f21920g = i;
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    /* JADX INFO: renamed from: b */
    public void mo18715b() {
        this.f21914a.m18720b();
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    /* JADX INFO: renamed from: a */
    public void mo18713a(int i, String str, HashMap<String, String> map) {
        this.f21914a.m18718a(i, str, map);
    }

    @Override // com.baidu.passbqt.http.HttpResponseHandler
    /* JADX INFO: renamed from: a */
    public void mo18714a(Throwable th, String str) {
        if ((th instanceof HttpErrorException) && ((HttpErrorException) th).f22034a == 304) {
            this.f21921h.f21913c = false;
        }
        if (this.f21921h.f21913c) {
            this.f21921h.f21913c = false;
            this.f21921h.m18709a(this.f21915b, this.f21916c, this.f21917d, this.f21918e, this.f21919f, this.f21920g, this.f21914a);
        } else {
            this.f21921h.m18707a(this.f21914a, th, str);
        }
    }
}

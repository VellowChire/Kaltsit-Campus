package com.baidu.mobads.sdk.internal.p231a;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.tlog.protocol.Constants;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.a.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5693e implements InterfaceC5689a {

    /* JADX INFO: renamed from: a */
    private C5691c f21006a;

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    public Object handleEvent(String str, String str2, Object[] objArr) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m17882a(IAdInterListener iAdInterListener) {
        if (iAdInterListener != null) {
            this.f21006a = C5691c.m17873a(iAdInterListener, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17880a(Context context) {
        this.f21006a.m17875a("onAttach", context);
    }

    /* JADX INFO: renamed from: a */
    public void m17881a(@Nullable Bundle bundle) {
        this.f21006a.m17875a("onCreate", bundle);
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public View m17878a(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, Bundle bundle) {
        Object objM17875a = this.f21006a.m17875a("onCreateView", layoutInflater, viewGroup, bundle);
        if (objM17875a instanceof View) {
            return (View) objM17875a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m17884b(@Nullable Bundle bundle) {
        this.f21006a.m17875a(Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_CREATED, bundle);
    }

    /* JADX INFO: renamed from: a */
    public void m17879a() {
        this.f21006a.m17876a("onStart");
    }

    /* JADX INFO: renamed from: b */
    public void m17883b() {
        this.f21006a.m17876a("onResume");
    }

    /* JADX INFO: renamed from: c */
    public void m17885c() {
        this.f21006a.m17876a(MessageID.onPause);
    }

    /* JADX INFO: renamed from: d */
    public void m17886d() {
        this.f21006a.m17876a(MessageID.onStop);
    }

    /* JADX INFO: renamed from: e */
    public void m17887e() {
        this.f21006a.m17876a("onDestroyView");
    }

    /* JADX INFO: renamed from: f */
    public void m17888f() {
        this.f21006a.m17876a(MessageID.onDestroy);
    }

    /* JADX INFO: renamed from: g */
    public void m17889g() {
        this.f21006a.m17876a("onDetach");
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    @NonNull
    public IAdInterListener getDelegator() {
        return this.f21006a.getDelegator();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public void setTarget(Object obj) {
        this.f21006a.setTarget(obj);
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Object getTarget() {
        return this.f21006a.getTarget();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getType() {
        return this.f21006a.getType();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public int getCode() {
        return this.f21006a.getCode();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getMessage() {
        return this.f21006a.getMessage();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Map<String, Object> getData() {
        return this.f21006a.getData();
    }
}

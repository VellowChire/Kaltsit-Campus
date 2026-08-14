package com.baidu.mobads.sdk.internal.concrete;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.internal.p231a.C5691c;
import com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RVViewHolderDelegate extends RecyclerView.ViewHolder implements InterfaceC5689a {

    /* JADX INFO: renamed from: a */
    private final C5691c f21474a;

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    public Object handleEvent(String str, String str2, Object[] objArr) {
        return null;
    }

    public RVViewHolderDelegate(@NonNull IAdInterListener iAdInterListener, View view) {
        super(view);
        this.f21474a = C5691c.m17873a(iAdInterListener, this);
    }

    @Override // com.baidu.mobads.sdk.internal.p231a.InterfaceC5689a
    @NonNull
    public IAdInterListener getDelegator() {
        return this.f21474a.getDelegator();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public void setTarget(Object obj) {
        this.f21474a.setTarget(obj);
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Object getTarget() {
        return this.f21474a.getTarget();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getType() {
        return this.f21474a.getType();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public int getCode() {
        return this.f21474a.getCode();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public String getMessage() {
        return this.f21474a.getMessage();
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEvent
    public Map<String, Object> getData() {
        return this.f21474a.getData();
    }
}

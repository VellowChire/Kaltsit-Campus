package com.vivo.push.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.vivo.push.util.i */
/* JADX INFO: compiled from: DefaultNotifyLayoutAdapter.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24071i implements BaseNotifyLayoutAdapter {

    /* JADX INFO: renamed from: a */
    private Resources f75810a;

    /* JADX INFO: renamed from: b */
    private String f75811b;

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final void init(Context context) {
        this.f75811b = context.getPackageName();
        this.f75810a = context.getResources();
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getNotificationLayout() {
        return this.f75810a.getIdentifier("push_notify", DinamicConstant.DEFAULT_TEMPLATE_TYPE, this.f75811b);
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getSuitIconId() {
        Resources resources;
        String str;
        if (C24072j.f75818g) {
            resources = this.f75810a;
            str = "notify_icon_rom30";
        } else if (C24072j.f75817f) {
            resources = this.f75810a;
            str = "notify_icon_rom20";
        } else {
            resources = this.f75810a;
            str = "notify_icon";
        }
        return resources.getIdentifier(str, "id", this.f75811b);
    }

    @Override // com.vivo.push.util.BaseNotifyLayoutAdapter
    public final int getTitleColor() {
        int iIntValue;
        try {
            iIntValue = ((Integer) C24088z.m83678a("com.android.internal.R$color", "vivo_notification_title_text_color")).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue > 0) {
            return this.f75810a.getColor(iIntValue);
        }
        boolean z = C24072j.f75818g;
        if (z) {
            return -1;
        }
        if (!C24072j.f75817f) {
            return -16777216;
        }
        if (z) {
            return Color.parseColor("#ff999999");
        }
        return -1;
    }
}

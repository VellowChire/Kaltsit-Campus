package com.p1265qm.advlib.trdparty.identifier.bean;

import android.content.Context;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.utils.AppInfomation;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class FcDeviceInfo extends BaseDevice {
    public String exp;
    public String mep;
    public String scb;

    /* JADX INFO: renamed from: ss */
    public String f64446ss;

    /* JADX INFO: renamed from: vo */
    public String f64447vo;

    public FcDeviceInfo(String str) {
        this(C17346c.m75777k(), str, C17346c.f64365c);
    }

    public String getValue() {
        return getValue(this);
    }

    public void loadFcData(Context context) {
        this.f64446ss = AppInfomation.m75903o(context);
        this.scb = String.valueOf(AppInfomation.m75888h(context));
        this.f64447vo = AppInfomation.m75913t(context);
    }

    public FcDeviceInfo(Context context, String str) {
        this(context, str, C17346c.f64365c);
    }

    public FcDeviceInfo(Context context, String str, Map<String, Object> map) {
        super(context);
        this.f64447vo = "";
        this.act = str;
        setCp(map);
        loadFcData(context);
    }
}

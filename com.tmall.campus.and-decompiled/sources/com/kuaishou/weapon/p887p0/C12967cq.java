package com.kuaishou.weapon.p887p0;

import android.location.Location;
import android.net.wifi.WifiInfo;
import android.telephony.TelephonyManager;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.cq */
/* JADX INFO: loaded from: classes5.dex */
public class C12967cq {

    /* JADX INFO: renamed from: a */
    private C12968cr f54421a = new C12968cr();

    /* JADX INFO: renamed from: a */
    public JSONObject m58440a() {
        try {
            JSONObject jSONObject = new JSONObject();
            C12968cr c12968cr = new C12968cr();
            int iM58447a = c12968cr.m58447a(TelephonyManager.class, "getDeviceId", new Object[0]);
            if (iM58447a > 0) {
                jSONObject.put("0", iM58447a);
            }
            int iM58447a2 = c12968cr.m58447a(TelephonyManager.class, "getSubscriberId", new Object[0]);
            if (iM58447a2 > 0) {
                jSONObject.put("1", iM58447a2);
            }
            int iM58447a3 = c12968cr.m58447a(TelephonyManager.class, "getSimSerialNumber", new Object[0]);
            if (iM58447a3 > 0) {
                jSONObject.put("2", iM58447a3);
            }
            int iM58447a4 = c12968cr.m58447a(Location.class, "getLatitude", new Object[0]);
            if (iM58447a4 > 0) {
                jSONObject.put("3", iM58447a4);
            }
            int iM58447a5 = c12968cr.m58447a(Location.class, "getLongitude", new Object[0]);
            if (iM58447a5 > 0) {
                jSONObject.put("4", iM58447a5);
            }
            int iM58447a6 = c12968cr.m58447a(WifiInfo.class, "getMacAddress", new Object[0]);
            if (iM58447a6 > 0) {
                jSONObject.put("6", iM58447a6);
            }
            int iM58447a7 = c12968cr.m58447a(WifiInfo.class, "getBSSID", new Object[0]);
            if (iM58447a7 > 0) {
                jSONObject.put("7", iM58447a7);
            }
            int iM58447a8 = c12968cr.m58447a(WifiInfo.class, "getRssi", new Object[0]);
            if (iM58447a8 > 0) {
                jSONObject.put("8", iM58447a8);
            }
            int iM58447a9 = c12968cr.m58447a(JSONObject.class, AtomString.ATOM_toString, new Object[0]);
            if (iM58447a9 > 0) {
                jSONObject.put("9", iM58447a9);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m58441b() {
        try {
            JSONObject jSONObject = new JSONObject();
            int iM58445a = this.f54421a.m58445a();
            if (iM58445a <= 0) {
                return null;
            }
            int iM58446a = this.f54421a.m58446a(iM58445a, TelephonyManager.class, "getDeviceId", new Object[0]);
            if (iM58446a > 0) {
                jSONObject.put("0", iM58446a);
            }
            int iM58446a2 = this.f54421a.m58446a(iM58445a, TelephonyManager.class, "getSubscriberId", new Object[0]);
            if (iM58446a2 > 0) {
                jSONObject.put("1", iM58446a2);
            }
            int iM58446a3 = this.f54421a.m58446a(iM58445a, TelephonyManager.class, "getSimSerialNumber", new Object[0]);
            if (iM58446a3 > 0) {
                jSONObject.put("2", iM58446a3);
            }
            int iM58446a4 = this.f54421a.m58446a(iM58445a, Location.class, "getLatitude", new Object[0]);
            if (iM58446a4 > 0) {
                jSONObject.put("3", iM58446a4);
            }
            int iM58446a5 = this.f54421a.m58446a(iM58445a, Location.class, "getLongitude", new Object[0]);
            if (iM58446a5 > 0) {
                jSONObject.put("4", iM58446a5);
            }
            int iM58446a6 = this.f54421a.m58446a(iM58445a, WifiInfo.class, "getMacAddress", new Object[0]);
            if (iM58446a6 > 0) {
                jSONObject.put("6", iM58446a6);
            }
            int iM58446a7 = this.f54421a.m58446a(iM58445a, WifiInfo.class, "getBSSID", new Object[0]);
            if (iM58446a7 > 0) {
                jSONObject.put("7", iM58446a7);
            }
            int iM58446a8 = this.f54421a.m58446a(iM58445a, WifiInfo.class, "getRssi", new Object[0]);
            if (iM58446a8 > 0) {
                jSONObject.put("8", iM58446a8);
            }
            int iM58446a9 = this.f54421a.m58446a(iM58445a, JSONObject.class, AtomString.ATOM_toString, new Object[0]);
            if (iM58446a9 > 0) {
                jSONObject.put("9", iM58446a9);
            }
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}

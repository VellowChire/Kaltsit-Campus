package com.smartdigimkt.p1307d;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1440y2.C19229g;
import java.net.NetworkInterface;
import java.util.Collections;

/* JADX INFO: renamed from: com.smartdigimkt.d.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17627d {
    /* JADX INFO: renamed from: a */
    public static String m76607a(Context context) {
        if (C19229g.m78213f().m78221a("mac")) {
            return "";
        }
        try {
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b)));
                    }
                    if (!TextUtils.isEmpty(sb)) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return sb.toString();
                }
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}

package com.kuaishou.weapon.p887p0;

import java.io.File;
import java.io.FileOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ae */
/* JADX INFO: loaded from: classes5.dex */
public class C12901ae {
    /* JADX INFO: renamed from: a */
    public boolean m58062a(String str) {
        StringBuilder sb = new StringBuilder();
        String str2 = File.separator;
        sb.append(str2);
        sb.append("proc");
        sb.append(str2);
        sb.append(str);
        return new File(sb.toString()).canWrite();
    }

    /* JADX INFO: renamed from: b */
    public boolean m58065b(String str) {
        return m58063a(str, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m58063a(String str, boolean z) {
        FileOutputStream fileOutputStream;
        String string = "";
        if (z) {
            try {
                str = str + "/-" + System.currentTimeMillis();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                string = sb.toString();
            } catch (Throwable unused) {
                fileOutputStream = null;
                if (fileOutputStream != null) {
                    return false;
                }
                try {
                    fileOutputStream.close();
                    return false;
                } catch (Exception unused2) {
                    return false;
                }
            }
        }
        File file = new File(str);
        file.exists();
        fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(string.getBytes());
            fileOutputStream.flush();
            fileOutputStream.close();
            if (z) {
                file.delete();
            }
            try {
                fileOutputStream.close();
                return true;
            } catch (Exception unused3) {
                return true;
            }
        } catch (Throwable unused4) {
            if (fileOutputStream != null) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m58061a() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", m58063a("/data", true) ? 1 : 0);
            jSONObject.put("1", m58063a("/system/bin", true) ? 1 : 0);
            jSONObject.put("2", m58063a("/system/lib", true) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m58064b() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("0", m58063a("/sys", true) ? 1 : 0);
            jSONObject.put("1", m58063a("/sbin", true) ? 1 : 0);
            jSONObject.put("2", m58063a("/etc", true) ? 1 : 0);
            jSONObject.put("3", m58063a("/dev", true) ? 1 : 0);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}

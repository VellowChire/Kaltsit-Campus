package com.byazt.p275bc;

import android.text.TextUtils;
import com.byazt.p323dg.C7503a;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p505ln.C8834y;
import com.byazt.p545nl.C9151a;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.xlh.InterfaceC10751t;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.bc.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2152, 63})
public class C7156a {
    /* JADX INFO: renamed from: vf */
    private boolean m29273vf(long j, long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return j2 == 0 ? !C11136po.m54569vf(j, jCurrentTimeMillis) : jCurrentTimeMillis - j >= j2;
    }

    /* JADX INFO: renamed from: vf */
    public void m29274vf(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectM29267vf;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("id_conf")) == null) {
            return;
        }
        try {
            InterfaceC10751t interfaceC10751tM44356vf = C9389a.m44356vf();
            long j = interfaceC10751tM44356vf.getLong("last_gather_id_time", 0L);
            long jOptLong = jSONObjectOptJSONObject.optLong("delt", 0L);
            if (j <= 0 || m29273vf(j, jOptLong)) {
                String strOptString = jSONObjectOptJSONObject.optString("store");
                int iOptInt = jSONObjectOptJSONObject.optInt("state", 0);
                if (iOptInt != 1) {
                    jSONObjectM29267vf = null;
                    if (iOptInt != 2) {
                        if (iOptInt != 4) {
                            return;
                        }
                        File file = new File(strOptString);
                        File file2 = new File(C8821mj.m41059vf(C9390c.getContext(), false, null), file.getName());
                        if (file2.exists()) {
                            file2.delete();
                        }
                        m29268vf(file);
                    }
                } else {
                    jSONObjectM29267vf = m29267vf(strOptString);
                }
                int iOptInt2 = jSONObjectOptJSONObject.optInt("upload", 0);
                if (iOptInt2 > 0) {
                    interfaceC10751tM44356vf.put("last_gather_id_time", System.currentTimeMillis());
                    File file3 = new File(strOptString);
                    jSONObjectM29267vf.put("c_r", file3.canRead());
                    jSONObjectM29267vf.put("c_w", file3.canWrite());
                    jSONObjectM29267vf.put("d", strOptString);
                    m29271vf(strOptString, jSONObjectM29267vf, iOptInt2 == 2);
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29268vf(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        m29268vf(file2);
                    }
                }
                file.delete();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m29267vf(String str) throws JSONException {
        String strM54172a = DeviceUtils.m54172a();
        if (TextUtils.isEmpty(strM54172a)) {
            return null;
        }
        String str2 = (TextUtils.isEmpty(strM54172a) ? 1 : 0) + strM54172a;
        JSONObject jSONObjectM29261a = m29261a(str);
        if (jSONObjectM29261a == null) {
            jSONObjectM29261a = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectM29261a.optJSONObject(oO00OOOo.OooO0OO);
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
            jSONObjectM29261a.putOpt(oO00OOOo.OooO0OO, jSONObjectOptJSONObject);
        }
        String packageName = C9390c.getContext().getPackageName();
        if (packageName == null) {
            packageName = C9420y.m44864qa().m44925ot();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(packageName);
        if (jSONArrayOptJSONArray == null) {
            jSONArrayOptJSONArray = new JSONArray();
            jSONObjectOptJSONObject.put(packageName, jSONArrayOptJSONArray);
        }
        int i = 0;
        while (true) {
            if (i >= jSONArrayOptJSONArray.length()) {
                break;
            }
            if (!TextUtils.equals(jSONArrayOptJSONArray.optString(i), str2)) {
                i++;
            } else if (i == -1) {
                break;
            }
        }
        jSONArrayOptJSONArray.put(str2);
        m29262a(jSONObjectM29261a, str);
        m29272vf(jSONObjectOptJSONObject, str);
        return jSONObjectM29261a;
    }

    @DungeonFlag
    /* JADX INFO: renamed from: vf */
    private void m29272vf(JSONObject jSONObject, String str) {
        File file = new File(str);
        if (file.exists()) {
            if (!file.canWrite()) {
                return;
            }
        } else if (!file.mkdirs()) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        byte[] bArrM29263dt = m29263dt(next + "/" + strOptString);
                        if (bArrM29263dt != null) {
                            File file2 = new File(str, C7157vf.m29275vf(bArrM29263dt, 20));
                            if (file2.isFile()) {
                                file2.delete();
                            }
                            file2.mkdirs();
                            file2.getAbsolutePath();
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m29262a(JSONObject jSONObject, String str) {
        FileOutputStream fileOutputStream;
        byte[] bArrM29263dt = m29263dt(jSONObject.toString());
        if (bArrM29263dt == null || bArrM29263dt.length <= 0) {
            return;
        }
        try {
            fileOutputStream = new FileOutputStream(new File(C9151a.m42946vf(C9390c.getContext()), new File(str).getName()));
            try {
                fileOutputStream.write(bArrM29263dt);
                C7503a.m32099vf(fileOutputStream);
            } catch (Throwable unused) {
                C7503a.m32099vf(fileOutputStream);
            }
        } catch (Throwable unused2) {
            fileOutputStream = null;
        }
    }

    @DungeonFlag
    /* JADX INFO: renamed from: a */
    private JSONObject m29261a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        JSONObject jSONObjectM29265t = m29265t(str);
        if (file.exists() && file.isDirectory() && file.canRead()) {
            HashMap map = new HashMap();
            m29269vf(file, str, map);
            if (map.size() == 0) {
                return jSONObjectM29265t;
            }
            if (jSONObjectM29265t == null) {
                jSONObjectM29265t = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectM29265t.optJSONObject(oO00OOOo.OooO0OO);
            try {
                if (jSONObjectOptJSONObject == null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObjectM29265t.put(oO00OOOo.OooO0OO, jSONObject);
                    } catch (JSONException unused) {
                    }
                    jSONObjectOptJSONObject = jSONObject;
                } else {
                    for (Map.Entry<String, Set<String>> entry : map.entrySet()) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(entry.getKey());
                        if (jSONArrayOptJSONArray != null) {
                            Set<String> value = entry.getValue();
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                String strOptString = jSONArrayOptJSONArray.optString(i);
                                if (!TextUtils.isEmpty(strOptString)) {
                                    value.add(strOptString);
                                }
                            }
                        }
                    }
                }
            } catch (JSONException unused2) {
            }
            for (Map.Entry<String, Set<String>> entry2 : map.entrySet()) {
                String key = entry2.getKey();
                Set<String> value2 = entry2.getValue();
                if (!TextUtils.isEmpty(key) && value2 != null && value2.size() != 0) {
                    try {
                        JSONArray jSONArray = new JSONArray();
                        Iterator<String> it = value2.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                        jSONObjectOptJSONObject.put(key, jSONArray);
                    } catch (JSONException e) {
                        C8826qa.m41139vf(e);
                    }
                }
            }
        }
        return jSONObjectM29265t;
    }

    /* JADX INFO: renamed from: t */
    private JSONObject m29265t(String str) {
        byte[] bArrM41182dt = C8834y.m41182dt(new File(C9151a.m42946vf(C9390c.getContext()), new File(str).getName()));
        if (bArrM41182dt == null) {
            return null;
        }
        try {
            String strM29266vf = m29266vf(bArrM41182dt);
            if (strM29266vf != null) {
                return new JSONObject(strM29266vf);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m29269vf(File file, String str, Map<String, Set<String>> map) {
        if (file == null || !file.exists() || !file.canRead() || file.getName().startsWith("._tt_")) {
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                file.delete();
                String absolutePath = file.getAbsolutePath();
                if (absolutePath.length() <= str.length()) {
                    return;
                }
                try {
                    String strM29266vf = m29266vf(C7157vf.m29276vf(absolutePath.substring(str.length() + 1)));
                    if (strM29266vf == null) {
                        return;
                    }
                    String[] strArrSplit = strM29266vf.split("/");
                    if (strArrSplit.length != 2) {
                        return;
                    }
                    String str2 = strArrSplit[0];
                    String str3 = strArrSplit[1];
                    Set<String> hashSet = map.get(str2);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map.put(str2, hashSet);
                    }
                    hashSet.add(str3);
                    return;
                } catch (JSONException unused) {
                    return;
                }
            }
            for (File file2 : fileArrListFiles) {
                if (!file2.getName().startsWith("._tt_") && file2.isDirectory()) {
                    m29269vf(file2, str, map);
                    file2.delete();
                }
            }
            return;
        }
        try {
            file.delete();
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: dt */
    private byte[] m29263dt(String str) {
        byte[] bytes = C8831vf.m41160a(str).getBytes(StandardCharsets.UTF_8);
        if (bytes == null || bytes.length <= 0) {
            return null;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bytes.length + 1);
        byteBufferAllocate.put((byte) 3);
        byteBufferAllocate.put(bytes);
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: vf */
    private String m29266vf(byte[] bArr) throws JSONException {
        byte b = bArr[0];
        int length = bArr.length - 1;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 1, bArr2, 0, length);
        if (b == 3) {
            return C8831vf.m41161t(new String(bArr2));
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m29271vf(String str, JSONObject jSONObject, boolean z) {
        if (z || m29264i(str)) {
            m29270vf(str, jSONObject);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m29270vf(String str, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            jSONObject = m29261a(str);
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(oO00OOOo.OooO0OO);
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            HashSet hashSet = new HashSet();
            int i = 0;
            while (itKeys.hasNext()) {
                i++;
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(itKeys.next());
                if (jSONArrayOptJSONArray != null) {
                    for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i2);
                        if (!TextUtils.isEmpty(strOptString)) {
                            hashSet.add(strOptString);
                        }
                    }
                }
            }
            try {
                jSONObject.put("size", i);
                if (!hashSet.isEmpty()) {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    jSONObject.put("all", jSONArray);
                }
            } catch (JSONException unused) {
            }
        }
        C10944h.m53426vf().m53488vf("s_d_i_c", jSONObject);
    }

    /* JADX INFO: renamed from: i */
    private boolean m29264i(String str) {
        File[] fileArrListFiles;
        long jLastModified;
        File file = new File(str);
        boolean z = true;
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                if (name.startsWith("._tt_")) {
                    try {
                        jLastModified = Long.parseLong(name.substring(5));
                    } catch (Throwable unused) {
                        jLastModified = file2.lastModified();
                    }
                    if (C11136po.m54569vf(jLastModified, System.currentTimeMillis())) {
                        z = false;
                    } else {
                        file2.delete();
                    }
                }
            }
        }
        if (z) {
            new File(file, "._tt_" + System.currentTimeMillis()).mkdirs();
        }
        return z;
    }
}

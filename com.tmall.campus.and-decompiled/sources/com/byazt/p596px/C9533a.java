package com.byazt.p596px;

import android.text.TextUtils;
import android.util.Pair;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9619dt;
import com.byazt.p613qr.InterfaceC9651a;
import com.byazt.p613qr.InterfaceC9654vf;
import com.byazt.p634rp.InterfaceC9801cz;
import com.byazt.p634rp.InterfaceC9813lg;
import com.byazt.p657sn.InterfaceC9952t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.px.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 706, 63})
public class C9533a implements InterfaceC9651a, InterfaceC9654vf {

    /* JADX INFO: renamed from: a */
    public final InterfaceC9952t f42813a;

    /* JADX INFO: renamed from: t */
    public final boolean f42814t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9952t f42815vf;

    public C9533a(InterfaceC9952t interfaceC9952t, boolean z) {
        this.f42815vf = interfaceC9952t;
        this.f42813a = interfaceC9952t;
        this.f42814t = z;
    }

    /* JADX INFO: renamed from: vf */
    private void m45684vf(String str) {
        int i;
        InterfaceC9801cz interfaceC9801cz;
        InterfaceC9952t encrypt;
        if (TextUtils.isEmpty(str)) {
            i = 0;
        } else {
            try {
                i = Integer.parseInt(str);
            } catch (Throwable unused) {
                i = 0;
            }
        }
        if (i == 0) {
            this.f42815vf = null;
            return;
        }
        InterfaceC9952t interfaceC9952t = this.f42815vf;
        if ((interfaceC9952t != null && interfaceC9952t.type() == i) || (interfaceC9801cz = (InterfaceC9801cz) C9619dt.getService("kv_store_factory")) == null || (encrypt = interfaceC9801cz.getEncrypt(i)) == null) {
            return;
        }
        this.f42815vf = encrypt;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0147 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x0032, B:15:0x003b, B:18:0x0046, B:19:0x0053, B:21:0x0059, B:23:0x0065, B:25:0x006b, B:27:0x006f, B:28:0x0075, B:30:0x0079, B:31:0x007d, B:69:0x00f4, B:71:0x00fa, B:72:0x010f, B:74:0x0115, B:75:0x011f, B:76:0x0123, B:77:0x012f, B:78:0x013b, B:79:0x0147, B:44:0x00ab, B:47:0x00b5, B:50:0x00bf, B:53:0x00c9, B:56:0x00d4, B:59:0x00de), top: B:108:0x0032 }] */
    @Override // com.byazt.p613qr.InterfaceC9654vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Map<String, Object> mo45685vf(File file) {
        FileReader fileReader;
        byte b;
        if (file == null || !file.exists()) {
            return null;
        }
        if (!file.canRead()) {
            C8826qa.m41121a("PropReaderWriter", "can't read file ".concat(String.valueOf(file)));
            return null;
        }
        Properties properties = new Properties();
        try {
            fileReader = new FileReader(file);
            try {
                properties.load(fileReader);
                Object obj = properties.get(".i.tt_ect");
                if (obj != null) {
                    m45684vf(String.valueOf(obj));
                }
                Enumeration<?> enumerationPropertyNames = properties.propertyNames();
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(properties.size());
                while (enumerationPropertyNames.hasMoreElements()) {
                    String strDecrypt = (String) enumerationPropertyNames.nextElement();
                    String property = properties.getProperty(strDecrypt);
                    if (strDecrypt != null && !strDecrypt.startsWith(".i.tt_ect")) {
                        if (this.f42814t) {
                            strDecrypt = this.f42815vf.decrypt(strDecrypt);
                        }
                        InterfaceC9952t interfaceC9952t = this.f42815vf;
                        if (interfaceC9952t != null) {
                            property = interfaceC9952t.decrypt(property);
                        }
                        Pair<String, String> type = getType(strDecrypt);
                        String str = (String) type.second;
                        String str2 = (String) type.first;
                        int iHashCode = str2.hashCode();
                        if (iHashCode == 98) {
                            if (str2.equals("b")) {
                                b = 3;
                            }
                            if (b != 0) {
                            }
                        } else if (iHashCode == 102) {
                            if (str2.equals("f")) {
                                b = 2;
                            }
                            if (b != 0) {
                            }
                        } else if (iHashCode == 105) {
                            if (str2.equals("i")) {
                                b = 0;
                            }
                            if (b != 0) {
                            }
                        } else if (iHashCode == 108) {
                            if (str2.equals("l")) {
                                b = 1;
                            }
                            if (b != 0) {
                            }
                        } else if (iHashCode != 115) {
                            b = (iHashCode == 3680 && str2.equals("ss")) ? (byte) 4 : (byte) -1;
                            if (b != 0) {
                                concurrentHashMap.put(str, Integer.valueOf(Integer.parseInt(property)));
                            } else if (b == 1) {
                                concurrentHashMap.put(str, Long.valueOf(Long.parseLong(property)));
                            } else if (b == 2) {
                                concurrentHashMap.put(str, Float.valueOf(Float.parseFloat(property)));
                            } else if (b == 3) {
                                concurrentHashMap.put(str, Boolean.valueOf(Boolean.parseBoolean(property)));
                            } else if (b == 4) {
                                JSONArray jSONArray = new JSONArray(property);
                                HashSet hashSet = new HashSet((int) (((double) jSONArray.length()) / 0.75d));
                                for (int i = 0; i < jSONArray.length(); i++) {
                                    hashSet.add(jSONArray.optString(i));
                                }
                                concurrentHashMap.put(str, hashSet);
                            } else {
                                concurrentHashMap.put(str, property);
                            }
                        } else {
                            if (str2.equals("s")) {
                                b = 6;
                            }
                            if (b != 0) {
                            }
                        }
                    }
                }
                try {
                    fileReader.close();
                } catch (Throwable unused) {
                }
                return concurrentHashMap;
            } catch (Throwable th) {
                th = th;
                try {
                    boolean zDelete = file.delete();
                    InterfaceC9813lg interfaceC9813lg = (InterfaceC9813lg) C9619dt.getService("event");
                    if (interfaceC9813lg != null) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put(FileSchemeHandler.SCHEME, file.getAbsolutePath());
                            jSONObject.put(AtomString.ATOM_delete, zDelete);
                            jSONObject.put("msg", "read failed");
                            jSONObject.put(AtomString.ATOM_class, "PropReaderWriter");
                        } catch (JSONException unused2) {
                        }
                        interfaceC9813lg.onExceptionEvent("kv", jSONObject, th);
                    }
                    C8826qa.m41122a("PropReader", "read failed， try delete = " + zDelete + SymbolExpUtil.SYMBOL_COMMA + file.getAbsolutePath(), th);
                    if (fileReader == null) {
                        return null;
                    }
                    try {
                        fileReader.close();
                        return null;
                    } catch (Throwable unused3) {
                        return null;
                    }
                } catch (Throwable th2) {
                    if (fileReader != null) {
                        try {
                            fileReader.close();
                        } catch (Throwable unused4) {
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
        }
    }

    private Pair<String, String> getType(String str) {
        if (str.contains(".")) {
            String[] strArrSplit = str.split("\\.");
            if (strArrSplit.length >= 2) {
                return new Pair<>(strArrSplit[0], strArrSplit[1]);
            }
        }
        return new Pair<>("s", str);
    }

    @Override // com.byazt.p613qr.InterfaceC9651a
    /* JADX INFO: renamed from: vf */
    public void mo45686vf(Map<String, Object> map, File file) throws Throwable {
        FileWriter fileWriter;
        Throwable th;
        String strValueOf;
        String strConcat;
        if (file == null) {
            return;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        file.getParentFile().mkdirs();
        try {
            file.createNewFile();
        } catch (IOException unused) {
        }
        Properties properties = new Properties();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null) {
                if (entry.getValue() instanceof Set) {
                    Set set = (Set) entry.getValue();
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    strConcat = "ss.".concat(key);
                    value = jSONArray.toString();
                } else if (entry.getValue() instanceof Boolean) {
                    strConcat = "b.".concat(key);
                } else if (entry.getValue() instanceof Integer) {
                    strConcat = "i.".concat(key);
                } else if (entry.getValue() instanceof Long) {
                    strConcat = "l.".concat(key);
                } else if ((entry.getValue() instanceof Float) || (entry.getValue() instanceof Double)) {
                    strConcat = "f.".concat(key);
                } else {
                    strConcat = "s.".concat(key);
                }
                String strValueOf2 = String.valueOf(value);
                if (this.f42814t) {
                    strConcat = this.f42813a.encrypt(strConcat);
                }
                InterfaceC9952t interfaceC9952t = this.f42813a;
                if (interfaceC9952t != null) {
                    strValueOf2 = interfaceC9952t.encrypt(strValueOf2);
                }
                properties.put(strConcat, strValueOf2);
            }
        }
        try {
            fileWriter = new FileWriter(file);
            try {
                InterfaceC9952t interfaceC9952t2 = this.f42813a;
                if (interfaceC9952t2 != null) {
                    strValueOf = String.valueOf(interfaceC9952t2.type());
                } else {
                    strValueOf = "0";
                }
                properties.put(".i.tt_ect", strValueOf);
                properties.store(fileWriter, (String) null);
                fileWriter.flush();
                try {
                    fileWriter.close();
                } catch (Exception unused2) {
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileWriter != null) {
                    try {
                        fileWriter.close();
                        throw th;
                    } catch (Exception unused3) {
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            fileWriter = null;
            th = th3;
        }
    }
}

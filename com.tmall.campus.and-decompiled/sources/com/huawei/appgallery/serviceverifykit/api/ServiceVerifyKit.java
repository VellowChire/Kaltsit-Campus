package com.huawei.appgallery.serviceverifykit.api;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.huawei.appgallery.serviceverifykit.p843a.C12457a;
import com.huawei.appgallery.serviceverifykit.p844b.C12459a;
import com.huawei.appgallery.serviceverifykit.p844b.C12460b;
import com.huawei.appgallery.serviceverifykit.p844b.C12461c;
import com.huawei.appgallery.serviceverifykit.p844b.p845d.C12463b;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ServiceVerifyKit {

    /* JADX INFO: renamed from: a */
    private Context f52807a;

    /* JADX INFO: renamed from: b */
    private String f52808b;

    /* JADX INFO: renamed from: c */
    private String f52809c;

    /* JADX INFO: renamed from: d */
    private String f52810d;

    /* JADX INFO: renamed from: e */
    private String f52811e;

    /* JADX INFO: renamed from: f */
    private String f52812f;

    /* JADX INFO: renamed from: g */
    private Map<String, String[]> f52813g;

    /* JADX INFO: renamed from: h */
    private Map<String, Integer> f52814h;

    /* JADX INFO: renamed from: i */
    private int f52815i;

    /* JADX INFO: renamed from: j */
    private int f52816j;

    /* JADX INFO: renamed from: k */
    private int f52817k;

    /* JADX INFO: renamed from: l */
    private String f52818l;

    /* JADX INFO: renamed from: m */
    private String f52819m;

    /* JADX INFO: renamed from: n */
    private String f52820n;

    /* JADX INFO: renamed from: o */
    private Intent f52821o;

    /* JADX INFO: renamed from: p */
    private Builder.ComponentType f52822p;

    public static class Builder {

        /* JADX INFO: renamed from: a */
        private String f52823a;

        /* JADX INFO: renamed from: h */
        private Context f52830h;

        /* JADX INFO: renamed from: i */
        private int f52831i;

        /* JADX INFO: renamed from: k */
        private Intent f52833k;

        /* JADX INFO: renamed from: l */
        private ComponentType f52834l;

        /* JADX INFO: renamed from: n */
        private String f52836n;

        /* JADX INFO: renamed from: b */
        private String f52824b = "AppGallery Verification";

        /* JADX INFO: renamed from: c */
        private String f52825c = "Huawei CBG Cloud Security Signer";

        /* JADX INFO: renamed from: d */
        private String f52826d = "com.huawei.appgallery.fingerprint_signature";

        /* JADX INFO: renamed from: e */
        private String f52827e = "com.huawei.appgallery.sign_certchain";

        /* JADX INFO: renamed from: f */
        private Map<String, String[]> f52828f = new HashMap();

        /* JADX INFO: renamed from: g */
        private Map<String, Integer> f52829g = new HashMap();

        /* JADX INFO: renamed from: j */
        private int f52832j = 0;

        /* JADX INFO: renamed from: m */
        private String f52835m = "verify_match_property";

        public enum ComponentType {
            ACTIVITY,
            SERVICE,
            BROADCAST
        }

        public Builder addLegacyInfo(String str, String str2) {
            this.f52828f.put(str, ServiceVerifyKit.m56135b(this.f52828f.get(str), str2));
            this.f52829g.put(str, Integer.valueOf(this.f52832j));
            return this;
        }

        public Builder addLegacyInfo(String str, String str2, int i) {
            this.f52828f.put(str, ServiceVerifyKit.m56135b(this.f52828f.get(str), str2));
            this.f52829g.put(str, Integer.valueOf(i));
            return this;
        }

        public Builder addMatchProperty(String str) {
            if (TextUtils.isEmpty(str)) {
                C12463b.f52841b.m56162a("ServiceVerifyKit", "error input propertyName");
            } else {
                this.f52836n = str;
            }
            return this;
        }

        public String genVerifiedPackageName() {
            ServiceVerifyKit serviceVerifyKit = new ServiceVerifyKit();
            serviceVerifyKit.f52807a = this.f52830h;
            serviceVerifyKit.f52809c = this.f52824b;
            serviceVerifyKit.f52810d = this.f52825c;
            serviceVerifyKit.f52808b = this.f52823a;
            serviceVerifyKit.f52813g.putAll(this.f52828f);
            serviceVerifyKit.f52814h.putAll(this.f52829g);
            serviceVerifyKit.f52815i = this.f52831i;
            serviceVerifyKit.f52818l = this.f52835m;
            serviceVerifyKit.f52819m = this.f52836n;
            serviceVerifyKit.f52821o = this.f52833k;
            serviceVerifyKit.f52822p = this.f52834l;
            serviceVerifyKit.f52812f = this.f52827e;
            serviceVerifyKit.f52811e = this.f52826d;
            return serviceVerifyKit.m56121a();
        }

        public Builder setCN(String str) {
            if (TextUtils.isEmpty(str)) {
                C12463b.f52841b.m56162a("ServiceVerifyKit", "error input CN");
            } else {
                this.f52824b = str;
            }
            return this;
        }

        public Builder setCertChainKey(String str) {
            if (TextUtils.isEmpty(str)) {
                C12463b.f52841b.m56162a("ServiceVerifyKit", "error input chain key");
            } else {
                this.f52827e = str;
            }
            return this;
        }

        public Builder setCertSignerKey(String str) {
            if (TextUtils.isEmpty(str)) {
                C12463b.f52841b.m56162a("ServiceVerifyKit", "error input signer key");
            } else {
                this.f52826d = str;
            }
            return this;
        }

        public Builder setContext(Context context) {
            this.f52830h = context.getApplicationContext();
            return this;
        }

        public Builder setFlag(int i) {
            this.f52831i = i;
            return this;
        }

        public Builder setMatchMetaDataKey(String str) {
            if (TextUtils.isEmpty(str)) {
                C12463b.f52841b.m56162a("ServiceVerifyKit", "error input propertyKey");
            } else {
                this.f52835m = str;
            }
            return this;
        }

        public Builder setOU(String str) {
            if (TextUtils.isEmpty(str)) {
                C12463b.f52841b.m56162a("ServiceVerifyKit", "error input OU");
            } else {
                this.f52825c = str;
            }
            return this;
        }

        public Builder setServiceName(String str) {
            this.f52823a = str;
            return this;
        }

        public Builder setTargetComponent(Intent intent, ComponentType componentType) {
            if (intent == null) {
                C12463b.f52841b.m56162a("ServiceVerifyKit", "error input intent");
            } else {
                this.f52833k = intent;
            }
            if (componentType == null) {
                C12463b.f52841b.m56162a("ServiceVerifyKit", "error input type");
            } else {
                this.f52834l = componentType;
            }
            return this;
        }
    }

    private ServiceVerifyKit() {
        this.f52813g = new HashMap();
        this.f52814h = new HashMap();
        this.f52816j = 0;
        this.f52817k = 0;
    }

    /* JADX INFO: renamed from: a */
    private int m56115a(Bundle bundle, String str) {
        if (bundle.containsKey(this.f52818l)) {
            return bundle.getString(this.f52818l).equalsIgnoreCase(str) ? 1 : -1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private C12457a m56119a(PackageInfo packageInfo, String str, String str2, int i) {
        C12463b c12463b;
        StringBuilder sb;
        String str3;
        Bundle bundle = packageInfo.applicationInfo.metaData;
        if (bundle == null) {
            c12463b = C12463b.f52841b;
            sb = new StringBuilder();
            sb.append("skip package ");
            sb.append(str2);
            str2 = " for metadata is null";
        } else {
            int iM56115a = m56115a(bundle, this.f52820n);
            if (bundle.containsKey(this.f52811e) || bundle.containsKey(this.f52812f)) {
                if (m56128a(bundle, str2, str)) {
                    this.f52816j = i;
                    return new C12457a(str2, this.f52816j, this.f52817k, iM56115a);
                }
                c12463b = C12463b.f52841b;
                sb = new StringBuilder();
                str3 = "checkSinger failed, packageName is ";
                sb.append(str3);
            } else {
                if (m56129a(str2, str)) {
                    this.f52817k = 1;
                    this.f52816j = this.f52814h.get(str2).intValue();
                    return new C12457a(str2, this.f52816j, this.f52817k, iM56115a);
                }
                c12463b = C12463b.f52841b;
                sb = new StringBuilder();
                str3 = "Legacy is false, packageName is ";
                sb.append(str3);
            }
        }
        sb.append(str2);
        c12463b.m56162a("ServiceVerifyKit", sb.toString());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public String m56121a() {
        C12463b c12463b;
        StringBuilder sb;
        String str;
        PackageInfo packageInfo;
        PackageManager packageManager = this.f52807a.getPackageManager();
        List<ResolveInfo> listM56126a = m56126a(packageManager);
        if (listM56126a.size() == 0) {
            return null;
        }
        this.f52820n = TextUtils.isEmpty(this.f52819m) ? Build.MANUFACTURER : m56125a(this.f52819m);
        ArrayList arrayList = new ArrayList();
        int i = this.f52815i | 192;
        for (ResolveInfo resolveInfo : listM56126a) {
            String strM56122a = m56122a(resolveInfo);
            try {
                packageInfo = packageManager.getPackageInfo(strM56122a, i);
            } catch (PackageManager.NameNotFoundException unused) {
                c12463b = C12463b.f52841b;
                sb = new StringBuilder();
                sb.append("skip package ");
                sb.append(strM56122a);
                str = " for PackageInfo is null";
            }
            if (packageInfo.applicationInfo == null) {
                c12463b = C12463b.f52841b;
                sb = new StringBuilder();
                sb.append("skip package ");
                sb.append(strM56122a);
                str = " for ApplicationInfo is null";
            } else {
                Signature[] signatureArr = packageInfo.signatures;
                if (signatureArr == null || signatureArr.length <= 0) {
                    c12463b = C12463b.f52841b;
                    sb = new StringBuilder();
                    sb.append("skip package ");
                    sb.append(strM56122a);
                    str = " for no sign";
                } else {
                    byte[] byteArray = signatureArr[0].toByteArray();
                    if (byteArray.length == 0) {
                        c12463b = C12463b.f52841b;
                        sb = new StringBuilder();
                        sb.append("skip package ");
                        sb.append(strM56122a);
                        str = " for sign is empty";
                    } else {
                        try {
                            C12457a c12457aM56119a = m56119a(packageInfo, C12460b.m56147b(MessageDigest.getInstance("SHA-256").digest(byteArray), true), strM56122a, resolveInfo.priority);
                            if (c12457aM56119a != null) {
                                arrayList.add(c12457aM56119a);
                            }
                        } catch (NoSuchAlgorithmException unused2) {
                            c12463b = C12463b.f52841b;
                            sb = new StringBuilder();
                            sb.append("skip package ");
                            sb.append(strM56122a);
                            str = " for AlgorithmException";
                            sb.append(str);
                            c12463b.m56162a("ServiceVerifyKit", sb.toString());
                        }
                    }
                }
            }
            sb.append(str);
            c12463b.m56162a("ServiceVerifyKit", sb.toString());
        }
        return m56133b(arrayList);
    }

    /* JADX INFO: renamed from: a */
    private String m56122a(ResolveInfo resolveInfo) {
        Builder.ComponentType componentType = this.f52822p;
        return ((componentType == Builder.ComponentType.ACTIVITY || componentType == Builder.ComponentType.BROADCAST) ? resolveInfo.activityInfo.applicationInfo : resolveInfo.serviceInfo.applicationInfo).packageName;
    }

    /* JADX INFO: renamed from: a */
    public static String m56125a(@NonNull String str) {
        C12463b c12463b;
        String str2;
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class).invoke(null, str);
        } catch (ClassNotFoundException unused) {
            c12463b = C12463b.f52841b;
            str2 = "getSystemProperties ClassNotFoundException";
            c12463b.m56162a("ServiceVerifyKit", str2);
            return "";
        } catch (Exception unused2) {
            c12463b = C12463b.f52841b;
            str2 = "getSystemProperties Exception while getting system property";
            c12463b.m56162a("ServiceVerifyKit", str2);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    private List<ResolveInfo> m56126a(PackageManager packageManager) {
        Intent intent;
        Builder.ComponentType componentType = this.f52822p;
        if (componentType == null) {
            intent = new Intent(this.f52808b);
        } else {
            if (componentType == Builder.ComponentType.ACTIVITY) {
                return packageManager.queryIntentActivities(this.f52821o, this.f52815i);
            }
            if (componentType == Builder.ComponentType.BROADCAST) {
                return packageManager.queryBroadcastReceivers(this.f52821o, this.f52815i);
            }
            intent = this.f52821o;
        }
        return packageManager.queryIntentServices(intent, this.f52815i);
    }

    /* JADX INFO: renamed from: a */
    private List<C12457a> m56127a(List<C12457a> list) {
        ArrayList arrayList = new ArrayList();
        for (C12457a c12457a : list) {
            if (c12457a.m56111a() == 0) {
                arrayList.add(c12457a);
            }
        }
        return !arrayList.isEmpty() ? arrayList : list;
    }

    /* JADX INFO: renamed from: a */
    private boolean m56128a(Bundle bundle, String str, String str2) {
        C12463b c12463b;
        String str3;
        if (bundle.containsKey(this.f52811e) && bundle.containsKey(this.f52812f)) {
            if (m56130a(str + "&" + str2, bundle.getString(this.f52811e), bundle.getString(this.f52812f))) {
                return true;
            }
            c12463b = C12463b.f52841b;
            str3 = "checkSinger failed";
        } else {
            c12463b = C12463b.f52841b;
            str3 = "skip package " + str + " for no signer or no certChain";
        }
        c12463b.m56162a("ServiceVerifyKit", str3);
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m56129a(String str, String str2) {
        String[] strArr;
        if (this.f52813g.containsKey(str) && (strArr = this.f52813g.get(str)) != null) {
            for (String str3 : strArr) {
                if (str2.equals(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m56130a(String str, String str2, String str3) {
        byte[] bytes;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            C12463b.f52841b.m56162a("ServiceVerifyKit", "args is invalid");
            return false;
        }
        List<X509Certificate> listM56158b = C12461c.m56158b(str3);
        if (listM56158b.size() == 0) {
            C12463b.f52841b.m56162a("ServiceVerifyKit", "certChain is empty");
            return false;
        }
        if (!C12461c.m56155a(C12461c.m56149a(this.f52807a), listM56158b)) {
            C12463b.f52841b.m56162a("ServiceVerifyKit", "failed to verify cert chain");
            return false;
        }
        X509Certificate x509Certificate = listM56158b.get(0);
        if (!C12461c.m56153a(x509Certificate, this.f52809c)) {
            C12463b.f52841b.m56162a("ServiceVerifyKit", "CN is invalid");
            return false;
        }
        if (!C12461c.m56160b(x509Certificate, this.f52810d)) {
            C12463b.f52841b.m56162a("ServiceVerifyKit", "OU is invalid");
            return false;
        }
        try {
            bytes = str.getBytes("UTF-8");
        } catch (UnsupportedEncodingException e) {
            C12463b.f52841b.m56163a("ServiceVerifyKit", "checkCertChain UnsupportedEncodingException:", e);
            bytes = null;
        }
        if (C12461c.m56156a(x509Certificate, bytes, C12459a.m56143a(str2))) {
            return true;
        }
        C12463b.f52841b.m56162a("ServiceVerifyKit", "signature is invalid: " + str);
        return false;
    }

    /* JADX INFO: renamed from: b */
    private String m56133b(List<C12457a> list) {
        List<C12457a> listM56127a = m56127a(m56137c(list));
        String strM56113c = "";
        if (listM56127a.size() > 0) {
            int iM56114d = 0;
            for (C12457a c12457a : listM56127a) {
                if (c12457a.m56114d() >= iM56114d) {
                    iM56114d = c12457a.m56114d();
                    strM56113c = c12457a.m56113c();
                }
            }
        }
        return strM56113c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String[] m56135b(String[] strArr, String str) {
        if (strArr == null) {
            return new String[]{str};
        }
        int length = strArr.length;
        for (String str2 : strArr) {
            if (TextUtils.equals(str2, str)) {
                return strArr;
            }
        }
        String[] strArr2 = new String[length + 1];
        System.arraycopy(strArr, 0, strArr2, 0, length);
        strArr2[length] = str;
        return strArr2;
    }

    /* JADX INFO: renamed from: c */
    private List<C12457a> m56137c(List<C12457a> list) {
        ArrayList arrayList = new ArrayList();
        for (C12457a c12457a : list) {
            if (c12457a.m56112b() > -1) {
                arrayList.add(c12457a);
            }
        }
        return !arrayList.isEmpty() ? arrayList : list;
    }
}

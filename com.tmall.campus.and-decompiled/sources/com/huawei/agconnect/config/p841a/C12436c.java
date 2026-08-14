package com.huawei.agconnect.config.p841a;

import android.content.Context;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.agconnect.config.LazyInputStream;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12436c extends AGConnectServicesConfig {

    /* JADX INFO: renamed from: a */
    private final Context f52771a;

    /* JADX INFO: renamed from: b */
    private final String f52772b;

    /* JADX INFO: renamed from: c */
    private LazyInputStream f52773c;

    /* JADX INFO: renamed from: d */
    private volatile InterfaceC12437d f52774d;

    /* JADX INFO: renamed from: e */
    private final Object f52775e = new Object();

    /* JADX INFO: renamed from: f */
    private Map<String, String> f52776f = new HashMap();

    public C12436c(Context context, String str) {
        this.f52771a = context;
        this.f52772b = str;
    }

    /* JADX INFO: renamed from: a */
    private static LazyInputStream m56078a(Context context, InputStream inputStream) {
        return new C12435b(context, inputStream);
    }

    /* JADX INFO: renamed from: a */
    private static String m56079a(String str) {
        int i = 0;
        if (str.length() > 0) {
            while (str.charAt(i) == '/') {
                i++;
            }
        }
        return DXTemplateNamePathUtil.DIR + str.substring(i);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public boolean getBoolean(String str, boolean z) {
        return Boolean.parseBoolean(getString(str, String.valueOf(z)));
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public int getInt(String str) {
        return getInt(str, 0);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public int getInt(String str, int i) {
        try {
            return Integer.parseInt(getString(str, String.valueOf(i)));
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public String getString(String str) {
        return getString(str, null);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public String getString(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("path must not be null.");
        }
        if (this.f52774d == null) {
            synchronized (this.f52775e) {
                try {
                    if (this.f52774d == null) {
                        LazyInputStream lazyInputStream = this.f52773c;
                        if (lazyInputStream != null) {
                            this.f52774d = new C12439f(lazyInputStream.loadInputStream());
                            this.f52773c.close();
                            this.f52773c = null;
                        } else {
                            this.f52774d = new C12442i(this.f52771a, this.f52772b);
                        }
                    }
                } finally {
                }
            }
        }
        String strM56079a = m56079a(str);
        return this.f52776f.containsKey(strM56079a) ? this.f52776f.get(strM56079a) != null ? this.f52776f.get(strM56079a) : str2 : this.f52774d.getString(strM56079a, str2);
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void overlayWith(LazyInputStream lazyInputStream) {
        this.f52773c = lazyInputStream;
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void overlayWith(InputStream inputStream) {
        overlayWith(m56078a(this.f52771a, inputStream));
    }

    @Override // com.huawei.agconnect.config.AGConnectServicesConfig
    public void setParam(String str, String str2) {
        this.f52776f.put(str, str2);
    }
}

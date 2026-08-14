package com.smartdigimkt.p1380o4;

import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.o4.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18416d {

    /* JADX INFO: renamed from: a */
    public int f68116a;

    /* JADX INFO: renamed from: b */
    public String f68117b;

    /* JADX INFO: renamed from: a */
    public abstract int mo77395a();

    /* JADX INFO: renamed from: a */
    public abstract void mo77396a(int i, String str, String str2);

    /* JADX INFO: renamed from: a */
    public final void m77402a(InterfaceC18415c interfaceC18415c) {
        if (C18417e.f68118c == null) {
            synchronized (C18417e.class) {
                try {
                    if (C18417e.f68118c == null) {
                        C18417e.f68118c = new C18417e();
                    }
                } finally {
                }
            }
        }
        C18417e.f68118c.m77403a(this, interfaceC18415c);
    }

    /* JADX INFO: renamed from: b */
    public abstract byte[] mo77397b();

    /* JADX INFO: renamed from: a */
    public static byte[] m77401a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(SymbolExpUtil.CHARSET_UTF8));
            gZIPOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }
}

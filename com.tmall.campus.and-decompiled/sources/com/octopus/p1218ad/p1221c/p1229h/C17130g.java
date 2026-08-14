package com.octopus.p1218ad.p1221c.p1229h;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.octopus.ad.c.h.g */
/* JADX INFO: compiled from: SignatureHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17130g {

    /* JADX INFO: renamed from: a */
    private String f62909a;

    /* JADX INFO: renamed from: b */
    private String f62910b;

    /* JADX INFO: renamed from: c */
    private final a f62911c;

    /* JADX INFO: renamed from: com.octopus.ad.c.h.g$a */
    /* JADX INFO: compiled from: SignatureHelper.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo74201a(String str, String str2, String str3);
    }

    public C17130g(a aVar) {
        this.f62911c = aVar;
    }

    /* JADX INFO: renamed from: a */
    public String m74211a(Context context, String str) {
        m74209a(context);
        m74210b(context);
        a aVar = this.f62911c;
        if (aVar == null) {
            return "";
        }
        String strMo74201a = aVar.mo74201a(this.f62909a, this.f62910b, str);
        return TextUtils.isEmpty(strMo74201a) ? "" : strMo74201a;
    }

    /* JADX INFO: renamed from: a */
    private void m74209a(Context context) {
        if (TextUtils.isEmpty(this.f62909a)) {
            this.f62909a = context.getPackageName();
            C17177f.m74449a("SignatureHelper", "Package name set to: " + this.f62909a);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m74210b(Context context) {
        if (TextUtils.isEmpty(this.f62910b)) {
            try {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(this.f62909a, 64).signatures;
                if (signatureArr != null && signatureArr.length > 0) {
                    this.f62910b = m74208a(signatureArr[0].toByteArray());
                    C17177f.m74449a("SignatureHelper", "SHA1 Signature calculated: " + this.f62910b);
                } else {
                    C17177f.m74453d("SignatureHelper", "No signatures found for package: " + this.f62909a);
                }
            } catch (PackageManager.NameNotFoundException e) {
                C17177f.m74450a("SignatureHelper", "Package name not found: " + this.f62909a, e);
            } catch (NoSuchAlgorithmException e2) {
                C17177f.m74450a("SignatureHelper", "SHA1 Algorithm not found", e2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private String m74208a(byte[] bArr) throws NoSuchAlgorithmException {
        byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(bArr);
        StringBuilder sb = new StringBuilder();
        for (byte b : bArrDigest) {
            sb.append(String.format("%02x", Integer.valueOf(b & 255)));
        }
        return sb.toString();
    }
}

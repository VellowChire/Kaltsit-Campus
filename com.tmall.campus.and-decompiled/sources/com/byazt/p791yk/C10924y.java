package com.byazt.p791yk;

import android.text.TextUtils;
import android.util.Base64;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.anythink.core.common.p115b.C4541e;
import com.byazt.p420hs.C8155a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.io.ByteArrayOutputStream;
import java.security.Key;
import java.security.KeyFactory;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yk.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10924y {

    /* JADX INFO: renamed from: vf */
    public static volatile C10924y f49731vf;

    /* JADX INFO: renamed from: a */
    public Key f49732a;

    /* JADX INFO: renamed from: t */
    public Cipher f49733t;

    private C10924y() {
        try {
            this.f49732a = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(C8155a.m36855a().m41468dd(), 0)));
            this.f49733t = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C10924y m53341vf() {
        if (f49731vf == null) {
            synchronized (C10924y.class) {
                try {
                    if (f49731vf == null) {
                        f49731vf = new C10924y();
                    }
                } finally {
                }
            }
        }
        return f49731vf;
    }

    /* JADX INFO: renamed from: vf */
    public String m53343vf(byte[] bArr) throws Exception {
        byte[] bArrDoFinal;
        if (bArr == null) {
            return null;
        }
        if (this.f49733t == null) {
            this.f49732a = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(C8155a.m36855a().m41468dd(), 0)));
            this.f49733t = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        }
        this.f49733t.init(1, this.f49732a);
        int length = bArr.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = length - i;
            if (i3 > 0) {
                if (i3 > 117) {
                    bArrDoFinal = this.f49733t.doFinal(bArr, i, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET);
                } else {
                    bArrDoFinal = this.f49733t.doFinal(bArr, i, i3);
                }
                byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                i2++;
                i = i2 * SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET;
            } else {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return Base64.encodeToString(byteArray, 2);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m53342vf(AbstractC10288t abstractC10288t) {
        if (abstractC10288t == null || MediationConstant.ADN_PANGLE.equals(abstractC10288t.getAdNetWorkName())) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(abstractC10288t.getAdTitle())) {
                jSONObject.putOpt("t", abstractC10288t.getAdTitle());
            }
            if (!TextUtils.isEmpty(abstractC10288t.getAdDescription())) {
                jSONObject.putOpt("d", abstractC10288t.getAdDescription());
            }
            jSONObject.putOpt(C4541e.f11120a, String.valueOf(abstractC10288t.getCpm()));
            if (!TextUtils.isEmpty(abstractC10288t.getAppName())) {
                jSONObject.putOpt(C3770a.f5519u, abstractC10288t.getAppName());
            }
            if (!TextUtils.isEmpty(abstractC10288t.getAuthorName())) {
                jSONObject.putOpt("aun", abstractC10288t.getAuthorName());
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        try {
            return m53343vf(jSONObject.toString().getBytes());
        } catch (Exception e2) {
            C8826qa.m41139vf(e2);
            return null;
        }
    }
}

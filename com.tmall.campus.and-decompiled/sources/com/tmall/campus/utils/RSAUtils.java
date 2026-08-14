package com.tmall.campus.utils;

import android.util.Base64;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: RSAUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004R#\u0010\u000b\u001a\n \u0006*\u0004\u0018\u00010\u00050\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/utils/RSAUtils;", "", "Ljava/security/PublicKey;", "getPublicKey", "()Ljava/security/PublicKey;", "Ljavax/crypto/Cipher;", "kotlin.jvm.PlatformType", "cipher$delegate", "Lkotlin/Lazy;", "getCipher", "()Ljavax/crypto/Cipher;", "cipher", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class RSAUtils {

    @NotNull
    public static final RSAUtils INSTANCE = new RSAUtils();

    /* JADX INFO: renamed from: cipher$delegate, reason: from kotlin metadata */
    @NotNull
    public static final Lazy cipher = LazyKt__LazyJVMKt.lazy(new Function0<Cipher>() { // from class: com.tmall.campus.utils.RSAUtils$cipher$2
        @Override // kotlin.jvm.functions.Function0
        public final Cipher invoke() throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
            Cipher cipher2 = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher2.init(2, RSAUtils.INSTANCE.getPublicKey());
            return cipher2;
        }
    });

    public final PublicKey getPublicKey() throws InvalidKeySpecException {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(AppInfo.INSTANCE.getExtraData("biz_public_key"), 2)));
        Intrinsics.checkNotNullExpressionValue(publicKeyGeneratePublic, "generatePublic(...)");
        return publicKeyGeneratePublic;
    }
}

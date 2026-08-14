package com.beizi.fusion;

import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: com.beizi.fusion.tj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6609tj {
    /* JADX INFO: renamed from: a */
    private static void m24664a(String str) {
        if (str.length() <= 10000) {
            return;
        }
        throw new NumberFormatException("Number string too large: " + str.substring(0, 30) + "...");
    }

    /* JADX INFO: renamed from: b */
    public static BigDecimal m24665b(String str) {
        m24664a(str);
        BigDecimal bigDecimal = new BigDecimal(str);
        if (Math.abs(bigDecimal.scale()) < 10000) {
            return bigDecimal;
        }
        throw new NumberFormatException("Number has unsupported scale: " + str);
    }

    /* JADX INFO: renamed from: c */
    public static BigInteger m24666c(String str) {
        m24664a(str);
        return new BigInteger(str);
    }
}

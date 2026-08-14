package com.alipay.p046ma.common.result;

import com.alipay.p046ma.decode.DecodeType;
import mtopsdk.mtop.intf.Mtop;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PRODUCT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public final class ResultMaType {
    private static final /* synthetic */ ResultMaType[] $VALUES;
    public static final ResultMaType ARCODE;
    public static final int AR_CODE = 65536;
    public static final int BAR_CODE = 0;

    /* JADX INFO: renamed from: DM */
    public static final ResultMaType f4828DM;
    public static final int DM_CODE = 1024;
    public static final ResultMaType EXPRESS;
    public static final int EXPRESS_CODE = 2;
    public static final ResultMaType MEDICINE;
    public static final ResultMaType PDF417;
    public static final int PDF417_CODE = 2048;
    public static final ResultMaType PRODUCT;

    /* JADX INFO: renamed from: QR */
    public static final ResultMaType f4829QR;
    public static final int QR_CODE = 1;
    public static final ResultMaType TB_ANTI_FAKE;
    private int discernType;
    private int type;

    public static ResultMaType valueOf(String str) {
        return (ResultMaType) Enum.valueOf(ResultMaType.class, str);
    }

    public static ResultMaType[] values() {
        return (ResultMaType[]) $VALUES.clone();
    }

    static {
        DecodeType decodeType = DecodeType.ONECODE;
        ResultMaType resultMaType = new ResultMaType(Mtop.InterfaceC25476Id.PRODUCT, 0, 0, decodeType.getCodeType());
        PRODUCT = resultMaType;
        DecodeType decodeType2 = DecodeType.QRCODE;
        ResultMaType resultMaType2 = new ResultMaType("QR", 1, 1, decodeType2.getCodeType());
        f4829QR = resultMaType2;
        ResultMaType resultMaType3 = new ResultMaType("MEDICINE", 2, 2, decodeType.getCodeType());
        MEDICINE = resultMaType3;
        ResultMaType resultMaType4 = new ResultMaType("EXPRESS", 3, 2, decodeType.getCodeType());
        EXPRESS = resultMaType4;
        ResultMaType resultMaType5 = new ResultMaType("TB_ANTI_FAKE", 4, 1, decodeType2.getCodeType());
        TB_ANTI_FAKE = resultMaType5;
        ResultMaType resultMaType6 = new ResultMaType("DM", 5, 1024, DecodeType.DMCODE.getCodeType());
        f4828DM = resultMaType6;
        ResultMaType resultMaType7 = new ResultMaType("PDF417", 6, 2048, DecodeType.PDF417.getCodeType());
        PDF417 = resultMaType7;
        ResultMaType resultMaType8 = new ResultMaType("ARCODE", 7, 65536, DecodeType.ARCODE.getCodeType());
        ARCODE = resultMaType8;
        $VALUES = new ResultMaType[]{resultMaType, resultMaType2, resultMaType3, resultMaType4, resultMaType5, resultMaType6, resultMaType7, resultMaType8};
    }

    private ResultMaType(String str, int i, int i2, int i3) {
        this.type = i2;
        this.discernType = i3;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getDiscernType() {
        return this.discernType;
    }
}

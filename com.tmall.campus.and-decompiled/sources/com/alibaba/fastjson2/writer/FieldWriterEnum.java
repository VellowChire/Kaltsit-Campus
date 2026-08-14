package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.SymbolTable;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.IOUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public class FieldWriterEnum extends FieldWriter {
    public final Enum[] enumConstants;
    public final Class enumType;
    public final long[] hashCodes;
    public final long[] hashCodesSymbolCache;
    public final char[][] utf16ValueCache;
    public final byte[][] utf8ValueCache;
    public final char[][] valueNameCacheUTF16;
    public final byte[][] valueNameCacheUTF8;

    public FieldWriterEnum(String str, int i, long j, String str2, String str3, Type type, Class<? extends Enum> cls, Field field, Method method) {
        super(str, i, j, str2, str3, type, cls, field, method);
        this.enumType = cls;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        this.enumConstants = enumArr;
        this.hashCodes = new long[enumArr.length];
        this.hashCodesSymbolCache = new long[enumArr.length];
        int i2 = 0;
        while (true) {
            Enum[] enumArr2 = this.enumConstants;
            if (i2 < enumArr2.length) {
                this.hashCodes[i2] = Fnv.hashCode64(enumArr2[i2].name());
                i2++;
            } else {
                this.valueNameCacheUTF8 = new byte[enumArr2.length][];
                this.valueNameCacheUTF16 = new char[enumArr2.length][];
                this.utf8ValueCache = new byte[enumArr2.length][];
                this.utf16ValueCache = new char[enumArr2.length][];
                return;
            }
        }
    }

    public final void writeEnumJSONB(JSONWriter jSONWriter, Enum r11) {
        if (r11 == null) {
            return;
        }
        long features = jSONWriter.getFeatures(this.features);
        long j = JSONWriter.Feature.WriteEnumUsingToString.mask;
        boolean z = ((JSONWriter.Feature.WriteEnumsUsingName.mask | j) & features) == 0;
        boolean z2 = (features & j) != 0;
        int iOrdinal = r11.ordinal();
        if (z2) {
            writeJSONBToString(jSONWriter, r11, null);
        } else if (z) {
            jSONWriter.writeNameRaw(this.nameJSONB, this.hashCode);
            jSONWriter.writeInt32(iOrdinal);
        } else {
            writeFieldName(jSONWriter);
            jSONWriter.writeString(r11.name());
        }
    }

    public final void writeJSONBToString(JSONWriter jSONWriter, Enum r4, SymbolTable symbolTable) {
        jSONWriter.writeNameRaw(this.nameJSONB, this.hashCode);
        jSONWriter.writeString(r4.toString());
    }

    public final void writeEnum(JSONWriter jSONWriter, Enum r12) {
        long features = jSONWriter.getFeatures(this.features);
        if ((JSONWriter.Feature.WriteEnumUsingToString.mask & features) == 0) {
            if (jSONWriter.jsonb) {
                writeEnumJSONB(jSONWriter, r12);
                return;
            }
            boolean z = false;
            boolean z2 = (JSONWriter.Feature.UnquoteFieldName.mask & features) != 0;
            boolean z3 = jSONWriter.utf8;
            if (!z3 && jSONWriter.utf16) {
                z = true;
            }
            int iOrdinal = r12.ordinal();
            if ((features & JSONWriter.Feature.WriteEnumUsingOrdinal.mask) != 0) {
                if (!z2) {
                    if (z3) {
                        byte[][] bArr = this.utf8ValueCache;
                        byte[] bytes = bArr[iOrdinal];
                        if (bytes == null) {
                            bytes = getBytes(iOrdinal);
                            bArr[iOrdinal] = bytes;
                        }
                        jSONWriter.writeNameRaw(bytes);
                        return;
                    }
                    if (z) {
                        char[][] cArr = this.utf16ValueCache;
                        char[] chars = cArr[iOrdinal];
                        if (chars == null) {
                            chars = getChars(iOrdinal);
                            cArr[iOrdinal] = chars;
                        }
                        jSONWriter.writeNameRaw(chars);
                        return;
                    }
                }
                writeFieldName(jSONWriter);
                jSONWriter.writeInt32(iOrdinal);
                return;
            }
            if (!z2) {
                if (z3) {
                    byte[][] bArr2 = this.valueNameCacheUTF8;
                    byte[] nameBytes = bArr2[iOrdinal];
                    if (nameBytes == null) {
                        nameBytes = getNameBytes(iOrdinal);
                        bArr2[iOrdinal] = nameBytes;
                    }
                    jSONWriter.writeNameRaw(nameBytes);
                    return;
                }
                if (z) {
                    char[][] cArr2 = this.valueNameCacheUTF16;
                    char[] nameChars = cArr2[iOrdinal];
                    if (nameChars == null) {
                        nameChars = getNameChars(iOrdinal);
                        cArr2[iOrdinal] = nameChars;
                    }
                    jSONWriter.writeNameRaw(nameChars);
                    return;
                }
            }
        }
        writeFieldName(jSONWriter);
        jSONWriter.writeString(r12.toString());
    }

    public final char[] getNameChars(int i) {
        String strName = this.enumConstants[i].name();
        char[] cArr = this.nameWithColonUTF16;
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length + strName.length() + 2);
        cArrCopyOf[this.nameWithColonUTF16.length] = Typography.quote;
        strName.getChars(0, strName.length(), cArrCopyOf, this.nameWithColonUTF16.length + 1);
        cArrCopyOf[cArrCopyOf.length - 1] = Typography.quote;
        return cArrCopyOf;
    }

    public final byte[] getNameBytes(int i) {
        byte[] bytes = this.enumConstants[i].name().getBytes(StandardCharsets.UTF_8);
        byte[] bArr = this.nameWithColonUTF8;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + bytes.length + 2);
        byte[] bArr2 = this.nameWithColonUTF8;
        bArrCopyOf[bArr2.length] = 34;
        int length = bArr2.length + 1;
        int length2 = bytes.length;
        int i2 = 0;
        while (i2 < length2) {
            bArrCopyOf[length] = bytes[i2];
            i2++;
            length++;
        }
        bArrCopyOf[bArrCopyOf.length - 1] = 34;
        return bArrCopyOf;
    }

    public final char[] getChars(int i) {
        int iStringSize = IOUtils.stringSize(i);
        char[] cArr = this.nameWithColonUTF16;
        char[] cArrCopyOf = Arrays.copyOf(cArr, cArr.length + iStringSize);
        char[] cArrCopyOf2 = Arrays.copyOf(cArrCopyOf, cArrCopyOf.length);
        IOUtils.writeInt32(cArrCopyOf2, 0, i);
        return cArrCopyOf2;
    }

    public final byte[] getBytes(int i) {
        int iStringSize = IOUtils.stringSize(i);
        byte[] bArr = this.nameWithColonUTF8;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + iStringSize);
        byte[] bArrCopyOf2 = Arrays.copyOf(bArrCopyOf, bArrCopyOf.length);
        IOUtils.writeInt32(bArrCopyOf2, this.nameWithColonUTF8.length, i);
        return bArrCopyOf2;
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public final void writeValue(JSONWriter jSONWriter, Object obj) {
        jSONWriter.writeEnum((Enum) getFieldValue(obj));
    }

    @Override // com.alibaba.fastjson2.writer.FieldWriter
    public boolean write(JSONWriter jSONWriter, Object obj) {
        Enum r7 = (Enum) getFieldValue(obj);
        if (r7 != null) {
            if (jSONWriter.jsonb) {
                writeEnumJSONB(jSONWriter, r7);
            } else {
                writeEnum(jSONWriter, r7);
            }
            return true;
        }
        if (((this.features | jSONWriter.getFeatures()) & JSONWriter.Feature.WriteNulls.mask) == 0) {
            return false;
        }
        writeFieldName(jSONWriter);
        jSONWriter.writeNull();
        return true;
    }
}

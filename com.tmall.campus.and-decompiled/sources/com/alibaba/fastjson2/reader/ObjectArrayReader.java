package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectArrayReader extends ObjectReaderPrimitive {
    public static final ObjectArrayReader INSTANCE = new ObjectArrayReader();

    @Override // com.alibaba.fastjson2.reader.ObjectReaderPrimitive, com.alibaba.fastjson2.reader.ObjectReader
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    public ObjectArrayReader() {
        super(Object[].class);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object[] createInstance(Collection collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            objArr[i] = it.next();
            i++;
        }
        return objArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    @Override // com.alibaba.fastjson2.reader.ObjectReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object string;
        if (jSONReader.nextIfNullOrEmptyString()) {
            return null;
        }
        if (jSONReader.nextIfArrayStart()) {
            Object[] objArrCopyOf = new Object[16];
            int i = 0;
            while (!jSONReader.nextIfArrayEnd()) {
                int i2 = i + 1;
                if (i2 - objArrCopyOf.length > 0) {
                    int length = objArrCopyOf.length;
                    int i3 = length + (length >> 1);
                    if (i3 - i2 < 0) {
                        i3 = i2;
                    }
                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, i3);
                }
                char cCurrent = jSONReader.current();
                if (cCurrent == '\"') {
                    string = jSONReader.readString();
                } else if (cCurrent == '+') {
                    string = jSONReader.readNumber();
                } else if (cCurrent == '[') {
                    string = jSONReader.readArray();
                } else if (cCurrent == 'f') {
                    string = Boolean.valueOf(jSONReader.readBoolValue());
                } else if (cCurrent == 'n') {
                    jSONReader.readNull();
                    string = null;
                } else if (cCurrent != 't') {
                    if (cCurrent != '{') {
                        if (cCurrent != '-' && cCurrent != '.') {
                            switch (cCurrent) {
                                case '0':
                                case '1':
                                case '2':
                                case '3':
                                case '4':
                                case '5':
                                case '6':
                                case '7':
                                case '8':
                                case '9':
                                    break;
                                default:
                                    throw new JSONException(jSONReader.info());
                            }
                        }
                        string = jSONReader.readNumber();
                    } else {
                        string = jSONReader.readObject();
                    }
                }
                objArrCopyOf[i] = string;
                i = i2;
            }
            jSONReader.nextIfComma();
            return Arrays.copyOf(objArrCopyOf, i);
        }
        throw new JSONException(jSONReader.info("TODO"));
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Object any;
        ObjectReader objectReaderCheckAutoType;
        if (jSONReader.getType() == -110 && (objectReaderCheckAutoType = jSONReader.checkAutoType(Object[].class, 20315L, j)) != this) {
            return objectReaderCheckAutoType.readJSONBObject(jSONReader, type, obj, j);
        }
        int iStartArray = jSONReader.startArray();
        if (iStartArray == -1) {
            return null;
        }
        Object[] objArr = new Object[iStartArray];
        for (int i = 0; i < iStartArray; i++) {
            byte type2 = jSONReader.getType();
            if (type2 >= 73 && type2 <= 125) {
                any = jSONReader.readString();
            } else if (type2 == -110) {
                ObjectReader objectReaderCheckAutoType2 = jSONReader.checkAutoType(Object.class, 0L, j);
                if (objectReaderCheckAutoType2 != null) {
                    any = objectReaderCheckAutoType2.readJSONBObject(jSONReader, null, null, j);
                } else {
                    any = jSONReader.readAny();
                }
            } else if (type2 == -81) {
                jSONReader.next();
                any = null;
            } else if (type2 == -79) {
                jSONReader.next();
                any = Boolean.TRUE;
            } else if (type2 == -80) {
                jSONReader.next();
                any = Boolean.FALSE;
            } else if (type2 == -66) {
                any = Long.valueOf(jSONReader.readInt64Value());
            } else {
                any = jSONReader.readAny();
            }
            objArr[i] = any;
        }
        return objArr;
    }
}

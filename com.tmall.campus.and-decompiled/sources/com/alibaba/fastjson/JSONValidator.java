package com.alibaba.fastjson;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes2.dex */
public abstract class JSONValidator implements Cloneable {

    /* JADX INFO: renamed from: ch */
    protected char f4388ch;
    protected boolean eof;
    protected Type type;
    protected int pos = -1;
    protected int count = 0;
    protected boolean supportMultiValue = true;

    public enum Type {
        Object,
        Array,
        Value
    }

    public static final boolean isWhiteSpace(char c) {
        return c == ' ' || c == '\t' || c == '\r' || c == '\n' || c == '\f' || c == '\b';
    }

    public void close() throws IOException {
    }

    public abstract void next();

    public static JSONValidator fromUtf8(byte[] bArr) {
        return new UTF8Validator(bArr);
    }

    public static JSONValidator fromUtf8(InputStream inputStream) {
        return new UTF8InputStreamValidator(inputStream);
    }

    public static JSONValidator from(String str) {
        return new UTF16Validator(str);
    }

    public static JSONValidator from(Reader reader) {
        return new ReaderValidator(reader);
    }

    public Type getType() {
        return this.type;
    }

    public boolean validate() {
        do {
            any();
            this.count++;
            if (!this.supportMultiValue || this.eof) {
                break;
            }
            skipWhiteSpace();
        } while (!this.eof);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void any() {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        char c6;
        char c7;
        char c8;
        char c9 = this.f4388ch;
        if (c9 != '\"') {
            if (c9 != '+' && c9 != '-') {
                if (c9 == '[') {
                    next();
                    skipWhiteSpace();
                    if (this.f4388ch == ']') {
                        next();
                        this.type = Type.Array;
                        return;
                    }
                    while (true) {
                        any();
                        skipWhiteSpace();
                        char c10 = this.f4388ch;
                        if (c10 == ',') {
                            next();
                            skipWhiteSpace();
                        } else {
                            if (c10 == ']') {
                                next();
                                this.type = Type.Array;
                                return;
                            }
                            error();
                        }
                    }
                } else {
                    if (c9 == 'f') {
                        next();
                        if (this.f4388ch != 'a') {
                            error();
                        }
                        next();
                        if (this.f4388ch != 'l') {
                            error();
                        }
                        next();
                        if (this.f4388ch != 's') {
                            error();
                        }
                        next();
                        if (this.f4388ch != 'e') {
                            error();
                        }
                        next();
                        if (!isWhiteSpace(this.f4388ch) || (c6 = this.f4388ch) == ',' || c6 == ']' || c6 == '}' || c6 == 0) {
                            this.type = Type.Value;
                            return;
                        }
                        error();
                        next();
                        if (this.f4388ch != 'u') {
                            error();
                        }
                        next();
                        if (this.f4388ch != 'l') {
                            error();
                        }
                        next();
                        if (this.f4388ch != 'l') {
                            error();
                        }
                        next();
                        if (!isWhiteSpace(this.f4388ch) || (c7 = this.f4388ch) == ',' || c7 == ']' || c7 == '}' || c7 == 0) {
                            this.type = Type.Value;
                            return;
                        }
                        error();
                    } else {
                        if (c9 == 'n') {
                            next();
                            if (this.f4388ch != 'u') {
                            }
                            next();
                            if (this.f4388ch != 'l') {
                            }
                            next();
                            if (this.f4388ch != 'l') {
                            }
                            next();
                            if (!isWhiteSpace(this.f4388ch)) {
                            }
                            this.type = Type.Value;
                            return;
                        }
                        if (c9 == 't') {
                            next();
                            if (this.f4388ch != 'r') {
                                error();
                            }
                            next();
                            if (this.f4388ch != 'u') {
                                error();
                            }
                            next();
                            if (this.f4388ch != 'e') {
                                error();
                            }
                            next();
                            if (isWhiteSpace(this.f4388ch) || (c8 = this.f4388ch) == ',' || c8 == ']' || c8 == '}' || c8 == 0) {
                                this.type = Type.Value;
                                return;
                            }
                            error();
                            next();
                            if (this.f4388ch != 'a') {
                            }
                            next();
                            if (this.f4388ch != 'l') {
                            }
                            next();
                            if (this.f4388ch != 's') {
                            }
                            next();
                            if (this.f4388ch != 'e') {
                            }
                            next();
                            if (!isWhiteSpace(this.f4388ch)) {
                            }
                            this.type = Type.Value;
                            return;
                        }
                        if (c9 != '{') {
                            switch (c9) {
                            }
                            return;
                        }
                        next();
                        skipWhiteSpace();
                        if (this.f4388ch == '}') {
                            next();
                            this.type = Type.Object;
                            return;
                        }
                        while (true) {
                            if (this.f4388ch == '\"') {
                                fieldName();
                            } else {
                                error();
                            }
                            skipWhiteSpace();
                            if (this.f4388ch == ':') {
                                next();
                            } else {
                                error();
                            }
                            skipWhiteSpace();
                            any();
                            skipWhiteSpace();
                            char c11 = this.f4388ch;
                            if (c11 == ',') {
                                next();
                                skipWhiteSpace();
                            } else if (c11 == '}') {
                                next();
                                this.type = Type.Object;
                                return;
                            }
                        }
                    }
                    error();
                    return;
                }
            }
            if (c9 == '-' || c9 == '+') {
                next();
                skipWhiteSpace();
                char c12 = this.f4388ch;
                if (c12 < '0' || c12 > '9') {
                    error();
                }
            }
            do {
                next();
                c = this.f4388ch;
                if (c >= '0') {
                }
                if (c == '.') {
                    next();
                    char c13 = this.f4388ch;
                    if (c13 < '0' || c13 > '9') {
                        error();
                    }
                    while (true) {
                        char c14 = this.f4388ch;
                        if (c14 >= '0' && c14 <= '9') {
                            next();
                        }
                    }
                }
                c2 = this.f4388ch;
                if (c2 != 'e' || c2 == 'E') {
                    next();
                    c3 = this.f4388ch;
                    if (c3 != '-' || c3 == '+') {
                        next();
                    }
                    c4 = this.f4388ch;
                    if (c4 < '0' && c4 <= '9') {
                        next();
                    } else {
                        error();
                    }
                    while (true) {
                        c5 = this.f4388ch;
                        if (c5 < '0' && c5 <= '9') {
                            next();
                        }
                    }
                }
                this.type = Type.Value;
                return;
            } while (c <= '9');
            if (c == '.') {
            }
            c2 = this.f4388ch;
            if (c2 != 'e') {
                next();
                c3 = this.f4388ch;
                if (c3 != '-') {
                    next();
                    c4 = this.f4388ch;
                    if (c4 < '0') {
                        error();
                        while (true) {
                            c5 = this.f4388ch;
                            if (c5 < '0') {
                            }
                            next();
                        }
                    }
                }
            }
            this.type = Type.Value;
            return;
        }
        next();
        while (true) {
            char c15 = this.f4388ch;
            if (c15 == '\\') {
                next();
                if (this.f4388ch == 'u') {
                    next();
                    next();
                    next();
                    next();
                    next();
                } else {
                    next();
                }
            } else {
                if (c15 == '\"') {
                    next();
                    this.type = Type.Value;
                    return;
                }
                next();
            }
        }
    }

    public void fieldName() {
        next();
        while (true) {
            char c = this.f4388ch;
            if (c == '\\') {
                next();
                if (this.f4388ch == 'u') {
                    next();
                    next();
                    next();
                    next();
                    next();
                } else {
                    next();
                }
            } else {
                if (c == '\"') {
                    next();
                    return;
                }
                next();
            }
        }
    }

    public void error() {
        throw new JSONException("error : " + this.pos);
    }

    public void skipWhiteSpace() {
        while (isWhiteSpace(this.f4388ch)) {
            next();
        }
    }

    public static class UTF8Validator extends JSONValidator {
        private final byte[] bytes;

        public UTF8Validator(byte[] bArr) {
            this.bytes = bArr;
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i = this.pos + 1;
            this.pos = i;
            byte[] bArr = this.bytes;
            if (i >= bArr.length) {
                this.f4388ch = (char) 0;
                this.eof = true;
            } else {
                this.f4388ch = (char) bArr[i];
            }
        }
    }

    public static class UTF8InputStreamValidator extends JSONValidator {
        private static final ThreadLocal<byte[]> bufLocal = new ThreadLocal<>();
        private byte[] buf;

        /* JADX INFO: renamed from: is */
        private final InputStream f4390is;
        private int end = -1;
        private int readCount = 0;

        public UTF8InputStreamValidator(InputStream inputStream) {
            this.f4390is = inputStream;
            ThreadLocal<byte[]> threadLocal = bufLocal;
            byte[] bArr = threadLocal.get();
            this.buf = bArr;
            if (bArr != null) {
                threadLocal.set(null);
            } else {
                this.buf = new byte[8192];
            }
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i = this.pos;
            if (i < this.end) {
                byte[] bArr = this.buf;
                int i2 = i + 1;
                this.pos = i2;
                this.f4388ch = (char) bArr[i2];
                return;
            }
            if (this.eof) {
                return;
            }
            try {
                InputStream inputStream = this.f4390is;
                byte[] bArr2 = this.buf;
                int i3 = inputStream.read(bArr2, 0, bArr2.length);
                this.readCount++;
                if (i3 > 0) {
                    this.f4388ch = (char) this.buf[0];
                    this.pos = 0;
                    this.end = i3 - 1;
                } else {
                    if (i3 == -1) {
                        this.pos = 0;
                        this.end = 0;
                        this.buf = null;
                        this.f4388ch = (char) 0;
                        this.eof = true;
                        return;
                    }
                    this.pos = 0;
                    this.end = 0;
                    this.buf = null;
                    this.f4388ch = (char) 0;
                    this.eof = true;
                    throw new JSONException("read error");
                }
            } catch (IOException unused) {
                throw new JSONException("read error");
            }
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void error() {
            throw new JSONException("error, readCount " + this.readCount + ", valueCount : " + this.count + ", pos " + this.pos);
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void close() throws IOException {
            bufLocal.set(this.buf);
            this.f4390is.close();
        }
    }

    public static class UTF16Validator extends JSONValidator {
        private final String str;

        public UTF16Validator(String str) {
            this.str = str;
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i = this.pos + 1;
            this.pos = i;
            if (i >= this.str.length()) {
                this.f4388ch = (char) 0;
                this.eof = true;
            } else {
                this.f4388ch = this.str.charAt(this.pos);
            }
        }
    }

    public static class ReaderValidator extends JSONValidator {
        private static final ThreadLocal<char[]> bufLocal = new ThreadLocal<>();
        private char[] buf;

        /* JADX INFO: renamed from: r */
        final Reader f4389r;
        private int end = -1;
        private int readCount = 0;

        public ReaderValidator(Reader reader) {
            this.f4389r = reader;
            ThreadLocal<char[]> threadLocal = bufLocal;
            char[] cArr = threadLocal.get();
            this.buf = cArr;
            if (cArr != null) {
                threadLocal.set(null);
            } else {
                this.buf = new char[8192];
            }
            next();
            skipWhiteSpace();
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void next() {
            int i = this.pos;
            if (i < this.end) {
                char[] cArr = this.buf;
                int i2 = i + 1;
                this.pos = i2;
                this.f4388ch = cArr[i2];
                return;
            }
            if (this.eof) {
                return;
            }
            try {
                Reader reader = this.f4389r;
                char[] cArr2 = this.buf;
                int i3 = reader.read(cArr2, 0, cArr2.length);
                this.readCount++;
                if (i3 > 0) {
                    this.f4388ch = this.buf[0];
                    this.pos = 0;
                    this.end = i3 - 1;
                } else {
                    if (i3 == -1) {
                        this.pos = 0;
                        this.end = 0;
                        this.buf = null;
                        this.f4388ch = (char) 0;
                        this.eof = true;
                        return;
                    }
                    this.pos = 0;
                    this.end = 0;
                    this.buf = null;
                    this.f4388ch = (char) 0;
                    this.eof = true;
                    throw new JSONException("read error");
                }
            } catch (IOException unused) {
                throw new JSONException("read error");
            }
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void error() {
            throw new JSONException("error, readCount " + this.readCount + ", valueCount : " + this.count + ", pos " + this.pos);
        }

        @Override // com.alibaba.fastjson.JSONValidator
        public void close() throws IOException {
            bufLocal.set(this.buf);
            this.f4389r.close();
        }
    }
}

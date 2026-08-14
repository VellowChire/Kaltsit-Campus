package com.taobao.monitor.performance.cpu;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes6.dex */
public final class FileParser {
    public final byte[] mBuffer;
    public final int mBufferSize;
    public char mChar;
    public char mPrev;
    public int mPosition = -1;
    public boolean mIsValid = true;
    public boolean mRewound = false;

    public FileParser(byte[] bArr, int i) {
        this.mBuffer = bArr;
        this.mBufferSize = i;
    }

    public FileParser reset() throws ParseException {
        if (this.mBuffer == null || this.mBufferSize <= 0) {
            throw new RuntimeException("can not parse null buffer.");
        }
        this.mIsValid = true;
        this.mPosition = -1;
        this.mChar = (char) 0;
        this.mPrev = (char) 0;
        this.mRewound = false;
        return this;
    }

    public boolean hasNext() {
        if (!this.mIsValid) {
            return false;
        }
        int i = this.mPosition;
        int i2 = this.mBufferSize;
        return i <= i2 + (-1) && i < i2 - 1;
    }

    public final void next() {
        int i = this.mPosition + 1;
        this.mPosition = i;
        this.mPrev = this.mChar;
        this.mChar = (char) this.mBuffer[i];
        this.mRewound = false;
    }

    public final void rewind() {
        if (this.mRewound) {
            throw new RuntimeException("Can only rewind one step!");
        }
        this.mPosition--;
        this.mChar = this.mPrev;
        this.mRewound = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r0 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        r3.flip();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        throw new java.lang.RuntimeException("Couldn't read string because file ended!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CharBuffer readWord(CharBuffer charBuffer) {
        charBuffer.clear();
        boolean z = true;
        while (true) {
            if (!hasNext()) {
                break;
            }
            next();
            if (!Character.isWhitespace(this.mChar)) {
                if (!charBuffer.hasRemaining()) {
                    CharBuffer charBufferAllocate = CharBuffer.allocate(charBuffer.capacity() * 2);
                    charBuffer.flip();
                    charBufferAllocate.put(charBuffer);
                    charBuffer = charBufferAllocate;
                }
                charBuffer.put(this.mChar);
                z = false;
            } else {
                if (z) {
                    throw new RuntimeException("Couldn't read string!");
                }
                rewind();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r4 != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        return r0 * r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0040, code lost:
    
        throw new java.lang.RuntimeException("Couldn't read number because the file ended!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readNumber() {
        long j = 1;
        long j2 = 0;
        boolean z = true;
        while (true) {
            if (!hasNext()) {
                break;
            }
            next();
            char c = this.mChar;
            if (c >= '0' && c <= '9') {
                j2 = (j2 * 10) + ((long) (c - '0'));
            } else {
                if (!z) {
                    rewind();
                    break;
                }
                if (c != '-') {
                    throw new RuntimeException("Couldn't read number!");
                }
                j = -1;
            }
            z = false;
        }
    }

    public CharBuffer readToSymbol(char c, CharBuffer charBuffer) {
        charBuffer.clear();
        boolean z = true;
        while (true) {
            if (!hasNext()) {
                break;
            }
            next();
            if (c != this.mChar) {
                if (!charBuffer.hasRemaining()) {
                    CharBuffer charBufferAllocate = CharBuffer.allocate(charBuffer.capacity() * 2);
                    charBuffer.flip();
                    charBufferAllocate.put(charBuffer);
                    charBuffer = charBufferAllocate;
                }
                charBuffer.put(this.mChar);
                z = false;
            } else {
                if (z) {
                    return charBuffer;
                }
                rewind();
            }
        }
        if (z) {
            throw new RuntimeException("Couldn't read string because file ended!");
        }
        charBuffer.flip();
        return charBuffer;
    }

    public void skipSpaces() {
        skipPast(' ');
    }

    public void skipLeftBrace() {
        skipPast(DinamicTokenizer.TokenLPR);
    }

    public void skipPast(char c) {
        boolean z = false;
        while (hasNext()) {
            next();
            if (this.mChar == c) {
                z = true;
            } else if (z) {
                rewind();
                return;
            }
        }
    }
}

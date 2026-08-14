package com.kwad.sdk.pngencrypt;

import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes5.dex */
public class DeflatedChunksSet {
    protected final boolean bjR;
    protected byte[] bkh;
    private int bki;
    private int bkj;
    private int bkk;
    State bkl;
    private final boolean bkm;
    private AbstractC15505d bkn;
    private long bko;
    private long bkp;
    int bkq;
    int bkr;
    public final String bks;
    private Inflater inf;

    /* JADX INFO: renamed from: SR */
    public void mo70473SR() {
    }

    public enum State {
        WAITING_FOR_INPUT,
        ROW_READY,
        DONE,
        CLOSED;

        public final boolean isDone() {
            return this == DONE || this == CLOSED;
        }

        public final boolean isClosed() {
            return this == CLOSED;
        }
    }

    public DeflatedChunksSet(String str, boolean z, int i, int i2, Inflater inflater, byte[] bArr) {
        State state = State.WAITING_FOR_INPUT;
        this.bkl = state;
        this.bko = 0L;
        this.bkp = 0L;
        this.bkq = -1;
        this.bkr = -1;
        this.bks = str;
        this.bjR = z;
        this.bkj = i;
        if (i <= 0 || i2 < i) {
            throw new PngjException("bad inital row len " + i);
        }
        if (inflater != null) {
            this.inf = inflater;
            this.bkm = false;
        } else {
            this.inf = new Inflater();
            this.bkm = true;
        }
        this.bkh = (bArr == null || bArr.length < i) ? new byte[i2] : bArr;
        this.bkk = -1;
        this.bkl = state;
        try {
            m70478fk(i);
        } catch (RuntimeException e) {
            close();
            throw e;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m70476a(AbstractC15505d abstractC15505d) {
        if (!this.bks.equals(abstractC15505d.m70466SD().f59703id)) {
            new PngjException("Bad chunk inside IdatSet, id:" + abstractC15505d.m70466SD().f59703id + ", expected:" + this.bks);
        }
        this.bkn = abstractC15505d;
        int i = this.bkq + 1;
        this.bkq = i;
        int i2 = this.bkr;
        if (i2 >= 0) {
            abstractC15505d.m70563fj(i + i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m70477b(byte[] bArr, int i, int i2) {
        this.bko += (long) i2;
        if (i2 <= 0 || this.bkl.isDone()) {
            return;
        }
        if (this.bkl == State.ROW_READY) {
            new PngjException("this should only be called if waitingForMoreInput");
        }
        if (this.inf.needsDictionary() || !this.inf.needsInput()) {
            throw new RuntimeException("should not happen");
        }
        this.inf.setInput(bArr, i, i2);
        if (this.bjR) {
            while (m70471SQ()) {
                m70478fk(mo70474SS());
                isDone();
            }
            return;
        }
        m70471SQ();
    }

    /* JADX INFO: renamed from: SQ */
    private boolean m70471SQ() {
        State state;
        int iInflate;
        try {
            if (this.bkl == State.ROW_READY) {
                new PngjException("invalid state");
            }
            if (this.bkl.isDone()) {
                return false;
            }
            byte[] bArr = this.bkh;
            if (bArr == null || bArr.length < this.bkj) {
                this.bkh = new byte[this.bkj];
            }
            if (this.bki < this.bkj && !this.inf.finished()) {
                try {
                    Inflater inflater = this.inf;
                    byte[] bArr2 = this.bkh;
                    int i = this.bki;
                    iInflate = inflater.inflate(bArr2, i, this.bkj - i);
                } catch (DataFormatException e) {
                    new PngjException("error decompressing zlib stream ", e);
                    iInflate = 0;
                }
                this.bki += iInflate;
                this.bkp += (long) iInflate;
            }
            if (this.bki == this.bkj) {
                state = State.ROW_READY;
            } else if (!this.inf.finished()) {
                state = State.WAITING_FOR_INPUT;
            } else if (this.bki > 0) {
                state = State.ROW_READY;
            } else {
                state = State.DONE;
            }
            this.bkl = state;
            if (state != State.ROW_READY) {
                return false;
            }
            mo70473SR();
            return true;
        } catch (RuntimeException e2) {
            close();
            throw e2;
        }
    }

    /* JADX INFO: renamed from: SS */
    public int mo70474SS() {
        throw new PngjException("not implemented");
    }

    /* JADX INFO: renamed from: fk */
    public final void m70478fk(int i) {
        this.bki = 0;
        this.bkk++;
        if (i <= 0) {
            this.bkj = 0;
            m70472Gr();
        } else {
            if (this.inf.finished()) {
                this.bkj = 0;
                m70472Gr();
                return;
            }
            this.bkl = State.WAITING_FOR_INPUT;
            this.bkj = i;
            if (this.bjR) {
                return;
            }
            m70471SQ();
        }
    }

    public final boolean isDone() {
        return this.bkl.isDone();
    }

    public final boolean isClosed() {
        return this.bkl.isClosed();
    }

    /* JADX INFO: renamed from: ho */
    public final boolean m70479ho(String str) {
        if (this.bkl.isClosed()) {
            return false;
        }
        if (str.equals(this.bks)) {
            return true;
        }
        if (this.bkl.isDone()) {
            if (!this.bkl.isClosed()) {
                close();
            }
            return false;
        }
        throw new PngjException("Unexpected chunk " + str + " while " + this.bks + " set is not done");
    }

    public void close() {
        Inflater inflater;
        try {
            if (!this.bkl.isClosed()) {
                this.bkl = State.CLOSED;
            }
            if (!this.bkm || (inflater = this.inf) == null) {
                return;
            }
            inflater.end();
            this.inf = null;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: Gr */
    public final void m70472Gr() {
        if (isDone()) {
            return;
        }
        this.bkl = State.DONE;
    }

    /* JADX INFO: renamed from: ST */
    public final int m70475ST() {
        return this.bkk;
    }

    public String toString() {
        return new StringBuilder("idatSet : " + this.bkn.m70466SD().f59703id + " state=" + this.bkl + " rows=" + this.bkk + " bytes=" + this.bko + "/" + this.bkp).toString();
    }
}

package com.alibaba.motu.watch.stack;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadMsg$$ {
    public final String _name;
    public final StackTraceElement[] _stackTrace;

    public class _Thread extends Throwable {
        private _Thread(_Thread _thread) {
            super(ThreadMsg$$.this._name, _thread);
        }

        @Override // java.lang.Throwable
        public Throwable fillInStackTrace() {
            setStackTrace(ThreadMsg$$.this._stackTrace);
            return this;
        }
    }

    public ThreadMsg$$(String str, StackTraceElement[] stackTraceElementArr) {
        this._name = str;
        this._stackTrace = stackTraceElementArr;
    }
}

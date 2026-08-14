package p007cj.mobile.p015wm.okhttp.exception;

import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class StorageException extends Exception {
    public static final long serialVersionUID = 178946465;

    public StorageException() {
    }

    public StorageException(String str) {
        super(str);
    }

    public StorageException(String str, Throwable th) {
        super(str, th);
    }

    public StorageException(Throwable th) {
        super(th);
    }

    public static StorageException NOT_AVAILABLE() {
        return new StorageException(dexc.dexa("TEDbse!jto(u!bwbjmbcmf-!qmfbtf!difdl!TE!dbse!boe!qfsnjttjpo;!XSJUF`FYUFSOBM`TUPSBHF-!boe!zpv!nvtu!qbz!buufoujpo!up!Boespje7/1!SvoUjnf!Qfsnjttjpot\""));
    }
}

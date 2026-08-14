package com.ali.user.open.core.message;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class Message implements Cloneable {
    public int code;
    public String message;

    public static Message create(int i, Object... objArr) {
        return MessageUtils.createMessage(i, objArr);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}

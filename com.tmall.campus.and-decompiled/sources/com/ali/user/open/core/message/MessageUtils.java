package com.ali.user.open.core.message;

import com.ali.user.open.core.context.KernelContext;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.core.util.ResourceUtils;
import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MessageUtils {
    private static final Message defaultMessageNotFoundMessage;
    private static final Message defaultUnknownErrorMessage;
    private static Message messageNotFoundMessage;
    private static Message unknownErrorMessage;
    private static Map<Integer, Message> cachedMessageMetas = new HashMap();
    private static ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private static final Object defaultMessageLoadLock = new Object();

    static {
        Message message = new Message();
        defaultMessageNotFoundMessage = message;
        message.code = 1;
        message.message = "";
        Message message2 = new Message();
        defaultUnknownErrorMessage = message2;
        message2.code = 2;
        message2.message = "系统异常，请稍后再试";
    }

    public static Message createMessage(int i, Object... objArr) {
        try {
            lock.readLock().lock();
            Message messageLoadMessage = cachedMessageMetas.get(Integer.valueOf(i));
            if (messageLoadMessage == null) {
                lock.readLock().unlock();
                lock.writeLock().lock();
                try {
                    messageLoadMessage = loadMessage(i);
                    if (messageLoadMessage != null) {
                        cachedMessageMetas.put(Integer.valueOf(i), messageLoadMessage);
                    }
                    lock.readLock().lock();
                    lock.writeLock().unlock();
                } catch (Throwable th) {
                    lock.writeLock().unlock();
                    throw th;
                }
            }
            try {
                if (messageLoadMessage == null) {
                    return createMessageNotFoundMessage(i);
                }
                if (objArr.length == 0) {
                    return messageLoadMessage;
                }
                Message message = (Message) messageLoadMessage.clone();
                message.message = MessageFormat.format(messageLoadMessage.message, objArr);
                return message;
            } finally {
                lock.readLock().unlock();
            }
        } catch (Exception e) {
            return createUnknownErrorMessage(e.getMessage());
        }
    }

    public static String getMessageContent(int i, Object... objArr) {
        try {
            lock.readLock().lock();
            Message messageLoadMessage = cachedMessageMetas.get(Integer.valueOf(i));
            if (messageLoadMessage == null) {
                lock.readLock().unlock();
                lock.writeLock().lock();
                try {
                    messageLoadMessage = loadMessage(i);
                    if (messageLoadMessage != null) {
                        cachedMessageMetas.put(Integer.valueOf(i), messageLoadMessage);
                    }
                    lock.readLock().lock();
                    lock.writeLock().unlock();
                } catch (Throwable th) {
                    lock.writeLock().unlock();
                    throw th;
                }
            }
            try {
                if (messageLoadMessage == null) {
                    return createMessageNotFoundMessage(i).message;
                }
                return MessageFormat.format(messageLoadMessage.message, objArr);
            } finally {
                lock.readLock().unlock();
            }
        } catch (Exception e) {
            return createUnknownErrorMessage(e.getMessage()).message;
        }
    }

    private static Message createUnknownErrorMessage(String str) {
        if (unknownErrorMessage == null) {
            synchronized (defaultMessageLoadLock) {
                try {
                    if (unknownErrorMessage == null) {
                        Message messageLoadMessage = loadMessage(2);
                        unknownErrorMessage = messageLoadMessage;
                        if (messageLoadMessage == null) {
                            unknownErrorMessage = defaultUnknownErrorMessage;
                        }
                    }
                } finally {
                }
            }
        }
        try {
            Message message = (Message) unknownErrorMessage.clone();
            message.message = MessageFormat.format(message.message, str);
            return message;
        } catch (CloneNotSupportedException unused) {
            return unknownErrorMessage;
        }
    }

    private static Message createMessageNotFoundMessage(int i) {
        if (messageNotFoundMessage == null) {
            synchronized (defaultMessageLoadLock) {
                try {
                    if (messageNotFoundMessage == null) {
                        Message messageLoadMessage = loadMessage(1);
                        messageNotFoundMessage = messageLoadMessage;
                        if (messageLoadMessage == null) {
                            messageNotFoundMessage = defaultMessageNotFoundMessage;
                        }
                    }
                } finally {
                }
            }
        }
        try {
            Message message = (Message) messageNotFoundMessage.clone();
            message.message = MessageFormat.format(message.message, String.valueOf(i));
            return message;
        } catch (CloneNotSupportedException unused) {
            return messageNotFoundMessage;
        }
    }

    private static Message loadMessage(int i) {
        try {
            if (ResourceUtils.getIdentifier(KernelContext.getApplicationContext(), "string", "member_sdk_message_" + i + "_message") == 0) {
                return null;
            }
            Message message = new Message();
            message.code = i;
            message.message = ResourceUtils.getString(KernelContext.getApplicationContext(), "member_sdk_message_" + i + "_message");
            return message;
        } catch (Exception e) {
            SDKLogger.m1852e(KernelContext.TAG, "Fail to get message of the code " + i + ", the error message is " + e.getMessage());
            return null;
        }
    }
}

package org.spongy.util;

import java.security.AccessControlException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class Properties {
    public static final ThreadLocal threadProperties = new ThreadLocal();

    public static boolean isOverrideSet(String str) {
        try {
            String strFetchProperty = fetchProperty(str);
            if (strFetchProperty != null) {
                return "true".equals(Strings.toLowerCase(strFetchProperty));
            }
        } catch (AccessControlException unused) {
        }
        return false;
    }

    public static String fetchProperty(final String str) {
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.spongy.util.Properties.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                Map map = (Map) Properties.threadProperties.get();
                if (map != null) {
                    return map.get(str);
                }
                return System.getProperty(str);
            }
        });
    }
}

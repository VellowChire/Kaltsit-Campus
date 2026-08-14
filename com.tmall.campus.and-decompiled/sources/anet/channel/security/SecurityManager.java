package anet.channel.security;

/* JADX INFO: loaded from: classes.dex */
public class SecurityManager {
    public static volatile ISecurityFactory securityFactory;

    public static ISecurityFactory getSecurityFactory() {
        if (securityFactory == null) {
            securityFactory = new ISecurityFactory() { // from class: anet.channel.security.SecurityManager.1
                @Override // anet.channel.security.ISecurityFactory
                public ISecurity createSecurity(String str) {
                    return new SecurityGuardImpl(str);
                }

                @Override // anet.channel.security.ISecurityFactory
                public ISecurity createNonSecurity(String str) {
                    return new NoSecurityGuardImpl(str);
                }
            };
        }
        return securityFactory;
    }
}

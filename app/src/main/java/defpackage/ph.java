package defpackage;

import java.util.List;
import java.util.Map;
import net.metaquotes.tools.BrokerSignature;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ph {
    public final void a(Map map, String str) {
        k61.e(map, "headers");
        List list = (List) map.get("Signature");
        if (list == null || list.isEmpty()) {
            throw new ma3("[Signature] header not found.");
        }
        String str2 = (String) list.get(0);
        if (str2.length() == 0) {
            throw new ma3("Invalid server signature.");
        }
        String a = new BrokerSignature().a(str);
        if (a == null || a.length() == 0) {
            throw new ma3("Can't generate client signature.");
        }
        if (vu2.x(a, str2, true)) {
            return;
        }
        throw new ma3("Client [" + a + "] and server [" + str2 + "] signatures do not match.");
    }
}

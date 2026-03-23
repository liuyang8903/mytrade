package defpackage;

import java.util.List;
import java.util.Map;
import net.metaquotes.tools.BrokerSignature;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class fh {
    public final void a(Map map, String str) {
        v11.e(map, "headers");
        List list = (List) map.get("Signature");
        if (list == null || list.isEmpty()) {
            throw new uw2("[Signature] header not found.");
        }
        String str2 = (String) list.get(0);
        if (str2.length() == 0) {
            throw new uw2("Invalid server signature.");
        }
        String a = new BrokerSignature().a(str);
        if (a == null || a.length() == 0) {
            throw new uw2("Can't generate client signature.");
        }
        if (yi2.r(a, str2, true)) {
            return;
        }
        throw new uw2("Client [" + a + "] and server [" + str2 + "] signatures do not match.");
    }
}

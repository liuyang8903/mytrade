package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class tm2 {
    public o4 a(int i, boolean z) {
        String str = i != 2 ? i != 3 ? "Chat Message Sent" : "Chat Channel Message Sent" : "Chat Group Message Sent";
        HashMap hashMap = new HashMap();
        hashMap.put("unit", "msg");
        hashMap.put("value", z ? "media" : "text");
        return new o4(str, hashMap);
    }
}

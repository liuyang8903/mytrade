package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ub2 {
    public u4 a(int i, boolean z) {
        String str = i != 2 ? i != 3 ? "Chat Message Sent" : "Chat Channel Message Sent" : "Chat Group Message Sent";
        HashMap hashMap = new HashMap();
        hashMap.put("unit", "msg");
        hashMap.put("value", z ? "media" : "text");
        return new u4(str, hashMap);
    }
}

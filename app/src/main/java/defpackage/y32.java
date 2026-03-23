package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class y32 {
    public static final void a(HashMap hashMap, boolean z, lr0 lr0Var) {
        int i;
        v11.e(hashMap, "map");
        v11.e(lr0Var, "fetchBlock");
        HashMap hashMap2 = new HashMap(999);
        loop0: while (true) {
            i = 0;
            for (Object obj : hashMap.keySet()) {
                if (z) {
                    v11.d(obj, "key");
                    hashMap2.put(obj, hashMap.get(obj));
                } else {
                    v11.d(obj, "key");
                    hashMap2.put(obj, null);
                }
                i++;
                if (i == 999) {
                    lr0Var.g(hashMap2);
                    if (!z) {
                        hashMap.putAll(hashMap2);
                    }
                    hashMap2.clear();
                }
            }
            break loop0;
        }
        if (i > 0) {
            lr0Var.g(hashMap2);
            if (z) {
                return;
            }
            hashMap.putAll(hashMap2);
        }
    }
}

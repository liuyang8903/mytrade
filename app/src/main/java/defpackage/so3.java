package defpackage;

import android.content.Context;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class so3 implements sn3 {
    private static final Map a = new c8();

    static so3 b(Context context, String str, Runnable runnable) {
        if (kn3.b()) {
            throw null;
        }
        synchronized (so3.class) {
            g03.a(a.get(null));
            StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                throw null;
            } finally {
            }
        }
    }

    static synchronized void c() {
        synchronized (so3.class) {
            Map map = a;
            Iterator it = map.values().iterator();
            if (it.hasNext()) {
                g03.a(it.next());
                throw null;
            }
            map.clear();
        }
    }
}

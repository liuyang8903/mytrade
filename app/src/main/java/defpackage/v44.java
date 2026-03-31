package defpackage;

import android.content.Context;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class v44 implements v34 {
    private static final Map a = new z7();

    static v44 b(Context context, String str, Runnable runnable) {
        if (n34.b()) {
            throw null;
        }
        synchronized (v44.class) {
            he3.a(a.get(null));
            StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                throw null;
            } finally {
            }
        }
    }

    static synchronized void c() {
        synchronized (v44.class) {
            Map map = a;
            Iterator it = map.values().iterator();
            if (it.hasNext()) {
                he3.a(it.next());
                throw null;
            }
            map.clear();
        }
    }
}

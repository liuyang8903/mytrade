package defpackage;

import android.text.TextUtils;
import java.util.Vector;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class zs2 {
    private static final Vector a = new Vector();

    public static synchronized void a(String str) {
        synchronized (zs2.class) {
            int i = 0;
            while (true) {
                Vector vector = a;
                if (i >= vector.size()) {
                    vector.add(str);
                    return;
                } else if (TextUtils.equals((CharSequence) vector.get(i), str)) {
                    return;
                } else {
                    i++;
                }
            }
        }
    }

    public static synchronized String b() {
        String sb;
        synchronized (zs2.class) {
            try {
                StringBuilder sb2 = new StringBuilder();
                int i = 0;
                while (true) {
                    Vector vector = a;
                    if (i < vector.size()) {
                        sb2.append((String) vector.get(i));
                        sb2.append('\n');
                        i++;
                    } else {
                        sb = sb2.toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb;
    }

    public static synchronized boolean c() {
        boolean z;
        synchronized (zs2.class) {
            z = !a.isEmpty();
        }
        return z;
    }
}

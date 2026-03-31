package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class q9 {
    public static final void a(AutoCloseable autoCloseable, Throwable th) {
        if (autoCloseable != null) {
            if (th == null) {
                us0.a(autoCloseable);
                return;
            }
            try {
                us0.a(autoCloseable);
            } catch (Throwable th2) {
                nm0.a(th, th2);
            }
        }
    }
}

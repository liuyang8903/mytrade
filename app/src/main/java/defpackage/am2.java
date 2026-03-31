package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class am2 {
    private boolean a = true;

    public void a() {
        synchronized (this) {
            while (this.a) {
                try {
                    wait();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.a = true;
        }
    }

    public void b() {
        synchronized (this) {
            this.a = false;
            notify();
        }
    }
}

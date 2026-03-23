package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class eb2 {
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

package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class nz2 extends fz2 {
    public final Runnable o;

    public nz2(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.o = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.o.run();
    }

    public String toString() {
        String c;
        StringBuilder sb = new StringBuilder();
        sb.append("Task[");
        sb.append(kc0.a(this.o));
        sb.append('@');
        sb.append(kc0.b(this.o));
        sb.append(", ");
        sb.append(this.m);
        sb.append(", ");
        c = qz2.c(this.n);
        sb.append(c);
        sb.append(']');
        return sb.toString();
    }
}

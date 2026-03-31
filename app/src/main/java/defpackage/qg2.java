package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class qg2 extends f30 {
    private final Runnable f;

    public qg2(Runnable runnable) {
        k61.e(runnable, "runnable");
        this.f = runnable;
    }

    public final void a() {
        this.f.run();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qg2) && k61.a(this.f, ((qg2) obj).f);
    }

    public int hashCode() {
        return this.f.hashCode();
    }

    public String toString() {
        return "RunnableCommand(runnable=" + this.f + ")";
    }
}

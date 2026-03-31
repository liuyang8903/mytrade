package defpackage;

import defpackage.f90;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j13 implements f90.c {
    private final ThreadLocal m;

    public j13(ThreadLocal threadLocal) {
        this.m = threadLocal;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j13) && k61.a(this.m, ((j13) obj).m);
    }

    public int hashCode() {
        return this.m.hashCode();
    }

    public String toString() {
        return "ThreadLocalKey(threadLocal=" + this.m + ')';
    }
}

package androidx.databinding;

import defpackage.ob1;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class l extends WeakReference {
    private final i a;
    protected final int b;
    private Object c;

    public l(k kVar, int i, i iVar, ReferenceQueue referenceQueue) {
        super(kVar, referenceQueue);
        this.b = i;
        this.a = iVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected k a() {
        k kVar = (k) get();
        if (kVar == null) {
            e();
        }
        return kVar;
    }

    public Object b() {
        return this.c;
    }

    public void c(ob1 ob1Var) {
        this.a.a(ob1Var);
    }

    public void d(Object obj) {
        e();
        this.c = obj;
        if (obj != null) {
            this.a.c(obj);
        }
    }

    public boolean e() {
        boolean z;
        Object obj = this.c;
        if (obj != null) {
            this.a.b(obj);
            z = true;
        } else {
            z = false;
        }
        this.c = null;
        return z;
    }
}

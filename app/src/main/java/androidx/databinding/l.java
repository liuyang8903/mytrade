package androidx.databinding;

import defpackage.p61;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public void c(p61 p61Var) {
        this.a.a(p61Var);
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

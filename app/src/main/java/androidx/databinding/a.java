package androidx.databinding;

import androidx.databinding.e;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class a implements e {
    private transient j m;

    @Override // androidx.databinding.e
    public void a(e.a aVar) {
        synchronized (this) {
            try {
                if (this.m == null) {
                    this.m = new j();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.m.b(aVar);
    }

    @Override // androidx.databinding.e
    public void e(e.a aVar) {
        synchronized (this) {
            try {
                j jVar = this.m;
                if (jVar == null) {
                    return;
                }
                jVar.m(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(int i) {
        synchronized (this) {
            try {
                j jVar = this.m;
                if (jVar == null) {
                    return;
                }
                jVar.g(this, i, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

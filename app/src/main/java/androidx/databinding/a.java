package androidx.databinding;

import androidx.databinding.e;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        this.m.a(aVar);
    }

    @Override // androidx.databinding.e
    public void d(e.a aVar) {
        synchronized (this) {
            try {
                j jVar = this.m;
                if (jVar == null) {
                    return;
                }
                jVar.n(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(int i) {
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
